package de.uni_passau.fim.se2.sbse.suite_minimisation.algorithms;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.ChromosomeGenerator;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyNSGA2Chromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MaximizingFitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MinimizingFitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.selection.BinaryTournamentSelection;
import de.uni_passau.fim.se2.sbse.suite_minimisation.stopping_conditions.StoppingCondition;
import de.uni_passau.fim.se2.sbse.suite_minimisation.utils.Pair;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MyNSGA2Comparator;
import java.util.Random;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MyGeneticAlgorithm implements GeneticAlgorithm<MyChromosome>{
    private final ChromosomeGenerator<MyChromosome> generator;
    private final StoppingCondition stoppingCondition;
    private final List<? extends FitnessFunction<MyChromosome>> objectives;
    private BinaryTournamentSelection<MyChromosome> selectionOperator;
    private final int populationSize;
    private final Random random;
    

    public MyGeneticAlgorithm(final ChromosomeGenerator<MyChromosome> generator, 
        final StoppingCondition stoppingCondition, 
        final List<? extends FitnessFunction<MyChromosome>> objectives,
        final int populationSize,
        final Random random){
            this.generator = generator;
            this.stoppingCondition = stoppingCondition;
            this.objectives = objectives;
            this.populationSize = populationSize;
            this.random = random;
            Comparator<MyChromosome> bridgeComparator = (c1, c2) -> {
            return new MyNSGA2Comparator().compare((MyNSGA2Chromosome) c1, (MyNSGA2Chromosome) c2);
        };

        this.selectionOperator = new BinaryTournamentSelection<>(bridgeComparator, random);
    }

    @Override
    public List<MyChromosome> findSolution(){
        stoppingCondition.notifySearchStarted();
        List <MyNSGA2Chromosome> population = new ArrayList<MyNSGA2Chromosome>(populationSize);
        for (int i=0; i<populationSize; i++){
            MyChromosome chromosome = generator.get();
            double[] fitnessScores = getFitnessScores(chromosome);
            MyNSGA2Chromosome nsga2Chromosome = new MyNSGA2Chromosome(chromosome, fitnessScores);
            population.add(nsga2Chromosome);
        }
        while (!stoppingCondition.searchMustStop()) {
            List<List<MyNSGA2Chromosome>> fronts = fastNonDominatedSort(population);
            for (List<MyNSGA2Chromosome> front : fronts) {
                calculateCrowdingDistanceAndSort(front);
            }
            List<MyNSGA2Chromosome> offspring = generateOffspring(population);
            List<MyNSGA2Chromosome> combined = new ArrayList<>(population);
            combined.addAll(offspring);
            List<List<MyNSGA2Chromosome>> combinedFronts = fastNonDominatedSort(combined);
            List<MyNSGA2Chromosome> nextGeneration = new ArrayList<>();
            for (List<MyNSGA2Chromosome> front : combinedFronts) {
                calculateCrowdingDistanceAndSort(front);
                if (nextGeneration.size() + front.size() <= populationSize) {
                    nextGeneration.addAll(front);
                } else {
                    int remaining = populationSize - nextGeneration.size();
                    for (int i = 0; i < remaining; i++) {
                        nextGeneration.add(front.get(i));
                    }
                    break;
                }
            }
            population = nextGeneration;
        }
        List<List<MyNSGA2Chromosome>> finalFronts = fastNonDominatedSort(population);
        return new ArrayList<>(finalFronts.get(0));
    }
 
    @SuppressWarnings("unchecked")
    public  double[] getFitnessScores(MyChromosome chromosome) {
        final MinimizingFitnessFunction<MyChromosome> sizeFF = 
            (MinimizingFitnessFunction<MyChromosome>) this.objectives.get(0);
        final MaximizingFitnessFunction<MyChromosome> coverageFF = 
            (MaximizingFitnessFunction<MyChromosome>) this.objectives.get(1);
        double size = sizeFF.applyAsDouble(chromosome);
        double coverage = coverageFF.applyAsDouble(chromosome);
        this.stoppingCondition.notifyFitnessEvaluation();
        return new double[]{size, coverage};
    }
    //--check it later.--
    public boolean dominates(MyNSGA2Chromosome solution1, MyNSGA2Chromosome solution2){
        double sizeSolution1 = solution1.getFitnessScore()[0];
        double coverageSolution1 = solution1.getFitnessScore()[1];
        double sizeSolution2 = solution2.getFitnessScore()[0];
        double coverageSolution2 = solution2.getFitnessScore()[1];

        boolean noWorse = (sizeSolution1 <= sizeSolution2) && (coverageSolution1 >= coverageSolution2);
        boolean strictlyBetter = (sizeSolution1 < sizeSolution2) || (coverageSolution1 > coverageSolution2);
        return noWorse && strictlyBetter;
    }

    private List<List<MyNSGA2Chromosome>> fastNonDominatedSort(List<MyNSGA2Chromosome> population){
        List<List<MyNSGA2Chromosome>> fronts = new ArrayList<>();
        List <MyNSGA2Chromosome> current = new ArrayList<>();
        for (MyNSGA2Chromosome p : population){
            p.setNumberOfBeingDominated(0);
            p.getDominatedChromosomes().clear();
            for (MyNSGA2Chromosome q : population){
                if (p == q){
                    continue;
                }
                if (dominates(p, q)){
                    p.getDominatedChromosomes().add(q);
                }
                else if (dominates(q, p)){
                    p.incrementNumberOfBeingDominated();
                }
            }
            if (p.getNumberOfBeingDominated() == 0){
                p.setRank(0);
                current.add(p);
            }
        }
        if (!current.isEmpty()){
            fronts.add(current);
        }

        int i = 0;
        while (!current.isEmpty()){
            List <MyNSGA2Chromosome> next = new ArrayList<>();
            for (MyNSGA2Chromosome p : current){
                for (MyNSGA2Chromosome  q : p.getDominatedChromosomes()){
                    q.decrementNumberOfBeingDominated();
                    if (q.getNumberOfBeingDominated() == 0){
                        next.add(q);
                        q.setRank(i+1);
                    }
                }
            }
            i += 1;
            if (!next.isEmpty()){
                fronts.add(next);
            }
            current = next;
        }
        return fronts;       
    }

    public void calculateCrowdingDistanceAndSort(List<MyNSGA2Chromosome> front){
        if (front.isEmpty()){
            return;
        }
        if (front.size() <= 2){
            for (MyNSGA2Chromosome p : front){
                p.setCrowdingDistance(Double.MAX_VALUE);
            }
            return;
        }
        for (MyNSGA2Chromosome p : front){
            p.setCrowdingDistance(0);
        }
        //for both fitness functions.
        for (int i=0; i<2; i++){
            final int fitnessIndex = i;
            final boolean isMinimizing = objectives.get(i).isMinimizing();
            front.sort((a, b) -> {
                if (isMinimizing) {
                    return Double.compare(a.getFitnessScore()[fitnessIndex], b.getFitnessScore()[fitnessIndex]);
                } else {
                    return Double.compare(b.getFitnessScore()[fitnessIndex], a.getFitnessScore()[fitnessIndex]);
                }
            });
           
            front.get(0).setCrowdingDistance(Double.MAX_VALUE);
            front.get(front.size() - 1).setCrowdingDistance(Double.MAX_VALUE);
            //double range = front.get(front.size()-1).getFitnessScore()[fitnessIndex] - front.get(0).getFitnessScore()[fitnessIndex];
            double range = Math.abs(front.get(front.size()-1).getFitnessScore()[fitnessIndex] - front.get(0).getFitnessScore()[fitnessIndex]);
            if (range > 0){
                for (int j = 1; j < front.size()-1; j++){
                    //double distance = (front.get(j+1).getFitnessScore()[fitnessIndex] -  front.get(j-1).getFitnessScore()[fitnessIndex])/range;
                    double distance = Math.abs(front.get(j+1).getFitnessScore()[fitnessIndex] - front.get(j-1).getFitnessScore()[fitnessIndex]) / range;
                    front.get(j).setCrowdingDistance(front.get(j).getCrowdingDistance() + distance);

                }
            }
        }
        // front.sort(Comparator.comparing(NSGA2Choromosome::getCrowdingDistance).reversed());
        front.sort(Comparator.comparingDouble(s -> ((MyNSGA2Chromosome) s).getCrowdingDistance()).reversed());
    }

    public List<MyNSGA2Chromosome> generateOffspring(List<MyNSGA2Chromosome> population){
        List <MyNSGA2Chromosome> offspring = new ArrayList<MyNSGA2Chromosome>();
        List<MyChromosome> selectionPool = new ArrayList<>(population);
        double pXor = 0.9;
        while (offspring.size() < population.size()) {
            MyNSGA2Chromosome p1 = (MyNSGA2Chromosome) selectionOperator.apply(selectionPool);
            MyNSGA2Chromosome p2 = (MyNSGA2Chromosome) selectionOperator.apply(selectionPool);
            List <MyChromosome> children = new ArrayList<>();;
            if (random.nextDouble() < pXor){
               Pair<MyChromosome> pair = p1.getCrossover().apply(p1, p2);
                children.add(pair.getFst());
                children.add(pair.getSnd());
            }
            else{
                children.add(p1.copy());
                children.add(p2.copy());
            }
            for (MyChromosome child : children) {
                if (offspring.size() >= populationSize){
                    break;
             }
            MyChromosome mutatedChild = child.getMutation().apply(child);

            double[] scores = getFitnessScores(mutatedChild);
            offspring.add(new MyNSGA2Chromosome(mutatedChild, scores));
            }
        }   
        return offspring; 
    }

    @Override 
    public StoppingCondition getStoppingCondition() {
        return this.stoppingCondition;
    }
    
}

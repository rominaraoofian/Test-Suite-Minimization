package de.uni_passau.fim.se2.sbse.suite_minimisation.algorithms;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.ChromosomeGenerator;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyNSGA2Chromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MaximizingFitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MinimizingFitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.stopping_conditions.StoppingCondition;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MyRandomSearch implements GeneticAlgorithm<MyChromosome> {
    private final ChromosomeGenerator<MyChromosome> generator;
    private final StoppingCondition stoppingCondition;
    private final List<? extends FitnessFunction<MyChromosome>> objectives;
    private final Random random;

    public MyRandomSearch(
            ChromosomeGenerator<MyChromosome> generator,
            StoppingCondition stoppingCondition,
            List<? extends FitnessFunction<MyChromosome>> objectives,
            Random random) {
        this.generator = generator;
        this.stoppingCondition = stoppingCondition;
        this.objectives = objectives;
        this.random = random;
    }

    @Override
    public List<MyChromosome> findSolution() {
        this.stoppingCondition.notifySearchStarted();
        List <MyNSGA2Chromosome> population = new ArrayList<>();
        while (!this.stoppingCondition.searchMustStop()){
            MyChromosome chromosome = generator.get();
            double[] fitnessScores = getFitnessScores(chromosome);
            population.add(new MyNSGA2Chromosome(chromosome, fitnessScores));
        }
        List <MyChromosome> paretoFront = firstParetoFront(population);
        return paretoFront;


         
    }

    private List<MyChromosome> firstParetoFront(List<MyNSGA2Chromosome> population) {
        List <MyChromosome> paretoFront = new ArrayList<>();
        for (MyNSGA2Chromosome p : population){
            boolean dominated = false;
            for (MyNSGA2Chromosome q : population){
                if (p == q){
                    continue;
                }
                if (dominates(q, p)){
                    dominated = true;
                    break;
                }      
            }
            if (!dominated){
                paretoFront.add(p);
            }
        }
        return paretoFront;                   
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

    public boolean dominates(MyNSGA2Chromosome solution1, MyNSGA2Chromosome solution2){
        double sizeSolution1 = solution1.getFitnessScore()[0];
        double coverageSolution1 = solution1.getFitnessScore()[1];
        double sizeSolution2 = solution2.getFitnessScore()[0];
        double coverageSolution2 = solution2.getFitnessScore()[1];

        boolean noWorse = (sizeSolution1 <= sizeSolution2) && (coverageSolution1 >= coverageSolution2);
        boolean strictlyBetter = (sizeSolution1 < sizeSolution2) || (coverageSolution1 > coverageSolution2);
        return noWorse && strictlyBetter;
    }

    @Override
    public StoppingCondition getStoppingCondition() {
        return this.stoppingCondition;
    }
}

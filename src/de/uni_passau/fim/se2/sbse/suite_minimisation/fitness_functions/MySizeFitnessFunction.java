package de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;


public class MySizeFitnessFunction implements MinimizingFitnessFunction<MyChromosome> {
    private final int numberTestCases;

    public MySizeFitnessFunction(final int numberTestCases) {
        this.numberTestCases = numberTestCases; 
    }
    
    @Override
    public double applyAsDouble(MyChromosome chromosome){
        boolean[] genes = chromosome.getGenes();
        int numberOfTests = 0;
        for (int i=0; i<genes.length; i++){
            if (genes[i]){
                numberOfTests += 1;
            }
        }
        return (double) numberOfTests / (double) this.numberTestCases;
    }


}
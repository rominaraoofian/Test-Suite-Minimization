package de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import java.util.HashMap;

public class MyCoverageFitnessFunction implements MaximizingFitnessFunction<MyChromosome> {
        private final boolean[][] coverageMatrix;
        private final int numberLines;

        public MyCoverageFitnessFunction(final boolean[][] coverageMatrix, final int numberLines) {
        this.coverageMatrix = coverageMatrix;
        this.numberLines = numberLines; 
    }

    @Override
    public double applyAsDouble(MyChromosome chromosome){
        boolean[] genes = chromosome.getGenes();
        HashMap<Integer, Boolean> coveredLines = new HashMap<Integer, Boolean>();
        int numberOfCoveredLines = 0;
        for (int i=0; i<genes.length; i++){
            if (genes[i]){
                for (int j=0; j<this.numberLines; j++){
                    if (this.coverageMatrix[i][j]){
                        if (!coveredLines.containsKey(j)){
                            numberOfCoveredLines += 1;
                            coveredLines.put(j, true);
                        }
                    }
                }
            }
        }
        return (double) numberOfCoveredLines / (double) this.numberLines; 
    }
    

}
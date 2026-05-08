package de.uni_passau.fim.se2.sbse.suite_minimisation.mutation;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import java.util.Random;

public final class MyMutation implements Mutation<MyChromosome> {
    
    private final Random random;
    public MyMutation (final Random random){
        this.random = random;
    }

    @Override
    public MyChromosome apply(final MyChromosome chromosome){
        boolean[] genes = chromosome.getGenes().clone();
        double pMutate = 1.0 / genes.length;
        boolean hasSelectedTest = false;
        for (int i=0; i< genes.length; i++){
            if (this.random.nextDouble() < pMutate){
                if (genes[i]){
                    genes[i] = false;
                }
                else{
                    genes[i] = true;
                }
            }   
        }
        
        for (boolean gene : genes) {
            if (gene) {
                hasSelectedTest = true;
                break;
            }
        }

    
        if (!hasSelectedTest) {
            genes[this.random.nextInt(genes.length)] = true;
        }
        return new MyChromosome(genes, chromosome.getMutation(), chromosome.getCrossover());
    }
}
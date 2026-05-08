package de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes;
import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.Crossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.Mutation;
import java.util.Random;

public class MyChromosomeGenerator implements ChromosomeGenerator<MyChromosome> {
    private final int numberOfTestCases;
    private final Mutation<MyChromosome> mutation;
    private final Crossover<MyChromosome> crossover;
    private final Random random;

    public MyChromosomeGenerator(final int numberOfTestCases,
                                 final Mutation<MyChromosome> mutation,
                                 final Crossover<MyChromosome> crossover,
                                 final Random random) {
        this.numberOfTestCases = numberOfTestCases;
        this.mutation = mutation;
        this.crossover = crossover;
        this.random = random;
    }

    //--every chromosome shall represent a test suite (or a subset thereof) that contains at least one test case--
    @Override
    public MyChromosome get(){
        boolean[] genes = new boolean[this.numberOfTestCases];
        boolean containsTestCase = false;
        double p = random.nextDouble(); 
        for (int i = 0; i < numberOfTestCases; i++) {
            if (random.nextDouble() < p) {
                genes[i] = true;
                containsTestCase = true;
            }
        }


        if (!containsTestCase){
            genes[this.random.nextInt(numberOfTestCases)] = true;
        }
        MyChromosome chromosome = new MyChromosome(genes, this.mutation, this.crossover);
        return chromosome;
    }


}
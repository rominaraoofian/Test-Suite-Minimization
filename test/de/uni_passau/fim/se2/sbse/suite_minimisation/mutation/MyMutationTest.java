package de.uni_passau.fim.se2.sbse.suite_minimisation.mutation;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.MyCrossover;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class MyMutationTest {
    private Random mockRandom;
    private MyCrossover mockCrossover;

    @BeforeEach
    void setUp(){
        mockRandom = mock(Random.class);
        mockCrossover = mock(MyCrossover.class);
    }

    @Test
    void mutationShouldReturnCorrectOffspring(){
        boolean[] genes = new boolean[] {false, false, true, true};
        var mutation = new MyMutation(mockRandom);
        MyChromosome myChromosome = new MyChromosome(genes, mutation, mockCrossover);
        Mockito.when(mockRandom.nextDouble()).thenReturn(0.1, 0.8,0.8,0.8);
        MyChromosome offspring = myChromosome.getMutation().apply(myChromosome);
        assertArrayEquals(new boolean[]{true, false, true, true}, offspring.getGenes());
    }
    @Test
    void mutationShouldNotReturnAllFalse(){
        boolean[] genes = new boolean[] {true, false, false, false};
        var mutation = new MyMutation(mockRandom);
        MyChromosome myChromosome = new MyChromosome(genes, mutation, mockCrossover);
        Mockito.when(mockRandom.nextDouble()).thenReturn(0.1, 0.8,0.8,0.8);
        Mockito.when(mockRandom.nextInt(4)).thenReturn(2);
        MyChromosome offspring = myChromosome.getMutation().apply(myChromosome);
        assertArrayEquals(new boolean[]{false, false, true, false}, offspring.getGenes());


    }

}
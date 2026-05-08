package de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes;

import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.MyCrossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.MyMutation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mockito;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class MyChromosomeGeneratorTest {
    private Random mockRandom;
    private MyMutation mockMutation;
    private MyCrossover mockCrossover;

    @BeforeEach
    void setUp(){
        mockRandom = mock(Random.class);
        mockMutation = mock(MyMutation.class);
        mockCrossover = mock(MyCrossover.class);

    }

    @Test
    void getShouldReturnCorrectGenes(){
        boolean [] chromosome = {true,false, false, true};
        Mockito.when(mockRandom.nextDouble()).thenReturn(0.5, 0.4,0.7,0.8,0.1);
        var myChromosome = new MyChromosomeGenerator(4,mockMutation, mockCrossover, mockRandom).get().getGenes();
        assertArrayEquals(chromosome, myChromosome);
    }

    @Test void GetShouldNotReturnAllFalseGenes(){
        boolean[] chromosome = {false, false, false, false, true};
        Mockito.when(mockRandom.nextDouble()).thenReturn(0.5, 0.6,0.7,0.8,0.9, 0.6);
        Mockito.when(mockRandom.nextInt(5)).thenReturn(4);
        var myGenes = new MyChromosomeGenerator(5,mockMutation, mockCrossover, mockRandom).get().getGenes();
        assertArrayEquals(chromosome, myGenes);
    }


}
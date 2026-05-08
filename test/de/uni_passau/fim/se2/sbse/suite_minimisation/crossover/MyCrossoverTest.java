package de.uni_passau.fim.se2.sbse.suite_minimisation.crossover;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.MyMutation;
import de.uni_passau.fim.se2.sbse.suite_minimisation.utils.Pair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;

class MyCrossoverTest {

    private Random mockRandom;
    private MyMutation mockMutation;

    @BeforeEach
    void setUp(){
        mockRandom = mock(Random.class);
        mockMutation = mock(MyMutation.class);
    }

    @Test
    void crossOverShouldReturnCorrectOffspring(){
        boolean[] genes1 = new boolean[] {false, false, true, true};
        var crossover1 = new MyCrossover(mockRandom);
        MyChromosome myChromosome1 = new MyChromosome(genes1, mockMutation, crossover1);
        boolean[] genes2 = new boolean[] {false, true, false, true};
        var crossover2 = new MyCrossover(mockRandom);
        MyChromosome myChromosome2 = new MyChromosome(genes2, mockMutation, crossover2);
        Mockito.when(mockRandom.nextInt(4)).thenReturn(2);
        Pair<MyChromosome> Offsprings = myChromosome1.getCrossover().apply(myChromosome1, myChromosome2);
        boolean[] expectedGeneOffspring1 = new boolean[]{false, false,false,true};
        boolean[] expectedGeneOffspring2 = new boolean[] {false, true, true, true};
        assertArrayEquals(expectedGeneOffspring1, Offsprings.getFst().getGenes());
        assertArrayEquals(expectedGeneOffspring2, Offsprings.getSnd().getGenes());
    }

    @Test
    void applyShouldThrowExceptionOnNullParents() {
        MyCrossover crossover = new MyCrossover(mockRandom);
        MyChromosome p1 = new MyChromosome(new boolean[]{true,false}, mockMutation, crossover);
        assertThrows(NullPointerException.class, () -> crossover.apply(p1, null));
    }

    @Test
    void crossoverShouldNotReturnAllFalseOffspring(){
        boolean[] genes1 = new boolean[] {false, false, true, true};
        var crossover1 = new MyCrossover(mockRandom);
        MyChromosome myChromosome1 = new MyChromosome(genes1, mockMutation, crossover1);
        boolean[] genes2 = new boolean[] {false, true, false, false};
        var crossover2 = new MyCrossover(mockRandom);
        MyChromosome myChromosome2 = new MyChromosome(genes2, mockMutation, crossover2);
        Mockito.when(mockRandom.nextInt(4)).thenReturn(2,1);
        Pair<MyChromosome> Offsprings = myChromosome1.getCrossover().apply(myChromosome1, myChromosome2);
        boolean[] expectedGeneOffspring1 = new boolean[]{false, true,false,false};
        boolean[] expectedGeneOffspring2 = new boolean[] {false, true, true, true};
        assertArrayEquals(expectedGeneOffspring1, Offsprings.getFst().getGenes());
        assertArrayEquals(expectedGeneOffspring2, Offsprings.getSnd().getGenes());
    }
}
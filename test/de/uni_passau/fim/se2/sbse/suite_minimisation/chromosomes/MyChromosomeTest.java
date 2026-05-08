package de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes;

import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.MyCrossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.MyMutation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class MyChromosomeTest {

    private MyMutation mockMutation;
    private MyCrossover mockCrossover;

    @BeforeEach
    void setUp(){
        mockMutation = mock(MyMutation.class);
        mockCrossover = mock(MyCrossover.class);
    }

    @Test
    void shouldNotAcceptNullGenes(){
        boolean[] genes = null;
        assertThrows(NullPointerException.class, () -> {
            new MyChromosome(genes, mockMutation, mockCrossover);
        });

    }

    @Test
    void equalShouldReturnTrueForOneChromosome(){
        boolean[] genes = new boolean[]{true, false};
        MyChromosome chromosome = new MyChromosome(genes, mockMutation, mockCrossover);
        assertTrue(chromosome.equals(chromosome));
    }

    @Test
    void equalShouldReturnFalseForDifferentInstance(){
        boolean[] genes = new boolean[]{true, false};
        MyChromosome chromosome = new MyChromosome(genes, mockMutation, mockCrossover);
        assertFalse(chromosome.equals(new boolean[]{true, false}));
    }

    @Test
    void equalShouldReturnTrueForSameGenesValue(){
        boolean[] genes = new boolean[]{true, false};
        MyChromosome chromosome1 = new MyChromosome(genes, mockMutation, mockCrossover);
        MyChromosome chromosome2 = new MyChromosome(genes, mockMutation, mockCrossover);
        assertTrue(chromosome1.equals(chromosome2));
    }

    @Test
    void equalShouldReturnFalseForDifferentGenesValue(){
        boolean[] genes1 = new boolean[]{true, false};
        boolean[] genes2 = new boolean[]{true, true};
        MyChromosome chromosome1 = new MyChromosome(genes1, mockMutation, mockCrossover);
        MyChromosome chromosome2 = new MyChromosome(genes2, mockMutation, mockCrossover);
        assertFalse(chromosome1.equals(chromosome2));
    }

    @Test
    void copyShouldReturnCorrectChromosome(){
        boolean[] genes = new boolean[]{true, false};
        MyChromosome chromosome = new MyChromosome(genes, mockMutation, mockCrossover);
        assertEquals(chromosome, chromosome.copy());
    }

    @Test
    void equalGenesShouldHaveTheSameHashCode(){
        boolean[] genes = new boolean[]{true, false};
        MyChromosome chromosome1 = new MyChromosome(genes, mockMutation, mockCrossover);
        MyChromosome chromosome2 = new MyChromosome(genes, mockMutation, mockCrossover);
        assertEquals(chromosome1.hashCode(), chromosome2.hashCode());
    }

    @Test
    void getGenesShouldReturnCorrectGenes(){
        boolean[] genes = new boolean[]{true, false};
        MyChromosome chromosome = new MyChromosome(genes, mockMutation, mockCrossover);
        assertArrayEquals(genes, chromosome.getGenes());
    }


}
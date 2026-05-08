package de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyNSGA2Chromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.MyCrossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.MyMutation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class MyNSGA2ComparatorTest {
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
    void nsga2ComparatorShouldReturnCorrectlyWithRespectToRank(){
        boolean[] genes1 = new boolean[]{true, false};
        double [] fitnessScores1 = new double[]{0.4,0.8};
        MyChromosome myChromosome1 = new MyChromosome(genes1, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome1 = new MyNSGA2Chromosome(myChromosome1, fitnessScores1);
        boolean[] genes2 = new boolean[]{true, false};
        double [] fitnessScores2 = new double[]{0.4,0.8};
        MyChromosome myChromosome2 = new MyChromosome(genes2, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome2 = new MyNSGA2Chromosome(myChromosome2, fitnessScores2);
        nsga2Chromosome1.setRank(0);
        nsga2Chromosome2.setRank(1);
        nsga2Chromosome1.setCrowdingDistance(0.2);
        nsga2Chromosome2.setCrowdingDistance(0.2);
        MyNSGA2Comparator comparator = new MyNSGA2Comparator();
        int result =comparator.compare(nsga2Chromosome1, nsga2Chromosome2);
        assertTrue(result > 0);
    }

    @Test
    void nsga2ComparatorShouldReturnCorrectlyWithRespectToDistance(){
        boolean[] genes1 = new boolean[]{true, false};
        double [] fitnessScores1 = new double[]{0.4,0.8};
        MyChromosome myChromosome1 = new MyChromosome(genes1, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome1 = new MyNSGA2Chromosome(myChromosome1, fitnessScores1);
        boolean[] genes2 = new boolean[]{true, false};
        double [] fitnessScores2 = new double[]{0.4,0.8};
        MyChromosome myChromosome2 = new MyChromosome(genes2, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome2 = new MyNSGA2Chromosome(myChromosome2, fitnessScores2);
        nsga2Chromosome1.setRank(0);
        nsga2Chromosome2.setRank(0);
        nsga2Chromosome1.setCrowdingDistance(0.8);
        nsga2Chromosome2.setCrowdingDistance(0.4);
        MyNSGA2Comparator comparator = new MyNSGA2Comparator();
        int result =comparator.compare(nsga2Chromosome1, nsga2Chromosome2);
        assertTrue(result > 0);
    }

    @Test
    void nsga2ComparatorShouldReturnZeroForIdenticalCase(){
        boolean[] genes1 = new boolean[]{true, false};
        double [] fitnessScores1 = new double[]{0.4,0.8};
        MyChromosome myChromosome1 = new MyChromosome(genes1, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome1 = new MyNSGA2Chromosome(myChromosome1, fitnessScores1);
        boolean[] genes2 = new boolean[]{true, false};
        double [] fitnessScores2 = new double[]{0.4,0.8};
        MyChromosome myChromosome2 = new MyChromosome(genes2, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome2 = new MyNSGA2Chromosome(myChromosome2, fitnessScores2);
        nsga2Chromosome1.setRank(0);
        nsga2Chromosome2.setRank(0);
        nsga2Chromosome1.setCrowdingDistance(0.2);
        nsga2Chromosome2.setCrowdingDistance(0.2);
        MyNSGA2Comparator comparator = new MyNSGA2Comparator();
        int result =comparator.compare(nsga2Chromosome1, nsga2Chromosome2);
        assertEquals(0, result);
    }

}
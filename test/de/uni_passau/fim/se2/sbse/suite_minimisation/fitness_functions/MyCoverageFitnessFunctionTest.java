package de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.MyCrossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.MyMutation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class MyCoverageFitnessFunctionTest {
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
    void coverageFitnessShouldReturnCorrectCoverage(){
        boolean [][] coverageMatrix = new boolean[][] {{false,true}, {true, false}};
        int numberLines = 2;
        MyChromosome myChromosome = new MyChromosome(new boolean[] {true, true}, mockMutation, mockCrossover);
        MyCoverageFitnessFunction fitness = new MyCoverageFitnessFunction(coverageMatrix, numberLines);
        assertEquals(1.0, fitness.applyAsDouble(myChromosome));
    }
    @Test
    void coverageFitnessShouldReturnCorrectCoverageWithOverlappingTest(){
        boolean [][] coverageMatrix = new boolean[][] {{false,true,true,false}, {false, true,true,true}};
        int numberLines = 4;
        MyChromosome myChromosome = new MyChromosome(new boolean[] {true, true}, mockMutation, mockCrossover);
        MyCoverageFitnessFunction fitness = new MyCoverageFitnessFunction(coverageMatrix, numberLines);
        assertEquals(0.75, fitness.applyAsDouble(myChromosome));
    }

    @Test
    void  coverageFitnessShouldReturnCorrectCoverageWithNoTestSelected(){
        boolean [][] coverageMatrix = new boolean[][] {{false,true,true,false}, {false, true,true,true}};
        int numberLines = 4;
        MyChromosome myChromosome = new MyChromosome(new boolean[] {false, false}, mockMutation, mockCrossover);
        MyCoverageFitnessFunction fitness = new MyCoverageFitnessFunction(coverageMatrix, numberLines);
        assertEquals(0.0, fitness.applyAsDouble(myChromosome));
    }


}
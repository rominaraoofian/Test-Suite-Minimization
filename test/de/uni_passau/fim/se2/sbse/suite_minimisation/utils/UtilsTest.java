package de.uni_passau.fim.se2.sbse.suite_minimisation.utils;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.MyCrossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MyCoverageFitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MySizeFitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.MyMutation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class UtilsTest {
    private Random mockRandom;
    private MyCrossover mockCrossover;
    private MyMutation mockMutation;
    @BeforeEach
    void setUp() {
        mockRandom = mock(Random.class);
        mockMutation = mock(MyMutation.class);
        mockCrossover = mock(MyCrossover.class);
    }

    @Test
    void hypervolumeIsZeroForEmptyFront() {
        boolean[][] coverageMatrix = {{true, false}, {false, true}};
        int numberLines = 2;
        int numberTestCase = 2;
        FitnessFunction<MyChromosome> f1 = new MySizeFitnessFunction(numberTestCase);
        FitnessFunction<MyChromosome> f2 = new MyCoverageFitnessFunction(coverageMatrix, numberLines);
        double hv = Utils.computeHyperVolume(new ArrayList<>(), f1, f2, 1.0, 1.0);
        assertEquals(0.0, hv);
    }

    @Test
    void hypervolumeThrowsExceptionForNullFront() {
        boolean[][] coverageMatrix = {{true, false}, {false, true}};
        int numberLines = 2;
        int numberTestCase = 2;
        FitnessFunction<MyChromosome> f1 = new MySizeFitnessFunction(numberTestCase);
        FitnessFunction<MyChromosome> f2 = new MyCoverageFitnessFunction(coverageMatrix, numberLines);
        assertThrows(IllegalArgumentException.class, () ->
                Utils.computeHyperVolume(null, f1, f2, 1.0, 1.0)
        );
    }

    @Test
    void hyperVolumeShouldCalculateCorrectlyForOnePoint() {
        FitnessFunction<MyChromosome> f1 = mock(FitnessFunction.class);
        FitnessFunction<MyChromosome> f2 = mock(FitnessFunction.class);
        MyChromosome chromosome = new MyChromosome(new boolean[]{true,false}, mockMutation, mockCrossover);
        List<MyChromosome> front = List.of(chromosome);
        when(f1.applyAsDouble(chromosome)).thenReturn(0.4);
        when(f2.applyAsDouble(chromosome)).thenReturn(0.4);
        double hv = Utils.computeHyperVolume(front, f1, f2, 0.0, 0.0);
        assertEquals(0.16, hv, 0.00001);
    }

    @Test
    void hyperVolumeShouldCalculateCorrectlyForMultiplePoint(){
        MyChromosome chromosome1 = new MyChromosome(new boolean[]{true,false}, mockMutation, mockCrossover);
        MyChromosome chromosome2 = new MyChromosome(new boolean[]{false,true}, mockMutation, mockCrossover);
        FitnessFunction<MyChromosome> f1 = mock(FitnessFunction.class);
        FitnessFunction<MyChromosome> f2 = mock(FitnessFunction.class);
        when(f1.applyAsDouble(chromosome1)).thenReturn(0.2);
        when(f2.applyAsDouble(chromosome1)).thenReturn(0.8);
        when(f1.applyAsDouble(chromosome2)).thenReturn(0.6);
        when(f2.applyAsDouble(chromosome2)).thenReturn(0.4);
        List<MyChromosome> front = List.of(chromosome1, chromosome2);
        double hv = Utils.computeHyperVolume(front, f1, f2, 0.0, 0.0);
        assertEquals(0.32, hv, 0.00001);
    }

}
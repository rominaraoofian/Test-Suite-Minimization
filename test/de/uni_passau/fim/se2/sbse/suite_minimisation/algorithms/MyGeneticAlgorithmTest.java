package de.uni_passau.fim.se2.sbse.suite_minimisation.algorithms;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.ChromosomeGenerator;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyNSGA2Chromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.MyCrossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MaximizingFitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MinimizingFitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.MyMutation;
import de.uni_passau.fim.se2.sbse.suite_minimisation.stopping_conditions.StoppingCondition;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


class MyGeneticAlgorithmTest {

    private ChromosomeGenerator<MyChromosome> mockGenerator;
    private StoppingCondition mockStoppingCondition;
    private MinimizingFitnessFunction<MyChromosome> mockSizeFF;
    private MaximizingFitnessFunction<MyChromosome> mockCoverageFF;
    private MyMutation mockMutation;
    private MyCrossover mockCrossover;
    private Random mockrandom;

    @BeforeEach
    void setUp(){
        mockGenerator = mock(ChromosomeGenerator.class);
        mockStoppingCondition = mock(StoppingCondition.class);
        mockSizeFF = mock(MinimizingFitnessFunction.class);
        mockCoverageFF = mock(MaximizingFitnessFunction.class);
        mockMutation = mock(MyMutation.class);
        mockCrossover = mock(MyCrossover.class);
        mockrandom = mock(Random.class);
    }
    @Test
    void getFitnessScoresShouldReturnCorrectValues() {
        MyChromosome chromosome = mock(MyChromosome.class);
        when(mockSizeFF.applyAsDouble(chromosome)).thenReturn(10.0);
        when(mockCoverageFF.applyAsDouble(chromosome)).thenReturn(0.75);
        List<FitnessFunction<MyChromosome>> objectives = List.of(mockSizeFF, mockCoverageFF);
        MyGeneticAlgorithm algorithm = new MyGeneticAlgorithm(mockGenerator, mockStoppingCondition, objectives, 10, mockrandom);
        double[] scores = algorithm.getFitnessScores(chromosome);
        assertArrayEquals(new double[]{10.0, 0.75}, scores);
    }
    @Test
    void getFitnessScoresShouldNotifyFitnessEvaluation() {
        MyChromosome chromosome = mock(MyChromosome.class);
        when(mockSizeFF.applyAsDouble(chromosome)).thenReturn(10.0);
        when(mockCoverageFF.applyAsDouble(chromosome)).thenReturn(0.75);
        List<FitnessFunction<MyChromosome>> objectives = List.of(mockSizeFF, mockCoverageFF);
        MyGeneticAlgorithm algorithm = new MyGeneticAlgorithm(mockGenerator, mockStoppingCondition, objectives, 10, mockrandom);
        algorithm.getFitnessScores(chromosome);
        verify(mockStoppingCondition, times(1)).notifyFitnessEvaluation();
    }

    @Test
    void shouldCorrectlyRecognizeDomination() {
        MyChromosome chromosome = new MyChromosome(new boolean[]{true}, mockMutation, mockCrossover);
        MyNSGA2Chromosome chromosome1 = new MyNSGA2Chromosome(chromosome, new double[]{5.0, 0.9});
        MyNSGA2Chromosome chromosome2 = new MyNSGA2Chromosome(chromosome, new double[]{10.0, 0.5});
        List<FitnessFunction<MyChromosome>> objectives = List.of(mockSizeFF, mockCoverageFF);
        MyGeneticAlgorithm algorithm = new MyGeneticAlgorithm(mockGenerator, mockStoppingCondition, objectives, 10, mockrandom);
        assertTrue(algorithm.dominates(chromosome1, chromosome2));
    }

    @Test
    void boundaryPointsShouldHaveMaxCrowdingDistance(){
        MyChromosome chromosome = new MyChromosome(new boolean[]{true}, mockMutation, mockCrossover);
        List<MyNSGA2Chromosome> front = new ArrayList<>();
        front.add(new MyNSGA2Chromosome(chromosome, new double[]{2.0, 0.2}));
        front.add(new MyNSGA2Chromosome(chromosome, new double[]{5.0, 0.5}));
        List<FitnessFunction<MyChromosome>> objectives = List.of(mockSizeFF, mockCoverageFF);
        MyGeneticAlgorithm algorithm = new MyGeneticAlgorithm(mockGenerator, mockStoppingCondition, objectives, 10, mockrandom);
        algorithm.calculateCrowdingDistanceAndSort(front);
        assertEquals(Double.MAX_VALUE, front.get(0).getCrowdingDistance());
        assertEquals(Double.MAX_VALUE, front.get(1).getCrowdingDistance());
    }

    @Test
    void crowdingDistanceShouldCalculatedCorrectly(){
        MyChromosome chromosome = new MyChromosome(new boolean[]{true}, mockMutation, mockCrossover);
        List<MyNSGA2Chromosome> front = new ArrayList<>();
        front.add(new MyNSGA2Chromosome(chromosome, new double[]{2.0, 0.2}));
        front.add(new MyNSGA2Chromosome(chromosome, new double[]{5.0, 0.5}));
        front.add(new MyNSGA2Chromosome(chromosome, new double[]{8.0, 0.8}));
        when(mockSizeFF.isMinimizing()).thenReturn(true);
        when(mockCoverageFF.isMinimizing()).thenReturn(false);
        List<FitnessFunction<MyChromosome>> objectives = List.of(mockSizeFF, mockCoverageFF);
        MyGeneticAlgorithm algorithm = new MyGeneticAlgorithm(mockGenerator, mockStoppingCondition, objectives, 10, mockrandom);
        algorithm.calculateCrowdingDistanceAndSort(front);
        assertEquals(2.0, front.get(2).getCrowdingDistance());
    }
    //gemini
    @Test
    void NSGA2ShouldReturnASolution(){
        MyChromosome mockChromosome = mock(MyChromosome.class);
        when(mockChromosome.getMutation()).thenReturn(mockMutation);
        when(mockChromosome.getCrossover()).thenReturn(mockCrossover);
        when(mockChromosome.getGenes()).thenReturn(new boolean[]{true});
        when(mockChromosome.copy()).thenReturn(mockChromosome);
        when(mockCrossover.apply(any(), any())).thenReturn(de.uni_passau.fim.se2.sbse.suite_minimisation.utils.Pair.of(mockChromosome, mockChromosome));
        when(mockMutation.apply(any())).thenReturn(mockChromosome);
        when(mockrandom.nextInt(anyInt())).thenReturn(0, 1, 0, 1);
        when(mockrandom.nextDouble()).thenReturn(0.5);
        when(mockGenerator.get()).thenReturn(mockChromosome);
        when(mockStoppingCondition.searchMustStop()).thenReturn(false, true);
        when(mockSizeFF.applyAsDouble(mockChromosome)).thenReturn(1.0);
        when(mockCoverageFF.applyAsDouble(mockChromosome)).thenReturn(0.5);
        when(mockSizeFF.isMinimizing()).thenReturn(true);
        when(mockCoverageFF.isMinimizing()).thenReturn(false);
        List<FitnessFunction<MyChromosome>> objectives = List.of(mockSizeFF, mockCoverageFF);
        MyGeneticAlgorithm algorithm = new MyGeneticAlgorithm(mockGenerator, mockStoppingCondition, objectives, 2, mockrandom);
        List<MyChromosome> result = algorithm.findSolution();
        assertNotNull(result);
        assertFalse(result.isEmpty());
    }

}
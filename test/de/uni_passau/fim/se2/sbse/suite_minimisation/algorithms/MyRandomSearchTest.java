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

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MyRandomSearchTest {

    private ChromosomeGenerator<MyChromosome> mockGenerator;
    private StoppingCondition mockStoppingCondition;
    private MinimizingFitnessFunction<MyChromosome> mockSizeFF;
    private MaximizingFitnessFunction<MyChromosome> mockCoverageFF;
    private MyMutation mockMutation;
    private MyCrossover mockCrossover;
    private Random mockrandom;

    @BeforeEach
    void setUp() {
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
        MyRandomSearch algorithm = new MyRandomSearch(mockGenerator, mockStoppingCondition, objectives, mockrandom);
        double[] scores = algorithm.getFitnessScores(chromosome);
        assertArrayEquals(new double[]{10.0, 0.75}, scores);
    }

    @Test
    void getFitnessScoresShouldNotifyFitnessEvaluation() {
        MyChromosome chromosome = mock(MyChromosome.class);
        when(mockSizeFF.applyAsDouble(chromosome)).thenReturn(10.0);
        when(mockCoverageFF.applyAsDouble(chromosome)).thenReturn(0.75);
        List<FitnessFunction<MyChromosome>> objectives = List.of(mockSizeFF, mockCoverageFF);
        MyRandomSearch algorithm = new MyRandomSearch(mockGenerator, mockStoppingCondition, objectives, mockrandom);
        algorithm.getFitnessScores(chromosome);
        verify(mockStoppingCondition, times(1)).notifyFitnessEvaluation();
    }

    @Test
    void shouldCorrectlyRecognizeDomination() {
        MyChromosome base = new MyChromosome(new boolean[]{true}, mockMutation, mockCrossover);
        MyNSGA2Chromosome chromosome1 = new MyNSGA2Chromosome(base, new double[]{5.0, 0.9});
        MyNSGA2Chromosome chromosome2 = new MyNSGA2Chromosome(base, new double[]{10.0, 0.5});
        List<FitnessFunction<MyChromosome>> objectives = List.of(mockSizeFF, mockCoverageFF);
        MyRandomSearch algorithm = new MyRandomSearch(mockGenerator, mockStoppingCondition, objectives, mockrandom);
        assertTrue(algorithm.dominates(chromosome1, chromosome2));
    }
    //gemini
    @Test
    void randomSearchShouldReturnASolution() {
        MyChromosome chromosome1 = mock(MyChromosome.class);
        MyChromosome chromosome2 = mock(MyChromosome.class);
        when(chromosome1.getMutation()).thenReturn(mockMutation);
        when(chromosome1.getCrossover()).thenReturn(mockCrossover);
        when(chromosome1.getGenes()).thenReturn(new boolean[]{true});
        when(chromosome2.getMutation()).thenReturn(mockMutation);
        when(chromosome2.getCrossover()).thenReturn(mockCrossover);
        when(chromosome2.getGenes()).thenReturn(new boolean[]{false});
        when(mockStoppingCondition.searchMustStop()).thenReturn(false, false, true);
        when(mockGenerator.get()).thenReturn(chromosome1, chromosome2);
        when(mockSizeFF.applyAsDouble(chromosome1)).thenReturn(5.0);
        when(mockCoverageFF.applyAsDouble(chromosome1)).thenReturn(0.8);
        when(mockSizeFF.applyAsDouble(chromosome2)).thenReturn(10.0);
        when(mockCoverageFF.applyAsDouble(chromosome2)).thenReturn(0.4);
        List<FitnessFunction<MyChromosome>> objectives = List.of(mockSizeFF, mockCoverageFF);
        MyRandomSearch algorithm = new MyRandomSearch(mockGenerator, mockStoppingCondition, objectives, mockrandom);
        List<MyChromosome> result = algorithm.findSolution();
        assertNotNull(result);
        assertEquals(1, result.size());
    }
}

package de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.MyCrossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.MyMutation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class MySizeFitnessFunctionTest {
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
    void sizeFitnessShouldReturnCorrectSize(){
        int numberTestCase = 2;
        MyChromosome myChromosome = new MyChromosome(new boolean[] {false, true}, mockMutation, mockCrossover);
        MySizeFitnessFunction fitness = new MySizeFitnessFunction(numberTestCase);
        assertEquals(0.5, fitness.applyAsDouble(myChromosome));
    }

    @Test
    void sizeFitnessShouldReturnCorrectSizeWithNoTestSelected(){
        int numberTestCase = 2;
        MyChromosome myChromosome = new MyChromosome(new boolean[] {false, false}, mockMutation, mockCrossover);
        MySizeFitnessFunction fitness = new MySizeFitnessFunction(numberTestCase);
        assertEquals(0.0, fitness.applyAsDouble(myChromosome));
    }

    @Test
    void sizeFitnessShouldReturnCorrectSizeWithALLTestSelected(){
        int numberTestCase = 2;
        MyChromosome myChromosome = new MyChromosome(new boolean[] {true, true}, mockMutation, mockCrossover);
        MySizeFitnessFunction fitness = new MySizeFitnessFunction(numberTestCase);
        assertEquals(1.0, fitness.applyAsDouble(myChromosome));
    }

}
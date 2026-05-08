package de.uni_passau.fim.se2.sbse.suite_minimisation.selection;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyNSGA2Chromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MyNSGA2Comparator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Random;

import static org.mockito.Mockito.mock;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class BinaryTournamentSelectionTest {

    public Random mockRandom;
    public MyNSGA2Comparator mockComparator;

    @BeforeEach
    void setUo(){
        mockRandom = mock(Random.class);
        mockComparator = mock(MyNSGA2Comparator.class);
    }

    @Test
    void populationShouldNotBeNull(){
        BinaryTournamentSelection selection = new BinaryTournamentSelection(mockComparator, mockRandom);
        assertThrows(NullPointerException.class, () -> selection.apply(null));
    }

    @Test
    void populationShouldNotEmpty(){
        BinaryTournamentSelection selection = new BinaryTournamentSelection(mockComparator, mockRandom);
        assertThrows(NoSuchElementException.class, () -> selection.apply(List.of()));
    }

    @Test
    void returnCorrectlyWithPopulationSizeOne(){
        BinaryTournamentSelection selection = new BinaryTournamentSelection(mockComparator, mockRandom);
        MyNSGA2Chromosome chromosome = mock(MyNSGA2Chromosome.class);
        List<MyNSGA2Chromosome> population = new ArrayList<>();
        population.add(chromosome);
        assertEquals(chromosome, selection.apply(population));
    }

    @Test
    void returnCorrectlyWithRespectToComparator(){
        BinaryTournamentSelection selection = new BinaryTournamentSelection(mockComparator, mockRandom);
        MyNSGA2Chromosome chromosome1 = mock(MyNSGA2Chromosome.class);
        MyNSGA2Chromosome chromosome2 = mock(MyNSGA2Chromosome.class);
        List<MyNSGA2Chromosome> population = new ArrayList<>();
        population.add(chromosome1);
        population.add(chromosome2);
        when(mockRandom.nextInt(2)).thenReturn(0, 1);
        when(mockComparator.compare(chromosome1, chromosome2)).thenReturn(-1);
        assertEquals(chromosome2, selection.apply(population));
    }

    @Test
    void returnCorrectlyWithRespectToComparator2(){
        BinaryTournamentSelection selection = new BinaryTournamentSelection(mockComparator, mockRandom);
        MyNSGA2Chromosome chromosome1 = mock(MyNSGA2Chromosome.class);
        MyNSGA2Chromosome chromosome2 = mock(MyNSGA2Chromosome.class);
        List<MyNSGA2Chromosome> population = new ArrayList<>();
        population.add(chromosome1);
        population.add(chromosome2);
        when(mockRandom.nextInt(2)).thenReturn(0, 1);
        when(mockComparator.compare(chromosome1, chromosome2)).thenReturn(1);
        assertEquals(chromosome1, selection.apply(population));
    }

    @Test
    void shouldNotAcceptSameIndexForParents(){
        BinaryTournamentSelection selection = new BinaryTournamentSelection(mockComparator, mockRandom);
        MyNSGA2Chromosome chromosome1 = mock(MyNSGA2Chromosome.class);
        MyNSGA2Chromosome chromosome2 = mock(MyNSGA2Chromosome.class);
        List<MyNSGA2Chromosome> population = new ArrayList<>();
        population.add(chromosome1);
        population.add(chromosome2);
        when(mockRandom.nextInt(2)).thenReturn(0,0, 1);
        when(mockComparator.compare(chromosome1, chromosome2)).thenReturn(-1);
        assertEquals(chromosome2, selection.apply(population));
    }

}
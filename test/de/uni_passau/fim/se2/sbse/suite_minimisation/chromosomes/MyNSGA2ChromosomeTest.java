package de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.MyCrossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.MyMutation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class MyNSGA2ChromosomeTest {
    private MyMutation mockMutation;
    private MyCrossover mockCrossover;

    @BeforeEach
    void setUp(){
        mockMutation = mock(MyMutation.class);
        mockCrossover = mock(MyCrossover.class);
    }

    @Test
    void constructorShouldInitializedCorrectly(){
        boolean[] genes = new boolean[]{true, false};
        double [] fitnessScores = new double[]{0.4,0.8};
        MyChromosome myChromosome = new MyChromosome(genes, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome = new MyNSGA2Chromosome(myChromosome, fitnessScores);
        assertArrayEquals(genes, nsga2Chromosome.getGenes());
        assertArrayEquals(fitnessScores, nsga2Chromosome.getFitnessScore());
    }

    @Test
    void GetAndSetRankShouldWorkCorrectly(){
        boolean[] genes = new boolean[]{true, false};
        double [] fitnessScores = new double[]{0.4,0.8};
        MyChromosome myChromosome = new MyChromosome(genes, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome = new MyNSGA2Chromosome(myChromosome, fitnessScores);
        nsga2Chromosome.setRank(0);
        assertEquals(0, nsga2Chromosome.getRank());
    }

    @Test
    void numberOfBeingDominatedShouldIncrementAndDecrementCorrectly(){
        boolean[] genes = new boolean[]{true, false};
        double [] fitnessScores = new double[]{0.4,0.8};
        MyChromosome myChromosome = new MyChromosome(genes, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome = new MyNSGA2Chromosome(myChromosome, fitnessScores);
        nsga2Chromosome.setNumberOfBeingDominated(5);
        nsga2Chromosome.incrementNumberOfBeingDominated();
        assertEquals(6, nsga2Chromosome.getNumberOfBeingDominated());
        nsga2Chromosome.decrementNumberOfBeingDominated();
        assertEquals(5, nsga2Chromosome.getNumberOfBeingDominated());
    }

    @Test
    void getAndSetCrowdingDistanceShouldWorkCorrectly(){
        boolean[] genes = new boolean[]{true, false};
        double [] fitnessScores = new double[]{0.4,0.8};
        MyChromosome myChromosome = new MyChromosome(genes, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome = new MyNSGA2Chromosome(myChromosome, fitnessScores);
        nsga2Chromosome.setCrowdingDistance(0.9);
        assertEquals(0.9, nsga2Chromosome.getCrowdingDistance());

    }

    @Test
    void getDominatedChromosomeShouldWorkCorrectly(){
        boolean[] genes = new boolean[]{true, false};
        double [] fitnessScores = new double[]{0.4,0.8};
        MyChromosome myChromosome = new MyChromosome(genes, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome = new MyNSGA2Chromosome(myChromosome, fitnessScores);
        boolean[] genesDominated = new boolean[]{true, false};
        double [] fitnessScoresDominated = new double[]{0.7,0.2};
        MyChromosome myChromosomeDominated = new MyChromosome(genesDominated, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2ChromosomeDominated = new MyNSGA2Chromosome(myChromosomeDominated, fitnessScoresDominated);
        nsga2Chromosome.getDominatedChromosomes().add(nsga2ChromosomeDominated);
        assertEquals(myChromosomeDominated, nsga2Chromosome.getDominatedChromosomes().getFirst());

    }

    @Test
    void fitnessScoresShouldReturnCorrectly(){
        boolean[] genes = new boolean[]{true, false};
        double [] fitnessScores = new double[]{0.4,0.8};
        MyChromosome myChromosome = new MyChromosome(genes, mockMutation, mockCrossover);
        MyNSGA2Chromosome nsga2Chromosome = new MyNSGA2Chromosome(myChromosome, fitnessScores);
        assertEquals(0.4, nsga2Chromosome.getSize());
        assertEquals(0.8, nsga2Chromosome.getCoverage());
    }


}
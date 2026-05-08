package de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class MyNSGA2Chromosome extends MyChromosome {
    private int rank = 0;
    private final double[] fitnessScores;
    private int numberOfBeingDominated = 0; 
    private double crowdingDistance;
    private List<MyNSGA2Chromosome> dominatedChromosomes = new ArrayList<>();
    
    public MyNSGA2Chromosome(MyChromosome chromosome, double[] fitnessScores) {
        super(chromosome.getGenes(), chromosome.getMutation(), chromosome.getCrossover());
         this.fitnessScores = Objects.requireNonNull(fitnessScores);
    }

    public double[] getFitnessScore() {return this.fitnessScores.clone(); }
    public double getSize(){ return this.fitnessScores[0]; }
    public double getCoverage(){ return this.fitnessScores[1]; }

    public int getRank() { return rank; }
    public void setRank(int rank) { this.rank = rank; }

    public int getNumberOfBeingDominated() { return numberOfBeingDominated; }
    public void setNumberOfBeingDominated(int count) { this.numberOfBeingDominated = count; }
    public void decrementNumberOfBeingDominated() { this.numberOfBeingDominated--; }
    public void incrementNumberOfBeingDominated() {this.numberOfBeingDominated ++; }

    public double getCrowdingDistance() { return crowdingDistance; }
    public void setCrowdingDistance(double distance) { this.crowdingDistance = distance; }

    public List<MyNSGA2Chromosome> getDominatedChromosomes() { return dominatedChromosomes; }
    
}

    
    
    

    
   
   


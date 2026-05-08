package de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes;

import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.Crossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.Mutation;
import java.util.Objects;

public class MyChromosome extends Chromosome<MyChromosome>{

    private final boolean[] genes;

    public MyChromosome(final boolean[] genes,
                        final Mutation<MyChromosome> mutation,
                        final Crossover<MyChromosome> crossover) {
        super(mutation, crossover); //having it in choromosome (parent) constructure
        this.genes = Objects.requireNonNull(genes); //--maybe check the null case--   
    }
    //for selfTyped class.
    @Override
    public MyChromosome self(){
        return this;
    }

    @Override
    public MyChromosome copy(){
        boolean[] copyGenes = this.genes.clone();
        MyChromosome copyChromosome = new MyChromosome(copyGenes, this.getMutation(), this.getCrossover());
        return copyChromosome;
    }

    @Override
    public boolean equals(final Object other){
        if (this == other){
            return true;
        }
        if (!(other instanceof MyChromosome)){
            return false;
        }
        MyChromosome castedOther = (MyChromosome) other;
        if (java.util.Arrays.equals(this.genes, castedOther.genes)){
            return true;
        }
        return false;
    } 

    @Override
    public int hashCode(){
        return java.util.Arrays.hashCode(this.genes);
    }
    //getter for fitness functions
    public boolean[] getGenes(){
        boolean[] copyGenes = this.genes.clone();
        return copyGenes;
    }

}
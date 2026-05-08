package de.uni_passau.fim.se2.sbse.suite_minimisation.crossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.utils.Pair;
import java.util.Random;

public final class MyCrossover implements Crossover<MyChromosome> {
    private final Random random;
    public MyCrossover (final Random random){
        this.random = random;
    }

    @Override
    public Pair<MyChromosome> apply(final MyChromosome parent1, final MyChromosome parent2){
        boolean[] genesParent1 = parent1.getGenes().clone();
        boolean[] genesParent2 = parent2.getGenes().clone();
        int pos = this.random.nextInt(genesParent1.length);
        boolean[] genesOffspring1 = new boolean[genesParent1.length];
        boolean[] genesOffspring2 = new boolean[genesParent2.length];
        System.arraycopy(genesParent1, 0, genesOffspring1, 0, pos); 
        System.arraycopy(genesParent2, pos, genesOffspring1, pos, genesParent1.length-pos); 
        System.arraycopy(genesParent2, 0, genesOffspring2, 0, pos);
        System.arraycopy(genesParent1, pos, genesOffspring2, pos, genesParent1.length-pos);
        ensureValidity(genesOffspring1);
        ensureValidity(genesOffspring2);
        MyChromosome offspring1 = new MyChromosome (genesOffspring1, parent1.getMutation(), parent1.getCrossover());
        MyChromosome offspring2 = new MyChromosome (genesOffspring2, parent2.getMutation(), parent2.getCrossover());
        return Pair.of(offspring1, offspring2);
    }
    
    private void ensureValidity(boolean[] genes) {
    for (boolean g : genes) if (g) return;
    genes[this.random.nextInt(genes.length)] = true;
    }
}

package de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.MyNSGA2Chromosome;
import java.util.Comparator;

public class MyNSGA2Comparator implements Comparator<MyNSGA2Chromosome> {
    
    @Override
    public int compare(MyNSGA2Chromosome c1, MyNSGA2Chromosome c2) {
        if (c1.getRank() != c2.getRank()) {
            return Integer.compare(c2.getRank(), c1.getRank());
        }
        return Double.compare(c1.getCrowdingDistance(), c2.getCrowdingDistance());
    }
}


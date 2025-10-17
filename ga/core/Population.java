package ga.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Population {
    private List<Chromosome> chromosomes;

    public Population(int populationSize, int geneCount) {
        chromosomes = new ArrayList<>();
        for (int i = 0; i < populationSize; i++) {
            chromosomes.add(new Chromosome(geneCount));
        }
    }

    public List<Chromosome> getChromosomes() {
        return chromosomes;
    }

    public Chromosome getBestChromosome() {
        return Collections.max(chromosomes);
    }

    public void sortByFitness() {
        Collections.sort(chromosomes);
    }
}

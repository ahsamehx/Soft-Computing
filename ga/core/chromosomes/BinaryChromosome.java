package ga.core.chromosomes;

import ga.core.Chromosome;
import ga.core.Gene;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BinaryChromosome extends Chromosome {
    private List<Gene> genes;

    public BinaryChromosome(int length) {
        genes = new ArrayList<>(length);
        initializeRandomly(length);
    }

    // Copy constructor (useful for crossover)
    public BinaryChromosome(List<Gene> genes) {
        this.genes = new ArrayList<>(genes);
    }

    private void initializeRandomly(int length) {
        Random rand = new Random();
        for (int i = 0; i < length; i++) {
            int bit = rand.nextBoolean() ? 1 : 0;
            genes.add(new Gene(bit));
        }
    }

    @Override
    public List<Gene> getGenes() {
        return genes;
    }

    public BinaryChromosome copy() {
        return new BinaryChromosome(new ArrayList<>(genes));
    }
}

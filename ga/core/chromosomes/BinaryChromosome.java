package ga.core.chromosomes;

import ga.core.Chromosome;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BinaryChromosome extends Chromosome<Integer> {

    public BinaryChromosome(List<Integer> genes) {
        super(genes);
    }

    // Create a random binary chromosome of given length
    public static BinaryChromosome randomChromosome(int length) {
        Random rand = new Random();
        List<Integer> genes = new ArrayList<>(length);
        for (int i = 0; i < length; i++) {
            genes.add(rand.nextBoolean() ? 1 : 0);
        }
        return new BinaryChromosome(genes);
    }

    @Override
    public List<Integer> getGenes() {
        return genes;
    }

    @Override
    public Chromosome<Integer> crossover(Chromosome<Integer> other) {
        Random rand = new Random();
        int crossoverPoint = rand.nextInt(genes.size());

        List<Integer> childGenes = new ArrayList<>(genes.size());
        List<Integer> otherGenes = other.getGenes();

        for (int i = 0; i < genes.size(); i++) {
            if (i < crossoverPoint)
                childGenes.add(genes.get(i));
            else
                childGenes.add(otherGenes.get(i));
        }

        return new BinaryChromosome(childGenes);
    }

    @Override
    public void mutate() {
        Random rand = new Random();
        int index = rand.nextInt(genes.size());
        genes.set(index, genes.get(index) == 0 ? 1 : 0);
    }

    @Override
    public Chromosome<Integer> copy() {
        return new BinaryChromosome(new ArrayList<>(genes));
    }
}

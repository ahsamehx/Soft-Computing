package ga.core.chromosomes;

import ga.core.Chromosome;
import java.util.*;

public class IntegerChromosome extends Chromosome<Integer> {
    private int min, max;

    public IntegerChromosome(List<Integer> genes, int min, int max) {
        super(genes);
        this.min = min; this.max = max;
    }

    @Override
    public List<Integer> getGenes() {
        return genes;
    }
    
    public static IntegerChromosome randomChromosome(int length, int min, int max) {
        Random rand = new Random();
        List<Integer> genes = new ArrayList<>();
        for (int i = 0; i < length; i++) genes.add(rand.nextInt(max - min + 1) + min);
        return new IntegerChromosome(genes, min, max);
    }

    @Override
    public Chromosome<Integer> crossover(Chromosome<Integer> other) {
        Random rand = new Random();
        int point = rand.nextInt(genes.size());
        List<Integer> newGenes = new ArrayList<>();
        for (int i = 0; i < genes.size(); i++)
            newGenes.add(i < point ? genes.get(i) : other.getGenes().get(i));
        return new IntegerChromosome(newGenes, min, max);
    }

    @Override
    public void mutate() {
        Random rand = new Random();
        int idx = rand.nextInt(genes.size());
        genes.set(idx, rand.nextInt(max - min + 1) + min);
    }

    @Override
    public Chromosome<Integer> copy() {
        return new IntegerChromosome(new ArrayList<>(genes), min, max);
    }
}

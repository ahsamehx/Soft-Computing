package ga.core.chromosomes;

import ga.core.Chromosome;
import java.util.*;

public class FloatingPointChromosome extends Chromosome<Double> {
    private double min, max;

    public FloatingPointChromosome(List<Double> genes, double min, double max) {
        super(genes);
        this.min = min; this.max = max;
    }
    
    @Override
    public List<Double> getGenes() {
        return genes;
    }

    public static FloatingPointChromosome randomChromosome(int length, double min, double max) {
        Random rand = new Random();
        List<Double> genes = new ArrayList<>();
        for (int i = 0; i < length; i++)
            genes.add(min + rand.nextDouble() * (max - min));
        return new FloatingPointChromosome(genes, min, max);
    }

    @Override
    public Chromosome<Double> crossover(Chromosome<Double> other) {
        Random rand = new Random();
        List<Double> newGenes = new ArrayList<>();
        for (int i = 0; i < genes.size(); i++)
            newGenes.add(rand.nextBoolean() ? genes.get(i) : other.getGenes().get(i));
        return new FloatingPointChromosome(newGenes, min, max);
    }

    @Override
    public void mutate() {
        Random rand = new Random();
        int idx = rand.nextInt(genes.size());
        genes.set(idx, min + rand.nextDouble() * (max - min));
    }

    @Override
    public Chromosome<Double> copy() {
        return new FloatingPointChromosome(new ArrayList<>(genes), min, max);
    }
}

package ga.core;

import java.util.List;

public abstract class Chromosome implements Comparable<Chromosome> {
    protected double fitness;

    public abstract List<Gene> getGenes();

    public double getFitness() {
        return fitness;
    }

    public void setFitness(double fitness) {
        this.fitness = fitness;
    }

    @Override
    public int compareTo(Chromosome other) {
        return Double.compare(other.fitness, this.fitness); 
    }

    @Override
    public String toString() {
        return "Fitness: " + fitness + ", Genes: " + getGenes();
    }
}

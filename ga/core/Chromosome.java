package ga.core;

import java.util.List;


public abstract class Chromosome<T> implements Comparable<Chromosome<T>> {
    protected double fitness;
    protected List<T> genes;

    public Chromosome(List<T> genes) {
        this.genes = genes;
    }
    
    public abstract List<T> getGenes();

    
    public abstract Chromosome<T> copy();

   
    public double getFitness() {
        return fitness;
    }

    public void setGenes(List<T> genes) {
        this.genes = genes;
    }

   
    public void setFitness(double fitness) {
        this.fitness = fitness;
    }

    public abstract Chromosome<T> crossover(Chromosome<T> other);

    public abstract void mutate();

   
    @Override
    public int compareTo(Chromosome<T> other) {
        return Double.compare(other.fitness, this.fitness);
    }

    @Override
    public String toString() {
        return "Fitness: " + fitness + ", Genes: " + getGenes();
    }
}

package ga.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Population<T> {
    private final List<Chromosome<T>> chromosomes = new ArrayList<>();

   
    public void addChromosome(Chromosome<T> chromosome) {
        chromosomes.add(chromosome);
    }

    public List<Chromosome<T>> getChromosomes() {
        return chromosomes;
    }

    public Chromosome<T> get(int index) {
        return chromosomes.get(index);
    }

    public int size() {
        return chromosomes.size();
    }

    public void setChromosomes(List<Chromosome<T>> newChromosomes) {
        chromosomes.clear();
        chromosomes.addAll(newChromosomes);
    }

    public Chromosome<T> getFittest() {
        return Collections.max(chromosomes);
    }

    public void sortByFitness() {
        chromosomes.sort(Collections.reverseOrder());
    }

    public Population<T> copy() {
        Population<T> copy = new Population<>();
        for (Chromosome<T> c : chromosomes) {
            copy.addChromosome(c.copy());
        }
        return copy;
    }
}

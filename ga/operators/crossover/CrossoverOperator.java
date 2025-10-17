package ga.operators.crossover;

import ga.core.Chromosome;

public interface CrossoverOperator {
    Chromosome crossover(Chromosome parent1, Chromosome parent2);
}

package ga.operators.crossover;

import java.util.List;
import ga.core.Chromosome;

public interface CrossoverOperator<T extends Chromosome<T>> {
    List<Chromosome<T>> crossover(Chromosome<T> parent1, Chromosome<T> parent2);
}

package ga.interfaces;

import ga.core.Chromosome;

public interface FitnessFunction<T> {
    double evaluate(Chromosome<T> chromosome);
}

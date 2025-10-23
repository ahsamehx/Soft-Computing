package ga.interfaces;

import ga.core.Chromosome;

public interface InfeasibilityHandler<T> {
    boolean isFeasible(Chromosome<T> chromosome);
    Chromosome<T> repair(Chromosome<T> chromosome);
}

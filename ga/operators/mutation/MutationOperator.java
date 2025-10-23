package ga.operators.mutation;

import ga.core.Chromosome;

public interface MutationOperator<T> {
    void mutate(Chromosome<T> chromosome);
}

package ga.operators.mutation;

import ga.core.Chromosome;

public interface MutationOperator {
    void mutate(Chromosome chromosome, double mutationRate);
}

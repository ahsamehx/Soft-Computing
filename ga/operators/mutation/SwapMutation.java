package ga.operators.mutation;

import ga.core.Chromosome;
import java.util.Collections;
import java.util.List;
import java.util.Random;


public class SwapMutation<T> implements MutationOperator<T> {

    private final double mutationRate;
    private final Random random = new Random();

    public SwapMutation(double mutationRate) {
        this.mutationRate = mutationRate;
    }

    @Override
    public void mutate(Chromosome<T> chromosome) {
        if (random.nextDouble() > mutationRate) return;

        List<T> genes = chromosome.getGenes();
        int index1 = random.nextInt(genes.size());
        int index2 = random.nextInt(genes.size());

        Collections.swap(genes, index1, index2);
    }
}

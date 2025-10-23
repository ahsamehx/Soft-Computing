package ga.operators.mutation;

import ga.core.Chromosome;
import java.util.List;
import java.util.Random;


public class InsertMutation<T> implements MutationOperator<T> {

    private final double mutationRate;
    private final Random random = new Random();

    public InsertMutation(double mutationRate) {
        this.mutationRate = mutationRate;
    }

    @Override
    public void mutate(Chromosome<T> chromosome) {
        if (random.nextDouble() > mutationRate) return;

        List<T> genes = chromosome.getGenes();
        int fromIndex = random.nextInt(genes.size());
        int toIndex = random.nextInt(genes.size());

        T gene = genes.remove(fromIndex);
        genes.add(toIndex, gene);
    }
}

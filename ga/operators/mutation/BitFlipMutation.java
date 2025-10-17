package ga.operators.mutation;

import ga.core.Chromosome;
import ga.core.Gene;
import ga.core.chromosomes.BinaryChromosome;
import java.util.Random;

public class BitFlipMutation implements MutationOperator {
    private final Random random = new Random();

    @Override
    public void mutate(Chromosome chromosome, double mutationRate) {
        if (!(chromosome instanceof BinaryChromosome)) {
            throw new IllegalArgumentException("BitFlipMutation only supports BinaryChromosome");
        }

        BinaryChromosome binary = (BinaryChromosome) chromosome;
        for (Gene gene : binary.getGenes()) {
            if (random.nextDouble() < mutationRate) {
                int current = (int) gene.getValue();
                gene.setValue(current == 0 ? 1 : 0);
            }
        }
    }
}

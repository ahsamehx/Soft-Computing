package ga.operators.crossover;

import ga.core.Chromosome;
import java.util.*;

/**
 * Single-point crossover for any Chromosome type.
 */
public class SinglePointCrossover<T extends Chromosome<T>> implements CrossoverOperator<T> {
    private final Random random = new Random();

    @Override
    public List<T> crossover(T parent1, T parent2) {
        int length = parent1.getGenes().size();
        int crossoverPoint = random.nextInt(length);

        List<Object> child1Genes = new ArrayList<>();
        List<Object> child2Genes = new ArrayList<>();

        for (int i = 0; i < length; i++) {
            if (i < crossoverPoint) {
                child1Genes.add(parent1.getGenes().get(i));
                child2Genes.add(parent2.getGenes().get(i));
            } else {
                child1Genes.add(parent2.getGenes().get(i));
                child2Genes.add(parent1.getGenes().get(i));
            }
        }

        // Recreate children using reflection (assuming a constructor accepting List<T>)
        try {
            @SuppressWarnings("unchecked")
            T child1 = (T) parent1.getClass()
                    .getConstructor(List.class)
                    .newInstance(new ArrayList<>(child1Genes));
            @SuppressWarnings("unchecked")
            T child2 = (T) parent2.getClass()
                    .getConstructor(List.class)
                    .newInstance(new ArrayList<>(child2Genes));

            return Arrays.asList(child1, child2);
        } catch (Exception e) {
            throw new RuntimeException("Error creating offspring in SinglePointCrossover", e);
        }
    }
}

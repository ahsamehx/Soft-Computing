package ga.operators.crossover;

import ga.core.Chromosome;
import ga.utils.RandomUtils;
import java.util.*;

public class OrderCrossover<T extends Chromosome<T>> implements CrossoverOperator<T> {

    @Override
    public List<Chromosome<T>> crossover(Chromosome<T> parent1, Chromosome<T> parent2) {
        int size = parent1.getGenes().size();
        Random random = RandomUtils.getInstance();

        int point1 = random.nextInt(size);
        int point2 = random.nextInt(size);

        if (point1 > point2) {
            int temp = point1;
            point1 = point2;
            point2 = temp;
        }

        List<T> child1Genes = new ArrayList<>(Collections.nCopies(size, null));
        List<T> child2Genes = new ArrayList<>(Collections.nCopies(size, null));

        for (int i = point1; i <= point2; i++) {
            child1Genes.set(i, parent1.getGenes().get(i));
            child2Genes.set(i, parent2.getGenes().get(i));
        }

        fillRemainingGenes(child1Genes, parent2, point2);
        fillRemainingGenes(child2Genes, parent1, point2);

        Chromosome<T> child1 = parent1.copy();
        Chromosome<T> child2 = parent2.copy();

        child1.setGenes(child1Genes);
        child2.setGenes(child2Genes);

        return Arrays.asList(child1, child2);
    }

    private void fillRemainingGenes(List<T> childGenes, Chromosome<T> donorParent, int point2) {
        int size = donorParent.getGenes().size();
        Set<T> existingGenes = new HashSet<>(childGenes);
        int currentIndex = (point2 + 1) % size;

        for (T gene : donorParent.getGenes()) {
            if (!existingGenes.contains(gene)) {
                while (childGenes.get(currentIndex) != null) {
                    currentIndex = (currentIndex + 1) % size;
                }
                childGenes.set(currentIndex, gene);
                existingGenes.add(gene);
            }
        }
    }

    public String getName() {
        return "Order Crossover (OX)";
    }
}

package ga.operators.crossover;

import ga.core.Chromosome;
import ga.core.Gene;
import ga.core.chromosomes.BinaryChromosome;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TwoPointCrossover implements CrossoverOperator {
    private final Random random = new Random();

    @Override
    public Chromosome crossover(Chromosome p1, Chromosome p2) {
        if (!(p1 instanceof BinaryChromosome) || !(p2 instanceof BinaryChromosome)) {
            throw new IllegalArgumentException("TwoPointCrossover only supports BinaryChromosome");
        }

        BinaryChromosome parent1 = (BinaryChromosome) p1;
        BinaryChromosome parent2 = (BinaryChromosome) p2;

        int length = parent1.getGenes().size();
        int point1 = random.nextInt(length);
        int point2 = random.nextInt(length);
        if (point1 > point2) { int temp = point1; point1 = point2; point2 = temp; }

        List<Gene> offspringGenes = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            if (i < point1 || i > point2)
                offspringGenes.add(parent1.getGenes().get(i));
            else
                offspringGenes.add(parent2.getGenes().get(i));
        }

        return new BinaryChromosome(offspringGenes);
    }
}

package ga.operators.crossover;

import ga.core.Chromosome;
import ga.core.Gene;
import ga.core.chromosomes.BinaryChromosome;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SinglePointCrossover implements CrossoverOperator {
    private final Random random = new Random();

    @Override
    public Chromosome crossover(Chromosome p1, Chromosome p2) {
        if (!(p1 instanceof BinaryChromosome) || !(p2 instanceof BinaryChromosome)) {
            throw new IllegalArgumentException("SinglePointCrossover only supports BinaryChromosome");
        }

        BinaryChromosome parent1 = (BinaryChromosome) p1;
        BinaryChromosome parent2 = (BinaryChromosome) p2;

        int length = parent1.getGenes().size();
        int crossoverPoint = random.nextInt(length);

        List<Gene> offspringGenes = new ArrayList<>();
        for (int i = 0; i < length; i++) {
            if (i < crossoverPoint)
                offspringGenes.add(parent1.getGenes().get(i));
            else
                offspringGenes.add(parent2.getGenes().get(i));
        }

    return new BinaryChromosome(offspringGenes);
}

}

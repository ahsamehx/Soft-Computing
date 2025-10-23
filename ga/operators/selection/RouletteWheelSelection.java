package ga.operators.selection;

import ga.core.Chromosome;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class RouletteWheelSelection<T> implements SelectionOperator<T> {

    private final Random random = new Random();

    @Override
    public List<Chromosome<T>> select(List<Chromosome<T>> population, int numParents) {
        List<Chromosome<T>> selected = new ArrayList<>();
        double totalFitness = population.stream().mapToDouble(Chromosome::getFitness).sum();

        for (int i = 0; i < numParents; i++) {
            double rand = random.nextDouble() * totalFitness;
            double cumulative = 0.0;

            for (Chromosome<T> chromosome : population) {
                cumulative += chromosome.getFitness();
                if (cumulative >= rand) {
                    selected.add(chromosome);
                    break;
                }
            }
        }
        return selected;
    }
}

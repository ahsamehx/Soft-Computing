package models.gym;

import ga.core.Chromosome;
import java.util.*;

public class GymWorkoutChromosome extends Chromosome<String> {
    private static final String[] EXERCISES = {
        "Chest", "Back", "Legs", "Arms", "Shoulders", "Cardio", "Rest"
    };

    public GymWorkoutChromosome(List<String> genes) {
        super(genes);
    }

    public static GymWorkoutChromosome randomChromosome() {
        List<String> genes = new ArrayList<>();
        Random rand = new Random();
        for (int i = 0; i < 7; i++)
            genes.add(EXERCISES[rand.nextInt(EXERCISES.length)]);
        return new GymWorkoutChromosome(genes);
    }

    @Override
    public List<String> getGenes() {
        return genes;
    }

    @Override
    public Chromosome<String> crossover(Chromosome<String> other) {
        Random rand = new Random();
        int point = rand.nextInt(genes.size());
        List<String> newGenes = new ArrayList<>();
        for (int i = 0; i < genes.size(); i++)
            newGenes.add(i < point ? genes.get(i) : other.getGenes().get(i));
        return new GymWorkoutChromosome(newGenes);
    }

    @Override
    public void mutate() {
        Random rand = new Random();
        int index = rand.nextInt(genes.size());
        genes.set(index, EXERCISES[rand.nextInt(EXERCISES.length)]);
    }

    @Override
    public Chromosome<String> copy() {
        return new GymWorkoutChromosome(new ArrayList<>(genes));
    }
}

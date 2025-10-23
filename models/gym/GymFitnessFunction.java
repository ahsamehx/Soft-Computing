package models.gym;

import ga.core.Chromosome;
import ga.interfaces.FitnessFunction;
import java.util.*;

public class GymFitnessFunction implements FitnessFunction<String> {
    @Override
    public double evaluate(Chromosome<String> chromosome) {
        List<String> plan = chromosome.getGenes();
        Set<String> unique = new HashSet<>(plan);

        double score = 0;
        if (unique.containsAll(Arrays.asList("Chest", "Back", "Legs", "Arms", "Shoulders", "Cardio")))
            score += 60; // All muscles covered

        if (plan.contains("Rest")) score += 20;
        score += 10; // base bonus

        for (int i = 0; i < plan.size() - 1; i++) {
            if (plan.get(i).equals(plan.get(i + 1)) && !plan.get(i).equals("Rest"))
                score -= 10;
        }

        for (String muscle : Arrays.asList("Chest", "Back", "Legs", "Arms", "Shoulders", "Cardio")) {
            if (!plan.contains(muscle)) score -= 10;
        }

        return score;
    }
}

package ga.core;

import ga.interfaces.FitnessFunction;
import ga.operators.selection.SelectionOperator;
import ga.operators.crossover.CrossoverOperator;
import ga.operators.mutation.MutationOperator;
import ga.operators.replacement.ReplacementOperator;

import java.util.ArrayList;
import java.util.List;

/**
 * Main Genetic Algorithm Engine
 * 
 * Orchestrates the GA process:
 *  1. Evaluate fitness
 *  2. Select parents
 *  3. Apply crossover
 *  4. Apply mutation
 *  5. Replace old population
 */
public class GeneticAlgorithm {

    private Population population;
    private final FitnessFunction fitnessFunction;
    private final SelectionOperator selectionOperator;
    private final CrossoverOperator crossoverOperator;
    private final MutationOperator mutationOperator;
    private final ReplacementOperator replacementOperator;

    private final double crossoverRate;
    private final double mutationRate;
    private final int generations;

    public GeneticAlgorithm(
            Population initialPopulation,
            FitnessFunction fitnessFunction,
            SelectionOperator selectionOperator,
            CrossoverOperator crossoverOperator,
            MutationOperator mutationOperator,
            ReplacementOperator replacementOperator,
            double crossoverRate,
            double mutationRate,
            int generations) {

        this.population = initialPopulation;
        this.fitnessFunction = fitnessFunction;
        this.selectionOperator = selectionOperator;
        this.crossoverOperator = crossoverOperator;
        this.mutationOperator = mutationOperator;
        this.replacementOperator = replacementOperator;
        this.crossoverRate = crossoverRate;
        this.mutationRate = mutationRate;
        this.generations = generations;
    }

    /** Main GA loop */
    public void run() {
        evaluatePopulation();

        for (int gen = 0; gen < generations; gen++) {
            List<Chromosome> offspring = new ArrayList<>();

            // --- Selection + Crossover ---
            while (offspring.size() < population.size()) {
                Chromosome parent1 = selectionOperator.select(population);
                Chromosome parent2 = selectionOperator.select(population);

                Chromosome child;
                if (Math.random() < crossoverRate) {
                    child = crossoverOperator.crossover(parent1, parent2);
                } else {
                    child = parent1.copy(); // assume Chromosome has copy() method
                }

                // --- Mutation ---
                mutationOperator.mutate(child, mutationRate);
                offspring.add(child);
            }

            // --- Evaluate new generation ---
            offspring.forEach(c -> c.setFitness(fitnessFunction.evaluate(c)));

            // --- Replacement ---
            population = replacementOperator.replace(population, offspring);

            // --- Log best result ---
            Chromosome best = population.getFittest();
            System.out.println("Generation " + gen + " | Best Fitness: " + best.getFitness());
        }
    }

    /** Calculates and sets fitness for all individuals */
    private void evaluatePopulation() {
        for (Chromosome c : population.getChromosomes()) {
            c.setFitness(fitnessFunction.evaluate(c));
        }
    }

    public Chromosome getBestChromosome() {
        return population.getFittest();
    }
}

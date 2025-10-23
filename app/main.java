package app;

import ga.core.*;
import ga.operators.selection.*;
import ga.operators.crossover.*;
import ga.operators.mutation.*;
import ga.operators.replacement.*;
import models.gym.*;

public class Main {
    public static void main(String[] args) {
        int populationSize = 20;
        int generations = 50;
        double mutationRate = 0.2;
        double crossoverRate = 0.8;

        Population<GymWorkoutChromosome> population = new Population<>();
        for (int i = 0; i < populationSize; i++) {
            population.addChromosome(GymWorkoutChromosome.randomChromosome());
        }

        SelectionOperator<GymWorkoutChromosome> selection = new TournamentSelection<>(3);
        CrossoverOperator<GymWorkoutChromosome> crossover = new OrderCrossover<>(crossoverRate);
        MutationOperator<GymWorkoutChromosome> mutation = new SwapMutation<>(mutationRate);
        ReplacementOperator<GymWorkoutChromosome> replacement = new ElitismReplacement<>();

        GeneticAlgorithm<GymWorkoutChromosome> ga = new GeneticAlgorithm<>(
            population,
            new GymFitnessFunction(),
            new GymInfeasibilityHandler(),
            selection,
            crossover,
            mutation,
            replacement
        );

        for (int gen = 0; gen < generations; gen++) {
            ga.evaluate();
            GymWorkoutChromosome fittest = ga.getPopulation().getFittest();

            System.out.println("Generation " + gen + " | Best Fitness: " + fittest.getFitness());
            System.out.println("  → Best Chromosome: " + fittest);
            ga.evolve();
        }

        GymWorkoutChromosome best = ga.getPopulation().getFittest();
        System.out.println("\n=== Final Best Solution ===");
        System.out.println("Best Chromosome: " + best);
        System.out.println("Fitness: " + best.getFitness());
    }
}

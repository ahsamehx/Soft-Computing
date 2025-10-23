package ga.core;

import ga.core.chromosomes.*;
import ga.interfaces.*;
import ga.operators.selection.*;
import ga.operators.crossover.*;
import ga.operators.mutation.*;
import ga.operators.replacement.*;
import java.util.*;

public class GeneticAlgorithm<T> {
    private Population<T> population;
    private FitnessFunction<T> fitnessFunction;
    private InfeasibilityHandler<T> infeasibilityHandler;
    private SelectionOperator<T> selection;
    private CrossoverOperator<T> crossover;
    private MutationOperator<T> mutation;
    private ReplacementOperator<T> replacement;

    public GeneticAlgorithm(Population<T> pop, FitnessFunction<T> fit, InfeasibilityHandler<T> inf,
                            SelectionOperator<T> sel, CrossoverOperator<T> cross,
                            MutationOperator<T> mut, ReplacementOperator<T> rep) {
        this.population = pop;
        this.fitnessFunction = fit;
        this.infeasibilityHandler = inf;
        this.selection = sel;
        this.crossover = cross;
        this.mutation = mut;
        this.replacement = rep;
    }

    public void evaluate() {
        for (Chromosome<T> c : population.getChromosomes()) {
            if (!infeasibilityHandler.isFeasible(c))
                c = infeasibilityHandler.repair(c);
            c.setFitness(fitnessFunction.evaluate(c));
        }
    }

    public void evolve() {
        List<Chromosome<T>> newPop = replacement.replace(population, selection, crossover, mutation);
        population = new Population<>();
        newPop.forEach(population::addChromosome);
    }

    public Population<T> getPopulation() { return population; }
}

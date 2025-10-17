package ga.interfaces;

import ga.core.Chromosome;

public interface FitnessFunction {
    double evaluate(Chromosome chromosome);
}
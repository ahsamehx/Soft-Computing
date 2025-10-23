package ga.operators.replacement;

import ga.core.Chromosome;
import ga.core.Population;

import java.util.List;


public interface ReplacementOperator<T extends Chromosome<?>> {
    Population<T> replace(Population<T> oldPop, List<T> offspring);
}

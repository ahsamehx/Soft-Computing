package ga.operators.selection;

import ga.core.Chromosome;
import java.util.List;

public interface SelectionOperator<T> {
    List<Chromosome<T>> select(List<Chromosome<T>> population, int numParents);
}

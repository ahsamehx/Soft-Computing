package ga.operators.replacement;

import ga.core.Population;
import ga.core.Chromosome;

import java.util.List;


public class GenerationalReplacement<T extends Chromosome<T>> implements ReplacementOperator<T> {

    @Override
    public Population<T> replace(Population<T> oldPop, List<T> offspring) {
        Population<T> newPop = new Population<>();
        offspring.forEach(newPop::addChromosome);

        if (newPop.size() > oldPop.size()) {
        newPop.setChromosomes(newPop.getChromosomes().subList(0, oldPop.size()));
        }
        return newPop;
    }
}

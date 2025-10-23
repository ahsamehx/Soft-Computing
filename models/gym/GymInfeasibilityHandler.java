package models.gym;

import ga.core.Chromosome;
import ga.interfaces.InfeasibilityHandler;
import java.util.*;

public class GymInfeasibilityHandler implements InfeasibilityHandler<String> {
    @Override
    public boolean isFeasible(Chromosome<String> chromosome) {
        return chromosome.getGenes().size() == 7;
    }

    @Override
    public Chromosome<String> repair(Chromosome<String> chromosome) {
        List<String> genes = chromosome.getGenes();
        while (genes.size() < 7) genes.add("Rest");
        while (genes.size() > 7) genes.remove(genes.size() - 1);
        return chromosome;
    }
}

package ga.operators.selection;

import ga.core.Chromosome;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class TournamentSelection<T> implements SelectionOperator<T> {

    private final int tournamentSize;
    private final Random random = new Random();

    public TournamentSelection(int tournamentSize) {
        this.tournamentSize = tournamentSize;
    }

    @Override
    public List<Chromosome<T>> select(List<Chromosome<T>> population, int numParents) {
        List<Chromosome<T>> selected = new ArrayList<>();

        for (int i = 0; i < numParents; i++) {
            List<Chromosome<T>> tournament = new ArrayList<>();

            for (int j = 0; j < tournamentSize; j++) {
                Chromosome<T> candidate = population.get(random.nextInt(population.size()));
                tournament.add(candidate);
            }

            Chromosome<T> best = tournament.stream()
                    .max((a, b) -> Double.compare(a.getFitness(), b.getFitness()))
                    .orElse(tournament.get(0));

            selected.add(best);
        }

        return selected;
    }
}

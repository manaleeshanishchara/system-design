package streams.MixedExamples;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import streams.common.Check;

/*
 * Sort a map by its values: return the player names from highest score to
 * lowest. Players with the same score go in alphabetical order.
 *
 * Example: {Asha=50, Ravi=80} -> [Ravi, Asha]
 */
public class Q29RankPlayers {

    static List<String> rank(Map<String, Integer> scores) {
        // TODO: write logic using streams
        return scores.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()))
                        .map(Map.Entry::getKey)
                        .toList();


    }

    public static void main(String[] args) {
        Check.check(List.of("Ravi", "Asha", "Diya"), rank(Map.of("Asha", 50, "Ravi", 80, "Diya", 20)));
        Check.check(List.of("Asha", "Diya", "Ravi"), rank(Map.of("Ravi", 10, "Diya", 10, "Asha", 10)));
    }
}

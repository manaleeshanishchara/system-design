package streams.Level4Collect;

import java.util.List;
import java.util.stream.Collectors;

import streams.common.Check;

/*
 * Join the names into one String, separated by a comma and a space, with
 * square brackets around it.
 *
 * Example: [Asha, Ravi] -> "[Asha, Ravi]"
 */
public class Q13JoinNames {

    static String joinNames(List<String> names) {
        // TODO: write logic using streams
        String joinedNames = names.stream()
                                  .collect(Collectors.joining(", ", "[", "]"));
        return joinedNames;
    }

    public static void main(String[] args) {
        Check.check("[Asha, Ravi, Diya]", joinNames(List.of("Asha", "Ravi", "Diya")));
        Check.check("[Asha]", joinNames(List.of("Asha")));
        Check.check("[]", joinNames(List.of()));
    }
}

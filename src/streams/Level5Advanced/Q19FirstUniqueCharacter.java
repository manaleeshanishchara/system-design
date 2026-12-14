package streams.Level5Advanced;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import streams.common.Check;

/*
 * Return the first character that appears only once. Return an empty Optional
 * if there is none.
 *
 * Example: "swiss" -> Optional[w]
 */
public class Q19FirstUniqueCharacter {

    static Optional<Character> firstUniqueCharacter(String text) {
        // TODO: write logic using streams
        Optional<Character> firstUnique = text.chars()
                                                .mapToObj(c -> (char) c)
                                                .collect(
                                                    Collectors.groupingBy(
                                                        c -> c,
                                                        LinkedHashMap::new,
                                                        Collectors.counting()
                                                    )
                                                ).entrySet()
                                                .stream()
                                                .filter(e -> e.getValue() == 1)
                                                .map(Map.Entry::getKey)
                                                .findFirst();
        return firstUnique;
    }

    public static void main(String[] args) {
        Check.check(Optional.of('w'), firstUniqueCharacter("swiss"));
        Check.check(Optional.of('b'), firstUniqueCharacter("abac"));
        Check.check(Optional.empty(), firstUniqueCharacter("aabb"));
        Check.check(Optional.empty(), firstUniqueCharacter(""));
    }
}

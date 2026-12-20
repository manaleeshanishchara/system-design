package streams.MixedExamples;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

import streams.common.Check;

/*
 * Put words made of the same letters into the same group. Keep the groups and
 * the words in the order they first appear.
 *
 * Example: [eat, tea, tan, ate, nat] -> [[eat, tea, ate], [tan, nat]]
 */
public class Q26GroupAnagrams {

    static List<List<String>> groupAnagrams(List<String> words) {
        // TODO: write logic using streams
        return new ArrayList<>(
            words.stream()
                .collect(Collectors.groupingBy(
                    word -> {
                        char[] chars = word.toCharArray();
                        Arrays.sort(chars);
                        return new String(chars);
                    },
                    LinkedHashMap::new,
                    Collectors.toList()
                )).values()
        );
    }

    public static void main(String[] args) {
        Check.check(
                List.of(List.of("eat", "tea", "ate"), List.of("tan", "nat"), List.of("bat")),
                groupAnagrams(List.of("eat", "tea", "tan", "ate", "nat", "bat")));
        Check.check(List.of(), groupAnagrams(List.of()));
    }
}

package streams.Level3Reduce;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import streams.common.Check;

/*
 * Return the longest word. If two words tie, return the one that comes first.
 * Return an empty Optional for an empty list.
 *
 * Example: [hi, hello, world] -> Optional[hello]
 */
public class Q11LongestWord {

    static Optional<String> longestWord(List<String> words) {
        // TODO: write logic using streams
        Optional<String> longestWord = words.stream()
                                            .reduce((a, b) -> a.length() >= b.length() ? a : b);

        Optional<String> logestWord2 = words.stream()
                                        .max(Comparator.comparingInt(String::length));
                                            
        return longestWord;
    }

    public static void main(String[] args) {
        Check.check(Optional.of("hello"), longestWord(List.of("hi", "hello", "world")));
        Check.check(Optional.of("java"), longestWord(List.of("java")));
        Check.check(Optional.empty(), longestWord(List.of()));
    }
}

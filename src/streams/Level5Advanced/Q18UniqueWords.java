package streams.Level5Advanced;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import streams.common.Check;

/*
 * Return every different word used in the sentences, in lower case and
 * alphabetical order.
 *
 * Example: ["Java is fun", "java is fast"] -> [fast, fun, is, java]
 */
public class Q18UniqueWords {

    static List<String> uniqueWords(List<String> sentences) {
        // TODO: write logic using streams
        List<String> uniqueWords = sentences.stream()
                                    .flatMap(s -> Arrays.stream(s.split("\\s+")))
                                    .filter(n -> !n.isEmpty())
                                    .map(String::toLowerCase)
                                    .distinct()
                                    .sorted()
                                    .toList();


        return uniqueWords;
    }

    public static void main(String[] args) {
        Check.check(List.of("fast", "fun", "is", "java"), uniqueWords(List.of("Java is fun", "java is fast")));
        Check.check(List.of("hello"), uniqueWords(List.of("Hello hello HELLO")));
    }
}

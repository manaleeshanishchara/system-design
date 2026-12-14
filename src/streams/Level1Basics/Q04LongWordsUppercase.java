package streams.Level1Basics;

import java.util.List;
import java.util.stream.Stream;

import streams.common.Check;

/*
 * Keep only the words with more than 3 letters and return them in upper case.
 *
 * Example: [java, is, fun, stream] -> [JAVA, STREAM]
 */
public class Q04LongWordsUppercase {

    static List<String> longWordsUppercase(List<String> words) {
        // TODO: write logic using streams
        List<String> wordsToUppercase = words.stream()
                                            .filter(n -> n.length() > 3)          
                                            .map(n -> n.toUpperCase())
                                            .toList();
        return wordsToUppercase;
    }

    public static void main(String[] args) {
        Check.check(List.of("JAVA", "STREAM"), longWordsUppercase(List.of("java", "is", "fun", "stream")));
        Check.check(List.of(), longWordsUppercase(List.of("a", "to", "the")));
    }
}

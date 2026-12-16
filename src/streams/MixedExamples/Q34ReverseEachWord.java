package streams.MixedExamples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.Check;

/*
 * Reverse every word but keep the words in the same order.
 *
 * Example: "java is fun" -> "avaj si nuf"
 */
public class Q34ReverseEachWord {

    static String reverseEachWord(String sentence) {
        // TODO: write logic using streams
        return Arrays.stream(sentence.split(" "))
                .map(word -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));
            
    }

    public static void main(String[] args) {
        Check.check("avaj si nuf", reverseEachWord("java is fun"));
        Check.check("olleh", reverseEachWord("hello"));
        Check.check("", reverseEachWord(""));
    }
}

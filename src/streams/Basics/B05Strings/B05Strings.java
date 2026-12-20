package streams.Basics.B05Strings;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.*;

/*
 * String holds text. It never changes: every method returns a NEW String.
 * Compare text with equals, not ==.
 *
 * Write each method yourself, then run main to check it. The answer is in the
 * comment above the method.
 */
public class B05Strings {

    // 1. length
    // Count the characters, including spaces.
    // "Hello Java" -> 10
    //
    // Answer:
    // return text.length();
    static int countCharacters(String text) {
        // TODO: write your code
        return text.length();
    }

    // 2. charAt
    // Return the last character.
    // "Java" -> a
    //
    // Answer:
    // return text.charAt(text.length() - 1);
    static char lastCharacter(String text) {
        // TODO: write your code
        return text.charAt(text.length() - 1);
    }

    // 3. substring
    // Return the first 3 characters. The end position is not included.
    // "Hello" -> "Hel"
    //
    // Answer:
    // return text.substring(0, 3);
    static String firstThree(String text) {
        // TODO: write your code
        return text.substring(0, 3);
    }

    // 4. split
    // Cut the sentence into words. There may be extra spaces between them.
    // "java is fun" -> [java, is, fun]
    //
    // Answer:
    // return sentence.split("\\s+");
    static String[] toWords(String sentence) {
        // TODO: write your code
        return sentence.split("\\s+");
    }

    // 5. join
    // Join the words with a dash between them.
    // [a, b, c] -> "a-b-c"
    //
    // Answer:
    // return String.join("-", words);
    static String joinWithDash(List<String> words) {
        // TODO: write your code
        return String.join("-", words);
    }

    // 6. contains
    // Is the word "Java" inside the text? Upper and lower case must match.
    // "Hello Java" -> true
    //
    // Answer:
    // return text.contains("Java");
    static boolean mentionsJava(String text) {
        // TODO: write your code
        return text.contains(text);
    }

    // 7. replace
    // Replace every space with a dash.
    // "java is fun" -> "java-is-fun"
    //
    // Answer:
    // return text.replace(" ", "-");
    static String spacesToDashes(String text) {
        // TODO: write your code
        return text.replace(" ", "-");
    }

    // 8. isBlank
    // Is the text empty, or only spaces?
    // " " -> true
    //
    // Answer:
    // return text.isBlank();
    static boolean hasNoText(String text) {
        // TODO: write your code
        return false;
    }

    // 9. strip
    // Remove the spaces from both ends.
    // " Asha " -> "Asha"
    //
    // Answer:
    // return text.strip();
    static String removeOuterSpaces(String text) {
        // TODO: write your code
        return text.strip();
    }

    // 10. repeat
    // Return the text repeated the given number of times.
    // "ab", 3 -> "ababab"
    //
    // Answer:
    // return text.repeat(times);
    static String repeatText(String text, int times) {
        // TODO: write your code
        return text.repeat(times);
    }

    public static void main(String[] args) {
        System.out.println("\n1. length");
        Check.check(10, countCharacters("Hello Java"));

        System.out.println("\n2. charAt");
        Check.check('a', lastCharacter("Java"));

        System.out.println("\n3. substring");
        Check.check("Hel", firstThree("Hello"));

        System.out.println("\n4. split");
        Check.check("[java, is, fun]", Arrays.toString(toWords("java  is fun")));

        System.out.println("\n5. join");
        Check.check("a-b-c", joinWithDash(List.of("a", "b", "c")));

        System.out.println("\n6. contains");
        Check.check(List.of(true, false), List.of(mentionsJava("Hello Java"), mentionsJava("Hello World")));

        System.out.println("\n7. replace");
        Check.check("java-is-fun", spacesToDashes("java is fun"));

        System.out.println("\n8. isBlank");
        Check.check(List.of(true, true, false), List.of(hasNoText("   "), hasNoText(""), hasNoText("hi")));

        System.out.println("\n9. strip");
        Check.check("Asha", removeOuterSpaces("  Asha  "));

        System.out.println("\n10. repeat");
        Check.check("ababab", repeatText("ab", 3));
    }
}

package streams.Level1Basics;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import streams.common.Check;

/*
 * Return the names that start with the given letter, ignoring upper/lower
 * case.
 *
 * Example: [Asha, ravi, amit], 'a' -> [Asha, amit]
 */
public class Q03NamesStartingWith {

    static List<String> namesStartingWith(List<String> names, char letter) {
        // TODO: write logic using streams
        List<String> nameStartWith = names.stream()
                                            .filter(n -> n!=null && !n.isEmpty())
                                            .filter(n -> Character.toLowerCase(n.charAt(0)) == Character.toLowerCase(letter))
                                            .toList();
        
        return nameStartWith;
    }

    public static void main(String[] args) {
        Check.check(List.of("Asha", "amit"), namesStartingWith(List.of("Asha", "Ravi", "amit", "Diya"), 'a'));
        Check.check(List.of("ravi"), namesStartingWith(List.of("Asha", "ravi"), 'R'));
        Check.check(List.of(), namesStartingWith(List.of("", "Diya"), 'z'));
    }
}

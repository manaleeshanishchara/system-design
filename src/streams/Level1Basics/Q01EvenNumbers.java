package streams.Level1Basics;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import streams.common.Check;

/*
 * Return only the even numbers, in the same order.
 *
 * Example: [1, 2, 3, 4] -> [2, 4]
 */
public class Q01EvenNumbers {

    static List<Integer> evenNumbers(List<Integer> numbers) {
        // TODO: write logic using streams
        List<Integer> evenNumbers = numbers.stream()
                                            .filter(n -> n%2 ==0)
                                            .collect(Collectors.toList());
        return evenNumbers;
    }

    public static void main(String[] args) {
        Check.check(List.of(2, 4, 6), evenNumbers(List.of(1, 2, 3, 4, 5, 6)));
        Check.check(List.of(-4, 0), evenNumbers(List.of(-4, -3, 0)));
        Check.check(List.of(), evenNumbers(List.of(1, 3, 5)));
    }
}

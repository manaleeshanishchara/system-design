package streams.Level1Basics;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import streams.common.Check;

/*
 * Return the square of every number.
 *
 * Example: [1, 2, 3] -> [1, 4, 9]
 */
public class Q02SquareNumbers {

    static List<Integer> squares(List<Integer> numbers) {
        // TODO: write logic using streams
        List<Integer> squares = numbers.stream().map(n -> n*n).collect(Collectors.toList());
        return squares;
    }

    public static void main(String[] args) {
        Check.check(List.of(1, 4, 9, 16), squares(List.of(1, 2, 3, 4)));
        Check.check(List.of(25, 0), squares(List.of(-5, 0)));
        Check.check(List.of(), squares(List.of()));
    }
}

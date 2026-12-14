package streams.Level3Reduce;

import java.util.List;

import streams.common.Check;

/*
 * Return the sum of all the numbers. The sum of an empty list is 0.
 *
 * Example: [1, 2, 3] -> 6
 */
public class Q09SumOfNumbers {

    static int sum(List<Integer> numbers) {
        // TODO: write logic using streams
        int sum = numbers.stream()
                         .reduce(0, (a,b) -> a+b);

        return sum;
    }

    public static void main(String[] args) {
        Check.check(15, sum(List.of(1, 2, 3, 4, 5)));
        Check.check(-2, sum(List.of(-5, 3)));
        Check.check(0, sum(List.of()));
    }
}

package streams.Level3Reduce;

import java.util.List;

import streams.common.Check;

/*
 * Multiply all the numbers together. The product of an empty list is 1.
 *
 * Example: [2, 3, 4] -> 24
 */
public class Q10ProductOfNumbers {

    static int product(List<Integer> numbers) {
        // TODO: write logic using streams
        int product = numbers.stream()
                                .reduce(1, (a,b) -> a*b);
        return product;
    }

    public static void main(String[] args) {
        Check.check(24, product(List.of(2, 3, 4)));
        Check.check(-10, product(List.of(-2, 5)));
        Check.check(1, product(List.of()));
    }
}

package streams.MixedExamples;

import java.util.IntSummaryStatistics;
import java.util.List;

import streams.common.Check;

/*
 * Get the count, sum, min, max and average of the marks in one go.
 *
 * Example: [40, 90, 80] -> count 3, sum 210, min 40, max 90, average 70.0
 */
public class Q24MarksSummary {

    static IntSummaryStatistics summary(List<Integer> marks) {
        return marks.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();
    }

    public static void main(String[] args) {
        IntSummaryStatistics stats = summary(List.of(40, 90, 80));

        Check.check(3L, stats.getCount());
        Check.check(210L, stats.getSum());
        Check.check(40, stats.getMin());
        Check.check(90, stats.getMax());
        Check.check(70.0, stats.getAverage());
    }
}

package streams.MixedExamples;

import java.util.List;

import streams.common.Check;

/*
 * Ask yes/no questions about a list of marks: did everyone pass (40 or more),
 * did anyone score 100, and is no mark negative?
 *
 * Example: [90, 100, 45] -> everyone passed: true, anyone got 100: true
 */
public class Q21MatchChecks {

    static boolean everyonePassed(List<Integer> marks) {
        // TODO: write logic using streams

        return marks.stream().allMatch(mark -> mark >= 40);
    }

    static boolean anyoneGotFullMarks(List<Integer> marks) {
        // TODO: write logic using streams
        return marks.stream().anyMatch(mark -> mark == 100);
    }

    static boolean noNegativeMarks(List<Integer> marks) {
        // TODO: write logic using streams
        return marks.stream().noneMatch(mark -> mark < 0);
    }

    public static void main(String[] args) {
        Check.check(true, everyonePassed(List.of(90, 100, 45)));
        Check.check(false, everyonePassed(List.of(90, 39)));
        Check.check(true, anyoneGotFullMarks(List.of(90, 100, 45)));
        Check.check(false, anyoneGotFullMarks(List.of()));
        Check.check(true, noNegativeMarks(List.of(0, 12)));
    }
}

package streams.Level2SortAndLimit;

import java.util.List;

import streams.common.Check;

/*
 * Return one page of items, like a website that shows results page by page.
 * Pages start at 1.
 *
 * Example: [a, b, c, d, e], page 2, size 2 -> [c, d]
 */
public class Q08GetPage {

    static List<String> getPage(List<String> items, int page, int size) {
        // TODO: write logic using streams
        List<String> getPage = items.stream()
                                    .skip((page-1)*size)
                                    .limit(size)
                                    .toList();
                                    
        return getPage;
    }

    public static void main(String[] args) {
        Check.check(List.of("a", "b"), getPage(List.of("a", "b", "c", "d", "e"), 1, 2));
        Check.check(List.of("c", "d"), getPage(List.of("a", "b", "c", "d", "e"), 2, 2));
        Check.check(List.of("e"), getPage(List.of("a", "b", "c", "d", "e"), 3, 2));
        Check.check(List.of(), getPage(List.of("a", "b", "c", "d", "e"), 4, 2));
    }
}

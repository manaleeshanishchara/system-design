package streams.MixedExamples;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import streams.common.Check;

/*
 * 20 small methods, grouped by the main idea they use:
 *
 *   1 - 6   HashMap
 *   7 - 9   HashSet, TreeMap, LinkedHashMap
 *   10 - 14 Streams
 *   15 - 17 Stack and PriorityQueue
 *   18 - 20 StringBuilder, sorting, records with switch
 */
public class MixedExamples {

    // ---------- HashMap ----------

    // 1. Indexes of the two numbers that add up to target, or an empty list.
    // [2, 7, 11, 15], 9 -> [0, 1]
    static List<Integer> twoSum(int[] numbers, int target) {
        Map<Integer, Integer> indexByNumber = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            Integer other = indexByNumber.get(target - numbers[i]);
            if (other != null) {
                return List.of(other, i);
            }
            indexByNumber.put(numbers[i], i);
        }
        return List.of();
    }

    // 2. Can each letter of a be swapped for exactly one letter to make b?
    // egg, add -> true (e->a, g->d)
    static boolean isIsomorphic(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        Map<Character, Character> aToB = new HashMap<>();
        Map<Character, Character> bToA = new HashMap<>();
        for (int i = 0; i < a.length(); i++) {
            char x = a.charAt(i);
            char y = b.charAt(i);
            // putIfAbsent returns the old value, or null if the key was new
            Character oldY = aToB.putIfAbsent(x, y);
            Character oldX = bToA.putIfAbsent(y, x);
            if ((oldY != null && oldY != y) || (oldX != null && oldX != x)) {
                return false;
            }
        }
        return true;
    }

    // 3. Combine two stock maps, adding quantities of items found in both.
    // {pen=5, book=2} + {pen=3, bag=1} -> {pen=8, book=2, bag=1}
    static Map<String, Integer> mergeStock(Map<String, Integer> first, Map<String, Integer> second) {
        Map<String, Integer> total = new HashMap<>(first);
        second.forEach((item, quantity) -> total.merge(item, quantity, Integer::sum));
        return total;
    }

    // 4. Turn person -> city into city -> people, with the people sorted.
    // {Asha=Pune, Ravi=Pune} -> {Pune=[Asha, Ravi]}
    static Map<String, List<String>> peopleByCity(Map<String, String> cityByPerson) {
        Map<String, List<String>> result = new HashMap<>();
        cityByPerson.forEach((person, city) ->
                result.computeIfAbsent(city, key -> new ArrayList<>()).add(person));
        result.values().forEach(Collections::sort);
        return result;
    }

    // 5. How many continuous parts of the array add up to target?
    // [1, 2, 3], 3 -> 2 ([1, 2] and [3])
    static int countSubarraysWithSum(int[] numbers, int target) {
        Map<Integer, Integer> timesSeen = new HashMap<>();
        timesSeen.put(0, 1); // the sum before reading anything
        int sum = 0;
        int count = 0;
        for (int number : numbers) {
            sum += number;
            count += timesSeen.getOrDefault(sum - target, 0);
            timesSeen.merge(sum, 1, Integer::sum);
        }
        return count;
    }

    // 6. Length of the longest part of the text with no repeated character.
    // abcabcbb -> 3 (abc)
    static int longestUniqueSubstring(String text) {
        Map<Character, Integer> lastIndex = new HashMap<>();
        int start = 0;
        int longest = 0;
        for (int end = 0; end < text.length(); end++) {
            Integer previous = lastIndex.put(text.charAt(end), end);
            if (previous != null) {
                // max stops start from moving backwards
                start = Math.max(start, previous + 1);
            }
            longest = Math.max(longest, end - start + 1);
        }
        return longest;
    }

    // ---------- HashSet, TreeMap, LinkedHashMap ----------

    // 7. Length of the longest run of consecutive numbers, in any order.
    // [100, 4, 200, 1, 3, 2] -> 4 (1, 2, 3, 4)
    static int longestConsecutiveRun(List<Integer> numbers) {
        Set<Integer> unique = new HashSet<>(numbers);
        int longest = 0;
        for (int number : unique) {
            if (unique.contains(number - 1)) {
                continue; // not the start of a run
            }
            int end = number;
            while (unique.contains(end + 1)) {
                end++;
            }
            longest = Math.max(longest, end - number + 1);
        }
        return longest;
    }

    // 8. Find the grade for marks. floorEntry gives the closest key at or below.
    // 82 -> B
    static String gradeFor(int marks) {
        TreeMap<Integer, String> gradeByMinimum = new TreeMap<>(
                Map.of(0, "F", 40, "D", 60, "C", 75, "B", 90, "A"));
        Map.Entry<Integer, String> entry = gradeByMinimum.floorEntry(marks);
        if (entry == null) {
            throw new IllegalArgumentException("Marks cannot be negative: " + marks);
        }
        return entry.getValue();
    }

    // 9. Pages left in a small LRU cache, least recently used first.
    // [A, B, A, C], 2 -> [A, C]
    static List<String> recentPages(List<String> visits, int capacity) {
        // true = order by last access instead of by insertion
        Map<String, Boolean> cache = new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, Boolean> eldest) {
                return size() > capacity;
            }
        };
        visits.forEach(page -> cache.put(page, true));
        return new ArrayList<>(cache.keySet());
    }

    // ---------- Streams ----------

    // 10. Read "key=value" pairs. If a key repeats, the last one wins.
    // "host=local; port=80" -> {host=local, port=80}
    static Map<String, String> parseSettings(String text) {
        return Arrays.stream(text.split(";"))
                .map(pair -> pair.split("=", 2))
                .filter(parts -> parts.length == 2)
                .collect(Collectors.toMap(
                        parts -> parts[0].trim(),
                        parts -> parts[1].trim(),
                        (oldValue, newValue) -> newValue));
    }

    // 11. Every position where each letter appears.
    // noon -> {n=[0, 3], o=[1, 2]}
    static Map<Character, List<Integer>> letterPositions(String word) {
        return IntStream.range(0, word.length())
                .boxed()
                .collect(Collectors.groupingBy(word::charAt));
    }

    // 12. Swap rows and columns. All rows must have the same length.
    // [[1, 2, 3], [4, 5, 6]] -> [[1, 4], [2, 5], [3, 6]]
    static List<List<Integer>> transpose(List<List<Integer>> rows) {
        if (rows.isEmpty()) {
            return List.of();
        }
        return IntStream.range(0, rows.getFirst().size())
                .mapToObj(column -> rows.stream().map(row -> row.get(column)).toList())
                .toList();
    }

    // 13. Flatten lists nested to any depth, using recursion inside flatMap.
    // [1, [2, [3, 4]], 5] -> [1, 2, 3, 4, 5]
    static Stream<Object> flatten(List<?> items) {
        return items.stream()
                .flatMap(item -> item instanceof List<?> nested ? flatten(nested) : Stream.of(item));
    }

    // 14. Average of every group of neighbours of the given size (Java 24+).
    // [10, 20, 30, 40], 2 -> [15.0, 25.0, 35.0]
    static List<Double> movingAverage(List<Integer> numbers, int size) {
        return numbers.stream()
                .gather(Gatherers.windowSliding(size))
                .filter(window -> window.size() == size) // a short list gives one small window
                .map(window -> window.stream().mapToInt(Integer::intValue).average().orElseThrow())
                .toList();
    }

    // ---------- Stack and PriorityQueue ----------

    // 15. Is every bracket closed in the right order? Other characters are ignored.
    // {[()]} -> true, ([)] -> false
    static boolean isBalanced(String text) {
        Map<Character, Character> openFor = Map.of(')', '(', ']', '[', '}', '{');
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            if (openFor.containsValue(c)) {
                stack.push(c);
            } else if (openFor.containsKey(c)
                    && (stack.isEmpty() || !stack.pop().equals(openFor.get(c)))) {
                return false;
            }
        }
        return stack.isEmpty();
    }

    // 16. For each number, the next bigger number to its right, or -1.
    // [2, 1, 3] -> [3, 3, -1]
    static List<Integer> nextGreater(int[] numbers) {
        Integer[] result = new Integer[numbers.length];
        Arrays.fill(result, -1);
        Deque<Integer> waiting = new ArrayDeque<>(); // indexes with no answer yet
        for (int i = 0; i < numbers.length; i++) {
            while (!waiting.isEmpty() && numbers[waiting.peek()] < numbers[i]) {
                result[waiting.pop()] = numbers[i];
            }
            waiting.push(i);
        }
        return Arrays.asList(result);
    }

    // 17. The kth largest number, keeping only k numbers in the heap.
    // [3, 2, 1, 5, 6, 4], 2 -> 5
    static int kthLargest(List<Integer> numbers, int k) {
        if (k < 1 || k > numbers.size()) {
            throw new IllegalArgumentException("k must be between 1 and " + numbers.size());
        }
        PriorityQueue<Integer> smallestFirst = new PriorityQueue<>();
        for (int number : numbers) {
            smallestFirst.add(number);
            if (smallestFirst.size() > k) {
                smallestFirst.poll();
            }
        }
        return smallestFirst.peek();
    }

    // ---------- StringBuilder, sorting, records with switch ----------

    // 18. Replace repeated letters with the letter and its count.
    // aaabbc -> a3b2c1
    static String compress(String text) {
        StringBuilder result = new StringBuilder();
        int start = 0;
        for (int i = 1; i <= text.length(); i++) {
            if (i == text.length() || text.charAt(i) != text.charAt(start)) {
                result.append(text.charAt(start)).append(i - start);
                start = i;
            }
        }
        return result.toString();
    }

    record Meeting(int start, int end) {}

    // 19. Join meetings that overlap or touch.
    // [1-3, 2-6, 8-10] -> [1-6, 8-10]
    static List<Meeting> mergeMeetings(List<Meeting> meetings) {
        List<Meeting> sorted = new ArrayList<>(meetings);
        sorted.sort(Comparator.comparingInt(Meeting::start));

        List<Meeting> merged = new ArrayList<>();
        for (Meeting current : sorted) {
            if (!merged.isEmpty() && current.start() <= merged.getLast().end()) {
                Meeting last = merged.removeLast();
                merged.add(new Meeting(last.start(), Math.max(last.end(), current.end())));
            } else {
                merged.add(current);
            }
        }
        return merged;
    }

    sealed interface Shape permits Square, Rectangle, Triangle {}
    record Square(double side) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height) implements Shape {}

    // 20. Total area of mixed shapes. The switch needs no default because Shape
    // is sealed, so the compiler knows every possible type.
    // [Square 2, Rectangle 2x3, Triangle 4x5] -> 20.0
    static double totalArea(List<Shape> shapes) {
        return shapes.stream()
                .mapToDouble(shape -> switch (shape) {
                    case Square(double side) -> side * side;
                    case Rectangle(double width, double height) -> width * height;
                    case Triangle(double base, double height) -> base * height / 2;
                })
                .sum();
    }

    public static void main(String[] args) {
        System.out.println("\n1. twoSum");
        Check.check(List.of(0, 1), twoSum(new int[] { 2, 7, 11, 15 }, 9));
        Check.check(List.of(0, 1), twoSum(new int[] { 3, 3 }, 6));
        Check.check(List.of(), twoSum(new int[] { 1, 2 }, 10));

        System.out.println("\n2. isIsomorphic");
        Check.check(true, isIsomorphic("egg", "add"));
        Check.check(false, isIsomorphic("foo", "bar"));
        Check.check(false, isIsomorphic("ab", "cc"));

        System.out.println("\n3. mergeStock");
        Check.check(Map.of("pen", 8, "book", 2, "bag", 1),
                mergeStock(Map.of("pen", 5, "book", 2), Map.of("pen", 3, "bag", 1)));

        System.out.println("\n4. peopleByCity");
        Check.check(Map.of("Pune", List.of("Asha", "Ravi"), "Surat", List.of("Meera")),
                peopleByCity(Map.of("Ravi", "Pune", "Meera", "Surat", "Asha", "Pune")));

        System.out.println("\n5. countSubarraysWithSum");
        Check.check(2, countSubarraysWithSum(new int[] { 1, 2, 3 }, 3));
        Check.check(3, countSubarraysWithSum(new int[] { 1, -1, 0 }, 0));

        System.out.println("\n6. longestUniqueSubstring");
        Check.check(3, longestUniqueSubstring("abcabcbb"));
        Check.check(2, longestUniqueSubstring("abba"));
        Check.check(0, longestUniqueSubstring(""));

        System.out.println("\n7. longestConsecutiveRun");
        Check.check(4, longestConsecutiveRun(List.of(100, 4, 200, 1, 3, 2)));
        Check.check(0, longestConsecutiveRun(List.of()));

        System.out.println("\n8. gradeFor");
        Check.check("B", gradeFor(82));
        Check.check("A", gradeFor(90));
        Check.check("F", gradeFor(39));

        System.out.println("\n9. recentPages");
        Check.check(List.of("A", "C"), recentPages(List.of("A", "B", "A", "C"), 2));

        System.out.println("\n10. parseSettings");
        Check.check(Map.of("host", "local", "port", "80"), parseSettings("host=local; port=80"));
        Check.check(Map.of("port", "90"), parseSettings("port=80;port=90;broken"));

        System.out.println("\n11. letterPositions");
        Check.check(Map.of('n', List.of(0, 3), 'o', List.of(1, 2)), letterPositions("noon"));

        System.out.println("\n12. transpose");
        Check.check(List.of(List.of(1, 4), List.of(2, 5), List.of(3, 6)),
                transpose(List.of(List.of(1, 2, 3), List.of(4, 5, 6))));
        Check.check(List.of(), transpose(List.of()));

        System.out.println("\n13. flatten");
        Check.check(List.of(1, 2, 3, 4, 5),
                flatten(List.of(1, List.of(2, List.of(3, 4)), 5)).toList());

        System.out.println("\n14. movingAverage");
        Check.check(List.of(15.0, 25.0, 35.0), movingAverage(List.of(10, 20, 30, 40), 2));
        Check.check(List.of(), movingAverage(List.of(10), 2));

        System.out.println("\n15. isBalanced");
        Check.check(true, isBalanced("{[()]}"));
        Check.check(false, isBalanced("([)]"));
        Check.check(false, isBalanced("(("));
        Check.check(false, isBalanced(")"));

        System.out.println("\n16. nextGreater");
        Check.check(List.of(3, 3, -1), nextGreater(new int[] { 2, 1, 3 }));
        Check.check(List.of(-1, -1), nextGreater(new int[] { 5, 5 }));

        System.out.println("\n17. kthLargest");
        Check.check(5, kthLargest(List.of(3, 2, 1, 5, 6, 4), 2));

        System.out.println("\n18. compress");
        Check.check("a3b2c1", compress("aaabbc"));
        Check.check("", compress(""));

        System.out.println("\n19. mergeMeetings");
        Check.check(List.of(new Meeting(1, 6), new Meeting(8, 10)),
                mergeMeetings(List.of(new Meeting(8, 10), new Meeting(1, 3), new Meeting(2, 6))));
        Check.check(List.of(new Meeting(1, 9)),
                mergeMeetings(List.of(new Meeting(1, 9), new Meeting(2, 3))));

        System.out.println("\n20. totalArea");
        Check.check(20.0, totalArea(List.of(new Square(2), new Rectangle(2, 3), new Triangle(4, 5))));
    }
}

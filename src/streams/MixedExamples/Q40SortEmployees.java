package streams.MixedExamples;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import streams.common.Check;
import streams.common.Employee;

/*
 * Sort the employees by department (A to Z), then by salary (highest first)
 * inside each department. Return their names.
 *
 * Example: [Balvant, Dolee, Meena, ...]
 */
public class Q40SortEmployees {

    static List<String> sortedNames(List<Employee> employees) {
        // TODO: write logic using streams
        return employees.stream()
                .sorted(Comparator.comparing(Employee::department)
                        .thenComparing(Comparator.comparing(Employee::salary).reversed()))
                .map(Employee::name)
                .toList();
    }

    public static void main(String[] args) {
        Check.check(List.of("Balvant", "Dolee", "Meena", "Manalee", "Parth", "Reema"),
                sortedNames(Employee.sample()));
    }
}

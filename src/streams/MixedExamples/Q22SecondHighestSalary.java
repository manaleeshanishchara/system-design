package streams.MixedExamples;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import streams.common.Check;
import streams.common.Employee;

/*
 * Return the second highest different salary. Return an empty Optional if
 * there isn't one.
 *
 * Example: [90000, 90000, 60000] -> Optional[60000.0]
 */
public class Q22SecondHighestSalary {

    static Optional<Double> secondHighestSalary(List<Employee> employees) {
        // TODO: write logic using streams
        return employees.stream()
                .map(Employee::salary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
    }

    public static void main(String[] args) {
        Check.check(Optional.of(60000.0), secondHighestSalary(Employee.sample()));
        Check.check(Optional.of(100.0), secondHighestSalary(List.of(
                new Employee("A", "IT", 200.0),
                new Employee("B", "IT", 200.0),
                new Employee("C", "IT", 100.0))));
        Check.check(Optional.empty(), secondHighestSalary(List.of(new Employee("A", "IT", 200.0))));
    }
}

package streams.Level3Reduce;

import java.util.Comparator;
import java.util.List;

import streams.common.Check;
import streams.common.Employee;

/*
 * Return the average salary of the employees in one department. Return 0 if
 * the department has no employees.
 *
 * Example: IT has salaries 50000 and 70000 -> 60000.0
 */
public class Q12AverageSalary {

    static double averageSalary(List<Employee> employees, String department) {
        // TODO: write logic using streams

        double salary = employees.stream()
                                 .filter(e -> e.department().equals(department))
                                 .mapToDouble(Employee::salary)
                                 .average()
                                 .orElse(0);
        return salary;
    }

    public static void main(String[] args) {
        Check.check(67000.0 / 3, averageSalary(Employee.sample(), "IT"));
        Check.check(52500.0, averageSalary(Employee.sample(), "HR"));
        Check.check(0.0, averageSalary(Employee.sample(), "Sales"));
    }
}

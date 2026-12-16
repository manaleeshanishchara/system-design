package streams.MixedExamples;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import streams.common.Check;
import streams.common.Employee;

/*
 * Add up the salaries in each department.
 *
 * Example: {HR=105000.0, IT=67000.0, Legal=1100.0}
 */
public class Q27TotalSalaryByDepartment {

    static Map<String, Double> totalSalaryByDepartment(List<Employee> employees) {
        // TODO: write logic using streams
        return employees.stream()
                .collect(Collectors.groupingBy(
                    Employee::department,
                    Collectors.summingDouble(Employee::salary)
                ));
    }

    public static void main(String[] args) {
        Check.check(Map.of("IT", 67000.0, "HR", 105000.0, "Legal", 1100.0),
                totalSalaryByDepartment(Employee.sample()));
        Check.check(Map.of(), totalSalaryByDepartment(List.of()));
    }
}

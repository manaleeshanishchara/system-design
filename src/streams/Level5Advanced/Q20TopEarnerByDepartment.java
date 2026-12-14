package streams.Level5Advanced;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import streams.common.Check;
import streams.common.Employee;

/*
 * For each department, find the name of the employee with the highest salary.
 *
 * Example: {HR=Balvant, IT=..., ...}
 */
public class Q20TopEarnerByDepartment {

    static Map<String, String> topEarners(List<Employee> employees) {
        // TODO: write logic using streams
        Map<String, String> topEarners = employees.stream()
                .collect(Collectors.groupingBy(
                    Employee::department,
                    Collectors.collectingAndThen(
                        Collectors.maxBy(Comparator.comparingDouble(Employee::salary)),
                        emp -> emp.map(Employee::name).orElse(null)
                    )
                ));
        return topEarners;
    }

    public static void main(String[] args) {
        Check.check(Map.of("IT", "Meena", "HR", "Balvant", "Legal", "Reema"), topEarners(Employee.sample()));
        Check.check(Map.of(), topEarners(List.of()));
    }
}

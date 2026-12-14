package streams.Level4Collect;

import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import streams.common.Check;
import streams.common.Employee;

/*
 * Group the employees by department. Each department maps to a list of
 * employee names (not Employee objects).
 *
 * Example: {HR=[Dolee, Balvant], IT=[Manalee, ...], ...}
 */
public class Q15NamesByDepartment {

    static Map<String, List<String>> namesByDepartment(List<Employee> employees) {
        // TODO: write logic using streams
        Map<String, List<String>> namesByDepartment = employees.stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::department,
                                Collectors.mapping(
                                        Employee::name,
                                        Collectors.toList())));
        return namesByDepartment;
    }

    public static void main(String[] args) {
        Check.check(
                Map.of("IT", List.of("Manalee", "Parth", "Meena"), "HR", List.of("Dolee", "Balvant"), "Legal",
                        List.of("Reema")),
                namesByDepartment(Employee.sample()));
    }
}

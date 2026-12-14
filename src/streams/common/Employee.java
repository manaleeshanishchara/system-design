package streams.common;

import java.util.List;

// Sample data used by the employee questions

public record Employee(String name, String department, double salary) {
    public static List<Employee> sample(){


        return List.of(
            new Employee("Manalee","IT", 5000.0),
            new Employee("Dolee","HR", 15000.0),
            new Employee("Parth","IT", 2000.0),
            new Employee("Meena","IT", 60000.0),
            new Employee("Balvant","HR", 90000.0),
            new Employee("Reema","Legal", 1100.0)

        );
    }
}
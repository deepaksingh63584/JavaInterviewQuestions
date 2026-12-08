package Java8;

import java.util.*;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private String department;
    private int salary;

    public Employee(String name, String department, int salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }
}

public class SecondHighestSalary {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "Engineering", 130000),
                new Employee("Bob", "Engineering", 120000),
                new Employee("Charlie", "Sales", 100000),
                new Employee("David", "Sales", 90000)
        );
        Integer result = employees.stream()
                .map(Employee::getSalary).distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1).findFirst().orElse(null);
        System.out.println(result);

        Map<String, Integer> result1 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.mapping(
                                        Employee::getSalary,
                                        Collectors.toSet()
                                ),
                                salaries -> salaries.stream()
                                        .sorted(Comparator.reverseOrder()).skip(0)
                                        .findFirst()
                                        .orElse(0)
                        )
                ));

        result1.forEach((department, salary) ->
                System.out.println(department + " : " + salary)
        );
    }
}

package com.neoteric.comparablevscomparator;

import java.util.Set;
import java.util.TreeSet;

public class EmployeeSet {



    public Set<Employee> getEmployeeSet(){

        Set<Employee> employeeSet = new TreeSet<>(new EmployeeComparator());
        //Set<Employee> employeeSet = new TreeSet<>();

        Employee emp1 = new Employee("John", "1", 50000.0, "Software Developer");
        Employee emp2 = new Employee("Jane", "2", 60000.0, "Java Developer");
        Employee emp3 = new Employee("Bob", "3", 55000.0, "Frontend Developer");
        Employee emp4 = new Employee("Alice", "4", 70000.0, "React Developer");
        Employee empDup = new Employee("John", "1", 50000.0, "Software Developer");

        employeeSet.add(emp1);
        employeeSet.add(emp2);
        employeeSet.add(emp3);
        employeeSet.add(emp4);
        employeeSet.add(empDup);

        return employeeSet;
    }
}

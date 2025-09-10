package com.neoteric.comparablevscomparator;

//public class Employee implements Comparable {
public class Employee{
    String name;
    String empId;
    double salary;
    String designation;

    public Employee(String name, String empId, double salary, String designation) {
        this.name = name;
        this.empId = empId;
        this.salary = salary;
        this.designation = designation;
    }

    public String getName() {
        return name;
    }

    public String getEmpId() {
        return empId;
    }

    public double getSalary() {
        return salary;
    }

    public String getDesignation() {
        return designation;
    }

    public String toString(){
        return "Employee{name: "+ name + ", id: " + empId + " }";
    }

//    @Override
//    public int compareTo(Employee other) {
//
//        return this.empId.compareTo(other.empId);
//    }



}

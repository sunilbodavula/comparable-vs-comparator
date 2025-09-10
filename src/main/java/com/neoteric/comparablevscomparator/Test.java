package com.neoteric.comparablevscomparator;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Test {
    public static void main(String[] args){

        EmployeeSet employeeSet = new EmployeeSet();
        Set<Employee> employees = employeeSet.getEmployeeSet();

        Iterator<Employee> itr = employees.iterator();

        while(itr.hasNext()){
            Employee emp = itr.next();
            System.out.println((emp));
        }

        int size = employees.size();
        System.out.println(size);



    }
}

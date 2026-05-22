package com.day2p1;

import java.util.ArrayList;
import java.util.List;

import com.day2p1.model.Employee;
import com.day2p1.model.FullTimeEmployee;
import com.day2p1.model.PartTimeEmployee;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        List<Employee> employees = new ArrayList<>();
        employees.add(new FullTimeEmployee("Alice", 50000));
        employees.add(new FullTimeEmployee("Bob", 40));
        employees.add(new FullTimeEmployee("vishnu", 40));
        employees.add(new FullTimeEmployee("kabil", 40));
        employees.add(new FullTimeEmployee("jd", 40));
        employees.add(new FullTimeEmployee("Charlie", 20));
        //5 parttime
        employees.add(new PartTimeEmployee("David", 20, 15));
        employees.add(new PartTimeEmployee("Eve", 25, 18));
        employees.add(new PartTimeEmployee("Frank", 30, 12));
        employees.add(new PartTimeEmployee("Grace", 15, 20));
        employees.add(new PartTimeEmployee("Heidi", 10, 25));


        //display employee details
        for (Employee emp : employees) {
            System.out.println("Employee:" + emp.getName());
            System.out.println("Salary:" + emp.calculateSalary());
            System.out.println("-------------------------------");
        }
    }
}

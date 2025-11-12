package com.hrms.main;

import com.hrms.model.Employee;
import com.hrms.service.EmployeeService;
import com.hrms.service.EmployeeServiceImpl;
import java.util.Date;

public class HRMSApplication {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeServiceImpl();

        // Add an employee
        Employee emp = new Employee(0, "Alice Johnson", "alice@example.com", "9999999999", new Date(), 60000, 1);
        service.addEmployee(emp);

        // Fetch and display all employees
        for (Employee e : service.getAllEmployees()) {
            System.out.println(e.getId() + " - " + e.getName() + " - " + e.getEmail());
        }
    }
}

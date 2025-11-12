package com.hrms.service;

import com.hrms.model.Employee;
import java.util.List;

public interface EmployeeService {
    boolean addEmployee(Employee employee);
    boolean updateEmployee(Employee employee);
    boolean deleteEmployee(int id);
    Employee getEmployeeById(int id);
    List<Employee> getAllEmployees();
}

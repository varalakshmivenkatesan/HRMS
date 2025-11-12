package com.hrms.dao;

import com.hrms.model.Employee;
import java.util.List;

public interface EmployeeDAO {
    boolean addEmployee(Employee employee);
    boolean updateEmployee(Employee employee);
    boolean deleteEmployee(int id);
    Employee getEmployeeById(int id);
    List<Employee> getAllEmployees();
}

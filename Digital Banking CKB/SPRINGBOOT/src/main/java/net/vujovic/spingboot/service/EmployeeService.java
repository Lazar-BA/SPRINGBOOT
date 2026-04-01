package net.vujovic.spingboot.service;

import net.vujovic.spingboot.model.Employee;

import java.util.List;

public interface EmployeeService {

    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployeeById(long ID);
    Employee updateEmployee(Employee employee, long id);
    void deleteEMployee(long id);

}

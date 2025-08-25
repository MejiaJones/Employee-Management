package com.example.ems.service;

import com.example.ems.dto.EmployeeDto;

import java.util.List;


public interface EmployeeService {
//Build Add Employee REST API
    EmployeeDto createEmployee(EmployeeDto employeeDto);

//Build Get Employee REST API
    EmployeeDto getEmployeeById(Long employeeId);

//Build Get All Employee REST API
    List<EmployeeDto> getAllEmployees();

//Build Update Employee REST API
    EmployeeDto updateEmployee(Long employeeId, EmployeeDto updatedEmployee);

//Build Delete Employee REST API
    void deleteEmployee(Long employeeId);
}

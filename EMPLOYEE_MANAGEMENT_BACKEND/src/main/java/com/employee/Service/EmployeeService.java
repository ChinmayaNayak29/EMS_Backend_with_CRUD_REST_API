package com.employee.Service;

import com.employee.DTO.EmployeeDto;

import java.util.List;

public interface EmployeeService {

    public EmployeeDto save(EmployeeDto employeeDto);

    public List<EmployeeDto> getAllEmployees(int pageNo, int pageSize, String sortBy);

   public EmployeeDto getEmployeeById(Long id);

    public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);

    public EmployeeDto deleteEmployee(Long id);
}

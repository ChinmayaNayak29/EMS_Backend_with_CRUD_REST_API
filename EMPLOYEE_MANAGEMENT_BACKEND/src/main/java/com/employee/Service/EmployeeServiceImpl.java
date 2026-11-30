package com.employee.Service;

import com.employee.DTO.EmployeeDto;
import com.employee.Entity.Employee;
import com.employee.Repository.EmployeeRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public EmployeeDto save(EmployeeDto employeeDto) {

        if (employeeRepository.existsByEmail(employeeDto.getEmail())) {
                throw new RuntimeException("Email already exists");
            }

            if (employeeRepository.existsByMobile(employeeDto.getMobile())) {
                throw new RuntimeException("Mobile already exists");
            }

            Employee employee = new Employee();
            BeanUtils.copyProperties(employeeDto, employee);
            Employee saveEmp = employeeRepository.save(employee);
            BeanUtils.copyProperties(saveEmp, employeeDto);
            return employeeDto;

    }

    @Override
    public List<EmployeeDto> getAllEmployees(int pageNo, int pageSize, String sortBy) {
        Pageable pageable  = PageRequest.of(pageNo, pageSize, Sort.by(sortBy));

        Page<Employee> all = employeeRepository.findAll(pageable);
        List<Employee> content = all.getContent();
        List<EmployeeDto> employeeDtos = new ArrayList<>();
        for (Employee employee : all) {
            EmployeeDto employeeDto = new EmployeeDto();
            BeanUtils.copyProperties(employee, employeeDto);
            employeeDtos.add(employeeDto);
        }
        return employeeDtos;
    }

    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Optional<Employee> opEmp = employeeRepository.findById(id);
        if (opEmp.isPresent()) {
            Employee employee = opEmp.get();
            EmployeeDto employeeDto = new EmployeeDto();
            BeanUtils.copyProperties(employee, employeeDto);
            return employeeDto;
            
        }else  {
            return null;
        }

    }

    @Override
    public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto) {

        Optional<Employee> opEmp = employeeRepository.findById(id);

        if (opEmp.isPresent()) {

            Employee employee = opEmp.get();

            // Do not overwrite the existing employee ID
            BeanUtils.copyProperties(employeeDto, employee, "id");

            Employee updatedEmployee = employeeRepository.save(employee);

            EmployeeDto updatedDto = new EmployeeDto();

            BeanUtils.copyProperties(updatedEmployee, updatedDto);

            return updatedDto;

        } else {
            return null;
        }
    }

    @Override
    public EmployeeDto deleteEmployee(Long id) {
        Optional<Employee> EmpId = employeeRepository.findById(id);
        if (EmpId.isPresent()) {
            Employee employee = EmpId.get();
            EmployeeDto employeeDto = new EmployeeDto();
            BeanUtils.copyProperties(employee, employeeDto);
            employeeRepository.delete(employee);
            return employeeDto;
        }else {
            return null;
        }

    }
}

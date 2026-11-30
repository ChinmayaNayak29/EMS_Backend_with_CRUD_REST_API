package com.employee.DTO;

import jakarta.validation.constraints.*;

public class EmployeeDto {

    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 3, message = "Minimum 3 characters required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email address")
    private String email;

    @NotBlank(message = "Mobile is required")
    @Pattern(regexp = "^[0-9]{10}$",
            message = "Mobile must contain 10 digits")
    private String mobile;

    @NotBlank(message = "Department is required")
    private String department;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be positive")
    private Double salary;


}
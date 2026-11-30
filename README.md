# Employee Management System - Backend

A RESTful CRUD application developed using Java and Spring Boot to manage employee records efficiently.

## 🚀 Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST APIs

## ✨ Features

- Create new employee records
- Retrieve all employees
- Retrieve employee details by ID
- Update existing employee records
- Delete employee records
- DTO-based request and response handling
- Input validation
- Global exception handling
- MySQL database integration

## 🏗️ Project Architecture

```text
com.employee
│
├── Controller
│   └── EmployeeController.java
│
├── DTO
│   ├── EmployeeDto.java
│   ├── APIResponse.java
│   └── ErrorDto.java
│
├── Entity
│   └── Employee.java
│
├── Exception
│   └── GlobalExceptionHandler.java
│
├── Repository
│   └── EmployeeRepository.java
│
├── Service
│   ├── EmployeeService.java
│   └── EmployeeServiceImpl.java
│
└── EmployeeManagementApplication.java
```

## 🔗 REST API Operations

| HTTP Method | Operation |
|---|---|
| POST | Create Employee |
| GET | Retrieve All Employees |
| GET | Retrieve Employee By ID |
| PUT | Update Employee |
| DELETE | Delete Employee |

## 🗄️ Database Configuration

This application uses MySQL for persistent data storage.

Configure your database connection using environment variables or your local application configuration.

## ⚙️ How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/ChinmayaNayak29/EMS_Backend_with_CRUD_REST_API.git
```

2. Navigate to the backend project directory.

3. Configure your MySQL database.

4. Update your database configuration.

5. Run the application:

```bash
mvn spring-boot:run
```

## 👨‍💻 Author-Chinmaya Nayak

**Chinmaya Nayak**

GitHub: [ChinmayaNayak29](https://github.com/ChinmayaNayak29)

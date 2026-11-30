package com.employee.Controller;

import com.employee.DTO.APIResponse;
import com.employee.DTO.EmployeeDto;
import com.employee.Service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    @PostMapping("/add")
    public ResponseEntity<APIResponse<?>>  addEmployee(
            @Valid @RequestBody EmployeeDto employeeDto,
            BindingResult result
    )
    {
        if (result.hasErrors()) {
            APIResponse<String> errorResponse = new APIResponse<>();
            String Message = result.getFieldError().getDefaultMessage();
            errorResponse.setData(Message);
            return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
        }
        EmployeeDto save = employeeService.save(employeeDto);

        if(save!=null){
            APIResponse<EmployeeDto> response = new APIResponse<>();
            response.setCode(200);
            response.setMessage("data saved successfully");
            response.setData(save);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }else {
            APIResponse<EmployeeDto> response = new APIResponse<>();
            response.setCode(400);
            response.setMessage("data not saved");
            response.setData(save);
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);

        }

    }
    public ResponseEntity<APIResponse<List<EmployeeDto>>>  getallEmployees(
            @RequestParam(name="PageNo",defaultValue = "0",required = false) int pageNo,
            @RequestParam(name="PageSize",defaultValue = "3",required = false) int pageSize,
            @RequestParam(name="sortBy",defaultValue = "id",required = false) String sortBy

    )
    {
        List<EmployeeDto> all = employeeService.getAllEmployees(pageNo,pageSize,sortBy);
        APIResponse<List<EmployeeDto>> response = new APIResponse<>();
        response.setCode(200);
        response.setMessage("data retrieved successfully");
        response.setData(all);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<EmployeeDto>>  getEmployeeById(
            @PathVariable long id
    ){
        EmployeeDto empById = employeeService.getEmployeeById(id);
        if(empById!=null){
            APIResponse<EmployeeDto> response = new APIResponse<>();
            response.setCode(200);
            response.setMessage("data retrieved successfully");
            response.setData(empById);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }else {
            APIResponse<EmployeeDto> response = new APIResponse<>();
            response.setCode(400);
            response.setMessage("data not found");
            response.setData(empById);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<EmployeeDto>>  deleteEmployee(
            @PathVariable long id
    ){
        EmployeeDto employeeDto = employeeService.deleteEmployee(id);
        if(employeeDto!=null){
            APIResponse<EmployeeDto> response = new APIResponse<>();
            response.setCode(200);
            response.setMessage("data deleted successfully");
            response.setData(employeeDto);
            return new ResponseEntity<>(response, HttpStatus.OK);
        }else {
            APIResponse<EmployeeDto> response = new APIResponse<>();
            response.setCode(400);
            response.setMessage("data not found");
            response.setData(employeeDto);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<EmployeeDto>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDto employeeDto) {

        EmployeeDto updatedEmployee =
                employeeService.updateEmployee(id, employeeDto);

        APIResponse<EmployeeDto> response = new APIResponse<>();

        if (updatedEmployee != null) {

            response.setCode(200);
            response.setMessage("Employee updated successfully");
            response.setData(updatedEmployee);

            return new ResponseEntity<>(response, HttpStatus.OK);

        } else {

            response.setCode(404);
            response.setMessage("Employee not found");
            response.setData(null);

            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
    }
}

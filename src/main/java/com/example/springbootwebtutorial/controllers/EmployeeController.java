package com.example.springbootwebtutorial.controllers;

import com.example.springbootwebtutorial.dto.EmployeeDto;
import com.example.springbootwebtutorial.entities.Employee;
import com.example.springbootwebtutorial.exceptions.ResourceNotFoundExceptions;
import com.example.springbootwebtutorial.repositories.EmployeeRepository;
import com.example.springbootwebtutorial.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    private final EmployeeRepository employeeRepository;
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeRepository employeeRepository, EmployeeService employeeService) {
        this.employeeRepository = employeeRepository;
        this.employeeService = employeeService;
    }
    @GetMapping("/{employeeId}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("employeeId") Long Id){
         Optional<EmployeeDto> employeeDto=employeeService.findById(Id);
       /*  if(employeeDto==null){
             return ResponseEntity.notFound().build();
         }*/
        return employeeDto.map(employeeDto1->ResponseEntity.ok(employeeDto1))
                .orElseThrow(()->new ResourceNotFoundExceptions("Employee Not Found for id:-"+Id));

    }
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees(@RequestParam(required = false,name = "inputAge")Integer age,
                                             @RequestParam(required = false)String sortBy){
        return ResponseEntity.ok(employeeService.findAll());
    }
    @PostMapping
    public ResponseEntity<EmployeeDto> createNewEmployee(@RequestBody @Valid EmployeeDto employeeDto){
//        employeeDto.setId(100L);
        EmployeeDto save = employeeService.save(employeeDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(save);
    }
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployeeById(@RequestBody  EmployeeDto employeeDto, @PathVariable Long id){
        EmployeeDto employeeDto1 = employeeService.updateEmployeeById(employeeDto, id);
        if(employeeDto1==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employeeDto1);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployeeById(@PathVariable Long id){
        boolean deleted = employeeService.deleteEmployeeById(id);
        if(!deleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeDto> updatePartialEmployeeId(@RequestBody Map<String,Object>employeeDto,
                                               @PathVariable Long id){
        EmployeeDto employeeDto1 = employeeService.updatePartialEmployeeById(employeeDto, id);
        if(employeeDto1==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employeeDto1);
    }





}

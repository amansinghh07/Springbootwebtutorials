package com.example.springbootwebtutorial.services;

import com.example.springbootwebtutorial.dto.EmployeeDto;
import com.example.springbootwebtutorial.entities.Employee;
import com.example.springbootwebtutorial.exceptions.ResourceNotFoundExceptions;
import com.example.springbootwebtutorial.repositories.EmployeeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public Optional<EmployeeDto> findById(Long id) {
        return employeeRepository.findById(id)
                .map(employee -> modelMapper.map(employee, EmployeeDto.class));
    }

    public List<EmployeeDto> findAll() {
        List<Employee>employeeList=employeeRepository.findAll();
        return employeeList.stream().map
                (employee -> modelMapper.map(employee, EmployeeDto.class))
                .collect(Collectors.toList());
    }

    public EmployeeDto save(EmployeeDto employeeDto) {
        Employee employee=modelMapper.map(employeeDto, Employee.class);
        Employee toSaveEntity=employeeRepository.save(employee);
        return modelMapper.map(toSaveEntity, EmployeeDto.class);
    }

    public EmployeeDto updateEmployeeById(EmployeeDto employeeDto,Long id) {
      /*  Employee employeeEntity=modelMapper.map(employeeDto, Employee.class);
        employeeEntity.setId(id);
        Employee savedEntity=employeeRepository.save(employeeEntity);
        return modelMapper.map(savedEntity, EmployeeDto.class);*/
        Employee employee = employeeRepository.findById(id)
                .orElseGet(Employee::new);
//        employee.setId(id);
        employee.setName(employeeDto.getName());
        employee.setEmail(employeeDto.getEmail());
        employee.setAge(employeeDto.getAge());
        employee.setIsActive(employeeDto.getIsActive());
        employee.setDateOfJoining(employeeDto.getDateOfJoining());
        Employee savedEntity = employeeRepository.save(employee);
        return modelMapper.map(savedEntity, EmployeeDto.class);
    }
    public boolean isExistsByEmployeeId(Long employeeId) {
        boolean exists=employeeRepository.existsById(employeeId);
        if(!exists) throw new ResourceNotFoundExceptions("Employee not found with id:-"+employeeId);
        return true;
    }
    public boolean deleteEmployeeById(Long id) {
        isExistsByEmployeeId(id);
            employeeRepository.deleteById(id);
            return true;
    }

    public EmployeeDto updatePartialEmployeeById(Map<String, Object> updates, Long employeeId) {
//        boolean exists = employeeRepository.existsById(employeeId);
//        if (!exists) return null;
        isExistsByEmployeeId(employeeId);

        Employee employee = employeeRepository.findById(employeeId).get();

        updates.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.findField(Employee.class, field);

            if (fieldToBeUpdated != null) {
                fieldToBeUpdated.setAccessible(true);
                ReflectionUtils.setField(fieldToBeUpdated, employee, value);
            }
        });

        return modelMapper.map(employeeRepository.save(employee), EmployeeDto.class);
    }
}

package com.example.springbootwebtutorial.dto;

import com.example.springbootwebtutorial.annotations.EmployeeRoleValidation;
import com.example.springbootwebtutorial.annotations.PrimeValidation;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDto {
    private Long id;
    @NotBlank(message = "Name of the user cannot be blank")
    @Size(min = 3,max = 10,message = "Number of character should be in the range: [3,10]")
    private String name;
    @NotBlank(message = "Name of the user cannot be blank")
    @Email
    private String email;
    @Max(value =80,message =    "Age of the employee cannot be more than 80..")
    @Min(value =18,message = "Age of the employee cannot be less than 18")
    private Integer age;
    @NotBlank(message = "Role of the employee cannot be blank")
//    @Pattern(regexp = "^(ADMIN|USER)$",message = "Role of the employee can either be USER or ADMIN")
    @EmployeeRoleValidation
    private String role;
    @NotNull(message = "salary of the employee should not be null")
    @Positive(message = "salary of employee should be positive")
    private Integer salary;
    @NotNull(message = "Employee code cannot be null")
    @PrimeValidation(message = "Employee code must be a prime number")
    private Integer employeeCode;
    @PastOrPresent(message = "DateOfJoining field in employee cannot be in future")
    private LocalDate dateOfJoining;
    private Boolean isActive;
}

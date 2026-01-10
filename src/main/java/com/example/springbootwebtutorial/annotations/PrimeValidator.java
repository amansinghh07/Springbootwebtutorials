package com.example.springbootwebtutorial.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PrimeValidator implements ConstraintValidator<PrimeValidation,Integer> {
    @Override
    public boolean isValid(Integer empCode, ConstraintValidatorContext constraintValidatorContext) {
        if(empCode==null){
            return true;
        }
        for(int i=2;i*i<=empCode;i++){
            if(empCode%i==0){
                return false;
            }
        }
        return true;
    }
}

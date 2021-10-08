package com.egen.hsms.registration.exception;

import java.util.HashMap;
import java.util.Map;
import javax.validation.ConstraintViolationException;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.egen.hsms.common.model.RestApiResponse;

@RestControllerAdvice(basePackages = { "com.egen.hsms.registratin" })
public class ValidationHandlingControllerAdvice {

	@ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String, String> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
		
		Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
                );
        
        return errors;
    }
	
	@ExceptionHandler(ConstraintViolationException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public Map<String, String> onConstraintValidationException(ConstraintViolationException ex) {
		
		Map<String, String> errors = new HashMap<>();		
		ex.getConstraintViolations().forEach(error ->{
			errors.put(error.getPropertyPath().toString(), error.getMessage());
		});

		//return RestApiResponse.ERROR.setResponse(errors).setMessage("Validation fail");
		return errors;
  }
	
}

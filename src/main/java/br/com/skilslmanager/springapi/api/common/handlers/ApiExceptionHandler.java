package br.com.skilslmanager.springapi.api.common.handlers;

import br.com.skilslmanager.springapi.api.common.dtos.ErrorResponse;
import br.com.skilslmanager.springapi.api.common.dtos.ValidationErrorResponse;
import br.com.skilslmanager.springapi.core.exceptions.JwtServiceException;
import br.com.skilslmanager.springapi.core.exceptions.ModelNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(ModelNotFoundException.class)
    @ResponseStatus(code = HttpStatus.NOT_FOUND)
    public ErrorResponse handleModelNotFoundException(ModelNotFoundException exception) {
        return ErrorResponse.builder().message(exception.getLocalizedMessage()).build();
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public ValidationErrorResponse handleArgumentNotValidException(MethodArgumentNotValidException exception) {
      var errors = exception.getBindingResult().getFieldErrors().stream()
               .collect(Collectors.groupingBy(
                       fieldError ->
                           fieldError.getField(),
                           Collectors.mapping(
                                   fieldError ->
                                       fieldError.getDefaultMessage(),
                                       Collectors.toList())

                           ));

            return ValidationErrorResponse.builder().message("Validation Errors").errors(errors).build();
    }

    @ExceptionHandler(JwtServiceException.class)
    @ResponseStatus(code = HttpStatus.UNAUTHORIZED)
    public ErrorResponse handleJwtServiceException(JwtServiceException exception) {
        return ErrorResponse.builder().message(exception.getLocalizedMessage()).build();
    }
}

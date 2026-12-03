package az.ticketbook.ticketbook.exceptions;

import az.ticketbook.ticketbook.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice // bu class butun controllerin exceptionlarini tutur, cavabi JSON kimi qaytarir. Spring bunu bean edir.
public class GlobalExceptionHandler{

    @ExceptionHandler(EventNotFoundException.class) // Bu exception gelende bu metodu chagirir
    @ResponseStatus(HttpStatus.NOT_FOUND) // Cavabin esl HTTP status kodu 404 olsun.

    public ErrorResponse handleEventNotFound(EventNotFoundException exception){

            return new ErrorResponse(404, exception.getMessage());
        }

    @ExceptionHandler(InvalidEventException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleInvalidEvent(InvalidEventException exception){
        return new ErrorResponse(400, exception.getMessage());
    }


}

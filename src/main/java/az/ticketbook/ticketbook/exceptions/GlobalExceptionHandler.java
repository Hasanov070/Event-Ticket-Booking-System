package az.ticketbook.ticketbook.exceptions;

import az.ticketbook.ticketbook.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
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

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleUnreadableJson(HttpMessageNotReadableException exception) {
        return new ErrorResponse(400, "Sorğunun formatı səhvdir. Tarix nümunəsi: 2027-09-19T15:00:00");
    }

    /*Postman  →  JSON gəlir
              │
              ▼
          Jackson: "19.09.2027 15:00" → LocalDateTime?  ❌ format tanınmır
              │     HttpMessageNotReadableException atır
              │
              ✗  EventController.createEvent()  ← bura heç çatılmır
              ✗  EventService.createEvent()     ← bura da
              │
              ▼
          Spring: "Bunu tutan @ExceptionHandler varmı?"
              │     GlobalExceptionHandler-də yalnız bizim 2 exception var → yoxdur
              ▼
          Spring öz qaydası ilə cavab verir: 400 + standart format*/



    /*Eger bunu yazmasaydiq event in ichinde InvalidEventStatusException atilanda Spring onu hansi
    * HTTP kodu  oldugunu bilmeyecekdi ve POSTMANA 500 Internal Server error qaytacaqdi amma bilirik,
    * serverde bele bir problem yoxdu.
    * @ExceptionHandler(InvalidEventStatusException) Springe deyirki lahiyenin harasinda bele bir xeta alsan tut.
    *
    * @ResponseStatus(HttpStatus.CONFLICT) ise mushteriye 409 conflict kodun gonderir, yeni serverde problem yoxdur
    * user gonderinde bir problem var o demekdi.*/
    @ExceptionHandler(InvalidEventStatusException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleInvalidEventStatus(InvalidEventStatusException exception){
        return new ErrorResponse(409, exception.getMessage());
    }


}

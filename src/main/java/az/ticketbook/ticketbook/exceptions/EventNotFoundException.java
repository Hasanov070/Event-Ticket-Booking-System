package az.ticketbook.ticketbook.exceptions;

public class EventNotFoundException extends RuntimeException {



    public EventNotFoundException(Long id) {
        super("Tədbir tapılmadı. ID: " + id);
    }



}

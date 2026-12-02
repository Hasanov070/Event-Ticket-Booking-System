package az.ticketbook.ticketbook.exceptions;

public class InvalidEventException extends RuntimeException {


    public InvalidEventException(String message) {
        super(message);
    }

    /*Burada sual yanara bilerki biz neye gore adi Exception yox Runtime exceptiondan istifade eledik sebeb adi exception istifade eleseydik
    * metodun imzasina throws... yazmaq mecburidir, buda o demekdirki biz try catch ichine salmaliydiq. Indi invalid exceptioni biz yazanda
    * gerek metodun sonunda public Event createEvent(...) throws InvalidEventException { ... }  bele yazaq*/
}

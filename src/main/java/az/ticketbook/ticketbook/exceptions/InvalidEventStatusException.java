package az.ticketbook.ticketbook.exceptions;

/* Sual yarana biler ki, neye gore bizde artiq InvalidEventException ola-ola ikinci bir exception yaradiriq?
- Sebeb odur ki, bunlarin menasi ve HTTP status kodlari ferqlidir:
- InvalidEventException -> user-in gonderdiyi melumat sehv olanda ishleyir (meselen tutum = -5) ve 400 Bad Request qaytarir.
- InvalidEventStatusException -> user-in sorgusu duzgundur, amma tedbirin indiki statusu buna icaze vermir
- (meselen artiq COMPLETED olmush tedbiri yeniden publish etmek isteyir). Buna gore de 409 Conflict qaytaracagiq. */
public class InvalidEventStatusException extends RuntimeException {

    /* RuntimeException-dan extends edirik ki, metodlarin bashliginda her defe "throws InvalidEventStatusException"
    - yazmaga mecbur qalmayaq (unchecked exception olsun). super(message) ise yazdigimiz xeta mesajini
    - Java-nin esas RuntimeException sinfine oturur ki, sonra exception.getMessage() ile oxuya bilek. */
    public InvalidEventStatusException(String message) {
        super(message);
    }
}

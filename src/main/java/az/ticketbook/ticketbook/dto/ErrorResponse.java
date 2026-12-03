package az.ticketbook.ticketbook.dto;

/*Global Exception hadnling 500 evezine 400 ve yaxud 404 qatmaq
* Bizi buarda esas meqsedimiz exceptionlari duzgun http status kodlarina esasen
* ve seliqeli json formatina chevirmekdir.
*
*
* Biz evvelceden test eden zaman gorurduk ki, EventNotFoundException ve InvalidEventException
* ikiside 500 xeta kodudu bizde burdan anlaya bilmirik ki sebeb nedir. 500 ise o demekdir ki, serverde nese sindi
* halbuki hechne simayib user sehv melumat gonderib.
*
*
* Bizim kohne lahiyemizde exceptionlari
*
* try {
    Ticket ticket = ticketService.getTicketById(id);
    System.out.println(ticket);
} catch (TicketNotFoundException e) {
    System.out.println(e.getMessage());
}
*
*
* bele tuturduq. Biz hemin metodu yenede istifade ede bilerik bu bizim uchun problem deil amma.
*  Meselen springde expcetopnlari controller daxilinde yazib sorgulari ele gondere bilerdik meselen
*
* @GetMapping("/{id}")
public EventResponse getEventById(@PathVariable Long id) {
    try {
        return eventService.getEventById(id);
    } catch (EventNotFoundException e) {
        // ... 404 qaytar
    }
}
*
* Bunu bele yazsaq bizim esas problemiz o olacaq gelecekde her method uchun biraz try-catch
* yazaq buda kodu uzandirir ve DRY prinsipine ziddir. DONT REPEAT YOURSELF.
*
* Bes sual yarana bilerki exceptionlar hara gedir?
*
*  EventService          throw new EventNotFoundException(999)
     │  (tutulmadı)
     ▼
EventController       (tutulmadı)
     │
     ▼
Spring                "Bu exception-u tutan kimsə varmı?"
     │
     ├── Yoxdur  ──▶  500 Internal Server Error   (indiki vəziyyət)
     │
     └── Var     ──▶  GlobalExceptionHandler-dəki uyğun metod  ──▶  404 + bizim JSON
     *
     *
     * Biz buna gorede DTO icihnde bir Error response yazaraq bu problemi hell etmeye chalishacyaiq.*/

import java.time.LocalDateTime;

public class ErrorResponse {


    private int status;
    private String message;
    private LocalDateTime timestamp; // xetanin ne zaman bash verdiyini gosterir


    public ErrorResponse(int status, String message) {
        this.status = status;
        this.message = message;
        this.timestamp = LocalDateTime.now();     // bele dusune bilerik ki constructor da avtomik now() olur, nece ki event avtomatik DRAFT statusunda olur eyni qaydadi.

    }
    // Yanliz getter istifade edirik java -> json yadimizdadirki json olmasa field jsonda gorsenmir.
    public int getStatus() { return status; }
    public String getMessage() { return message; }
    public LocalDateTime getTimestamp() { return timestamp; }

}

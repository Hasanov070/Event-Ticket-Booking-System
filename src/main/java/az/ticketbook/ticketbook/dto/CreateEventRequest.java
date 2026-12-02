package az.ticketbook.ticketbook.dto;

/*Indi biz dto nedir ne uchun lazimdir ve biz bunu projectimizde nece istifade edeceyik onu oyrenirik. Biz isteyirik ki, istifadechi
* web uzerinden sorgulari gondersin bunun esasinda da server cavab vere bilsin buna gore biz postman istifade edeceyik. Amma postman
* sorgulari json faylinda oxuya bilir, java formatinda ise yox ona gorede bele bir usul olaraq melumatlar json formatinda getmelidir.
* springin daxilinde jackson kitabxanasi var hansiki bunu avtomatik edir. gelen json fayllarini -> java objectine chevriri. Bunun uchun
* getter metodundan istifade edir. Meselen getName() varsa jsonda name olaraq gorunur.
*
*
*
* Mesele burasindadir ki, POST sorgusuna gelen JSONu neye chevire bilerik, Event chevire bilmerik
*
* Chunki istifadechi ID ve status gondermemelidir. bunlar sistem terefinden verilir.'
*
*
* Ona gorede yanliz istifadechinin gondere bileceyi saheleri saxlayan bir class yaradiriqki
*
*
* DTO nun menasi data transfer object dir. DTO qatlar arasinda melumatlari dashiyan bir qutu kimi dushune bilerik. Burda bizim biznes
* mentiqimiz olmur.
* */


import az.ticketbook.ticketbook.entity.Event;
import az.ticketbook.ticketbook.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;


public class CreateEventRequest {

    private String name;
    private String description;
    private String location;
    private LocalDateTime eventDate;
    private int capacity;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDateTime getEventDate() {
        return eventDate;
    }
    public void setEventDate(LocalDateTime eventDate) {
        this.eventDate = eventDate;
    }

    public int getCapacity() {
        return capacity;
    }
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}




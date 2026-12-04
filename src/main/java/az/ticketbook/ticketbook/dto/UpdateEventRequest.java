package az.ticketbook.ticketbook.dto;

/*  PUT /api/events/{id}
*
* bu dersde esas oyrenceyimiz bizim tedbirleri update elemeyimizdir.
*
* public void updateTicket(Long id, String newTitle, String newDescription, TicketPriority newTicketPriority) {
    Ticket ticket = getTicketById(id);        // 1. tap (yoxdursa exception)
    ticket.updateTicket(newTitle, newDescription, newTicketPriority);   // 2. dəyiş
}
*
* biz evvelki core java projectimizde flow bele idi tap -> yoxla -> deyish -> saxla
* Yeni olan sadece bunun HTTP uzerinden gelmesidir.
*
* PUT vs POST
* POST -> yeni tedbir yarat (ID-ni sistem verir)
* PUT -> movcud tedbiri yenile (ID-ni sen gosterirsen)
*
* PUT da esas qayda gerek butun saheleri gonderek, gondermediyimiz sahe null qalir.
* Senedde biz sozu duzeltmek uchun butun sehifeni yeniden yazib vermek kimidir.*/


import java.time.LocalDateTime;

public class UpdateEventRequest {

    private String name;
    private String description;
    private String location;
    private LocalDateTime eventDate;
    private int capacity;

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getEventDate() {
        return eventDate;
    }

    public void setEventDate(LocalDateTime eventDate) {
        this.eventDate = eventDate;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /*Bir sual yarana bilerki CreateEventRequest de de her shey eynidi biz ozumuzu tekrarlamiriq? Xeyr chunki gelecekde bizim bu classlar bir birinden
    * business logic olaraq deyishecek ona gore de bele tutmagimiz daha vaciibdir.
    *
    * Bir diger mesele Bizim tekralanan exceptionlarimiz var ki create ve update classinda chox vacibdir biz bu tekrarin qarshsin nece ala bilerik dushunende
    * Aglima dusunurem ki, men service metodunun ichine birdene void method yaradim ve exceptionlari ora qoyum lazim olanda da chagirim istifade edim. Buna gorede ayrica Evert*/
}

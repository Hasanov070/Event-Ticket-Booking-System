package az.ticketbook.ticketbook.entity;

import java.time.LocalDateTime;
import az.ticketbook.ticketbook.enums.EventStatus;
import java.time.format.DateTimeFormatter;


public class Event {


    private Long id;  // ID = 1
    private String name; // Name = Formula 1 Grand Prix Baku
    private String description; // International racing event
    private String location; // Baku City Circuit
    private LocalDateTime eventDate; // 2027-09-19T15:00
    private int capacity; //  5000
    private EventStatus status; // DRAFT




    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");


/*Example verilen adlardi*/


    // Constructor hazirlayaraq yeni event yaradarken onun melumatlarin qebul edeceyik

    public  Event(
            Long id,
            String name,
            String description,
            String location,
            String eventDate,
            int capacity
    )
    /*Burada bele bir sual yarana bilerki niye statusu parametr kim qebul etmedik chunki, bizim qaydamiza esasen her bir event yaranarken
    * DRAFT kimi yaranmalidi. Eger bir basha parametr kimi yazsa idik o zaman istifadechi hansi statusda istese yarada bilerdi bizde heleki bele
    * bir shey istmeirik.*/

    {
        this.id = id;
        this.name = name;
        this.description = description;
        this.location = location;
        this.eventDate = LocalDateTime.parse(eventDate, FORMATTER);
        this.capacity = capacity;
        this.status = EventStatus.DRAFT;

    }


    // Getter methodlari

    public Long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getDescription(){
        return description;
    }

    public String getLocation(){
        return location;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = LocalDateTime.parse(eventDate, FORMATTER);
    }

    public int getCapacity(){
        return  capacity;
    }

    public EventStatus getStatus() {
        return status;
    }


    // Setter methodlari

    /*Sual yarana bilerki, neye gore biz ID ve status uchun setter methodlari yazmadiq chunki sebeb budurki, biz isteyirik ki, ID event
    * yaradilanda deyishdirmesin ve status event yaradilanda DRAFT kimi yaransin.*/

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setEventDate(LocalDateTime eventDate) {
        this.eventDate = eventDate;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    // toString Mehtod

    @Override
    public String toString() {
        return "Event{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", location='" + location + '\'' +
                ", eventDate=" + eventDate.format(FORMATTER) +
                ", capacity=" + capacity +
                ", status=" + status +
                '}';
    }
}

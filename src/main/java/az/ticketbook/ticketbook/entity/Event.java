package az.ticketbook.ticketbook.entity;

import java.time.LocalDateTime;
import az.ticketbook.ticketbook.enums.EventStatus;
import az.ticketbook.ticketbook.exceptions.InvalidEventStatusException;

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
            String name,
            String description,
            String location,
            LocalDateTime eventDate,
            int capacity
    )
    /*Burada bele bir sual yarana bilerki niye statusu parametr kim qebul etmedik chunki, bizim qaydamiza esasen her bir event yaranarken
    * DRAFT kimi yaranmalidi. Eger bir basha parametr kimi yazsa idik o zaman istifadechi hansi statusda istese yarada bilerdi bizde heleki bele
    * bir shey istmeirik.*/

    {
        this.name = name;
        this.description = description;
        this.location = location;
        this.eventDate = eventDate;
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

    public LocalDateTime getEventDate() {
        return eventDate;
    }

    public int getCapacity(){
        return  capacity;
    }

    public EventStatus getStatus() {
        return status;
    }

    /*            Publish                  Finish event
  DRAFT  ───────────▶  PUBLISHED  ───────────────▶  COMPLETED
    │                      │
    │ Cancel               │ Cancel
    ▼                      ▼
  CANCELLED            CANCELLED*/


/*Men burda anlamaga chalishiram ki neye gore bu 3 metodu biz EventService e yox, ancaq eventin
* ichinde yazdiq?
*
* Sebeb od ki, status field i Event in ozune mexsusdur. Eger biz Event de adi setStatus() yazsaydiq,
* gelecekde bashqa bir Service meselen dushunek ki bookingservice yaziriq hemin moment qaydani unudub DRAFT tedbirini
* bir basha COMPLETED yaza biler ede biler. Qaydani bizim Eventin ichine qoymagla obketyi qoruyuurq
* Bu o demekdir ki icazesiz statusa kechmek olmur.*/


    /*TEdbiri satisha chixarmaq uchundu. State diagrama gore yanliz DRAFT statusunda olan tedbir PUBLISHED ola biler.
    * Eger tedbir artiq PUBLISHED COMPLETED ve yaxud Canceled edilibse, if ishleyir ve bize xeta verir*/
    public void publish() {
        if (status != EventStatus.DRAFT) {
            throw new InvalidEventStatusException(
                    "Yalnız DRAFT tədbir yayımlana bilər. İndiki status: " + status);
        }
        status = EventStatus.PUBLISHED;
    }

/*Tedbir kechirlib bitdikden sonra statusunu baglamaq uchundur. Yalniz staishda olan (PUBLISHED) tedbir
* COMPLTED ola biler. Hech bir yayimlanmamish tedbir ve ya legv olunmush tedbir COMPLETE ola bilmez.*/
    public void complete() {
        if (status != EventStatus.PUBLISHED) {
            throw new InvalidEventStatusException(
                    "Yalnız PUBLISHED tədbir başa çata bilər. İndiki status: " + status);
        }
        status = EventStatus.COMPLETED;
    }

/*Burda biz && ve operatorundan istifade edirik, yeni status hem DRAFT deilse hemde PUBLISHED deilse xeta at demekdi.
* Yeni ki ancaq DRAFT ve yaxud PUBLISHED olan eveni cancel etmek olar. COMPLETED ve CANCELLED son statuslardi, onlardan
* hech yere getmek olmur.*/
    public void cancel() {
        if (status != EventStatus.DRAFT && status != EventStatus.PUBLISHED) {
            throw new InvalidEventStatusException(
                    "Yalnız DRAFT və ya PUBLISHED tədbir ləğv edilə bilər. İndiki status: " + status);
        }
        status = EventStatus.CANCELLED;
    }




    // Setter methodlari

    /*Sual yarana bilerki, neye gore biz status uchun setter methodlari yazmadiq chunki sebeb budurki, biz isteyirik ki, status event yaradilanda DRAFT kimi yaransin.
    * setId() var amma onu yanliz EventRepository.save() chagiracaq.*/

    public void setId(Long id){
        this.id = id;
    }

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

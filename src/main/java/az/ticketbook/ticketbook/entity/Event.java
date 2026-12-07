package az.ticketbook.ticketbook.entity;

import java.time.LocalDateTime;
import az.ticketbook.ticketbook.enums.EventStatus;
import az.ticketbook.ticketbook.exceptions.InvalidEventStatusException;
/*Spring Boot 3+ versiyalarinda JPA standartlarin bu paketden gelir.
* @Entity, @Table, @Id, @GeneratedValue kimi bazara aid butun annotationlar burdadir*/
import jakarta.persistence.*;

import java.time.format.DateTimeFormatter;

/*@Entity Hibernate e bildirirki bu adi java classi deil verilenler bazasinda bir
* cedvele qarshiliq gelir.
* Eger biz bunu yazmasaydiq, Hibernate bu classi gormezden gelecekdi ve postgrasde hech bir
* cedvel yaradilmayacaqdi.*/
@Entity
/*@Table(name = "events) ile bazadaki cedvelin adini konkret teyin edir.
* Sual yarana bilerki neye gore yazdiq? yazmasaydiq Hibernate class adi ile eyni
* "event" adli cedvel yaradilacaqdir. SQL standartlarina gore cedvel adlari cem halinda
* "events"  yazilirki hem seliqeli olsun hemde gelecekde SQL achar sozleri ile adlar toqqushmasin*/
@Table(name = "events")
public class Event {


    /*@Id bu field in cedvelindeki esas achar (Primary Key - hersetri unikal tanidan sutun)
    * oldugu bildirir. Her @Entity classinin ichinde mutleq @Id olmalidir yoxsa JPA xeta verir.*/
    @Id
    /*@GeneratedValue(strategy = GenerationType.IDENTITY) ID nomrelerini avtomatik artirilmasini
    * bir basha postgreSQL in oz ohdesine buraxir.
    * Evvelceden biz bunlari el ile yazirdiq indi buna ehtiyac yoxdur POSTGRES hell edecek*/
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // ID = 1

/*Bu fieldlerin uzerinde annotion olmasa bele POSTGRES sutunlari ozu yarada bilir
* meselen name, eventDate -> event_date bu shekilde davam edecek*/
    private String name; // Name = Formula 1 Grand Prix Baku
    private String description; // International racing event
    private String location; // Baku City Circuit
    private LocalDateTime eventDate; // 2027-09-19T15:00
    private int capacity; //  5000
    private String imageUrl;
    /*Bu hissede men yeni field elave etsem yeni erro alacam ve application ishlemeycek. chunki Flywayda istifade olunan schema
    * ile menim fieldler arasinda ferq var ona gore bu xetani bize hibernate verir. biz application prorperties de update i validate eledik
    * o demekdiki hibernate gedib yoxlayacaq gorecek her shey yolundadimi, evvelceden sutunlari duzurdu amma indi ancaq yoxlayir
    *
    * Ashagida aldigim erroru gosterirem
    * aused by: org.hibernate.tool.schema.spi.SchemaManagementException: Schema validation: missing column [image_url] in table [events]
	at org.hibernate.tool.schema.internal.AbstractSchemaValidator.validateTable(AbstractSchemaValidator.java:141) ~[hibernate-core-7.4.15.Final.jar:7.4.15.Final]
	at org.hibernate.tool.schema.internal.GroupedSchemaValidatorImpl.validateTables(GroupedSchemaValidatorImpl.java:42) ~[hibernate-core-7.4.15.Final.jar:7.4.15.Final]
	at org.hibernate.tool.schema.internal.AbstractSchemaValidator.performValidation(AbstractSchemaValidator.java:97) ~[hibernate-core-7.4.15.Final.jar:7.4.15.Final]
	at org.hibernate.tool.schema.internal.AbstractSchemaValidator.doValidation(AbstractSchemaValidator.java:75) ~[hibernate-core-7.4.15.Final.jar:7.4.15.Final]
	at org.hibernate.tool.schema.spi.SchemaManagementToolCoordinator.performDatabaseAction(SchemaManagementToolCoordinator.java:278) ~[hibernate-core-7.4.15.Final.jar:7.4.15.Final]
	at org.hibernate.tool.schema.spi.SchemaManagementToolCoordinator.lambda$process$1(SchemaManagementToolCoordinator.java:101) ~[hibernate-core-7.4.15.Final.jar:7.4.15.Final]
	at java.base/java.util.HashMap.forEach(HashMap.java:1430) ~[na:na]
	at org.hibernate.tool.schema.spi.SchemaManagementToolCoordinator.process(SchemaManagementToolCoordinator.java:100) ~[hibernate-core-7.4.15.Final.jar:7.4.15.Final].*/


    /* Sual yarana bilerki neye gore @Enumerated(EnumType.STRING) yazdiq?
   Cavab budur ki, bunu yazmasaydiq Hibernate susmaya gore (ORDINAL) enum deyerlerini bazaya sira nomresi kimi
   yazacaqdi (DRAFT -> 0, PUBLISHED -> 1, COMPLETED -> 2). Sabah enum-un ortasina yeni status elave etsek
   bazadaki kohne reqemler qarishardi. EnumType.STRING yazmaqla bazada birbasha "DRAFT", "PUBLISHED" kimi aydin metn saxlayiriq. */
    @Enumerated(EnumType.STRING)
    private EventStatus status; // DRAFT



    /* static ve final olan deyishenleri JPA avtomatik gormezden gelir — yeni bazada "formatter" adli lazimsiz sutun yaratmir. */
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

/*Men burda anlamag achalishiram ki, bizim 5 parametrli contructormuz ola ola neye gore
* bu bosh contructor neye lazimdi?
* Sbeb odukri, Hibernate bazadan melumat oxuyanda (SELECT * FROM events) evvelce bu bosh contructor ile
* ichi bosh bir Event obyekti yaradir, sonra ise bazadaki sutun deyerlerini bir bir ichine doldurur
* Bosh contructor olmasa Hibernate obyekti yarada bilmeyib xeta verer.
*
* Bes yaxshi bunu basha duhsduk niye public yox private yox protected yazdiq?
*
* Chunki public yazmasaydiq kimse sehven new Event() yazib butun fieldleri null olan olan yarimchiq
* bir tedbiq yarada bilerdi. Protected yazmaqla hem oz qaydamizi qoruryuq hemde JPA/Hibernate in bu
* constructora chatmasina icaze veirirk*/
    protected Event() {
    }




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

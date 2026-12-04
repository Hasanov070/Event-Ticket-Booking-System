package az.ticketbook.ticketbook.dto;

import az.ticketbook.ticketbook.entity.Event;
import az.ticketbook.ticketbook.enums.EventStatus;

import java.time.LocalDateTime;

/*Postman ──JSON──▶ CreateEventRequest ──▶ Controller ──▶ Service ──▶ Repository
Postman ◀──JSON── Event (entity) ◀────── Controller ◀── Service ◀──
                  ↑
         gedishde DTO var qayidishda yox*/

/*Sorgu gedende user ID ve status gondere bilmir, cavabda ise biz entityni oldugu kimi qaytaririq. Bu dersde
* bunu DTO ile edeceyik*/

/*Indi DTO ile Entity arasinda ki ferqe baxaq
*
* Entity  sistemin daxili melumatidi
* esas Service, repository ve database uchundu
* biznes mentiqi ola biler bezen meselen status qaydlari kimi balaca bir sheyler
* deyishende ancaq daxili qerar olur
*
*
*
* DTO
*
* APInin xarici gorunushudu
* Postman, frontend, mobil tetbiq
* Biznes mentiqi yoxdur sadece qutudur.
* Deyishende butun istifadechilere tesir edir.*/

/*Biz niye Entity bir basha qaytarmiriq?
* Onsuz indi butun event saheleri gorsenmelidir indi bir bununla bagli problem yoxdur.
* Amma gelecekde lahiye boyuyende biz diger rollar elave edende artig veziyyet deyishe biler. Ona gorede biz oyrenmeliyik
* Meselen
* Dushunek ki, sabah Event classina createdByAdminID elave etsek o zaman Jackson getterleri tapib avtomatik JSON a elave edecek
* bizde security cehetden istemirik ki bele bir shey olsun
*
* 2ci mesele daxilden deyishende API sinir. Event de name i title adlandirsaq. JSONda name -> title olacaqdir. Front da bunu oxuya bilmeyecke
* 3cu mesele database entitylerin bir birine elaqesi olur, meselen ferz edek ki Event<-> Booking Jackson onlari
* chevirmeye chalishanda sonsuz dovreye dushe biler ve lazimsiz sorgular gondere biler*/

/*Her zaman yadimizda saxlamaliqki, Controller den hech vaxt entity qaytarma Hemishe DTO qaytar qizil qaydadir.*/



/*Men test eledikde gorurem ki, fieldlar elifba sirasi ile gelir buda menim xoshuma gelmir isyiterem ki ardicilliqla gelsin buna gorede,
* elifba sirasi ile duzulmeyin isteyirem. Bunun esas meseleso Jackson 3 de default olaraq qayda deyishib elifba sirasi ile duzulur. Problemdimi?
* xeyr sadece visual baximdan ilkin novbede chashmaq istemirem deye elave metod yazacam ki sira ile versin postmanda gore bilim.*/


import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"id", "name", "description", "location", "eventDate", "capacity", "status"})


public class EventResponse {

    private Long id;
    private String name;
    private String description;
    private String location;
    private LocalDateTime eventDate;
    private int capacity;
    private EventStatus status;


/*Bir sual yarana bilerki niye gore burda id ve status var ama CreateEventRequest de yoxdur. Tedbir yaradilanda
* (CreateEventRequest) user ozu id ve status gondere bilmezdi bunu sistem teyin edir. Tedbir yarandiqdan sonra
* (EventResponse) ise user artiq sistemin verdiyi id ni (1) ve status u (draft) gormelirdirki, hemin tedbiri sonradan
* tapa bilsin ve ya yayimlaya bilsin.*/

    public EventResponse(Event event) {
        this.id = event.getId();
        this.name = event.getName();
        this.description = event.getDescription();
        this.location = event.getLocation();
        this.eventDate = event.getEventDate();
        this.capacity = event.getCapacity();
        this.status = event.getStatus();
    }
    /*Bizim bu yazdigimiz hal hazirda Event obketlerini goturur ve qebul edir, ve onun ichindeki olan butun melumatlari
    * bir-bir EventResponse obyektinin sahelerine kochurur. Buna programlashdirmada Mapping deyilir (kochurme/ chevrilme)
    *
    *
    * Niye gore bele yazdiq, chunki constructor sayesinde EventController de 7 setir setter metodlari yazmaq yerine cemi 1
    * setirle new EventResponse(event) yazib hazir cavab obyektini duzelde bilerik.*/



    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
        return description;
    }
    public String getLocation() {
        return location;
    }
    public LocalDateTime getEventDate() {
        return eventDate;
    }
    public int getCapacity() {
        return capacity;
    }
    public EventStatus getStatus() {
        return status;
    }

    /*{

    Test eledikden sonra cavabimiz bele gorunecek
  "id": 1,
  "name": "Formula 1",
  "description": "Azerbaijan Grand Prix",
  "location": "Baku",
  "eventDate": "2027-09-19T15:00:00",
  "capacity": 5000


  Status yoxa chixdi, hech bir xeta yoxdur. Status sessizce itdi. Chunki Jackson private fieldlere baxmir
  O obyekte cholden baxir, yeni yanliz public olani gorur. Bizim istifade elediyimiz encapsulation a aiddir.

  Field obyektin ne saxladigidir, getter ise neyi gosterdiyidir. getter olmayanda field var, amma qapi yoxdur, ona gored
  jackson onu tapa bilmir.
}*/



    /*EventReponse obyektini yaratdiqdan sonra onun ichindeki melumatlarin deyishdilrilmesine ehtiyac yoxdur
    * Biz onu yaradiriq ve JSON kimi user e gonderirik.
    *
    * Bes biz niye bosh contructor yazmadiq chunki
    * CreateEventRequest JSON dan Java istiqametinde ishleyir, spring e gelen JSON dan obyekt yaratmaq uchun
    * bosh constructor a ehtiyac duyurdu
    *
    * EventResponse ise eks istiqametde Javadan JSON a istiqametinde ishleyir, spring e bu obyekti
     */

    /*[ MÜŞTƏRİ (Postman / Brauzer) ]
   │  "Mənə 1 nömrəli yeməyi gətir!"
   │  GET /api/events/1
   ▼
┌──────────────────────────────────────────────────────────────────┐
│  1. OFİSİANT (EventController)                                   │
│     • @PathVariable ilə sifariş kağızına "1" yazır               │
│     • Mətbəxə səslənir: eventService.getEventById(1L)            │
└───────────────────────────────┬──────────────────────────────────┘
                                │
                                ▼
┌──────────────────────────────────────────────────────────────────┐
│  2. BAŞ AŞPAZ (EventService)                                     │
│     • Anbardardan 1 nömrəli qazanı istəyir                       │
│     • Qaydaya baxır: Yemək varmı?                                │
│        ├── YOXDURSA ──► "Belə yemək yoxdur!" (Exception atır)    │
│        └── VARSA    ──► Hazır qazanı Ofisianta uzadır            │
└───────────────────────────────┬──────────────────────────────────┘
                                │
                                ▼
┌──────────────────────────────────────────────────────────────────┐
│  3. ANBARDAR / SOYUDUCU (EventRepository)                        │
│     • Rəfdən ID=1 olan QAZANI (Event) tapıb çıxarır              │
└───────────────────────────────┬──────────────────────────────────┘
                                │
                  [ QAZAN: Event obyekti ]
                  (Mətbəx qabıdır: içində yeməklə yanaşı
                   dəfnə yarpağı, gizli resept kodları,
                   gələcəkdə 5000 oturacaq siyahısı var)
                                │
                                ▼
┌──────────────────────────────────────────────────────────────────┐
│  4. OFİSİANTIN SERVİS MASASI (EventController)                   │
│     • Qazanı birbaşa zala — müştərinin masasına aparmır!         │
│     • new EventResponse(event) işlədir:                          │
│       Qazandan yalnız yeyilməli olan 7 məlumatı götürüb          │
│       TƏMİZ BOŞQABA (EventResponse DTO) çəkir.                   │
└───────────────────────────────┬──────────────────────────────────┘
                                │
                  [ BOŞQAB: EventResponse ]
                                │
                                ▼
[ MÜŞTƏRİ (Postman / Brauzer) ]
   ◄── @RestController boşqabı JSON formatında masaya qoyur (200 OK)*/

}


package az.ticketbook.ticketbook.entity;

import az.ticketbook.ticketbook.enums.EventStatus;
import az.ticketbook.ticketbook.enums.SeatStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;

/*Entity hibernate e bildirirki, bu classin obyektlerini verilenlerin bazasi ile elaqelendir.*/
@Entity
@Table(name = "seats") //Hemin cedvelin adini gosterir, bu flyway ile yaratdigimiz seats cedvelidir.
public class Seat {

/*Bes yaxshi bele bir sual yarana bilerki, hibernate her oturacagi nece taniyir.
* @Id  deyirki, bu sahe oturacagin oz kimlidir, Meselen A-17 bir neche tedbirde ola biler, amma
* her Seat setrinin oz idsi var.*/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //IDENTITY ile PostgresSQL hemin IDni INSERT zamani
    // yaradir. On gorede biz constructor a ID vermeyimze ehtiyac yoxdur.
    private Long id;

/*Seat hansi tedbirle baglidir? */
    @ManyToOne
    @JoinColumn(name = "event_id") // Postgresde bu elaqe seats.event_id sutununda saxlanilir.
    private Event event; // Java da oturacagin aid oldugu tedbiri Event obyekti kimi saxlayiriq.


    /*Bes valuelari niye bele saxlayiriq?
    *
    *
    * String seatNumber
    *
    * A-17 hem herf , hem reqem dashiyan bir oturacaq etiketidir.
    *
    * BigDecimal price
    *
    * 150.50 kimi. PostGreSql de buna NUMERIC(10,2) uygun gelir.*/
    private String seatNumber;
    private BigDecimal price;


    /*Java da statusu enumun muyyen etdiyi deyerlerden sechirik.
    * @Enumarted(EnumType.String) hibernate e deyirki, bazaya statsusun adini meselen AVAILABLE yazsin*/
    @Enumerated(EnumType.STRING)
    private SeatStatus status;

    /*Biz Event in ichinde de bosh protected constructor yaratmishdiq ama gelin yene tekrar edek ki, sebeb ne idi
    * biz bosh contructor yaradirdiq.
    * Bunun sebebi hibernate ile elaqelidir. tesevvur edek ki dunen oturacaq yaratdiq
    * ve PostgreSQL de saxladiq. Bugun aplikayani achdiq ve hemin oturacagi geri getirmek isteyirik
    * PostgreSql bize melumati qaytarir ama java hemin melumati Seat obyektine chevirmelidir.
    * Bu ishide bizim uchun hibernate gorur.
    *
    * Step by step gedek ilkin veziyyetde
    *
    * Seat seat = new Seat();
    * | Field | Dəyər |
|---|---|
| id | null |
| event | null |
| seatNumber | null |
| price | null |
| status | null |
*
* Hibernate ise sonra bazadan gelen melumatlari fieldleri doldurur.
* | Field | Dəyər |
|---|---|
| id | 101 |
| event | Concert obyekti |
| seatNumber | A-17 |
| price | 150.00 |
| status | SOLD |
*
* Biz burda @Id annotation bir basha field uzerinde yazdigimiz uchun
* hibernate field access istifade ede bilir. Buna gore de private fieldleri
* setter olmadan doldura bilir.
*
* Bes yaxshi aglima sual geldiki bosh constructoru silsek nece olar?
* Java-da ozumuz hech bir constructor yazmayanda compiler avtomatik bosh constructor yaradir.
* Amma ozumuz parametrli constructor yazan kimi java avtomatik bosh constructor yaratmagi dayandirir.
* JPA entity uchun ise esas parametrsiz public ve ya protected constructor teleb olunur.*/
    protected Seat(){

    }
    /*Bele bir sualda verekki eger protected yox public olsaydi nece olardi.
    * Onda SeatService daxilinde istenilen developer bele obyekt yarada bilerdi
    *
    * Seat seat = new Seat();
    *
    * Butun melumatlari null olan bir oturacaq yaranardi.*/


    // Parametrli contructor
    public Seat(Event incomingEvent, String incomingSeatNumber, BigDecimal incomingPrice){
        this.event = incomingEvent;
        this.seatNumber = incomingSeatNumber;
        this.price = incomingPrice;
        this.status = SeatStatus.AVAILABLE;
    }


    /*Revision uchun bir sualda verek neye gore biz getterden istifade edirik
    * Sebeb bundan ibaretdirki, butun fieldlari private etmishik
    * private o demekdirki, bashqa class hemin fielde birbasha muraciet ede bilmez.
    * Bes yaxshi onda biz melumati nece elde ede bilerik?
    * Burda bizim komeyimize getter ve setterler chatdir
    * meselen getter olmasaydi
    * SeatService daxilinde yazardiq ki*

    System.out.println(seat.price);
    *
    * hemin anda bize compile error alacagdiq.
    *
    * amma bize lazimdirki, qiymetleri oxuyaq buna gore getter yaziriq./
     */

    public Event getEvent() {
        return event;
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public SeatStatus getStatus() {
        return status;
    }
}

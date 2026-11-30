package az.ticketbook.ticketbook.repository;

import az.ticketbook.ticketbook.entity.Event;
import org.springframework.stereotype.Repository;

import java.util.LinkedHashMap;
import java.util.Map;

/*Burada Repository o spring e deyirki hemin class melumatlarin saxlanilmasina aiddir ve spring terefinden idare olunmalidir*/
@Repository
public class EventRepository {

    // Bu hissede biz ozumuz new EventRepository() termininden istifade etmirik. Oyrediyimiz kimi bu ishi bize Spring komek edecek.


    // Amma biz diqqetle baxsaq gorerik ki, LinkedHashMap uchun biz new keyworddunden istifade edirik chunki biz ozumuz yaradiriq.
    private final Map<Long, Event> events =
            new LinkedHashMap<>();


    //private = map e bashqa classdan muraciet etmek olmur
    // final = map e sonradan bashqa obyekt menimsildile bilmez
    // map = key ve value formatinda melumat saxlayan interfacedir.
    // Long = eventin IDsi --> Key
    // Event = event ozu valuesi ---> Value
    // LinkedHashMap = melumatlarin elave edilme ardicilligi ile saxlayan MAP implementasiyasi
    // events = field in adi



}

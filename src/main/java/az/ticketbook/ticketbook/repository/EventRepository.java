package az.ticketbook.ticketbook.repository;

import az.ticketbook.ticketbook.entity.Event;
import org.springframework.stereotype.Repository;

import java.util.*;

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

// Sual yarana bilerki, final halda mapa yeni Event elave ede bilirikmi?
    // Cavab beli
    // Chunki final map in daxilinde melumatlarin deyishdirilmesine deil, Map e olan istinadin deyishmesine mane
    // olur




    //-------------------------SAVE EVENT METHOD---------------------------------------


    // Burada metodumuz Event tipinde obyekt qebul edir ve Event tipinde obyekt qaytarir.
    public  Event save(Event event){
        // Burada getter methodu vasitesi ile event in IDsini elde edirik
        Long id = event.getId();
        // Bu methodlar biz artiq event obyektini LinkedHashMap daxilinde saxliyiriq.
        events.put(id, event);
        //LinkedHashMap da da key-value formatinda saxliyriyq ki bize rahat olsun

        return  event;
    }



    //-------------------------FIND ALL EVENTS METHOD---------------------------------------
    /*Bele bir mesele varki, bunu sade dilde izah edek dushunek ki biz skafa baxiriq ve orada iki goz var
    * Keyler ve valuelar(eventler) indi bizdende isteyirlerki biz eventlerin hamisin gostermeliyiik. Bunun uchunde
    * shkafin nomreisn yox skhafin ichindekiler lazimdi.
    *
    *
    *
    * event.values() ne edir?
    *
    * bu method map daxilinde ki butun valuelari bize teqdim edir. Biz yanliz orijinal valuelari goturduk. hechne deyishmedi
    *
    *
    * indi sual yaranirki biz arraylist yaratmaliyiq amma niye. Chunki bizim metodumuz  beledir.
    *
    * public List <Event> findAll()
    *
    * Burada javaya soz vermishdik ki, metodumuz List<Event> qaytaracaq. Amma events.values bize Collection<Event> qaytaracaq
    *Ona gore de yaza bilmerik bir basha. Buna gorede biz hemin collection dan yeni ArrayList yaradiriq
    * */
    public List<Event> findAll() {

        Collection<Event> eventCollection = events.values();

        List<Event> eventList = new ArrayList<>(eventCollection);

        return eventList;
    }
/*Bes yeni event obyektleri yaranmir? Xeyr. Bu hisse chox vacibdir. Biz new ArrayList yaziriq, new Event yazmiriq. */
}

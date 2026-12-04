package az.ticketbook.ticketbook.repository;

import az.ticketbook.ticketbook.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public interface EventRepository extends JpaRepository<Event, Long> {

    /* Men burda anlamaga chalishiram ki, evvelki derslerde bu fayl boyuk bir "class" idi, ichinde
    ConcurrentHashMap, nextId++ ve bir neche uzun metod var idi. Indi ise ichi tam bosh bir "interface" oldu.
    Neye gore bele oldu?
    Cavab budur ki, artiq melumatlari ozumuz RAM-da (Map-de) saxlamiriq — her shey PostgreSQL bazasina gedir.
    Spring Data JPA o qeder agillidir ki, biz sadece "interface" yazib JpaRepository-den extends edende,
    proqram ishe dushen anda Spring arxa planda bizim yerimize bu interfeysi implement eden hazir
    bir class yaradir ve butun SQL sorgularini (INSERT, SELECT, UPDATE, DELETE) ozu avtomatik yazir. */

    /* Bes yaxshi, JpaRepository<Event, Long> ichindeki bu iki tip ne demekdir?
    1) Event -> Bu repository hansi @Entity cedveli ile ishleyecek? Cavab: Event cedveli ("events").
    2) Long  -> Hemin Event cedvelinin @Id (Primary Key) sutununun tipi nedir?
    Bunu yazmasaydiq Spring hansi cedvele ve hansi ID tipine gore axtarish edeceyini bilmezdi. */

    /* Elave sual: Bes niye evvelki kimi class-in ustune @Repository annotation-i yazmadiq?
    Chunki Spring-de bir interfeys JpaRepository-den extends edirse, Spring avtomatik onun bir
    Repository Bean-i oldugunu basha dushur ve EventService-e inject eliuir */

    /*EventController   → dəyişmədi
    EventService        → dəyişmədi
    EventRepository     → Map  ──▶  PostgreSQL*/

























    //------------------------------- createEvent() ve avtomatik ID yaradilmasi-------------------


    /*Bizim kohne simple event ticketing de IDni chagiran verirdi ve bize problem yaradirdi
    * ilkin olaraq istifacechi ID yazirdi buda o demek idiki istifadechi baxmali idiki hansi ID boshdur.
    * Eger yanlishliqla ID yazilsa idi bunun uchun biz duplicateException atirdiq. Amma real sistemlerde IDni sistem ozu verir
    * Bizde bunu melheli shekilde geleceyik. Biz hal hazirda real database yerine Map istifade edirik bunu gelecekde dataabase e deyisceheiyk
    * Orda da @GenerateValue anotation dan istifade edeceyik
    *
    *
    *
    *
    *
    * Biz burada AtomicLong istifade etmeliyik. Sbeb odurki, biz oyrenmishdik ki bean default olaraq
    * singleton dur.Butun tetbiqimizde birdene EventRepository var. Elave olaraq spring de web her sorgunu ayri thread de ishledi
    * meselen ferz edekki iki admin eyni anda tedbir yaradarsa nextID+
    *
    *1. nextId-ni oxu        (thread A: 5)      (thread B: 5)
    2.1 əlavə et           (thread A: 6)      (thread B: 6)
    3. geri yaz             (thread A: 6)      (thread B: 6)
    *
    *
    *
    * Netice de her iki tedbir ID = 5 alir ve Map biri digerin qiymetini silir. Buna biz race condition
    * deyirk ve chox ciddi problemdi. Bunun qarshisin almaq uchun biz AtomicLong methodundan istifade edeceyik,
    * hansiki bu problemi hell edir. (atomic) yeni bolunmez edir.
    *
//    * */
//
//    private final Map<Long, Event> events = new ConcurrentHashMap<>();
//
//    private final AtomicLong idGenerator = new AtomicLong(1);
//
//// Bu method hem yeni tedbir yaratmaq (create) hemde yaranmish tedbiri update elemek uchun istifade oluncaq method olacaqdir
//    public Event save(Event event) {
//        // Burada yoxlayirq ki gelen tedbirin IDsi vardimi?
//        if(event.getId() == null){
//            // Eger IDsi nulldusa demeli bu yeni tedbir olacaqdir
//            //idGenerator.getAndIncrement() cari reqem hansidisa onun ustune bir gelib qeyd edecekdir.
//
//            event.setId(idGenerator.getAndIncrement());
//        }
//
//        // Biz tedbiri map daxilinde saxliyiriq (Key = ID, Value = event obyektdi)
//        //Eger bu ID mapde yoxdusa yeni bir tedbir yaracaqdir.
//        // Eger yox event varsa kohne melumat yenisi ile evez oluncaqdir.
//
//        events.put(event.getId(), event);
//
//        //Sonda artiq IDsi olan ve yaddashda saxlanilmish tedbiri geri qaytaririrq.
//
//        return event;
//
//
//    }
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
////     Bu hissede biz ozumuz new EventRepository() termininden istifade etmirik. Oyrediyimiz kimi bu ishi bize Spring komek edecek.
////
////
////    // Amma biz diqqetle baxsaq gorerik ki, LinkedHashMap uchun biz new keyworddunden istifade edirik chunki biz ozumuz yaradiriq.
////    private final Map<Long, Event> events =
////            new LinkedHashMap<>();
////
////
////    //private = map e bashqa classdan muraciet etmek olmur
////    // final = map e sonradan bashqa obyekt menimsildile bilmez
////    // map = key ve value formatinda melumat saxlayan interfacedir.
////    // Long = eventin IDsi --> Key
////    // Event = event ozu valuesi ---> Value
////    // LinkedHashMap = melumatlarin elave edilme ardicilligi ile saxlayan MAP implementasiyasi
////    // events = field in adi
////
//// Sual yarana bilerki, final halda mapa yeni Event elave ede bilirikmi?
////    // Cavab beli
////    // Chunki final map in daxilinde melumatlarin deyishdirilmesine deil, Map e olan istinadin deyishmesine mane
////    // olur
////
////
////
////
////    //-------------------------SAVE EVENT METHOD---------------------------------------
////
////
////    // Burada metodumuz Event tipinde obyekt qebul edir ve Event tipinde obyekt qaytarir.
////    public  Event save(Event event){
////        // Burada getter methodu vasitesi ile event in IDsini elde edirik
////        Long id = event.getId();
////        // Bu methodlar biz artiq event obyektini LinkedHashMap daxilinde saxliyiriq.
////        events.put(id, event);
////        //LinkedHashMap da da key-value formatinda saxliyriyq ki bize rahat olsun
////
////        return  event;
////    }
//
//
//
//
//
//
//    //-------------------------FIND ALL EVENTS METHOD---------------------------------------
//    /*Bele bir mesele varki, bunu sade dilde izah edek dushunek ki biz skafa baxiriq ve orada iki goz var
//    * Keyler ve valuelar(eventler) indi bizdende isteyirlerki biz eventlerin hamisin gostermeliyiik. Bunun uchunde
//    * shkafin nomreisn yox skhafin ichindekiler lazimdi.
//    *
//    *
//    *
//    * event.values() ne edir?
//    *
//    * bu method map daxilinde ki butun valuelari bize teqdim edir. Biz yanliz orijinal valuelari goturduk. hechne deyishmedi
//    *
//    *
//    * indi sual yaranirki biz arraylist yaratmaliyiq amma niye. Chunki bizim metodumuz  beledir.
//    *
//    * public List <Event> findAll()
//    *
//    * Burada javaya soz vermishdik ki, metodumuz List<Event> qaytaracaq. Amma events.values bize Collection<Event> qaytaracaq
//    *Ona gore de yaza bilmerik bir basha. Buna gorede biz hemin collection dan yeni ArrayList yaradiriq
//    * */
//    public List<Event> findAll() {
//
//        Collection<Event> eventCollection = events.values();
//
//        List<Event> eventList = new ArrayList<>(eventCollection);
//
//        return eventList;
//    }
///*Bes yeni event obyektleri yaranmir? Xeyr. Bu hisse chox vacibdir. Biz new ArrayList yaziriq, new Event yazmiriq. */
//
//
//    //-------------------------FIND BY ID EVENTS METHOD---------------------------------------
///*
//* Biz evvelceden oyrenmishdik ki,
//*
//* public Event findById(Long id) {
//
//    Event event = events.get(id);
//
//    return event;
//}
//*
//*
//* Biz bele bir usulla eventlerimi IDlerine gore tapa bilerdik. Amma burada bele bir problem yarana bilerki,
//* Event event = findById(100L); Eger idsi 100 olan event movcud deilse o zaman events.get() bize null qaytaracaq. getName chagirsaq, bize nullpointer
//* qaytaracaq. Bunu handle elemek olar amma oyrenirik deye ferqli usullar yoxlamaq lazimdir. Bunun uchunde arashdirdigim zaman Optional istifade ede bilceyimi gordum
//*
//*
//*
//* Optional o demekdir ki event olada biler olmayada biler. Bunu qarishdirmaq olmaz ki optional ozu event deil, o event
//* obyektini oz daxilinde saxlayan bir struktordu.
//*
//*
//* Burada bizim esas ustunlyumuz odurki metodu chagiran Eventin tapilmamasi ehtimaliini nezere almali oldugunu
//* metodun return type-indan basha dushur
//*
//*
//*
//* Optional.ofNullable() her iki veziyyetde ozu idare edir. Buna gore de bizim elave if-else yazmagimiza ehtiyac qalmir*/
//
//    public Optional<Event> findById(Long id) {
//
//        Event event = events.get(id);
//
//        Optional<Event> optionalEvent = Optional.ofNullable(event);
//
//        return optionalEvent;
//    }
//
//    //-------------------------DELETE BY ID EVENTS METHOD---------------------------------------
//
//
//    // Biz burada void istifade edirik ki hech bir deyer qaytarmadigini bildirir. Ona gore biz void ishledirik
//    public void deleteById(Long id) {
//
//        events.remove(id);
//
//    }
//
//
//    //-------------------------EXISTS BY ID EVENTS METHOD---------------------------------------
//
//    public boolean existsById(Long id) {
//
//        boolean exists = events.containsKey(id);
//
//        return exists;
//    }
//
//    /*Burada biz sadece ID nin olub olmadigin yoxlayib bize true yoxsa false value vermeyini isteyirik ki servicede biz business rulelari
//    * yazanda bize rahat olsun*/

}

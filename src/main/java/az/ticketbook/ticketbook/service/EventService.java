package az.ticketbook.ticketbook.service;

import az.ticketbook.ticketbook.dto.CreateEventRequest;
import az.ticketbook.ticketbook.dto.EventResponse;
import az.ticketbook.ticketbook.dto.UpdateEventRequest;
import az.ticketbook.ticketbook.entity.Event;
import az.ticketbook.ticketbook.exceptions.EventNotFoundException;
import az.ticketbook.ticketbook.exceptions.InvalidEventException;
import az.ticketbook.ticketbook.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/*Burada goruruk ki, EventService EventRepository ile birlikde ishlemek isteyir. Ona gore de biz burada
* constructor injection dan istifade edeceyik*/




@Service // burada service bildirir ki, bu class programin business logic hissesidir.

public class EventService {

    private final  EventRepository eventRepository; // field

// Dependency = bir classin ishlemesi uchun lazim olan bashqa obyekt. Burda EventService in dependency si
    // EventRepositorydi.


    public EventService(EventRepository eventRepository) { //parametr
        this.eventRepository = eventRepository;

        // Bu setri yazmasan ne olar? Paramtr consturctor biten kimi itir, field ise bosh qalir
        /*Amma final oldugu uchun java buna icaze vermir  ve bize compile error atir. variable eventRepository
        * might not have been initialized. final bizi bu sehvden qoruyur.*/
    }

    /*Biz oyrenmishdik ki, 3 cur injection methodumuz var. Constructor, setter ve field. Burada constructor injection istifade
    * edirik ki, birinisi repository olmadan EventService yaradila bilmez ve yarimchiq oject ola bilmez. final keywordu istifade edirik esas ferq budur
    * buda o demekdirki field bir defe teyin olunur sonradan bashqa objectle evez edile bilmez. Bununla birlikde bizim test yazamigiz daha rahat olacaq
    * gelecekde bununla bagli oyrenerek test edecem.*/

    // Bir point bizde final referansi deyishdirilmez edir, obyektin ozunu yox. Yeniki evertRepository = bashqaRepo olmaz
    // Amma eventRepository.save(event); olar burada objectin ichi deyishir buda normaldi.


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
    2.1 əlavə et             (thread A: 6)      (thread B: 6)
    3. geri yaz             (thread A: 6)      (thread B: 6)
    *
    *
    *
    * Netice de her iki tedbir ID = 5 alir ve Map biri digerin qiymetini silir. Buna biz race condition
    * deyirk ve chox ciddi problemdi. Bunun qarshisin almaq uchun biz AtomicLong methodundan istifade edeceyik,
    * hansiki bu problemi hell edir. (atomic) yeni bolunmez edir.
    *
    * */



    public EventResponse createEvent(CreateEventRequest request) {
        validateEvent(request.getName(), request.getLocation(), request.getCapacity(), request.getEventDate());

        Event event = new Event(
                request.getName().trim(),
                request.getDescription(),
                request.getLocation(),
                request.getEventDate(),
                request.getCapacity()
        );

        Event savedEvent = eventRepository.save(event);
        return new EventResponse(savedEvent);
    }







//    public Event createEvent(String name, String description, String location, LocalDateTime eventDate, int capacity){
//
//        // bu hissede id ve status yoxdur o sistem terefinden verilecek
//
//
//        // Bu hissede biz exceptionlar veririk ki, rahat bilek
//        if (name == null || name.isBlank()) {
//            throw new InvalidEventException("Tədbirin adı boş ola bilməz");
//        }
//
//        if (capacity <= 0) {
//            throw new InvalidEventException("Tutum 0-dan böyük olmalıdır");
//        }
//
//
//        // Bu hissede ise biz string date inden bizim sistemin Time in veririk ki, kechmishde tedbir yaratmaq kimi bir
//        //insident yashanmasin
//        if (eventDate == null || eventDate.isBefore(LocalDateTime.now())) {
//            throw new InvalidEventException("Tədbirin tarixi gələcəkdə olmalıdır");
//        }
//
//
//        Event event = new Event(name.trim(), description, location, eventDate, capacity);
//
//        return eventRepository.save(event);// Bu hissede yeni melumatlari biz repository iye oturmeliyik
//
//    }

    /*Bizim repository de yazdigimiz metodlari indi service in ichinde yazib istifade edeceyik.*/

    /*Butun tedbirler*/

   /* public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }*/
    public List<EventResponse> getAllEvents() {                                   // ← DƏYİŞDİ
        List<Event> events = eventRepository.findAll();
        List<EventResponse> responses = new ArrayList<>();

        for (Event event : events) {
            responses.add(new EventResponse(event));
        }

        return responses;
    }







    public EventResponse getEventById(Long id) {
        Optional<Event> optionalEvent = eventRepository.findById(id);

        if (optionalEvent.isEmpty()) {
            throw new EventNotFoundException(id);
        }

        return new EventResponse(optionalEvent.get());
    }


    /*// getEventByID
    *//*Bizim optional oyrediyimiz metodu ID ile axtarmada istifade ederek ishimizi asanlashdiririq*//*

    public Event getEventById(Long id) {
        Optional<Event> optionalEvent = eventRepository.findById(id);

        if (optionalEvent.isEmpty()) {

            throw new EventNotFoundException(id);
        }

        return optionalEvent.get();
    }*/


    //DeleteEvent()

    // Burada repositoryunun daxilinde existsById istifade elemishdik eyni burda da biz yalandan
    // gosterik ki olmamish eventi silsin, ona gore daha duzgun melumat vermish oluruq.

    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new EventNotFoundException(id);
        }
        eventRepository.deleteById(id);
    }


    /*Bu yazdigimiz metodu yanliz EventService in ozu istifade ede biler, void hechne qaytarmir eger her shey duzgundurse hechne elemir.
    *
    *
    *  Bes biz chagiranda ne bash verir
    *
    * validateEvent( request.getName(), request.getCapacity(), request.getEventDate() )
                     │                    │                      │
                     ▼                    ▼                      ▼
validateEvent( String name,         int capacity,       LocalDateTime eventDate )
*
* Esas mesele ise sira vacibdir, sirani deyishsek java xeta verecek, chunki tipler uygun gelmeyecek*/
    private void validateEvent(String name, String location, int capacity, LocalDateTime eventDate) {
        if (name == null || name.isBlank()) {
            throw new InvalidEventException("Tədbirin adı boş ola bilməz");
        }

        if (location == null || location.isBlank()){
            throw new InvalidEventException("Tədbirin məkanı boş ola bilməz");
        }

        if (capacity <= 0) {
            throw new InvalidEventException("Tutum 0-dan böyük olmalıdır");
        }
        if (eventDate == null || eventDate.isBefore(LocalDateTime.now())) {
            throw new InvalidEventException("Tədbirin tarixi gələcəkdə olmalıdır");
        }
    }

/*Evvelki derslerde optional yoxlamisini tap yoxdusa EventNotFoundException at hem
* getEventById, hemde updateEvent ichinde tekrar-tekrar yazmishdiq. Indi ise bu 3 yemi metodda lazim olacaq deye
* Kod tekrari olmasin deye DRY prinsipine esasen onu ayri private helper metoduna chixardiriq
* validateEvent() den ferqi odurki metod void deil ve tapdigi hazir Eventin obyektini geri qaytarir.*/



    private Event findEventOrThrow(Long id) {
        Optional<Event> optionalEvent = eventRepository.findById(id);
        if (optionalEvent.isEmpty()) {
            throw new EventNotFoundException(id);
        }
        return optionalEvent.get();
    }



    /*Burda servicesin ishi chox sadedir. chunki biznes qaydasini ozu yoxlamir, sadece 3 addimi elaqelendirir.
    * Binci findEventOrThrow(id) -> tebdiri tapir yoxdursa 404 not found atir
    * event.publish() -> event obyektine dyeirki yayimla icaze yoxdursa 409 at
    * eventReposiotry.save(event) -> deyishmish veziyyeti yaddasha yazir (gelecekde real database istifade
    * edende UPDATE gondermek uchun save() chagirmaq laizmdir.*/
    public EventResponse publishEvent(Long id) {
        Event event = findEventOrThrow(id);
        event.publish();
        Event savedEvent = eventRepository.save(event);
        return new EventResponse(savedEvent);

    }

    /*Uygun olaraq mentiqle tedbiri COMPLETED statusuna kechirir, yanliz
    * PUBLISHED statusundadirsa ugurlu olacaq esk halda Event.complete xeta atacaq.*/
    public EventResponse completeEvent(Long id) {
        Event event = findEventOrThrow(id);
        event.complete();
        Event savedEvent = eventRepository.save(event);
        return new EventResponse(savedEvent);
    }

    /*Tedbiri Cancel statusuna kechirir.
    * Tedbir DRAFT ya PUBLISHEDdirse legv olunacaq, COMPLETEDdirse 409 xetasi verecek*/
    public EventResponse cancelEvent(Long id){
        Event event = findEventOrThrow(id);
        event.cancel();
        Event savedEvent = eventRepository.save(event);
        return new EventResponse(savedEvent);
    }


    public EventResponse updateEvent(Long id, UpdateEventRequest request){

        //Tapmaq metodu
        Optional<Event> optionalEvent = eventRepository.findById(id);
        if (optionalEvent.isEmpty()) {
            throw new EventNotFoundException(id);
        }
        Event event = optionalEvent.get();


        //Yoxlamaq Metodu
        validateEvent(request.getName(), request.getLocation(), request.getCapacity(), request.getEventDate());


        // Update elemek metodu
        event.setName(request.getName().trim());
        event.setDescription(request.getDescription());
        event.setLocation(request.getLocation());
        event.setEventDate(request.getEventDate());
        event.setCapacity(request.getCapacity());

        // Saxlamaq metodu
        Event savedEvent = eventRepository.save(event);
        return new EventResponse(savedEvent);
    }






































}

package az.ticketbook.ticketbook.controller;

import az.ticketbook.ticketbook.dto.CreateEventRequest;
import az.ticketbook.ticketbook.dto.EventResponse;
import az.ticketbook.ticketbook.dto.UpdateEventRequest;
import az.ticketbook.ticketbook.entity.Event;
import az.ticketbook.ticketbook.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
/*RestController spring e bildirirki, bu class HTTP sorgularini qebul eden REST API
 * controllerdir. En onemli ozelliyi odurki java obyektlerini avtomatik json formatina chevirir
 *
 *
 * Belede bir sual yanara bilerki biz neye gore @Controller yazmadig, chunki @Controller adeten HTML
 * sehifesi chixarmaq uchun istifade olunur. Bizim lahiyemiz REST API, bu o demekdikri hem web e hem mobile ve ya
 * POSTMAN a JSON formatinda gondermelidir..*/
@RequestMapping("/api/events")
/*bu classin ichindeki butun metodlarin ortag unvan bashligidir. her metodun ustunde tekrar-tekrar /api/events
 * yazmamaq uchun bir basha burda qeyd edeirik kifayet edir*/



public class EventController {

/*Men burda anlamaga chalishiram ki, neye gore biz controller ichinde eventService yazmishiq
* Sebeb odurki, biz architecture da qeyd elemishik ki Layered Monolithic Architecture
* yeni (Controller -> Service -> Repository) qaydasina gore Controller hech vaxt bir basha
* Repository ile danishmamlidir. Eger biz burda eventRepositoryini chagirsaydiq onda EventService de
* yazdigimiz butun biznes qaydalarini ishlede bilmezdik, ve sehv melumatlar bir basha yaddasha yazilardi.*/
    private final EventService eventService;
    /*Biz burda constructor injectiondan istifade etdik, chunki, spring in ozunun yaratdigi hazir EventService obketini
    * Bean i avtomatik oturmesi uchun constructor injectiondan istifade etdik. finalida ona gore yazdiq
    * ki, EventController yaradildiqdan sonra eventService e sehven null ve ya bashqa obyekt menimsedile bilmesin*/

    /*Burda ise EventControllre ozunun biznes mentiqi yoxdur, yazmir ona gore EventService e ehtiyaci var
     * Spring EventService ni obyejtini constructor vasitesile oturur.*/
    public EventController(EventService eventService) {
        this.eventService = eventService;
    }




    //---------------------------------------------------------------------------------
    /*@GetMapping de burada sistemde hech bir melumati deyishdirmirik ve ya silmiirk,
    * sadece movcud siyahini oxuyurruq. HTTP de melumatlari oxumaq uchun her zaman GET metodundan istifade edirik
    * */
    // GET /api/events
    @GetMapping

    /*Neye gore list chunki tek bir tedbir yox sistemdeki butun tedbirleri qaytardigimiz uchun
    * siyahi (LIST) tipi sechmishik, yaddashda hech bir tedbir olmasa bele, bu metod xeta vermir
    * ve istifadechiye bosh JSON qaytarir.*/
    public List<EventResponse> getAllEvents() {
        return eventService.getAllEvents();
    }

    // GET /api/events/1

    /*Bu hissede ise bize butun tedbirleri yox sadece konkret tedbiri IDsine gore sechib
    * tapmagimizi isteyir. User hemin reqemi URL ichinde gonderir*/
    @GetMapping("/{id}")

    /*{id} spring e deyirki burdaki reqem sabit diel deyishendir her hansisa reqem ola biler*/

    /*Bes yaxshi @PathVariable ne edir onun ishi nedi? URL ile Java arasinda korpu rolun oynayir
    * Meselen deyirki Get URL yolunda olan (path) sonundaki {id} yerine dushen 1 reqemini gotur ve getir
    * Java metodundaki Long ID deyisheninin ichine qoy.*/

    public EventResponse getEventById(@PathVariable Long id) {
        return eventService.getEventById(id);
    }


    /*HTTP POST sorgularini qebul edir classin ustunde ve POST /api/events unvanina gelen sorgulari tutur
    *
    *
    * Sual yarana bilerki neye gore GetMapping yox PostMapping?
    *
    * Cavab budur ki, biz burda movcud olan melumati oxumuruq sisteme yeni melumat gonderirik*/
    @PostMapping
    /*Bu hissede ise biz user e 201 HTTP status kodu qaytarir. Normalda spring ugurlu soyguya 200 OK
    * mesajin gonderir. AMA REST API qaydalarina gore yeni obyekt yarananda 201 Created gonderilir.
    * Buda o demekdirki qarshi teref emeliyyatin sadece oxuma deil yeni yaratmaq oldugun bilsin. */
    @ResponseStatus(HttpStatus.CREATED)
    /*Bu hissede RequestBoby nedir?
    *
    * User Postmanda body -> raw -> JSON bolmeisnde melumat gonderende Spring hemin JSON metnini oxuyur
    * ve avtomatik olaraq Java-daki CreateEventRequest obyektini doldurur.
    *
    * @RequestBody yazmasaydiq, Spring gelen JSON metnini oxumazdi ve request obyektinde butun fieldler null gelerdi
    *
    *
    * Bizde bu sebebden Event ichinde yox ayrica CreateEventRequest (DTO) yazdiq, esas meqsedi yanliz
    * kenardan gelen melumati qebul etmek uchun yaradilmish sade dashiyicidi. User id ve status yaza bilmir
    * bunlar sistem terefinden verilir.*/
    public EventResponse createEvent(@RequestBody CreateEventRequest request) {


        /*Bu hissede ise EventController hech bir yoxlama elemir, sadece request qutusundaki olan 5 melumati
        * getter metodu ile chixarir ve EventService.createEvent metoduna oturur.
        * EventService qaydalari yoxlayirki meselen qeyd olunan tarix bugunden sonra olsun sonra ise
        * Butun qeydleri EventRepository e yazir
        *
        * Axirda ise yaranmish Event objecti return olunur ve @RestController onu avtomatik JSON faylina chervirib
        * user e gosterir.*/
        return eventService.createEvent(request);
    }

    // DELETE /api/events/1

        /*Evvelki id ile axtardigimiz kimi burda da eyni mentqi istifade edeceyik, bizim full eventi yazmagimza ehtiyac yoxdur,
        * sadece olaraq id sine gore sileceyik */
        @DeleteMapping("/{id}")
        /*Burda ise emeliyyat bitende ugurlu oldugu halda 204 No Content status kodunu qaytarsin. REST API
        * Standartlarina gore hech bir mezmun qaytarilmadiqda 204 No content qaytarmalidi.  */
        @ResponseStatus(HttpStatus.NO_CONTENT)
        /*Bu hissede ise eyni qayda da oldugu kimi @PathVariable id yerine yazilan reqemi goturub Java
        * metodundaki deyishenin yerine oturur, bunu yazmasaydiq spring url den hemin reqemi oxuya bilmezdi.*/
        public void deleteEvent(@PathVariable Long id) {
            /*EventController hech bir basha EventRepository ye muraciet edib event.remove(id) etmir. Ishi EventService
            *  e verirki evvelce bayag yazdigimiz if (!eventRepository.existsById(id)) yoxlanilmasi ishlesin
            * Bu o demekdirki yeni silinmek isteyen tedbir yoxdursa o zaman sistem sakit dayanmasin ve bize exception vere bilsin*/
            eventService.deleteEvent(id);
        }


    /*Evvelki id ile sildiyimiz ve axtardigimiz kimi burda da eyni mentiqi istifade edeceyik, hansi tedbiri
- yenileyeceyimizi bilmek uchun id sine gore tapacagiq. REST API standartlarina gore movcud melumati
- yenileyende PUT istifade olunur ve ugurlu olanda avtomatik 200 OK status kodunu qaytarir. */
    @PutMapping("/{id}")
        /*Bu hissede ise eyni qayda da oldugu kimi @PathVariable id yerine yazilan reqemi goturub Java
- metodundaki deyishenin yerine oturur, @RequestBody ise Postman-dan gonderilen yeni JSON melumatlarini
- oxuyub UpdateEventRequest obyektine chevirir, bunu yazmasaydiq spring json-u oxuya bilmezdi.*/
    public EventResponse updateEvent(@PathVariable Long id, @RequestBody UpdateEventRequest request) {
            /*EventController hech bir birbasha EventRepository ye muraciet edib melumati deyishmir. Ishi EventService
- e verir ki evvelce bayag yazdigimiz yoxlanilmalar ishlesin
- Bu o demekdir ki yeni yenilenmek isteyen tedbir yoxdursa ve ya gonderilen melumatlar sehvdirse sistem sakit dayanmasin ve bize exception vere bilsin*/
        return eventService.updateEvent(id, request);
    }


    /*Sual yarana bilerki, neye gore statusu deyishirikse @PutMapping yox @PostMapping istifade edirik
    * axi biz update uchun @PutMapping istifade elemishdik
    * Chunki PUT butun melumatlari bu yeni JSON body ile evez et demekdir ve elave olaraq
    * @RequestBody teleb edir. Burda ise hech bir JSON body gondermirik (@RequestBody yoxdur)
    * sadece sistemde konkret bir emeliyyat yeni PUBLISH, COMPELETE, ve CANCEL icra edirik.
    * REST standartlarinda bele emeliyyatlar uchun POST ishledilir.
    * Elave @ResponseStatus yazmiriq, chunki yeni obyekt yaratmiriq movcud olan tedbiri
    * uygun format 200 OK ile qaytaririq
    * */


    //POST /api/events/1/publish
    @PostMapping("/{id}/publish")
    public EventResponse publishEvent(@PathVariable Long id){
        return eventService.publishEvent(id);
    }

    //POST /api/events/1/complete
    @PostMapping("/{id}/complete")
    public EventResponse completeEvent(@PathVariable Long id){
        return eventService.completeEvent(id);
    }

    //POST /api/events/1/cancel
    @PostMapping("/{id}/cancel")
    public EventResponse cancelEvent(@PathVariable Long id){
        return eventService.cancelEvent(id);
    }



}

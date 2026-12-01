package az.ticketbook.ticketbook.service;

import az.ticketbook.ticketbook.repository.EventRepository;
import org.springframework.stereotype.Service;

/*Burada goruruk ki, EventService EventRepository ile birlikde ishlemek isteyir. Ona gore de biz burada
* constructor injection dan istifade edeceyik*/
@Service // burada service bildirir ki, bu class programin business logic hissesidir.


public class EventService {

    private final  EventRepository eventRepository;


    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }
}

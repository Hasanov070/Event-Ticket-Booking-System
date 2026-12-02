package az.ticketbook.ticketbook;

import az.ticketbook.ticketbook.entity.Event;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import az.ticketbook.ticketbook.service.EventService;

import java.time.LocalDateTime;

@SpringBootApplication
public class TicketbookApplication {

	public static void main(String[] args) {

		// Spring in yaratdigi butun bu obyektleri ichinde saxladigi esas yaddash sahesinin konteynerin adidi.

		ApplicationContext context = SpringApplication.run(TicketbookApplication.class, args);

		//
		EventService eventService = context.getBean(EventService.class);

		Event e1 = eventService.createEvent(
				"Formula 1",
				"Azerbaijan Grand Prix",
				"Baku",
				LocalDateTime.of(2027, 9, 19, 15, 0),
				5000
		);

		Event e2 = eventService.createEvent(
				"Jazz Festival",
				"Açıq havada caz",
				"Baku",
				LocalDateTime.of(2088, 9, 19, 15, 0),
				5555
		);

		System.out.println("Tapıldı: " + eventService.getEventById(1L));

		System.out.println("Tapıldı: " + eventService.getEventById(9999L));

		System.out.println(e1);
		System.out.println(e2);
	}
}

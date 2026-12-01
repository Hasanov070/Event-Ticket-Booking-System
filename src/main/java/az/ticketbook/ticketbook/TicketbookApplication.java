package az.ticketbook.ticketbook;

import az.ticketbook.ticketbook.entity.Event;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;

@SpringBootApplication
public class TicketbookApplication {

	public static void main(String[] args) {
		SpringApplication.run(TicketbookApplication.class, args);



//		Event event = new Event(
//				1L,
//				"Formula 1",
//				"Azerbaijan Grand Prix",
//				"Baku",
//				"19.09.2027 15:00",
//				5000
//		);

//		System.out.println(event);
//		System.out.println(event.getStatus());
	}

}

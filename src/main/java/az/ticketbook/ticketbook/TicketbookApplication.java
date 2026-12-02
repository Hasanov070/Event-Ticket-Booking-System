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
		SpringApplication.run(TicketbookApplication.class, args);
	}
}

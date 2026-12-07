package az.ticketbook.ticketbook.dto;

import az.ticketbook.ticketbook.entity.Seat;
import az.ticketbook.ticketbook.enums.SeatStatus;

import java.math.BigDecimal;


/*Birdene flowya birlikde baxaq gorek necedi
* Biz Postmana konserte A-12 adli bir elave edirik
*
* CreateSeatRequest A-12 ve 15.50
*
*
* SeatService tedbiri tapir ve seat yaradilir
*
* PostgreSQL oturacagi saxliyir ve id verir
*
* SeatResponse ID, tedbir IDsi, nomre, qiymet, ve statusu verir.*/
public class SeatResponse {

    private final Long id;
    private final Long eventId;
    private final String seatNumber;
    private final BigDecimal price;
    private final SeatStatus status;


    public SeatResponse(Seat seat) {
        this.id = seat.getId();
        this.eventId = seat.getEvent().getId();
        this.seatNumber = seat.getSeatNumber();
        this.price = seat.getPrice();
        this.status = seat.getStatus();
    }

    public Long getEventId() {
        return eventId;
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

package az.ticketbook.ticketbook.dto;

/*Sual yarana bilerki neye gore biz iki ferqli dto yaradacayiq bunlar
* CreateSeatRequest ve SeatResponse olacaq
* Buna ise sebebi example ile basha dushek
* Tutaq ki, konsertin idsi 2dir ve ona A-17 oturacagini elave edirik.
* PostManda POST /api/events/2/seats/ sorgusunun body hissesine bunlari yaziriq
*
* {
  "seatNumber": "A-17",
  "price": 150.50
}
*
* Oturacaq saxlanilandan sonra bize
* {
  "id": 101,
  "eventId": 2,
  "seatNumber": "A-17",
  "price": 150.50,
  "status": "AVAILABLE"
}
* Niye cavabda daha chox melumat var chunki deyerler muxtelif yerlerden gelir.
*
* Belelikle biz basha dushe bilirik ki, CreateSeatRequest gonderilen JSON
* SeatResponse ise qaytarilan JSON u bildirir.*/




import java.math.BigDecimal;

public class CreateSeatRequest {
    private String seatNumber;
    private BigDecimal price;


    public String getSeatNumber(){
        return seatNumber;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}

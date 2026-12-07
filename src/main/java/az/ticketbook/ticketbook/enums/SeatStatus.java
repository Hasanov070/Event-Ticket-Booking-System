package az.ticketbook.ticketbook.enums;

public enum SeatStatus {
        AVAILABLE,
        HELD,
        SOLD
}

/*Burda mesele nedi biz indi ticketler uchun bir status yaradiriq. Isteyirik ki, mushteri bileti available gorsun,
* sonra bileti bir muddetlik icareleisn ondan sonra ala bilsin, eger ala bilmese bilet yeniden available ola bilsin. Esas
* business logic budur.*/

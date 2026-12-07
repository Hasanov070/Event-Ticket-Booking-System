package az.ticketbook.ticketbook.repository;

/*Biraz yene tekrrardan gedek ki, biz neye gore interface yaziriq. Normal java-da interface yazanda
* onun metodlarinin implementasiyasini bashqa class daxilinde yaziriq.
*
* meselen
* public interface Animal{
*       void makeSound();
* }
*
* public class Dog implements Animal {

    @Override
    public void makeSound() {
        System.out.println("Hav hav");
    }
}
*
*
* Bunu biz java code de oyrenmishdik*/


import az.ticketbook.ticketbook.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByEventId(Long eventId);

    /*Neye gore biz list qaytaririrq chunki tedbirin choxlu otruacagi ola biler, eger tedbirin hech bir
    * oturacagi olmasa bosh list qaytaracayq*/

    boolean existsByEventIdAndSeatNumber(
            Long eventId,
            String seatNumber
    );

    /*Burda biz eyni tedbirde olan eyni seatin dublikatinin olub olmadigini sorsuhuruq.
    * Sual belediki bu tedbirde bu nomreli oturacaq artiq movcuddurmu?*/

    /*Indi bele sual yarana bilerki, biz onsuz database terefden unique olmasi uchun elemishik axi
    * neye gore repository ichinde de yaziriq. Sebeb odurki database butunliyu qoruyub saxlaayir. Amma
    * java daxilinde biz 409 confilict mesajin qaytara bilirik. user e anlashilan xeta qaytara bilir.*/
}

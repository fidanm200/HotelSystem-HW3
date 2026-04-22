package com.hotel.system;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    static void main() {
        // hapi 1 : Inicializimi  hotelit
        Hotel myHotel = new Hotel("Hotel Key");

        // hapi 2 : shto 2 dhoma
        Room standard = new Room("101", "Standard" , new BigDecimal("150.00"));
        Room luxury = new Room("201" , "Suite", new BigDecimal("300.00"));
        myHotel.addRoom(standard);
        myHotel.addRoom(luxury);

        // hapi 3 : Regjistro mysafir
        Guest guest1 = new Guest("G-01", "Miachel", "Manager", "intern@hotel.com");
        Guest guest2 = new Guest("G-02", "Johnny", "English", "johnny@test.com");

        // hapi 4 : testing bookings
        LocalDate today = LocalDate.now();
        LocalDate nextWeek = today.plusDays(7);

        //  valid
        myHotel.makeBooking("BK-01", standard, guest1, today, nextWeek);

        // Failed booking (e zene)
        myHotel.makeBooking("BK-02", standard, guest2, today, nextWeek);

        // Testim i anulimit
        myHotel.cancelBooking("BK-01");

        // Re-book pas anulimit
        myHotel.makeBooking("BK-03", standard, guest2, today.plusDays(1), today.plusDays(3));

        // Testimi i dates se gabuar (Check-out para Check-in)
        System.out.println("\n--- Duke testuar datat e gabuara ---");
        LocalDate checkInGabim = LocalDate.now().plusDays(5);
        LocalDate checkOutGabim = LocalDate.now().plusDays(2); // Kjo date eshte para check-in

        // Ky booking duhet te deshtoje dhe te printoje mesazhin e gabimit
        myHotel.makeBooking("BK-99", luxury, guest1, checkInGabim, checkOutGabim);

        // 4. Paraqitja finale
        myHotel.showStatus();

    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class_File;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author junyong is DaShuaiGe
 */
public class BookingManagement {

    public BookingManagement() {
    }
    
    
    public void viewUpcomingbooking(String Type, DefaultTableModel model) throws Exception{
        FILE_IO F = new FILE_IO();
        List<Booking_Class> bookings = F.getAllBooking();
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = now.format(formatter);
        switch (Type){
            case "Past":
            for(Booking_Class booking: bookings){
                System.out.println("Are we here");
                if(booking.getEndDateTime().isBefore(now)){
                    System.out.println("In");
                    Object[] rowData = {
                        booking.getBooking_ID(),
                        booking.getCustomer_ID().getUserID(),
                        booking.getEndDateTime().format(formatter),
                        booking.getHall_1().getHall_ID()
                    };
                    System.out.println(booking.getBooking_ID());
                    model.addRow(rowData);
                }
            }
            break;
            case "Upcoming":
            for(Booking_Class booking: bookings){
                System.out.println("Are we here");
                if(booking.getEndDateTime().isAfter(now)){
                    System.out.println("In");
                    Object[] rowData = {
                        booking.getBooking_ID(),
                        booking.getCustomer_ID().getUserID(),
                        booking.getEndDateTime().format(formatter),
                        booking.getHall_1().getHall_ID()
                    };
                    model.addRow(rowData);
                }
            }
            break;
        }
        
    }
}

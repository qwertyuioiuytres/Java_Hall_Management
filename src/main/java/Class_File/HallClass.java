/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class_File;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 *
 * @author junyong is DaShuaiGe
 */
public class HallClass extends HallValidator {

    private String Hall_ID;
    private String Hall_Type;
    private int No_People;
    private int Price;
    private LocalDate Start_Date;
    private LocalDate End_Date;
    private LocalTime Start_Time;
    private LocalTime End_Time;
    private String Remark;

    public HallClass(String Hall_ID, String Hall_Type, int No_People, int Price, LocalDate Start_Date, LocalTime Start_Time, LocalDate End_Date, LocalTime End_Time, String Remark) {
        this.Hall_ID = Hall_ID;
        this.Hall_Type = Hall_Type;
        this.No_People = No_People;
        this.Price = Price;
        this.Start_Date = Start_Date;
        this.Start_Time = Start_Time;
        this.End_Date = End_Date;
        this.End_Time = End_Time;
        this.Remark = Remark;
    }

    // Custom method to parse a HallClass object from a hall ID
    public static HallClass parse(String hallID) throws Exception {
        FILE_IO fileIO = new FILE_IO(); // Assuming FILE_IO handles file reading
        List<HallClass> halls = fileIO.getAllHall(); // Get all halls

        // Loop through halls to find the one with matching ID
        for (HallClass hall : halls) {
            if (hall.getHall_ID().equals(hallID)) {
                return hall; // Return the hall object if ID matches
            }
        }

        // If no hall with that ID was found, throw an exception
        throw new Exception("Hall with ID " + hallID + " not found.");
    }

    public HallClass(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // Getters
    public String getHall_ID() {
        return Hall_ID;
    }

    public String getHall_Type() {
        return Hall_Type;
    }

    public int getNo_People() {
        return No_People;
    }

    public int getPrice() {
        return Price;
    }

    public LocalDate getStart_Date() {
        return Start_Date;
    }

    public LocalDate getEnd_Date() {
        return End_Date;
    }

    public LocalTime getStart_Time() {
        return Start_Time;
    }

    public LocalTime getEnd_Time() {
        return End_Time;
    }

    public String getRemark() {
        return Remark;
    }

    // Setters
    public void setHall_ID(String Hall_ID) {
        this.Hall_ID = Hall_ID;
    }

    public void setHall_Type(String Hall_Type) {
        this.Hall_Type = Hall_Type;
    }

    public void setNo_People(int No_People) {
        this.No_People = No_People;
    }

    public void setPrice(int Price) {
        this.Price = Price;
    }

    public void setStart_Date(LocalDate Start_Date) {
        this.Start_Date = Start_Date;
    }

    public void setEnd_Date(LocalDate End_Date) {
        this.End_Date = End_Date;
    }

    public void setStart_Time(LocalTime Start_Time) {
        this.Start_Time = Start_Time;
    }

    public void setEnd_Time(LocalTime End_Time) {
        this.End_Time = End_Time;
    }

    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    public String toFileString() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        return Hall_ID + ","
                + Hall_Type + ","
                + No_People + ","
                + Price + ","
                + Start_Date.format(dateFormatter) + ","
                + Start_Time.format(timeFormatter) + ","
                + End_Date.format(dateFormatter) + ","
                + End_Time.format(timeFormatter) + ","
                + Remark;
    }

    @Override
    public boolean validateHallType(String hallType) {
        return hallType.equals("Auditorium") || hallType.equals("Banquet Hall") || hallType.equals("Meeting Room");
    }

    @Override
    public boolean validateMaxSeating(String hallType, String maxSeating) {
        try {
            int seating = Integer.parseInt(maxSeating);
            switch (hallType) {
                case "Auditorium":
                    return seating <= 1000 && seating > 0;
                case "Banquet Hall":
                    return seating <= 300 && seating > 0;
                case "Meeting Room":
                    return seating <= 30 && seating > 0;
                default:
                    return false;
            }
        } catch (NumberFormatException e) {
            return false; // Invalid number format
        }
    }

    @Override
    public boolean validateTime(LocalTime time) {
        // Here you can add additional logic if needed
        return true; // Assume the LocalTime is valid
    }

    @Override
    public boolean validateStartAndEndDates(LocalDate startDate, LocalDate endDate) {
        return !endDate.isBefore(startDate); // End Date cannot be before Start Date
    }

    @Override
    public boolean validateStartAndEndTimes(LocalTime startTime, LocalTime endTime) {
        return !endTime.isBefore(startTime); // End Time cannot be before Start Time
    }

    
}

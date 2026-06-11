/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class_File;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 *
 * @author xinyin_
 */

public abstract class HallValidator {

    // Validate the hall type (e.g., Auditorium, Banquet Hall, Meeting Room)
    public abstract boolean validateHallType(String hallType);

    // Validate the maximum seating based on the hall type
    public abstract boolean validateMaxSeating(String hallType, String maxSeating);

    // Validate the time format (LocalTime)
    public abstract boolean validateTime(LocalTime time);

    // Validate that the start date is not after the end date
    public abstract boolean validateStartAndEndDates(LocalDate startDate, LocalDate endDate);

    // Validate that the start time is not after the end time
    public abstract boolean validateStartAndEndTimes(LocalTime startTime, LocalTime endTime);

}

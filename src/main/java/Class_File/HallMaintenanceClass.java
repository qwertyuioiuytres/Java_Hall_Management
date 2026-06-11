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
public class HallMaintenanceClass {

    private String Hall_ID;
    private String Scheduler_ID;
    private String Manager_ID;
    private LocalDate Assigned_Date;
    private LocalDate Start_Date;
    private LocalTime Start_Time;
    private LocalDate End_Date;
    private LocalTime End_Time;
    private String Status;
    private String Remark;

    public HallMaintenanceClass(String Hall_ID, String Scheduler_ID, String Manager_ID, LocalDate Assigned_Date, LocalDate Start_Date, LocalTime Start_Time, LocalDate End_Date, LocalTime End_Time, String Status, String Remark) {
        this.Hall_ID = Hall_ID;
        this.Scheduler_ID = Scheduler_ID;
        this.Manager_ID = Manager_ID;
        this.Assigned_Date = Assigned_Date;
        this.Start_Date = Start_Date;
        this.Start_Time = Start_Time;
        this.End_Date = End_Date;
        this.End_Time = End_Time;
        this.Status = Status;
        this.Remark = Remark;
    }

    // Getter
    public String getScheduler_ID() {
        return Scheduler_ID;
    }

    public String getHall_ID() {
        return Hall_ID;
    }

    public String getManager_ID() {
        return Manager_ID;
    }

    public LocalDate getAssigned_Date() {
        return Assigned_Date;
    }

    public LocalDate getStart_Date() {
        return Start_Date;
    }

    public LocalTime getStart_Time() {
        return Start_Time;
    }

    public LocalDate getEnd_Date() {
        return End_Date;
    }

    public LocalTime getEnd_Time() {
        return End_Time;
    }

    public String getStatus() {
        return Status;
    }

    public String getRemark() {
        return Remark;
    }

    // Setter
    public void setScheduler_ID(String Scheduler_ID) {
        this.Scheduler_ID = Scheduler_ID;
    }

    public void setHall_ID(String Hall_ID) {
        this.Hall_ID = Hall_ID;
    }

    public void setManager_ID(String Manager_ID) {
        this.Manager_ID = Manager_ID;
    }

    public void setAssigned_Date(LocalDate Assigned_Date) {
        this.Assigned_Date = Assigned_Date;
    }

    public void setStart_Date(LocalDate Start_Date) {
        this.Start_Date = Start_Date;
    }

    public void setStart_Time(LocalTime Start_Time) {
        this.Start_Time = Start_Time;
    }

    public void setEnd_Date(LocalDate End_Date) {
        this.End_Date = End_Date;
    }

    public void setEnd_Time(LocalTime End_Time) {
        this.End_Time = End_Time;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }

    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

}

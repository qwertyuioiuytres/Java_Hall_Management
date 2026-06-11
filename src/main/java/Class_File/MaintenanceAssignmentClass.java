/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class_File;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 *
 * @author xinyin_
 */

public class MaintenanceAssignmentClass {
    private String AssignmentID;
    private String FeedbackID;
    private String HallID;
    private String ManagerID;
    private String AssignedSchedulerID;
    private LocalDateTime AssignedDateTime;
    private String Status;
    private String Remark;

    // Constructor
    public MaintenanceAssignmentClass(String AssignmentID, String FeedbackID, String HallID, String ManagerID, 
                         String AssignedSchedulerID, LocalDateTime AssignedDateTime, String Status, String Remark) {
        this.AssignmentID = AssignmentID;
        this.FeedbackID = FeedbackID;
        this.HallID = HallID;
        this.ManagerID = ManagerID;
        this.AssignedSchedulerID = AssignedSchedulerID;
        this.AssignedDateTime = AssignedDateTime;
        this.Status = Status;
        this.Remark = Remark;
    }

    // Getters and Setters
    public String getAssignmentID() {
        return AssignmentID;
    }

    public void setAssignmentID(String AssignmentID) {
        this.AssignmentID = AssignmentID;
    }

    public String getFeedbackID() {
        return FeedbackID;
    }

    public void setFeedbackID(String FeedbackID) {
        this.FeedbackID = FeedbackID;
    }

    public String getHallID() {
        return HallID;
    }

    public void setHallID(String HallID) {
        this.HallID = HallID;
    }

    public String getManagerID() {
        return ManagerID;
    }

    public void setManagerID(String ManagerID) {
        this.ManagerID = ManagerID;
    }

    public String getAssignedSchedulerID() {
        return AssignedSchedulerID;
    }

    public void setAssignedSchedulerID(String AssignedSchedulerID) {
        this.AssignedSchedulerID = AssignedSchedulerID;
    }

    public LocalDateTime getAssignedDateTime() {
        return AssignedDateTime;
    }

    public void setAssignedDateTime(LocalDateTime AssignedDateTime) {
        this.AssignedDateTime = AssignedDateTime;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }

    public String getRemark() {
        return Remark;
    }

    public void setRemark(String Remark) {
        this.Remark = Remark;
    }

    // Overriding toString method to display feedback details
    @Override
    public String toString() {
        return "FeedbackClass{" +
                "AssignmentID='" + AssignmentID + '\'' +
                ", FeedbackID='" + FeedbackID + '\'' +
                ", HallID='" + HallID + '\'' +
                ", ManagerID='" + ManagerID + '\'' +
                ", AssignedSchedulerID='" + AssignedSchedulerID + '\'' +
                ", AssignedDate=" + AssignedDateTime +
                ", Status='" + Status + '\'' +
                ", Remark='" + Remark + '\'' +
                '}';
    }
}

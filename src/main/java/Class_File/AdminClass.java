/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class_File;

import Admin.Dashboard;
import Customer.NewBooking_Page_2;

/**
 *
 * @author junyong is DaShuaiGe
 */
public class AdminClass extends UserClass{
    
    String type = "A";

    public AdminClass(String UID, String Name, String Email, String Pass, String Type) {
        
        super(UID, Name, Email, Pass);
        this.type = Type;
    }

    @Override
    public void login(String UserID) {
        try {
            Dashboard AdminFrame2 = new Dashboard(UserID);
            AdminFrame2.setVisible(true);
            this.setVisible(false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
}

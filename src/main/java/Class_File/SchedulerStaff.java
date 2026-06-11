/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class_File;

import Admin.Dashboard;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author junyong is DaShuaiGe
 */
public class SchedulerStaff {

    public SchedulerStaff() {
    }
    
    
    
    public void AddSchedulerStaff(String ID, String Fname, String email, String UT, String CP, String P){
//        String ID = txt_StaffID.getText();
//        String Fname = txt_FullName.getText();
//        String email = txt_Email.getText();
//        String UT = combo_UserType.getSelectedItem().toString();
//        String CP = new String(txt_ConfirmPassword.getPassword());
//        String P = new String(txt_Password.getPassword());
        System.out.println(CP);

        String data = ID + "," +Fname + "," + email + "," + P + ",A";

        try {
            // Specify the file path where you want to save the data
            String filePath = "Staff.txt";

            // Create a new FileWriter and BufferedWriter to write to the file (with append mode)
            FileWriter fw = new FileWriter(filePath, true);
            BufferedWriter bw = new BufferedWriter(fw);

            // Write the data to the file
            bw.newLine();
            bw.write(data);

            // Close the resources
            bw.close();
            fw.close();

        } catch (IOException ex) {
            // Show an error message if there was an error while writing to the file
//            JOptionPane.showMessageDialog(this, "Error while saving data to file.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    
    public void updateSchedulerStaff(String StaffID, String newName, String newEmail, String newPassword) throws Exception {
        // Step 1: Read all customers from the file
        FILE_IO F = new FILE_IO();
        List<AdminClass> Admins = F.getAllAdmin();
        List<SchedulerClass> Schedulers = F.getAllScheduler();
        List<ManagerClass> Managers = F.getAllManager();

        boolean StaffFound = false;

        // Combine all user types into one list (if possible)
        List<Object> allUsers = new ArrayList<>();
        allUsers.addAll(Admins);
        allUsers.addAll(Schedulers);
        allUsers.addAll(Managers);

        // Step 2: Loop through the list to find the customer by ID
        for (Object user : allUsers) {
            if (user instanceof AdminClass && ((AdminClass) user).getUserID().equals(StaffID)) {
                // Step 3: Update the user's details
                ((AdminClass) user).setName(newName);
                ((AdminClass) user).setEmail(newEmail);
                ((AdminClass) user).setPassword(newPassword);
                StaffFound = true;
                break;  // Exit the loop once the customer is found
            } else if (user instanceof SchedulerClass && ((SchedulerClass) user).getUserID().equals(StaffID)) {
                ((SchedulerClass) user).setName(newName);
                ((SchedulerClass) user).setEmail(newEmail);
                ((SchedulerClass) user).setPassword(newPassword);
                StaffFound = true;
                break;
            } else if (user instanceof ManagerClass && ((ManagerClass) user).getUserID().equals(StaffID)) {
                ((ManagerClass) user).setName(newName);
                ((ManagerClass) user).setEmail(newEmail);
                ((ManagerClass) user).setPassword(newPassword);
                StaffFound = true;
                break;
            }
        }

        if (!StaffFound) {
            throw new Exception("Customer with ID " + StaffID + " not found.");
        }

        // Step 4: Write the updated list back to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Staff.txt", false))) {  // 'false' to overwrite the file
            for (Object user : allUsers) {
                if (user instanceof AdminClass) {
                    AdminClass admin = (AdminClass) user;
                    String data = String.join(",", admin.getUserID(), admin.getName(), admin.getEmail(), admin.getPassword(), "A");
                    writer.write(data);
                    writer.newLine();
                } else if (user instanceof SchedulerClass) {
                    SchedulerClass scheduler = (SchedulerClass) user;
                    String data = String.join(",", scheduler.getUserID(), scheduler.getName(), scheduler.getEmail(), scheduler.getPassword(), "S");
                    writer.write(data);
                    writer.newLine();
                } else if (user instanceof ManagerClass) {
                    ManagerClass manager = (ManagerClass) user;
                    String data = String.join(",", manager.getUserID(), manager.getName(), manager.getEmail(), manager.getPassword(), "M");
                    writer.write(data);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    
    public void deleteStaffById(String staffID) throws Exception {
        // Step 1: Read all users from the file
        FILE_IO F = new FILE_IO();
        List<AdminClass> Admins = F.getAllAdmin();
        List<SchedulerClass> Schedulers = F.getAllScheduler();
        List<ManagerClass> Managers = F.getAllManager();

        boolean staffFound = false;

        // Combined list to simplify deletion
        List<Object> allUsers = new ArrayList<>();
        allUsers.addAll(Admins);
        allUsers.addAll(Schedulers);
        allUsers.addAll(Managers);

        // Step 2: Iterate to find and remove the user
        Iterator<Object> iterator = allUsers.iterator();
        while (iterator.hasNext()) {
            Object user = iterator.next();
            if (user instanceof AdminClass && ((AdminClass) user).getUserID().equals(staffID)) {
                iterator.remove();  // Remove the admin user
                staffFound = true;
                break;
            } else if (user instanceof SchedulerClass && ((SchedulerClass) user).getUserID().equals(staffID)) {
                iterator.remove();  // Remove the scheduler user
                staffFound = true;
                break;
            } else if (user instanceof ManagerClass && ((ManagerClass) user).getUserID().equals(staffID)) {
                iterator.remove();  // Remove the manager user
                staffFound = true;
                break;
            }
        }

        if (!staffFound) {
            throw new Exception("Customer with ID " + staffID + " not found.");
        }

        // Step 3: Write the updated list back to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Staff.txt", false))) {  // 'false' to overwrite the file
            for (Object user : allUsers) {
                if (user instanceof AdminClass) {
                    AdminClass admin = (AdminClass) user;
                    String data = String.join(",", admin.getUserID(), admin.getName(), admin.getEmail(), admin.getPassword(), "A");
                    writer.write(data);
                    writer.newLine();
                } else if (user instanceof SchedulerClass) {
                    SchedulerClass scheduler = (SchedulerClass) user;
                    String data = String.join(",", scheduler.getUserID(), scheduler.getName(), scheduler.getEmail(), scheduler.getPassword(), "S");
                    writer.write(data);
                    writer.newLine();
                } else if (user instanceof ManagerClass) {
                    ManagerClass manager = (ManagerClass) user;
                    String data = String.join(",", manager.getUserID(), manager.getName(), manager.getEmail(), manager.getPassword(), "M");
                    writer.write(data);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void RefreshUserTable(DefaultTableModel model) {
    FILE_IO fileIO = new FILE_IO();

    // List of user classes to iterate through
    List<Class<?>> userClasses = List.of(AdminClass.class, ManagerClass.class, SchedulerClass.class);

    for (Class<?> userClass : userClasses) {
        try {
            List<?> users = getUserList(fileIO, userClass);
            for (Object user : users) {
                addRowToModel(model, user);
            }
        } catch (Exception ex) {
            Logger.getLogger(Dashboard.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}

// Helper method to get the user list based on user type
    private List<?> getUserList(FILE_IO fileIO, Class<?> userClass) throws Exception {
        if (userClass == AdminClass.class) {
            return fileIO.getAllAdmin();
        } else if (userClass == ManagerClass.class) {
            return fileIO.getAllManager();
        } else if (userClass == SchedulerClass.class) {
            return fileIO.getAllScheduler();
        }
        return new ArrayList<>();
    }

    // Helper method to add a row to the model based on the user object
    private void addRowToModel(DefaultTableModel model, Object user) {
        String userId = null, name = null, email = null, password = null;

        if (user instanceof AdminClass) {
            AdminClass admin = (AdminClass) user;
            userId = admin.getUserID();
            name = admin.getName();
            email = admin.getEmail();
            password = admin.getPassword();
        } else if (user instanceof ManagerClass) {
            ManagerClass manager = (ManagerClass) user;
            userId = manager.getUserID();
            name = manager.getName();
            email = manager.getEmail();
            password = manager.getPassword();
        } else if (user instanceof SchedulerClass) {
            SchedulerClass scheduler = (SchedulerClass) user;
            userId = scheduler.getUserID();
            name = scheduler.getName();
            email = scheduler.getEmail();
            password = scheduler.getPassword();
        }

        Object[] rowData = {
            userId,
            name,
            email,
            Character.toString(userId.charAt(0)), // First character of the user ID
            password
        };

        model.addRow(rowData);
    }
}

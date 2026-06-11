/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Class_File;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author junyong is DaShuaiGe
 */
public class UserManagemnet {
    
    
    public void searchspecificCustomer(String CustomerID, DefaultTableModel model) throws Exception{
        FILE_IO F = new FILE_IO();
        List<CustomerClass> Customers = F.getAllUsers();
        System.out.println("123");
        
        for (CustomerClass Customer : Customers){
            if (Customer.getUserID().equals(CustomerID)) {
                System.out.println(Customer.getUserID());
                Object[] rowData = {
                    Customer.getUserID(),
                    Customer.getName(),
                    Customer.getEmail(),
                    "C",
                    Customer.getPassword()
                };
                model.addRow(rowData);
            }
    
        }
    }
        
    public boolean deletespecificCustomer(String CustomerID) throws Exception {
        FILE_IO F = new FILE_IO();
        List<CustomerClass> Customers = F.getAllUsers();
        

        boolean customerFound = false; // Flag to check if the customer was found

        // Step 1: Iterate through the list of customers to find the one to delete
        Iterator<CustomerClass> iterator = Customers.iterator();
        while (iterator.hasNext()) {
            CustomerClass Customer = iterator.next();
            System.out.println("Checking Customer: " + Customer.getUserID()); // Debug line
            if (Customer.getUserID().equals(CustomerID)) {
                customerFound = true; // Customer found, set the flag
                iterator.remove(); // Remove the customer from the list
                System.out.println("Deleted Customer: " + Customer.getUserID()); // Debug line
                break; // Exit the loop after finding the customer
            }
        }

        if (!customerFound) {
            throw new Exception("Customer with ID " + CustomerID + " not found.");
        }

        // Step 2: Write the updated list back to the file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Customer.txt", false))) { // 'false' to overwrite the file
            for (CustomerClass Customer : Customers) {
                String data = String.join(",", Customer.getUserID(), Customer.getName(), Customer.getEmail(), Customer.getPassword(), "C");
                writer.write(data);
                writer.newLine();
                System.out.println("Writing Customer: " + Customer.getUserID()); // Debug line
            }
            return customerFound;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return customerFound;
}
    
}
    


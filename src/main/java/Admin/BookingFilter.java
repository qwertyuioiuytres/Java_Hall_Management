/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Admin;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author hp
 */
public class BookingFilter {
    private JComboBox<String> combo_Filter;
    private JTable table_Results;
    private DefaultTableModel tableModel;

    public BookingFilter(JComboBox<String> combo_Filter, JTable table_Results) {
        this.combo_Filter = combo_Filter;
        this.table_Results = table_Results;

        // Initialize the table model with column names
        String[] columnNames = {"Booking ID", "Customer Name", "Room Type", "Check-In Date", "Check-Out Date", "Status"};
        tableModel = new DefaultTableModel(columnNames, 0);  // 0 is the initial row count
        table_Results.setModel(tableModel); // Set the table model to the JTable
    }

    public void filterBookings() {
        String filterType = combo_Filter.getSelectedItem().toString();
        tableModel.setRowCount(0); // Clear previous table data

        try {
            String filePath = "bookings.txt"; // Path to your booking file
            FileReader fr = new FileReader(filePath);
            BufferedReader br = new BufferedReader(fr);

            String line;
            boolean matchFound = false;

            while ((line = br.readLine()) != null) {
                if (line.startsWith("Status: ")) {
                    String status = line.substring(8); // Extract the status (Upcoming/Past)

                    // Check if the current booking matches the filter type
                    if (status.equalsIgnoreCase(filterType)) {
                        matchFound = true;

                        // Extract the booking data
                        String bookingID = br.readLine().split(": ")[1];
                        String customerName = br.readLine().split(": ")[1];
                        String roomType = br.readLine().split(": ")[1];
                        String checkInDate = br.readLine().split(": ")[1];
                        String checkOutDate = br.readLine().split(": ")[1];

                        // Add the extracted data to the table model
                        tableModel.addRow(new Object[]{bookingID, customerName, roomType, checkInDate, checkOutDate, status});
                    }
                }
            }

            br.close();

            // If no bookings matched the filter, show a message
            if (!matchFound) {
                tableModel.addRow(new Object[]{"No bookings found", "", "", "", "", ""});
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


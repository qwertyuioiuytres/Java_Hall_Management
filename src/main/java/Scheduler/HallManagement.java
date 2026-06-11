/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Scheduler;

import Class_File.FILE_IO;
import Class_File.HallClass;
import com.mycompany.java_assignemt_1.User_Login;
import java.awt.Color;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author xinyin_
 */
public class HallManagement extends javax.swing.JFrame {

    private FILE_IO fileIO; // Declare as a class member
    private static String SchedulerID;

    public HallManagement(String SchedulerID) {
        initComponents();
        fileIO = new FILE_IO(); // Initialize FILE_IO
        this.SchedulerID = SchedulerID;
        loadHallData(); // Call the method to load data
    }

    private void loadHallData() {
        try {
            List<HallClass> halls = fileIO.getAllHall(); // Use the class member

            DefaultTableModel model = (DefaultTableModel) tbl_Hall.getModel();
            model.setRowCount(0); // Clear existing rows

            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

            for (HallClass hall : halls) {
                Object[] rowData = {
                    hall.getHall_ID(),
                    hall.getHall_Type(),
                    hall.getNo_People(),
                    hall.getPrice(),
                    hall.getStart_Date().format(dateFormatter),
                    hall.getStart_Time().format(timeFormatter),
                    hall.getEnd_Date().format(dateFormatter),
                    hall.getEnd_Time().format(timeFormatter),
                    hall.getRemark() != null ? hall.getRemark() : ""
                };
                model.addRow(rowData);
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading hall data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Method to identify the Hall Type to filter
    private List<Integer> filteredRowIndices = new ArrayList<>();

    private void filterHallType(String hallType) {
        DefaultTableModel model = (DefaultTableModel) tbl_Hall.getModel();
        model.setRowCount(0);  // Clear the table

        filteredRowIndices.clear();  // Clear original index list

        try {
            List<HallClass> halls = fileIO.getAllHall(); // Use existing fileIO member

            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

            for (int i = 0; i < halls.size(); i++) {
                HallClass hall = halls.get(i);
                if (hallType.equals("All") || hall.getHall_Type().equals(hallType)) {
                    // Add row to table
                    model.addRow(new Object[]{
                        hall.getHall_ID(),
                        hall.getHall_Type(),
                        hall.getNo_People(),
                        hall.getPrice(),
                        hall.getStart_Date().format(dateFormatter), // Format LocalDate to String
                        hall.getStart_Time().format(timeFormatter), // Format LocalTime to String
                        hall.getEnd_Date().format(dateFormatter), // Format LocalDate to String
                        hall.getEnd_Time().format(timeFormatter), // Format LocalTime to String
                        hall.getRemark()
                    });

                    // Save the index of the original data
                    filteredRowIndices.add(i);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error filtering hall data.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveDataToFile(List<HallClass> halls) {
        // Define the file path (ensure it's correct for your setup)
        String dataFile = "Hall.txt"; // Adjust this path if necessary

        // Define date and time formatters
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFile))) {
            // Write each HallClass object to the file
            for (HallClass hall : halls) {
                String line = String.join(",",
                        hall.getHall_ID(),
                        hall.getHall_Type(),
                        String.valueOf(hall.getNo_People()),
                        String.valueOf(hall.getPrice()),
                        hall.getStart_Date().format(dateFormatter), // Format LocalDate to String
                        hall.getStart_Time().format(timeFormatter), // Format LocalTime to String
                        hall.getEnd_Date().format(dateFormatter), // Format LocalDate to String
                        hall.getEnd_Time().format(timeFormatter), // Format LocalTime to String
                        hall.getRemark()
                );
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving data to file.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txt_HallID.setText("");
        sel_HallType.setSelectedItem("-- Choose --");
        txt_MaxSeating.setText("");
        txt_PricePerHour.setText("");
        txt_StartDate.setText("");
        txt_StartTime.setText("");
        txt_EndDate.setText("");
        txt_EndTime.setText("");
        txt_Remark.setText("");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        lbl_Profile = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        lbl_HallManagement = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        lbl_HallMaintenance = new javax.swing.JLabel();
        jPanel11 = new javax.swing.JPanel();
        lbl_LogOut = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        lbl_Filter = new javax.swing.JLabel();
        Title = new javax.swing.JLabel();
        lbl_HallID = new javax.swing.JLabel();
        lbl_HallType = new javax.swing.JLabel();
        sel_HallType = new javax.swing.JComboBox<>();
        txt_HallID = new javax.swing.JTextField();
        lbl_MaxSeating = new javax.swing.JLabel();
        lbl_PricePerHour = new javax.swing.JLabel();
        txt_PricePerHour = new javax.swing.JTextField();
        txt_MaxSeating = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_Hall = new javax.swing.JTable();
        btn_Remove = new javax.swing.JButton();
        btn_Save = new javax.swing.JButton();
        btn_Modify = new javax.swing.JButton();
        btn_Add = new javax.swing.JButton();
        txt_Search = new javax.swing.JTextField();
        sel_HallFilter = new javax.swing.JComboBox<>();
        lbl_StartDate = new javax.swing.JLabel();
        lbl_StartTime = new javax.swing.JLabel();
        txt_StartTime = new javax.swing.JTextField();
        txt_StartDate = new javax.swing.JTextField();
        lbl_EndDate = new javax.swing.JLabel();
        lbl_EndTime = new javax.swing.JLabel();
        txt_EndTime = new javax.swing.JTextField();
        txt_EndDate = new javax.swing.JTextField();
        lbl_StartTime1 = new javax.swing.JLabel();
        txt_Remark = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(new java.awt.Dimension(1000, 500));

        jPanel2.setLayout(null);

        jPanel3.setBackground(new java.awt.Color(152, 152, 152));
        jPanel3.setPreferredSize(new java.awt.Dimension(200, 500));

        jLabel4.setBackground(new java.awt.Color(51, 51, 51));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Dashboard");

        jPanel14.setBackground(new java.awt.Color(153, 153, 153));

        lbl_Profile.setBackground(new java.awt.Color(102, 102, 102));
        lbl_Profile.setForeground(new java.awt.Color(255, 255, 255));
        lbl_Profile.setText("Profile");
        lbl_Profile.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_ProfileMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addGap(0, 45, Short.MAX_VALUE)
                .addComponent(lbl_Profile, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addComponent(lbl_Profile, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 2, Short.MAX_VALUE))
        );

        jPanel13.setBackground(new java.awt.Color(102, 102, 102));

        lbl_HallManagement.setBackground(new java.awt.Color(51, 51, 51));
        lbl_HallManagement.setForeground(new java.awt.Color(255, 255, 255));
        lbl_HallManagement.setText("Hall Management");
        lbl_HallManagement.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_HallManagementMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addGap(0, 45, Short.MAX_VALUE)
                .addComponent(lbl_HallManagement, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addComponent(lbl_HallManagement, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 2, Short.MAX_VALUE))
        );

        jPanel12.setBackground(new java.awt.Color(153, 153, 153));

        lbl_HallMaintenance.setBackground(new java.awt.Color(51, 51, 51));
        lbl_HallMaintenance.setForeground(new java.awt.Color(255, 255, 255));
        lbl_HallMaintenance.setText("Hall Maintenance");
        lbl_HallMaintenance.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_HallMaintenanceMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel12Layout.createSequentialGroup()
                .addGap(0, 45, Short.MAX_VALUE)
                .addComponent(lbl_HallMaintenance, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addComponent(lbl_HallMaintenance, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 2, Short.MAX_VALUE))
        );

        jPanel11.setBackground(new java.awt.Color(153, 153, 153));

        lbl_LogOut.setBackground(new java.awt.Color(153, 153, 153));
        lbl_LogOut.setForeground(new java.awt.Color(255, 255, 255));
        lbl_LogOut.setText("Log Out");
        lbl_LogOut.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_LogOutMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addGap(0, 45, Short.MAX_VALUE)
                .addComponent(lbl_LogOut, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addComponent(lbl_LogOut, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 2, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(298, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel3);
        jPanel3.setBounds(0, 0, 170, 500);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(800, 500));

        lbl_Filter.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        lbl_Filter.setText("Filter");

        Title.setFont(new java.awt.Font("Segoe UI Emoji", 1, 30)); // NOI18N
        Title.setForeground(new java.awt.Color(51, 51, 51));
        Title.setText("Hall Management");

        lbl_HallID.setText("Hall ID");

        lbl_HallType.setText("Hall Type");

        sel_HallType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-- Choose --", "Auditorium", "Banquet Hall", "Meeting Room" }));
        sel_HallType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sel_HallTypeActionPerformed(evt);
            }
        });

        lbl_MaxSeating.setText("Maximum Seating");

        lbl_PricePerHour.setText("Price Per Hour (RM)");

        tbl_Hall.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Hall ID", "Hall Type", "Max Seating", "Price/Hour", "Start Date", "Start Time", "End Date", "End Time", "Remark"
            }
        ));
        jScrollPane1.setViewportView(tbl_Hall);
        if (tbl_Hall.getColumnModel().getColumnCount() > 0) {
            tbl_Hall.getColumnModel().getColumn(0).setPreferredWidth(30);
            tbl_Hall.getColumnModel().getColumn(1).setPreferredWidth(70);
            tbl_Hall.getColumnModel().getColumn(2).setPreferredWidth(60);
            tbl_Hall.getColumnModel().getColumn(3).setPreferredWidth(50);
            tbl_Hall.getColumnModel().getColumn(5).setPreferredWidth(60);
            tbl_Hall.getColumnModel().getColumn(7).setPreferredWidth(60);
            tbl_Hall.getColumnModel().getColumn(8).setPreferredWidth(100);
        }

        btn_Remove.setText("Remove");
        btn_Remove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_RemoveActionPerformed(evt);
            }
        });

        btn_Save.setText("Save");
        btn_Save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_SaveActionPerformed(evt);
            }
        });

        btn_Modify.setText("Modify");
        btn_Modify.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ModifyActionPerformed(evt);
            }
        });

        btn_Add.setText("Add");
        btn_Add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_AddActionPerformed(evt);
            }
        });

        txt_Search.setForeground(new java.awt.Color(204, 204, 204));
        txt_Search.setText("Search");
        txt_Search.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txt_SearchFocusLost(evt);
            }
        });
        txt_Search.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                txt_SearchMousePressed(evt);
            }
        });
        txt_Search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txt_SearchKeyPressed(evt);
            }
        });

        sel_HallFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Auditorium", "Banquet Hall", "Meeting Room" }));
        sel_HallFilter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sel_HallFilterActionPerformed(evt);
            }
        });

        lbl_StartDate.setText("Start Date");

        lbl_StartTime.setText("Start Time");

        lbl_EndDate.setText("End Date");

        lbl_EndTime.setText("End Time");

        lbl_StartTime1.setText("Remark");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(lbl_StartTime1)
                        .addGap(69, 69, 69)
                        .addComponent(txt_Remark))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_HallType)
                            .addComponent(lbl_HallID)
                            .addComponent(lbl_StartDate)
                            .addComponent(lbl_StartTime))
                        .addGap(55, 55, 55)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txt_HallID, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(sel_HallType, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(txt_StartDate, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_StartTime, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(110, 110, 110)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbl_EndTime, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_EndDate, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbl_PricePerHour)
                            .addComponent(lbl_MaxSeating, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(53, 53, 53)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txt_PricePerHour)
                            .addComponent(txt_MaxSeating, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_EndDate)
                            .addComponent(txt_EndTime, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(lbl_Filter, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(sel_HallFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(87, 87, 87)
                        .addComponent(Title)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txt_Search, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 790, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(190, 190, 190)
                                .addComponent(btn_Add)
                                .addGap(40, 40, 40)
                                .addComponent(btn_Modify)
                                .addGap(40, 40, 40)
                                .addComponent(btn_Save)
                                .addGap(40, 40, 40)
                                .addComponent(btn_Remove)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(389, 389, 389))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txt_Search, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(sel_HallFilter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lbl_Filter))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(Title, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(9, 9, 9)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_HallID)
                    .addComponent(txt_HallID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_MaxSeating, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_MaxSeating))
                .addGap(10, 10, 10)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbl_HallType)
                    .addComponent(sel_HallType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_PricePerHour)
                    .addComponent(txt_PricePerHour, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_StartDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_EndDate)
                    .addComponent(txt_EndDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_StartDate))
                .addGap(10, 10, 10)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_StartTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_EndTime)
                    .addComponent(txt_EndTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_StartTime))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_Remark, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbl_StartTime1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_Add)
                    .addComponent(btn_Modify)
                    .addComponent(btn_Save)
                    .addComponent(btn_Remove))
                .addContainerGap(43, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel4);
        jPanel4.setBounds(170, 0, 830, 500);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 1000, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void sel_HallTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sel_HallTypeActionPerformed
        // Get selected Hall Type from combo box
        String hallType = (String) sel_HallType.getSelectedItem();

        if (null == hallType) {
            txt_MaxSeating.setText("");
            txt_PricePerHour.setText("");
        } else // Determine max seating value based on selected Hall Type
            switch (hallType) {
                case "Auditorium":
                    txt_MaxSeating.setText("1000");
                    txt_PricePerHour.setText("300");
                    break;
                case "Banquet Hall":
                    txt_MaxSeating.setText("300");
                    txt_PricePerHour.setText("100");
                    break;
                case "Meeting Room":
                    txt_MaxSeating.setText("30");
                    txt_PricePerHour.setText("50");
                    break;
                default:
                    txt_MaxSeating.setText("");
                    txt_PricePerHour.setText("");
                    break;
            }
    }//GEN-LAST:event_sel_HallTypeActionPerformed

    private void btn_RemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_RemoveActionPerformed
        int selectedRow = tbl_Hall.getSelectedRow();

        if (selectedRow != -1) {
            // Retrieve Hall ID from the selected row
            String hallID = (String) tbl_Hall.getValueAt(selectedRow, 0);

            // Confirm removal
            int confirmation = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to remove Hall " + hallID + "?",
                    "Confirm Remove",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            // If clicked "Yes", delete the row
            if (confirmation == JOptionPane.YES_OPTION) {
                // Load existing data from file
                List<HallClass> halls = null;
                try {
                    halls = fileIO.getAllHall(); // Get all halls from file
                } catch (Exception ex) {
                    Logger.getLogger(HallManagement.class.getName()).log(Level.SEVERE, null, ex);
                    JOptionPane.showMessageDialog(this, "Error loading hall data.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // Exit if there's an error
                }

                // Remove the selected hall from the list (matching row to index)
                HallClass hallToRemove = halls.get(selectedRow); // Use selectedRow directly
                halls.remove(hallToRemove);

                // Save the updated data back to the file
                try {
                    saveDataToFile(halls); // Ensure saveDataToFile overwrites the file
                    JOptionPane.showMessageDialog(this, "Hall data removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception e) {
                    Logger.getLogger(HallManagement.class.getName()).log(Level.SEVERE, null, e);
                    JOptionPane.showMessageDialog(this, "Error saving hall data.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Refresh the table to reflect changes
                loadHallData();
            }
        } else {
            // Show a message if no row is selected
            JOptionPane.showMessageDialog(this, "Please select a row to remove.", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btn_RemoveActionPerformed

    private void btn_SaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_SaveActionPerformed
        int selectedRow = tbl_Hall.getSelectedRow();
        System.out.println("Selected row: " + selectedRow);

        if (selectedRow != -1) {
            try {
                List<HallClass> halls = fileIO.getAllHall();
                System.out.println("Loaded halls: " + halls.size());

                int originalRowIndex;
                if (!filteredRowIndices.isEmpty()) {
                    originalRowIndex = filteredRowIndices.get(selectedRow);
                    System.out.println("Original row index: " + originalRowIndex);
                } else {
                    originalRowIndex = selectedRow;
                }

                HallClass hall = halls.get(originalRowIndex);
                System.out.println("Hall before update: " + hall);

                // Set the new values
                hall.setHall_ID(txt_HallID.getText());
                hall.setHall_Type((String) sel_HallType.getSelectedItem());
                hall.setNo_People(Integer.parseInt(txt_MaxSeating.getText()));
                hall.setPrice(Integer.parseInt(txt_PricePerHour.getText()));
                hall.setStart_Date(LocalDate.parse(txt_StartDate.getText()));
                hall.setStart_Time(LocalTime.parse(txt_StartTime.getText()));
                hall.setEnd_Date(LocalDate.parse(txt_EndDate.getText()));
                hall.setEnd_Time(LocalTime.parse(txt_EndTime.getText()));
                hall.setRemark(txt_Remark.getText());

                // Save the updated data
                saveDataToFile(halls);
                System.out.println("Hall after update: " + hall);

                // Reload data
                loadHallData();

                // Reapply filter if necessary
                if (!filteredRowIndices.isEmpty()) {
                    String currentFilter = (String) sel_HallFilter.getSelectedItem();
                    filterHallType(currentFilter);
                }

                JOptionPane.showMessageDialog(this, "Hall data saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error saving hall data.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a row to save.", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btn_SaveActionPerformed

    private void btn_ModifyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ModifyActionPerformed
        // Disable editing for HallID, MaxSeating, and PricePerHour fields
        txt_HallID.setEditable(false);
        txt_MaxSeating.setEditable(false);
        txt_PricePerHour.setEditable(false);

        // Get the selected row in the table
        int selectedRow = tbl_Hall.getSelectedRow();
        DefaultTableModel model = (DefaultTableModel) tbl_Hall.getModel();

        if (selectedRow != -1) {
            // Get selected hall data from the table row
            String hallID = (String) model.getValueAt(selectedRow, 0);
            String hallType = (String) model.getValueAt(selectedRow, 1);

            // Get MaxSeating and PricePerHour as Object and convert to String
            Object maxSeatingObj = model.getValueAt(selectedRow, 2);
            Object pricePerHourObj = model.getValueAt(selectedRow, 3);
            String maxSeating = maxSeatingObj.toString();
            String pricePerHour = pricePerHourObj.toString();

            // Convert the String data back into LocalDate and LocalTime
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

            // Get start and end date as Strings, and parse them into LocalDate
            String startDateStr = (String) model.getValueAt(selectedRow, 4);
            LocalDate startDate = LocalDate.parse(startDateStr, dateFormatter);

            String startTimeStr = (String) model.getValueAt(selectedRow, 5);
            LocalTime startTime = LocalTime.parse(startTimeStr, timeFormatter);

            String endDateStr = (String) model.getValueAt(selectedRow, 6);
            LocalDate endDate = LocalDate.parse(endDateStr, dateFormatter);

            String endTimeStr = (String) model.getValueAt(selectedRow, 7);
            LocalTime endTime = LocalTime.parse(endTimeStr, timeFormatter);

            String remark = (String) model.getValueAt(selectedRow, 8);

            // Set the selected data into input fields for modification
            txt_HallID.setText(hallID);

            // Adjust hall type display (handling "Meeting" as a special case)
            if (hallType.equals("Meeting")) {
                sel_HallType.setSelectedItem("Meeting Room");
            } else {
                sel_HallType.setSelectedItem(hallType); // Set the selected hall type normally
            }

            // Set other fields with data from the selected row
            txt_MaxSeating.setText(maxSeating);
            txt_PricePerHour.setText(pricePerHour);
            txt_StartDate.setText(startDate.toString());  // Convert LocalDate to String
            txt_StartTime.setText(startTime.format(timeFormatter));  // Convert LocalTime to String in hh:mm:ss format
            txt_EndDate.setText(endDate.toString());      // Convert LocalDate to String
            txt_EndTime.setText(endTime.format(timeFormatter));      // Convert LocalTime to String in hh:mm:ss format
            txt_Remark.setText(remark);

        } else {
            // Show a message if no row is selected
            JOptionPane.showMessageDialog(this, "Please select a row to edit.", "Error", JOptionPane.ERROR_MESSAGE);
        }


    }//GEN-LAST:event_btn_ModifyActionPerformed

    private void btn_AddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_AddActionPerformed
        try {
            // Retrieve values from input fields
            String hallID = txt_HallID.getText().trim(); // Trim to remove leading/trailing whitespace
            String hallType = (String) sel_HallType.getSelectedItem();
            String maxSeating = txt_MaxSeating.getText().trim();
            String pricePerHour = txt_PricePerHour.getText().trim();

            // Parse date and time fields
            LocalDate startDate = LocalDate.parse(txt_StartDate.getText());
            LocalTime startTime = LocalTime.parse(txt_StartTime.getText());
            LocalDate endDate = LocalDate.parse(txt_EndDate.getText());
            LocalTime endTime = LocalTime.parse(txt_EndTime.getText());
            String remark = txt_Remark.getText();

            // Validate HallID
            FILE_IO fileIO = new FILE_IO();
            String nextHallID = fileIO.getNextHallID(); // Assume this method retrieves the next available HallID

            if (hallID.isEmpty()) {
                hallID = nextHallID; // Use the next HallID if the input is empty
                txt_HallID.setText(nextHallID);
            } else if (!hallID.equals(nextHallID)) {
                JOptionPane.showMessageDialog(this, "Hall ID does not match the expected next Hall ID: " + nextHallID, "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            HallClass hallValidator = new HallClass(hallID, hallType, Integer.parseInt(maxSeating), Integer.parseInt(pricePerHour),
                    startDate, startTime, endDate, endTime, remark);

            // Validate Hall Type
            if (!hallValidator.validateHallType(hallType)) {
                JOptionPane.showMessageDialog(this, "Invalid Hall Type. Please select a valid option.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validate Max Seating
            if (!hallValidator.validateMaxSeating(hallType, maxSeating)) {
                JOptionPane.showMessageDialog(this, "Invalid Max Seating. Please ensure the value is within the limits for the selected Hall Type.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validate Start Date and End Date
            if (!hallValidator.validateStartAndEndDates(startDate, endDate)) {
                JOptionPane.showMessageDialog(this, "End Date cannot be earlier than Start Date. Setting End Date to Start Date.", "Warning", JOptionPane.WARNING_MESSAGE);
                endDate = startDate; // Update the variable with the corrected value
                txt_EndDate.setText(startDate.toString()); // Update the text field
            }

            // Validate Start Time and End Time
            if (!hallValidator.validateTime(startTime) || !hallValidator.validateTime(endTime)) {
                JOptionPane.showMessageDialog(this, "Invalid time format. Please use 'HH:mm:ss'.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!hallValidator.validateStartAndEndTimes(startTime, endTime)) {
                JOptionPane.showMessageDialog(this, "End Time cannot be earlier than Start Time.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Proceed with adding the hall
            String newEntry = String.join(",", hallID, hallType, maxSeating, pricePerHour, startDate.toString(),
                    startTime.format(DateTimeFormatter.ofPattern("HH:mm:ss")), // Ensure HH:mm:ss format
                    endDate.toString(),
                    endTime.format(DateTimeFormatter.ofPattern("HH:mm:ss")), // Ensure HH:mm:ss format
                    remark);

            try {
                fileIO.TOWriteFile("Hall.txt", newEntry); // Write new hall entry to file
                JOptionPane.showMessageDialog(this, "Hall data added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                clearFields();

                // Add the new row to the table
                DefaultTableModel model = (DefaultTableModel) tbl_Hall.getModel();
                model.addRow(new Object[]{
                    hallID, hallType, maxSeating, pricePerHour,
                    startDate.toString(), startTime.format(DateTimeFormatter.ofPattern("HH:mm:ss")),
                    endDate.toString(), endTime.format(DateTimeFormatter.ofPattern("HH:mm:ss")),
                    remark
                });

            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error saving Hall data. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            Logger.getLogger(HallManagement.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_btn_AddActionPerformed

    private void lbl_HallManagementMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_HallManagementMouseClicked
        HallManagement hallManagement = new HallManagement(SchedulerID);
        hallManagement.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lbl_HallManagementMouseClicked

    private void txt_SearchMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txt_SearchMousePressed
        clearFields();
        if ("Search".equals(txt_Search.getText())) {
            txt_Search.setText("");
            txt_Search.setForeground(Color.BLACK); // Set text color to black
        }
    }//GEN-LAST:event_txt_SearchMousePressed

    private void txt_SearchFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txt_SearchFocusLost
        if (txt_Search.getText().isEmpty()) {
            txt_Search.setText("Search");
            txt_Search.setForeground(Color.GRAY); // Set text color to gray for placeholder
        }
    }//GEN-LAST:event_txt_SearchFocusLost

    private void sel_HallFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sel_HallFilterActionPerformed
        clearFields();
        String filterHallType = (String) sel_HallFilter.getSelectedItem();
        filterHallType(filterHallType);

    }//GEN-LAST:event_sel_HallFilterActionPerformed

    private void txt_SearchKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_SearchKeyPressed
        String searchText = txt_Search.getText().trim();

        // 确保只有在有搜索文本时才进行搜索
        if ("Search".equals(searchText) || searchText.isEmpty()) {
            loadHallData(); // 如果搜索为空，则加载所有数据
            return;
        }

        // 在应用筛选器之前清空表格
        DefaultTableModel model = (DefaultTableModel) tbl_Hall.getModel();
        model.setRowCount(0);

        // 清空 filteredRowIndices 以重新开始
        filteredRowIndices.clear();

        try {
            FILE_IO fileIO = new FILE_IO();
            List<HallClass> halls = fileIO.getAllHall();

            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

            for (int i = 0; i < halls.size(); i++) {
                HallClass hall = halls.get(i);

                // 对于 Hall_ID 和 Hall_Type（文本字段）进行部分匹配
                boolean matchesHallID = hall.getHall_ID().toLowerCase().contains(searchText.toLowerCase());
                boolean matchesHallType = hall.getHall_Type().toLowerCase().contains(searchText.toLowerCase());

                // 对于数字字段（MaxSeating 和 Price）进行精确匹配
                boolean matchesMaxSeating = String.valueOf(hall.getNo_People()).equals(searchText);
                boolean matchesPrice = String.valueOf(hall.getPrice()).equals(searchText);

                // 对于日期和时间字段进行部分匹配
                boolean matchesStartDate = hall.getStart_Date().format(dateFormatter).contains(searchText);
                boolean matchesStartTime = hall.getStart_Time().format(timeFormatter).contains(searchText);
                boolean matchesEndDate = hall.getEnd_Date().format(dateFormatter).contains(searchText);
                boolean matchesEndTime = hall.getEnd_Time().format(timeFormatter).contains(searchText);

                // 对于 Remark 进行部分匹配
                boolean matchesRemark = hall.getRemark() != null && hall.getRemark().toLowerCase().contains(searchText.toLowerCase());

                // 如果任一字段匹配，则将其添加到表格
                if (matchesHallID || matchesHallType || matchesMaxSeating || matchesPrice
                        || matchesStartDate || matchesStartTime || matchesEndDate || matchesEndTime || matchesRemark) {

                    model.addRow(new Object[]{
                        hall.getHall_ID(),
                        hall.getHall_Type(),
                        hall.getNo_People(),
                        hall.getPrice(),
                        hall.getStart_Date().format(dateFormatter), // 将 LocalDate 格式化为字符串
                        hall.getStart_Time().format(timeFormatter), // 将 LocalTime 格式化为字符串
                        hall.getEnd_Date().format(dateFormatter), // 将 LocalDate 格式化为字符串
                        hall.getEnd_Time().format(timeFormatter), // 将 LocalTime 格式化为字符串
                        hall.getRemark()
                    });

                    // 记录此行的原始索引
                    filteredRowIndices.add(i);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error while searching hall data.", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_txt_SearchKeyPressed

    private void lbl_ProfileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_ProfileMouseClicked
        SchedulerProfile schProfile = new SchedulerProfile(SchedulerID);
        schProfile.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lbl_ProfileMouseClicked

    private void lbl_HallMaintenanceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_HallMaintenanceMouseClicked
        HallMaintenance hallMaintenance = new HallMaintenance(SchedulerID);
        hallMaintenance.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lbl_HallMaintenanceMouseClicked

    private void lbl_LogOutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_LogOutMouseClicked
        // Show a confirmation dialog
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?", "Logout Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            User_Login loginPage = new User_Login(); // Assuming you have a Login class to handle the login page
            loginPage.setVisible(true); // Show the login page

            this.dispose(); // Close the current window
        }
    }//GEN-LAST:event_lbl_LogOutMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;

                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(HallManagement.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HallManagement.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HallManagement.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);

        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HallManagement.class
                    .getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new HallManagement(SchedulerID).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Title;
    private javax.swing.JButton btn_Add;
    private javax.swing.JButton btn_Modify;
    private javax.swing.JButton btn_Remove;
    private javax.swing.JButton btn_Save;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lbl_EndDate;
    private javax.swing.JLabel lbl_EndTime;
    private javax.swing.JLabel lbl_Filter;
    private javax.swing.JLabel lbl_HallID;
    private javax.swing.JLabel lbl_HallMaintenance;
    private javax.swing.JLabel lbl_HallManagement;
    private javax.swing.JLabel lbl_HallType;
    private javax.swing.JLabel lbl_LogOut;
    private javax.swing.JLabel lbl_MaxSeating;
    private javax.swing.JLabel lbl_PricePerHour;
    private javax.swing.JLabel lbl_Profile;
    private javax.swing.JLabel lbl_StartDate;
    private javax.swing.JLabel lbl_StartTime;
    private javax.swing.JLabel lbl_StartTime1;
    private javax.swing.JComboBox<String> sel_HallFilter;
    private javax.swing.JComboBox<String> sel_HallType;
    private javax.swing.JTable tbl_Hall;
    private javax.swing.JTextField txt_EndDate;
    private javax.swing.JTextField txt_EndTime;
    private javax.swing.JTextField txt_HallID;
    private javax.swing.JTextField txt_MaxSeating;
    private javax.swing.JTextField txt_PricePerHour;
    private javax.swing.JTextField txt_Remark;
    private javax.swing.JTextField txt_Search;
    private javax.swing.JTextField txt_StartDate;
    private javax.swing.JTextField txt_StartTime;
    // End of variables declaration//GEN-END:variables
}

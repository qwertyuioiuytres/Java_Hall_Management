/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Class_File;

import Class_File.FILE_IO;
import Class_File.HallClass;
import Class_File.HallMaintenanceClass;
import Class_File.HandleCustomerFeedback;
import Class_File.MaintenanceAssignmentClass;
import Class_File.Maintenance_Assignment;
import Class_File.ManagerClass;
import Class_File.SchedulerClass;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author xinyin_
 */
public class HallMaintenance extends javax.swing.JFrame {

    /**
     * Creates new form Hall_Maintenance
     */
    private static String SchedulerID;

    public HallMaintenance(String SchedulerID) {
        initComponents();
        this.SchedulerID = SchedulerID;
        loadAssignedHallData();
        loadMaintenanceData(); // Call method directly
    }

    private void loadAssignedHallData() {
        DefaultTableModel tableModel = (DefaultTableModel) tbl_HallAssigned.getModel();
        try {
            FILE_IO fileIO = new FILE_IO();
            // Clear the table before loading new data
            tableModel.setRowCount(0);

            // Load data from the file
            List<MaintenanceAssignmentClass> maintenanceList = fileIO.getAllAssignedHall();

            // Populate the table model with only the records that match SchedulerID and Status == "In Progress"
            for (MaintenanceAssignmentClass maintenance : maintenanceList) {
                if (maintenance.getAssignedSchedulerID().equals(SchedulerID)
                        && maintenance.getStatus().equalsIgnoreCase("In Progress")) {
                    tableModel.addRow(new Object[]{
                        maintenance.getAssignedSchedulerID(),
                        maintenance.getHallID(),
                        maintenance.getManagerID(),
                        maintenance.getAssignedDateTime(),
                        maintenance.getStatus()
                    });
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading maintenance data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadMaintenanceData() {
        DefaultTableModel tableModel = (DefaultTableModel) tbl_Maintenance.getModel();
        try {
            FILE_IO fileIO = new FILE_IO();
            // Clear the table before loading new data
            tableModel.setRowCount(0);

            // Load data from the file
            List<HallMaintenanceClass> maintenanceList = fileIO.getAllMaintenance();
            DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

            // Populate the table model with the loaded data
            for (HallMaintenanceClass maintenance : maintenanceList) {
                // Assuming these methods return LocalTime directly
                LocalTime startTime = maintenance.getStart_Time();
                LocalTime endTime = maintenance.getEnd_Time();

                // Handle potential null values for startTime and endTime
                String formattedStartTime = (startTime != null) ? startTime.format(timeFormatter) : "";
                String formattedEndTime = (endTime != null) ? endTime.format(timeFormatter) : "";

                // Make sure all other necessary fields are processed safely
                tableModel.addRow(new Object[]{
                    maintenance.getHall_ID(),
                    maintenance.getManager_ID(),
                    maintenance.getAssigned_Date(),
                    maintenance.getStart_Date(),
                    formattedStartTime,
                    maintenance.getEnd_Date(),
                    formattedEndTime,
                    maintenance.getStatus(),
                    maintenance.getRemark()
                });
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading maintenance data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveMaintenanceDataToFile(List<HallMaintenanceClass> maintenanceList) {
        String dataFile = "HallMaintenance.txt"; // File path for Hall Maintenance

        // Date and time formatters
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFile))) {
            // Write each HallMaintenance object to the file
            for (HallMaintenanceClass maintenance : maintenanceList) {
                String line = String.join(",",
                        maintenance.getHall_ID(),
                        maintenance.getManager_ID(),
                        maintenance.getAssigned_Date().format(dateFormatter),
                        maintenance.getStart_Date().format(dateFormatter),
                        maintenance.getStart_Time().format(timeFormatter),
                        maintenance.getEnd_Date().format(dateFormatter),
                        maintenance.getEnd_Time().format(timeFormatter),
                        maintenance.getStatus(),
                        maintenance.getRemark()
                );
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error saving maintenance data to file.", "Error", JOptionPane.ERROR_MESSAGE);
        }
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
        Title = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_Maintenance = new javax.swing.JTable();
        jLabel12 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txt_Remark = new javax.swing.JTextField();
        txt_Status = new javax.swing.JTextField();
        txt_ManagerID = new javax.swing.JTextField();
        txt_HallID = new javax.swing.JTextField();
        txt_SchedulerID = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txt_EndTime = new javax.swing.JTextField();
        txt_EndDate = new javax.swing.JTextField();
        txt_StartTime = new javax.swing.JTextField();
        txt_StartDate = new javax.swing.JTextField();
        txt_AssignedDate = new javax.swing.JTextField();
        btn_Add = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_HallAssigned = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        btn_UpdateStatus = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1000, 700));
        setResizable(false);

        jPanel1.setSize(new java.awt.Dimension(1000, 700));

        jPanel2.setPreferredSize(new java.awt.Dimension(1000, 700));
        jPanel2.setSize(new java.awt.Dimension(1000, 700));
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
                .addContainerGap(498, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel3);
        jPanel3.setBounds(0, 0, 170, 700);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        Title.setFont(new java.awt.Font("Segoe UI Emoji", 1, 30)); // NOI18N
        Title.setForeground(new java.awt.Color(51, 51, 51));
        Title.setText("Hall Maintenance");

        tbl_Maintenance.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Hall ID", "Mng ID", "Assigned Date", "Start Date", "Start Time", "End Date", "End Time", "Status", "Remark"
            }
        ));
        jScrollPane1.setViewportView(tbl_Maintenance);
        if (tbl_Maintenance.getColumnModel().getColumnCount() > 0) {
            tbl_Maintenance.getColumnModel().getColumn(0).setPreferredWidth(30);
            tbl_Maintenance.getColumnModel().getColumn(1).setPreferredWidth(30);
            tbl_Maintenance.getColumnModel().getColumn(3).setPreferredWidth(60);
            tbl_Maintenance.getColumnModel().getColumn(4).setPreferredWidth(55);
            tbl_Maintenance.getColumnModel().getColumn(5).setPreferredWidth(60);
            tbl_Maintenance.getColumnModel().getColumn(6).setPreferredWidth(55);
            tbl_Maintenance.getColumnModel().getColumn(7).setPreferredWidth(50);
        }

        jLabel12.setText("Scheduler ID");

        jLabel2.setText("Hall ID");

        jLabel3.setText("Manager ID");

        jLabel5.setText("Status");

        jLabel6.setText("Remark");

        jLabel7.setText("Assigned Date");

        jLabel8.setText("Start Date");

        jLabel9.setText("Start Time");

        jLabel10.setText("End Date");

        jLabel11.setText("End Time");

        txt_StartDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_StartDateActionPerformed(evt);
            }
        });

        btn_Add.setText("Add");
        btn_Add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_AddActionPerformed(evt);
            }
        });

        tbl_HallAssigned.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Scheduler ID", "Hall ID", "Manager ID", "Assigned Date Time", "Status"
            }
        ));
        tbl_HallAssigned.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tbl_HallAssignedMousePressed(evt);
            }
        });
        jScrollPane2.setViewportView(tbl_HallAssigned);
        if (tbl_HallAssigned.getColumnModel().getColumnCount() > 0) {
            tbl_HallAssigned.getColumnModel().getColumn(0).setPreferredWidth(40);
            tbl_HallAssigned.getColumnModel().getColumn(1).setPreferredWidth(40);
            tbl_HallAssigned.getColumnModel().getColumn(2).setPreferredWidth(40);
        }

        jLabel1.setText("Hall Assigned");

        jLabel13.setText("Hall Maintenance Schedule");

        btn_UpdateStatus.setText("Update Status");
        btn_UpdateStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_UpdateStatusActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(39, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addComponent(Title)
                        .addGap(281, 281, 281))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(351, 351, 351))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addGap(289, 289, 289))
                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel4Layout.createSequentialGroup()
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING)
                                                    .addComponent(jLabel5)
                                                    .addComponent(jLabel6))
                                                .addComponent(jLabel2))
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                    .addComponent(txt_ManagerID, javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(txt_Status, javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(txt_Remark, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addComponent(txt_HallID, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(txt_SchedulerID, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                            .addComponent(jLabel12)
                                            .addGap(258, 258, 258)))
                                    .addGap(55, 55, 55)
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel10)
                                        .addComponent(jLabel11)
                                        .addComponent(jLabel7)
                                        .addComponent(jLabel8)
                                        .addComponent(jLabel9))
                                    .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel4Layout.createSequentialGroup()
                                            .addGap(76, 76, 76)
                                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(txt_StartDate, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(txt_AssignedDate, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addComponent(txt_EndDate, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(txt_StartTime, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addComponent(txt_EndTime, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                .addComponent(jScrollPane1)
                                .addComponent(jScrollPane2)
                                .addComponent(btn_Add, javax.swing.GroupLayout.PREFERRED_SIZE, 758, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btn_UpdateStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Title, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_SchedulerID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(txt_AssignedDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addGap(10, 10, 10)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txt_HallID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(txt_StartDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txt_ManagerID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(txt_StartTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txt_Status, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(txt_EndDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txt_Remark, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(txt_EndTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(btn_Add)
                .addGap(14, 14, 14)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btn_UpdateStatus)
                .addContainerGap(35, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel4);
        jPanel4.setBounds(170, 0, 830, 700);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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

    private void lbl_ProfileMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_ProfileMouseClicked
        //        SchedulerProfile schProfile = new SchedulerProfile(schedulerID);
//        SchedulerProfile schProfile = new SchedulerProfile();
//        schProfile.setVisible(true);
//        this.dispose();
    }//GEN-LAST:event_lbl_ProfileMouseClicked

    private void lbl_HallManagementMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_HallManagementMouseClicked
//        HallManagement hallManagement = new HallManagement();
//        hallManagement.setVisible(true);
//        this.dispose();
    }//GEN-LAST:event_lbl_HallManagementMouseClicked

    private void lbl_HallMaintenanceMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_HallMaintenanceMouseClicked
//        HallMaintenance_Page hallMaintenance = new HallMaintenance_Page();
//        hallMaintenance.setVisible(true);
//        this.dispose();
    }//GEN-LAST:event_lbl_HallMaintenanceMouseClicked

    private void lbl_LogOutMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_LogOutMouseClicked
//        // Show a confirmation dialog
//        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to log out?", "Logout Confirmation", JOptionPane.YES_NO_OPTION);
//
//        if (confirm == JOptionPane.YES_OPTION) {
//            User_Login loginPage = new User_Login(); // Assuming you have a Login class to handle the login page
//            loginPage.setVisible(true); // Show the login page
//
//            this.dispose(); // Close the current window
//        }
    }//GEN-LAST:event_lbl_LogOutMouseClicked

    private void txt_StartDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_StartDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_StartDateActionPerformed

    private void btn_AddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_AddActionPerformed
        String hallID = txt_HallID.getText().trim();
        String schedulerID = txt_SchedulerID.getText().trim();
        String managerID = txt_ManagerID.getText().trim();
        String assignedDate = txt_AssignedDate.getText().trim();
        String startDate = txt_StartDate.getText().trim();
        String startTime = txt_StartTime.getText().trim();
        String endDate = txt_EndDate.getText().trim();
        String endTime = txt_EndTime.getText().trim();
        String status = txt_Status.getText().trim();
        String remark = txt_Remark.getText().trim();

        // Format the StartTime and EndTime to HH:mm:ss
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        LocalTime startLocalTime;
        LocalTime endLocalTime;

        try {
            startLocalTime = LocalTime.parse(startTime, timeFormatter);
            endLocalTime = LocalTime.parse(endTime, timeFormatter);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid time format. Please use HH:mm:ss format.", "Error", JOptionPane.ERROR_MESSAGE);
            return; // Stop the execution if the format is invalid
        }

        // Convert back to string in HH:mm:ss format
        String formattedStartTime = startLocalTime.format(timeFormatter);
        String formattedEndTime = endLocalTime.format(timeFormatter);

        String filePath = "HallMaintenance.txt";
        File file = new File(filePath);

        try {
            // Read all lines of the file
            List<String> lines = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                // Check if this line matches the hallID, schedulerID, managerID, and assignedDate
                if (parts[0].trim().equals(hallID) && 
                    parts[1].trim().equals(schedulerID) && 
                    parts[2].trim().equals(managerID) && 
                    parts[3].trim().equals(assignedDate)) {
                    
                    System.out.println("Match found for HallID: " + hallID + ", SchedulerID: " + schedulerID + ", ManagerID: " + managerID + ", AssignedDate: " + assignedDate);
                    // Add the new data to the end of this line
                    line += "," + startDate + "," + formattedStartTime + "," + endDate + "," + formattedEndTime + "," + status + "," + remark;
                } else {
                    System.out.println("No match for HallID: " + parts[0] + ", SchedulerID: " + parts[1] + ", ManagerID: " + parts[2] + ", AssignedDate: " + parts[3]);
                }
                
                // Add the line (updated or not) to the lines list
                lines.add(line);
            }
            br.close();

            // Write all lines back to the file
            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
            for (String updatedLine : lines) {
                bw.write(updatedLine);
                bw.newLine();
            }
            bw.flush();
            bw.close();
            
            // Reload the data after updating
            loadMaintenanceData();

            JOptionPane.showMessageDialog(null, "Data added successfully to HallMaintenance.txt.");
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error writing to file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

    }//GEN-LAST:event_btn_AddActionPerformed

    private void tbl_HallAssignedMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_HallAssignedMousePressed
        // Get the selected row index
        int selectedRow = tbl_HallAssigned.getSelectedRow();

        // Ensure a row is selected
        if (selectedRow != -1) {
            // Get the value from each column in the selected row and set it to the corresponding text field
            String schedulerID = tbl_HallAssigned.getValueAt(selectedRow, 0).toString();  // Column 0
            String hallID = tbl_HallAssigned.getValueAt(selectedRow, 1).toString();       // Column 1
            String managerID = tbl_HallAssigned.getValueAt(selectedRow, 2).toString();    // Column 2

            // Get the LocalDateTime object from the table
            LocalDateTime assignedDateTime = (LocalDateTime) tbl_HallAssigned.getValueAt(selectedRow, 3);  // Column 3

            // Convert LocalDateTime to LocalDate
            LocalDate assignedDate = assignedDateTime.toLocalDate();

            // Format LocalDate to "yyyy-MM-dd"
            DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            String formattedDate = assignedDate.format(dateFormatter);

            String status = tbl_HallAssigned.getValueAt(selectedRow, 4).toString();  // Column 4

            // Set the values to the corresponding JTextFields
            txt_SchedulerID.setText(schedulerID);
            txt_HallID.setText(hallID);
            txt_ManagerID.setText(managerID);
            txt_AssignedDate.setText(formattedDate);  // Set only the date to JTextField
            txt_Status.setText(status);
        }

    }//GEN-LAST:event_tbl_HallAssignedMousePressed

    private void btn_UpdateStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_UpdateStatusActionPerformed
        int selectedRow = tbl_Maintenance.getSelectedRow(); // Get the selected row index

        if (selectedRow != -1) {
            try {
                FILE_IO fileIO = new FILE_IO();
                // Load the data from HallMaintenance.txt
                List<HallMaintenanceClass> maintenanceList = fileIO.getAllMaintenance(); // Assuming this function exists for Hall Maintenance
                System.out.println("Loaded maintenance records: " + maintenanceList.size());

                int originalRowIndex = selectedRow;

                HallMaintenanceClass maintenance = maintenanceList.get(originalRowIndex);
                System.out.println("Maintenance before update: " + maintenance);

                // Update only the Status to "Done"
                String currentStatus = maintenance.getStatus();
                if ("In Progress".equals(currentStatus)) {
                    maintenance.setStatus("Done");
                    System.out.println("Updated status to 'Done'");
                } else {
                    JOptionPane.showMessageDialog(this, "Status is not 'In Progress'. No update necessary.", "Info", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

                // Save the updated data
                saveMaintenanceDataToFile(maintenanceList);
                System.out.println("Maintenance after update: " + maintenance);

                // Reload data
                loadMaintenanceData();

                JOptionPane.showMessageDialog(this, "Maintenance status updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error updating maintenance status.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a row to update the status.", "Warning", JOptionPane.WARNING_MESSAGE);
        }

    }//GEN-LAST:event_btn_UpdateStatusActionPerformed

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
            java.util.logging.Logger.getLogger(HallMaintenance.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(HallMaintenance.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(HallMaintenance.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(HallMaintenance.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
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
                new HallMaintenance(SchedulerID).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Title;
    private javax.swing.JButton btn_Add;
    private javax.swing.JButton btn_UpdateStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lbl_HallMaintenance;
    private javax.swing.JLabel lbl_HallManagement;
    private javax.swing.JLabel lbl_LogOut;
    private javax.swing.JLabel lbl_Profile;
    private javax.swing.JTable tbl_HallAssigned;
    private javax.swing.JTable tbl_Maintenance;
    private javax.swing.JTextField txt_AssignedDate;
    private javax.swing.JTextField txt_EndDate;
    private javax.swing.JTextField txt_EndTime;
    private javax.swing.JTextField txt_HallID;
    private javax.swing.JTextField txt_ManagerID;
    private javax.swing.JTextField txt_Remark;
    private javax.swing.JTextField txt_SchedulerID;
    private javax.swing.JTextField txt_StartDate;
    private javax.swing.JTextField txt_StartTime;
    private javax.swing.JTextField txt_Status;
    // End of variables declaration//GEN-END:variables
}

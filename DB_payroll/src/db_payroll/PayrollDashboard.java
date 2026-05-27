package db_payroll;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
public class PayrollDashboard extends javax.swing.JFrame {
    String loggedInUser = "";
    double finalGross = 0;
    double finalDeductions = 0;
    double finalNet = 0;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PayrollDashboard.class.getName());
    public PayrollDashboard(String empName) {
        initComponents();
    this.loggedInUser = empName;
    lblWelcome.setText("Welcome, " + empName);
    
    // Allow manual input in the Employee Name field
    txtHours.setText(""); // Starts empty so you can type
    txtHours.setEditable(true); 
    
    loadTableModel();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel7 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtHours = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtRate = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lblsss = new javax.swing.JLabel();
        lblphilHealth = new javax.swing.JLabel();
        lblpagIbig = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRecords = new javax.swing.JTable();
        calculate = new javax.swing.JButton();
        save = new javax.swing.JButton();
        logOut = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        lblgrossPay = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        lblnetPay = new javax.swing.JLabel();
        lblWelcome = new javax.swing.JLabel();
        Print = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        txtHours1 = new javax.swing.JTextField();
        txtHours2 = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtHours3 = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();

        jLabel7.setText("jLabel7");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("SSS:");

        txtHours.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHoursActionPerformed(evt);
            }
        });

        jLabel2.setText("Hourly Rate");

        txtRate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRateActionPerformed(evt);
            }
        });

        jLabel3.setText("Overtime");

        jLabel4.setText("Employee Name");

        jLabel5.setText("PhilHealth:");

        jLabel6.setText("Pag-IBIG:");

        lblsss.setText("₱ 0.00");

        lblphilHealth.setText("₱ 0.00");

        lblpagIbig.setText("₱ 0.00");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel11.setText("Payroll Dahboard");

        tblRecords.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Name", "Gross Pay", "Deductions", "Net Pay", "Date"
            }
        ));
        jScrollPane1.setViewportView(tblRecords);

        calculate.setText("Calculate");
        calculate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                calculateActionPerformed(evt);
            }
        });

        save.setText("Save");
        save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveActionPerformed(evt);
            }
        });

        logOut.setText("Log Out");
        logOut.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logOutActionPerformed(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        jLabel12.setText("Gross Pay:");

        lblgrossPay.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        lblgrossPay.setText("₱ 0.00");

        jLabel13.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel13.setText("Net Pay:");

        lblnetPay.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        lblnetPay.setText("₱ 0.00");

        lblWelcome.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        lblWelcome.setText("Welcome");

        Print.setText("Print");
        Print.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PrintActionPerformed(evt);
            }
        });

        jLabel8.setText("Days Worked");

        txtHours1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHours1ActionPerformed(evt);
            }
        });

        txtHours2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHours2ActionPerformed(evt);
            }
        });

        jLabel9.setText("Lates");

        txtHours3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHours3ActionPerformed(evt);
            }
        });

        jLabel10.setText("Absents");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel11)
                .addGap(136, 136, 136))
            .addGroup(layout.createSequentialGroup()
                .addGap(196, 196, 196)
                .addComponent(lblWelcome)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtHours, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtHours1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtRate, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(txtHours2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtHours3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addGap(21, 21, 21))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel5)
                                .addComponent(jLabel1)))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(29, 29, 29)
                            .addComponent(jLabel13)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblpagIbig, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblsss)
                        .addComponent(lblphilHealth))
                    .addComponent(lblgrossPay, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblnetPay, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(calculate)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(save)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(logOut)
                        .addGap(13, 13, 13))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 272, Short.MAX_VALUE)
                        .addComponent(Print)
                        .addGap(114, 114, 114)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblWelcome)
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(26, 26, 26)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtHours2, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtHours, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(5, 5, 5)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(4, 4, 4)
                                        .addComponent(txtHours1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(26, 26, 26)
                                        .addComponent(txtHours3, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtRate, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(lblgrossPay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(lblsss, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lblphilHealth, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(lblpagIbig, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(lblnetPay, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(calculate)
                    .addComponent(save)
                    .addComponent(Print)
                    .addComponent(logOut))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtHoursActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHoursActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHoursActionPerformed

    private void txtRateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRateActionPerformed

    private void logOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logOutActionPerformed
        View loginScreen = new View();
        loginScreen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_logOutActionPerformed

    private void calculateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_calculateActionPerformed
        try {
        // Fallbacks to 0 if optional fields are empty
        double rate = txtRate.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtRate.getText());
        double daysWorked = txtHours1.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtHours1.getText());
        double overtimeHours = jTextField3.getText().trim().isEmpty() ? 0 : Double.parseDouble(jTextField3.getText());
        double latesMinutes = txtHours2.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtHours2.getText());
        double absentsDays = txtHours3.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtHours3.getText());

        // --- NEW CALCULATION LOGIC ---
        // Assume standard 8 hours per working day
        double regularHoursPay = daysWorked * 8 * rate;
        double overtimePay = overtimeHours * (rate * 1.25);
        
        // Deductions based on attendance irregularities
        double lateDeduction = (latesMinutes / 60.0) * rate;
        double absentDeduction = absentsDays * 8 * rate;
        
        // Compute dynamically scaled Gross Pay
        finalGross = (regularHoursPay + overtimePay) - (lateDeduction + absentDeduction);
        if (finalGross < 0) finalGross = 0; // Safeguard against negative gross pay

        // Statutory Deductions (Government Contributions)
        double sss = 500.00;
        double philHealth = 300.00;
        double pagIbig = 100.00;
        
        finalDeductions = sss + philHealth + pagIbig;
        finalNet = finalGross - finalDeductions;
        if (finalNet < 0) finalNet = 0; // Safeguard against negative net pay
    
        // Display results to labels
        lblgrossPay.setText("₱ " + String.format("%.2f", finalGross));
        lblsss.setText("₱ " + String.format("%.2f", sss));
        lblphilHealth.setText("₱ " + String.format("%.2f", philHealth));
        lblpagIbig.setText("₱ " + String.format("%.2f", pagIbig));
        lblnetPay.setText("₱ " + String.format("%.2f", finalNet));
    
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Please enter valid numeric values for payroll fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
    }
                                           
    }//GEN-LAST:event_calculateActionPerformed
    public void loadTableModel() {
        DefaultTableModel model = (DefaultTableModel) tblRecords.getModel();
        model.setRowCount(0);
        String query = "SELECT * FROM payroll_records ORDER BY date_processed DESC";
        
        try (Connection con = DBConnection.connect();
                java.sql.PreparedStatement pstmt = con.prepareStatement(query);
                java.sql.ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("record_id"),
                    rs.getString("employee_name"),
                    rs.getDouble("gross_pay"),
                    rs.getDouble("deductions"),
                    rs.getDouble("net_pay"),
                    rs.getTimestamp("date_processed"),
                };
                model.addRow(row);
            }
        } catch (Exception e) {
            System.out.println("Error loading table: " + e.getMessage());
        }
    }
    private void saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveActionPerformed
       // Validation: Ensure an employee name was typed
    String targetEmployee = txtHours.getText().trim();
    if (targetEmployee.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter an Employee Name before saving.", "Input Error", JOptionPane.WARNING_MESSAGE);
        return;
    }

    String query = "INSERT INTO payroll_records (employee_name, hours_worked, gross_pay, deductions, net_pay) VALUES (?, ?, ?, ?, ?)";
    
    try (Connection con = DBConnection.connect();
         java.sql.PreparedStatement pstmt = con.prepareStatement(query)) {
        
        // Compute total paid hours from the Days Worked input field (txtHours1)
        double daysWorked = txtHours1.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtHours1.getText());
        double totalHours = daysWorked * 8; 

        // Bind the tracked values to your database columns
        pstmt.setString(1, targetEmployee); // <--- Saves the manually entered name from the text box
        pstmt.setDouble(2, totalHours);
        pstmt.setDouble(3, finalGross);
        pstmt.setDouble(4, finalDeductions);
        pstmt.setDouble(5, finalNet);
    
        // Execute the SQL statement
        pstmt.executeUpdate();
        JOptionPane.showMessageDialog(this, "Payroll record for '" + targetEmployee + "' saved successfully!");
    
        // Refresh your UI table so the new entry shows up immediately
        loadTableModel(); 
    
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error saving to database: " + e.getMessage());
    }
    }//GEN-LAST:event_saveActionPerformed

    private void PrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrintActionPerformed
 try {
        // 1. Validation check: Ensure they calculated the payroll first
        if (finalGross == 0 && finalNet == 0) {
            JOptionPane.showMessageDialog(this, "Please click 'Calculate' before opening the receipt.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. Safely grab text values using the correct component variables
        String employeeName = txtHours.getText().trim(); // txtHours holds the name string
        
        // Use txtHours1 (Days Worked) to calculate estimated hours for the receipt
        double daysWorked = txtHours1.getText().trim().isEmpty() ? 0 : Double.parseDouble(txtHours1.getText());
        int totalHours = (int) (daysWorked * 8);
        
        // Handle overtime from jTextField3
        int overtime = 0;
        if (!jTextField3.getText().trim().isEmpty()) {
            overtime = (int) Double.parseDouble(jTextField3.getText());
        }
        
        // Handle lates from txtHours2
        int late = 0; 
        if (!txtHours2.getText().trim().isEmpty()) {
            late = (int) Double.parseDouble(txtHours2.getText());
        }

        // 3. Match statutory deduction configurations
        double sssValue = 500.00;
        double philHealthValue = 300.00;
        double pagIbigValue = 100.00;

        // 4. Fire up the Receipt frame and pass the freshly typed name string
        Receipt receiptFrame = new Receipt(
            employeeName,       // Correctly passes "ambas" (String)
            sssValue,           // SSS double
            philHealthValue,    // PhilHealth double
            pagIbigValue,       // Pag-IBIG double
            totalHours,         // Calculated working hours int
            overtime,           // Overtime int
            late,               // Late minutes int
            finalGross,         // Gross Pay double
            finalNet            // Net Pay double
        );

        // 5. Make the receipt popup appear on screen
        receiptFrame.setVisible(true);

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Please verify your numeric fields contain valid numbers before printing.", "Input Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_PrintActionPerformed

    private void txtHours1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHours1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHours1ActionPerformed

    private void txtHours2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHours2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHours2ActionPerformed

    private void txtHours3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHours3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtHours3ActionPerformed
    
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Print;
    private javax.swing.JButton calculate;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JLabel lblgrossPay;
    private javax.swing.JLabel lblnetPay;
    private javax.swing.JLabel lblpagIbig;
    private javax.swing.JLabel lblphilHealth;
    private javax.swing.JLabel lblsss;
    private javax.swing.JButton logOut;
    private javax.swing.JButton save;
    private javax.swing.JTable tblRecords;
    private javax.swing.JTextField txtHours;
    private javax.swing.JTextField txtHours1;
    private javax.swing.JTextField txtHours2;
    private javax.swing.JTextField txtHours3;
    private javax.swing.JTextField txtRate;
    // End of variables declaration//GEN-END:variables
}

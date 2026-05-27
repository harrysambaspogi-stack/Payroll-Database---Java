package db_payroll;
import java.awt.CardLayout;
import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.showMessageDialog;

public class View extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(View.class.getName());

    
    public View() {
        initComponents();
        LIPanel.setVisible(true);
        RPanel.setVisible(false);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        RPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        fName = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        lName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        email = new javax.swing.JTextField();
        signIn = new javax.swing.JButton();
        logIn = new javax.swing.JButton();
        cancel = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        password = new javax.swing.JPasswordField();
        LIPanel = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        email1 = new javax.swing.JTextField();
        signIn1 = new javax.swing.JButton();
        logIn1 = new javax.swing.JButton();
        cancel1 = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        password1 = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(600, 600));
        getContentPane().setLayout(new java.awt.CardLayout());

        RPanel.setPreferredSize(new java.awt.Dimension(600, 500));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Register");

        fName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fNameActionPerformed(evt);
            }
        });

        jLabel2.setText("First Name");

        lName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                lNameActionPerformed(evt);
            }
        });

        jLabel3.setText("Last Name");

        jLabel4.setText("Email");

        email.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                emailActionPerformed(evt);
            }
        });

        signIn.setText("Continue");
        signIn.setDoubleBuffered(true);
        signIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signInActionPerformed(evt);
            }
        });

        logIn.setText("Log In");
        logIn.setDoubleBuffered(true);
        logIn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logInActionPerformed(evt);
            }
        });

        cancel.setText("Cancel");
        cancel.setDoubleBuffered(true);
        cancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancelActionPerformed(evt);
            }
        });

        jLabel5.setText("Password");

        password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout RPanelLayout = new javax.swing.GroupLayout(RPanel);
        RPanel.setLayout(RPanelLayout);
        RPanelLayout.setHorizontalGroup(
            RPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RPanelLayout.createSequentialGroup()
                .addGroup(RPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(RPanelLayout.createSequentialGroup()
                        .addGap(116, 116, 116)
                        .addGroup(RPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(fName, javax.swing.GroupLayout.PREFERRED_SIZE, 368, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(RPanelLayout.createSequentialGroup()
                                .addComponent(cancel)
                                .addGap(86, 86, 86)
                                .addComponent(logIn)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(signIn))
                            .addComponent(password)
                            .addComponent(email)
                            .addComponent(lName, javax.swing.GroupLayout.PREFERRED_SIZE, 368, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(RPanelLayout.createSequentialGroup()
                        .addGap(260, 260, 260)
                        .addComponent(jLabel1)))
                .addContainerGap(116, Short.MAX_VALUE))
        );
        RPanelLayout.setVerticalGroup(
            RPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RPanelLayout.createSequentialGroup()
                .addGap(66, 66, 66)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(fName, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lName, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(email, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(password, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47)
                .addGroup(RPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(signIn)
                    .addComponent(logIn)
                    .addComponent(cancel))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        getContentPane().add(RPanel, "card2");

        LIPanel.setPreferredSize(new java.awt.Dimension(600, 500));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel6.setText("Log In");

        jLabel9.setText("Email");

        email1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                email1ActionPerformed(evt);
            }
        });

        signIn1.setText("Sign In");
        signIn1.setDoubleBuffered(true);
        signIn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                signIn1ActionPerformed(evt);
            }
        });

        logIn1.setText("Log In");
        logIn1.setDoubleBuffered(true);
        logIn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logIn1ActionPerformed(evt);
            }
        });

        cancel1.setText("Cancel");
        cancel1.setDoubleBuffered(true);
        cancel1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancel1ActionPerformed(evt);
            }
        });

        jLabel10.setText("Password");

        password1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                password1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout LIPanelLayout = new javax.swing.GroupLayout(LIPanel);
        LIPanel.setLayout(LIPanelLayout);
        LIPanelLayout.setHorizontalGroup(
            LIPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(LIPanelLayout.createSequentialGroup()
                .addGroup(LIPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(LIPanelLayout.createSequentialGroup()
                        .addGap(116, 116, 116)
                        .addGroup(LIPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(LIPanelLayout.createSequentialGroup()
                                .addComponent(cancel1)
                                .addGap(86, 86, 86)
                                .addComponent(signIn1)
                                .addGap(86, 86, 86)
                                .addComponent(logIn1))
                            .addGroup(LIPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(email1, javax.swing.GroupLayout.DEFAULT_SIZE, 368, Short.MAX_VALUE)
                                .addComponent(password1))))
                    .addGroup(LIPanelLayout.createSequentialGroup()
                        .addGap(265, 265, 265)
                        .addComponent(jLabel6)))
                .addGap(0, 116, Short.MAX_VALUE))
        );
        LIPanelLayout.setVerticalGroup(
            LIPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(LIPanelLayout.createSequentialGroup()
                .addGap(66, 66, 66)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(email1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(password1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addGroup(LIPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(signIn1)
                    .addComponent(cancel1)
                    .addComponent(logIn1))
                .addContainerGap(193, Short.MAX_VALUE))
        );

        getContentPane().add(LIPanel, "card3");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void fNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fNameActionPerformed
    
    private void signInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signInActionPerformed
    String fN, lN, em, pas, query;

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:MySQL://localhost:3306/payroll";
        String user = "root";
        String pass = "";
        Connection con = DriverManager.getConnection(url, user, pass);

        if ("".equals(fName.getText())) {
            showMessageDialog(new JFrame(), "First Name is required", "Dialog", JOptionPane.ERROR_MESSAGE);
        } else if ("".equals(lName.getText())) {
            showMessageDialog(new JFrame(), "Last Name is required", "Dialog", JOptionPane.ERROR_MESSAGE);
        } else if ("".equals(email.getText())) {
            showMessageDialog(new JFrame(), "Email Address is required", "Dialog", JOptionPane.ERROR_MESSAGE);
        } else if (password.getPassword().length == 0) {
            showMessageDialog(new JFrame(), "Password is required", "Dialog", JOptionPane.ERROR_MESSAGE);
        } else {
            fN = fName.getText().trim(); //trim for spaces
            lN = lName.getText().trim();
            em = email.getText();
            pas = new String(password.getPassword());
            //regex basta condition
            String namePattern = "^[A-Za-z]+$";
            String emailPattern = "^[A-Za-z0-9._%+-]+@gmail\\.com$";
            String passwordPattern = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()_+=<>?]).{8,}$";

            if (!fN.matches(namePattern)) {
                showMessageDialog(new JFrame(), "First Name must contain only letters", "Invalid First Name", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!lN.matches(namePattern)) {
                showMessageDialog(new JFrame(), "Last Name must contain only letters", "Invalid Last Name", JOptionPane.ERROR_MESSAGE);
                return;
            }
            // bat ! para pag male, eto yung mag print boi
            if (!em.matches(emailPattern)) {
                showMessageDialog(new JFrame(), "Email must be a valid Gmail address (User@gmail.com).", "Invalid Email", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!pas.matches(passwordPattern)) {
                showMessageDialog(new JFrame(), "Password must contain at least 8 characters, one uppercase letter, one number, and one special character.", "Weak Password", JOptionPane.ERROR_MESSAGE);
                return;
            }
            //database info getter
            query = "INSERT INTO user (first_name, last_name, email, password) VALUES (?, ?, ?, ?)";
            try (java.sql.PreparedStatement pstmt = con.prepareStatement(query)) {
                pstmt.setString(1, fN);
                pstmt.setString(2, lN);
                pstmt.setString(3, em);
                pstmt.setString(4, pas);
                pstmt.executeUpdate();

                fName.setText("");
                lName.setText("");
                email.setText("");
                password.setText("");
                showMessageDialog(null, "Successfully Registered");
            }

            con.close();
        }
    } catch (Exception e) {
        System.out.println("Error " + e.getMessage());
        showMessageDialog(new JFrame(), "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    }//GEN-LAST:event_signInActionPerformed

    private void logInActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logInActionPerformed
        CardLayout card = (CardLayout)getContentPane().getLayout();
        card.show(getContentPane(), "card3");
        email1.requestFocus();
    }//GEN-LAST:event_logInActionPerformed

    private void cancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancelActionPerformed

        fName.setText("");
        lName.setText("");
        email.setText("");
        password.setText("");
    
        System.exit(0);
    }//GEN-LAST:event_cancelActionPerformed
    private void email1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_email1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_email1ActionPerformed
    private void logIn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logIn1ActionPerformed
     String em = email1.getText().trim();
        String pas = new String(password1.getPassword());
        String emailPattern = "^[A-Za-z0-9._%+-]+@gmail\\.com$";
        String passwordPattern = "^(?=.*[0-9])(?=.*[A-Z])(?=.*[!@#$%^&*()_+=<>?]).{8,}$";

        /*[DATABASE FUNCTION: SELECT]
        This command searches the 'user' table for a row where 
        the email AND the password match the user's input.*/
        String query = "SELECT * FROM user WHERE email = ? AND password = ?";

        if (em.isEmpty() || pas.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Email and Password", "Input Required", JOptionPane.WARNING_MESSAGE);
        return;
    }

    if (!em.matches(emailPattern)) {
        JOptionPane.showMessageDialog(this, "Email must be a valid Gmail address (e.g., user@gmail.com)", "Invalid Email", JOptionPane.ERROR_MESSAGE);
        return;
    }

    if (!pas.matches(passwordPattern)) {
        JOptionPane.showMessageDialog(this, "Password must contain at least 8 characters, one uppercase letter, one number, and one special character.", "Weak Password", JOptionPane.ERROR_MESSAGE);
        return;
        }
        
        Connection con = DBConnection.connect();
        
        try (java.sql.PreparedStatement pstmt = con.prepareStatement(query)){
            pstmt.setString(1, em);
            pstmt.setString(2, pas);
            
            /*[DATABASE FUNCTION: executeQuery]
            Unlike executeUpdate, executeQuery is for READING data.
            It returns a ResultSet object (a virtual table of the results).*/
            try (java.sql.ResultSet rs = pstmt.executeQuery()) {
                /*[DATABASE FUNCTION: ResultSet.next()]
                This moves the cursor to the first matching row.
                If it returns 'true', we found the user!*/
                if (rs.next()) {
                    String name = rs.getString("first_name");
                    // You can pull data out of the row using rs.getString("column_name")
                    JOptionPane.showMessageDialog(this, "Welcome back " + "!", "Log In Successful", JOptionPane.INFORMATION_MESSAGE);
                    PayrollDashboard dash = new PayrollDashboard(name);
                    dash.setVisible(true);
                    this.dispose();
                } else {
                    // If rs.next() is false, the database found 0 matching rows.
                    JOptionPane.showMessageDialog(this, "Invalid Email or Password. Please try again. ", "LogIn Failed", JOptionPane.ERROR_MESSAGE);
                }
            }
            con.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Could Not Find Account please Register", "", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }//GEN-LAST:event_logIn1ActionPerformed

    private void cancel1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel1ActionPerformed
        email.setText("");
        password.setText("");
    

        System.exit(0);
    }//GEN-LAST:event_cancel1ActionPerformed

    private void password1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_password1ActionPerformed

    }//GEN-LAST:event_password1ActionPerformed

    private void signIn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_signIn1ActionPerformed
        CardLayout card = (CardLayout)getContentPane().getLayout();
        card.show(getContentPane(), "card2");
    }//GEN-LAST:event_signIn1ActionPerformed

    private void passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordActionPerformed

    private void emailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_emailActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_emailActionPerformed

    private void lNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_lNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_lNameActionPerformed

    public static void main(String args[]) {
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

        java.awt.EventQueue.invokeLater(() -> new View().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel LIPanel;
    private javax.swing.JPanel RPanel;
    private javax.swing.JButton cancel;
    private javax.swing.JButton cancel1;
    private javax.swing.JTextField email;
    private javax.swing.JTextField email1;
    private javax.swing.JTextField fName;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField lName;
    private javax.swing.JButton logIn;
    private javax.swing.JButton logIn1;
    private javax.swing.JPasswordField password;
    private javax.swing.JPasswordField password1;
    private javax.swing.JButton signIn;
    private javax.swing.JButton signIn1;
    // End of variables declaration//GEN-END:variables
}

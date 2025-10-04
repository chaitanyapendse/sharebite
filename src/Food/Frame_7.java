/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Food;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.util.logging.Logger;
import java.util.logging.Level;

/**
 *
 * @author CHAITANYA
 */
public class Frame_7 extends javax.swing.JFrame {
    
    // --- FIX 1: ADD MISSING CLASS-LEVEL VARIABLES ---
    private static final Logger logger = Logger.getLogger(Frame_7.class.getName()); 
    private int currentDonationId; 
    private String currentUserName; // Variable to store the username

/**
 * Parameterized Constructor for registration follow-up (Accepts username)
 */
// --- Code inside Frame_7.java (Parameterized Constructor) ---

// --- REPLACE THE EXISTING public Frame_7(String userName) CONSTRUCTOR ---

public Frame_7(String userName) {
    initComponents();
    this.currentUserName = userName;
    
    // Disable components...
    jTextArea1.setEditable(false); 
    jTextField1.setEditable(false);
    jButton1.setEnabled(false); // Disable CLAIM button
    
    // 1. Show the welcome/setup message (Code pauses here until user clicks OK)
    javax.swing.JOptionPane.showMessageDialog(this, 
        "Welcome! Please proceed with your organization setup.", 
        "NGO Setup", 
        javax.swing.JOptionPane.INFORMATION_MESSAGE
    );
    // <<< Code resumes after OK click >>>
    
    // 2. Immediately redirect to the final NGO Dashboard (Frame_6)
    new Frame_6().setVisible(true);
    
    // 3. Close this temporary Frame_7 setup screen
    this.dispose();
}
    // MODIFIED CONSTRUCTOR: Accepts the donationId and initializes the frame
 public Frame_7(int donationId) {
        initComponents();
        this.currentDonationId = donationId;
        // Make display fields read-only
        jTextArea1.setEditable(false); 
        jTextField1.setEditable(false); 
        loadDonationDetails();
    }
    /**
     * Creates new form Frame_7
     */
    public Frame_7() {
        initComponents();
        jTextArea1.setEditable(false);
        jTextField1.setEditable(false);
    }
// --- Data Fetching Method ---
private void loadDonationDetails() {
    String sql = "SELECT food_name, pickup_address, status FROM Donations WHERE donation_id = ?";
    
    try (Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, currentDonationId);
        
        try (ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                String status = rs.getString("status");
                
                if ("CLAIMED".equals(status)) {
                     JOptionPane.showMessageDialog(this, "This donation has already been claimed.", "Status Update", JOptionPane.WARNING_MESSAGE);
                     jButton1.setEnabled(false); // Disable Claim button
                }
                
                // Display the details (mapped to your component names)
                jTextField1.setText(rs.getString("food_name")); // Food Name
                jTextArea1.setText(rs.getString("pickup_address")); // Donor Address
                
            } else {
                JOptionPane.showMessageDialog(this, "Donation not found.", "Error", JOptionPane.ERROR_MESSAGE);
                jButton1.setEnabled(false);
            }
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Database Error loading details: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        logger.log(java.util.logging.Level.SEVERE, null, ex);
    }
}
// --- PASTE THIS NEW METHOD INTO Frame_7.java ---

// --- PASTE THIS NEW METHOD INTO Frame_7.java ---

private String processClaimAndUpdateStatus() throws SQLException {
    String donorEmail = null;
    
    // SQL to update the status 
    String sqlUpdate = "UPDATE Donations SET status = 'CLAIMED' WHERE donation_id = ?";
    
    // SQL to fetch the email (Requires joining Users and Donations tables)
    String sqlSelectEmail = "SELECT u.email FROM Users u JOIN Donations d ON u.username = d.donor_username WHERE d.donation_id = ?";
    
    try (Connection conn = DBConnection.getConnection()) {
        // A. Get Donor Email First
        try (PreparedStatement pstmtEmail = conn.prepareStatement(sqlSelectEmail)) {
            pstmtEmail.setInt(1, currentDonationId);
            try (ResultSet rs = pstmtEmail.executeQuery()) {
                if (rs.next()) {
                    donorEmail = rs.getString("email");
                }
            }
        }

        // B. Update Status if Email was Found
        if (donorEmail != null) {
            try (PreparedStatement pstmtUpdate = conn.prepareStatement(sqlUpdate)) {
                pstmtUpdate.setInt(1, currentDonationId);
                pstmtUpdate.executeUpdate();
                return donorEmail; // Return email on successful update
            }
        }
    }
    return null; // Return null if claim failed or email not found
}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();

        jLabel2.setFont(new java.awt.Font("Stencil", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 204, 51));
        jLabel2.setText("SHARE");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Image/Sharebite-removebg-preview.jpg"))); // NOI18N
        jLabel4.setText("jLabel3");

        jLabel3.setFont(new java.awt.Font("Stencil", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 204, 51));
        jLabel3.setText("SHARE");

        jLabel1.setFont(new java.awt.Font("Stencil", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 102, 0));
        jLabel1.setText("BITE");

        jLabel5.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        jLabel5.setText("Food Name :- ");

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        jLabel6.setText("Donor Address:-");

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        jLabel7.setText("Claim Confirmation:- ");

        jButton1.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        jButton1.setText("CLAIM");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        jButton2.setText("BACK");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jTextField1.setText("jTextField1");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel5))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane1)
                                    .addComponent(jTextField1)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGap(18, 18, 18)
                                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(93, 93, 93)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(188, 188, 188)
                        .addComponent(jButton1)
                        .addGap(33, 33, 33)
                        .addComponent(jButton2)))
                .addContainerGap(142, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel1))
                .addGap(56, 56, 56)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 14, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addGap(54, 54, 54))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    // --- ACTION: CLAIM Button Logic (jButton1) ---

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
            // Go back to the NGO Dashboard (Frame_6) without claiming
            Frame_6 ngoDashboard = new Frame_6();
            ngoDashboard.setVisible(true);
            this.dispose();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       String confirmation = jTextField2.getText(); // jTextField2 is the Confirmation Input field
    
    // This is the first check, which should immediately show a pop-up if the word is missing/wrong.
    if (!"CLAIM".equalsIgnoreCase(confirmation.trim())) {
        javax.swing.JOptionPane.showMessageDialog(this, "Please type 'CLAIM' in the confirmation box to proceed.", "Confirmation Required", javax.swing.JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
        // Process the claim and get the donor's email
        String email = processClaimAndUpdateStatus();

        if (email != null) {
            // SUCCESS POP-UP
            javax.swing.JOptionPane.showMessageDialog(this, 
                "CLAIM SUCCESSFUL!\n\nDonor Email: " + email, 
                "Food Claimed", 
                javax.swing.JOptionPane.INFORMATION_MESSAGE
            );

            // Navigate back to the NGO Dashboard (Frame_6)
            Frame_6 ngoDashboard = new Frame_6();
            ngoDashboard.setVisible(true);
            this.dispose();
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Claim failed. Donation not found or unable to update status.", "Claim Failed", javax.swing.JOptionPane.ERROR_MESSAGE);
        }

    } catch (SQLException ex) {
        javax.swing.JOptionPane.showMessageDialog(this, "Database Error during claim process: " + ex.getMessage(), "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        // Do not suppress the stack trace here, as it's useful for debugging
    }
    }//GEN-LAST:event_jButton1ActionPerformed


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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Frame_7().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables
}

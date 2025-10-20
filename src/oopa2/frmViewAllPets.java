/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package oopa2;

import java.awt.Color;
import java.util.ArrayList;
import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author 50050809
 */
public class frmViewAllPets extends JFrame implements ThemedFrame {

    /**
     * Creates new form frmViewAllPets
     */
    public frmViewAllPets() {
        initComponents();
        setLocationRelativeTo(null);
        ThemeManager.register(this);

        // Define column names for table
        String[] columnNames = {
            "ID", "Type", "Age", "Owner", "Telephone", "Address",
            "Extra Info"
        };

        // Prepare data for the table
        ArrayList<Object[]> tableData = new ArrayList<>();

        for (Pet p : AppData.pets) {
            int id = p.getPetID();
            String type = p.getPetType();
            String age = p.getPetAge();
            String owner = p.getOwnerName();
            String phone = p.getTelephone();
            String address = p.getAddress();
            String extraInfo = "";

            if (p instanceof Cat cat) {
                extraInfo = String.format("Lamb: %s, Chicken:\n %s, Fish: %s, Toys: %s",
                        cat.isFoodTypeLamb(), cat.isFoodTypeChicken(),
                        cat.isFoodTypeFish(), cat.isToys());

            } else if (p instanceof Dog dog) {
                extraInfo = String.format("Walking: %s, Food Type: %s,\n Grooming: %s, Breed: %s",
                        dog.isRequiresWalking(), dog.isFeedType(),
                        dog.isGrooming(), dog.getBreed());

            } else if (p instanceof Rabbit rabbit) {
                extraInfo = String.format("Carrots: %s, Lettuce: %s",
                        rabbit.isCarrots(), rabbit.isLettuce());
            }

            // Add a row
            tableData.add(new Object[]{id, type, age, owner, phone, address, extraInfo});
        }

        // Convert to array for DefaultTableModel
        Object[][] dataArray = tableData.toArray(new Object[0][]);

        // Set model to the JTable
        DefaultTableModel model = new DefaultTableModel(dataArray, columnNames) {
            // Make cells non-editable
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            
        };
        tblAllPets.setModel(model);
        // Set column widths
        tblAllPets.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tblAllPets.getColumnModel().getColumn(0).setPreferredWidth(40);  // Type
        tblAllPets.getColumnModel().getColumn(1).setPreferredWidth(40);  // ID
        tblAllPets.getColumnModel().getColumn(2).setPreferredWidth(120);  // Age
        tblAllPets.getColumnModel().getColumn(3).setPreferredWidth(80); // Owner
        tblAllPets.getColumnModel().getColumn(4).setPreferredWidth(100); // Telephone
        tblAllPets.getColumnModel().getColumn(5).setPreferredWidth(150); // Address
        tblAllPets.getColumnModel().getColumn(6).setPreferredWidth(400); // Extra Info

        // Center-align all cells
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        for (int i = 0; i < tblAllPets.getColumnCount(); i++) {
            tblAllPets.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
    }

    @Override
    public void applyTheme(String theme) {
        if (theme.equals("dark")) {
            ThemeUtils.applyTheme(
                    this.getContentPane(),
                    java.awt.Color.BLACK, // Button BG
                    java.awt.Color.WHITE, // Button FG
                    java.awt.Color.WHITE, // Label FG
                    java.awt.Color.BLACK, // TextField BG
                    java.awt.Color.WHITE, // TextField FG
                    java.awt.Color.DARK_GRAY // Panel BG
            );
        } else if (theme.equals("light")) {
            ThemeUtils.applyTheme(
                    this.getContentPane(),
                    java.awt.Color.WHITE, // Button BG
                    java.awt.Color.BLACK, // Button FG
                    java.awt.Color.BLACK, // Label FG
                    java.awt.Color.WHITE, // TextField BG
                    java.awt.Color.BLACK, // TextField FG
                    java.awt.Color.LIGHT_GRAY // Panel BG
            );
        } else if (theme.equals(
                "normal")) {

            Color myBlue = new Color(143, 225, 244);
            Color myYellow = new Color(255, 255, 151);
            Color myDarkBlue = new Color(0, 0, 153);

            ThemeUtils.applyTheme(
                    this.getContentPane(),
                    myBlue, // Button BG
                    Color.BLACK, // Button FG
                    myDarkBlue, // Label FG
                    Color.WHITE, // TextField BG
                    Color.BLACK, // TextField FG
                    myYellow // Panel BG
            );
            {
                ThemeUtils.resetTheme(this.getContentPane());
            }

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
        lblSubTitle = new javax.swing.JLabel();
        lblTitle = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblAllPets = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1000, 600));
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 151));
        jPanel1.setMaximumSize(new java.awt.Dimension(670, 300));
        jPanel1.setMinimumSize(new java.awt.Dimension(670, 300));
        jPanel1.setPreferredSize(new java.awt.Dimension(670, 300));

        lblSubTitle.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblSubTitle.setForeground(new java.awt.Color(0, 0, 153));
        lblSubTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubTitle.setText("View All Pets");
        lblSubTitle.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblSubTitle.setMaximumSize(new java.awt.Dimension(1000, 41));
        lblSubTitle.setMinimumSize(new java.awt.Dimension(1000, 41));
        lblSubTitle.setPreferredSize(new java.awt.Dimension(1000, 41));

        lblTitle.setBackground(new java.awt.Color(153, 0, 0));
        lblTitle.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(0, 0, 153));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Pet Hotel Booking System");
        lblTitle.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblTitle.setMaximumSize(new java.awt.Dimension(1000, 41));
        lblTitle.setMinimumSize(new java.awt.Dimension(1000, 41));
        lblTitle.setPreferredSize(new java.awt.Dimension(1000, 41));

        btnBack.setBackground(new java.awt.Color(143, 225, 244));
        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnBack.setText("Back");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        tblAllPets.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jScrollPane2.setViewportView(tblAllPets);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSubTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 740, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(lblSubTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(100, 100, 100))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1000, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        this.dispose();
        AppData.frPet.setVisible(true);
    }//GEN-LAST:event_btnBackActionPerformed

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
            java.util.logging.Logger.getLogger(frmViewAllPets.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(frmViewAllPets.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(frmViewAllPets.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(frmViewAllPets.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new frmViewAllPets().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblSubTitle;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTable tblAllPets;
    // End of variables declaration//GEN-END:variables
}

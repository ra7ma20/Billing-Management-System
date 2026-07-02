package sweproject1;


import sweproject1.home;
import javax.swing.JOptionPane;


public class login_1 extends javax.swing.JFrame {

   
public login_1() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        username = new javax.swing.JLabel();
        password = new javax.swing.JLabel();
        UsenameField = new javax.swing.JTextField();
        PasswordField = new javax.swing.JPasswordField();
        showpasswordBox = new javax.swing.JCheckBox();
        loginbutton = new javax.swing.JButton();
        closebutton = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setSize(new java.awt.Dimension(1600, 900));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        username.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        username.setText("username");
        getContentPane().add(username, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 410, -1, 20));

        password.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        password.setText("password");
        getContentPane().add(password, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 450, -1, -1));

        UsenameField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        UsenameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UsenameFieldActionPerformed(evt);
            }
        });
        getContentPane().add(UsenameField, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 410, 191, -1));

        PasswordField.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(PasswordField, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 450, 191, -1));

        showpasswordBox.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        showpasswordBox.setText("show password");
        showpasswordBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                showpasswordBoxActionPerformed(evt);
            }
        });
        getContentPane().add(showpasswordBox, new org.netbeans.lib.awtextra.AbsoluteConstraints(1080, 500, -1, -1));

        loginbutton.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        loginbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/login.png"))); // NOI18N
        loginbutton.setText("login");
        loginbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginbuttonActionPerformed(evt);
            }
        });
        getContentPane().add(loginbutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(1070, 540, -1, -1));

        closebutton.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        closebutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/close Jframe.png"))); // NOI18N
        closebutton.setText("close");
        closebutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                closebuttonActionPerformed(evt);
            }
        });
        getContentPane().add(closebutton, new org.netbeans.lib.awtextra.AbsoluteConstraints(1180, 540, -1, -1));
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, -1, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/login ani.gif"))); // NOI18N
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(980, 260, 280, 150));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/login background.PNG"))); // NOI18N
        jLabel1.setText("jLabel1");
        jLabel1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jLabel1.setMaximumSize(new java.awt.Dimension(1600, 900));
        jLabel1.setMinimumSize(new java.awt.Dimension(1600, 900));
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1360, 770));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void UsenameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UsenameFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UsenameFieldActionPerformed

    private void closebuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_closebuttonActionPerformed
        // TODO add your handling code here:
        int a=JOptionPane.showConfirmDialog(null, "Do you really want to close the application" , "select", JOptionPane.YES_NO_OPTION);
        if(a==0)
        {
            System.exit(0);
        }
    }//GEN-LAST:event_closebuttonActionPerformed

    private void loginbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginbuttonActionPerformed
        // TODO add your handling code here:
        if(UsenameField.getText().equals("admin") &&  PasswordField.getText().equals("123456")) {
            setVisible(false);
          new home().setVisible(true);
    } else JOptionPane.showMessageDialog(null,"incorrect Username or Password");
        
    }//GEN-LAST:event_loginbuttonActionPerformed

    private void showpasswordBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_showpasswordBoxActionPerformed
        // TODO add your handling code here:
        if(showpasswordBox.isSelected())
        {
            PasswordField.setEchoChar((char)0);
        }
        else
            PasswordField.setEchoChar('*');
    }//GEN-LAST:event_showpasswordBoxActionPerformed

  
    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new login_1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPasswordField PasswordField;
    private javax.swing.JTextField UsenameField;
    private javax.swing.JButton closebutton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JButton loginbutton;
    private javax.swing.JLabel password;
    private javax.swing.JCheckBox showpasswordBox;
    private javax.swing.JLabel username;
    // End of variables declaration//GEN-END:variables
}

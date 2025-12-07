/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package network_latency_tester_tool;

import java.io.FileWriter;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author RAJIB GOSWAMI
 */
public class shost extends javax.swing.JFrame {

    private List<LatencyResult> historicalResults = new ArrayList<>();

    private static final int MAX_PINGS = 5;
    private static final int TIMEOUT_MS = 3000;
    private static final int INTERVAL_MS = 1000;

    private static class LatencyResult {

        String host;
        long latency;

        LatencyResult(String host, long latency) {
            this.host = host;
            this.latency = latency;
        }
    }

    public void check() {
        String hostsInput = adrs.getText().trim();
        if (hostsInput.isEmpty()) {
            output.setText(output.getText() + "Please enter valid host.\n");
            return;
        }

        List<String> hostsToTest = Arrays.asList(hostsInput.split("\\s*,\\s*"));

        for (String host : hostsToTest) {
            long totalLatency = 0;

            for (int i = 0; i < MAX_PINGS; i++) {
                long latency = pingHost(host);
                if (latency < 0) {
                    output.setText(output.getText() + "You are in Offline. Please connect to the Internet \n");
                    break;
                }
                output.setText(output.getText() + "Host " + host + " -Latency at " + (i + 1) + "th Check:" + latency + " ms\n");
                totalLatency += latency;
                historicalResults.add(new LatencyResult(host, latency));

                try {
                    Thread.sleep(INTERVAL_MS);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            double averageLatency = (double) totalLatency / MAX_PINGS;
            output.setText(output.getText() + "Host " + host + " - Average Latency: " + averageLatency + " ms\n");

            try {

                FileWriter Writer = new FileWriter("history.txt", true);
                Writer.write("Host: " + host + " - Average Latency: " + averageLatency + " ms.");
                Writer.write(System.getProperty("line.separator"));
                Writer.close();
            } catch (Exception e) {

            }
        }
        output.setText(output.getText() + "Thank You for using Network Latency Taster Tool.\n");
    }

    private long pingHost(String host) {
        try {
            long beforeTime = System.currentTimeMillis();
            boolean reachable = InetAddress.getByName(host).isReachable(TIMEOUT_MS);
            long afterTime = System.currentTimeMillis();

            if (reachable) {
                return afterTime - beforeTime;
            } else {
                return -1; // Host not reachable
            }
        } catch (Exception e) {
            return -1;
        }
    }

    public shost() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        adrs = new javax.swing.JTextField();
        checkbtn = new javax.swing.JButton();
        back = new javax.swing.JButton();
        history = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        output = new javax.swing.JTextArea();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Berlin Sans FB Demi", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Check network quality with single host");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(57, 21, -1, -1));

        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Enter IP address or Website link here:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 70, -1, -1));

        adrs.setBackground(new java.awt.Color(204, 255, 255));
        getContentPane().add(adrs, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 102, 285, 40));

        checkbtn.setBackground(new java.awt.Color(0, 255, 102));
        checkbtn.setText("Check");
        checkbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkbtnActionPerformed(evt);
            }
        });
        getContentPane().add(checkbtn, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 110, 75, -1));

        back.setBackground(new java.awt.Color(255, 255, 204));
        back.setText("Back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });
        getContentPane().add(back, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 75, -1));

        history.setBackground(new java.awt.Color(153, 153, 255));
        history.setText("History");
        history.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                historyActionPerformed(evt);
            }
        });
        getContentPane().add(history, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 270, 75, -1));

        jButton1.setBackground(new java.awt.Color(255, 0, 51));
        jButton1.setText("Exit");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 270, -1, -1));

        output.setEditable(false);
        output.setBackground(new java.awt.Color(204, 255, 204));
        output.setColumns(20);
        output.setRows(5);
        jScrollPane1.setViewportView(output);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 146, 390, 110));

        jLabel3.setIcon(new javax.swing.ImageIcon("D:\\6th sem\\Data Communication Lab\\Project\\program\\Network_Latency_Tester_Tool\\src\\bb.jpg")); // NOI18N
        jLabel3.setText("jLabel3");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 530, 310));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
        App ob1 = new App();
        ob1.setVisible(true);
        dispose();
    }//GEN-LAST:event_backActionPerformed

    private void historyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_historyActionPerformed
        history ob2 = new history();
        ob2.setVisible(true);
        dispose();
    }//GEN-LAST:event_historyActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void checkbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkbtnActionPerformed
        String id = adrs.getText();
        check();
    }//GEN-LAST:event_checkbtnActionPerformed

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
            java.util.logging.Logger.getLogger(shost.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(shost.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(shost.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(shost.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new shost().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField adrs;
    private javax.swing.JButton back;
    private javax.swing.JButton checkbtn;
    private javax.swing.JButton history;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea output;
    // End of variables declaration//GEN-END:variables
}

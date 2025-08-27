/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ventacemento1;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 *
 * @author jorge
 */
public class vista extends javax.swing.JFrame {

  private VentaCemento1 venta;
    public vista() {
        initComponents();
         venta = new VentaCemento1(this);
        setLocationRelativeTo(null);
        BarCarga.setStringPainted(true);
        UIManager.put("ProgressBar.selectionForeground", java.awt.Color.WHITE); // color del texto
        UIManager.put("ProgressBar.selectionBackground", java.awt.Color.BLACK); // contorno texto
        
           venta = new VentaCemento1(this);
    setLocationRelativeTo(null);
    BarCarga.setStringPainted(true);

    iniciarGiroContinuo(); // aquí empieza a girar
    
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BarCarga = new javax.swing.JProgressBar();
        btPlay = new javax.swing.JButton();
        btPausa = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        lblonoff2 = new javax.swing.JLabel();
        lblimage = new javax.swing.JLabel();
        lblonoff1 = new javax.swing.JLabel();
        lbCantidad2 = new javax.swing.JLabel();
        lbConteo2 = new javax.swing.JLabel();
        lbConteo1 = new javax.swing.JLabel();
        lbCantidad1 = new javax.swing.JLabel();
        lbConsumidor2 = new javax.swing.JLabel();
        lbConsumidor1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        Vendedor = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        BarCarga.setBackground(new java.awt.Color(204, 204, 204));

        btPlay.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/play2.png"))); // NOI18N
        btPlay.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btPlayActionPerformed(evt);
            }
        });

        btPausa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Pausa1.png"))); // NOI18N
        btPausa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btPausaActionPerformed(evt);
            }
        });

        jSeparator1.setBackground(new java.awt.Color(0, 102, 204));
        jSeparator1.setForeground(new java.awt.Color(255, 255, 255));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator1.setAlignmentX(1.0F);
        jSeparator1.setAlignmentY(1.0F);

        jSeparator2.setBackground(new java.awt.Color(0, 102, 204));
        jSeparator2.setForeground(new java.awt.Color(255, 255, 255));
        jSeparator2.setAlignmentX(1.0F);
        jSeparator2.setAlignmentY(1.0F);

        lblonoff2.setBackground(new java.awt.Color(255, 255, 255));
        lblonoff2.setForeground(new java.awt.Color(0, 0, 0));
        lblonoff2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblonoff2.setText("-");
        lblonoff2.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 204, 0)));
        lblonoff2.setOpaque(true);

        lblimage.setBackground(new java.awt.Color(204, 204, 204));
        lblimage.setIcon(new javax.swing.ImageIcon("C:\\Users\\jorge\\Downloads\\cementoOri2.png")); // NOI18N

        lblonoff1.setBackground(new java.awt.Color(255, 255, 255));
        lblonoff1.setForeground(new java.awt.Color(0, 0, 0));
        lblonoff1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblonoff1.setText("-");
        lblonoff1.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(255, 204, 0)));
        lblonoff1.setOpaque(true);

        lbCantidad2.setBackground(new java.awt.Color(255, 255, 255));
        lbCantidad2.setForeground(new java.awt.Color(0, 0, 0));
        lbCantidad2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbCantidad2.setText("Cantidad: ?");
        lbCantidad2.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 153, 204)));
        lbCantidad2.setOpaque(true);

        lbConteo2.setBackground(new java.awt.Color(255, 255, 255));
        lbConteo2.setForeground(new java.awt.Color(0, 0, 0));
        lbConteo2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbConteo2.setText("? / ?");
        lbConteo2.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 153, 204)));
        lbConteo2.setOpaque(true);

        lbConteo1.setBackground(new java.awt.Color(255, 255, 255));
        lbConteo1.setForeground(new java.awt.Color(0, 0, 0));
        lbConteo1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbConteo1.setText("? / ?");
        lbConteo1.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 153, 204)));
        lbConteo1.setOpaque(true);

        lbCantidad1.setBackground(new java.awt.Color(255, 255, 255));
        lbCantidad1.setForeground(new java.awt.Color(0, 0, 0));
        lbCantidad1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbCantidad1.setText("Cantidad: ?");
        lbCantidad1.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 153, 204)));
        lbCantidad1.setOpaque(true);

        lbConsumidor2.setBackground(new java.awt.Color(255, 255, 102));
        lbConsumidor2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbConsumidor2.setForeground(new java.awt.Color(0, 0, 0));
        lbConsumidor2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbConsumidor2.setText("Consumidor: ?");
        lbConsumidor2.setOpaque(true);

        lbConsumidor1.setBackground(new java.awt.Color(255, 255, 102));
        lbConsumidor1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbConsumidor1.setForeground(new java.awt.Color(0, 0, 0));
        lbConsumidor1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbConsumidor1.setText("Consumidor: ?");
        lbConsumidor1.setOpaque(true);

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/paciente.png"))); // NOI18N

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/paciente.png"))); // NOI18N

        Vendedor.setBackground(new java.awt.Color(255, 255, 102));
        Vendedor.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Vendedor.setForeground(new java.awt.Color(0, 0, 0));
        Vendedor.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Vendedor.setText("Vendedor");
        Vendedor.setOpaque(true);

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/empleado (1).png"))); // NOI18N

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Century Schoolbook", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Ventas de Cementos Escorpion");
        jLabel2.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(0, 153, 204)));
        jLabel2.setOpaque(true);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Adobe Express - file (2).jpg"))); // NOI18N
        jLabel1.setText("jLabel1");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 890, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(690, 690, 690)
                            .addComponent(lbConsumidor1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(790, 790, 790)
                            .addComponent(lbCantidad1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(90, 90, 90)
                            .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(570, 570, 570)
                            .addComponent(lblonoff1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(80, 80, 80)
                            .addComponent(Vendedor, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(480, 480, 480)
                            .addComponent(btPlay, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(720, 720, 720)
                            .addComponent(lblonoff2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(630, 630, 630)
                            .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(630, 630, 630)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(710, 710, 710)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(710, 710, 710)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(690, 690, 690)
                            .addComponent(lbConsumidor2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(790, 790, 790)
                            .addComponent(lbCantidad2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(790, 790, 790)
                            .addComponent(lbConteo2, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(360, 360, 360)
                            .addComponent(btPausa, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(790, 790, 790)
                            .addComponent(lbConteo1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(300, 300, 300)
                            .addComponent(BarCarga, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(370, 370, 370)
                            .addComponent(lblimage, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(230, 230, 230)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 890, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 490, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(80, 80, 80)
                            .addComponent(lbConsumidor1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(20, 20, 20)
                            .addComponent(lbCantidad1)
                            .addGap(52, 52, 52)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblonoff1))
                            .addGap(10, 10, 10)
                            .addComponent(Vendedor)
                            .addGap(44, 44, 44)
                            .addComponent(btPlay, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(40, 40, 40)
                            .addComponent(lblonoff2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(230, 230, 230)
                            .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(70, 70, 70)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 390, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(110, 110, 110)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(340, 340, 340)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(310, 310, 310)
                            .addComponent(lbConsumidor2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(350, 350, 350)
                            .addComponent(lbCantidad2))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(380, 380, 380)
                            .addComponent(lbConteo2))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(330, 330, 330)
                            .addComponent(btPausa, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(150, 150, 150)
                            .addComponent(lbConteo1))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(280, 280, 280)
                            .addComponent(BarCarga, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(110, 110, 110)
                            .addComponent(lblimage, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                            .addGap(10, 10, 10)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 490, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btPlayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btPlayActionPerformed
        venta.continuarCarga();
        venta.iniciarCarga();
    }//GEN-LAST:event_btPlayActionPerformed

    private void btPausaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btPausaActionPerformed
        venta.pausarCarga();
    }//GEN-LAST:event_btPausaActionPerformed

    // para girar la imagen
    private ImageIcon rotarImagen(ImageIcon icono, double grados) {
    int w = icono.getIconWidth();
    int h = icono.getIconHeight();

    BufferedImage imagen = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
    Graphics2D g2d = imagen.createGraphics();

    // Rotamos alrededor del centro
    g2d.rotate(Math.toRadians(grados), w / 2, h / 2);
    g2d.drawImage(icono.getImage(), 0, 0, null);
    g2d.dispose();

    return new ImageIcon(imagen);
}

    // Para girar la imagen
    private void iniciarGiroContinuo() {
    new Thread(() -> {
        double angulo = 0;
        ImageIcon iconoOriginal = new ImageIcon("C:\\Users\\jorge\\Downloads\\cementoOri2.png");
        
        while (true) {  // loop infinito para girar
            ImageIcon iconoRotado = rotarImagen(iconoOriginal, angulo);
            SwingUtilities.invokeLater(() -> lblimage.setIcon(iconoRotado));
            
            angulo += 5;  // incrementa grados por vuelta
            if (angulo >= 360) angulo = 0;  // reinicia después de una vuelta completa
            
            try {
                Thread.sleep(50); // pausa entre frames, ajusta velocidad
            } catch (InterruptedException e) {
                e.printStackTrace();
                break;
            }
        }
    }).start();
}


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
            java.util.logging.Logger.getLogger(vista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(vista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(vista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(vista.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new vista().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public static javax.swing.JProgressBar BarCarga;
    private javax.swing.JLabel Vendedor;
    private javax.swing.JButton btPausa;
    private javax.swing.JButton btPlay;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    public static javax.swing.JLabel lbCantidad1;
    public static javax.swing.JLabel lbCantidad2;
    public static javax.swing.JLabel lbConsumidor1;
    public static javax.swing.JLabel lbConsumidor2;
    public static javax.swing.JLabel lbConteo1;
    public static javax.swing.JLabel lbConteo2;
    private javax.swing.JLabel lblimage;
    public static javax.swing.JLabel lblonoff1;
    public static javax.swing.JLabel lblonoff2;
    // End of variables declaration//GEN-END:variables

 
}

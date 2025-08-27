/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ventacemento1;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.swing.*;
import java.util.Random;

/**
 *
 * @author jorge
 */
public class VentaCemento1 {

        
   private vista gui;
    private volatile boolean pausado = false;
    private Thread hiloCarga;

    private int totalConsumidores = 10;

    // Quién está siendo atendido ahora (para cortar el bucle al final)
    private int consumidorActual = 1;

    // Números de consumidor asignados a cada slot (1 = arriba/impares, 2 = abajo/pares)
    private int consumidorSlot1 = 1; // impar
    private int consumidorSlot2 = 2; // par

    // Pedidos y progreso por slot
    private int cementosEntregados1 = 0;
    private int cementosEntregados2 = 0;

    private int cantidadPedido1 = 0;
    private int cantidadPedido2 = 0;

    private final Random rand = new Random();

    public VentaCemento1(vista gui) {
        this.gui = gui;
        gui.BarCarga.setStringPainted(true);
        iniciarSlotsIniciales();
    }

    private void iniciarSlotsIniciales() {
        // Slot 1 → consumidor 1
        consumidorSlot1 = 1;
        cantidadPedido1 = 2 + rand.nextInt(7);
        cementosEntregados1 = 0;
        actualizarSlot1();

        // Slot 2 → consumidor 2 (en espera si existe)
        if (2 <= totalConsumidores) {
            consumidorSlot2 = 2;
            cantidadPedido2 = 2 + rand.nextInt(7);
            cementosEntregados2 = 0;
            actualizarSlot2();
        }
    }

    private void actualizarSlot1() {
        gui.lbConsumidor1.setText("Consumidor: " + consumidorSlot1);
        gui.lbCantidad1.setText("Cantidad: " + cantidadPedido1);
        gui.lbConteo1.setText(cementosEntregados1 + "/" + cantidadPedido1);
    }

    private void actualizarSlot2() {
        gui.lbConsumidor2.setText("Consumidor: " + consumidorSlot2);
        gui.lbCantidad2.setText("Cantidad: " + cantidadPedido2);
        gui.lbConteo2.setText(cementosEntregados2 + "/" + cantidadPedido2);
    }

    public void iniciarCarga() {
        if (hiloCarga != null && hiloCarga.isAlive()) {
            pausado = false;
            return;
        }

        // Estado inicial: atiendo slot 1 (impar), slot 2 en espera
        JOptionPane.showMessageDialog(gui, "Turno de consumidor " + consumidorSlot1 +
                ": pidió " + cantidadPedido1 + " cementos.");
        setEstado(gui.lblonoff1, true);   // Verde con texto ON
        setEstado(gui.lblonoff2, false);  // Rojo con texto OFF


        if (consumidorSlot2 <= totalConsumidores) {
            JOptionPane.showMessageDialog(gui, "Consumidor " + consumidorSlot2 + " en espera.");
        }

        consumidorActual = consumidorSlot1;

        hiloCarga = new Thread(() -> {
            while (consumidorActual <= totalConsumidores) {
                try {
                    while (pausado) Thread.sleep(100);

                    // Llenado de barra (2s)
                    for (int i = 0; i <= 100; i++) {
                        while (pausado) Thread.sleep(100);
                        final int progreso = i;
                        SwingUtilities.invokeLater(() -> gui.BarCarga.setValue(progreso));
                        Thread.sleep(20);
                    }

                    // Entrega según quién esté ON
                    if ("ON".equals(gui.lblonoff1.getText()) && cementosEntregados1 < cantidadPedido1) {
                        cementosEntregados1++;
                        SwingUtilities.invokeLater(this::actualizarSlot1);
                        if (cementosEntregados1 >= cantidadPedido1) {
                            avanzarConsumidor(1);
                        }
                    } else if ("ON".equals(gui.lblonoff2.getText()) && cementosEntregados2 < cantidadPedido2) {
                        cementosEntregados2++;
                        SwingUtilities.invokeLater(this::actualizarSlot2);
                        if (cementosEntregados2 >= cantidadPedido2) {
                            avanzarConsumidor(2);
                        }
                    }

                    SwingUtilities.invokeLater(() -> gui.BarCarga.setValue(0));

                } catch (InterruptedException e) {
                    e.printStackTrace();
                    break;
                }
            }
        });

        hiloCarga.start();
    }

    private void avanzarConsumidor(int slotTerminado) {
        if (slotTerminado == 1) {
            // Terminó el impar (slot 1)
            JOptionPane.showMessageDialog(gui, "Consumidor " + consumidorSlot1 + " finalizado.");

            // Pasa a turno el par (slot 2) con su pedido ya asignado
            if (consumidorSlot2 <= totalConsumidores) {
                setEstado(gui.lblonoff1, false);  // Rojo con texto OFF
                setEstado(gui.lblonoff2, true);   // Verde con texto ON


                consumidorActual = consumidorSlot2;

                JOptionPane.showMessageDialog(gui, "Turno de consumidor " + consumidorSlot2 +
                        ": pidió " + cantidadPedido2 + " cementos.");

                // Preparar siguiente impar en espera (slot 1)
                int siguienteImpar = consumidorSlot2 + 1;
                if (siguienteImpar <= totalConsumidores) {
                    consumidorSlot1 = siguienteImpar;
                    cantidadPedido1 = 2 + rand.nextInt(7);
                    cementosEntregados1 = 0;
                    SwingUtilities.invokeLater(this::actualizarSlot1);
                    JOptionPane.showMessageDialog(gui, "Consumidor " + consumidorSlot1 + " en espera.");
                } else {
                    gui.lblonoff1.setText("OFF");
                }
            } else {
                // Ya no hay pares: terminamos
                gui.lblonoff1.setText("OFF");
                consumidorActual = totalConsumidores + 1;
            }

        } else if (slotTerminado == 2) {
            // Terminó el par (slot 2)
            JOptionPane.showMessageDialog(gui, "Consumidor " + consumidorSlot2 + " finalizado.");

            // Pasa a turno el impar (slot 1) con su pedido ya asignado
            if (consumidorSlot1 <= totalConsumidores) {
               setEstado(gui.lblonoff1, true);   // Verde con texto ON
               setEstado(gui.lblonoff2, false);  // Rojo con texto OFF



                consumidorActual = consumidorSlot1;

                JOptionPane.showMessageDialog(gui, "Turno de consumidor " + consumidorSlot1 +
                        ": pidió " + cantidadPedido1 + " cementos.");

                // Preparar siguiente par en espera (slot 2)
                int siguientePar = consumidorSlot1 + 1;
                if (siguientePar <= totalConsumidores) {
                    consumidorSlot2 = siguientePar;
                    cantidadPedido2 = 2 + rand.nextInt(7);
                    cementosEntregados2 = 0;
                    SwingUtilities.invokeLater(this::actualizarSlot2);
                    JOptionPane.showMessageDialog(gui, "Consumidor " + consumidorSlot2 + " en espera.");
                } else {
                    gui.lblonoff2.setText("OFF");
                }
            } else {
                // Ya no hay impares: terminamos
                gui.lblonoff2.setText("OFF");
                consumidorActual = totalConsumidores + 1;
            }
        }
    }

    public void pausarCarga() { pausado = true; }

    public void continuarCarga() { pausado = false; }
    private void setEstado(JLabel lbl, boolean on) 
    
    {
    if (on) {
        lbl.setText("ON");
        lbl.setOpaque(true);
        lbl.setBackground(Color.GREEN);
        lbl.setForeground(Color.WHITE);
    } else {
        lbl.setText("OFF");
        lbl.setOpaque(true);
        lbl.setBackground(Color.RED);
        lbl.setForeground(Color.WHITE);
    }
}
    

}


    
   


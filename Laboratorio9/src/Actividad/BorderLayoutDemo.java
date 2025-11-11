/*************************************************************************************************
ARCHIVO : BorderLayoutDemo.java
FECHA : 11/11/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Actividad;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class BorderLayoutDemo extends JFrame implements ActionListener {

    public BorderLayoutDemo() {
        super("BorderLayout - Fernando, Jeff");

        Container contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout(10, 10));

        JButton btnNorte = new JButton("NORTE (NORTH)");
        btnNorte.addActionListener(this);
        contenedor.add(btnNorte, BorderLayout.NORTH);

        JButton btnSur = new JButton("SUR (SOUTH)");
        btnSur.addActionListener(this);
        contenedor.add(btnSur, BorderLayout.SOUTH);
        
        JButton btnEste = new JButton("ESTE (EAST)");
        btnEste.addActionListener(this);
        contenedor.add(btnEste, BorderLayout.EAST);

        JButton btnOeste = new JButton("OESTE (WEST)");
        btnOeste.addActionListener(this);
        contenedor.add(btnOeste, BorderLayout.WEST);

        JButton btnCentro = new JButton("CENTRO (CENTER)");
        btnCentro.addActionListener(this);
        contenedor.add(btnCentro, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String textoDelBoton = e.getActionCommand();
        
        if (textoDelBoton.equals("CENTRO (CENTER)")) {
            JOptionPane.showMessageDialog(this, 
                                          "Presionaste la región CENTRAL", 
                                          "Evento de BorderLayout", 
                                          JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, 
                                          "Se presionó la región: " + textoDelBoton, 
                                          "Evento de BorderLayout", 
                                          JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        BorderLayoutDemo ventana = new BorderLayoutDemo();
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(450, 300);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}
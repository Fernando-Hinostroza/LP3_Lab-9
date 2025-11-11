/*************************************************************************************************
ARCHIVO : FlowLayoutDemo.java
FECHA : 11/11/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Actividad;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.FlowLayout;
import java.awt.Container;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FlowLayoutDemo extends JFrame implements ActionListener {

    public FlowLayoutDemo() {
        super("FlowLayout - Fernando, Jeff");

        Container contenedor = getContentPane();
        contenedor.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        JButton btn1 = new JButton("Botón 1");
        btn1.addActionListener(this);
        contenedor.add(btn1);

        JButton btn2 = new JButton("Botón 2");
        btn2.addActionListener(this);
        contenedor.add(btn2);

        JButton btn3 = new JButton("Componente 3");
        btn3.addActionListener(this);
        contenedor.add(btn3);

        JButton btn4 = new JButton("Botón Largo 4");
        btn4.addActionListener(this);
        contenedor.add(btn4);

        JButton btn5 = new JButton("5");
        btn5.addActionListener(this);
        contenedor.add(btn5);
        
        JButton btn6 = new JButton("Botón 6");
        btn6.addActionListener(this);
        contenedor.add(btn6);

        JButton btn7 = new JButton("Siete");
        btn7.addActionListener(this);
        contenedor.add(btn7);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String textoDelBoton = e.getActionCommand();
        
        JOptionPane.showMessageDialog(this, 
                                      "Se presionó: " + textoDelBoton, 
                                      "Evento de FlowLayout", 
                                      JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        FlowLayoutDemo ventana = new FlowLayoutDemo();
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(350, 200);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}
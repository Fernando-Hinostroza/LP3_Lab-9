/*************************************************************************************************
ARCHIVO : GridLayoutDemo.java
FECHA : 11/11/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Actividad;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.GridLayout;
import java.awt.Container;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GridLayoutDemo extends JFrame implements ActionListener {

    public GridLayoutDemo() {
        super("GridLayout - Fernando, Jeff");

        Container contenedor = getContentPane();
        contenedor.setLayout(new GridLayout(3, 2, 10, 10));

        JButton btn00 = new JButton("Botón (0, 0)");
        btn00.addActionListener(this);
        contenedor.add(btn00);

        JButton btn01 = new JButton("Botón (0, 1)");
        btn01.addActionListener(this);
        contenedor.add(btn01);
        
        JButton btn10 = new JButton("Botón (1, 0)");
        btn10.addActionListener(this);
        contenedor.add(btn10);

        JButton btn11 = new JButton("Botón (1, 1)");
        btn11.addActionListener(this);
        contenedor.add(btn11);

        JButton btn20 = new JButton("Botón (2, 0)");
        btn20.addActionListener(this);
        contenedor.add(btn20);
        
        JButton btn21 = new JButton("Botón (2, 1)");
        btn21.addActionListener(this);
        contenedor.add(btn21);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String textoDelBoton = e.getActionCommand();
        
        JOptionPane.showMessageDialog(this, 
                                      "Clic en la celda: " + textoDelBoton, 
                                      "Evento de GridLayout", 
                                      JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        GridLayoutDemo ventana = new GridLayoutDemo();
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(400, 300);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}
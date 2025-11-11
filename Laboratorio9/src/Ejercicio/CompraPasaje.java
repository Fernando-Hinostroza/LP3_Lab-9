/*************************************************************************************************
ARCHIVO : CompraPasaje.java
FECHA : 11/11/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Ejercicio;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CompraPasaje extends JFrame {

    private JTextField tfNombre, tfDocumento, tfFecha;
    private JCheckBox cbAudifonos, cbManta, cbRevistas;
    private JRadioButton rbEconomico, rbStandard, rbVIP;
    private JComboBox<String> cbOrigen, cbDestino;
    private JButton btnResumen;

    public CompraPasaje() {

        super("Compra de Pasajes");

        setLayout(new GridLayout(8, 2, 5, 5));

        add(new JLabel("Nombre:"));
        tfNombre = new JTextField();
        add(tfNombre);

        add(new JLabel("Documento:"));
        tfDocumento = new JTextField();
        add(tfDocumento);

        add(new JLabel("Fecha de viaje (dd/mm/aaaa):"));
        tfFecha = new JTextField();
        add(tfFecha);

        add(new JLabel("Origen:"));
        cbOrigen = new JComboBox<>(new String[]{"Arequipa", "Lima", "Cusco"});
        add(cbOrigen);

        add(new JLabel("Destino:"));
        cbDestino = new JComboBox<>(new String[]{"Arequipa", "Lima", "Cusco"});
        add(cbDestino);

        add(new JLabel("Calidad de servicio:"));
        JPanel panelServicio = new JPanel();
        rbEconomico = new JRadioButton("Económico");
        rbStandard = new JRadioButton("Standard");
        rbVIP = new JRadioButton("VIP");
        ButtonGroup grupoServicio = new ButtonGroup();
        grupoServicio.add(rbEconomico);
        grupoServicio.add(rbStandard);
        grupoServicio.add(rbVIP);
        panelServicio.add(rbEconomico);
        panelServicio.add(rbStandard);
        panelServicio.add(rbVIP);
        add(panelServicio);

        add(new JLabel("Servicios opcionales:"));
        JPanel panelOpcionales = new JPanel();
        cbAudifonos = new JCheckBox("Audífonos");
        cbManta = new JCheckBox("Manta");
        cbRevistas = new JCheckBox("Revistas");
        panelOpcionales.add(cbAudifonos);
        panelOpcionales.add(cbManta);
        panelOpcionales.add(cbRevistas);
        add(panelOpcionales);

        btnResumen = new JButton("Mostrar Resumen");
        add(btnResumen);

        add(new JLabel(""));

        btnResumen.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarResumen();
            }
        });
    }

    private void mostrarResumen() {
        String nombre = tfNombre.getText();
        String documento = tfDocumento.getText();
        String fecha = tfFecha.getText();
        String origen = (String) cbOrigen.getSelectedItem();
        String destino = (String) cbDestino.getSelectedItem();

        String servicio = rbEconomico.isSelected() ? "Económico" :
                          rbStandard.isSelected() ? "Standard" :
                          rbVIP.isSelected() ? "VIP" : "No seleccionado";

        String opcionales = "";
        if(cbAudifonos.isSelected()) opcionales += "Audífonos ";
        if(cbManta.isSelected()) opcionales += "Manta ";
        if(cbRevistas.isSelected()) opcionales += "Revistas ";
        if(opcionales.isEmpty()) opcionales = "Ninguno";

        String mensaje = "Resumen del Pasaje:\n\n" +
                         "Nombre: " + nombre + "\n" +
                         "Documento: " + documento + "\n" +
                         "Fecha: " + fecha + "\n" +
                         "Origen: " + origen + "\n" +
                         "Destino: " + destino + "\n" +
                         "Servicio: " + servicio + "\n" +
                         "Opcionales: " + opcionales;

        JOptionPane.showMessageDialog(this, mensaje, "Resumen", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        CompraPasaje ventana = new CompraPasaje();
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(500, 400);
        ventana.setVisible(true);
    }
}
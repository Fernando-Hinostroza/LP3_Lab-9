/*************************************************************************************************
ARCHIVO : Main.java
FECHA : 11/11/2025
DESCRIPCIÓN : 
*************************************************************************************************/
package Actividad;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        System.out.println("=== DEMOSTRACIÓN DE LAYOUTS ===");
        System.out.println("1. FlowLayout");
        System.out.println("2. BorderLayout");
        System.out.println("3. GridLayout");
        System.out.print("Elige una opción (1-3): ");
        opcion = scanner.nextInt();
        scanner.close();

        switch (opcion) {
            case 1:
                System.out.println("Mostrando FlowLayout");
                FlowLayoutDemo flow = new FlowLayoutDemo();
                flow.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
                flow.setSize(350, 200);
                flow.setLocationRelativeTo(null);
                flow.setVisible(true);
                break;

            case 2:
                System.out.println("Mostrando BorderLayout");
                BorderLayoutDemo border = new BorderLayoutDemo();
                border.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
                border.setSize(450, 300);
                border.setLocationRelativeTo(null);
                border.setVisible(true);
                break;

            case 3:
                System.out.println("Mostrando GridLayout");
                GridLayoutDemo grid = new GridLayoutDemo();
                grid.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
                grid.setSize(400, 300);
                grid.setLocationRelativeTo(null);
                grid.setVisible(true);
                break;

            default:
                System.out.println("Opción inválida. Saliendo...");
                System.exit(0);
        }
    }
}

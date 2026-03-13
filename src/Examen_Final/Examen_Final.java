package Examen_Final;

import java.util.Scanner;

public class Examen_Final {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        
        String nombre;
        // Agregamos compra4 a las variables
        double compra1, compra2, compra3, compra4, tc, pc;
        
        System.out.print("Ingrese el nombre del cliente: ");
        nombre = leer.nextLine();
        
        System.out.print("Ingrese la compra 1: ");
        compra1 = leer.nextDouble();
        
        System.out.print("Ingrese la compra 2: ");
        compra2 = leer.nextDouble();
        
        System.out.print("Ingrese la compra 3: ");
        compra3 = leer.nextDouble();

        // --- ESTA ES LA MODIFICACIÓN ---
        System.out.print("Ingrese la compra 4 (Nueva): ");
        compra4 = leer.nextDouble();
        
        tc = compra1 + compra2 + compra3 + compra4; // Sumamos la cuarta compra
        pc = tc / 4; // Dividimos entre 4 para el nuevo promedio
        // -------------------------------
        
        System.out.println("\n--- Resultados Actualizados ---");
        System.out.println("Cliente: " + nombre);
        System.out.println("Total (tc): " + tc);
        System.out.println("Promedio (pc): " + pc);
    }
}
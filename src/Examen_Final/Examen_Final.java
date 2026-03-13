package Examen_Final; // Esto debe ser la primera línea

import java.util.Scanner; // El import va aquí, FUERA de la clase

public class Examen_Final { // Solo una clase pública con el nombre del archivo

    public static void main(String[] args) {
        // Todo tu código debe ir dentro de estas llaves del main
        Scanner leer = new Scanner(System.in);
        
        String nombre;
        double compra1, compra2, compra3, tc, pc;
        
        System.out.print("Ingrese el nombre del cliente: ");
        nombre = leer.nextLine();
        
        System.out.print("Ingrese la compra 1: ");
        compra1 = leer.nextDouble();
        
        System.out.print("Ingrese la compra 2: ");
        compra2 = leer.nextDouble();
        
        System.out.print("Ingrese la compra 3: ");
        compra3 = leer.nextDouble();
        
        tc = compra1 + compra2 + compra3;
        pc = tc / 3;
        
        System.out.println("\n--- Resultados ---");
        System.out.println("Cliente: " + nombre);
        System.out.println("Total (tc): " + tc);
        System.out.println("Promedio (pc): " + pc);
    } // Cierre del main
} // Cierre de la clase

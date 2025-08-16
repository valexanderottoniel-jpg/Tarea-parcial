/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.parcial;

import java.util.Scanner;

/**
 *
 * @author valex
 */
public class NewMain {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        try ( // TODO code application logic here
                Scanner scanner = new Scanner(System.in)) {
            System.out.println("Estación de Gasolina XYZ");
            System.out.println("------------------------");
            System.out.println("Clave | Tipo    | Precio/Litro");
            System.out.println("A     | Magna   | $7.00");
            System.out.println("B     | Premium | $7.50");
            System.out.println("C     | Diesel  | $5.00");
            System.out.println("------------------------");
            
            // Pedir datos al cliente
            System.out.print("Ingrese la clave del combustible (A/B/C): ");
            char clave = scanner.next().toUpperCase().charAt(0);
            
            System.out.print("Ingrese los litros consumidos: ");
            double litros = scanner.nextDouble();
            
            // Calcular importe
            double importe = calcularImporte(clave, litros);
            
            if (importe == -1) {
                System.out.println("Clave de combustible no válida");
            } else {
                System.out.printf("El importe a pagar es: $%.2f%n", importe);
            }
        }
    }
    
    public static double calcularImporte(char clave, double litros) {
        double precioPorLitro = 0;
        
        switch (clave) {
            case 'A' -> precioPorLitro = 7.00;
            case 'B' -> precioPorLitro = 7.50;
            case 'C' -> precioPorLitro = 5.00;
            default -> {
                return -1; // Clave no válida
            }
        }
        
        return litros * precioPorLitro;
    }
}
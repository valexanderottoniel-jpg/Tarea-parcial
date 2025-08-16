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
public class TareaParcial {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner scanner = new Scanner(System.in);
        double[] sueldos = new double[15];
        
        // Solicitar los 15 sueldos
        for (int i = 0; i < 15; i++) {
            System.out.print("Ingrese el sueldo #" + (i + 1) + ": ");
            sueldos[i] = scanner.nextDouble();
        }
        
        // Analizar cada sueldo
        for (int i = 0; i < 15; i++) {
            System.out.print("Sueldo #" + (i + 1) + ": $" + sueldos[i] + " - ");
            
            if (sueldos[i] > 7000) {
                System.out.println("Excelente sueldo");
            } else if (sueldos[i] >= 4000 && sueldos[i] <= 7000) {
                System.out.println("Sueldo Bueno");
            } else {
                System.out.println("Necesita un aumento");
            }
        }
        
        scanner.close();
    }
}
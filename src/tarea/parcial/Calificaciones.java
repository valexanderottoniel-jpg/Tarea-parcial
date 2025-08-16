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
public class Calificaciones {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
     Scanner scanner = new Scanner(System.in);
        double[] notas = new double[15];
        
      
        int cont0a40 = 0, cont41a70 = 0, cont71a100 = 0;
        double suma0a40 = 0, suma41a70 = 0, suma71a100 = 0;
        double sumaTotal = 0;
        
        System.out.println("INGRESO DE CALIFICACIONES (15 notas)");
        System.out.println("-----------------------------------");
        
    
        for (int i = 0; i < 15; i++) {
            System.out.print("Ingrese la nota #" + (i + 1) + " (0-100): ");
            notas[i] = scanner.nextDouble();
            
        
            while (notas[i] < 0 || notas[i] > 100) {
                System.out.println("Nota inválida. Debe estar entre 0 y 100.");
                System.out.print("Ingrese la nota #" + (i + 1) + " nuevamente: ");
                notas[i] = scanner.nextDouble();
            }
            
          
            if (notas[i] >= 0 && notas[i] <= 40) {
                cont0a40++;
                suma0a40 += notas[i];
            } else if (notas[i] >= 41 && notas[i] <= 70) {
                cont41a70++;
                suma41a70 += notas[i];
            } else {
                cont71a100++;
                suma71a100 += notas[i];
            }
            
            sumaTotal += notas[i];
        }
        
        
        double promedio71a100 = cont71a100 > 0 ? suma71a100 / cont71a100 : 0;
        double promedioTotal = sumaTotal / 15;
        

        System.out.println("\nRESULTADOS DEL ANÁLISIS");
        System.out.println("-----------------------");
        System.out.println("a. Notas entre 0-40: " + cont0a40);
        System.out.println("b. Notas entre 41-70: " + cont41a70);
        System.out.println("c. Notas entre 71-100: " + cont71a100);
        System.out.println("d. Suma notas 0-40: " + suma0a40);
        System.out.println("e. Suma notas 41-70: " + suma41a70);
        System.out.println("f. Suma notas 71-100: " + suma71a100);
        System.out.println("g. Total notas ingresadas: 15");
        System.out.println("h. Suma total de notas: " + sumaTotal);
        System.out.printf("i. Promedio notas 71-100: %.2f%n", promedio71a100);
        System.out.printf("j. Promedio total: %.2f%n", promedioTotal);
        
        scanner.close();
    }
}
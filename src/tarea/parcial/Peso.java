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
public class Peso {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner scanner = new Scanner(System.in);
        
        System.out.println("CALCULADORA DE IMC");
        System.out.println("------------------");
        
        
        System.out.print("Ingrese su peso en kilogramos: ");
        double peso = scanner.nextDouble();
        
        System.out.print("Ingrese su altura en metros: ");
        double altura = scanner.nextDouble();
        
        
        double imc = calcularIMC(peso, altura);
        
       
        String diagnostico = determinarDiagnostico(imc);
        
        
        System.out.printf("\nSu IMC es: %.2f%n", imc);
        System.out.println("Diagnóstico: " + diagnostico);
        
        scanner.close();
    }
    
    public static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }
    
    public static String determinarDiagnostico(double imc) {
        if (imc < 16) {
            return "Criterio de ingreso en hospital";
        } else if (imc >= 16 && imc < 17) {
            return "Infrapeso";
        } else if (imc >= 17 && imc < 18) {
            return "Bajo peso";
        } else if (imc >= 18 && imc < 25) {
            return "Peso normal (saludable)";
        } else if (imc >= 25 && imc < 30) {
            return "Sobrepeso (obesidad de grado I)";
        } else if (imc >= 30 && imc < 35) {
            return "Sobrepeso crónico (obesidad de grado II)";
        } else if (imc >= 35 && imc < 40) {
            return "Obesidad premórbida (obesidad de grado III)";
        } else {
            return "Obesidad mórbida (obesidad de grado IV)";
        }
    }
}

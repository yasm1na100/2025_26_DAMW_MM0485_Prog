/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio;

import java.util.Scanner;

/**
 *
 * @author yhm8501
 */
public class EJ6 {
    public static void main(String[] args) {
        // Crear variable
        double Fahrenheit,Celsius;
        Scanner entrada = new Scanner (System.in);
        // Inicio del programa
        System.out.print("introduece la temperatura en grados Fahrenheit: ");
        Fahrenheit = entrada.nextDouble();
        //calculo
        Celsius = (Fahrenheit-32)/1.8;
        // Final programa
        System.out.printf("Los grados Fahrenheit % 2.fºF en Celcius es %.2fºc\n",Fahrenheit,Celsius);
               
    }
    
}

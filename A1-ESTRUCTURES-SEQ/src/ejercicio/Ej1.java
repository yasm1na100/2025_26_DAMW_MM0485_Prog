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
public class Ej1 {
    public static void main(String[] args) {
        //declararem les variables 
        String nom = new String ();
        Scanner entrada = new Scanner(System.in);
        // funcionament del main
        System.out.print("Introdueix el teu nom: ");
        nom=entrada.nextLine();
        //sortida del programa
        System.out.print("Hola "+nom);
        
    }
}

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
public class EJ10 {
    public static void main(String[] args) {
        double num;
         Scanner entrada = new Scanner (System.in);
        System.out.print("Introdueix un numero: ");
        num=entrada.nextDouble ();
        if(num==0){
            System.out.printf("El numero %.1f es 0\n");
            
        }
        else if (num<0){
            System.out.printf("El numero %.1f es negatiu\n");
        }
        else{
            System.out.printf("El numero %.1f es positiu\n");
        }
    }
    
}

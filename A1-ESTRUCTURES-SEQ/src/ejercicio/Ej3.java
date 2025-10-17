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
public class Ej3 {
    public static void main(String[] args) {
         //declararem les variables
        double num2,suma,resta,multiplicacio,divisio;
        Scanner scan=new Scanner (System.in);
        //funcionament del main 
        System.out.print("Introduce num1: ");
        double num1 = scan.nextDouble();
        System.out.print("introdueix num2: ");
        double num2=scan.nextDouble();
        suma= num1 + num2;
        resta= num1 - num2;
        multiplicacio= num1 * num2;
        divisio= num1 / num2;
        System.out.printf("%.2f +%.2f = %.2f/n",num1,num2,suma);
        System.out.printf("%.2f -%.2f = %.2f/n",num1,num2,resta);
        System.out.printf("%.2f *%.2f = %.2f/n",num1,num2,multiplicacio);
        System.out.printf("%.2f /%.2f = %.2f/n",num1,num2,divisio);
        
        
        
    }
}

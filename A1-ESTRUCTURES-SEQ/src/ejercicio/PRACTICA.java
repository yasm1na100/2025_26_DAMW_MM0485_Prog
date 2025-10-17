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
public class PRACTICA {
    public static void main(String[] args) {
        // definir variable
        double entrada_MB; // unitat en MB
        double salida_KB; //  unitat en KB
        Scanner Scan= new Scanner(System.in);
        System.out.println("introduce unitat en MB");
        entrada_MB=Scan.nextDouble();
        // 1 MB = 1024 KB
        salida_KB = 1024*entrada_MB;
        System.out.print("Tens ");
        System.out.print(salida_KB);
        System.out.println(" KB");
        System.out.printf("Tens %.2f KB.",salida_KB);
        // System.out.println(entrada);
    }
}

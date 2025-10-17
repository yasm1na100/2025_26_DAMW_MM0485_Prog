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
public class Ej13 {
    public static void main(String[] args) {
        double nota;
        Scanner in =new Scanner (System.in);
        System.out.print("Introdueix la nota: ")
        nota= entrada.nextDouble();
        if(nota>=0 && nota<=10){
            if(nota<3){
                System.out.println("Molt deficent");                
            }else if(nota<5){
                System.out.println("insuficient");
            }else if (nota<6){
                System.out.println("suficient");
            }else if (nota<7){
                System.out.println("Be");
            }else if (nota<9){
                System.out.println("Notable");
            }else {
                System.out.println("Excelent");
            }
        }   else {
            System.out.println("Nota incorrecta");
        } 
            
                 
                        }
  
            }
        }
       
        
        
       
    }
}

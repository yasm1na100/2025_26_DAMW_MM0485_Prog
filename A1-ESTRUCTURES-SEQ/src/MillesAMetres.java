
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author yhm8501
 */
public class MillesAMetres {
    public static void main(String[] args) {
        final double MILLES_A_METRES= 1852; //factor conversió constant
        Scanner lector = new Scanner(System.in);
        //Llegir distancia en milles
        System.out.print("Entra la distància en milles: ");
        double distanciaEnMilles = lector.nextDouble();
        //calcular conversió demilles a metres
        double distanciaEnMetres = distanciaEnMilles * MILLES_A_METRES;
        //imprimir resultat a l'usuari
        System.out.println(distanciaEnMilles + " milles equivalen a " 
                + distanciaEnMetres + " metres");
    }
}

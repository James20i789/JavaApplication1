/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package unit3;

import java.util.Scanner;

/**
 *
 * @author REDES-PC3
 */
public class ejer103 {

   static Scanner sc = new Scanner (System.in);
   static double notas[] = new double[5];
   static double suma=0;
   static double promedio;
    public static void main(String[] args) {
        
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Ingrese nota:");
            notas[i] = Double.parseDouble(sc.nextLine());
            
        }
        for (int i = 0; i < notas.length; i++) {
        suma+=notas[i]; 
            promedio = suma/notas.length;
        }
        System.out.println("\nSumaTotal:"+suma);
    }
    
}

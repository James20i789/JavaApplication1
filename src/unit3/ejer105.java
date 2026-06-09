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
public class ejer105 {
    static Scanner sc = new Scanner(System.in);
    static double notas[] = new double[10];
    public static void main(String[] args) {
        for (int i = 0; i < notas.length; i++) {
            System.out.println("notas:");
            notas[i]= Double.parseDouble(sc.nextLine());
        }
        for (int i = 0; i < notas.length; i++) {
            System.out.println("\nlista");
            System.out.println(notas[i]);
        }
        double mayor = notas[0];
        for (int i = 0; i < 10; i++) {
            if (notas[i] > mayor) {
                mayor = notas[i];
            }
   
        }
        System.out.println("Mayor"+mayor);
    }
    
}

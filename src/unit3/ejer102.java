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
public class ejer102 {

    static Scanner sc = new Scanner (System.in);
    static String estudiantes[] = new String [5];
    public static void main(String[] args) {
       
        for (int i = 0; i < 5; i++) {
            System.out.println("Nombre");
            estudiantes[i] = sc.nextLine();
            
        }
        System.out.println("\nLista");
        for (int i = 0; i < 5; i++) {
            System.out.println(estudiantes[i]);
            
        }
    }
    
}

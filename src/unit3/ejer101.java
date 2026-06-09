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
public class ejer101 {

    static Scanner sc = new Scanner (System.in);
    static String estudiantes[] = new String [5];
    public static void main(String[] args) {
       
        System.out.println("Ingrese nombre 1");
        estudiantes[0] = sc.nextLine();
        
        System.out.println("Ingrese nombre 1");
        estudiantes[1] = sc.nextLine();
        
        System.out.println("Ingrese nombre 1");
        estudiantes[2] = sc.nextLine();
        
        System.out.println("Ingrese nombre 1");
        estudiantes[3] = sc.nextLine();
        
        System.out.println("Ingrese nombre 1");
        estudiantes[4] = sc.nextLine();
        
        System.out.println(estudiantes[0]);
        System.out.println(estudiantes[1]);
        System.out.println(estudiantes[2]);
        System.out.println(estudiantes[3]);
        System.out.println(estudiantes[4]);
    }
    
}

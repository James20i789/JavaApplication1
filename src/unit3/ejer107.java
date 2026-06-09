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
public class ejer107 {
    static Scanner sc = new Scanner(System.in);
    static int size = 5;
    static int code[] = new int[size];
    static String name[] = new String[size];
    static double nota[]= new double [size];
    public static void main(String[] args) {
        for (int i = 0; i < size; i++) {
            System.out.println("ingrese datos");
            code[i]=Integer.parseInt(sc.nextLine());
            name[i] =sc.nextLine();
            nota[i]=Double.parseDouble(sc.nextLine());
            
            System.out.println("***Data final***");
            System.out.println(code[i]);
            System.out.println(name[i]);
            System.out.println(nota[i]);
        }
    }
    
}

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
public class ejer108 {
static Scanner sc = new Scanner(System.in);
static String nombres[] = new String[5];
    public static void main(String[] args) {
        for (int i = 0; i < nombres.length; i++) {
            System.out.println("Ingrese nombre:");
            nombres[i] = sc.nextLine();
        }
       //buscar
       boolean e = false;
        System.out.println("buscar por nombre:");
       String buscar = sc.nextLine();
        for (int i = 0; i < nombres.length; i++) {
            if (nombres[i].equalsIgnoreCase(buscar)) {
                e = true;
                System.out.println("Nombre encontrado:"+nombres [i]);
                break;
            }
            
        }
        if (!e) {
            System.out.println("no existe");
        }
    }
    
}

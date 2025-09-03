/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva1_9_captura;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class EVA1_9_CAPTURA {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String nombre;
        int edad;
        double promedio;
        System.out.println("Introduce el nombre completo:");
        Scanner Input = new Scanner (System.in);
        nombre = Input.nextLine();
        System.out.println("El nombre capturado es:");
        System.out.println(nombre);
        System.out.println("Introduce la edad:");
        Input.nextInt();
        System.out.println("Captura el promedio:");
        Input.nextDouble();
        

     
    }
    
}

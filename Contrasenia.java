/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.contrasenia;

/**
 *
 * @author usuario
 */
import java.util.Scanner;

public class Contrasenia {

    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);

        String contraseña;

        do {
            System.out.print("Ingrese la contraseña: ");
            contraseña = entrada.nextLine();
        } while (!contraseña.equals("java2026"));

        System.out.println("Acceso concedido.");

        entrada.close();
    }
}

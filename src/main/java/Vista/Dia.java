/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import java.util.Scanner;
/**
 *
 * @author Usuario
 */
public class Dia {
    private final Scanner scanner;
    
    public Dia() {
        scanner = new Scanner(System.in);
    }
    public int[] pedirFecha(String orden) {
        
        int[]fecha = new int[3];
        
        System.out.println("Ingresa la " + orden + " fecha:");
        System.out.print("Día (1-30): ");
        fecha[0] = scanner.nextInt();

        System.out.print("Mes (1-12): ");
        fecha[1] = scanner.nextInt();

        System.out.print("Año: ");
        fecha[2] = scanner.nextInt();

        return fecha;
    }
     public void mostrarDiferencia(int diferencia) {
        System.out.println("-------------------------");
        System.out.println("La diferencia de días es: " + diferencia);
        System.out.println("-------------------------");
    }

}   

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pc1_solucion;

import java.util.Scanner;

/**
 *
 * @author ASUS TUF GAMING
 */
public class PC1_ejercicio2 {
    public static void main(String[] args) {
        Scanner lector=new Scanner (System.in);
        
        double soles;
        double resultado;
        int opcion;
        
        System.out.print("Ingrese la cantidad en soles(PEN): ");
        soles=lector.nextDouble();
        
        System.out.println();
        System.out.println("SELECCIONE EL DESTINO DE LA MONEDA: ");
        System.out.println("1. Dolares americanos (USD)");
        System.out.println("2. Euros (EUr)");
        System.out.println("3. Libras esterlinas (GBP)");
        System.out.println("4. Pesos mixicanos (MXN)");
        System.out.print("Opcion elegida: ");
        opcion= lector.nextInt();
        
        switch (opcion){
            case 1:
                resultado=soles*0.27;
                System.out.printf("Resultado: %.2f soles equivalen a %.2f USD: %n",soles,resultado);
                break;
            case 2:
                resultado=soles*0.25;
                System.out.printf("Resultado: %.2f soles equivalen a %.2f EUR: %n",soles,resultado);
                break; 
            case 3:
                resultado=soles*0.21;
                System.out.printf("Resultado: %.2f soles equivalen a %.2f GBP: %n",soles,resultado);
                break;
            case 4:
                resultado=soles*4.50;
                System.out.printf("Resultado: %.2f soles equivalen a %.2f MXN: %n",soles,resultado);
                break;    
            default:
                System.out.println("Moneda no disponible");
                break;
        }
        
    }
    
}

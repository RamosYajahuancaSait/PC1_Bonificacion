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
public class PC1_ejercicio3 {
    public static void main(String[] args) {
        Scanner lector=new Scanner(System.in);
        
        double pension, promedio, porcentajeD, descuento, bono,montof;
        int pago;
        
        System.out.print("Ingrese la pension base: ");
        pension=lector.nextDouble();
        System.out.print("Ingrese el promedio: ");
        promedio =lector.nextDouble();
        System.out.print("Pagara al contado (1=si, 2=no): ");
        pago=lector.nextInt();
        
        if (promedio >= 18 && promedio<=20){
            porcentajeD=0.20;
        }else if(promedio >=15 && promedio<18){
            porcentajeD=0.10;
        }else if(promedio >=13 && promedio<15){
             porcentajeD=0.05;
        }else{    
            porcentajeD=0.00;
        }
        descuento=pension*porcentajeD;
        bono=(pago==1)?50.00:0.00;
        montof=pension-bono-descuento;
        
        
        System.out.println();
        System.out.println("\n---DESGLOSE DE MATRICULA---");
        System.out.printf("Pension base: S/ %.2f%n",pension);
        System.out.printf("Descuento por promeido(%.0f%%): S/ %.2f%n",porcentajeD * 100, descuento);
        System.out.printf("Bono al contado: S/ %.2f%n",bono);
        System.out.printf("MOnto final: S/ %.2f%n",montof);
    }
}

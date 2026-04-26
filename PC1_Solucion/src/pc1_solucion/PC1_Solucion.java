
package pc1_solucion;

import java.util.Scanner;

/**
 *
 * @author ASUS TUF GAMING
 */
public class PC1_Solucion {
     public static void main(String[] args) {
        Scanner lector=new Scanner(System.in);
        int horas, minutos, segundos;
        
         System.out.println("Ingrse la hora: ");
         horas=lector.nextInt();
         System.out.println("Ingree los minutos: ");
         minutos=lector.nextInt();
         System.out.println("Ingrese los segundos: ");
         segundos=lector.nextInt();
         
         if(horas<0 || horas>23 || minutos<0 || minutos>59 || segundos<0 || segundos>59){
             System.out.println("ERROR");
         }else{
             segundos++;
             if (segundos>59){
                 segundos=0;
                 minutos++;
                 
                 
             }
             if (minutos>59){
                 minutos=0;
                 horas++;
                 
                
             }
             if (horas>23){
                 horas=0;
             }
             
             System.out.printf("La hora en el siguiente segundo es: %02d:%02d:%02d%n",horas,minutos,segundos);
         }
         
    }
       
}

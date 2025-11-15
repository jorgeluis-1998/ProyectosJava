/*
 @nombre:Jorge Luis Aguas Gomez
 @fecha:16/11/2025
 @Descripcion: Archivo para calcular el factorial de 1 a 13
 */
package autonomouno;

import java.util.Scanner;


public class AutonomoUno {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    
        
          int factorial;
                
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("ingrese el numero factoial:");
                
        factorial = entrada.nextInt();
        System.out.println("/////////////////////");
                     
        int n=1;
                
        for (int i = 1; i <= factorial; i++) {
                   
            n=n*i;
            System.out.println(+ n);
        }
        
        System.out.println("el valor factorial de: "+ factorial + " es " + n);
    }}
        
       
    


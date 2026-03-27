/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.serienumero;

/**
 *
 * @author zarco
 */
import java.util.Random;
        
public class SerieNumero {

    public static void main(String[] args) {
                Random numAleatorios = new Random();
        int suma =0;
        int cantidad=500;
        
        for (int i=0;i<cantidad;i++){
            int numero = numAleatorios.nextInt(991)+10;
            
            suma+=numero;
            
        }
        
        double promedio = (double ) suma / cantidad ;
        System.out.println("Suma Total:"+suma);
        System.out.println("Promedio:"+promedio);
        System.out.println("");
        //Agustin Fiores 
    }
}

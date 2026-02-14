/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.core;
import com.mycompany.operaciones.*;
import com.mycompany.util.*;

/**
 *
 * @author Elia
 */
public class calculadora {
    
    public void iniciar(){
        
        double a=consola.leerDouble("Ingrese el primer numero:");
        double b=consola.leerDouble("Ingrese el segundo numero:");
        
        operacion op=seleccionaroperacion(a, b);
        
        if(op !=null){
            System.out.println("\nOperacion: " + op.nombre());
            System.out.println("Resultado: " + op.calcular());
        }
    }
   
    private operacion seleccionaroperacion(double a, double b){
        
        System.out.println("\n1)Suma");
        System.out.println("2)Resta");
        System.out.println("3)Multiplicacion");
        System.out.println("4)Division");
        
        int opcion=consola.leerlnt("Opcion: ");
        
        switch (opcion){
            case 1: return new suma(a, b);
            case 2: return new resta(a, b);
            case 3: return new multiplicacion(a, b);
            case 4: return new division(a, b);
            default:
                System.out.println("Operacion invalida");
                return null;
        }
    }
}

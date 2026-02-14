/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.util;

/**
 *
 * @author Elia
 */
import java.util.Scanner;

public class consola {
    
    private static Scanner sc=new Scanner(System.in);
    
    public static double leerDouble(String mensaje){
        System.out.print(mensaje);
        return sc.nextDouble();
    }
    
    public static int leerlnt(String mensaje){
        System.out.print(mensaje);
        return sc.nextInt();
    }
    
}

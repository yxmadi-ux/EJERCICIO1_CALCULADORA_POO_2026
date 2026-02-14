/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.operaciones;

/**
 *
 * @author Elia
 */
public class division extends operacion {
    
    public division(double a, double b){
        super(a, b);
    }
    
    public double calcular(){
        return a / b;
    }
    
    public String nombre(){
        return "Division";
    }
    
}

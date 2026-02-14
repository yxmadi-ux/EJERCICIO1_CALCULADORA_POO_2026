/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.operaciones;

/**
 *
 * @author Elia
 */
public abstract class operacion {
    
    protected double a;
    protected double b;
    
    public operacion(double a, double b){
        this.a=a;
        this.b=b;
    }
    
    public abstract double calcular();
    public abstract String nombre();
}

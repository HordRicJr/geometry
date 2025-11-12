/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.geometry.entities;

/**
 *
 * @author Hordric
 */
public abstract class Figure {
    
   protected static final double epsilon = 1e-9;
   
   public abstract void translation(double dx, double dy);
   
   public abstract void rotation(Point centre, double angle);
   
   protected boolean doubleEquals(double a, double b){
       return Math.abs(a-b) <= epsilon;
       
   }
   
   public abstract String toString();
}

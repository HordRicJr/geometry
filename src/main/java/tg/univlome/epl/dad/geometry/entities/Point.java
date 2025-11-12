/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.geometry.entities;

/**
 *
 * @author Hordric
 */
public class Point extends Figure{
    
    private double x;
    private double y;
    
    public Point(double x, double y){
     this.x=x;
     this.y=y;
    }
    
    public double getX(){
       return x;
    }
    
    public  void setX(double x){
        this.x=x;
    }
    
    public double getY(){
        return y;
    }
    
    public void setY(double y){
        this.y=y;
    }
    
    @Override
    public void translation(double dx, double dy) {
       this.x +=dx;
       this.y +=dy;
    }
    @Override
    public void rotation(Point centre, double angle){
        double radians = Math.toRadians(angle);
        double dx =x - centre.getX();
        double dy =y- centre.getY();
        
        double xRot = dx* Math.cos(radians) - dy * Math.sin(radians);
        double yRot = dx *Math.sin(radians) + dy * Math.cos(radians);
        
        x= centre.getX() + xRot;
        y= centre.getY() + yRot;
    }
    
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj ==null || getClass() != obj.getClass()) return false;
        Point p =(Point) obj;
        return Double.compare(p.x, x) == 0 &&
               Double.compare(p.y, y) == 0;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 83 * hash + (int) (Double.doubleToLongBits(this.x) ^ (Double.doubleToLongBits(this.x) >>> 32));
        hash = 83 * hash + (int) (Double.doubleToLongBits(this.y) ^ (Double.doubleToLongBits(this.y) >>> 32));
        return hash;
    }
    
    
    @Override
    public String toString() {
        return "(x=" + x + ", y=" + y + ")";
    }
    

    
}

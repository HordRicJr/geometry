/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.geometry.entities;

import java.util.Objects;
import tg.univlome.epl.dad.geometry.exceptions.GeometryException;

/**
 *
 * @author Hordric
 */
public class Cercle extends Figure {
    
    private Point centre;
    private double rayon;
    
    public Cercle(Point centre, double rayon){
        if(rayon <=0){
            throw new GeometryException("Le rayon doit être positif. ");
        }
        this.centre = centre;
        this.rayon = rayon;
    }
    
    public Point getCentre(){
        return centre;
    }
    
    public void setCentre(Point centre){
        this.centre = centre;
    }
    
    public double getRayon(){
        return rayon;
    }
    
    public void setRayon(double rayon){
        if(rayon <= 0){
            throw new GeometryException("Le rayon doit être positif. ");
        }
        this.rayon = rayon;
    }

    @Override
    public void translation(double dx, double dy) {
        centre.translation(dx, dy);
    }

    @Override
    public void rotation(Point centre, double angle) {
        centre.rotation(centre, angle);
    }
    
       
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if(obj == null || getClass() !=obj.getClass()) return false;
        Cercle c = (Cercle) obj;
        
        return Double.compare(c.rayon, rayon) == 0 &&
                Objects.equals(centre, c.centre);
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 43 * hash + Objects.hashCode(this.centre);
        hash = 43 * hash + (int) (Double.doubleToLongBits(this.rayon) ^ (Double.doubleToLongBits(this.rayon) >>> 32));
        return hash;
    }

    @Override
    public String toString() {
        return "Cercle(centre=" +centre + ", rayon" + rayon + ")";
    }
    
}

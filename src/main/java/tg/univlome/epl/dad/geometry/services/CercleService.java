/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.geometry.services;

import tg.univlome.epl.dad.geometry.entities.Cercle;
import tg.univlome.epl.dad.geometry.entities.Point;

/**
 *
 * @author Hordric
 */
public class CercleService extends FigureService{
    public boolean contient(Point p, Cercle c){
        double dx = p.getX() - c.getCentre().getX();
        double dy = p.getY() - c.getCentre().getY();
        double distance = Math.sqrt(dx*dx + dy*dy);
        return distance <= c.getRayon();
    }
    
    public boolean seTouchent(Cercle c1, Cercle c2){
        double dx = c2.getCentre().getX() - c1.getCentre().getX();
        double dy = c2.getCentre().getY() - c1.getCentre().getY();
        double distance = Math.sqrt(dx*dx + dy*dy);
        return distance <=(c1.getRayon() + c2.getRayon());
    }
    
    public double perimetre(Cercle c){
        return 2*Math.PI *c.getRayon();
    }
    
    public double surface(Cercle c){
        return Math.PI * Math.pow(c.getRayon(), 2);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.geometry.services;

import tg.univlome.epl.dad.geometry.entities.Point;

/**
 *
 * @author Hordric
 */
public class PointService extends FigureService{
    
    public double distance(Point p1, Point p2){
           double dx = p2.getX() - p1.getX();
           double dy = p2.getY() - p1.getY();
           return Math.sqrt(dx*dx + dy*dy);
    }
    
    public Point milieu(Point p1, Point p2){
        double mx =(p1.getX()+ p2.getX())/2;
        double my =(p1.getY() + p2.getX())/2;
        return new Point(mx,my);
    }
    
    public Point symetrie(Point p, Point centre){
        double xs = 2*centre.getX() - p.getX();
        double ys = 2*centre.getY() - p.getY();
        return new Point(xs,ys);
    }
}

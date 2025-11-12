/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package tg.univlome.epl.dad.geometry;

import tg.univlome.epl.dad.geometry.entities.Cercle;
import tg.univlome.epl.dad.geometry.entities.Point;
import tg.univlome.epl.dad.geometry.services.CercleService;
import tg.univlome.epl.dad.geometry.services.FigureService;
//import tg.univlome.epl.dad.geometry.services.FigureService;
import tg.univlome.epl.dad.geometry.services.PointService;

/**
 *
 * @author Hordric
 */
public class Geometry {

    public static void main(String[] args) {
    //        PointService pointService = new PointService();
    //        CercleService cercleService = new CercleService();
    //        //FigureService figureService = new FigureService();
    //        
    //        Point p1 = new Point(1,2);
    //        Point p2 = new Point(5,6);
    //        Cercle c= new Cercle(new Point(0,8),5);
    //        
    //        System.out.println(pointService.distance(p1, p2));
    //        System.out.println(cercleService.contient(p2, c));
    
        FigureService fs = new FigureService() {};
        fs.addFigure(new Point(1,2));
        fs.addFigure(new Cercle(new Point(0,0),5));

        fs.afficherFigures();

    }
}

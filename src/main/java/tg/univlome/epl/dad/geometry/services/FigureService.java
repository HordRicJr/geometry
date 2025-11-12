/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.geometry.services;

import java.util.ArrayList;
import java.util.List;
import tg.univlome.epl.dad.geometry.entities.Figure;

/**
 *
 * @author Hordric
 */
public abstract class FigureService extends GenericService<Figure> {
    private List<Figure> figures;
    
    public FigureService(){
        figures = new ArrayList<>();
    }
    
    public  void addFigure(Figure f){
        figures.add(f);
    }
    public void removeFigure(Figure f){
        figures.remove(f);
    }
    public List<Figure> getAllfigures(){
        return figures;
    }
    public void afficherFigures(){
        for (Figure f : figures){
            System.out.println(f);
        }
    }
    
    
}

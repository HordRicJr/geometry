/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.geometry.exceptions;

/**
 *
 * @author Hordric
 */
public class GeometryException extends RuntimeException{
    
    public GeometryException(){
        super("Erreur géometrique détectée");
    }
    
    public GeometryException(String message){
        super(message);
    }
}

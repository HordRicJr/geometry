/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.geometry.services;

/**
 *
 * @author Hordric
 */
public class GenericService<T> {
    public void afficher(T objet){
        System.out.println(objet.toString());
    }
    
    public boolean comparer(T obj1, T obj2){
        return obj1.equals(obj2);
    }
    
}

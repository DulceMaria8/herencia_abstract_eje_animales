/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia_animales;

/**
 *
 * @author USER
 */
public class perro extends caninos {
    private int fuerza_mordida;
    
   
    @Override
    public String comer() {
return "el perro tiene" + fuerza_mordida+ "fuerza de mordida para comer";    }

    @Override
    public String dormir() {
return "el perro duerme en manada";    }

 
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia_animales;

/**
 *
 * @author USER
 */
public class leones extends caninos{
    private int nro_manada;
    private double potencia_rugido;

    public leones(double potencia_rugido,int nro_manada, String color, double tam_colmillos) {
        super(color, tam_colmillos);
        this.potencia_rugido = potencia_rugido;
        this.nro_manada= nro_manada;
    }

   

    @Override
    public String comer() {
        return "El León caza junto a su grupo de " + nro_manada + " individuos en las llanuras africanas";
                }
    @Override
    public String dormir() {
        return "El leon duerme junto a " + nro_manada+"individuos";
    
    }

 
    
}

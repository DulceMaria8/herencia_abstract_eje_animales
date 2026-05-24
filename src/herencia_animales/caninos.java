/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia_animales;

/**
 *
 * @author USER
 */
public abstract class caninos extends mamifero{
    private String color;
    private double tam_colmillos;

    public caninos(String color, double tam_colmillos) {
        this.color = color;
        this.tam_colmillos = tam_colmillos;
    }

    public caninos() {
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getTam_colmillos() {
        return tam_colmillos;
    }

    public void setTam_colmillos(double tam_colmillos) {
        this.tam_colmillos = tam_colmillos;
    }

     
            
}

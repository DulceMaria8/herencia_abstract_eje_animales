/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia_animales;

/**
 *
 * @author USER
 */
public abstract class felinos extends mamifero {
  private double tam_garras;
  private int velocidad;

    public felinos(double tam_garras, int velocidad) {
        this.tam_garras = tam_garras;
        this.velocidad = velocidad;
    }

    public felinos() {
    }

    public double getTam_garras() {
        return tam_garras;
    }

    public void setTam_garras(double tam_garras) {
        this.tam_garras = tam_garras;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    
    
}

  


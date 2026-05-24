/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia_animales;

/**
 *
 * @author USER
 */
public abstract class mamifero {
   private String  habitad;
   private double altura;
   private double largo;
   private double peso;
   private String nomb_cientif;

    public mamifero(String habitad, double altura, double largo, double peso, String nomb_cientif) {
        this.habitad = habitad;
        this.altura = altura;
        this.largo = largo;
        this.peso = peso;
        this.nomb_cientif = nomb_cientif;
    }

    public mamifero() {
    }

    public String getHabitad() {
        return habitad;
    }

    public void setHabitad(String habitad) {
        this.habitad = habitad;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getLargo() {
        return largo;
    }

    public void setLargo(double largo) {
        this.largo = largo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getNomb_cientif() {
        return nomb_cientif;
    }

    public void setNomb_cientif(String nomb_cientif) {
        this.nomb_cientif = nomb_cientif;
    }

    
    
   public abstract String comer ();
   public abstract String dormir ();
  
   
  

}

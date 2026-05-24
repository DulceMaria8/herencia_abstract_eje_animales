/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package herencia_animales;

/**
 *
 * @author USER
 */
public class Herencia_animales {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //creamos array de tipo mamiferos, es decir ahi solo entran objetos de tipo mamifero 
        mamifero[] lista_m =new mamifero[2];
        
        //indicamos que leon, tigre etc (con sus datos)son mamiferos para que entren en el array
        //upcasting>> de leon a mamifero
        mamifero m_leon = new leones(20.2,3,"amarillo",20);
        
        //enlistamos 
        lista_m[0]=m_leon;
        
        
        System.out.println(m_leon.getLargo());
        
        
    }
}

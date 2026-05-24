/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia_animales;

/**
 *
 * @author USER
 */
public class tigres extends felinos {
    private String especie_tigre;

    public tigres(String especie_tigre, double tam_garras, int velocidad) {
        super(tam_garras, velocidad);
        this.especie_tigre = especie_tigre;
    }

   

    @Override
    public String comer() {
return "el tigrue come carne xq es de especie " + especie_tigre ;   }

    @Override
    public String dormir() {
return "el tigre duerme en manada";    }


    
}

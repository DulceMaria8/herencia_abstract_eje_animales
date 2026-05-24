/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia_animales;

/**
 *
 * @author USER
 */
public class lobos extends felinos{
    private int nro_camada;
    private String especie_lobo;

    @Override
    public String comer() {
return "El lobo come junto a "+ nro_camada+ "lobos ";    }

    @Override
    public String dormir() {
return "El lobo duerme x horas xq es  "+ especie_lobo;
    }

   
    
    
}

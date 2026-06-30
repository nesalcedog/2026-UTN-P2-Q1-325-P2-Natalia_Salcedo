/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parcial_2_Biblioteca_Digital;

import java.io.Serializable;

/**
 *
 * @author Natu
 */
public class Socio extends Persona implements Serializable, Iidentificable {
    
    private String email;

    public Socio(String nombre, String apellido, String dni, String email) {
        super(nombre, apellido, dni);
        this.email = email;
    }
    
    //GETTER
    public String getEmail() {return email;}
    
    //IDENTIFICABLE POR DNI
    @Override
    public String getId() {
        return this.dni;
    }
    
    //TO STRING
    @Override
    public String toString() {
        return  super.toString() +
                "\nEmail: " + email;
    }

}


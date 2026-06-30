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
public abstract class Persona implements Serializable { //Debe ser abstracta, Padre de Socio
    
    protected String nombre;
    protected String apellido;
    protected String dni;
    
    //CONSTRUCTOR
    public Persona(String nombre, String apellido, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }
    
    //GETTERS
    public String getNombre() {return nombre;}
    public String getApellido() {return apellido;}
    public String getDni() {return dni;}
    
    //TOSTRING
    @Override
    public String toString() {
        return "Nombre: " + nombre +
                "\nApellido: " + apellido +
                "\nDNI: " + dni ;
    }
    
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parcial_2_Biblioteca_Digital;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author Natu
 */
public class Libro implements Serializable, Iidentificable {
    
    private int codigo;
    private String titulo;
    private String autor;
    private LocalDate anioPublicacion;
    private boolean disponible;
    
    //CONSTRUCTOR
    public Libro(int codigo, String titulo,String autor, LocalDate anioPublicacion) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.disponible = true;
    }
    
    //GETTERS Y SETTERS

    public int getCodigo() {return codigo;}
    public String getTitulo() {return titulo;}
    public String getAutor() {return autor;}
    public LocalDate getAnioPublicacion() {return anioPublicacion;}
    public boolean isDisponible() {return disponible;}

    public void setDisponible(boolean disponible) {this.disponible = disponible;}

    
    //IDENTIFICABLE POR CODIGO
    @Override
    public String getId() {
        return String.valueOf(codigo);
    }
    
    //TO STRING
    @Override
    public String toString() {
        return "Codigo: " + codigo +
                "\nTitulo: " + titulo +
                "\nAutor: " + autor +
                "\nAnio Publicacion: " + anioPublicacion +
                "\nDisponible: " + (disponible ? "Disponible" : "No Disponible");
    }

   
}

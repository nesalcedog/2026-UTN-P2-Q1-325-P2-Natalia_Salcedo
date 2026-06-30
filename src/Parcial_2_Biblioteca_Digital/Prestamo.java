
package Parcial_2_Biblioteca_Digital;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author Natu
 */
public class Prestamo implements Serializable, Iidentificable{
    
    private int idPrestamo;
    private Libro libro;
    private Socio socio;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean activo;

    public Prestamo(int idPrestamo, Libro libro, Socio socio, LocalDate fechaPrestamo) {
        this.idPrestamo = idPrestamo;
        this.libro = libro;
        this.socio = socio;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = null; //Todavia no lo devolvieron
        this.activo = true; //Siempre nace activa una devolucion
    }
    
    //GETTERS y SETTERS

    public int getIdPrestamo() {return idPrestamo;}
    public Libro getLibro() {return libro;}
    public Socio getSocio() {return socio;}
    public LocalDate getFechaPrestamo() {return fechaPrestamo;}
    public LocalDate getFechaDevolucion() {return fechaDevolucion;}
    public boolean isActivo() {return activo;}    

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;    }

    
    //IDENTIFICABLE POR ID PRESTAMO
    @Override
    public String getId() {
        return String.valueOf(idPrestamo);
    }
    
    //TOSTRING
    @Override
    public String toString() {
        return "Id Prestamo: " + idPrestamo +
                "\nLibro: " + libro +
                "\nSocio: " + socio +
                "\nFecha Prestamo: " + fechaPrestamo +
                "\nFecha Devolucion: " + fechaDevolucion +
                "\nActivo?: " + (activo ? "Activo" : "No activo");
    }
    
    
    
}

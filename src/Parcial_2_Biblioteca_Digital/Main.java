
package Parcial_2_Biblioteca_Digital;

import java.time.LocalDate;

/**
 *
 * @author Natu
 */
public class Main {

    
    public static void main(String[] args) {
        
        Biblioteca miBiblioteca = new Biblioteca();
        
        // --- DATOS DE PRUEBA ---

   
        Libro libro1 = new Libro(101, "Caperucita Roja", "Maria Rosa", LocalDate.parse("1954-07-29"));
        Libro libro2 = new Libro(102, "Cuentos de Amor, Muerte y Locura", "Horacio Quiroga", LocalDate.parse("1995-05-23"));
        Libro libro3 = new Libro(103, "Orgullo y Prejuicio", "Jane Austin", LocalDate.parse("2008-08-01"));
        
        
        miBiblioteca.getRepositorioLibros().agregar(libro1);
        miBiblioteca.getRepositorioLibros().agregar(libro2);
        miBiblioteca.getRepositorioLibros().agregar(libro3);
        
        
        Socio socio1 = new Socio("Pepe", "Perez", "30111222", "pepito@gmail.com");
        Socio socio2 = new Socio("Gabriela", "Gomez", "40123456", "anita@gmail.com");
        
        // Los agregamos al repositorio
        miBiblioteca.getRepositorioSocios().agregar(socio1);
        miBiblioteca.getRepositorioSocios().agregar(socio2);
        
        
        miBiblioteca.registrarPrestamo("30111222", "102"); 
        
  
        Consola miConsola = new Consola(miBiblioteca);

        miConsola.iniciar();
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parcial_2_Biblioteca_Digital;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;


/**
 *
 * @author Natu
 */
public class Biblioteca implements IExportable {
    
    private Repositorio<Libro> repositorioLibros = new Repositorio<>();
    private Repositorio<Socio> repositorioSocios = new Repositorio<>();
    private Repositorio<Prestamo> repositorioPrestamos = new Repositorio<>();
    private int contadorIdPrestamo = 1;
    
    public Repositorio<Libro> getRepositorioLibros() { return repositorioLibros; }
    public Repositorio<Socio> getRepositorioSocios() { return repositorioSocios; }
    public Repositorio<Prestamo> getRepositorioPrestamos() { return repositorioPrestamos; }

    public boolean registrarPrestamo(String dni, String codigoLibro) {
        Socio socioReal = repositorioSocios.buscar(dni);
        Libro libroReal = repositorioLibros.buscar(codigoLibro);

        if (socioReal == null) {
            System.out.println("Error: El socio con DNI " + dni + " no existe.");
            return false;
        }
        if (libroReal == null) {
            System.out.println("Error: El libro con código " + codigoLibro + " no existe.");
            return false;
        }
        if (!libroReal.isDisponible()) {
            System.out.println("Error: El libro ya se encuentra prestado.");
            return false;
        }

        Prestamo nuevoPrestamo = new Prestamo(contadorIdPrestamo, libroReal, socioReal, LocalDate.now());
        repositorioPrestamos.agregar(nuevoPrestamo);
        libroReal.setDisponible(false);
        
        System.out.println("Préstamo #" + contadorIdPrestamo + " realizado con exito.");
        contadorIdPrestamo++;
        return true;
    }

    public boolean registrarDevolucion(int idPrestamoIngresado) {
        Prestamo p = repositorioPrestamos.buscar(String.valueOf(idPrestamoIngresado));
        
        if (p != null && p.isActivo()) {
            p.setActivo(false);
            p.setFechaDevolucion(LocalDate.now());
            p.getLibro().setDisponible(true);
            System.out.println("Devolucion registrada con exito.");
            return true;
        }
        System.out.println("Error: Prestamo inexistente o ya devuelto.");
        return false;
    }

    @Override
    public void exportar(String rutaArchivo) throws IOException {
        try (FileWriter fw = new FileWriter(rutaArchivo);
             BufferedWriter bw = new BufferedWriter(fw)) {
            
            bw.write("===== INFORME PRESTAMOS ACTIVOS =====");
            bw.newLine();
            int activos = 0;
            
            
            for (Prestamo p : repositorioPrestamos.getMapa().values()) {
                if (p.isActivo()) {
                    bw.write(p.toString());
                    bw.newLine();
                    bw.write("----------------------------------------"); 
                    bw.newLine();
                    activos++;
                }
            }
            if (activos == 0) bw.write("No hay prestamos activos.");
            System.out.println("Reporte exportado en: " + rutaArchivo);
        }
    }
    
    
    //GUARDADO Y CARGA
    public void guardarSistemaCompleto() {
        ArchivoUtil.guardarDatos(repositorioLibros, "libros.dat");
        ArchivoUtil.guardarDatos(repositorioSocios, "socios.dat");
        ArchivoUtil.guardarDatos(repositorioPrestamos, "prestamos.dat");
    }

    @SuppressWarnings("unchecked")
    public void cargarSistemaCompleto() {
        Object objLibros = ArchivoUtil.cargarDatos("libros.dat");
        Object objSocios = ArchivoUtil.cargarDatos("socios.dat");
        Object objPrestamos = ArchivoUtil.cargarDatos("prestamos.dat");

        if (objLibros != null) this.repositorioLibros = (Repositorio<Libro>) objLibros;
        if (objSocios != null) this.repositorioSocios = (Repositorio<Socio>) objSocios;
        
        if (objPrestamos != null) {
            this.repositorioPrestamos = (Repositorio<Prestamo>) objPrestamos;
            this.contadorIdPrestamo = this.repositorioPrestamos.getMapa().size() + 1;
        }
    }
}
    

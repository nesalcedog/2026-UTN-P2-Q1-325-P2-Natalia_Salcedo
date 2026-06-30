
package Parcial_2_Biblioteca_Digital;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Natu
 */
public class Consola {
    private Biblioteca biblioteca;
    private Scanner scanner;
    
    // Para inicializar en el main
    public Consola(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
        this.scanner = new Scanner(System.in);
    }
    
    public void iniciar(){
        boolean salir = false;
        System.out.println("Inicializando La Biblioteca :)");
        
    while (!salir) {
            
            System.out.println("\n ----- MENU ------");
            System.out.println("1. Registrar nuevo socio");
            System.out.println("2. Registrar nuevo libro");
            System.out.println("3. Listar socios registrados");
            System.out.println("4. Listar libros disponibles");
            System.out.println("5. Buscar libro por codigo");
            System.out.println("6. Registrar prestramo");
            System.out.println("7. Registrar devolucion");
            System.out.println("8. Mostrar prestamos activos");
            System.out.println("9. Generar un informe institucional en un archivo de texto");
            System.out.println("10. Guardar la información y finalizar el programa");
            System.out.println("0. Salir");
            System.out.print("Elija una opción: ");
            
            try {
                
                int opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1:
                        registrarSocio(); 
                        break;
                    case 2:
                        registrarLibro();
                        break;
                    case 3:
                        listarSociosRegistrados();
                        break;
                    case 4:
                        listarLibrosDisponibles();
                        break;
                    case 5:
                        buscarLibroPorCodigo();
                        break;
                    case 6:
                        registrarPrestamo();
                        break;
                    case 7:
                        registrarDevolucion();
                        break;
                    case 8:
                        mostrarPrestamosActivos();
                        break;
                    case 9:
                        generarInformeTxt();
                        break;
                    case 10:
                        guardarYFinalizar();
                        salir = true;
                        break;
                    case 0:
                        System.out.println("\nSaliendo del sistema...");
                        break;
                    default:
                        System.out.println("\nOpcion invalida.");                        
            
                }
            }catch (NumberFormatException e) {
                
                System.out.println("\nError: Ingresaste texto. Por favor, usa solo numeros.");
            }
            
        
    }    
    
    }
    
    // ----- PUNTO 1 REGISTRAR SOCIO -----
    private void registrarSocio(){
            System.out.println("\n-- REGISTRO DE NUEVO SOCIO -- ");
            
            System.out.println("Nombre: ");
            String nombre = scanner.nextLine();
            System.out.println("Apellido: ");
            String apellido = scanner.nextLine();
            System.out.println("DNI: ");
            String dni = scanner.nextLine();
            System.out.println("Email: ");
            String email = scanner.nextLine();

            Socio nuevoSocio = new Socio(nombre,apellido,dni,email);

            try {
                biblioteca.getRepositorioSocios().agregar(nuevoSocio);
                
                System.out.println("Socio registrado con exito!");

            } catch (Exception e) {
                
                System.out.println("Error: " + e.getMessage()); 
            }
    }
    
    // ----- PUNTO 2 REGISTRAR LIBRO -----    
    private void registrarLibro(){
        System.out.println("\n-- NUEVO LIBRO --");
        System.out.print("Código: ");
        int codigo = Integer.parseInt(scanner.nextLine()); 
        System.out.print("Titulo: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        System.out.print("Año de publicación (Formato AAAA-MM-DD): ");
        String fechaTexto = scanner.nextLine();
    
        try {        
            LocalDate fecha = LocalDate.parse(fechaTexto); 
            
            Libro nuevoLibro = new Libro(codigo, titulo, autor, fecha);
            biblioteca.getRepositorioLibros().agregar(nuevoLibro);            
            System.out.println("Libro registrado exitosamente.");
            
        } catch (Exception e) {
            
            System.out.println(e.getMessage()); 
        }
    }
    
    // ----- PUNTO 3 LISTAR SOCIOS REGISTRADOS -----
    private void listarSociosRegistrados(){
        System.out.println("\n-- LISTADO DE SOCIOS --");    
        System.out.println(biblioteca.getRepositorioSocios().listar());
    }
    
    // ----- PUNTO 4 LISTAR LIBROS DISPONIBLES -----
    private void listarLibrosDisponibles(){
       System.out.println("\n===== LISTADO DE LIBROS DISPONIBLES =====");

       ArrayList<Libro> lista = biblioteca.getRepositorioLibros().listarArray();

       boolean estaDisponible = false;

       for (Libro l : lista) {

           if (l.isDisponible()) {
               System.out.println(l);
               System.out.println("----------------------------------------");
               estaDisponible = true;
           }
       }

       if (!estaDisponible) {
           System.out.println("No hay libros disponibles.");
       }
    }   
    
    // ---- PUNTO 5 BUSCAR LIBRO POR CODIGO -----
    private void buscarLibroPorCodigo(){
        System.out.println("\nIngrese el Codigo del libro a buscar: ");
        String codigoLibro = scanner.nextLine();
        
        Libro l = biblioteca.getRepositorioLibros().buscar(codigoLibro);
        
        if (l != null) {
            System.out.println("Encontrado: " + l);
        } else {
            System.out.println("No existe ningun libro con ese codigo");
        }        
    }
    
    // ----- PUNTO 6 REGISTRAR PRESTAMOS DE LIBROS -----
    private void registrarPrestamo() {
        System.out.println("\n-- REGISTRAR NUEVO PRESTAMO --");
        
        System.out.print("DNI del cliente: ");
        String dni = scanner.nextLine();    
        System.out.print("Codigo del libro: ");
        String codigoLibro = scanner.nextLine();
        
        
        if (biblioteca.registrarPrestamo(dni, codigoLibro)){
            System.out.println("Prestamo realizado correctamente.");
        }else {
            System.out.println("No se pudo realizar el prestamo. Intente nuevamente.");
        }        
    }
    
    // ----- PUNTO 7 REGISTRAR DEVOLUCIONES -----
    private void registrarDevolucion(){
        System.out.println("\n-- REGISTRO DEVOLUCION --");
        System.out.println("Numero de prestamo: ");        
        
        try {
            int nroPrestamo = Integer.parseInt(scanner.nextLine());
            
            if (biblioteca.registrarDevolucion(nroPrestamo)) {
                System.out.println("Devolucion exitosa :)");
            }
            
            
        } catch (NumberFormatException e) {
            System.out.println("Error: El ID debe ser un numero.");
        }
    }
    
    // ----- PUNTO 8 MOSTRAR PRESTAMOS ACTIVOS -----
    private void mostrarPrestamosActivos() {
        System.out.println("\n===== LISTADO DE PRÉSTAMOS ACTIVOS =====");

        // Obtenemos la lista completa de préstamos
        ArrayList<Prestamo> lista = biblioteca.getRepositorioPrestamos().listarArray();

        boolean hayActivos = false;

        for (Prestamo p : lista) {

            if (p.isActivo()) {
                System.out.println(p); 
                System.out.println("----------------------------------------");
                hayActivos = true;
            }
        }
    }
    
    private void generarInformeTxt(){
       
        try {            
            biblioteca.exportar("informe.txt");
        } catch (IOException e) {            
            System.out.println("Error al exportar el archivo: " + e.getMessage());
        }
    }
    
    private void guardarYFinalizar(){
        biblioteca.guardarSistemaCompleto();         
          
    } 
    
}
    

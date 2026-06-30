/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parcial_2_Biblioteca_Digital;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author Natu
 */
public class ArchivoUtil {


    public static void guardarDatos(Object dato, String ruta) {
        try (FileOutputStream fos = new FileOutputStream(ruta);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            
            oos.writeObject(dato);
            System.out.println("Archivo actualizado: " + ruta);
            
        } catch (Exception e) {
            System.out.println("Error al guardar en " + ruta + ": " + e.getMessage());
        }
    }

    public static Object cargarDatos(String ruta) {
        try (FileInputStream fis = new FileInputStream(ruta);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            
            return ois.readObject();
            
        } catch (Exception e) {
            return null; // Archivo vacío o inexistente
        }
    }
}

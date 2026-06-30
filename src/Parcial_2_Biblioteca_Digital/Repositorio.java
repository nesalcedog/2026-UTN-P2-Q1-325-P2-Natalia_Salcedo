/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Parcial_2_Biblioteca_Digital;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author Natu
 */
public class Repositorio<T extends Iidentificable> implements Serializable {
    
    private HashMap<String, T> mapa; //Usaremos HashMap para busqueda rapida
    
    //CONTRUCTOR
    public Repositorio() {
        
        this.mapa = new HashMap<>();
    }
    
    // MÉTODO AGREGAR
    public boolean agregar(T objeto) {
        // No registra ni Libro repetido, ni DNI repetido
        if (mapa.containsKey(objeto.getId())) {
            return false; 
        }  
        
        mapa.put(objeto.getId(), objeto);
        return true; // Se agregó con éxito
    }
    
    // METODO LISTAR
    public String listar() {
        //Validamos que no este vacio
        if (mapa.isEmpty()) {
            return "No hay registros cargados actualmente.";
        }
        
        String resultado = "";
        
        
        for (T elemento : mapa.values()) {
            
            resultado += elemento.toString() + "\n-----------------------------------\n";
        }
        return resultado;
    }
    
    public T buscar(String id) {        
        return mapa.get(id); 
    }
    
    // MÉTODO ELIMINAR
    public boolean eliminar(String id) {
        
        if (mapa.containsKey(id)) {
            mapa.remove(id);
            return true;
        }
        return false; // No se encontró nada para eliminar
    }

    // Getter simple para cuando necesitemos recorrer el mapa desde afuera
    public HashMap<String, T> getMapa() {
        return mapa;
    }
    
    public ArrayList<T> listarArray() {
        return new ArrayList<>(mapa.values());
    }
    
  
}

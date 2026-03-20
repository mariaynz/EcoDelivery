/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mariayanezojeda
 */
public class Mantenimiento {
    private List<String> registros;
    
    public Mantenimiento() {
        this.registros = new ArrayList<>();
    }
    
    
    /// metodos
    public void mostrarDiario() {
        if (registros.isEmpty()) {
            System.out.println("El diario no tiene registros.");
            return;
        }
        for (String r : registros) {
            System.out.println(r);
        }
    }
    public void addRegistro(String descripcion) {
    String fecha = java.time.LocalDateTime.now()
                   .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    registros.add("[" + fecha + "] " + descripcion);
   } 
 
  

    
   // GETTER setter
    public List<String> getRegistros() {
        return registros;
    }
    
    public int cantidadRegistros() {
        return registros.size();
    }
    
}

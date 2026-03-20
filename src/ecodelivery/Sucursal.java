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
public class Sucursal {
    private String nombre;
    private List<Transporte> transportes;
    
    public Sucursal(String nombre) {
        this.nombre = nombre;
        this.transportes = new ArrayList<>();
    }
    
    
    // metodosdd
    public void addTransporte(Transporte t) {
        if (t == null) {
            System.out.println("error: l transporte es nulo.");
            return;
        }
        transportes.add(t);
        System.out.println("Transporte " + t.getNumSerie() + 
                           " asignado a sucursal " + nombre);
    }
    
    
    public void removerTransporte(Transporte t) {
        if (transportes.remove(t)) {
            System.out.println("Transporte " + t.getNumSerie() +  " removido de sucursal " + nombre);
        } else {
            System.out.println("Transporte no encontrado en esta sucursal");
        }
    }
    
    public void closeYReasignar(Sucursal destino) {
        System.out.println("Cerrando sucursal " + nombre + ". Reasignando transportes a " + destino.getNombre());
        for (Transporte t : transportes) {
            destino.addTransporte(t); 
        }
        transportes.clear();
    }
    
    public Transporte buscarTransporte(String numSerie) {
    for (Transporte t : transportes) {
        if (t.getNumSerie().equals(numSerie)) return t;
    }
    return null;
}
    
    /// getters

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Transporte> getTransportes() {
        return transportes;
    }

    public void setTransportes(List<Transporte> transportes) {
        this.transportes = transportes;
    }
    
    
}

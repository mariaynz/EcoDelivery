/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

/**
 *
 * @author mariayanezojeda
 */
public abstract class Transporte {
    private final String numSerie;
    private final double capacidadMax;
    private boolean estaDisponible;
    private double cargaActual;
    private Mantenimiento diario;


    
    public Transporte(String numSerie, double capacidadMax){
    this.numSerie = numSerie;
    this.capacidadMax = capacidadMax;
    this.cargaActual = 0;
    this.estaDisponible = true;
    this.diario = new Mantenimiento();
    }
    
    // métodos
    public abstract double calcularTarifa();
    public double getCargaActual() { 
        return cargaActual; 
    }
    public boolean cargarPaquete(double peso) {
        if (cargaActual + peso > capacidadMax) return false;
        cargaActual += peso;
        return true;
        }
   
    // getters

    public String getNumSerie() {
        return numSerie;
    }

    public double getCapacidadMax() {
        return capacidadMax;
    }

    public boolean isEstaDisponible() {
        return estaDisponible;
    }
    public Mantenimiento getDiario() { 
        return diario; 
    }

    // setter

    public void setEstaDisponible(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
    }
    
 
    
}

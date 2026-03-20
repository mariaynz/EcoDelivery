/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

/**
 *
 * @author mariayanezojeda
 */
public class Dron extends Transporte implements ICarga {
    private double altitudVuelo;         
    private double pesoPaquete;

    public Dron(String numSerie, double capacidadMax, double altitudVuelo) {
        super(numSerie, capacidadMax);
        this.altitudVuelo = altitudVuelo;
        this.pesoPaquete = 0;
        
    }

    @Override
    public double calcularTarifa() {
        return pesoPaquete * altitudVuelo;
    }

    @Override
    public void iniciarCargaRapida() {
        System.out.println("Drone " + getNumSerie() +  ": iniciando ciclo de carga rápida...");
    }

    
    // getters y setters
    public double getAltitudVuelo() {
        return altitudVuelo;
    }

    public void setAltitudVuelo(double altitudVuelo) {
        this.altitudVuelo = altitudVuelo;
    }

    public double getPesoPaquete() {
        return pesoPaquete;
    }

    public void setPesoPaquete(double pesoPaquete) {
        this.pesoPaquete = pesoPaquete;
    }
    
    
}

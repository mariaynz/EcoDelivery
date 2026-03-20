/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

/**
 *
 * @author mariayanezojeda
 */
public class Furgonetas extends Transporte {
    private double precioCombustible;
    private double consumoKm;
    private double tarifaBase;

    public Furgonetas(String numSerie, double capacidadMax, double tarifaBase, double consumoKm, double precioCombustible) {
        super(numSerie, capacidadMax);
        this.tarifaBase = tarifaBase;
        this.consumoKm = consumoKm;
        this.precioCombustible = precioCombustible;
    }

    // metodo
    @Override
    public double calcularTarifa() {
        return tarifaBase + (consumoKm * precioCombustible);
    }
    
    // getters

    public double getPrecioCombustible() {
        return precioCombustible;
    }

    public double getConsumoKm() {
        return consumoKm;
    }

    public double getTarifaBase() {
        return tarifaBase;
    }

    // setters
    public void setPrecioCombustible(double precioCombustible) {
        this.precioCombustible = precioCombustible;
    }

    public void setConsumoKm(double consumoKm) {
        this.consumoKm = consumoKm;
    }

    public void setTarifaBase(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }
   
    
}

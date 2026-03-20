/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

/**
 *
 * @author mariayanezojeda
 */
public class BicicletaElectrica extends Transporte implements ICarga  {
    private double tarifaPorKm;       
    private double desgaste;   
    private double kmViaje; 

    public BicicletaElectrica(String numSerie, double capacidadMax, double tarifaPorKm, double desgaste) {
        super(numSerie, capacidadMax);
        this.tarifaPorKm = tarifaPorKm;
        this.desgaste = desgaste;
        this.kmViaje = 0;
    }

    @Override
    public double calcularTarifa() {
        return kmViaje * tarifaPorKm * desgaste;
    }

    @Override
    public void iniciarCargaRapida() {
        System.out.println("Bicicleta " + getNumSerie() +  ": iniciando ciclo de carga rápida...");
    }

    
    // getter y setters
    public double getTarifaPorKm() {
        return tarifaPorKm;
    }

    public void setTarifaPorKm(double tarifaPorKm) {
        this.tarifaPorKm = tarifaPorKm;
    }

    public double getDesgaste() {
        return desgaste;
    }

    public void setDesgaste(double desgaste) {
        this.desgaste = desgaste;
    }

    public double getKmViaje() {
        return kmViaje;
    }

    public void setKmViaje(double kmViaje) {
        this.kmViaje = kmViaje;
    }
    
    
}

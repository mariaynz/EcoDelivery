/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

/**
 *
 * @author mariayanezojeda
 */
public class Pedido {

    private String idCliente;
    private double peso;
    private double distancia;
    private String numSerieTransporte;  

    public Pedido(String idCliente, double peso, 
                  double distancia, String numSerieTransporte) {
        this.idCliente = idCliente;
        this.peso = peso;
        this.distancia = distancia;
        this.numSerieTransporte = numSerieTransporte;
    }

    public String getIdCliente() {
        return idCliente;
    }

     public double getPeso() {
        return peso;
    }
     
     public String getNumSerieTransporte() {
        return numSerieTransporte;
        
    }
     public double getDistancia() {
        return distancia;
    }
     
    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }
   

    public void setPeso(double peso) {
        this.peso = peso;
    }


    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }


    public void setNumSerieTransporte(String numSerieTransporte) {
        this.numSerieTransporte = numSerieTransporte;
    }
    
    
}

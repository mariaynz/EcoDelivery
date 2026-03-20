/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ecodelivery;


import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author mariayanezojeda
 */
public class EcoDelivery {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // crear transportes
        Dron dron1 = new Dron("Dron-123", 5.0, 120.0);
        Furgonetas furgoneta1 = new Furgonetas("Furgoneta-123", 500.0, 50.0, 0.08, 1.5);
        BicicletaElectrica bici1 = new BicicletaElectrica("bici-123", 20.0, 2.5, 1.2);
     
        // crear surcursal
        Sucursal sucursalNorte = new Sucursal("Norte");
        sucursalNorte.addTransporte(dron1);
        sucursalNorte.addTransporte(furgoneta1);
        sucursalNorte.addTransporte(bici1);
        
        List<Sucursal> sucursales = new ArrayList<>();
        sucursales.add(sucursalNorte);

        GestorPedidos gestor = new GestorPedidos(
            "pedidos.txt",
            "reporte_diario.txt",
            sucursales
        );

        gestor.procesarPedidos();
        gestor.generarReporte();
    }    
}

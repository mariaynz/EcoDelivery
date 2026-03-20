/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ecodelivery;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

/**
 *
 * @author mariayanezojeda
 */
public class GestorPedidos {
    

    private String rutaEntrada;   
    private String rutaSalida;    
    private List<Sucursal> sucursales;
    private List<String> incidencias;  

    public GestorPedidos(String rutaEntrada, String rutaSalida, 
                         List<Sucursal> sucursales) {
        this.rutaEntrada = rutaEntrada;
        this.rutaSalida = rutaSalida;
        this.sucursales = sucursales;
        this.incidencias = new ArrayList<>();
    }

    // procesar pedidos
    public void procesarPedidos() {
        File archivo = new File(rutaEntrada);

        // el archivo no existe
        if (!archivo.exists()) {
            incidencias.add("ERROR: No se encontró el archivo " + rutaEntrada);
            System.out.println("ERROR: No se encontró " + rutaEntrada);
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                linea = linea.trim();

                // ignorar líneas vacías
                if (linea.isEmpty()) continue;

                procesarLinea(linea, numeroLinea);
            }

        } catch (IOException e) {
            incidencias.add("ERROR al leer el archivo: " + e.getMessage());
            System.out.println("ERROR al leer el archivo: " + e.getMessage());
        }
    }

    //  línea individual
    private void procesarLinea(String linea, int numeroLinea) {
        String[] partes = linea.split(",");

        // verificar formato , 4 campos
        if (partes.length != 4) {
            String msg = "Línea " + numeroLinea + " malformada: [" + linea + "]";
            incidencias.add(msg);
            System.out.println("INCIDENCIA: " + msg);
            return;
        }

        try {
            String idCliente          = partes[0].trim();
            double peso               = Double.parseDouble(partes[1].trim());
            double distancia          = Double.parseDouble(partes[2].trim());
            String numSerieTransporte = partes[3].trim();

            Pedido pedido = new Pedido(idCliente, peso, distancia, numSerieTransporte);
            asignarPedido(pedido, numeroLinea);

        } catch (NumberFormatException e) {
            String msg = "Línea " + numeroLinea + " tiene valores inválidos: [" + linea + "]";
            incidencias.add(msg);
            System.out.println("INCIDENCIA: " + msg);
        }
    }

    // buscar el transporte y asignarle el pedido
    private void asignarPedido(Pedido pedido, int numeroLinea) {
        Transporte transporte = buscarTransporte(pedido.getNumSerieTransporte());

        // transporte no encontrado en ninguna sucursal
        if (transporte == null) {
            String msg = "Línea " + numeroLinea + ": transporte " + 
                         pedido.getNumSerieTransporte() + " no encontrado.";
            incidencias.add(msg);
            System.out.println("INCIDENCIA: " + msg);
            return;
        }

        // transporte no disponible
        if (!transporte.isEstaDisponible()) {
            String msg = "Línea " + numeroLinea + ": transporte " + 
                         pedido.getNumSerieTransporte() + " no está disponible.";
            incidencias.add(msg);
            return;
        }

        
        boolean cargado = transporte.cargarPaquete(pedido.getPeso());

        if (!cargado) {
            String msg = "Línea " + numeroLinea + ": pedido de " + pedido.getIdCliente() + 
                         " excede el peso máximo de " + transporte.getNumSerie();
            incidencias.add(msg);
            return;
        }

        transporte.getDiario().addRegistro(
            "Pedido de " + pedido.getIdCliente() + 
            " | Peso: " + pedido.getPeso() + " kg" +
            " | Distancia: " + pedido.getDistancia() + " km"
        );

        System.out.println("Pedido de " + pedido.getIdCliente() + " asignado a " + transporte.getNumSerie());
    }

    // buscar un transporte en todas las sucursales
    private Transporte buscarTransporte(String numSerie) {
        for (Sucursal s : sucursales) {
            Transporte t = s.buscarTransporte(numSerie);
            if (t != null) return t;
        }
        return null;
    }

    // generar reporte al final del día
    public void generarReporte() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaSalida))) {

      
            bw.newLine();

            // estado de cada sucursal y sus transportes
            for (Sucursal s : sucursales) {
                bw.write("\nsucursal:: " + s.getNombre());
                bw.newLine();

                for (Transporte t : s.getTransportes()) {
                    bw.write("  Transporte: " + t.getNumSerie() +
                             " | Carga actual: " + t.getCargaActual() + " kg" +
                             " | Tarifa: $" + t.calcularTarifa() +
                             " | Disponible: " + t.isEstaDisponible());
                    bw.newLine();
                }
            }

            // incidencias del día
            bw.newLine();
            bw.write("incidencias: ");
            bw.newLine();

            if (incidencias.isEmpty()) {
                bw.write("Sin incidencias.");
                bw.newLine();
            } else {
                for (String inc : incidencias) {
                    bw.write("  [!] " + inc);
                    bw.newLine();
                }
            }

           
            System.out.println("Reporte generado en: " + rutaSalida);

        } catch (IOException e) {
            System.out.println("ERROR al generar reporte: " + e.getMessage());
        }
    }
}
    


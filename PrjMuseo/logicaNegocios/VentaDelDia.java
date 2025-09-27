package logicaNegocios;

import java.time.LocalDate; 
import java.time.format.DateTimeFormatter; 
import java.util.ArrayList; 
import java.util.List; 

/**
 * Clase que representa las compras de boletos diarios
 * 
 * @author Esteban Ramirez Arrieta
 * @version 1.0
 */
public class VentaDelDia {
    /**
     * La fecha del día por vender
     */
    private String fechaDeLaVenta;
    
    /**
     * Lista con los boletos vendidos
     */
    private List<BoletoMuseo> boletosVendidos;
    
    /**
     * Crea un registro de ventas para un día específico.
     */
    public VentaDelDia() {
        fechaDeLaVenta = establecerFechaDeLaVenta();
        boletosVendidos = new ArrayList<>();
    }
    
    /**
     * Guarda una venta realizada.
     * 
     * @param boleto el boleto que se vendió
     */
    public void registrarVentaBoleto(BoletoMuseo boleto) {
        boletosVendidos.add(boleto);
    }
    
    /**
     * Calcula el total de ingresos de las ventas
     * 
     * @return el total de las ventas
     */
    public double calcularTotalVentaDelDia() {
        double total = 0.0;
        for (BoletoMuseo b : boletosVendidos) {
            total += b.getPrecio();
        }
        return total;
    }
    
    /**
     * Obtiene la fecha actual del dispositivo.
     * 
     * @return la fecha actual en el dispositivo 
     */
    private String establecerFechaDeLaVenta() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }
    
    /**
     * Muestra un mensaje con los detalles de las ventas
     * 
     * @return detalles de las ventas
     */
    public String toString() {
        String msg = "VentaDelDia\n";
        msg += "  Fecha: " + fechaDeLaVenta + "\n";
        msg += "  Cantidad de boletos: " + boletosVendidos.size() + "\n";
        msg += "  Detalle:\n";
        for (BoletoMuseo b : boletosVendidos) {
            msg += "    - Boleto #" + b.getNumeroBoleto() + " | " + b.getPrecio() + "\n"; 
        }
        msg += "  Total: " + calcularTotalVentaDelDia();
        return msg;
    }
    
}
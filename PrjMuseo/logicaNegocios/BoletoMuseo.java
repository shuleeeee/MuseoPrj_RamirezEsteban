package logicaNegocios;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


/**
 * Clase que simula la emision de boletos de museo
 * 
 * @author Esteban Ramírez Arrieta
 * @version 1.0
 */
public class BoletoMuseo {
    /**
     * Precio del boleto
     */
    private double precio;
    
    /**
     * Numero del boleto emitido
     */
    private int numeroBoleto;
    
    /**
     * Fecha que se emitió el boleto
     */
    private String fechaEmision;
    
    /**
     * Cantidad de instancias creadas
     */
    private static int contador = 0;
    
    /**
     * Crea un nuevo boleto de museo con el precio indicado
     * 
     * @param precio el precio del boleto creado
     */
    public BoletoMuseo(double precio) {
        this.precio = precio;
        contador++;
        this.numeroBoleto = contador;
        this.fechaEmision = establecerFechaEmisionBoleto();
    }
    
    /**
     * Obtiene la fecha actual del dispositivo.
     * 
     * @return la fecha actual en el dispositivo 
     */
    private String establecerFechaEmisionBoleto() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return LocalDate.now().format(f);
    }
    
    /**
     * Obtiene el contador de los boletos creados
     * 
     * @return cantidad de boletos creados
     */
    public static int getContador() {
        return contador;
    }
    
    /**
     * Obtiene el número del boleto
     * 
     * @return número del boleto
     */
    public int getNumeroBoleto() {
         return numeroBoleto;
    }
    
    /**
     * Obtiene el precio del boleto
     * 
     * @return precio del boleto
     */
    public double getPrecio() {
        return precio;
    }
    
    /**
     * Muestra un mensaje con los detalles del boleto
     * 
     * @return detalles del boleto
     */
    public String toString() {
        String msg = "BoletoMuseo\n";
        msg += "  Numero: " + numeroBoleto + "\n";
        msg += "  Precio: " + precio + "\n";
        msg += "  Fecha Emision: " + fechaEmision;
        return msg;
    }
}

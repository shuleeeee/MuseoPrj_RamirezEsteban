import logicaNegocios.Persona;
import logicaNegocios.BoletoMuseo;
import logicaNegocios.VentaDelDia;

/**
 * Implementa un ejemplo de la lógica implementada para la venta de boletos.
 * 
 * @author Esteban Ramírez Arrieta
 * @version 1.0
 */
public class PrincipalMuseo {
    /**
     * Método principal que se ejecuta al iniciar
     */
    public static void main(String[] args) {
        /**
         * Atributos de las instancias de personas.
         */
        Persona a, b, c;
        a = new Persona("Nicolás Maduro", "666-6");
        b = new Persona("Donald Trump", "333-3");
        c = new Persona("Claudia Sheinbaum", "777-7");
        
        /**
         * Atributos de las instancias de boletos.
         */
        BoletoMuseo b1, b2, b3;
        b1 = new BoletoMuseo(4500.0);
        b2 = new BoletoMuseo(6000.0);
        b3 = new BoletoMuseo(5800.0);
        
        /**
         * Atributo de la instancia de venta del día
         */
        VentaDelDia vd;
        vd = new VentaDelDia();
        
        //Asignación de boletos
        a.asignarBoleto(b1);
        System.out.println("Detalle del primer objeto Persona: " + a.toString());
        
        vd.registrarVentaBoleto(b1);
        
        b.asignarBoleto(b2);
        System.out.println("Detalle del segundo objeto Persona: " + b.toString());
        
        vd.registrarVentaBoleto(b2);
        
        c.asignarBoleto(b3);
        System.out.println("Detalle del tercer objeto Persona: " + c.toString());
        
        vd.registrarVentaBoleto(b3);
        
        //Imprimir resultados
        System.out.println("Contador global de boletos creados: " + BoletoMuseo.getContador());
        System.out.println("Detalle de la Venta Del Día: " + vd.toString());
    }
}
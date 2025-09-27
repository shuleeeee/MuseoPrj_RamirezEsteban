package logicaNegocios;


/**
 * Clase que representa a una persona y su compra de boletos
 * 
 * @author Esteban Ramirez Arrieta
 * @version 1.0
 */
public class Persona {
    /**
     * Nombre de la persona
     */
    private String nombre;
    
    /**
     * Numero de cédula
     */
    private String identificacion;
    
    /**
     * Instancia del boleto
     */
    private BoletoMuseo miBoleto;
    
    /**
     * Crea una nueva instancia de persona con nombre e identificación.
     * 
     * @param nombre el nombre de la persona
     * @param ident el número de identificacion
     */
    public Persona(String nombre, String ident) {
        this(nombre);
        identificacion = ident;
    }
    
    /**
     * Crea una nueva instancia de persona con nombre.
     * 
     * @param nombre el nombre de la persona
     */
    public Persona(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Modifica el número de identificación.
     * 
     * @param pIdentificacion el nuevo numero de identificación
     */
    public void setIdentificacion(String pIdentificacion) {
        identificacion = pIdentificacion;
    }
    
    /**
     * Asigna una instancia de boletoMuseo a la persona.
     * 
     * @param pMiBoleto instancia de BoletoMuseo
     */
    public void asignarBoleto(BoletoMuseo pMiBoleto) {
        miBoleto = pMiBoleto;
    }
    
    /**
     * Consulta el número de boleto asignado.
     * 
     * @return el número del boleto asignado
     */
    public int consultarMiNumeroDeBoleto() {
        return miBoleto.getNumeroBoleto();
    }
    
    /**
     * Muestra un mensaje con los detalles de la persona
     * 
     * @return los detalles de la persona
     */
    public String toString() {
        String msg = "Persona\n";
        msg += "  Nombre: " + nombre + "\n";
        msg += "  Identificacion: " + identificacion + "\n";
        if (miBoleto != null) {
            msg += "  Boleto asignado: #" + miBoleto.getNumeroBoleto() + "\n";
        } else {
            msg += "  Boleto asignado: (ninguno)\n";
        }
        return msg;
    }
}
package pe.edu.upeu.model;

import pe.edu.upeu.enums.EstatusProveedor;

/**
 * Clase Proveedor que hereda de la clase abstracta Persona.
 * Demuestra los conceptos de Herencia y Encapsulamiento.
 */
public class Proveedor extends Persona {
    
    // Atributos específicos del Proveedor
    private String rfc;
    private String giro;
    
    // Uso de un Enum para restringir los valores posibles del estado
    private EstatusProveedor estatus;

    /**
     * Constructor por defecto.
     * Llama implícitamente al constructor de la clase padre (Persona).
     */
    public Proveedor() {
        super(); // Llamada al constructor de Persona
        this.estatus = EstatusProveedor.ACTIVO; // Por defecto lo iniciamos activo
    }

    /**
     * Constructor con todos los parámetros.
     * Utiliza super() para inicializar los atributos de la superclase (Persona).
     */
    public Proveedor(String nombre, String rfc, String giro, String telefono, String correo, EstatusProveedor estatus) {
        super(nombre, telefono, correo); // Enviamos atributos a la clase padre
        this.rfc = rfc;
        this.giro = giro;
        this.estatus = estatus;
    }

    // Getters y Setters específicos de Proveedor
    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getGiro() {
        return giro;
    }

    public void setGiro(String giro) {
        this.giro = giro;
    }

    public EstatusProveedor getEstatus() {
        return estatus;
    }

    public void setEstatus(EstatusProveedor estatus) {
        this.estatus = estatus;
    }
    
    // Propiedad calculada para la columna en TableView si se requiere como String
    // Aunque a veces JavaFX permite usar Enum directo con lambdas.
    public String getEstadoNombre() {
        return this.estatus != null ? this.estatus.name() : "";
    }

    /**
     * Método que demuestra funcionalidad de la clase, validando su estado.
     * @throws Exception Si hay algún campo inconsistente y vital faltante
     */
    public void validar() throws Exception {
        if (getNombre() == null || getNombre().trim().isEmpty()) {
            throw new Exception("La Razón Social (Nombre) no puede estar vacía.");
        }
        if (rfc == null || rfc.trim().isEmpty()) {
            throw new Exception("El RFC no puede estar vacío.");
        }
        if (getCorreo() != null && !getCorreo().isEmpty() && !getCorreo().contains("@")) {
            throw new Exception("El correo electrónico no tiene un formato válido (debe contener '@').");
        }
    }

    @Override
    public String toString() {
        return "Proveedor{" +
                "id='" + getId() + '\'' +
                ", nombre='" + getNombre() + '\'' +
                ", rfc='" + rfc + '\'' +
                ", giro='" + giro + '\'' +
                ", telefono='" + getTelefono() + '\'' +
                ", correo='" + getCorreo() + '\'' +
                ", estatus=" + estatus +
                '}';
    }
}

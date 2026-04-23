package pe.edu.upeu.model;

import java.util.UUID;

/**
 * Clase base (superclase) que representa a una Persona.
 * Es abstracta porque no queremos instanciar "Personas" genéricas,
 * sino objetos específicos como un "Proveedor".
 * Aplica los conceptos de Herencia y Abstracción.
 */
public abstract class Persona {
    // Encapsulamiento: atributos con modificador de acceso protegido/privado
    // protected permite que las clases hijas accedan directamente, pero 
    // en POO es mejor private y usar getters/setters.
    private String id;
    private String nombre;
    private String telefono;
    private String correo;

    /**
     * Constructor por defecto. Genera un ID único automáticamente.
     */
    public Persona() {
        this.id = UUID.randomUUID().toString();
    }

    /**
     * Constructor con parámetros.
     */
    public Persona(String nombre, String telefono, String correo) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Getters y Setters (Encapsulamiento)
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}

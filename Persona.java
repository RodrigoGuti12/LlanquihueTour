package model;

/**
 * Clase base general que representa los datos comunes de cualquier
 * persona vinculada a Llanquihue Tour.
 * Aplica composición con la clase Direccion.
 */
public class Persona {

    private String    nombre;
    private String    rut;
    private String    correo;
    private String    telefono;
    private Direccion direccion;  // COMPOSICIÓN: Persona TIENE-UN Direccion

    // Constructor sin parámetros
    public Persona() {
        this.nombre    = "Sin nombre";
        this.rut       = "Sin RUT";
        this.correo    = "Sin correo";
        this.telefono  = "Sin teléfono";
        this.direccion = new Direccion();
    }

    // Constructor con parámetros
    public Persona(String nombre, String rut, String correo, String telefono, Direccion direccion) {
        this.nombre    = nombre;
        this.rut       = rut;
        this.correo    = correo;
        this.telefono  = telefono;
        this.direccion = direccion;
    }

    // Getters
    public String    getNombre()    { return nombre; }
    public String    getRut()       { return rut; }
    public String    getCorreo()    { return correo; }
    public String    getTelefono()  { return telefono; }
    public Direccion getDireccion() { return direccion; }

    // Setters
    public void setNombre(String nombre)        { this.nombre    = nombre; }
    public void setRut(String rut)              { this.rut       = rut; }
    public void setCorreo(String correo)        { this.correo    = correo; }
    public void setTelefono(String telefono)    { this.telefono  = telefono; }
    public void setDireccion(Direccion dir)     { this.direccion = dir; }

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='"   + nombre    + '\'' +
                ", rut='"    + rut       + '\'' +
                ", correo='" + correo    + '\'' +
                ", telefono='"+ telefono + '\'' +
                ", direccion=" + direccion +
                '}';
    }
}

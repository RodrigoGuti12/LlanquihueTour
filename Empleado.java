package model;

/**
 * Clase hija que representa a un Empleado de Llanquihue Tour.
 * HERENCIA: Empleado ES-UN Persona.
 * Agrega atributos propios: cargo y sueldoBase.
 */
public class Empleado extends Persona {

    private String cargo;
    private double sueldoBase;

    // Constructor sin parámetros
    public Empleado() {
        super();
        this.cargo      = "Sin cargo";
        this.sueldoBase = 0.0;
    }

    // Constructor con parámetros
    public Empleado(String nombre, String rut, String correo,
                    String telefono, Direccion direccion,
                    String cargo, double sueldoBase) {
        super(nombre, rut, correo, telefono, direccion);  // llama al constructor de Persona
        this.cargo      = cargo;
        this.sueldoBase = sueldoBase;
    }

    // Getters
    public String getCargo()      { return cargo; }
    public double getSueldoBase() { return sueldoBase; }

    // Setters
    public void setCargo(String cargo)          { this.cargo      = cargo; }
    public void setSueldoBase(double sueldo)    { this.sueldoBase = sueldo; }

    @Override
    public String toString() {
        return "Empleado{" +
                "nombre='"     + getNombre()    + '\'' +
                ", rut='"      + getRut()       + '\'' +
                ", correo='"   + getCorreo()    + '\'' +
                ", telefono='" + getTelefono()  + '\'' +
                ", direccion=" + getDireccion() +
                ", cargo='"    + cargo          + '\'' +
                ", sueldoBase="+ sueldoBase     +
                '}';
    }
}

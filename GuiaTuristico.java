package model;

/**
 * Clase hija que representa a un Guía Turístico de Llanquihue Tour.
 * HERENCIA: GuiaTuristico ES-UN Persona.
 * Agrega atributos propios: especialidad y aniosExperiencia.
 */
public class GuiaTuristico extends Persona {

    private String especialidad;
    private int    aniosExperiencia;

    // Constructor sin parámetros
    public GuiaTuristico() {
        super();
        this.especialidad      = "Sin especialidad";
        this.aniosExperiencia  = 0;
    }

    // Constructor con parámetros
    public GuiaTuristico(String nombre, String rut, String correo,
                         String telefono, Direccion direccion,
                         String especialidad, int aniosExperiencia) {
        super(nombre, rut, correo, telefono, direccion);  // llama al constructor de Persona
        this.especialidad     = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    // Getters
    public String getEspecialidad()      { return especialidad; }
    public int    getAniosExperiencia()  { return aniosExperiencia; }

    // Setters
    public void setEspecialidad(String especialidad)       { this.especialidad     = especialidad; }
    public void setAniosExperiencia(int aniosExperiencia)  { this.aniosExperiencia = aniosExperiencia; }

    @Override
    public String toString() {
        return "GuiaTuristico{" +
                "nombre='"            + getNombre()         + '\'' +
                ", rut='"             + getRut()            + '\'' +
                ", correo='"          + getCorreo()         + '\'' +
                ", telefono='"        + getTelefono()       + '\'' +
                ", direccion="        + getDireccion()      +
                ", especialidad='"    + especialidad        + '\'' +
                ", aniosExperiencia=" + aniosExperiencia    +
                '}';
    }
}

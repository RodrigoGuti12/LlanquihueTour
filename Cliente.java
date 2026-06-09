package model;

/**
 * Clase hija que representa a un Cliente de Llanquihue Tour.
 * HERENCIA: Cliente ES-UN Persona.
 * Agrega atributos propios: preferenciaTour y clienteVip.
 */
public class Cliente extends Persona {

    private String  preferenciaTour;
    private boolean clienteVip;

    // Constructor sin parámetros
    public Cliente() {
        super();
        this.preferenciaTour = "Sin preferencia";
        this.clienteVip      = false;
    }

    // Constructor con parámetros
    public Cliente(String nombre, String rut, String correo,
                   String telefono, Direccion direccion,
                   String preferenciaTour, boolean clienteVip) {
        super(nombre, rut, correo, telefono, direccion);  // llama al constructor de Persona
        this.preferenciaTour = preferenciaTour;
        this.clienteVip      = clienteVip;
    }

    // Getters
    public String  getPreferenciaTour() { return preferenciaTour; }
    public boolean isClienteVip()       { return clienteVip; }

    // Setters
    public void setPreferenciaTour(String pref)  { this.preferenciaTour = pref; }
    public void setClienteVip(boolean vip)       { this.clienteVip      = vip; }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='"          + getNombre()       + '\'' +
                ", rut='"           + getRut()          + '\'' +
                ", correo='"        + getCorreo()       + '\'' +
                ", telefono='"      + getTelefono()     + '\'' +
                ", direccion="      + getDireccion()    +
                ", preferenciaTour='"+ preferenciaTour  + '\'' +
                ", clienteVip="     + clienteVip        +
                '}';
    }
}

package app;

import model.Cliente;
import model.Direccion;
import model.Empleado;
import model.GuiaTuristico;

/**
 * Clase principal del sistema Llanquihue Tour.
 * Instancia objetos de las clases diseñadas y valida las relaciones
 * de composición y herencia mediante salida por consola.
 *
 * Curso : PRY2202 - Desarrollo Orientado a Objetos I
 * Semana: 3 - Actividad Sumativa
 * Caso  : Llanquihue Tour
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=======================================================");
        System.out.println("   SISTEMA LLANQUIHUE TOUR - Semana 3 Sumativa         ");
        System.out.println("=======================================================\n");

        // -----------------------------------------------------------------------
        // OBJETO 1: GuiaTuristico
        // Relaciones demostradas:
        //   - COMPOSICIÓN  : GuiaTuristico TIENE-UN Direccion
        //   - HERENCIA     : GuiaTuristico ES-UN Persona
        // -----------------------------------------------------------------------
        Direccion dirGuia = new Direccion("Calle Los Pinos", 123, "Llanquihue", "Los Lagos");

        GuiaTuristico guia = new GuiaTuristico(
                "Juan Pérez",
                "12.345.678-9",
                "juan.perez@llanquihuetour.cl",
                "+56 9 8765 4321",
                dirGuia,
                "Turismo Lacustre y Volcánico",
                8
        );

        System.out.println("--- GUÍA TURÍSTICO ---");
        System.out.println(guia);
        System.out.println();

        // -----------------------------------------------------------------------
        // OBJETO 2: Empleado
        // Relaciones demostradas:
        //   - COMPOSICIÓN  : Empleado TIENE-UN Direccion
        //   - HERENCIA     : Empleado ES-UN Persona
        // -----------------------------------------------------------------------
        Direccion dirEmpleado = new Direccion("Avenida Costanera", 456, "Puerto Montt", "Los Lagos");

        Empleado empleado = new Empleado(
                "María González",
                "9.876.543-2",
                "maria.gonzalez@llanquihuetour.cl",
                "+56 9 1234 5678",
                dirEmpleado,
                "Coordinadora de Operaciones",
                850000.0
        );

        System.out.println("--- EMPLEADO ---");
        System.out.println(empleado);
        System.out.println();

        // -----------------------------------------------------------------------
        // OBJETO 3: Cliente
        // Relaciones demostradas:
        //   - COMPOSICIÓN  : Cliente TIENE-UN Direccion
        //   - HERENCIA     : Cliente ES-UN Persona
        // -----------------------------------------------------------------------
        Direccion dirCliente = new Direccion("Pasaje Las Flores", 789, "Santiago", "Metropolitana");

        Cliente cliente = new Cliente(
                "Carlos Ramírez",
                "15.432.100-K",
                "carlos.ramirez@gmail.com",
                "+56 9 5555 7777",
                dirCliente,
                "Trekking y avistamiento de volcanes",
                true
        );

        System.out.println("--- CLIENTE ---");
        System.out.println(cliente);
        System.out.println();

        // -----------------------------------------------------------------------
        // OBJETO 4: GuiaTuristico creado con constructor sin parámetros
        // Luego se asignan valores mediante setters
        // -----------------------------------------------------------------------
        GuiaTuristico guia2 = new GuiaTuristico();
        guia2.setNombre("Ana Torres");
        guia2.setRut("16.111.222-3");
        guia2.setCorreo("ana.torres@llanquihuetour.cl");
        guia2.setTelefono("+56 9 9999 0000");
        guia2.setDireccion(new Direccion("Calle del Lago", 10, "Frutillar", "Los Lagos"));
        guia2.setEspecialidad("Turismo Cultural y Gastronómico");
        guia2.setAniosExperiencia(3);

        System.out.println("--- GUÍA TURÍSTICO 2 (vía setters) ---");
        System.out.println(guia2);
        System.out.println();

        // -----------------------------------------------------------------------
        // Acceso a datos individuales mediante getters (prueba de encapsulamiento)
        // -----------------------------------------------------------------------
        System.out.println("=======================================================");
        System.out.println("   VERIFICACIÓN DE GETTERS Y ENCAPSULAMIENTO           ");
        System.out.println("=======================================================");
        System.out.println("Nombre del guía  : " + guia.getNombre());
        System.out.println("Especialidad     : " + guia.getEspecialidad());
        System.out.println("Ciudad del guía  : " + guia.getDireccion().getCiudad());
        System.out.println("Cargo empleada   : " + empleado.getCargo());
        System.out.println("Cliente VIP      : " + cliente.isClienteVip());
        System.out.println("Preferencia tour : " + cliente.getPreferenciaTour());
        System.out.println();

        System.out.println("=======================================================");
        System.out.println("   FIN DE EJECUCIÓN - Sistema Llanquihue Tour          ");
        System.out.println("=======================================================");
    }
}

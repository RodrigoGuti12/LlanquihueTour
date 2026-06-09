# Sistema Llanquihue Tour — PRY2202 Semana 3

## Descripción

Sistema orientado a objetos desarrollado en Java para la agencia de turismo **Llanquihue Tour**, ubicada en la Región de Los Lagos. El proyecto modela las personas vinculadas a la operación de la agencia (guías turísticos, empleados y clientes), aplicando los principios fundamentales de la Programación Orientada a Objetos: encapsulamiento, composición y herencia.

---

## Estructura del Proyecto

```
LlanquihueTour/
└── src/
    ├── model/
    │   ├── Direccion.java       ← Clase de composición (datos de ubicación)
    │   ├── Persona.java         ← Clase base general (superclase)
    │   ├── GuiaTuristico.java   ← Clase hija (hereda de Persona)
    │   ├── Empleado.java        ← Clase hija (hereda de Persona)
    │   └── Cliente.java         ← Clase hija (hereda de Persona)
    └── app/
        └── Main.java            ← Punto de entrada del programa
```

---

## Clases Implementadas

### `Direccion` (Composición)
Representa los datos de ubicación física. Es utilizada como atributo dentro de `Persona`.
- **Atributos:** `calle`, `numero`, `ciudad`, `region`
- **Relación:** Es usada por composición (Persona **TIENE-UN** Direccion)

### `Persona` (Clase Base)
Clase general que centraliza los datos comunes de cualquier persona vinculada a la agencia.
- **Atributos:** `nombre`, `rut`, `correo`, `telefono`, `direccion`
- **Relación:** Clase padre de `GuiaTuristico`, `Empleado` y `Cliente`

### `GuiaTuristico` (Herencia)
Representa a un guía turístico de la agencia.
- **Hereda de:** `Persona`
- **Atributos propios:** `especialidad`, `aniosExperiencia`
- **Relación:** GuiaTuristico **ES-UN** Persona

### `Empleado` (Herencia)
Representa a un empleado de la agencia.
- **Hereda de:** `Persona`
- **Atributos propios:** `cargo`, `sueldoBase`
- **Relación:** Empleado **ES-UN** Persona

### `Cliente` (Herencia)
Representa a un cliente de Llanquihue Tour.
- **Hereda de:** `Persona`
- **Atributos propios:** `preferenciaTour`, `clienteVip`
- **Relación:** Cliente **ES-UN** Persona

---

## Diagrama de Relaciones

```
           Direccion
               ▲
         (Composición)
               |
            Persona   ← clase base general 
           /   |  \
          /    |   \
GuiaTuristico Empleado Cliente   ← herencia (extends Persona)
```

---

## Cómo ejecutar el proyecto en IntelliJ IDEA

1. Abrir IntelliJ IDEA.
2. Seleccionar **File → Open** y abrir la carpeta `LlanquihueTour`.
3. Marcar la carpeta `src` como **Sources Root** (clic derecho → Mark Directory As → Sources Root).
4. Abrir `src/app/Main.java`.
5. Hacer clic en el botón **Run** (triángulo verde) o presionar `Shift + F10`.

---

## Buenas Prácticas Aplicadas

- Todos los atributos son `private` (encapsulamiento estricto).
- Cada clase cuenta con constructor sin parámetros y constructor con parámetros.
- Todos los atributos tienen sus respectivos `getters` y `setters`.
- El método `toString()` está sobrescrito en todas las clases.
- El proyecto está organizado en paquetes `model` y `app`.
- La herencia se aplica correctamente usando `extends` y `super`.
- La composición se aplica en la relación `Persona` → `Direccion`.

---

## Autor

**Nombre:** Rodrigo Gutiérrez  
**Curso:** PRY2202 — Desarrollo Orientado a Objetos I  
**Semana:** 3 — Actividad Sumativa  
**Docente:** Francesco Tossi Brante

package modelo;
import util.ValidacionException;

public class Persona {

    private String nombre;
    private String email;
    private String telefono;
    private String descripcion;

    public Persona(String nombre, String email, String telefono, String descripcion)
            throws ValidacionException {

        if (nombre == null || nombre.isEmpty()) {
            throw new ValidacionException("El nombre no puede estar vacío");
        }
        if (email == null || !email.contains("@")) {
            throw new ValidacionException("Email inválido");
        }
        if (telefono == null || telefono.isEmpty()) {
            throw new ValidacionException("El teléfono no puede estar vacío");
        }

        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre +
                "\nEmail: " + email +
                "\nTeléfono: " + telefono +
                "\nDescripción:\n" + descripcion +
                "\n------------------------------\n";
    }
}

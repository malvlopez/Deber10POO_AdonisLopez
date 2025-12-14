package controlador;

import modelo.Persona;
import util.ArchivoTexto;
import util.ValidacionException;
import java.io.IOException;

public class HojaVidaController {

    public void guardarDatos(String nombre, String email, String telefono, String descripcion)
            throws ValidacionException, IOException {

        Persona persona = new Persona(nombre, email, telefono, descripcion);
        ArchivoTexto.guardar(persona);
    }
}

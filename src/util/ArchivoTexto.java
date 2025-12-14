package util;

import java.io.FileWriter;
import java.io.IOException;
import modelo.Persona;

public class ArchivoTexto {

    public static void guardar(Persona persona) throws IOException {
        try (FileWriter fw = new FileWriter("hoja_vida.txt", true)) {
            fw.write(persona.toString());
        }
    }
}

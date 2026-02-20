package persistencia;

import clases.Portafolio;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class PersistenciaLectura {
    public static Portafolio  leer(String archivo) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            Portafolio p = (Portafolio) ois.readObject();
            System.out.println("Portafolio leido en: " + p);
            return p;
        }  catch (Exception e) {
            System.err.println("Error al leer el archivo " + e.getMessage());
            return null;
        }
    }
}

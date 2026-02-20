package persistencia;

import clases.Portafolio;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Persistencia {
    public static void guardar (String archivo, Portafolio p){
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(p);
            oos.writeObject(p);
            System.out.println("Portafolio guardado en: " + archivo);
        }   catch (Exception e) {
            System.err.println("Error al guardar el archivo " + e.getMessage());

        }
    }
}

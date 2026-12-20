package cl.llanquihuetour.data;

import cl.llanquihuetour.model.ColaboradorExterno;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class GestorColaboradores {
    public List<ColaboradorExterno> cargarColaboradores(Path rutaArchivo) throws IOException {
        List<ColaboradorExterno> listaColaboradores = new ArrayList<>();
        List<String> filas = Files.readAllLines(rutaArchivo, StandardCharsets.UTF_8);
        for (int i=1; i<filas.size();i++) {
            String[] datos = filas.get(i).split(";", -1);
            try {
                if(datos.length != 4) throw new IllegalArgumentException("Cantidad de columnas no corresponde.");
                listaColaboradores.add(new ColaboradorExterno(datos[0].trim(), datos[1].trim(), datos[2].trim(), datos[3].trim()));
            } catch (IllegalArgumentException error) {
                System.out.println("[COLABORADORES] Fila " + (i + 1) + " ignorada: " + error.getMessage());
            }
        }
        return listaColaboradores;
    }
}

package chato751420.tfg.evominx.conectoma;

import tools.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;

@Service
public class CargadorConectomaJanelia {

    private final ObjectMapper mapeadorJson;

    public CargadorConectomaJanelia(ObjectMapper mapeadorJson) {
        this.mapeadorJson = mapeadorJson;
    }

    public ConectomaDatos cargarDesdeRecurso(String rutaArchivoJson) throws IOException {
        ClassPathResource recurso = new ClassPathResource(rutaArchivoJson);
        try (InputStream flujoEntrada = recurso.getInputStream()) {
            return mapeadorJson.readValue(flujoEntrada, ConectomaDatos.class);
        }
    }

    public ConectomaDatos cargarDesdeJson(String contenidoJson) throws IOException {
        return mapeadorJson.readValue(contenidoJson, ConectomaDatos.class);
    }
}

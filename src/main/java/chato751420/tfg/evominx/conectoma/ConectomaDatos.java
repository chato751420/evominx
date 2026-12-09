package chato751420.tfg.evominx.conectoma;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ConectomaDatos {

    private List<Neurona> neuronas = new ArrayList<>();
    private List<Sinapsis> sinapsis = new ArrayList<>();

    public ConectomaDatos() {
    }

    public List<Neurona> getNeuronas() {
        return neuronas;
    }

    public void setNeuronas(List<Neurona> neuronas) {
        this.neuronas = neuronas;
    }

    public List<Sinapsis> getSinapsis() {
        return sinapsis;
    }

    public void setSinapsis(List<Sinapsis> sinapsis) {
        this.sinapsis = sinapsis;
    }
}
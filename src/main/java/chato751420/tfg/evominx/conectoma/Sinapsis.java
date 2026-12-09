package chato751420.tfg.evominx.conectoma;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Sinapsis {

    private long idNeuronaOrigen;
    private long idNeuronaDestino;
    private double pesoSinaptico;

    public Sinapsis() {
    }

    public Sinapsis(long idNeuronaOrigen, long idNeuronaDestino, double pesoSinaptico) {
        this.idNeuronaOrigen = idNeuronaOrigen;
        this.idNeuronaDestino = idNeuronaDestino;
        this.pesoSinaptico = pesoSinaptico;
    }

    public long getIdNeuronaOrigen() {
        return idNeuronaOrigen;
    }

    public void setIdNeuronaOrigen(long idNeuronaOrigen) {
        this.idNeuronaOrigen = idNeuronaOrigen;
    }

    public long getIdNeuronaDestino() {
        return idNeuronaDestino;
    }

    public void setIdNeuronaDestino(long idNeuronaDestino) {
        this.idNeuronaDestino = idNeuronaDestino;
    }

    public double getPesoSinaptico() {
        return pesoSinaptico;
    }

    public void setPesoSinaptico(double pesoSinaptico) {
        this.pesoSinaptico = pesoSinaptico;
    }
}

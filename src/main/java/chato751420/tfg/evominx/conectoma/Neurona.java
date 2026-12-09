package chato751420.tfg.evominx.conectoma;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Neurona {

    private long id;
    private String tipo;
    private double potencialMembrana;
    private double potencialReposo = -70.0;
    private double umbralDisparo = -55.0;
    private boolean disparada;

    public Neurona() {
        this.potencialMembrana = this.potencialReposo;
    }

    public Neurona(long id, String tipo) {
        this.id = id;
        this.tipo = tipo;
        this.potencialMembrana = this.potencialReposo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPotencialMembrana() {
        return potencialMembrana;
    }

    public void setPotencialMembrana(double potencialMembrana) {
        this.potencialMembrana = potencialMembrana;
    }

    public double getPotencialReposo() {
        return potencialReposo;
    }

    public void setPotencialReposo(double potencialReposo) {
        this.potencialReposo = potencialReposo;
    }

    public double getUmbralDisparo() {
        return umbralDisparo;
    }

    public void setUmbralDisparo(double umbralDisparo) {
        this.umbralDisparo = umbralDisparo;
    }

    public boolean isDisparada() {
        return disparada;
    }

    public void setDisparada(boolean disparada) {
        this.disparada = disparada;
    }
}
package chato751420.tfg.evominx.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "estadisticas")
public class Estadistica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "partida_id", unique = true)
    private Partida partida;

    private int generacionesCompletadas;
    private int moscasNacidas;
    private int moscasFallecidas;
    private double puntuacionMaxima;

    public Estadistica() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Partida getPartida() {
        return partida;
    }

    public void setPartida(Partida partida) {
        this.partida = partida;
    }

    public int getGeneracionesCompletadas() {
        return generacionesCompletadas;
    }

    public void setGeneracionesCompletadas(int generacionesCompletadas) {
        this.generacionesCompletadas = generacionesCompletadas;
    }

    public int getMoscasNacidas() {
        return moscasNacidas;
    }

    public void setMoscasNacidas(int moscasNacidas) {
        this.moscasNacidas = moscasNacidas;
    }

    public int getMoscasFallecidas() {
        return moscasFallecidas;
    }

    public void setMoscasFallecidas(int moscasFallecidas) {
        this.moscasFallecidas = moscasFallecidas;
    }

    public double getPuntuacionMaxima() {
        return puntuacionMaxima;
    }

    public void setPuntuacionMaxima(double puntuacionMaxima) {
        this.puntuacionMaxima = puntuacionMaxima;
    }
}
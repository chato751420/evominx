package chato751420.tfg.evominx.dto;

import java.util.List;

public class EstadoSimulacionDto {

    //Global
    private List<AgenteDto> agentes;

    private long tick;
    private boolean enPausa = false;
    private int velocidad;

    //Lider
    private List<Double> liderV;


    public List<AgenteDto> getAgentes() {
        return agentes;
    }

    public void setAgentes(List<AgenteDto> agentes) {
        this.agentes = agentes;
    }

    public long getTick() {
        return tick;
    }

    public void setTick(long tick) {
        this.tick = tick;
    }

    public boolean isEnPausa() {
        return enPausa;
    }

    public void setEnPausa(boolean enPausa) {
        this.enPausa = enPausa;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public List<Double> getLiderV() {
        return liderV;
    }

    public void setLiderV(List<Double> liderV) {
        this.liderV = liderV;
    }
}

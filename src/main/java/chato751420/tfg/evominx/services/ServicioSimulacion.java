package chato751420.tfg.evominx.services;

import chato751420.tfg.evominx.dto.AgenteDto;
import chato751420.tfg.evominx.dto.EstadoSimulacionDto;
import chato751420.tfg.evominx.websocket.ManejadorWebSocket;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class ServicioSimulacion {

    private final ManejadorWebSocket manejadorWebSocket;

    public ServicioSimulacion(ManejadorWebSocket manejadorWebSocket) {
        this.manejadorWebSocket = manejadorWebSocket;
    }

    @Scheduled(fixedRate = 50)
    public void sim(int velocidad, boolean enPausa) {

        EstadoSimulacionDto estadoSim = new EstadoSimulacionDto();
        estadoSim.setEnPausa(enPausa);
        estadoSim.setVelocidad(velocidad);

        if (!manejadorWebSocket.isEnPausa()) {

            estadoSim.getAgentes().forEach(agenteDto -> {
                //Simular acciones agentes en 3 ticks
            });

        }


        //montar el JSON
        //manejadorWebSocket.recorrerSesionesActivas(String estado);


    }

}

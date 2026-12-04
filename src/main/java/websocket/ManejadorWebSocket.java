package websocket;

import com.sun.source.doctree.TextTree;
import fisica.Obstaculo;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
@Component
public class ManejadorWebSocket extends TextWebSocketHandler {

    private final List<WebSocketSession> sesionesActivas = new CopyOnWriteArrayList<>();
    private final Queue<String> colaOrdenesLaboratorio = new ConcurrentLinkedQueue<>();

    private final List<Obstaculo> obstaculos = new CopyOnWriteArrayList<>();
    private final List<Integer> cepasElegidas = new CopyOnWriteArrayList<>(Arrays.asList(0, 1, 2));

    private int velocidadSimulacion = 1;
    private boolean enPausa = true;
    private String modoJuego = "SANDBOX";
    private int moscaInspeccionada = -1;

    private boolean solicitarNuevaPartida = false;
    private Integer moscaAPremiar = null;
    private Integer moscaAMutar = null;
    private Integer moscaAClonar = null;

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sesionesActivas.add(session);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sesionesActivas.remove(session);
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {

        String texto = message.getPayload();

        if(texto.startsWith("MODO:")){
            this.modoJuego = texto.split(":")[1];
            this.enPausa = true;
            this.solicitarNuevaPartida = true;
        } else if(texto.startsWith("VELOCIDAD:")){
            velocidadSimulacion = Integer.parseInt(texto.split(":")[1]);
        } else if (texto.startsWith("PAUSA:TOGGLE")){
            enPausa = !enPausa;
        } else if (texto.equals("NUEVA_PARTIDA")){
            enPausa = true;
            solicitarNuevaPartida = true;
        }

    }
}

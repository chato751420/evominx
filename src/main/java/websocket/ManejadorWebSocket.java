package websocket;

import com.sun.source.doctree.TextTree;
import fisica.Obstaculo;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

public class ManejadorWebSocket extends TextWebSocketHandler {

    private final List<WebSocketSession> sesionesActivas = new CopyOnWriteArrayList<>();
    private final List<Obstaculo> obstaculos = new CopyOnWriteArrayList<>();
    private final Random random = new Random();

    private Double destinoX =  null;
    private Double destinoY = null;
    private int velocidadSimulacion = 1;



}

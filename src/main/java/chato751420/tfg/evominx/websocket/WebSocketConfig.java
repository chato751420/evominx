package chato751420.tfg.evominx.websocket;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final ManejadorWebSocket manejadorWebSocket;

    public WebSocketConfig(ManejadorWebSocket manejadorWebSocket) {
        this.manejadorWebSocket = manejadorWebSocket;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registro) {
        registro.addHandler(manejadorWebSocket, "/ws").setAllowedOrigins("*");
    }
}
package com.example.websockets.configuraciones;

import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/*
    Existen dos implementaciones de WebSocketHandler:
    TextWebSocketHandler o BinaryWebSocketHandler
    Este controlador se debe asignar a una URL especifica registrandose en una clase @Configuration  WebSocketConfigurer
    pero antes debemos crear un bean que devuelva una instancia de esta clase de controlador

    Cuando usamos WebSocketHandler directamente en lugar de mediante mensajeria STOMP, la aplicacion debe
    sincronizar el envio de mensajes, ya que la sesion Websocket estandar no permite el envio concurrente
 */
public class MyHandler extends TextWebSocketHandler {

    private final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.put(session.getId(), session);

        broadcastMessage("User " + session.getId() + " has joined.");
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message){

    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sessions.remove(session.getId());

        broadcastMessage("User " + session.getId() + " has left.");
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
    }

    private void broadcastMessage(String message) {
        sessions.values().forEach(session -> {
            try {
                session.sendMessage(new TextMessage(message));
            } catch (IOException e) {

                sessions.remove(session.getId());
            }
        });
    }
}

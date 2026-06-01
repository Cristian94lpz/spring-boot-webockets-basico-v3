package com.example.websockets.configuraciones;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.util.concurrent.ListenableFuture;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.WebSocketHttpHeaders;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;

import java.net.URI;
import java.util.concurrent.CompletableFuture;

/*
    Test integracion
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class MyHandlerTestIN {

    @Autowired
    private StandardWebSocketClient webSocketClient;

    @Autowired
    private WebSocketHandler myHandler;

    @LocalServerPort
    private int port;

    @Test
    public void testWebSocketConnection() {
        WebSocketHttpHeaders headers = new WebSocketHttpHeaders();


        URI uri = URI.create("ws://localhost:" + port + "/ws");
        CompletableFuture<WebSocketSession> future =
                this.webSocketClient.execute(myHandler, headers, uri);


    }
}

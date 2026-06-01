package com.example.websockets.configuraciones;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;

import static org.mockito.Mockito.mock;

@SpringBootTest
public class MyHandlerTest {

    @Autowired
    private MyHandler myHandler;

    @Test
    public void testHandleTextMessage() {
        WebSocketSession session = mock(WebSocketSession.class);
        TextMessage message = new TextMessage("Test message");
        myHandler.handleTextMessage(session, message);


    }
}

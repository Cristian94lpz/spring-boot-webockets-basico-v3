package com.example.websockets.configuraciones;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;
import org.springframework.web.socket.server.standard.ServletServerContainerFactoryBean;
import org.springframework.web.socket.server.support.HttpSessionHandshakeInterceptor;


@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketConfigurer {

    /*
        Podemos registrar el controlador bean MyHandler y mapearlo a la URL /myHandler

        Cuando el frontend se conecta, el navegador envía una solicitud HTTP normal con una cabecera
        que pide cambiar el protocolo a WebSocket. Esto se llama handshake. Incluye cabeceras como
        Upgrade: websocket y Connection: Upgrade El servidor examina esa solicitud, comprueba que sea válida
        y responde con una 101 Switching Protocols respuesta. En ese momento, la conexión HTTP se convierte
        en una sesión WebSocket.

        A partir de ese momento, ambas partes se conectan a través de un único canal que permite el intercambio
        bidireccional de texto o datos binarios.

        La forma mas sencilla de personalizar la solicitud inicial del protocolo de enlace HTTP Websocket es
        mediante un HandshakeInterceptor, que expone metodos para antes y despues del protocolo de enlace.
        El HttpSessionHandshakeInterceptor permite pasar atributos de sesion HTTP a la sesion Websocket. Podemos
        tener acceso a los atributos a traves de WebSocketSession.getAttributes()
    */
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        /*
            El comportamiento predeterminado para Websocket y SockJS es aceptar solicitudes del mismo origen.

            Si esta habilitado SockJS, este se usa cuando no es posible el uso del protocolo Websocket.
            SockJS intenta emular Websocket y si no es posible utiliza alternativas a Websocket. Esta integracion
            se hace sin tener que cambiar el codigo. Se puede habilitar SockJS con el metodo withSockJS()
        */
        registry.addHandler(myHandler(), "/myHandler").setAllowedOrigins("http://localhost")
        .addInterceptors(new HttpSessionHandshakeInterceptor());//.withSockJS();
    }

    @Bean
    public WebSocketHandler myHandler() {
        return new MyHandler();
    }

    /*
        Cada motor WebSocket subyacente expone propiedades de configuración que controlan las
        características de ejecución, como el tamaño del búfer de mensajes, el tiempo de espera
         por inactividad, entre otras. Para Tomcat, Wildfly y GlassFish puede usar
         ServletServerContainerFactoryBean para este cometido.
     */
    @Bean
    public ServletServerContainerFactoryBean createWebSocketContainer() {
        ServletServerContainerFactoryBean container = new ServletServerContainerFactoryBean();
        container.setMaxTextMessageBufferSize(8192);
        container.setMaxBinaryMessageBufferSize(8192);
        return container;
    }
}

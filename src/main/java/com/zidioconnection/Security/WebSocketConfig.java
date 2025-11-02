package com.zidioconnection.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

import com.zidioconnection.Service.ChatSupportService;

@Configuration
@EnableWebSocketMessageBroker

public class WebSocketConfig implements WebSocketMessageBrokerConfigurer
{
@Autowired
private ChatSupportService chatSupportservice;

public WebSocketConfig(ChatSupportService chatSupportService) {
	this.chatSupportservice=chatSupportService;
}

	public void registerStampEndpoints(StompEndpointRegistry register) {
	chatSupportservice.logconnection("Registration STOMP Endpoint..");
		register.addEndpoint("/WS-chat").setAllowedOriginPatterns("*").withSockJS();
	}
	public void configureMessageBroker(MessageBrokerRegistry register) {
		chatSupportservice.logconnection("Configuring Message Broker..");
		register.enableSimpleBroker("/topic");
	    register.setApplicationDestinationPrefixes("/app");
	}
}

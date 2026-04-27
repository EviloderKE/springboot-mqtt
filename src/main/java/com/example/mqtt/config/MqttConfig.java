package com.example.mqtt.config;

import org.eclipse.paho.mqttv5.client.MqttConnectionOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.handler.LoggingHandler;
import org.springframework.integration.mqtt.inbound.Mqttv5PahoMessageDrivenChannelAdapter;
import org.springframework.integration.mqtt.outbound.Mqttv5PahoMessageHandler;
import org.springframework.integration.mqtt.support.MqttHeaderMapper;
import org.springframework.messaging.MessageHeaders;
import org.springframework.stereotype.Component;

@Component
public class MqttConfig {

//    @Bean
//    public IntegrationFlow mqttOutFlow() {
//        Mqttv5PahoMessageHandler messageHandler = new Mqttv5PahoMessageHandler(MQTT_URL, "mqttv5SIout");
//        MqttHeaderMapper mqttHeaderMapper = new MqttHeaderMapper();
//        mqttHeaderMapper.setOutboundHeaderNames("some_user_header", MessageHeaders.CONTENT_TYPE);
//        messageHandler.setHeaderMapper(mqttHeaderMapper);
//        messageHandler.setAsync(true);
//        messageHandler.setAsyncEvents(true);
//        messageHandler.setConverter(mqttStringToBytesConverter());
//
//        return f -> f.handle(messageHandler);
//    }

    @Bean
    public IntegrationFlow mqttInFlow() {

        MqttConnectionOptions options = new MqttConnectionOptions();
        options.setServerURIs(new String[]{"tcp://127.0.0.1:1883"});
        options.setUserName("admin");
        options.setPassword("123456".getBytes());

        Mqttv5PahoMessageDrivenChannelAdapter adapter =
                new Mqttv5PahoMessageDrivenChannelAdapter(
                        options,
                        "mqttv5SIin_" + System.currentTimeMillis(),
                        "siTest"
                );

        adapter.setPayloadType(String.class);

        return IntegrationFlow.from(adapter)
                .log(LoggingHandler.Level.INFO, "mqtt-in-flow")
                .handle(m -> System.out.println("收到MQTT: " + m.getPayload()))
                .get();
    }
}

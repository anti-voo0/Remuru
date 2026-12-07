package com.hivemq.client.internal.mqtt.lifecycle;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.lifecycle.mqtt3.Mqtt3ClientConnectedContextView;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.mqtt.message.connect.connack.MqttConnAck;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.MqttVersion;
import com.hivemq.client.mqtt.lifecycle.MqttClientConnectedContext;
import com.hivemq.client.mqtt.mqtt5.lifecycle.Mqtt5ClientConnectedContext;

/* JADX INFO: loaded from: classes5.dex */
public class MqttClientConnectedContextImpl implements Mqtt5ClientConnectedContext {

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final MqttConnAck connAck;

    @NotNull
    private final MqttConnect connect;

    private MqttClientConnectedContextImpl(@NotNull MqttClientConfig mqttClientConfig, @NotNull MqttConnect mqttConnect, @NotNull MqttConnAck mqttConnAck) {
        this.clientConfig = mqttClientConfig;
        this.connect = mqttConnect;
        this.connAck = mqttConnAck;
    }

    @NotNull
    public static MqttClientConnectedContext of(@NotNull MqttClientConfig mqttClientConfig, @NotNull MqttConnect mqttConnect, @NotNull MqttConnAck mqttConnAck) {
        return mqttClientConfig.getMqttVersion() == MqttVersion.MQTT_3_1_1 ? Mqtt3ClientConnectedContextView.of(mqttClientConfig, mqttConnect, mqttConnAck) : new MqttClientConnectedContextImpl(mqttClientConfig, mqttConnect, mqttConnAck);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.lifecycle.Mqtt5ClientConnectedContext
    @NotNull
    public MqttConnAck getConnAck() {
        return this.connAck;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.lifecycle.Mqtt5ClientConnectedContext
    @NotNull
    public MqttConnect getConnect() {
        return this.connect;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.lifecycle.Mqtt5ClientConnectedContext, com.hivemq.client.mqtt.lifecycle.MqttClientConnectedContext
    @NotNull
    public MqttClientConfig getClientConfig() {
        return this.clientConfig;
    }
}
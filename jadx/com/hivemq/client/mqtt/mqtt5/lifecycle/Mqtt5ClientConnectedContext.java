package com.hivemq.client.mqtt.mqtt5.lifecycle;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.lifecycle.MqttClientConnectedContext;
import com.hivemq.client.mqtt.mqtt5.Mqtt5ClientConfig;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5Connect;
import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAck;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5ClientConnectedContext extends MqttClientConnectedContext {
    @Override // com.hivemq.client.mqtt.lifecycle.MqttClientConnectedContext
    @NotNull
    Mqtt5ClientConfig getClientConfig();

    @NotNull
    Mqtt5ConnAck getConnAck();

    @NotNull
    Mqtt5Connect getConnect();
}
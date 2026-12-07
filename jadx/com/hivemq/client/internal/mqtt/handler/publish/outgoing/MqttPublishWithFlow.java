package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
class MqttPublishWithFlow extends MqttPubOrRelWithFlow {

    @NotNull
    private final MqttPublish publish;

    MqttPublishWithFlow(@NotNull MqttPublish mqttPublish, @NotNull MqttAckFlow mqttAckFlow) {
        super(mqttAckFlow);
        this.publish = mqttPublish;
    }

    @NotNull
    MqttPublish getPublish() {
        return this.publish;
    }
}
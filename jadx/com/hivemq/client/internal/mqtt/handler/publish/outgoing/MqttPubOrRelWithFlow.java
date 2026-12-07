package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.NodeList;

/* JADX INFO: loaded from: classes5.dex */
abstract class MqttPubOrRelWithFlow extends NodeList.Node<MqttPubOrRelWithFlow> {

    @NotNull
    private final MqttAckFlow ackFlow;
    int packetIdentifier;

    MqttPubOrRelWithFlow(@NotNull MqttAckFlow mqttAckFlow) {
        this.ackFlow = mqttAckFlow;
    }

    @NotNull
    MqttAckFlow getAckFlow() {
        return this.ackFlow;
    }
}
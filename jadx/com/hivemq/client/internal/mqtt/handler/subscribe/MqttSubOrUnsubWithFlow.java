package com.hivemq.client.internal.mqtt.handler.subscribe;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.NodeList;

/* JADX INFO: loaded from: classes5.dex */
abstract class MqttSubOrUnsubWithFlow extends NodeList.Node<MqttSubOrUnsubWithFlow> {
    int packetIdentifier;

    MqttSubOrUnsubWithFlow() {
    }

    @Nullable
    abstract MqttSubscriptionFlow<?> getFlow();
}
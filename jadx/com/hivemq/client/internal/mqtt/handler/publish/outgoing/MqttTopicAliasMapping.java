package com.hivemq.client.internal.mqtt.handler.publish.outgoing;

import com.hivemq.client.internal.mqtt.datatypes.MqttTopicImpl;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface MqttTopicAliasMapping {
    int getTopicAliasMaximum();

    int onPublish(@NotNull MqttTopicImpl mqttTopicImpl);
}
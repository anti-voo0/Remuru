package com.hivemq.client.mqtt.mqtt5.advanced.interceptor.qos1;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.Mqtt5ClientConfig;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.mqtt.mqtt5.message.publish.puback.Mqtt5PubAck;

/* JADX INFO: loaded from: classes5.dex */
public interface Mqtt5OutgoingQos1Interceptor {
    void onPubAck(@NotNull Mqtt5ClientConfig mqtt5ClientConfig, @NotNull Mqtt5Publish mqtt5Publish, @NotNull Mqtt5PubAck mqtt5PubAck);
}
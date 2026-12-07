package com.hivemq.client.internal.mqtt.message.ping;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.message.MqttMessage;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5MessageType;
import com.hivemq.client.mqtt.mqtt5.message.ping.Mqtt5PingReq;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttPingReq implements MqttMessage, Mqtt5PingReq {

    @NotNull
    public static final MqttPingReq INSTANCE = new MqttPingReq();

    private MqttPingReq() {
    }

    public boolean equals(@Nullable Object obj) {
        return this == obj;
    }

    public int hashCode() {
        return Mqtt5MessageType.PINGREQ.ordinal();
    }

    @NotNull
    public String toString() {
        return "MqttPingReq{}";
    }
}
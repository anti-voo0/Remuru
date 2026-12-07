package com.hivemq.client.internal.mqtt.message.ping;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.message.MqttMessage;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.message.Mqtt5MessageType;
import com.hivemq.client.mqtt.mqtt5.message.ping.Mqtt5PingResp;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttPingResp implements MqttMessage, Mqtt5PingResp {

    @NotNull
    public static final MqttPingResp INSTANCE = new MqttPingResp();

    private MqttPingResp() {
    }

    public boolean equals(@Nullable Object obj) {
        return this == obj;
    }

    public int hashCode() {
        return Mqtt5MessageType.PINGRESP.ordinal();
    }

    @NotNull
    public String toString() {
        return "MqttPingResp{}";
    }
}
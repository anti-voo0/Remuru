package com.hivemq.client.internal.mqtt.message.ping.mqtt3;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt3.message.Mqtt3MessageType;
import com.hivemq.client.mqtt.mqtt3.message.ping.Mqtt3PingReq;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class Mqtt3PingReqView implements Mqtt3PingReq {

    @NotNull
    public static final Mqtt3PingReqView INSTANCE = new Mqtt3PingReqView();

    private Mqtt3PingReqView() {
    }

    public boolean equals(@Nullable Object obj) {
        return this == obj;
    }

    public int hashCode() {
        return Mqtt3MessageType.PINGREQ.ordinal();
    }

    @NotNull
    public String toString() {
        return "MqttPingReq{}";
    }
}
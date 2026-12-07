package com.hivemq.client.mqtt.mqtt3.message;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public enum Mqtt3MessageType {
    CONNECT,
    CONNACK,
    PUBLISH,
    PUBACK,
    PUBREC,
    PUBREL,
    PUBCOMP,
    SUBSCRIBE,
    SUBACK,
    UNSUBSCRIBE,
    UNSUBACK,
    PINGREQ,
    PINGRESP,
    DISCONNECT;


    @NotNull
    private static final Mqtt3MessageType[] VALUES = values();

    @Nullable
    public static Mqtt3MessageType fromCode(int i10) {
        if (i10 < 1) {
            return null;
        }
        Mqtt3MessageType[] mqtt3MessageTypeArr = VALUES;
        if (i10 > mqtt3MessageTypeArr.length) {
            return null;
        }
        return mqtt3MessageTypeArr[i10 - 1];
    }

    public int getCode() {
        return ordinal() + 1;
    }
}
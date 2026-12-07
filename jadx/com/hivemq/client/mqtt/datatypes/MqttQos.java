package com.hivemq.client.mqtt.datatypes;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public enum MqttQos {
    AT_MOST_ONCE,
    AT_LEAST_ONCE,
    EXACTLY_ONCE;


    @NotNull
    private static final MqttQos[] VALUES = values();

    @Nullable
    public static MqttQos fromCode(int i10) {
        if (i10 < 0) {
            return null;
        }
        MqttQos[] mqttQosArr = VALUES;
        if (i10 >= mqttQosArr.length) {
            return null;
        }
        return mqttQosArr[i10];
    }

    public int getCode() {
        return ordinal();
    }
}
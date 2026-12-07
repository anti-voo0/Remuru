package com.hivemq.client.mqtt.mqtt5.message.subscribe;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public enum Mqtt5RetainHandling {
    SEND,
    SEND_IF_SUBSCRIPTION_DOES_NOT_EXIST,
    DO_NOT_SEND;

    @Nullable
    public static Mqtt5RetainHandling fromCode(int i10) {
        Mqtt5RetainHandling mqtt5RetainHandling = SEND;
        if (i10 == mqtt5RetainHandling.getCode()) {
            return mqtt5RetainHandling;
        }
        Mqtt5RetainHandling mqtt5RetainHandling2 = SEND_IF_SUBSCRIPTION_DOES_NOT_EXIST;
        if (i10 == mqtt5RetainHandling2.getCode()) {
            return mqtt5RetainHandling2;
        }
        Mqtt5RetainHandling mqtt5RetainHandling3 = DO_NOT_SEND;
        if (i10 == mqtt5RetainHandling3.getCode()) {
            return mqtt5RetainHandling3;
        }
        return null;
    }

    public int getCode() {
        return ordinal();
    }
}
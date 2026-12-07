package com.hivemq.client.mqtt.mqtt5.message.publish;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public enum Mqtt5PayloadFormatIndicator {
    UNSPECIFIED,
    UTF_8;

    @Nullable
    public static Mqtt5PayloadFormatIndicator fromCode(int i10) {
        Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator = UNSPECIFIED;
        if (i10 == mqtt5PayloadFormatIndicator.getCode()) {
            return mqtt5PayloadFormatIndicator;
        }
        Mqtt5PayloadFormatIndicator mqtt5PayloadFormatIndicator2 = UTF_8;
        if (i10 == mqtt5PayloadFormatIndicator2.getCode()) {
            return mqtt5PayloadFormatIndicator2;
        }
        return null;
    }

    public int getCode() {
        return ordinal();
    }
}
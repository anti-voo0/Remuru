package com.hivemq.client.internal.mqtt.codec.encoder;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttMessageEncoders {

    @NotNull
    protected final MqttMessageEncoder<?>[] encoders = new MqttMessageEncoder[16];

    @Nullable
    public final MqttMessageEncoder<?> get(int i10) {
        if (i10 < 0) {
            return null;
        }
        MqttMessageEncoder<?>[] mqttMessageEncoderArr = this.encoders;
        if (i10 >= mqttMessageEncoderArr.length) {
            return null;
        }
        return mqttMessageEncoderArr[i10];
    }
}
package com.hivemq.client.internal.mqtt.codec.decoder;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttMessageDecoders {

    @NotNull
    protected final MqttMessageDecoder[] decoders = new MqttMessageDecoder[16];

    @Nullable
    public final MqttMessageDecoder get(int i10) {
        if (i10 < 0) {
            return null;
        }
        MqttMessageDecoder[] mqttMessageDecoderArr = this.decoders;
        if (i10 >= mqttMessageDecoderArr.length) {
            return null;
        }
        return mqttMessageDecoderArr[i10];
    }
}
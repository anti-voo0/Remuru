package com.hivemq.client.internal.mqtt.codec.encoder;

import com.hivemq.client.internal.mqtt.message.MqttMessage;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttMessageEncoder<M extends MqttMessage> {
    @NotNull
    ByteBuf castAndEncode(@NotNull MqttMessage mqttMessage, @NotNull MqttEncoderContext mqttEncoderContext) {
        return encode(mqttMessage, mqttEncoderContext);
    }

    @NotNull
    protected abstract ByteBuf encode(@NotNull M m10, @NotNull MqttEncoderContext mqttEncoderContext);
}
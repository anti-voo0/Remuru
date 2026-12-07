package com.hivemq.client.internal.mqtt.codec.decoder;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;

/* JADX INFO: loaded from: classes5.dex */
public class MqttDecoderException extends Exception {

    @NotNull
    private final Mqtt5DisconnectReasonCode reasonCode;

    public MqttDecoderException(@NotNull Mqtt5DisconnectReasonCode mqtt5DisconnectReasonCode, @NotNull String str) {
        super(str, null, false, false);
        this.reasonCode = mqtt5DisconnectReasonCode;
    }

    @NotNull
    public Mqtt5DisconnectReasonCode getReasonCode() {
        return this.reasonCode;
    }

    public MqttDecoderException(@NotNull String str) {
        this(Mqtt5DisconnectReasonCode.MALFORMED_PACKET, str);
    }
}
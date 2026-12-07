package com.hivemq.client.mqtt.datatypes;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.datatypes.MqttClientIdentifierImpl;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientIdentifier extends MqttUtf8String {
    @NotNull
    static MqttClientIdentifier of(@NotNull String str) {
        return MqttClientIdentifierImpl.of(str);
    }

    boolean mustBeAllowedByServer();
}
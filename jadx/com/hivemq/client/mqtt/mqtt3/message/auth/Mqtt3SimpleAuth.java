package com.hivemq.client.mqtt.mqtt3.message.auth;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.message.auth.mqtt3.Mqtt3SimpleAuthViewBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import java.nio.ByteBuffer;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt3SimpleAuth {
    @NotNull
    static Mqtt3SimpleAuthBuilder builder() {
        return new Mqtt3SimpleAuthViewBuilder.Default();
    }

    @NotNull
    Optional<ByteBuffer> getPassword();

    @NotNull
    MqttUtf8String getUsername();
}
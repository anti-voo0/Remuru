package com.hivemq.client.mqtt.mqtt5.message.auth;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.mqtt.message.auth.MqttSimpleAuthBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import java.nio.ByteBuffer;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5SimpleAuth {
    @NotNull
    static Mqtt5SimpleAuthBuilder builder() {
        return new MqttSimpleAuthBuilder.Default();
    }

    @NotNull
    Optional<ByteBuffer> getPassword();

    @NotNull
    Optional<MqttUtf8String> getUsername();
}
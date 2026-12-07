package com.hivemq.client.internal.mqtt.message.auth.mqtt3;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.message.auth.MqttSimpleAuth;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuth;
import java.nio.ByteBuffer;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class Mqtt3SimpleAuthView implements Mqtt3SimpleAuth {

    @NotNull
    private final MqttSimpleAuth delegate;

    private Mqtt3SimpleAuthView(@NotNull MqttSimpleAuth mqttSimpleAuth) {
        this.delegate = mqttSimpleAuth;
    }

    @NotNull
    private static MqttSimpleAuth delegate(@NotNull MqttUtf8StringImpl mqttUtf8StringImpl, @Nullable ByteBuffer byteBuffer) {
        return new MqttSimpleAuth(mqttUtf8StringImpl, byteBuffer);
    }

    @NotNull
    static Mqtt3SimpleAuthView of(@NotNull MqttUtf8StringImpl mqttUtf8StringImpl, @Nullable ByteBuffer byteBuffer) {
        return new Mqtt3SimpleAuthView(delegate(mqttUtf8StringImpl, byteBuffer));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Mqtt3SimpleAuthView) {
            return this.delegate.equals(((Mqtt3SimpleAuthView) obj).delegate);
        }
        return false;
    }

    @NotNull
    public MqttSimpleAuth getDelegate() {
        return this.delegate;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuth
    @NotNull
    public Optional<ByteBuffer> getPassword() {
        return this.delegate.getPassword();
    }

    @Override // com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuth
    @NotNull
    public MqttUtf8String getUsername() {
        return (MqttUtf8String) Checks.stateNotNull(this.delegate.getRawUsername(), "Username");
    }

    public int hashCode() {
        return this.delegate.hashCode();
    }

    @NotNull
    public String toString() {
        return this.delegate.toString();
    }

    @NotNull
    public static Mqtt3SimpleAuthView of(@NotNull MqttSimpleAuth mqttSimpleAuth) {
        return new Mqtt3SimpleAuthView(mqttSimpleAuth);
    }
}
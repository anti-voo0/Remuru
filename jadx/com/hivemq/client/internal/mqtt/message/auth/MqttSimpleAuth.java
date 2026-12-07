package com.hivemq.client.internal.mqtt.message.auth;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.ByteBufferUtil;
import com.hivemq.client.mqtt.datatypes.MqttUtf8String;
import com.hivemq.client.mqtt.mqtt5.message.auth.Mqtt5SimpleAuth;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public class MqttSimpleAuth implements Mqtt5SimpleAuth {

    @Nullable
    private final ByteBuffer password;

    @Nullable
    private final MqttUtf8StringImpl username;

    public MqttSimpleAuth(@Nullable MqttUtf8StringImpl mqttUtf8StringImpl, @Nullable ByteBuffer byteBuffer) {
        this.username = mqttUtf8StringImpl;
        this.password = byteBuffer;
    }

    @NotNull
    private String toAttributeString() {
        return this.username == null ? this.password == null ? "" : "password" : this.password == null ? "username" : "username and password";
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MqttSimpleAuth)) {
            return false;
        }
        MqttSimpleAuth mqttSimpleAuth = (MqttSimpleAuth) obj;
        return Objects.equals(this.username, mqttSimpleAuth.username) && Objects.equals(this.password, mqttSimpleAuth.password);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.auth.Mqtt5SimpleAuth
    @NotNull
    public Optional<ByteBuffer> getPassword() {
        return ByteBufferUtil.optionalReadOnly(this.password);
    }

    @Nullable
    public ByteBuffer getRawPassword() {
        return this.password;
    }

    @Nullable
    public MqttUtf8StringImpl getRawUsername() {
        return this.username;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.message.auth.Mqtt5SimpleAuth
    @NotNull
    public Optional<MqttUtf8String> getUsername() {
        return Optional.ofNullable(this.username);
    }

    public int hashCode() {
        return Objects.hashCode(this.password) + (Objects.hashCode(this.username) * 31);
    }

    @NotNull
    public String toString() {
        return bc.a(new StringBuilder("MqttSimpleAuth{"), toAttributeString(), '}');
    }
}
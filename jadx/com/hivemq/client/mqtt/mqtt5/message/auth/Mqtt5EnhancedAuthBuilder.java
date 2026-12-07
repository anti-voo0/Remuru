package com.hivemq.client.mqtt.mqtt5.message.auth;

import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface Mqtt5EnhancedAuthBuilder {
    @NotNull
    Mqtt5EnhancedAuthBuilder data(@Nullable ByteBuffer byteBuffer);

    @NotNull
    Mqtt5EnhancedAuthBuilder data(byte[] bArr);
}
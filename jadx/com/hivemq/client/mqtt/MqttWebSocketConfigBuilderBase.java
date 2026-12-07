package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttWebSocketConfigBuilderBase<B extends MqttWebSocketConfigBuilderBase<B>> {
    @CheckReturnValue
    @NotNull
    B handshakeTimeout(long j10, @NotNull TimeUnit timeUnit);

    @CheckReturnValue
    @NotNull
    B httpHeaders(@NotNull Map<String, String> map);

    @CheckReturnValue
    @NotNull
    B queryString(@NotNull String str);

    @CheckReturnValue
    @NotNull
    B serverPath(@NotNull String str);

    @CheckReturnValue
    @NotNull
    B subprotocol(@NotNull String str);
}
package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.MqttProxyConfigBuilderBase;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttProxyConfigBuilderBase<B extends MqttProxyConfigBuilderBase<B>> {
    @CheckReturnValue
    @NotNull
    B address(@NotNull InetSocketAddress inetSocketAddress);

    @CheckReturnValue
    @NotNull
    B handshakeTimeout(long j10, @NotNull TimeUnit timeUnit);

    @CheckReturnValue
    @NotNull
    B host(@NotNull String str);

    @CheckReturnValue
    @NotNull
    B host(@NotNull InetAddress inetAddress);

    @CheckReturnValue
    @NotNull
    B password(@Nullable String str);

    @CheckReturnValue
    @NotNull
    B port(int i10);

    @CheckReturnValue
    @NotNull
    B protocol(@NotNull MqttProxyProtocol mqttProxyProtocol);

    @CheckReturnValue
    @NotNull
    B username(@Nullable String str);
}
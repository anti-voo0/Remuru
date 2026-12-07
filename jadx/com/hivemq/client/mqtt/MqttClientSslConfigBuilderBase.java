package com.hivemq.client.mqtt;

import com.hivemq.client.annotations.CheckReturnValue;
import com.hivemq.client.annotations.DoNotImplement;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManagerFactory;

/* JADX INFO: loaded from: classes5.dex */
@DoNotImplement
public interface MqttClientSslConfigBuilderBase<B extends MqttClientSslConfigBuilderBase<B>> {
    @CheckReturnValue
    @NotNull
    B cipherSuites(@Nullable Collection<String> collection);

    @CheckReturnValue
    @NotNull
    B handshakeTimeout(long j10, @NotNull TimeUnit timeUnit);

    @CheckReturnValue
    @NotNull
    B hostnameVerifier(@Nullable HostnameVerifier hostnameVerifier);

    @CheckReturnValue
    @NotNull
    B keyManagerFactory(@Nullable KeyManagerFactory keyManagerFactory);

    @CheckReturnValue
    @NotNull
    B protocols(@Nullable Collection<String> collection);

    @CheckReturnValue
    @NotNull
    B trustManagerFactory(@Nullable TrustManagerFactory trustManagerFactory);
}
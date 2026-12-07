package com.hivemq.client.internal.mqtt;

import androidx.collection.n3;
import com.hivemq.client.internal.mqtt.MqttClientSslConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.MqttClientSslConfig;
import com.hivemq.client.mqtt.MqttClientSslConfigBuilder;
import com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase;
import java.util.Collection;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManagerFactory;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttClientSslConfigImplBuilder<B extends MqttClientSslConfigImplBuilder<B>> {

    @Nullable
    private ImmutableList<String> cipherSuites;
    private int handshakeTimeoutMs;

    @Nullable
    private HostnameVerifier hostnameVerifier;

    @Nullable
    private KeyManagerFactory keyManagerFactory;

    @Nullable
    private ImmutableList<String> protocols;

    @Nullable
    private TrustManagerFactory trustManagerFactory;

    public static class Default extends MqttClientSslConfigImplBuilder<Default> implements MqttClientSslConfigBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfig build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase cipherSuites(@Nullable Collection collection) {
            return (MqttClientSslConfigBuilderBase) super.cipherSuites((Collection<String>) collection);
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase handshakeTimeout(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttClientSslConfigBuilderBase) super.handshakeTimeout(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase hostnameVerifier(@Nullable HostnameVerifier hostnameVerifier) {
            return (MqttClientSslConfigBuilderBase) super.hostnameVerifier(hostnameVerifier);
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase keyManagerFactory(@Nullable KeyManagerFactory keyManagerFactory) {
            return (MqttClientSslConfigBuilderBase) super.keyManagerFactory(keyManagerFactory);
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase protocols(@Nullable Collection collection) {
            return (MqttClientSslConfigBuilderBase) super.protocols((Collection<String>) collection);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.MqttClientSslConfigImplBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase trustManagerFactory(@Nullable TrustManagerFactory trustManagerFactory) {
            return (MqttClientSslConfigBuilderBase) super.trustManagerFactory(trustManagerFactory);
        }

        Default(@Nullable MqttClientSslConfigImpl mqttClientSslConfigImpl) {
            super(mqttClientSslConfigImpl);
        }
    }

    public static class Nested<P> extends MqttClientSslConfigImplBuilder<Nested<P>> implements MqttClientSslConfigBuilder.Nested<P> {

        @NotNull
        private final Function<? super MqttClientSslConfigImpl, P> parentConsumer;

        Nested(@Nullable MqttClientSslConfigImpl mqttClientSslConfigImpl, @NotNull Function<? super MqttClientSslConfigImpl, P> function) {
            super(mqttClientSslConfigImpl);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilder.Nested
        @NotNull
        public P applySslConfig() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase cipherSuites(@Nullable Collection collection) {
            return (MqttClientSslConfigBuilderBase) super.cipherSuites((Collection<String>) collection);
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase handshakeTimeout(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttClientSslConfigBuilderBase) super.handshakeTimeout(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase hostnameVerifier(@Nullable HostnameVerifier hostnameVerifier) {
            return (MqttClientSslConfigBuilderBase) super.hostnameVerifier(hostnameVerifier);
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase keyManagerFactory(@Nullable KeyManagerFactory keyManagerFactory) {
            return (MqttClientSslConfigBuilderBase) super.keyManagerFactory(keyManagerFactory);
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase protocols(@Nullable Collection collection) {
            return (MqttClientSslConfigBuilderBase) super.protocols((Collection<String>) collection);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.MqttClientSslConfigImplBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.MqttClientSslConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilderBase trustManagerFactory(@Nullable TrustManagerFactory trustManagerFactory) {
            return (MqttClientSslConfigBuilderBase) super.trustManagerFactory(trustManagerFactory);
        }
    }

    MqttClientSslConfigImplBuilder() {
        this.handshakeTimeoutMs = 10000;
        this.hostnameVerifier = MqttClientSslConfigImpl.DEFAULT_HOSTNAME_VERIFIER;
    }

    @NotNull
    public MqttClientSslConfigImpl build() {
        return new MqttClientSslConfigImpl(this.keyManagerFactory, this.trustManagerFactory, this.cipherSuites, this.protocols, this.handshakeTimeoutMs, this.hostnameVerifier);
    }

    @NotNull
    public B cipherSuites(@Nullable Collection<String> collection) {
        this.cipherSuites = collection == null ? null : ImmutableList.copyOf(collection, "Cipher suites");
        return (B) self();
    }

    @NotNull
    public B handshakeTimeout(long j10, @Nullable TimeUnit timeUnit) {
        Checks.notNull(timeUnit, "Time unit");
        this.handshakeTimeoutMs = (int) Checks.range(timeUnit.toMillis(j10), 0L, n3.f6103c, "Handshake timeout in milliseconds");
        return (B) self();
    }

    @NotNull
    public B hostnameVerifier(@Nullable HostnameVerifier hostnameVerifier) {
        if (hostnameVerifier == null) {
            hostnameVerifier = MqttClientSslConfigImpl.DEFAULT_HOSTNAME_VERIFIER;
        }
        this.hostnameVerifier = hostnameVerifier;
        return (B) self();
    }

    @NotNull
    public B keyManagerFactory(@Nullable KeyManagerFactory keyManagerFactory) {
        this.keyManagerFactory = keyManagerFactory;
        return (B) self();
    }

    @NotNull
    public B protocols(@Nullable Collection<String> collection) {
        this.protocols = collection == null ? null : ImmutableList.copyOf(collection, "Protocols");
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B trustManagerFactory(@Nullable TrustManagerFactory trustManagerFactory) {
        this.trustManagerFactory = trustManagerFactory;
        return (B) self();
    }

    MqttClientSslConfigImplBuilder(@Nullable MqttClientSslConfigImpl mqttClientSslConfigImpl) {
        this.handshakeTimeoutMs = 10000;
        this.hostnameVerifier = MqttClientSslConfigImpl.DEFAULT_HOSTNAME_VERIFIER;
        if (mqttClientSslConfigImpl != null) {
            this.keyManagerFactory = mqttClientSslConfigImpl.getRawKeyManagerFactory();
            this.trustManagerFactory = mqttClientSslConfigImpl.getRawTrustManagerFactory();
            this.cipherSuites = mqttClientSslConfigImpl.getRawCipherSuites();
            this.protocols = mqttClientSslConfigImpl.getRawProtocols();
            this.handshakeTimeoutMs = (int) mqttClientSslConfigImpl.getHandshakeTimeoutMs();
            this.hostnameVerifier = mqttClientSslConfigImpl.getRawHostnameVerifier();
        }
    }
}
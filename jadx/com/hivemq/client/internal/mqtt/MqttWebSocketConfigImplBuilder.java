package com.hivemq.client.internal.mqtt;

import androidx.collection.n3;
import com.hivemq.client.internal.mqtt.MqttWebSocketConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.MqttWebSocketConfig;
import com.hivemq.client.mqtt.MqttWebSocketConfigBuilder;
import com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttWebSocketConfigImplBuilder<B extends MqttWebSocketConfigImplBuilder<B>> {
    private int handshakeTimeoutMs;

    @NotNull
    private Map<String, String> httpHeaders;

    @NotNull
    private String queryString;

    @NotNull
    private String serverPath;

    @NotNull
    private String subprotocol;

    public static class Default extends MqttWebSocketConfigImplBuilder<Default> implements MqttWebSocketConfigBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttWebSocketConfig build() {
            return super.build();
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilderBase handshakeTimeout(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttWebSocketConfigBuilderBase) super.handshakeTimeout(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilderBase httpHeaders(@Nullable Map map) {
            return (MqttWebSocketConfigBuilderBase) super.httpHeaders((Map<String, String>) map);
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilderBase queryString(@Nullable String str) {
            return (MqttWebSocketConfigBuilderBase) super.queryString(str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.MqttWebSocketConfigImplBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilderBase serverPath(@Nullable String str) {
            return (MqttWebSocketConfigBuilderBase) super.serverPath(str);
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilderBase subprotocol(@Nullable String str) {
            return (MqttWebSocketConfigBuilderBase) super.subprotocol(str);
        }

        Default(@Nullable MqttWebSocketConfigImpl mqttWebSocketConfigImpl) {
            super(mqttWebSocketConfigImpl);
        }
    }

    public static class Nested<P> extends MqttWebSocketConfigImplBuilder<Nested<P>> implements MqttWebSocketConfigBuilder.Nested<P> {

        @NotNull
        private final Function<? super MqttWebSocketConfigImpl, P> parentConsumer;

        Nested(@Nullable MqttWebSocketConfigImpl mqttWebSocketConfigImpl, @NotNull Function<? super MqttWebSocketConfigImpl, P> function) {
            super(mqttWebSocketConfigImpl);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilder.Nested
        @NotNull
        public P applyWebSocketConfig() {
            return this.parentConsumer.apply(build());
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilderBase handshakeTimeout(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttWebSocketConfigBuilderBase) super.handshakeTimeout(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilderBase httpHeaders(@Nullable Map map) {
            return (MqttWebSocketConfigBuilderBase) super.httpHeaders((Map<String, String>) map);
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilderBase queryString(@Nullable String str) {
            return (MqttWebSocketConfigBuilderBase) super.queryString(str);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.MqttWebSocketConfigImplBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilderBase serverPath(@Nullable String str) {
            return (MqttWebSocketConfigBuilderBase) super.serverPath(str);
        }

        @Override // com.hivemq.client.mqtt.MqttWebSocketConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilderBase subprotocol(@Nullable String str) {
            return (MqttWebSocketConfigBuilderBase) super.subprotocol(str);
        }
    }

    MqttWebSocketConfigImplBuilder() {
        this.serverPath = "";
        this.queryString = "";
        this.subprotocol = "mqtt";
        this.handshakeTimeoutMs = 10000;
        this.httpHeaders = MqttWebSocketConfig.DEFAULT_HTTP_HEADERS;
    }

    @NotNull
    public MqttWebSocketConfigImpl build() {
        return new MqttWebSocketConfigImpl(this.serverPath, this.queryString, this.subprotocol, this.handshakeTimeoutMs, this.httpHeaders);
    }

    @NotNull
    public B handshakeTimeout(long j10, @Nullable TimeUnit timeUnit) {
        Checks.notNull(timeUnit, "Time unit");
        this.handshakeTimeoutMs = (int) Checks.range(timeUnit.toMillis(j10), 0L, n3.f6103c, "Handshake timeout in milliseconds");
        return (B) self();
    }

    @NotNull
    public B httpHeaders(@Nullable Map<String, String> map) {
        Checks.notNull(map, "Http headers");
        this.httpHeaders = map;
        return (B) self();
    }

    @NotNull
    public B queryString(@Nullable String str) {
        this.queryString = (String) Checks.notNull(str, "Query string");
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B serverPath(@Nullable String str) {
        this.serverPath = ((String) Checks.notNull(str, "Server path")).replaceAll("^/+", "");
        return (B) self();
    }

    @NotNull
    public B subprotocol(@Nullable String str) {
        this.subprotocol = (String) Checks.notNull(str, "Subprotocol");
        return (B) self();
    }

    MqttWebSocketConfigImplBuilder(@Nullable MqttWebSocketConfigImpl mqttWebSocketConfigImpl) {
        this.serverPath = "";
        this.queryString = "";
        this.subprotocol = "mqtt";
        this.handshakeTimeoutMs = 10000;
        this.httpHeaders = MqttWebSocketConfig.DEFAULT_HTTP_HEADERS;
        if (mqttWebSocketConfigImpl != null) {
            this.serverPath = mqttWebSocketConfigImpl.getServerPath();
            this.queryString = mqttWebSocketConfigImpl.getQueryString();
            this.subprotocol = mqttWebSocketConfigImpl.getSubprotocol();
            this.handshakeTimeoutMs = mqttWebSocketConfigImpl.getHandshakeTimeoutMs();
        }
    }
}
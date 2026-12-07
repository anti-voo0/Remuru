package com.hivemq.client.internal.mqtt;

import androidx.collection.n3;
import com.hivemq.client.internal.mqtt.MqttClientSslConfigImplBuilder;
import com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder;
import com.hivemq.client.internal.mqtt.MqttProxyConfigImplBuilder;
import com.hivemq.client.internal.mqtt.MqttWebSocketConfigImplBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.internal.util.InetSocketAddressUtil;
import com.hivemq.client.mqtt.MqttClient;
import com.hivemq.client.mqtt.MqttClientSslConfig;
import com.hivemq.client.mqtt.MqttClientSslConfigBuilder;
import com.hivemq.client.mqtt.MqttClientTransportConfigBuilder;
import com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase;
import com.hivemq.client.mqtt.MqttProxyConfig;
import com.hivemq.client.mqtt.MqttProxyConfigBuilder;
import com.hivemq.client.mqtt.MqttWebSocketConfig;
import com.hivemq.client.mqtt.MqttWebSocketConfigBuilder;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttClientTransportConfigImplBuilder<B extends MqttClientTransportConfigImplBuilder<B>> {

    @Nullable
    private InetSocketAddress localAddress;
    private int mqttConnectTimeoutMs;

    @Nullable
    private MqttProxyConfigImpl proxyConfig;

    @Nullable
    private InetSocketAddress serverAddress;

    @NotNull
    private Object serverHost;
    private int serverPort;
    private int socketConnectTimeoutMs;

    @Nullable
    private MqttClientSslConfigImpl sslConfig;

    @Nullable
    private MqttWebSocketConfigImpl webSocketConfig;

    public static class Default extends MqttClientTransportConfigImplBuilder<Default> implements MqttClientTransportConfigBuilder {
        public Default() {
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase localAddress(@Nullable String str) {
            return (MqttClientTransportConfigBuilderBase) super.localAddress(str);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase localPort(int i10) {
            return (MqttClientTransportConfigBuilderBase) super.localPort(i10);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase mqttConnectTimeout(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttClientTransportConfigBuilderBase) super.mqttConnectTimeout(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase proxyConfig(@Nullable MqttProxyConfig mqttProxyConfig) {
            return (MqttClientTransportConfigBuilderBase) super.proxyConfig(mqttProxyConfig);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
        @NotNull
        public Default self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase serverAddress(@Nullable InetSocketAddress inetSocketAddress) {
            return (MqttClientTransportConfigBuilderBase) super.serverAddress(inetSocketAddress);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase serverHost(@Nullable String str) {
            return (MqttClientTransportConfigBuilderBase) super.serverHost(str);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase serverPort(int i10) {
            return (MqttClientTransportConfigBuilderBase) super.serverPort(i10);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase socketConnectTimeout(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttClientTransportConfigBuilderBase) super.socketConnectTimeout(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilder.Nested sslConfig() {
            return super.sslConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase sslWithDefaultConfig() {
            return (MqttClientTransportConfigBuilderBase) super.sslWithDefaultConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase webSocketConfig(@Nullable MqttWebSocketConfig mqttWebSocketConfig) {
            return (MqttClientTransportConfigBuilderBase) super.webSocketConfig(mqttWebSocketConfig);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase webSocketWithDefaultConfig() {
            return (MqttClientTransportConfigBuilderBase) super.webSocketWithDefaultConfig();
        }

        Default(@NotNull MqttClientTransportConfigImpl mqttClientTransportConfigImpl) {
            super(mqttClientTransportConfigImpl);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilder
        @NotNull
        public MqttClientTransportConfigImpl build() {
            return buildTransportConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase localAddress(@Nullable InetAddress inetAddress) {
            return (MqttClientTransportConfigBuilderBase) super.localAddress(inetAddress);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilder.Nested proxyConfig() {
            return super.proxyConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase serverHost(@Nullable InetAddress inetAddress) {
            return (MqttClientTransportConfigBuilderBase) super.serverHost(inetAddress);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase sslConfig(@Nullable MqttClientSslConfig mqttClientSslConfig) {
            return (MqttClientTransportConfigBuilderBase) super.sslConfig(mqttClientSslConfig);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilder.Nested webSocketConfig() {
            return super.webSocketConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase localAddress(@Nullable InetSocketAddress inetSocketAddress) {
            return (MqttClientTransportConfigBuilderBase) super.localAddress(inetSocketAddress);
        }
    }

    public static class Nested<P> extends MqttClientTransportConfigImplBuilder<Nested<P>> implements MqttClientTransportConfigBuilder.Nested<P> {

        @NotNull
        private final Function<? super MqttClientTransportConfigImpl, P> parentConsumer;

        public Nested(@NotNull MqttClientTransportConfigImpl mqttClientTransportConfigImpl, @NotNull Function<? super MqttClientTransportConfigImpl, P> function) {
            super(mqttClientTransportConfigImpl);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilder.Nested
        @NotNull
        public P applyTransportConfig() {
            return this.parentConsumer.apply(buildTransportConfig());
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase localAddress(@Nullable String str) {
            return (MqttClientTransportConfigBuilderBase) super.localAddress(str);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase localPort(int i10) {
            return (MqttClientTransportConfigBuilderBase) super.localPort(i10);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase mqttConnectTimeout(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttClientTransportConfigBuilderBase) super.mqttConnectTimeout(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase proxyConfig(@Nullable MqttProxyConfig mqttProxyConfig) {
            return (MqttClientTransportConfigBuilderBase) super.proxyConfig(mqttProxyConfig);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
        @NotNull
        public Nested<P> self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase serverAddress(@Nullable InetSocketAddress inetSocketAddress) {
            return (MqttClientTransportConfigBuilderBase) super.serverAddress(inetSocketAddress);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase serverHost(@Nullable String str) {
            return (MqttClientTransportConfigBuilderBase) super.serverHost(str);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase serverPort(int i10) {
            return (MqttClientTransportConfigBuilderBase) super.serverPort(i10);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase socketConnectTimeout(long j10, @Nullable TimeUnit timeUnit) {
            return (MqttClientTransportConfigBuilderBase) super.socketConnectTimeout(j10, timeUnit);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilder.Nested sslConfig() {
            return super.sslConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase sslWithDefaultConfig() {
            return (MqttClientTransportConfigBuilderBase) super.sslWithDefaultConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase webSocketConfig(@Nullable MqttWebSocketConfig mqttWebSocketConfig) {
            return (MqttClientTransportConfigBuilderBase) super.webSocketConfig(mqttWebSocketConfig);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase webSocketWithDefaultConfig() {
            return (MqttClientTransportConfigBuilderBase) super.webSocketWithDefaultConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase localAddress(@Nullable InetAddress inetAddress) {
            return (MqttClientTransportConfigBuilderBase) super.localAddress(inetAddress);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        public /* bridge */ /* synthetic */ MqttProxyConfigBuilder.Nested proxyConfig() {
            return super.proxyConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase serverHost(@Nullable InetAddress inetAddress) {
            return (MqttClientTransportConfigBuilderBase) super.serverHost(inetAddress);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase sslConfig(@Nullable MqttClientSslConfig mqttClientSslConfig) {
            return (MqttClientTransportConfigBuilderBase) super.sslConfig(mqttClientSslConfig);
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilder.Nested webSocketConfig() {
            return super.webSocketConfig();
        }

        Nested(@NotNull MqttClientTransportConfigImplBuilder<?> mqttClientTransportConfigImplBuilder, @NotNull Function<? super MqttClientTransportConfigImpl, P> function) {
            super(mqttClientTransportConfigImplBuilder);
            this.parentConsumer = function;
        }

        @Override // com.hivemq.client.mqtt.MqttClientTransportConfigBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilderBase localAddress(@Nullable InetSocketAddress inetSocketAddress) {
            return (MqttClientTransportConfigBuilderBase) super.localAddress(inetSocketAddress);
        }
    }

    MqttClientTransportConfigImplBuilder() {
        this.serverHost = "localhost";
        this.serverPort = -1;
        this.socketConnectTimeoutMs = 10000;
        this.mqttConnectTimeoutMs = 60000;
    }

    @NotNull
    private InetSocketAddress checkLocalAddress(@NotNull InetSocketAddress inetSocketAddress) {
        if (inetSocketAddress.isUnresolved()) {
            throw new IllegalArgumentException("Local bind address must not be unresolved.");
        }
        return inetSocketAddress;
    }

    private int getLocalPort() {
        InetSocketAddress inetSocketAddress = this.localAddress;
        if (inetSocketAddress == null) {
            return 0;
        }
        return inetSocketAddress.getPort();
    }

    @NotNull
    private InetSocketAddress getServerAddress() {
        InetSocketAddress inetSocketAddress = this.serverAddress;
        if (inetSocketAddress != null) {
            return inetSocketAddress;
        }
        Object obj = this.serverHost;
        return obj instanceof InetAddress ? new InetSocketAddress((InetAddress) this.serverHost, getServerPort()) : InetSocketAddressUtil.create((String) obj, getServerPort());
    }

    private int getServerPort() {
        int i10 = this.serverPort;
        if (i10 != -1) {
            return i10;
        }
        if (this.sslConfig == null) {
            if (this.webSocketConfig == null) {
                return MqttClient.DEFAULT_SERVER_PORT;
            }
            return 80;
        }
        if (this.webSocketConfig == null) {
            return MqttClient.DEFAULT_SERVER_PORT_SSL;
        }
        return 443;
    }

    private void removeLocalAddress() {
        InetSocketAddress inetSocketAddress = this.localAddress;
        if (inetSocketAddress == null || inetSocketAddress.getAddress() == null) {
            return;
        }
        if (this.localAddress.getPort() == 0) {
            this.localAddress = null;
        } else {
            this.localAddress = new InetSocketAddress(this.localAddress.getPort());
        }
    }

    private void setServerHost(@NotNull Object obj) {
        this.serverHost = obj;
        InetSocketAddress inetSocketAddress = this.serverAddress;
        if (inetSocketAddress != null) {
            this.serverPort = inetSocketAddress.getPort();
            this.serverAddress = null;
        }
    }

    @NotNull
    MqttClientTransportConfigImpl buildTransportConfig() {
        return new MqttClientTransportConfigImpl(getServerAddress(), this.localAddress, this.sslConfig, this.webSocketConfig, this.proxyConfig, this.socketConnectTimeoutMs, this.mqttConnectTimeoutMs);
    }

    @NotNull
    public B localAddress(@Nullable InetSocketAddress inetSocketAddress) {
        if (inetSocketAddress == null) {
            this.localAddress = null;
        } else {
            this.localAddress = checkLocalAddress(inetSocketAddress);
        }
        return (B) self();
    }

    @NotNull
    public B localPort(int i10) {
        if (i10 == 0) {
            InetSocketAddress inetSocketAddress = this.localAddress;
            if (inetSocketAddress != null && inetSocketAddress.getPort() != 0) {
                if (this.localAddress.getAddress() == null) {
                    this.localAddress = null;
                } else {
                    this.localAddress = new InetSocketAddress(this.localAddress.getAddress(), 0);
                }
            }
        } else {
            InetSocketAddress inetSocketAddress2 = this.localAddress;
            this.localAddress = new InetSocketAddress(inetSocketAddress2 != null ? inetSocketAddress2.getAddress() : null, i10);
        }
        return (B) self();
    }

    @NotNull
    public B mqttConnectTimeout(long j10, @Nullable TimeUnit timeUnit) {
        Checks.notNull(timeUnit, "Time unit");
        this.mqttConnectTimeoutMs = (int) Checks.range(timeUnit.toMillis(j10), 0L, n3.f6103c, "MQTT connect timeout in milliseconds");
        return (B) self();
    }

    @NotNull
    public B proxyConfig(@Nullable MqttProxyConfig mqttProxyConfig) {
        this.proxyConfig = (MqttProxyConfigImpl) Checks.notImplementedOrNull(mqttProxyConfig, MqttProxyConfigImpl.class, "Proxy config");
        return (B) self();
    }

    @NotNull
    abstract B self();

    @NotNull
    public B serverAddress(@Nullable InetSocketAddress inetSocketAddress) {
        this.serverAddress = (InetSocketAddress) Checks.notNull(inetSocketAddress, "Server address");
        return (B) self();
    }

    @NotNull
    public B serverHost(@Nullable String str) {
        setServerHost(Checks.notEmpty(str, "Server host"));
        return (B) self();
    }

    @NotNull
    public B serverPort(int i10) {
        this.serverPort = Checks.unsignedShort(i10, "Server port");
        InetSocketAddress inetSocketAddress = this.serverAddress;
        if (inetSocketAddress != null) {
            InetAddress address = inetSocketAddress.getAddress();
            if (address != null) {
                this.serverHost = address;
            } else {
                this.serverHost = this.serverAddress.getHostString();
            }
            this.serverAddress = null;
        }
        return (B) self();
    }

    void set(@NotNull MqttClientTransportConfigImpl mqttClientTransportConfigImpl) {
        this.serverAddress = mqttClientTransportConfigImpl.getServerAddress();
        this.localAddress = mqttClientTransportConfigImpl.getRawLocalAddress();
        this.sslConfig = mqttClientTransportConfigImpl.getRawSslConfig();
        this.webSocketConfig = mqttClientTransportConfigImpl.getRawWebSocketConfig();
        this.proxyConfig = mqttClientTransportConfigImpl.getRawProxyConfig();
        this.socketConnectTimeoutMs = mqttClientTransportConfigImpl.getSocketConnectTimeoutMs();
        this.mqttConnectTimeoutMs = mqttClientTransportConfigImpl.getMqttConnectTimeoutMs();
    }

    @NotNull
    public B socketConnectTimeout(long j10, @Nullable TimeUnit timeUnit) {
        Checks.notNull(timeUnit, "Time unit");
        this.socketConnectTimeoutMs = (int) Checks.range(timeUnit.toMillis(j10), 0L, n3.f6103c, "Socket connect timeout in milliseconds");
        return (B) self();
    }

    @NotNull
    public B sslConfig(@Nullable MqttClientSslConfig mqttClientSslConfig) {
        this.sslConfig = (MqttClientSslConfigImpl) Checks.notImplementedOrNull(mqttClientSslConfig, MqttClientSslConfigImpl.class, "SSL config");
        return (B) self();
    }

    @NotNull
    public B sslWithDefaultConfig() {
        this.sslConfig = MqttClientSslConfigImpl.DEFAULT;
        return (B) self();
    }

    @NotNull
    public B webSocketConfig(@Nullable MqttWebSocketConfig mqttWebSocketConfig) {
        this.webSocketConfig = (MqttWebSocketConfigImpl) Checks.notImplementedOrNull(mqttWebSocketConfig, MqttWebSocketConfigImpl.class, "WebSocket config");
        return (B) self();
    }

    @NotNull
    public B webSocketWithDefaultConfig() {
        this.webSocketConfig = MqttWebSocketConfigImpl.DEFAULT;
        return (B) self();
    }

    public MqttProxyConfigImplBuilder.Nested<B> proxyConfig() {
        return new MqttProxyConfigImplBuilder.Nested<>(this.proxyConfig, new Function() { // from class: com.hivemq.client.internal.mqtt.m
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91354a.proxyConfig((MqttProxyConfigImpl) obj);
            }
        });
    }

    @NotNull
    public B serverHost(@Nullable InetAddress inetAddress) {
        setServerHost(Checks.notNull(inetAddress, "Server host"));
        return (B) self();
    }

    public MqttClientSslConfigImplBuilder.Nested<B> sslConfig() {
        return new MqttClientSslConfigImplBuilder.Nested<>(this.sslConfig, new Function() { // from class: com.hivemq.client.internal.mqtt.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91403a.sslConfig((MqttClientSslConfigImpl) obj);
            }
        });
    }

    @NotNull
    public B localAddress(@Nullable String str) {
        if (str == null) {
            removeLocalAddress();
        } else {
            this.localAddress = checkLocalAddress(new InetSocketAddress(str, getLocalPort()));
        }
        return (B) self();
    }

    public MqttWebSocketConfigImplBuilder.Nested<B> webSocketConfig() {
        return new MqttWebSocketConfigImplBuilder.Nested<>(this.webSocketConfig, new Function() { // from class: com.hivemq.client.internal.mqtt.o
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91404a.webSocketConfig((MqttWebSocketConfigImpl) obj);
            }
        });
    }

    MqttClientTransportConfigImplBuilder(@NotNull MqttClientTransportConfigImpl mqttClientTransportConfigImpl) {
        this.serverHost = "localhost";
        this.serverPort = -1;
        this.socketConnectTimeoutMs = 10000;
        this.mqttConnectTimeoutMs = 60000;
        set(mqttClientTransportConfigImpl);
    }

    @NotNull
    public B localAddress(@Nullable InetAddress inetAddress) {
        if (inetAddress == null) {
            removeLocalAddress();
        } else {
            this.localAddress = new InetSocketAddress(inetAddress, getLocalPort());
        }
        return (B) self();
    }

    MqttClientTransportConfigImplBuilder(@NotNull MqttClientTransportConfigImplBuilder<?> mqttClientTransportConfigImplBuilder) {
        this.serverHost = "localhost";
        this.serverPort = -1;
        this.socketConnectTimeoutMs = 10000;
        this.mqttConnectTimeoutMs = 60000;
        this.serverAddress = mqttClientTransportConfigImplBuilder.serverAddress;
        this.serverHost = mqttClientTransportConfigImplBuilder.serverHost;
        this.serverPort = mqttClientTransportConfigImplBuilder.serverPort;
        this.localAddress = mqttClientTransportConfigImplBuilder.localAddress;
        this.sslConfig = mqttClientTransportConfigImplBuilder.sslConfig;
        this.webSocketConfig = mqttClientTransportConfigImplBuilder.webSocketConfig;
        this.proxyConfig = mqttClientTransportConfigImplBuilder.proxyConfig;
        this.socketConnectTimeoutMs = mqttClientTransportConfigImplBuilder.socketConnectTimeoutMs;
        this.mqttConnectTimeoutMs = mqttClientTransportConfigImplBuilder.mqttConnectTimeoutMs;
    }
}
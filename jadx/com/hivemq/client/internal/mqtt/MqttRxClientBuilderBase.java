package com.hivemq.client.internal.mqtt;

import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttClientExecutorConfigImplBuilder;
import com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder;
import com.hivemq.client.internal.mqtt.MqttRxClientBuilderBase;
import com.hivemq.client.internal.mqtt.advanced.MqttClientAdvancedConfig;
import com.hivemq.client.internal.mqtt.datatypes.MqttClientIdentifierImpl;
import com.hivemq.client.internal.mqtt.lifecycle.MqttClientAutoReconnectImpl;
import com.hivemq.client.internal.mqtt.lifecycle.MqttClientAutoReconnectImplBuilder;
import com.hivemq.client.internal.mqtt.mqtt3.Mqtt3RxClientViewBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.MqttClientBuilder;
import com.hivemq.client.mqtt.MqttClientBuilderBase;
import com.hivemq.client.mqtt.MqttClientExecutorConfig;
import com.hivemq.client.mqtt.MqttClientExecutorConfigBuilder;
import com.hivemq.client.mqtt.MqttClientSslConfig;
import com.hivemq.client.mqtt.MqttClientSslConfigBuilder;
import com.hivemq.client.mqtt.MqttClientTransportConfig;
import com.hivemq.client.mqtt.MqttClientTransportConfigBuilder;
import com.hivemq.client.mqtt.MqttVersion;
import com.hivemq.client.mqtt.MqttWebSocketConfig;
import com.hivemq.client.mqtt.MqttWebSocketConfigBuilder;
import com.hivemq.client.mqtt.datatypes.MqttClientIdentifier;
import com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnect;
import com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnectBuilder;
import com.hivemq.client.mqtt.lifecycle.MqttClientConnectedListener;
import com.hivemq.client.mqtt.lifecycle.MqttClientDisconnectedListener;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MqttRxClientBuilderBase<B extends MqttRxClientBuilderBase<B>> extends MqttClientTransportConfigImplBuilder<B> {

    @Nullable
    private MqttClientAutoReconnectImpl autoReconnect;
    private ImmutableList.Builder<MqttClientConnectedListener> connectedListenersBuilder;
    private ImmutableList.Builder<MqttClientDisconnectedListener> disconnectedListenersBuilder;

    @NotNull
    private MqttClientExecutorConfigImpl executorConfig;

    @NotNull
    private MqttClientIdentifierImpl identifier;

    @Nullable
    private MqttClientTransportConfigImpl transportConfig;

    public static class Choose extends MqttRxClientBuilderBase<Choose> implements MqttClientBuilder {
        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientBuilderBase addConnectedListener(@Nullable MqttClientConnectedListener mqttClientConnectedListener) {
            return (MqttClientBuilderBase) super.addConnectedListener(mqttClientConnectedListener);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientBuilderBase addDisconnectedListener(@Nullable MqttClientDisconnectedListener mqttClientDisconnectedListener) {
            return (MqttClientBuilderBase) super.addDisconnectedListener(mqttClientDisconnectedListener);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientBuilderBase automaticReconnect(@Nullable MqttClientAutoReconnect mqttClientAutoReconnect) {
            return (MqttClientBuilderBase) super.automaticReconnect(mqttClientAutoReconnect);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientBuilderBase automaticReconnectWithDefaultConfig() {
            return (MqttClientBuilderBase) super.automaticReconnectWithDefaultConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientBuilderBase executorConfig(@Nullable MqttClientExecutorConfig mqttClientExecutorConfig) {
            return (MqttClientBuilderBase) super.executorConfig(mqttClientExecutorConfig);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientBuilderBase identifier(@Nullable MqttClientIdentifier mqttClientIdentifier) {
            return (MqttClientBuilderBase) super.identifier(mqttClientIdentifier);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.mqtt.MqttRxClientBuilderBase, com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
        @NotNull
        public Choose self() {
            return this;
        }

        @Override // com.hivemq.client.internal.mqtt.MqttRxClientBuilderBase, com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigImplBuilder serverAddress(@Nullable InetSocketAddress inetSocketAddress) {
            return super.serverAddress(inetSocketAddress);
        }

        @Override // com.hivemq.client.internal.mqtt.MqttRxClientBuilderBase, com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigImplBuilder serverHost(@Nullable String str) {
            return super.serverHost(str);
        }

        @Override // com.hivemq.client.internal.mqtt.MqttRxClientBuilderBase, com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigImplBuilder serverPort(int i10) {
            return super.serverPort(i10);
        }

        @Override // com.hivemq.client.internal.mqtt.MqttRxClientBuilderBase, com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigImplBuilder sslConfig(@Nullable MqttClientSslConfig mqttClientSslConfig) {
            return super.sslConfig(mqttClientSslConfig);
        }

        @Override // com.hivemq.client.internal.mqtt.MqttRxClientBuilderBase, com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigImplBuilder sslWithDefaultConfig() {
            return super.sslWithDefaultConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientBuilderBase transportConfig(@Nullable MqttClientTransportConfig mqttClientTransportConfig) {
            return (MqttClientBuilderBase) super.transportConfig(mqttClientTransportConfig);
        }

        @Override // com.hivemq.client.internal.mqtt.MqttRxClientBuilderBase, com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigImplBuilder webSocketConfig(@Nullable MqttWebSocketConfig mqttWebSocketConfig) {
            return super.webSocketConfig(mqttWebSocketConfig);
        }

        @Override // com.hivemq.client.internal.mqtt.MqttRxClientBuilderBase, com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigImplBuilder webSocketWithDefaultConfig() {
            return super.webSocketWithDefaultConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        public /* bridge */ /* synthetic */ MqttClientAutoReconnectBuilder.Nested automaticReconnect() {
            return super.automaticReconnect();
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        public /* bridge */ /* synthetic */ MqttClientExecutorConfigBuilder.Nested executorConfig() {
            return super.executorConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientBuilderBase identifier(@Nullable String str) {
            return (MqttClientBuilderBase) super.identifier(str);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        /* JADX INFO: renamed from: serverAddress, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ MqttClientBuilderBase mo6serverAddress(@Nullable InetSocketAddress inetSocketAddress) {
            return (MqttClientBuilderBase) super.serverAddress(inetSocketAddress);
        }

        @Override // com.hivemq.client.internal.mqtt.MqttRxClientBuilderBase, com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
        @NotNull
        public /* bridge */ /* synthetic */ MqttClientTransportConfigImplBuilder serverHost(@Nullable InetAddress inetAddress) {
            return super.serverHost(inetAddress);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        /* JADX INFO: renamed from: serverPort, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ MqttClientBuilderBase mo9serverPort(int i10) {
            return (MqttClientBuilderBase) super.serverPort(i10);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        /* JADX INFO: renamed from: sslConfig, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ MqttClientBuilderBase mo10sslConfig(@Nullable MqttClientSslConfig mqttClientSslConfig) {
            return (MqttClientBuilderBase) super.sslConfig(mqttClientSslConfig);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        /* JADX INFO: renamed from: sslWithDefaultConfig, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ MqttClientBuilderBase mo11sslWithDefaultConfig() {
            return (MqttClientBuilderBase) super.sslWithDefaultConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilder.Nested transportConfig() {
            return super.transportConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilder
        @NotNull
        public Mqtt3RxClientViewBuilder useMqttVersion3() {
            return new Mqtt3RxClientViewBuilder(this);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilder
        @NotNull
        public MqttRxClientBuilder useMqttVersion5() {
            return new MqttRxClientBuilder(this);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        /* JADX INFO: renamed from: webSocketConfig, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ MqttClientBuilderBase mo12webSocketConfig(@Nullable MqttWebSocketConfig mqttWebSocketConfig) {
            return (MqttClientBuilderBase) super.webSocketConfig(mqttWebSocketConfig);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        /* JADX INFO: renamed from: webSocketWithDefaultConfig, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ MqttClientBuilderBase mo13webSocketWithDefaultConfig() {
            return (MqttClientBuilderBase) super.webSocketWithDefaultConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        /* JADX INFO: renamed from: serverHost, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ MqttClientBuilderBase mo7serverHost(@Nullable String str) {
            return (MqttClientBuilderBase) super.serverHost(str);
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        public /* bridge */ /* synthetic */ MqttClientSslConfigBuilder.Nested sslConfig() {
            return super.sslConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilder.Nested webSocketConfig() {
            return super.webSocketConfig();
        }

        @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
        @NotNull
        /* JADX INFO: renamed from: serverHost, reason: collision with other method in class */
        public /* bridge */ /* synthetic */ MqttClientBuilderBase mo8serverHost(@Nullable InetAddress inetAddress) {
            return (MqttClientBuilderBase) super.serverHost(inetAddress);
        }
    }

    protected MqttRxClientBuilderBase() {
        this.identifier = MqttClientIdentifierImpl.REQUEST_CLIENT_IDENTIFIER_FROM_SERVER;
        this.transportConfig = MqttClientTransportConfigImpl.DEFAULT;
        this.executorConfig = MqttClientExecutorConfigImpl.DEFAULT;
    }

    @NotNull
    private ImmutableList<MqttClientConnectedListener> buildConnectedListeners() {
        ImmutableList.Builder<MqttClientConnectedListener> builder = this.connectedListenersBuilder;
        return builder == null ? ImmutableList.of() : builder.build();
    }

    @NotNull
    private ImmutableList<MqttClientDisconnectedListener> buildDisconnectedListeners() {
        ImmutableList.Builder<MqttClientDisconnectedListener> builder = this.disconnectedListenersBuilder;
        if (builder != null) {
            return this.autoReconnect == null ? builder.build() : ImmutableList.builder().add(this.autoReconnect).addAll(this.disconnectedListenersBuilder.build()).build();
        }
        MqttClientAutoReconnectImpl mqttClientAutoReconnectImpl = this.autoReconnect;
        return mqttClientAutoReconnectImpl == null ? ImmutableList.of() : ImmutableList.of(mqttClientAutoReconnectImpl);
    }

    @NotNull
    public B addConnectedListener(@Nullable MqttClientConnectedListener mqttClientConnectedListener) {
        Checks.notNull(mqttClientConnectedListener, "Connected listener");
        if (this.connectedListenersBuilder == null) {
            this.connectedListenersBuilder = ImmutableList.builder();
        }
        this.connectedListenersBuilder.add(mqttClientConnectedListener);
        return (B) self();
    }

    @NotNull
    public B addDisconnectedListener(@Nullable MqttClientDisconnectedListener mqttClientDisconnectedListener) {
        Checks.notNull(mqttClientDisconnectedListener, "Disconnected listener");
        if (this.disconnectedListenersBuilder == null) {
            this.disconnectedListenersBuilder = ImmutableList.builder();
        }
        this.disconnectedListenersBuilder.add(mqttClientDisconnectedListener);
        return (B) self();
    }

    @NotNull
    public B automaticReconnect(@Nullable MqttClientAutoReconnect mqttClientAutoReconnect) {
        this.autoReconnect = (MqttClientAutoReconnectImpl) Checks.notImplementedOrNull(mqttClientAutoReconnect, MqttClientAutoReconnectImpl.class, "Automatic reconnect");
        return (B) self();
    }

    @NotNull
    public B automaticReconnectWithDefaultConfig() {
        this.autoReconnect = MqttClientAutoReconnectImpl.DEFAULT;
        return (B) self();
    }

    @NotNull
    protected MqttClientConfig buildClientConfig(@NotNull MqttVersion mqttVersion, @NotNull MqttClientAdvancedConfig mqttClientAdvancedConfig, @NotNull MqttClientConfig.ConnectDefaults connectDefaults) {
        return new MqttClientConfig(mqttVersion, this.identifier, buildTransportConfig(), this.executorConfig, mqttClientAdvancedConfig, connectDefaults, buildConnectedListeners(), buildDisconnectedListeners());
    }

    @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
    @NotNull
    MqttClientTransportConfigImpl buildTransportConfig() {
        MqttClientTransportConfigImpl mqttClientTransportConfigImpl = this.transportConfig;
        return mqttClientTransportConfigImpl == null ? super.buildTransportConfig() : mqttClientTransportConfigImpl;
    }

    @NotNull
    public B executorConfig(@Nullable MqttClientExecutorConfig mqttClientExecutorConfig) {
        this.executorConfig = (MqttClientExecutorConfigImpl) Checks.notImplemented(mqttClientExecutorConfig, MqttClientExecutorConfigImpl.class, "Executor config");
        return (B) self();
    }

    @NotNull
    public B identifier(@Nullable String str) {
        this.identifier = MqttClientIdentifierImpl.of(str);
        return (B) self();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
    @NotNull
    public abstract B self();

    @NotNull
    public B transportConfig(@Nullable MqttClientTransportConfig mqttClientTransportConfig) {
        MqttClientTransportConfigImpl mqttClientTransportConfigImpl = (MqttClientTransportConfigImpl) Checks.notImplemented(mqttClientTransportConfig, MqttClientTransportConfigImpl.class, "Transport config");
        this.transportConfig = mqttClientTransportConfigImpl;
        set(mqttClientTransportConfigImpl);
        return (B) self();
    }

    @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
    @NotNull
    public B serverAddress(@Nullable InetSocketAddress inetSocketAddress) {
        this.transportConfig = null;
        return (B) super.serverAddress(inetSocketAddress);
    }

    @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
    @NotNull
    public B serverPort(int i10) {
        this.transportConfig = null;
        return (B) super.serverPort(i10);
    }

    @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
    @NotNull
    public B sslConfig(@Nullable MqttClientSslConfig mqttClientSslConfig) {
        return (B) super.sslConfig(mqttClientSslConfig);
    }

    @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
    @NotNull
    public B sslWithDefaultConfig() {
        this.transportConfig = null;
        return (B) super.sslWithDefaultConfig();
    }

    @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
    @NotNull
    public B webSocketConfig(@Nullable MqttWebSocketConfig mqttWebSocketConfig) {
        this.transportConfig = null;
        return (B) super.webSocketConfig(mqttWebSocketConfig);
    }

    @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
    @NotNull
    public B webSocketWithDefaultConfig() {
        this.transportConfig = null;
        return (B) super.webSocketWithDefaultConfig();
    }

    @NotNull
    public B identifier(@Nullable MqttClientIdentifier mqttClientIdentifier) {
        this.identifier = MqttChecks.clientIdentifier(mqttClientIdentifier);
        return (B) self();
    }

    @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
    @NotNull
    public B serverHost(@Nullable String str) {
        this.transportConfig = null;
        return (B) super.serverHost(str);
    }

    public MqttClientAutoReconnectImplBuilder.Nested<B> automaticReconnect() {
        return new MqttClientAutoReconnectImplBuilder.Nested<>(this.autoReconnect, new Function() { // from class: com.hivemq.client.internal.mqtt.y
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91413a.automaticReconnect((MqttClientAutoReconnectImpl) obj);
            }
        });
    }

    public MqttClientExecutorConfigImplBuilder.Nested<B> executorConfig() {
        return new MqttClientExecutorConfigImplBuilder.Nested<>(this.executorConfig, new Function() { // from class: com.hivemq.client.internal.mqtt.z
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91414a.executorConfig((MqttClientExecutorConfigImpl) obj);
            }
        });
    }

    protected MqttRxClientBuilderBase(@NotNull MqttRxClientBuilderBase<?> mqttRxClientBuilderBase) {
        super(mqttRxClientBuilderBase);
        this.identifier = MqttClientIdentifierImpl.REQUEST_CLIENT_IDENTIFIER_FROM_SERVER;
        this.transportConfig = MqttClientTransportConfigImpl.DEFAULT;
        this.executorConfig = MqttClientExecutorConfigImpl.DEFAULT;
        this.identifier = mqttRxClientBuilderBase.identifier;
        this.transportConfig = mqttRxClientBuilderBase.transportConfig;
        this.executorConfig = mqttRxClientBuilderBase.executorConfig;
        this.autoReconnect = mqttRxClientBuilderBase.autoReconnect;
        this.connectedListenersBuilder = mqttRxClientBuilderBase.connectedListenersBuilder;
        this.disconnectedListenersBuilder = mqttRxClientBuilderBase.disconnectedListenersBuilder;
    }

    @Override // com.hivemq.client.internal.mqtt.MqttClientTransportConfigImplBuilder
    @NotNull
    public B serverHost(@Nullable InetAddress inetAddress) {
        this.transportConfig = null;
        return (B) super.serverHost(inetAddress);
    }

    public MqttClientTransportConfigImplBuilder.Nested<B> transportConfig() {
        return new MqttClientTransportConfigImplBuilder.Nested<>(this, new Function() { // from class: com.hivemq.client.internal.mqtt.a0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91211a.transportConfig((MqttClientTransportConfigImpl) obj);
            }
        });
    }
}
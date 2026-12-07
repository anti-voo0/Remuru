package com.hivemq.client.internal.mqtt;

import com.hivemq.client.internal.mqtt.advanced.MqttClientAdvancedConfig;
import com.hivemq.client.internal.mqtt.datatypes.MqttClientIdentifierImpl;
import com.hivemq.client.internal.mqtt.ioc.ClientComponent;
import com.hivemq.client.internal.mqtt.ioc.SingletonComponent;
import com.hivemq.client.internal.mqtt.message.auth.MqttSimpleAuth;
import com.hivemq.client.internal.mqtt.message.publish.MqttWillPublish;
import com.hivemq.client.internal.netty.NettyEventLoopProvider;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import com.hivemq.client.internal.shaded.io.netty.handler.ssl.SslContext;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.ExecutorUtil;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.MqttClientState;
import com.hivemq.client.mqtt.MqttVersion;
import com.hivemq.client.mqtt.datatypes.MqttClientIdentifier;
import com.hivemq.client.mqtt.lifecycle.MqttClientAutoReconnect;
import com.hivemq.client.mqtt.lifecycle.MqttClientConnectedListener;
import com.hivemq.client.mqtt.lifecycle.MqttClientDisconnectedListener;
import com.hivemq.client.mqtt.mqtt5.Mqtt5ClientConfig;
import com.hivemq.client.mqtt.mqtt5.Mqtt5ClientConnectionConfig;
import com.hivemq.client.mqtt.mqtt5.auth.Mqtt5EnhancedAuthMechanism;
import com.hivemq.client.mqtt.mqtt5.message.auth.Mqtt5SimpleAuth;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5WillPublish;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class MqttClientConfig implements Mqtt5ClientConfig {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @NotNull
    private final MqttClientAdvancedConfig advancedConfig;

    @NotNull
    private volatile MqttClientIdentifierImpl clientIdentifier;

    @NotNull
    private final ConnectDefaults connectDefaults;

    @NotNull
    private final ImmutableList<MqttClientConnectedListener> connectedListeners;

    @Nullable
    private volatile MqttClientConnectionConfig connectionConfig;

    @Nullable
    private SslContext currentSslContext;

    @NotNull
    private MqttClientTransportConfigImpl currentTransportConfig;

    @NotNull
    private final ImmutableList<MqttClientDisconnectedListener> disconnectedListeners;

    @Nullable
    private volatile EventLoop eventLoop;
    private long eventLoopAcquireCount;
    private int eventLoopAcquires;

    @NotNull
    private final MqttClientExecutorConfigImpl executorConfig;

    @NotNull
    private final MqttVersion mqttVersion;
    private boolean republishIfSessionExpired;
    private boolean resubscribeIfSessionExpired;

    @NotNull
    private final MqttClientTransportConfigImpl transportConfig;

    @NotNull
    private final ClientComponent clientComponent = SingletonComponent.INSTANCE.clientComponentBuilder().clientConfig(this).build();

    @NotNull
    private final AtomicReference<MqttClientState> state = new AtomicReference<>(MqttClientState.DISCONNECTED);

    public static class ConnectDefaults {

        @NotNull
        private static final ConnectDefaults EMPTY = new ConnectDefaults(null, null, null);

        @Nullable
        final Mqtt5EnhancedAuthMechanism enhancedAuthMechanism;

        @Nullable
        final MqttSimpleAuth simpleAuth;

        @Nullable
        final MqttWillPublish willPublish;

        private ConnectDefaults(@Nullable MqttSimpleAuth mqttSimpleAuth, @Nullable Mqtt5EnhancedAuthMechanism mqtt5EnhancedAuthMechanism, @Nullable MqttWillPublish mqttWillPublish) {
            this.simpleAuth = mqttSimpleAuth;
            this.enhancedAuthMechanism = mqtt5EnhancedAuthMechanism;
            this.willPublish = mqttWillPublish;
        }

        @NotNull
        public static ConnectDefaults of(@Nullable MqttSimpleAuth mqttSimpleAuth, @Nullable Mqtt5EnhancedAuthMechanism mqtt5EnhancedAuthMechanism, @Nullable MqttWillPublish mqttWillPublish) {
            return (mqttSimpleAuth == null && mqtt5EnhancedAuthMechanism == null && mqttWillPublish == null) ? EMPTY : new ConnectDefaults(mqttSimpleAuth, mqtt5EnhancedAuthMechanism, mqttWillPublish);
        }

        @Nullable
        public Mqtt5EnhancedAuthMechanism getEnhancedAuthMechanism() {
            return this.enhancedAuthMechanism;
        }

        @Nullable
        public MqttSimpleAuth getSimpleAuth() {
            return this.simpleAuth;
        }

        @Nullable
        public MqttWillPublish getWillPublish() {
            return this.willPublish;
        }
    }

    public MqttClientConfig(@NotNull MqttVersion mqttVersion, @NotNull MqttClientIdentifierImpl mqttClientIdentifierImpl, @NotNull MqttClientTransportConfigImpl mqttClientTransportConfigImpl, @NotNull MqttClientExecutorConfigImpl mqttClientExecutorConfigImpl, @NotNull MqttClientAdvancedConfig mqttClientAdvancedConfig, @NotNull ConnectDefaults connectDefaults, @NotNull ImmutableList<MqttClientConnectedListener> immutableList, @NotNull ImmutableList<MqttClientDisconnectedListener> immutableList2) {
        this.mqttVersion = mqttVersion;
        this.clientIdentifier = mqttClientIdentifierImpl;
        this.transportConfig = mqttClientTransportConfigImpl;
        this.executorConfig = mqttClientExecutorConfigImpl;
        this.advancedConfig = mqttClientAdvancedConfig;
        this.connectDefaults = connectDefaults;
        this.connectedListeners = immutableList;
        this.disconnectedListeners = immutableList2;
        this.currentTransportConfig = mqttClientTransportConfigImpl;
    }

    public static /* synthetic */ void a(MqttClientConfig mqttClientConfig, long j10) {
        synchronized (mqttClientConfig.state) {
            try {
                if (j10 == mqttClientConfig.eventLoopAcquireCount) {
                    mqttClientConfig.eventLoop = null;
                    NettyEventLoopProvider.INSTANCE.releaseEventLoop(mqttClientConfig.executorConfig.getRawNettyExecutor());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public EventLoop acquireEventLoop() {
        EventLoop eventLoopAcquireEventLoop;
        synchronized (this.state) {
            try {
                this.eventLoopAcquires++;
                this.eventLoopAcquireCount++;
                eventLoopAcquireEventLoop = this.eventLoop;
                if (eventLoopAcquireEventLoop == null) {
                    eventLoopAcquireEventLoop = NettyEventLoopProvider.INSTANCE.acquireEventLoop(this.executorConfig.getRawNettyExecutor(), this.executorConfig.getRawNettyThreads());
                    this.eventLoop = eventLoopAcquireEventLoop;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eventLoopAcquireEventLoop;
    }

    public boolean executeInEventLoop(@NotNull Runnable runnable) {
        EventLoop eventLoop = this.eventLoop;
        if (eventLoop == null) {
            return false;
        }
        return ExecutorUtil.execute(eventLoop, runnable);
    }

    @Override // com.hivemq.client.mqtt.MqttClientConfig
    @NotNull
    public Optional<MqttClientAutoReconnect> getAutomaticReconnect() {
        ImmutableList.ImmutableListIterator<MqttClientDisconnectedListener> it = this.disconnectedListeners.iterator();
        while (it.hasNext()) {
            MqttClientDisconnectedListener next = it.next();
            if (next instanceof MqttClientAutoReconnect) {
                return Optional.of((MqttClientAutoReconnect) next);
            }
        }
        return Optional.empty();
    }

    @NotNull
    public ClientComponent getClientComponent() {
        return this.clientComponent;
    }

    @Override // com.hivemq.client.mqtt.MqttClientConfig
    @NotNull
    public Optional<MqttClientIdentifier> getClientIdentifier() {
        return this.clientIdentifier == MqttClientIdentifierImpl.REQUEST_CLIENT_IDENTIFIER_FROM_SERVER ? Optional.empty() : Optional.of(this.clientIdentifier);
    }

    @NotNull
    public ConnectDefaults getConnectDefaults() {
        return this.connectDefaults;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5ClientConfig, com.hivemq.client.mqtt.MqttClientConfig
    @NotNull
    public Optional<Mqtt5ClientConnectionConfig> getConnectionConfig() {
        return Optional.ofNullable(this.connectionConfig);
    }

    @Nullable
    public SslContext getCurrentSslContext() {
        return this.currentSslContext;
    }

    @NotNull
    public MqttClientTransportConfigImpl getCurrentTransportConfig() {
        return this.currentTransportConfig;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5ClientConfig
    @NotNull
    public Optional<Mqtt5EnhancedAuthMechanism> getEnhancedAuthMechanism() {
        return Optional.ofNullable(this.connectDefaults.enhancedAuthMechanism);
    }

    @Override // com.hivemq.client.mqtt.MqttClientConfig
    @NotNull
    public MqttVersion getMqttVersion() {
        return this.mqttVersion;
    }

    @NotNull
    public MqttClientIdentifierImpl getRawClientIdentifier() {
        return this.clientIdentifier;
    }

    @Nullable
    public MqttClientConnectionConfig getRawConnectionConfig() {
        return this.connectionConfig;
    }

    @NotNull
    public AtomicReference<MqttClientState> getRawState() {
        return this.state;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5ClientConfig
    @NotNull
    public Optional<Mqtt5SimpleAuth> getSimpleAuth() {
        return Optional.ofNullable(this.connectDefaults.simpleAuth);
    }

    @Override // com.hivemq.client.mqtt.MqttClientConfig
    @NotNull
    public MqttClientState getState() {
        return this.state.get();
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5ClientConfig
    @NotNull
    public Optional<Mqtt5WillPublish> getWillPublish() {
        return Optional.ofNullable(this.connectDefaults.willPublish);
    }

    public boolean isRepublishIfSessionExpired() {
        return this.republishIfSessionExpired;
    }

    public boolean isResubscribeIfSessionExpired() {
        return this.resubscribeIfSessionExpired;
    }

    public void releaseEventLoop() {
        synchronized (this.state) {
            try {
                int i10 = this.eventLoopAcquires - 1;
                this.eventLoopAcquires = i10;
                if (i10 == 0) {
                    EventLoop eventLoop = this.eventLoop;
                    final long j10 = this.eventLoopAcquireCount;
                    eventLoop.execute(new Runnable() { // from class: com.hivemq.client.internal.mqtt.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            MqttClientConfig.a(this.f91348a, j10);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setClientIdentifier(@NotNull MqttClientIdentifierImpl mqttClientIdentifierImpl) {
        this.clientIdentifier = mqttClientIdentifierImpl;
    }

    public void setConnectionConfig(@Nullable MqttClientConnectionConfig mqttClientConnectionConfig) {
        this.connectionConfig = mqttClientConnectionConfig;
    }

    public void setCurrentSslContext(@Nullable SslContext sslContext) {
        this.currentSslContext = sslContext;
    }

    public void setCurrentTransportConfig(@NotNull MqttClientTransportConfigImpl mqttClientTransportConfigImpl) {
        if (this.currentTransportConfig.equals(mqttClientTransportConfigImpl)) {
            return;
        }
        this.currentTransportConfig = mqttClientTransportConfigImpl;
        this.currentSslContext = null;
    }

    public void setRepublishIfSessionExpired(boolean z10) {
        this.republishIfSessionExpired = z10;
    }

    public void setResubscribeIfSessionExpired(boolean z10) {
        this.resubscribeIfSessionExpired = z10;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5ClientConfig
    @NotNull
    public MqttClientAdvancedConfig getAdvancedConfig() {
        return this.advancedConfig;
    }

    @Override // com.hivemq.client.mqtt.MqttClientConfig
    @NotNull
    public ImmutableList<MqttClientConnectedListener> getConnectedListeners() {
        return this.connectedListeners;
    }

    @Override // com.hivemq.client.mqtt.MqttClientConfig
    @NotNull
    public ImmutableList<MqttClientDisconnectedListener> getDisconnectedListeners() {
        return this.disconnectedListeners;
    }

    @Override // com.hivemq.client.mqtt.MqttClientConfig
    @NotNull
    public MqttClientExecutorConfigImpl getExecutorConfig() {
        return this.executorConfig;
    }

    @Override // com.hivemq.client.mqtt.MqttClientConfig
    @NotNull
    public MqttClientTransportConfigImpl getTransportConfig() {
        return this.transportConfig;
    }
}
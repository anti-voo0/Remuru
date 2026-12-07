package com.hivemq.client.internal.mqtt.mqtt3;

import com.hivemq.client.internal.mqtt.MqttAsyncClient;
import com.hivemq.client.internal.mqtt.MqttBlockingClient;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttRxClient;
import com.hivemq.client.internal.mqtt.MqttRxClientBuilderBase;
import com.hivemq.client.internal.mqtt.advanced.MqttClientAdvancedConfig;
import com.hivemq.client.internal.mqtt.message.auth.MqttSimpleAuth;
import com.hivemq.client.internal.mqtt.message.auth.mqtt3.Mqtt3SimpleAuthView;
import com.hivemq.client.internal.mqtt.message.auth.mqtt3.Mqtt3SimpleAuthViewBuilder;
import com.hivemq.client.internal.mqtt.message.publish.MqttWillPublish;
import com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishView;
import com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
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
import com.hivemq.client.mqtt.mqtt3.Mqtt3ClientBuilder;
import com.hivemq.client.mqtt.mqtt3.message.auth.Mqtt3SimpleAuth;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3Publish;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public class Mqtt3RxClientViewBuilder extends MqttRxClientBuilderBase<Mqtt3RxClientViewBuilder> implements Mqtt3ClientBuilder {

    @Nullable
    private MqttSimpleAuth simpleAuth;

    @Nullable
    private MqttWillPublish willPublish;

    public Mqtt3RxClientViewBuilder() {
    }

    @NotNull
    private MqttAsyncClient buildAsyncDelegate() {
        return buildRxDelegate().toAsync();
    }

    @NotNull
    private MqttBlockingClient buildBlockingDelegate() {
        return buildRxDelegate().toBlocking();
    }

    @NotNull
    private MqttClientConfig buildClientConfig() {
        return buildClientConfig(MqttVersion.MQTT_3_1_1, MqttClientAdvancedConfig.DEFAULT, MqttClientConfig.ConnectDefaults.of(this.simpleAuth, null, this.willPublish));
    }

    @NotNull
    private MqttRxClient buildRxDelegate() {
        return new MqttRxClient(buildClientConfig());
    }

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
    public Mqtt3RxClientViewBuilder self() {
        return this;
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    @NotNull
    /* JADX INFO: renamed from: serverAddress */
    public /* bridge */ /* synthetic */ MqttClientBuilderBase mo6serverAddress(@Nullable InetSocketAddress inetSocketAddress) {
        return (MqttClientBuilderBase) super.serverAddress(inetSocketAddress);
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    @NotNull
    /* JADX INFO: renamed from: serverHost */
    public /* bridge */ /* synthetic */ MqttClientBuilderBase mo7serverHost(@Nullable String str) {
        return (MqttClientBuilderBase) super.serverHost(str);
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    @NotNull
    /* JADX INFO: renamed from: serverPort */
    public /* bridge */ /* synthetic */ MqttClientBuilderBase mo9serverPort(int i10) {
        return (MqttClientBuilderBase) super.serverPort(i10);
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    @NotNull
    /* JADX INFO: renamed from: sslConfig */
    public /* bridge */ /* synthetic */ MqttClientBuilderBase mo10sslConfig(@Nullable MqttClientSslConfig mqttClientSslConfig) {
        return (MqttClientBuilderBase) super.sslConfig(mqttClientSslConfig);
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    @NotNull
    /* JADX INFO: renamed from: sslWithDefaultConfig */
    public /* bridge */ /* synthetic */ MqttClientBuilderBase mo11sslWithDefaultConfig() {
        return (MqttClientBuilderBase) super.sslWithDefaultConfig();
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    @NotNull
    public /* bridge */ /* synthetic */ MqttClientBuilderBase transportConfig(@Nullable MqttClientTransportConfig mqttClientTransportConfig) {
        return (MqttClientBuilderBase) super.transportConfig(mqttClientTransportConfig);
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    @NotNull
    /* JADX INFO: renamed from: webSocketConfig */
    public /* bridge */ /* synthetic */ MqttClientBuilderBase mo12webSocketConfig(@Nullable MqttWebSocketConfig mqttWebSocketConfig) {
        return (MqttClientBuilderBase) super.webSocketConfig(mqttWebSocketConfig);
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    @NotNull
    /* JADX INFO: renamed from: webSocketWithDefaultConfig */
    public /* bridge */ /* synthetic */ MqttClientBuilderBase mo13webSocketWithDefaultConfig() {
        return (MqttClientBuilderBase) super.webSocketWithDefaultConfig();
    }

    public Mqtt3RxClientViewBuilder(@NotNull MqttRxClientBuilderBase<?> mqttRxClientBuilderBase) {
        super(mqttRxClientBuilderBase);
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    public /* bridge */ /* synthetic */ MqttClientAutoReconnectBuilder.Nested automaticReconnect() {
        return super.automaticReconnect();
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3ClientBuilder
    @NotNull
    public Mqtt3RxClientView build() {
        return buildRx();
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3ClientBuilder
    @NotNull
    public Mqtt3AsyncClientView buildAsync() {
        return new Mqtt3AsyncClientView(buildAsyncDelegate());
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3ClientBuilder
    @NotNull
    public Mqtt3BlockingClientView buildBlocking() {
        return new Mqtt3BlockingClientView(buildBlockingDelegate());
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3ClientBuilder
    @NotNull
    public Mqtt3RxClientView buildRx() {
        return new Mqtt3RxClientView(buildRxDelegate());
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
    /* JADX INFO: renamed from: serverHost */
    public /* bridge */ /* synthetic */ MqttClientBuilderBase mo8serverHost(@Nullable InetAddress inetAddress) {
        return (MqttClientBuilderBase) super.serverHost(inetAddress);
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    public /* bridge */ /* synthetic */ MqttClientSslConfigBuilder.Nested sslConfig() {
        return super.sslConfig();
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    public /* bridge */ /* synthetic */ MqttClientTransportConfigBuilder.Nested transportConfig() {
        return super.transportConfig();
    }

    @Override // com.hivemq.client.mqtt.MqttClientBuilderBase
    public /* bridge */ /* synthetic */ MqttWebSocketConfigBuilder.Nested webSocketConfig() {
        return super.webSocketConfig();
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3ClientBuilder
    @NotNull
    public Mqtt3RxClientViewBuilder simpleAuth(@Nullable Mqtt3SimpleAuth mqtt3SimpleAuth) {
        this.simpleAuth = mqtt3SimpleAuth == null ? null : ((Mqtt3SimpleAuthView) Checks.notImplemented(mqtt3SimpleAuth, Mqtt3SimpleAuthView.class, "Simple auth")).getDelegate();
        return this;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3ClientBuilder
    @NotNull
    public Mqtt3RxClientViewBuilder willPublish(@Nullable Mqtt3Publish mqtt3Publish) {
        this.willPublish = mqtt3Publish == null ? null : ((Mqtt3PublishView) Checks.notImplemented(mqtt3Publish, Mqtt3PublishView.class, "Will publish")).getDelegate().asWill();
        return this;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3ClientBuilder
    public Mqtt3SimpleAuthViewBuilder.Nested<Mqtt3RxClientViewBuilder> simpleAuth() {
        return new Mqtt3SimpleAuthViewBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.mqtt3.x
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91401a.simpleAuth((Mqtt3SimpleAuth) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3ClientBuilder
    public Mqtt3PublishViewBuilder.WillNested<Mqtt3RxClientViewBuilder> willPublish() {
        return new Mqtt3PublishViewBuilder.WillNested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.mqtt3.y
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91402a.willPublish((Mqtt3Publish) obj);
            }
        });
    }
}
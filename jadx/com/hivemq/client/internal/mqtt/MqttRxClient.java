package com.hivemq.client.internal.mqtt;

import com.hivemq.client.internal.mqtt.handler.auth.MqttReAuthCompletable;
import com.hivemq.client.internal.mqtt.handler.connect.MqttConnAckSingle;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectCompletable;
import com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttGlobalIncomingPublishFlowable;
import com.hivemq.client.internal.mqtt.handler.publish.incoming.MqttSubscribedPublishFlowable;
import com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttAckFlowable;
import com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttAckSingle;
import com.hivemq.client.internal.mqtt.handler.publish.outgoing.MqttAckSingleFlowable;
import com.hivemq.client.internal.mqtt.handler.subscribe.MqttSubAckSingle;
import com.hivemq.client.internal.mqtt.handler.subscribe.MqttUnsubAckSingle;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectBuilder;
import com.hivemq.client.internal.mqtt.message.disconnect.MqttDisconnect;
import com.hivemq.client.internal.mqtt.message.disconnect.MqttDisconnectBuilder;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribe;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribeBuilder;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribe;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribeBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.MqttGlobalPublishFilter;
import com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5Connect;
import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAck;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5Disconnect;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscribe;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAck;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5Unsubscribe;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.unsuback.Mqtt5UnsubAck;
import com.hivemq.client.rx.FlowableWithSingle;
import io.reactivex.j0;
import io.reactivex.k0;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public class MqttRxClient implements Mqtt5RxClient {

    @NotNull
    private static final qb.o<Mqtt5Publish, MqttPublish> PUBLISH_MAPPER = new u();

    @NotNull
    private final MqttClientConfig clientConfig;

    private class MqttSubscribePublishesBuilder extends MqttSubscribeBuilder.Publishes<FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck>> {
        private MqttSubscribePublishesBuilder() {
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilder.Publishes.Args
        @NotNull
        public FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck> applySubscribe() {
            return MqttRxClient.this.subscribePublishes(build(), this.manualAcknowledgement);
        }
    }

    public MqttRxClient(@NotNull MqttClientConfig mqttClientConfig) {
        this.clientConfig = mqttClientConfig;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public k0<Mqtt5ConnAck> connect() {
        return connect(MqttConnect.DEFAULT);
    }

    @NotNull
    k0<Mqtt5ConnAck> connectUnsafe(@NotNull MqttConnect mqttConnect) {
        return new MqttConnAckSingle(this.clientConfig, mqttConnect);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public io.reactivex.c disconnect() {
        return disconnect(MqttDisconnect.DEFAULT);
    }

    @NotNull
    io.reactivex.c disconnectUnsafe(@NotNull MqttDisconnect mqttDisconnect) {
        return new MqttDisconnectCompletable(this.clientConfig, mqttDisconnect);
    }

    @NotNull
    k0<Mqtt5PublishResult> publish(@NotNull MqttPublish mqttPublish) {
        return publishUnsafe(mqttPublish).observeOn(this.clientConfig.getExecutorConfig().getApplicationScheduler());
    }

    @NotNull
    k0<Mqtt5PublishResult> publishUnsafe(@NotNull MqttPublish mqttPublish) {
        return new MqttAckSingle(this.clientConfig, mqttPublish);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public io.reactivex.l<Mqtt5Publish> publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter) {
        return publishes(mqttGlobalPublishFilter, false);
    }

    @NotNull
    io.reactivex.l<Mqtt5Publish> publishesUnsafe(@NotNull MqttGlobalPublishFilter mqttGlobalPublishFilter, boolean z10) {
        return new MqttGlobalIncomingPublishFlowable(mqttGlobalPublishFilter, this.clientConfig, z10);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public io.reactivex.c reauth() {
        return reauthUnsafe().observeOn(this.clientConfig.getExecutorConfig().getApplicationScheduler());
    }

    @NotNull
    io.reactivex.c reauthUnsafe() {
        return new MqttReAuthCompletable(this.clientConfig);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public k0<Mqtt5SubAck> subscribe(@Nullable Mqtt5Subscribe mqtt5Subscribe) {
        return subscribe(MqttChecks.subscribe(mqtt5Subscribe));
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck> subscribePublishes(@Nullable Mqtt5Subscribe mqtt5Subscribe) {
        return subscribePublishes(mqtt5Subscribe, false);
    }

    @NotNull
    FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck> subscribePublishesUnsafe(@NotNull MqttSubscribe mqttSubscribe, boolean z10) {
        return new MqttSubscribedPublishFlowable(mqttSubscribe, this.clientConfig, z10);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck> subscribeStream(@NotNull Mqtt5Subscribe mqtt5Subscribe) {
        return subscribePublishes(mqtt5Subscribe);
    }

    @NotNull
    k0<Mqtt5SubAck> subscribeUnsafe(@NotNull MqttSubscribe mqttSubscribe) {
        return new MqttSubAckSingle(mqttSubscribe, this.clientConfig);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public k0<Mqtt5UnsubAck> unsubscribe(@Nullable Mqtt5Unsubscribe mqtt5Unsubscribe) {
        return unsubscribe(MqttChecks.unsubscribe(mqtt5Unsubscribe));
    }

    @NotNull
    k0<Mqtt5UnsubAck> unsubscribeUnsafe(@NotNull MqttUnsubscribe mqttUnsubscribe) {
        return new MqttUnsubAckSingle(mqttUnsubscribe, this.clientConfig);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public k0<Mqtt5ConnAck> connect(@Nullable Mqtt5Connect mqtt5Connect) {
        return connect(MqttChecks.connect(mqtt5Connect));
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    public MqttConnectBuilder.Nested<k0<Mqtt5ConnAck>> connectWith() {
        return new MqttConnectBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.p
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91405a.connect((MqttConnect) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public io.reactivex.c disconnect(@Nullable Mqtt5Disconnect mqtt5Disconnect) {
        return disconnect(MqttChecks.disconnect(mqtt5Disconnect));
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    public MqttDisconnectBuilder.Nested<io.reactivex.c> disconnectWith() {
        return new MqttDisconnectBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.q
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91406a.disconnect((MqttDisconnect) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public io.reactivex.l<Mqtt5PublishResult> publish(@Nullable io.reactivex.l<Mqtt5Publish> lVar) {
        Checks.notNull(lVar, "Publish flowable");
        return publish(lVar, PUBLISH_MAPPER);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public io.reactivex.l<Mqtt5Publish> publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter, boolean z10) {
        Checks.notNull(mqttGlobalPublishFilter, "Global publish filter");
        return publishesUnsafe(mqttGlobalPublishFilter, z10).observeOn(this.clientConfig.getExecutorConfig().getApplicationScheduler(), true);
    }

    @NotNull
    k0<Mqtt5SubAck> subscribe(@NotNull MqttSubscribe mqttSubscribe) {
        return subscribeUnsafe(mqttSubscribe).observeOn(this.clientConfig.getExecutorConfig().getApplicationScheduler());
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck> subscribePublishes(@Nullable Mqtt5Subscribe mqtt5Subscribe, boolean z10) {
        return subscribePublishes(MqttChecks.subscribe(mqtt5Subscribe), z10);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    @NotNull
    public MqttSubscribePublishesBuilder subscribePublishesWith() {
        return new MqttSubscribePublishesBuilder();
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    public MqttSubscribeBuilder.Nested<FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck>> subscribeStreamWith() {
        return new MqttSubscribeBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91409a.subscribeStream((MqttSubscribe) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    public MqttSubscribeBuilder.Nested<k0<Mqtt5SubAck>> subscribeWith() {
        return new MqttSubscribeBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.r
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91407a.subscribe((MqttSubscribe) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5Client
    @NotNull
    public MqttAsyncClient toAsync() {
        return new MqttAsyncClient(this);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5Client
    @NotNull
    public MqttBlockingClient toBlocking() {
        return new MqttBlockingClient(this);
    }

    @NotNull
    k0<Mqtt5UnsubAck> unsubscribe(@NotNull MqttUnsubscribe mqttUnsubscribe) {
        return unsubscribeUnsafe(mqttUnsubscribe).observeOn(this.clientConfig.getExecutorConfig().getApplicationScheduler());
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5RxClient
    public MqttUnsubscribeBuilder.Nested<k0<Mqtt5UnsubAck>> unsubscribeWith() {
        return new MqttUnsubscribeBuilder.Nested<>(new Function() { // from class: com.hivemq.client.internal.mqtt.s
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91408a.unsubscribe((MqttUnsubscribe) obj);
            }
        });
    }

    @NotNull
    k0<Mqtt5ConnAck> connect(@NotNull MqttConnect mqttConnect) {
        return connectUnsafe(mqttConnect).observeOn(this.clientConfig.getExecutorConfig().getApplicationScheduler());
    }

    @NotNull
    io.reactivex.c disconnect(@NotNull MqttDisconnect mqttDisconnect) {
        return disconnectUnsafe(mqttDisconnect).observeOn(this.clientConfig.getExecutorConfig().getApplicationScheduler());
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5Client, com.hivemq.client.mqtt.MqttClient
    @NotNull
    public MqttClientConfig getConfig() {
        return this.clientConfig;
    }

    @NotNull
    FlowableWithSingle<Mqtt5Publish, Mqtt5SubAck> subscribePublishes(@NotNull MqttSubscribe mqttSubscribe, boolean z10) {
        return subscribePublishesUnsafe(mqttSubscribe, z10).observeOnBoth(this.clientConfig.getExecutorConfig().getApplicationScheduler(), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public <P> io.reactivex.l<Mqtt5PublishResult> publish(@NotNull io.reactivex.l<P> lVar, @NotNull qb.o<P, MqttPublish> oVar) {
        j0 applicationScheduler = this.clientConfig.getExecutorConfig().getApplicationScheduler();
        if (lVar instanceof rb.m) {
            Object objCall = ((rb.m) lVar).call();
            if (objCall == null) {
                return io.reactivex.l.empty();
            }
            try {
                return new MqttAckSingleFlowable(this.clientConfig, (MqttPublish) oVar.apply(objCall)).observeOn(applicationScheduler, true);
            } catch (Throwable th) {
                return io.reactivex.l.error(th);
            }
        }
        return new MqttAckFlowable(this.clientConfig, lVar.subscribeOn(applicationScheduler).map(oVar)).observeOn(applicationScheduler, true);
    }
}
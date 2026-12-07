package com.hivemq.client.internal.mqtt;

import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnectBuilder;
import com.hivemq.client.internal.mqtt.message.disconnect.MqttDisconnect;
import com.hivemq.client.internal.mqtt.message.disconnect.MqttDisconnectBuilder;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublishBuilder;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribe;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribeBuilder;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribe;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribeBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.rx.RxFutureConverter;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.MqttGlobalPublishFilter;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilder;
import com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserProperties;
import com.hivemq.client.mqtt.mqtt5.datatypes.Mqtt5UserPropertiesBuilder;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5Connect;
import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAck;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5Disconnect;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5RetainHandling;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscribe;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilderBase;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscription;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilder;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAck;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5Unsubscribe;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.unsuback.Mqtt5UnsubAck;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes5.dex */
public class MqttAsyncClient implements Mqtt5AsyncClient {

    @NotNull
    private final MqttRxClient delegate;

    private static class CallbackSubscriber implements io.reactivex.q<Mqtt5Publish> {

        @NotNull
        private final Consumer<Mqtt5Publish> callback;

        @Override // org.reactivestreams.v
        public void onComplete() {
        }

        @Override // org.reactivestreams.v
        public void onError(@NotNull Throwable th) {
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(@NotNull org.reactivestreams.w wVar) {
            wVar.request(Long.MAX_VALUE);
        }

        private CallbackSubscriber(@NotNull Consumer<Mqtt5Publish> consumer) {
            this.callback = consumer;
        }

        @Override // org.reactivestreams.v
        public void onNext(@NotNull Mqtt5Publish mqtt5Publish) {
            this.callback.accept(mqtt5Publish);
        }
    }

    private class MqttSubscribeAndCallbackBuilder extends MqttSubscribeBuilder<MqttSubscribeAndCallbackBuilder> implements Mqtt5AsyncClient.Mqtt5SubscribeAndCallbackBuilder.Start.Complete, Mqtt5AsyncClient.Mqtt5SubscribeAndCallbackBuilder.Call.Ex {

        @Nullable
        private Consumer<Mqtt5Publish> callback;

        @Nullable
        private Executor executor;
        private boolean manualAcknowledgement;

        private MqttSubscribeAndCallbackBuilder() {
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscribeBuilderBase.Complete addSubscription(@Nullable Mqtt5Subscription mqtt5Subscription) {
            return (Mqtt5SubscribeBuilderBase.Complete) super.addSubscription(mqtt5Subscription);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscribeBuilderBase.Complete addSubscriptions(@Nullable Collection collection) {
            return (Mqtt5SubscribeBuilderBase.Complete) super.addSubscriptions((Collection<? extends Mqtt5Subscription>) collection);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient.Mqtt5SubscribeAndCallbackBuilder.Call
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5AsyncClient.Mqtt5SubscribeAndCallbackBuilder.Call.Ex callback(@Nullable Consumer consumer) {
            return callback((Consumer<Mqtt5Publish>) consumer);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete noLocal(boolean z10) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.noLocal(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.qos(mqttQos);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete retainAsPublished(boolean z10) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.retainAsPublished(z10);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete retainHandling(@Nullable Mqtt5RetainHandling mqtt5RetainHandling) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.retainHandling(mqtt5RetainHandling);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribeBuilder
        @NotNull
        public MqttSubscribeAndCallbackBuilder self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient.Mqtt5SubscribeAndCallbackBuilder.Call
        @NotNull
        public CompletableFuture<Mqtt5SubAck> send() {
            MqttSubscribe mqttSubscribeBuild = build();
            Consumer<Mqtt5Publish> consumer = this.callback;
            if (consumer != null) {
                Executor executor = this.executor;
                return executor == null ? MqttAsyncClient.this.subscribe(mqttSubscribeBuild, consumer, this.manualAcknowledgement) : MqttAsyncClient.this.subscribe(mqttSubscribeBuild, consumer, executor, this.manualAcknowledgement);
            }
            Checks.state(this.executor == null, "Executor must not be given if callback is null.");
            Checks.state(!this.manualAcknowledgement, "Manual acknowledgement must not be true if callback is null.");
            return MqttAsyncClient.this.subscribe(mqttSubscribeBuild);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested topicFilter() {
            return super.topicFilter();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilderBase.Complete
        public /* bridge */ /* synthetic */ Mqtt5UserPropertiesBuilder.Nested userProperties() {
            return super.userProperties();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilderBase
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilder.Nested addSubscription() {
            return super.addSubscription();
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscribeBuilderBase.Complete addSubscriptions(@Nullable Stream stream) {
            return (Mqtt5SubscribeBuilderBase.Complete) super.addSubscriptions((Stream<? extends Mqtt5Subscription>) stream);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient.Mqtt5SubscribeAndCallbackBuilder.Call
        @NotNull
        public MqttSubscribeAndCallbackBuilder callback(@Nullable Consumer<Mqtt5Publish> consumer) {
            this.callback = (Consumer) Checks.notNull(consumer, "Callback");
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient.Mqtt5SubscribeAndCallbackBuilder.Call.Ex
        @NotNull
        public MqttSubscribeAndCallbackBuilder executor(@Nullable Executor executor) {
            this.executor = (Executor) Checks.notNull(executor, "Executor");
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient.Mqtt5SubscribeAndCallbackBuilder.Call.Ex
        @NotNull
        public MqttSubscribeAndCallbackBuilder manualAcknowledgement(boolean z10) {
            this.manualAcknowledgement = z10;
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete topicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.topicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscribeBuilderBase.Complete userProperties(@Nullable Mqtt5UserProperties mqtt5UserProperties) {
            return (Mqtt5SubscribeBuilderBase.Complete) super.userProperties(mqtt5UserProperties);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscribeBuilderBase.Complete addSubscriptions(@Nullable Mqtt5Subscription[] mqtt5SubscriptionArr) {
            return (Mqtt5SubscribeBuilderBase.Complete) super.addSubscriptions(mqtt5SubscriptionArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5SubscriptionBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt5SubscriptionBuilderBase.Complete topicFilter(@Nullable String str) {
            return (Mqtt5SubscriptionBuilderBase.Complete) super.topicFilter(str);
        }
    }

    MqttAsyncClient(@NotNull MqttRxClient mqttRxClient) {
        this.delegate = mqttRxClient;
    }

    public static /* synthetic */ void a(CompletableFuture completableFuture, Mqtt5SubAck mqtt5SubAck, Throwable th) {
        if (th != null) {
            completableFuture.completeExceptionally(th);
            return;
        }
        try {
            completableFuture.complete(MqttBlockingClient.handleSubAck(mqtt5SubAck));
        } catch (Throwable th2) {
            completableFuture.completeExceptionally(th2);
        }
    }

    public static /* synthetic */ void b(CompletableFuture completableFuture, Mqtt5UnsubAck mqtt5UnsubAck, Throwable th) {
        if (th != null) {
            completableFuture.completeExceptionally(th);
            return;
        }
        try {
            completableFuture.complete(MqttBlockingClient.handleUnsubAck(mqtt5UnsubAck));
        } catch (Throwable th2) {
            completableFuture.completeExceptionally(th2);
        }
    }

    @NotNull
    private static CompletableFuture<Mqtt5SubAck> handleSubAck(@NotNull CompletableFuture<Mqtt5SubAck> completableFuture, @NotNull MqttSubscribe mqttSubscribe) {
        if (mqttSubscribe.getSubscriptions().size() == 1) {
            return completableFuture;
        }
        final CompletableFuture<Mqtt5SubAck> completableFuture2 = new CompletableFuture<>();
        completableFuture.whenComplete(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.a
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                MqttAsyncClient.a(completableFuture2, (Mqtt5SubAck) obj, (Throwable) obj2);
            }
        });
        return completableFuture2;
    }

    @NotNull
    private static CompletableFuture<Mqtt5UnsubAck> handleUnsubAck(@NotNull CompletableFuture<Mqtt5UnsubAck> completableFuture, @NotNull MqttUnsubscribe mqttUnsubscribe) {
        if (mqttUnsubscribe.getTopicFilters().size() == 1) {
            return completableFuture;
        }
        final CompletableFuture<Mqtt5UnsubAck> completableFuture2 = new CompletableFuture<>();
        completableFuture.whenComplete(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.e
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                MqttAsyncClient.b(completableFuture2, (Mqtt5UnsubAck) obj, (Throwable) obj2);
            }
        });
        return completableFuture2;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Mqtt5ConnAck> connect() {
        return connect(MqttConnect.DEFAULT);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Void> disconnect() {
        return disconnect(MqttDisconnect.DEFAULT);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Mqtt5PublishResult> publish(@Nullable Mqtt5Publish mqtt5Publish) {
        return RxFutureConverter.toFuture(this.delegate.publish(MqttChecks.publish(mqtt5Publish)));
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    public void publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter, @Nullable Consumer<Mqtt5Publish> consumer) {
        publishes(mqttGlobalPublishFilter, consumer, false);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Void> reauth() {
        return RxFutureConverter.toFuture(this.delegate.reauth());
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Mqtt5SubAck> subscribe(@Nullable Mqtt5Subscribe mqtt5Subscribe) {
        MqttSubscribe mqttSubscribeSubscribe = MqttChecks.subscribe(mqtt5Subscribe);
        return handleSubAck(RxFutureConverter.toFuture(this.delegate.subscribe(mqttSubscribeSubscribe)), mqttSubscribeSubscribe);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Mqtt5UnsubAck> unsubscribe(@Nullable Mqtt5Unsubscribe mqtt5Unsubscribe) {
        MqttUnsubscribe mqttUnsubscribeUnsubscribe = MqttChecks.unsubscribe(mqtt5Unsubscribe);
        return handleUnsubAck(RxFutureConverter.toFuture(this.delegate.unsubscribe(mqttUnsubscribeUnsubscribe)), mqttUnsubscribeUnsubscribe);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Mqtt5ConnAck> connect(@Nullable Mqtt5Connect mqtt5Connect) {
        return RxFutureConverter.toFuture(this.delegate.connect(MqttChecks.connect(mqtt5Connect)));
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    public MqttConnectBuilder.Send<CompletableFuture<Mqtt5ConnAck>> connectWith() {
        return new MqttConnectBuilder.Send<>(new Function() { // from class: com.hivemq.client.internal.mqtt.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91218a.connect((MqttConnect) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Void> disconnect(@Nullable Mqtt5Disconnect mqtt5Disconnect) {
        return RxFutureConverter.toFuture(this.delegate.disconnect(MqttChecks.disconnect(mqtt5Disconnect)));
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    public MqttDisconnectBuilder.Send<CompletableFuture<Void>> disconnectWith() {
        return new MqttDisconnectBuilder.Send<>(new Function() { // from class: com.hivemq.client.internal.mqtt.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91213a.disconnect((MqttDisconnect) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    public MqttPublishBuilder.Send<CompletableFuture<Mqtt5PublishResult>> publishWith() {
        return new MqttPublishBuilder.Send<>(new Function() { // from class: com.hivemq.client.internal.mqtt.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91215a.publish((MqttPublish) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    public void publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter, @Nullable Consumer<Mqtt5Publish> consumer, @Nullable Executor executor) {
        publishes(mqttGlobalPublishFilter, consumer, executor, false);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public MqttSubscribeAndCallbackBuilder subscribeWith() {
        return new MqttSubscribeAndCallbackBuilder();
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5Client
    @NotNull
    public MqttBlockingClient toBlocking() {
        return this.delegate.toBlocking();
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5Client
    @NotNull
    public MqttRxClient toRx() {
        return this.delegate;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    public MqttUnsubscribeBuilder.Send<CompletableFuture<Mqtt5UnsubAck>> unsubscribeWith() {
        return new MqttUnsubscribeBuilder.Send<>(new Function() { // from class: com.hivemq.client.internal.mqtt.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91214a.unsubscribe((MqttUnsubscribe) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5Client, com.hivemq.client.mqtt.MqttClient
    @NotNull
    public MqttClientConfig getConfig() {
        return this.delegate.getConfig();
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    public void publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter, @Nullable Consumer<Mqtt5Publish> consumer, boolean z10) {
        Checks.notNull(mqttGlobalPublishFilter, "Global publish filter");
        Checks.notNull(consumer, "Callback");
        this.delegate.publishes(mqttGlobalPublishFilter, z10).subscribe((io.reactivex.q<? super Mqtt5Publish>) new CallbackSubscriber(consumer));
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Mqtt5SubAck> subscribe(@Nullable Mqtt5Subscribe mqtt5Subscribe, @Nullable Consumer<Mqtt5Publish> consumer) {
        return subscribe(mqtt5Subscribe, consumer, false);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Mqtt5SubAck> subscribe(@Nullable Mqtt5Subscribe mqtt5Subscribe, @Nullable Consumer<Mqtt5Publish> consumer, @Nullable Executor executor) {
        return subscribe(mqtt5Subscribe, consumer, executor, false);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Mqtt5SubAck> subscribe(@Nullable Mqtt5Subscribe mqtt5Subscribe, @Nullable Consumer<Mqtt5Publish> consumer, boolean z10) {
        MqttSubscribe mqttSubscribeSubscribe = MqttChecks.subscribe(mqtt5Subscribe);
        Checks.notNull(consumer, "Callback");
        return handleSubAck(this.delegate.subscribePublishes(mqttSubscribeSubscribe, z10).subscribeSingleFuture(new CallbackSubscriber(consumer)), mqttSubscribeSubscribe);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    public void publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter, @Nullable Consumer<Mqtt5Publish> consumer, @Nullable Executor executor, boolean z10) {
        Checks.notNull(mqttGlobalPublishFilter, "Global publish filter");
        Checks.notNull(consumer, "Callback");
        Checks.notNull(executor, "Executor");
        this.delegate.publishesUnsafe(mqttGlobalPublishFilter, z10).observeOn(io.reactivex.schedulers.b.b(executor), true).subscribe((io.reactivex.q<? super Mqtt5Publish>) new CallbackSubscriber(consumer));
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5AsyncClient
    @NotNull
    public CompletableFuture<Mqtt5SubAck> subscribe(@Nullable Mqtt5Subscribe mqtt5Subscribe, @Nullable Consumer<Mqtt5Publish> consumer, @Nullable Executor executor, boolean z10) {
        MqttSubscribe mqttSubscribeSubscribe = MqttChecks.subscribe(mqtt5Subscribe);
        Checks.notNull(consumer, "Callback");
        Checks.notNull(executor, "Executor");
        return handleSubAck(this.delegate.subscribePublishesUnsafe(mqttSubscribeSubscribe, z10).observeOnBoth(io.reactivex.schedulers.b.b(executor), true).subscribeSingleFuture(new CallbackSubscriber(consumer)), mqttSubscribeSubscribe);
    }
}
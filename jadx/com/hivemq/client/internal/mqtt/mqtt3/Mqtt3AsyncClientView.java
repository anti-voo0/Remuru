package com.hivemq.client.internal.mqtt.mqtt3;

import com.hivemq.client.internal.mqtt.MqttAsyncClient;
import com.hivemq.client.internal.mqtt.exceptions.mqtt3.Mqtt3ExceptionFactory;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.mqtt.message.connect.connack.mqtt3.Mqtt3ConnAckView;
import com.hivemq.client.internal.mqtt.message.connect.mqtt3.Mqtt3ConnectView;
import com.hivemq.client.internal.mqtt.message.connect.mqtt3.Mqtt3ConnectViewBuilder;
import com.hivemq.client.internal.mqtt.message.disconnect.mqtt3.Mqtt3DisconnectView;
import com.hivemq.client.internal.mqtt.message.publish.MqttPublish;
import com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishView;
import com.hivemq.client.internal.mqtt.message.publish.mqtt3.Mqtt3PublishViewBuilder;
import com.hivemq.client.internal.mqtt.message.subscribe.MqttSubscribe;
import com.hivemq.client.internal.mqtt.message.subscribe.mqtt3.Mqtt3SubscribeView;
import com.hivemq.client.internal.mqtt.message.subscribe.mqtt3.Mqtt3SubscribeViewBuilder;
import com.hivemq.client.internal.mqtt.message.subscribe.suback.mqtt3.Mqtt3SubAckView;
import com.hivemq.client.internal.mqtt.message.unsubscribe.MqttUnsubscribe;
import com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3.Mqtt3UnsubscribeView;
import com.hivemq.client.internal.mqtt.message.unsubscribe.mqtt3.Mqtt3UnsubscribeViewBuilder;
import com.hivemq.client.internal.mqtt.util.MqttChecks;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.MqttGlobalPublishFilter;
import com.hivemq.client.mqtt.datatypes.MqttQos;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilter;
import com.hivemq.client.mqtt.datatypes.MqttTopicFilterBuilder;
import com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient;
import com.hivemq.client.mqtt.mqtt3.Mqtt3BlockingClient;
import com.hivemq.client.mqtt.mqtt3.Mqtt3ClientConfig;
import com.hivemq.client.mqtt.mqtt3.Mqtt3RxClient;
import com.hivemq.client.mqtt.mqtt3.message.connect.Mqtt3Connect;
import com.hivemq.client.mqtt.mqtt3.message.connect.connack.Mqtt3ConnAck;
import com.hivemq.client.mqtt.mqtt3.message.publish.Mqtt3Publish;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscribe;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscribeBuilderBase;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3Subscription;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscriptionBuilder;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscriptionBuilderBase;
import com.hivemq.client.mqtt.mqtt3.message.subscribe.suback.Mqtt3SubAck;
import com.hivemq.client.mqtt.mqtt3.message.unsubscribe.Mqtt3Unsubscribe;
import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAck;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAck;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.unsuback.Mqtt5UnsubAck;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes5.dex */
public class Mqtt3AsyncClientView implements Mqtt3AsyncClient {

    @NotNull
    private final Mqtt3ClientConfigView clientConfig;

    @NotNull
    private final MqttAsyncClient delegate;

    private class Mqtt3SubscribeViewAndCallbackBuilder extends Mqtt3SubscribeViewBuilder<Mqtt3SubscribeViewAndCallbackBuilder> implements Mqtt3AsyncClient.Mqtt3SubscribeAndCallbackBuilder.Start.Complete, Mqtt3AsyncClient.Mqtt3SubscribeAndCallbackBuilder.Call.Ex {

        @Nullable
        private Consumer<Mqtt3Publish> callback;

        @Nullable
        private Executor executor;
        private boolean manualAcknowledgement;

        private Mqtt3SubscribeViewAndCallbackBuilder() {
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SubscribeBuilderBase addSubscription(@Nullable Mqtt3Subscription mqtt3Subscription) {
            return (Mqtt3SubscribeBuilderBase) super.addSubscription(mqtt3Subscription);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SubscribeBuilderBase addSubscriptions(@Nullable Collection collection) {
            return (Mqtt3SubscribeBuilderBase) super.addSubscriptions(collection);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient.Mqtt3SubscribeAndCallbackBuilder.Call
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3AsyncClient.Mqtt3SubscribeAndCallbackBuilder.Call.Ex callback(@Nullable Consumer consumer) {
            return callback((Consumer<Mqtt3Publish>) consumer);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscriptionBuilderBase.Complete
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SubscriptionBuilderBase.Complete qos(@Nullable MqttQos mqttQos) {
            return (Mqtt3SubscriptionBuilderBase.Complete) super.qos(mqttQos);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.mqtt.message.subscribe.mqtt3.Mqtt3SubscribeViewBuilder
        @NotNull
        public Mqtt3SubscribeViewAndCallbackBuilder self() {
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient.Mqtt3SubscribeAndCallbackBuilder.Call
        @NotNull
        public CompletableFuture<Mqtt3SubAck> send() {
            Mqtt3SubscribeView mqtt3SubscribeViewBuild = build();
            Consumer<Mqtt3Publish> consumer = this.callback;
            if (consumer != null) {
                Executor executor = this.executor;
                return executor == null ? Mqtt3AsyncClientView.this.subscribe(mqtt3SubscribeViewBuild, consumer, this.manualAcknowledgement) : Mqtt3AsyncClientView.this.subscribe(mqtt3SubscribeViewBuild, consumer, executor, this.manualAcknowledgement);
            }
            Checks.state(this.executor == null, "Executor must not be given if callback is null.");
            Checks.state(!this.manualAcknowledgement, "Manual acknowledgement must not be true if callback is null.");
            return Mqtt3AsyncClientView.this.subscribe(mqtt3SubscribeViewBuild);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscriptionBuilderBase
        public /* bridge */ /* synthetic */ MqttTopicFilterBuilder.Nested topicFilter() {
            return super.topicFilter();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscribeBuilderBase
        public /* bridge */ /* synthetic */ Mqtt3SubscriptionBuilder.Nested addSubscription() {
            return super.addSubscription();
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SubscribeBuilderBase addSubscriptions(@Nullable Stream stream) {
            return (Mqtt3SubscribeBuilderBase) super.addSubscriptions(stream);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient.Mqtt3SubscribeAndCallbackBuilder.Call
        @NotNull
        public Mqtt3SubscribeViewAndCallbackBuilder callback(@Nullable Consumer<Mqtt3Publish> consumer) {
            this.callback = (Consumer) Checks.notNull(consumer, "Callback");
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient.Mqtt3SubscribeAndCallbackBuilder.Call.Ex
        @NotNull
        public Mqtt3SubscribeViewAndCallbackBuilder executor(@Nullable Executor executor) {
            this.executor = (Executor) Checks.notNull(executor, "Executor");
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient.Mqtt3SubscribeAndCallbackBuilder.Call.Ex
        @NotNull
        public Mqtt3SubscribeViewAndCallbackBuilder manualAcknowledgement(boolean z10) {
            this.manualAcknowledgement = z10;
            return this;
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscriptionBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SubscriptionBuilderBase.Complete topicFilter(@Nullable MqttTopicFilter mqttTopicFilter) {
            return (Mqtt3SubscriptionBuilderBase.Complete) super.topicFilter(mqttTopicFilter);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscribeBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SubscribeBuilderBase addSubscriptions(@Nullable Mqtt3Subscription[] mqtt3SubscriptionArr) {
            return (Mqtt3SubscribeBuilderBase) super.addSubscriptions(mqtt3SubscriptionArr);
        }

        @Override // com.hivemq.client.mqtt.mqtt3.message.subscribe.Mqtt3SubscriptionBuilderBase
        @NotNull
        public /* bridge */ /* synthetic */ Mqtt3SubscriptionBuilderBase.Complete topicFilter(@Nullable String str) {
            return (Mqtt3SubscriptionBuilderBase.Complete) super.topicFilter(str);
        }
    }

    Mqtt3AsyncClientView(@NotNull MqttAsyncClient mqttAsyncClient) {
        this.delegate = mqttAsyncClient;
        this.clientConfig = new Mqtt3ClientConfigView(mqttAsyncClient.getConfig());
    }

    public static /* synthetic */ void b(CompletableFuture completableFuture, Void r12, Throwable th) {
        if (th != null) {
            completableFuture.completeExceptionally(Mqtt3ExceptionFactory.map(th));
        } else {
            completableFuture.complete(null);
        }
    }

    public static /* synthetic */ void c(CompletableFuture completableFuture, Mqtt5UnsubAck mqtt5UnsubAck, Throwable th) {
        if (th != null) {
            completableFuture.completeExceptionally(Mqtt3ExceptionFactory.map(th));
        } else {
            completableFuture.complete(null);
        }
    }

    @NotNull
    private static Consumer<Mqtt5Publish> callbackView(@NotNull final Consumer<Mqtt3Publish> consumer) {
        return new Consumer() { // from class: com.hivemq.client.internal.mqtt.mqtt3.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                consumer.accept(Mqtt3PublishView.of((Mqtt5Publish) obj));
            }
        };
    }

    public static /* synthetic */ void d(CompletableFuture completableFuture, Mqtt5ConnAck mqtt5ConnAck, Throwable th) {
        if (th != null) {
            completableFuture.completeExceptionally(Mqtt3ExceptionFactory.map(th));
        } else {
            completableFuture.complete(Mqtt3ConnAckView.of(mqtt5ConnAck));
        }
    }

    public static /* synthetic */ void e(CompletableFuture completableFuture, Mqtt5SubAck mqtt5SubAck, Throwable th) {
        if (th != null) {
            completableFuture.completeExceptionally(Mqtt3ExceptionFactory.map(th));
        } else {
            completableFuture.complete(Mqtt3SubAckView.of(mqtt5SubAck));
        }
    }

    public static /* synthetic */ void f(CompletableFuture completableFuture, Mqtt5PublishResult mqtt5PublishResult, Throwable th) {
        if (th != null) {
            completableFuture.completeExceptionally(Mqtt3ExceptionFactory.map(th));
        } else {
            completableFuture.complete(Mqtt3PublishView.of(mqtt5PublishResult.getPublish()));
        }
    }

    @NotNull
    private static CompletableFuture<Mqtt3SubAck> handleSubAck(@NotNull CompletableFuture<Mqtt5SubAck> completableFuture) {
        final CompletableFuture<Mqtt3SubAck> completableFuture2 = new CompletableFuture<>();
        completableFuture.whenComplete(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.mqtt3.b
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Mqtt3AsyncClientView.e(completableFuture2, (Mqtt5SubAck) obj, (Throwable) obj2);
            }
        });
        return completableFuture2;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    @NotNull
    public CompletableFuture<Mqtt3ConnAck> connect() {
        return connect(Mqtt3ConnectView.DEFAULT);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    @NotNull
    public CompletableFuture<Void> disconnect() {
        final CompletableFuture<Void> completableFuture = new CompletableFuture<>();
        this.delegate.disconnect(Mqtt3DisconnectView.DELEGATE).whenComplete(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.mqtt3.h
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Mqtt3AsyncClientView.b(completableFuture, (Void) obj, (Throwable) obj2);
            }
        });
        return completableFuture;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    @NotNull
    public CompletableFuture<Mqtt3Publish> publish(@Nullable Mqtt3Publish mqtt3Publish) {
        MqttPublish mqttPublishPublish = MqttChecks.publish(mqtt3Publish);
        final CompletableFuture<Mqtt3Publish> completableFuture = new CompletableFuture<>();
        this.delegate.publish(mqttPublishPublish).whenComplete(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.mqtt3.e
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Mqtt3AsyncClientView.f(completableFuture, (Mqtt5PublishResult) obj, (Throwable) obj2);
            }
        });
        return completableFuture;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    public void publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter, @Nullable Consumer<Mqtt3Publish> consumer) {
        publishes(mqttGlobalPublishFilter, consumer, false);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    @NotNull
    public CompletableFuture<Mqtt3SubAck> subscribe(@Nullable Mqtt3Subscribe mqtt3Subscribe) {
        return handleSubAck(this.delegate.subscribe(MqttChecks.subscribe(mqtt3Subscribe)));
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3Client
    @NotNull
    public Mqtt3BlockingClient toBlocking() {
        return new Mqtt3BlockingClientView(this.delegate.toBlocking());
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3Client
    @NotNull
    public Mqtt3RxClient toRx() {
        return new Mqtt3RxClientView(this.delegate.toRx());
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    @NotNull
    public CompletableFuture<Void> unsubscribe(@Nullable Mqtt3Unsubscribe mqtt3Unsubscribe) {
        MqttUnsubscribe mqttUnsubscribeUnsubscribe = MqttChecks.unsubscribe(mqtt3Unsubscribe);
        final CompletableFuture<Void> completableFuture = new CompletableFuture<>();
        this.delegate.unsubscribe(mqttUnsubscribeUnsubscribe).whenComplete(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.mqtt3.f
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Mqtt3AsyncClientView.c(completableFuture, (Mqtt5UnsubAck) obj, (Throwable) obj2);
            }
        });
        return completableFuture;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    @NotNull
    public CompletableFuture<Mqtt3ConnAck> connect(@Nullable Mqtt3Connect mqtt3Connect) {
        MqttConnect mqttConnectConnect = MqttChecks.connect(mqtt3Connect);
        final CompletableFuture<Mqtt3ConnAck> completableFuture = new CompletableFuture<>();
        this.delegate.connect(mqttConnectConnect).whenComplete(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.mqtt3.d
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Mqtt3AsyncClientView.d(completableFuture, (Mqtt5ConnAck) obj, (Throwable) obj2);
            }
        });
        return completableFuture;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    public Mqtt3ConnectViewBuilder.Send<CompletableFuture<Mqtt3ConnAck>> connectWith() {
        return new Mqtt3ConnectViewBuilder.Send<>(new Function() { // from class: com.hivemq.client.internal.mqtt.mqtt3.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91392a.connect((Mqtt3ConnectView) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3Client, com.hivemq.client.mqtt.MqttClient
    @NotNull
    public Mqtt3ClientConfig getConfig() {
        return this.clientConfig;
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    public Mqtt3PublishViewBuilder.Send<CompletableFuture<Mqtt3Publish>> publishWith() {
        return new Mqtt3PublishViewBuilder.Send<>(new Function() { // from class: com.hivemq.client.internal.mqtt.mqtt3.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91384a.publish((Mqtt3PublishView) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    public void publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter, @Nullable Consumer<Mqtt3Publish> consumer, @Nullable Executor executor) {
        publishes(mqttGlobalPublishFilter, consumer, executor, false);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    @NotNull
    public Mqtt3SubscribeViewAndCallbackBuilder subscribeWith() {
        return new Mqtt3SubscribeViewAndCallbackBuilder();
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    public Mqtt3UnsubscribeViewBuilder.Send<CompletableFuture<Void>> unsubscribeWith() {
        return new Mqtt3UnsubscribeViewBuilder.Send<>(new Function() { // from class: com.hivemq.client.internal.mqtt.mqtt3.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91386a.unsubscribe((Mqtt3UnsubscribeView) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    public void publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter, @Nullable Consumer<Mqtt3Publish> consumer, boolean z10) {
        Checks.notNull(mqttGlobalPublishFilter, "Global publish filter");
        Checks.notNull(consumer, "Callback");
        this.delegate.publishes(mqttGlobalPublishFilter, callbackView(consumer), z10);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    @NotNull
    public CompletableFuture<Mqtt3SubAck> subscribe(@Nullable Mqtt3Subscribe mqtt3Subscribe, @Nullable Consumer<Mqtt3Publish> consumer) {
        return subscribe(mqtt3Subscribe, consumer, false);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    @NotNull
    public CompletableFuture<Mqtt3SubAck> subscribe(@Nullable Mqtt3Subscribe mqtt3Subscribe, @Nullable Consumer<Mqtt3Publish> consumer, @Nullable Executor executor) {
        return subscribe(mqtt3Subscribe, consumer, executor, false);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    @NotNull
    public CompletableFuture<Mqtt3SubAck> subscribe(@Nullable Mqtt3Subscribe mqtt3Subscribe, @Nullable Consumer<Mqtt3Publish> consumer, boolean z10) {
        MqttSubscribe mqttSubscribeSubscribe = MqttChecks.subscribe(mqtt3Subscribe);
        Checks.notNull(consumer, "Callback");
        return handleSubAck(this.delegate.subscribe(mqttSubscribeSubscribe, callbackView(consumer), z10));
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    public void publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter, @Nullable Consumer<Mqtt3Publish> consumer, @Nullable Executor executor, boolean z10) {
        Checks.notNull(mqttGlobalPublishFilter, "Global publish filter");
        Checks.notNull(consumer, "Callback");
        Checks.notNull(executor, "Executor");
        this.delegate.publishes(mqttGlobalPublishFilter, callbackView(consumer), executor, z10);
    }

    @Override // com.hivemq.client.mqtt.mqtt3.Mqtt3AsyncClient
    @NotNull
    public CompletableFuture<Mqtt3SubAck> subscribe(@Nullable Mqtt3Subscribe mqtt3Subscribe, @Nullable Consumer<Mqtt3Publish> consumer, @Nullable Executor executor, boolean z10) {
        MqttSubscribe mqttSubscribeSubscribe = MqttChecks.subscribe(mqtt3Subscribe);
        Checks.notNull(consumer, "Callback");
        Checks.notNull(executor, "Executor");
        return handleSubAck(this.delegate.subscribe(mqttSubscribeSubscribe, callbackView(consumer), executor, z10));
    }
}
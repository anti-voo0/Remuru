package com.hivemq.client.internal.mqtt;

import androidx.compose.animation.core.a2;
import com.hivemq.client.internal.mqtt.exceptions.MqttClientStateExceptions;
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
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.AsyncRuntimeException;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.MqttGlobalPublishFilter;
import com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5SubAckException;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5UnsubAckException;
import com.hivemq.client.mqtt.mqtt5.message.connect.Mqtt5Connect;
import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAck;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5Disconnect;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5Publish;
import com.hivemq.client.mqtt.mqtt5.message.publish.Mqtt5PublishResult;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.Mqtt5Subscribe;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAck;
import com.hivemq.client.mqtt.mqtt5.message.subscribe.suback.Mqtt5SubAckReasonCode;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.Mqtt5Unsubscribe;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.unsuback.Mqtt5UnsubAck;
import com.hivemq.client.mqtt.mqtt5.message.unsubscribe.unsuback.Mqtt5UnsubAckReasonCode;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
public class MqttBlockingClient implements Mqtt5BlockingClient {

    @NotNull
    private final MqttRxClient delegate;

    private static class MqttPublishes implements Mqtt5BlockingClient.Mqtt5Publishes, io.reactivex.q<Mqtt5Publish> {
        static final /* synthetic */ boolean $assertionsDisabled = false;

        @Nullable
        private Throwable error;

        @Nullable
        private Mqtt5Publish queuedPublish;

        @NotNull
        private final AtomicReference<org.reactivestreams.w> subscription = new AtomicReference<>();

        @NotNull
        private final LinkedList<Entry> entries = new LinkedList<>();

        private static class Entry {

            @NotNull
            static final Object CANCELLED = new Object();

            @NotNull
            final CountDownLatch latch;

            @NotNull
            final AtomicReference<Object> result;

            private Entry() {
                this.latch = new CountDownLatch(1);
                this.result = new AtomicReference<>();
            }
        }

        MqttPublishes(@NotNull io.reactivex.l<Mqtt5Publish> lVar) {
            lVar.subscribe((io.reactivex.q<? super Mqtt5Publish>) this);
        }

        @NotNull
        private RuntimeException handleError(@NotNull Throwable th) {
            if (th instanceof RuntimeException) {
                return AsyncRuntimeException.fillInStackTrace((RuntimeException) th);
            }
            throw new RuntimeException(th);
        }

        @Nullable
        private Mqtt5Publish receiveNowUnsafe() {
            Mqtt5Publish mqtt5Publish = this.queuedPublish;
            if (mqtt5Publish == null) {
                return null;
            }
            this.queuedPublish = null;
            request();
            return mqtt5Publish;
        }

        private void request() {
            this.subscription.get().request(1L);
        }

        @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient.Mqtt5Publishes, java.lang.AutoCloseable
        public void close() {
            org.reactivestreams.w andSet = this.subscription.getAndSet(io.reactivex.internal.subscriptions.j.CANCELLED);
            if (andSet != null) {
                andSet.cancel();
            }
            synchronized (this.entries) {
                try {
                    if (this.error != null) {
                        return;
                    }
                    this.error = new CancellationException();
                    while (true) {
                        Entry entryPoll = this.entries.poll();
                        if (entryPoll == null) {
                            return;
                        }
                        entryPoll.result.set(this.error);
                        entryPoll.latch.countDown();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            onError(new IllegalStateException());
        }

        @Override // org.reactivestreams.v
        public void onError(@NotNull Throwable th) {
            synchronized (this.entries) {
                try {
                    if (this.error != null) {
                        return;
                    }
                    this.error = th;
                    while (true) {
                        Entry entryPoll = this.entries.poll();
                        if (entryPoll == null) {
                            return;
                        }
                        entryPoll.result.set(th);
                        entryPoll.latch.countDown();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(@NotNull org.reactivestreams.w wVar) {
            if (a2.a(this.subscription, null, wVar)) {
                wVar.request(1L);
            } else {
                wVar.cancel();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient.Mqtt5Publishes
        @NotNull
        public Mqtt5Publish receive() throws InterruptedException {
            synchronized (this.entries) {
                try {
                    Throwable th = this.error;
                    if (th != null) {
                        throw handleError(th);
                    }
                    Mqtt5Publish mqtt5PublishReceiveNowUnsafe = receiveNowUnsafe();
                    if (mqtt5PublishReceiveNowUnsafe != null) {
                        return mqtt5PublishReceiveNowUnsafe;
                    }
                    InterruptedException interruptedException = null;
                    Entry entry = new Entry();
                    this.entries.offer(entry);
                    try {
                        entry.latch.await();
                    } catch (InterruptedException e10) {
                        interruptedException = e10;
                    }
                    Object andSet = entry.result.getAndSet(Entry.CANCELLED);
                    if (andSet instanceof Mqtt5Publish) {
                        return (Mqtt5Publish) andSet;
                    }
                    if (andSet instanceof Throwable) {
                        throw handleError((Throwable) andSet);
                    }
                    if (interruptedException != null) {
                        throw interruptedException;
                    }
                    throw new InterruptedException();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient.Mqtt5Publishes
        @NotNull
        public Optional<Mqtt5Publish> receiveNow() {
            Mqtt5Publish mqtt5PublishReceiveNowUnsafe;
            synchronized (this.entries) {
                Throwable th = this.error;
                if (th != null) {
                    throw handleError(th);
                }
                mqtt5PublishReceiveNowUnsafe = receiveNowUnsafe();
            }
            return Optional.ofNullable(mqtt5PublishReceiveNowUnsafe);
        }

        @Override // org.reactivestreams.v
        public void onNext(@NotNull Mqtt5Publish mqtt5Publish) {
            boolean zA;
            synchronized (this.entries) {
                try {
                    if (this.error != null) {
                        return;
                    }
                    do {
                        Entry entryPoll = this.entries.poll();
                        if (entryPoll == null) {
                            this.queuedPublish = mqtt5Publish;
                            return;
                        } else {
                            zA = a2.a(entryPoll.result, null, mqtt5Publish);
                            entryPoll.latch.countDown();
                        }
                    } while (!zA);
                    request();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient.Mqtt5Publishes
        @NotNull
        public Optional<Mqtt5Publish> receive(long j10, @Nullable TimeUnit timeUnit) throws InterruptedException {
            if (j10 >= 0) {
                Checks.notNull(timeUnit, "Time unit");
                synchronized (this.entries) {
                    try {
                        Throwable th = this.error;
                        if (th == null) {
                            Mqtt5Publish mqtt5PublishReceiveNowUnsafe = receiveNowUnsafe();
                            if (mqtt5PublishReceiveNowUnsafe != null) {
                                return Optional.of(mqtt5PublishReceiveNowUnsafe);
                            }
                            InterruptedException interruptedException = null;
                            Entry entry = new Entry();
                            this.entries.offer(entry);
                            try {
                                entry.latch.await(j10, timeUnit);
                            } catch (InterruptedException e10) {
                                interruptedException = e10;
                            }
                            Object andSet = entry.result.getAndSet(Entry.CANCELLED);
                            if (andSet instanceof Mqtt5Publish) {
                                return Optional.of((Mqtt5Publish) andSet);
                            }
                            if (andSet instanceof Throwable) {
                                throw handleError((Throwable) andSet);
                            }
                            if (interruptedException == null) {
                                return Optional.empty();
                            }
                            throw interruptedException;
                        }
                        throw handleError(th);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            throw new IllegalArgumentException("Timeout must be greater than 0.");
        }
    }

    MqttBlockingClient(@NotNull MqttRxClient mqttRxClient) {
        this.delegate = mqttRxClient;
    }

    @NotNull
    static Mqtt5SubAck handleSubAck(@NotNull Mqtt5SubAck mqtt5SubAck) {
        Iterator<Mqtt5SubAckReasonCode> it = mqtt5SubAck.getReasonCodes().iterator();
        while (it.hasNext()) {
            if (it.next().isError()) {
                throw new Mqtt5SubAckException(mqtt5SubAck, "SUBACK contains at least one error code.");
            }
        }
        return mqtt5SubAck;
    }

    @NotNull
    static Mqtt5UnsubAck handleUnsubAck(@NotNull Mqtt5UnsubAck mqtt5UnsubAck) {
        Iterator<Mqtt5UnsubAckReasonCode> it = mqtt5UnsubAck.getReasonCodes().iterator();
        while (it.hasNext()) {
            if (it.next().isError()) {
                throw new Mqtt5UnsubAckException(mqtt5UnsubAck, "UNSUBACK contains at least one error code.");
            }
        }
        return mqtt5UnsubAck;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    @NotNull
    public Mqtt5ConnAck connect() {
        return connect(MqttConnect.DEFAULT);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    public void disconnect() {
        disconnect(MqttDisconnect.DEFAULT);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    @NotNull
    public Mqtt5PublishResult publish(@Nullable Mqtt5Publish mqtt5Publish) {
        try {
            return this.delegate.publishUnsafe(MqttChecks.publish(mqtt5Publish)).blockingGet();
        } catch (RuntimeException e10) {
            throw AsyncRuntimeException.fillInStackTrace(e10);
        }
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    @NotNull
    public Mqtt5BlockingClient.Mqtt5Publishes publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter) {
        return publishes(mqttGlobalPublishFilter, false);
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    public void reauth() {
        try {
            this.delegate.reauthUnsafe().blockingAwait();
        } catch (RuntimeException e10) {
            throw AsyncRuntimeException.fillInStackTrace(e10);
        }
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    @NotNull
    public Mqtt5SubAck subscribe(@Nullable Mqtt5Subscribe mqtt5Subscribe) {
        MqttSubscribe mqttSubscribeSubscribe = MqttChecks.subscribe(mqtt5Subscribe);
        try {
            if (getState().isConnectedOrReconnect()) {
                return handleSubAck(this.delegate.subscribeUnsafe(mqttSubscribeSubscribe).blockingGet());
            }
            throw MqttClientStateExceptions.notConnected();
        } catch (RuntimeException e10) {
            throw AsyncRuntimeException.fillInStackTrace(e10);
        }
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    @NotNull
    public Mqtt5UnsubAck unsubscribe(@Nullable Mqtt5Unsubscribe mqtt5Unsubscribe) {
        MqttUnsubscribe mqttUnsubscribeUnsubscribe = MqttChecks.unsubscribe(mqtt5Unsubscribe);
        try {
            if (getState().isConnectedOrReconnect()) {
                return handleUnsubAck(this.delegate.unsubscribeUnsafe(mqttUnsubscribeUnsubscribe).blockingGet());
            }
            throw MqttClientStateExceptions.notConnected();
        } catch (RuntimeException e10) {
            throw AsyncRuntimeException.fillInStackTrace(e10);
        }
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    @NotNull
    public Mqtt5ConnAck connect(@Nullable Mqtt5Connect mqtt5Connect) {
        try {
            return this.delegate.connectUnsafe(MqttChecks.connect(mqtt5Connect)).blockingGet();
        } catch (RuntimeException e10) {
            throw AsyncRuntimeException.fillInStackTrace(e10);
        }
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    public MqttConnectBuilder.Send<Mqtt5ConnAck> connectWith() {
        return new MqttConnectBuilder.Send<>(new Function() { // from class: com.hivemq.client.internal.mqtt.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91345a.connect((MqttConnect) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    public void disconnect(@NotNull Mqtt5Disconnect mqtt5Disconnect) {
        try {
            this.delegate.disconnectUnsafe(MqttChecks.disconnect(mqtt5Disconnect)).blockingAwait();
        } catch (RuntimeException e10) {
            throw AsyncRuntimeException.fillInStackTrace(e10);
        }
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    public MqttDisconnectBuilder.SendVoid disconnectWith() {
        return new MqttDisconnectBuilder.SendVoid(new Consumer() { // from class: com.hivemq.client.internal.mqtt.j
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f91346a.disconnect((MqttDisconnect) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    public MqttPublishBuilder.Send<Mqtt5PublishResult> publishWith() {
        return new MqttPublishBuilder.Send<>(new Function() { // from class: com.hivemq.client.internal.mqtt.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91219a.publish((MqttPublish) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    @NotNull
    public Mqtt5BlockingClient.Mqtt5Publishes publishes(@Nullable MqttGlobalPublishFilter mqttGlobalPublishFilter, boolean z10) {
        Checks.notNull(mqttGlobalPublishFilter, "Global publish filter");
        return new MqttPublishes(this.delegate.publishesUnsafe(mqttGlobalPublishFilter, z10));
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    public MqttSubscribeBuilder.Send<Mqtt5SubAck> subscribeWith() {
        return new MqttSubscribeBuilder.Send<>(new Function() { // from class: com.hivemq.client.internal.mqtt.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91220a.subscribe((MqttSubscribe) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5Client
    @NotNull
    public MqttAsyncClient toAsync() {
        return this.delegate.toAsync();
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5Client
    @NotNull
    public MqttRxClient toRx() {
        return this.delegate;
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5BlockingClient
    public MqttUnsubscribeBuilder.Send<Mqtt5UnsubAck> unsubscribeWith() {
        return new MqttUnsubscribeBuilder.Send<>(new Function() { // from class: com.hivemq.client.internal.mqtt.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f91347a.unsubscribe((MqttUnsubscribe) obj);
            }
        });
    }

    @Override // com.hivemq.client.mqtt.mqtt5.Mqtt5Client, com.hivemq.client.mqtt.MqttClient
    @NotNull
    public MqttClientConfig getConfig() {
        return this.delegate.getConfig();
    }
}
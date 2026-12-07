package com.hivemq.client.internal.mqtt.handler.connect;

import androidx.compose.animation.core.a2;
import com.hivemq.client.internal.logging.InternalLogger;
import com.hivemq.client.internal.logging.InternalLoggerFactory;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.MqttClientTransportConfigImpl;
import com.hivemq.client.internal.mqtt.exceptions.MqttClientStateExceptions;
import com.hivemq.client.internal.mqtt.lifecycle.MqttClientDisconnectedContextImpl;
import com.hivemq.client.internal.mqtt.lifecycle.MqttClientReconnector;
import com.hivemq.client.internal.mqtt.message.connect.MqttConnect;
import com.hivemq.client.internal.shaded.io.netty.bootstrap.Bootstrap;
import com.hivemq.client.internal.shaded.io.netty.channel.EventLoop;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.ImmutableList;
import com.hivemq.client.mqtt.MqttClientState;
import com.hivemq.client.mqtt.exceptions.ConnectionFailedException;
import com.hivemq.client.mqtt.lifecycle.MqttClientDisconnectedContext;
import com.hivemq.client.mqtt.lifecycle.MqttClientDisconnectedListener;
import com.hivemq.client.mqtt.lifecycle.MqttDisconnectSource;
import com.hivemq.client.mqtt.mqtt5.message.connect.connack.Mqtt5ConnAck;
import io.reactivex.internal.disposables.e;
import io.reactivex.k0;
import io.reactivex.n0;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes5.dex */
public class MqttConnAckSingle extends k0<Mqtt5ConnAck> {

    @NotNull
    private static final InternalLogger LOGGER = InternalLoggerFactory.getLogger(MqttConnAckSingle.class);

    @NotNull
    private final MqttClientConfig clientConfig;

    @NotNull
    private final MqttConnect connect;

    public MqttConnAckSingle(@NotNull MqttClientConfig mqttClientConfig, @NotNull MqttConnect mqttConnect) {
        this.clientConfig = mqttClientConfig;
        this.connect = mqttConnect.setDefaults(mqttClientConfig);
    }

    private static void connect(@NotNull final MqttClientConfig mqttClientConfig, @NotNull final MqttConnect mqttConnect, @NotNull final MqttConnAckFlow mqttConnAckFlow, @NotNull final EventLoop eventLoop) {
        if (mqttConnAckFlow.getDisposable().isDisposed()) {
            mqttClientConfig.releaseEventLoop();
            mqttClientConfig.getRawState().set(MqttClientState.DISCONNECTED);
        } else {
            Bootstrap bootstrap = mqttClientConfig.getClientComponent().connectionComponentBuilder().connect(mqttConnect).connAckFlow(mqttConnAckFlow).build().bootstrap();
            MqttClientTransportConfigImpl currentTransportConfig = mqttClientConfig.getCurrentTransportConfig();
            bootstrap.group(eventLoop).connect(currentTransportConfig.getRemoteAddress(), currentTransportConfig.getRawLocalAddress()).addListener(new GenericFutureListener() { // from class: com.hivemq.client.internal.mqtt.handler.connect.c
                @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
                public final void operationComplete(Future future) {
                    MqttConnAckSingle.d(eventLoop, mqttClientConfig, mqttConnect, mqttConnAckFlow, future);
                }
            });
        }
    }

    public static /* synthetic */ void d(final EventLoop eventLoop, final MqttClientConfig mqttClientConfig, final MqttConnect mqttConnect, final MqttConnAckFlow mqttConnAckFlow, Future future) {
        Throwable thCause = future.cause();
        if (thCause != null) {
            final ConnectionFailedException connectionFailedException = new ConnectionFailedException(thCause);
            if (eventLoop.inEventLoop()) {
                reconnect(mqttClientConfig, MqttDisconnectSource.CLIENT, connectionFailedException, mqttConnect, mqttConnAckFlow, eventLoop);
            } else {
                eventLoop.execute(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.connect.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        MqttConnAckSingle.reconnect(mqttClientConfig, MqttDisconnectSource.CLIENT, connectionFailedException, mqttConnect, mqttConnAckFlow, eventLoop);
                    }
                });
            }
        }
    }

    public static /* synthetic */ void e(MqttClientReconnector mqttClientReconnector, MqttClientConfig mqttClientConfig, MqttConnAckFlow mqttConnAckFlow, EventLoop eventLoop, Object obj, Throwable th) {
        if (mqttClientReconnector.isReconnect()) {
            if (a2.a(mqttClientConfig.getRawState(), MqttClientState.DISCONNECTED_RECONNECT, MqttClientState.CONNECTING_RECONNECT)) {
                mqttClientConfig.setCurrentTransportConfig(mqttClientReconnector.getTransportConfig());
                connect(mqttClientConfig, mqttClientReconnector.getConnect(), new MqttConnAckFlow(mqttConnAckFlow), eventLoop);
                return;
            }
            return;
        }
        if (a2.a(mqttClientConfig.getRawState(), MqttClientState.DISCONNECTED_RECONNECT, MqttClientState.DISCONNECTED)) {
            mqttClientConfig.releaseEventLoop();
            if (mqttConnAckFlow != null) {
                if (th == null) {
                    mqttConnAckFlow.onError(new ConnectionFailedException("Reconnect was cancelled."));
                } else {
                    mqttConnAckFlow.onError(new ConnectionFailedException(th));
                }
            }
        }
    }

    public static void reconnect(@NotNull MqttClientConfig mqttClientConfig, @NotNull MqttDisconnectSource mqttDisconnectSource, @NotNull Throwable th, @NotNull MqttConnect mqttConnect, @NotNull MqttConnAckFlow mqttConnAckFlow, @NotNull EventLoop eventLoop) {
        if (mqttConnAckFlow.setDone()) {
            reconnect(mqttClientConfig, mqttDisconnectSource, th, mqttConnect, mqttConnAckFlow.getAttempts() + 1, mqttConnAckFlow, eventLoop);
        }
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(@NotNull n0<? super Mqtt5ConnAck> n0Var) {
        if (!a2.a(this.clientConfig.getRawState(), MqttClientState.DISCONNECTED, MqttClientState.CONNECTING)) {
            e.l(MqttClientStateExceptions.alreadyConnected(), n0Var);
            return;
        }
        MqttConnAckFlow mqttConnAckFlow = new MqttConnAckFlow(n0Var);
        n0Var.onSubscribe(mqttConnAckFlow.getDisposable());
        MqttClientConfig mqttClientConfig = this.clientConfig;
        connect(mqttClientConfig, this.connect, mqttConnAckFlow, mqttClientConfig.acquireEventLoop());
    }

    public static void reconnect(@NotNull MqttClientConfig mqttClientConfig, @NotNull MqttDisconnectSource mqttDisconnectSource, @NotNull Throwable th, @NotNull MqttConnect mqttConnect, @NotNull EventLoop eventLoop) {
        reconnect(mqttClientConfig, mqttDisconnectSource, th, mqttConnect, 0, null, eventLoop);
    }

    private static void reconnect(@NotNull final MqttClientConfig mqttClientConfig, @NotNull MqttDisconnectSource mqttDisconnectSource, @NotNull Throwable th, @NotNull MqttConnect mqttConnect, int i10, @Nullable final MqttConnAckFlow mqttConnAckFlow, @NotNull final EventLoop eventLoop) {
        final MqttClientReconnector mqttClientReconnector = new MqttClientReconnector(eventLoop, i10, mqttConnect, mqttClientConfig.getCurrentTransportConfig());
        MqttClientDisconnectedContext mqttClientDisconnectedContextOf = MqttClientDisconnectedContextImpl.of(mqttClientConfig, mqttDisconnectSource, th, mqttClientReconnector);
        ImmutableList.ImmutableListIterator it = mqttClientConfig.getDisconnectedListeners().iterator();
        while (it.hasNext()) {
            try {
                ((MqttClientDisconnectedListener) it.next()).onDisconnected(mqttClientDisconnectedContextOf);
            } catch (Throwable th2) {
                LOGGER.error("Unexpected exception thrown by disconnected listener.", th2);
            }
        }
        if (mqttClientReconnector.isReconnect()) {
            mqttClientConfig.getRawState().set(MqttClientState.DISCONNECTED_RECONNECT);
            Runnable runnable = new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.connect.d
                @Override // java.lang.Runnable
                public final void run() {
                    MqttClientReconnector mqttClientReconnector2 = mqttClientReconnector;
                    mqttClientReconnector2.getFuture().whenComplete(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.handler.connect.a
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj, Object obj2) {
                            MqttConnAckSingle.e(mqttClientReconnector2, mqttClientConfig, mqttConnAckFlow, eventLoop, obj, (Throwable) obj2);
                        }
                    });
                }
            };
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            eventLoop.schedule(runnable, mqttClientReconnector.getDelay(timeUnit), timeUnit);
            mqttClientConfig.setResubscribeIfSessionExpired(mqttClientReconnector.isResubscribeIfSessionExpired());
            mqttClientConfig.setRepublishIfSessionExpired(mqttClientReconnector.isRepublishIfSessionExpired());
            mqttClientReconnector.afterOnDisconnected();
            return;
        }
        mqttClientConfig.getRawState().set(MqttClientState.DISCONNECTED);
        mqttClientConfig.releaseEventLoop();
        if (mqttConnAckFlow != null) {
            mqttConnAckFlow.onError(th);
        }
    }
}
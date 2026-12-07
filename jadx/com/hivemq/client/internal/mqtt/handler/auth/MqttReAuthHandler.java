package com.hivemq.client.internal.mqtt.handler.auth;

import com.hivemq.client.internal.mqtt.exceptions.MqttClientStateExceptions;
import com.hivemq.client.internal.mqtt.handler.auth.AbstractMqttAuthHandler;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectEvent;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectUtil;
import com.hivemq.client.internal.mqtt.ioc.ConnectionScope;
import com.hivemq.client.internal.mqtt.message.auth.MqttAuth;
import com.hivemq.client.internal.mqtt.message.auth.MqttAuthBuilder;
import com.hivemq.client.internal.mqtt.message.disconnect.MqttDisconnect;
import com.hivemq.client.internal.rx.CompletableFlow;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5AuthException;
import com.hivemq.client.mqtt.mqtt5.message.auth.Mqtt5AuthReasonCode;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes5.dex */
@ConnectionScope
public class MqttReAuthHandler extends AbstractMqttAuthHandler {

    @Nullable
    private CompletableFlow flow;

    MqttReAuthHandler(@NotNull MqttConnectAuthHandler mqttConnectAuthHandler) {
        super(mqttConnectAuthHandler.clientConfig, mqttConnectAuthHandler.authMechanism);
    }

    public static /* synthetic */ void h(MqttReAuthHandler mqttReAuthHandler, ChannelHandlerContext channelHandlerContext) {
        mqttReAuthHandler.getClass();
        mqttReAuthHandler.state = AbstractMqttAuthHandler.MqttAuthState.NONE;
        CompletableFlow completableFlow = mqttReAuthHandler.flow;
        if (completableFlow != null) {
            if (completableFlow.isCancelled()) {
                AbstractMqttAuthHandler.LOGGER.warn("Reauth was successful but the Completable has been cancelled.");
            } else {
                mqttReAuthHandler.flow.onComplete();
            }
            mqttReAuthHandler.flow = null;
        }
    }

    public static /* synthetic */ void j(final MqttReAuthHandler mqttReAuthHandler, ChannelHandlerContext channelHandlerContext, final Throwable th) {
        mqttReAuthHandler.getClass();
        mqttReAuthHandler.callMechanism(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.auth.t
            @Override // java.lang.Runnable
            public final void run() {
                MqttReAuthHandler mqttReAuthHandler2 = this.f91271a;
                mqttReAuthHandler2.authMechanism.onReAuthError(mqttReAuthHandler2.clientConfig, th);
            }
        });
        mqttReAuthHandler.state = AbstractMqttAuthHandler.MqttAuthState.NONE;
        mqttReAuthHandler.flow.onError(th);
        mqttReAuthHandler.flow = null;
    }

    public static /* synthetic */ void l(MqttReAuthHandler mqttReAuthHandler, MqttAuthBuilder mqttAuthBuilder, ChannelHandlerContext channelHandlerContext) {
        mqttReAuthHandler.getClass();
        mqttReAuthHandler.state = AbstractMqttAuthHandler.MqttAuthState.WAIT_FOR_SERVER;
        channelHandlerContext.writeAndFlush(mqttAuthBuilder.build()).addListener((GenericFutureListener<? extends Future<? super Void>>) mqttReAuthHandler);
    }

    public static /* synthetic */ void m(MqttReAuthHandler mqttReAuthHandler, MqttAuthBuilder mqttAuthBuilder, ChannelHandlerContext channelHandlerContext) {
        mqttReAuthHandler.getClass();
        mqttReAuthHandler.state = AbstractMqttAuthHandler.MqttAuthState.WAIT_FOR_SERVER;
        channelHandlerContext.writeAndFlush(mqttAuthBuilder.build()).addListener((GenericFutureListener<? extends Future<? super Void>>) mqttReAuthHandler);
    }

    private void readDisconnect(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull final MqttDisconnect mqttDisconnect) {
        cancelTimeout();
        AbstractMqttAuthHandler.MqttAuthState mqttAuthState = this.state;
        AbstractMqttAuthHandler.MqttAuthState mqttAuthState2 = AbstractMqttAuthHandler.MqttAuthState.NONE;
        if (mqttAuthState != mqttAuthState2) {
            callMechanism(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.auth.p
                @Override // java.lang.Runnable
                public final void run() {
                    MqttReAuthHandler mqttReAuthHandler = this.f91263a;
                    mqttReAuthHandler.authMechanism.onReAuthRejected(mqttReAuthHandler.clientConfig, mqttDisconnect);
                }
            });
            this.state = mqttAuthState2;
        }
        channelHandlerContext.fireChannelRead((Object) mqttDisconnect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeReAuth(@NotNull CompletableFlow completableFlow) {
        if (this.ctx == null) {
            completableFlow.onError(MqttClientStateExceptions.notConnected());
            return;
        }
        if (this.state != AbstractMqttAuthHandler.MqttAuthState.NONE) {
            completableFlow.onError(new UnsupportedOperationException("Reauth is still pending."));
            return;
        }
        this.flow = completableFlow;
        final MqttAuthBuilder mqttAuthBuilder = new MqttAuthBuilder(Mqtt5AuthReasonCode.REAUTHENTICATE, getMethod());
        this.state = AbstractMqttAuthHandler.MqttAuthState.IN_PROGRESS_INIT;
        callMechanismFuture(new Supplier() { // from class: com.hivemq.client.internal.mqtt.handler.auth.u
            @Override // java.util.function.Supplier
            public final Object get() {
                MqttReAuthHandler mqttReAuthHandler = this.f91273a;
                return mqttReAuthHandler.authMechanism.onReAuth(mqttReAuthHandler.clientConfig, mqttAuthBuilder);
            }
        }, new Consumer() { // from class: com.hivemq.client.internal.mqtt.handler.auth.v
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                MqttReAuthHandler.l(this.f91275a, mqttAuthBuilder, (ChannelHandlerContext) obj);
            }
        }, new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.handler.auth.w
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                MqttReAuthHandler.j(this.f91277a, (ChannelHandlerContext) obj, (Throwable) obj2);
            }
        });
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelRead(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj) {
        if (obj instanceof MqttAuth) {
            readAuth(channelHandlerContext, (MqttAuth) obj);
        } else if (obj instanceof MqttDisconnect) {
            readDisconnect(channelHandlerContext, (MqttDisconnect) obj);
        } else {
            channelHandlerContext.fireChannelRead(obj);
        }
    }

    @Override // com.hivemq.client.internal.mqtt.handler.util.MqttTimeoutInboundHandler
    @NotNull
    protected String getTimeoutReasonString() {
        return "Timeout while waiting for AUTH or DISCONNECT.";
    }

    @Override // com.hivemq.client.internal.mqtt.handler.util.MqttTimeoutInboundHandler, com.hivemq.client.internal.mqtt.handler.MqttConnectionAwareHandler
    protected void onDisconnectEvent(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull final MqttDisconnectEvent mqttDisconnectEvent) {
        super.onDisconnectEvent(channelHandlerContext, mqttDisconnectEvent);
        AbstractMqttAuthHandler.MqttAuthState mqttAuthState = this.state;
        AbstractMqttAuthHandler.MqttAuthState mqttAuthState2 = AbstractMqttAuthHandler.MqttAuthState.NONE;
        if (mqttAuthState != mqttAuthState2) {
            callMechanism(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.auth.a0
                @Override // java.lang.Runnable
                public final void run() {
                    MqttReAuthHandler mqttReAuthHandler = this.f91225a;
                    mqttReAuthHandler.authMechanism.onReAuthError(mqttReAuthHandler.clientConfig, mqttDisconnectEvent.getCause());
                }
            });
            this.state = mqttAuthState2;
        }
        CompletableFlow completableFlow = this.flow;
        if (completableFlow != null) {
            completableFlow.onError(mqttDisconnectEvent.getCause());
            this.flow = null;
        }
    }

    @Override // com.hivemq.client.internal.mqtt.handler.auth.AbstractMqttAuthHandler
    void readAuthSuccess(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull final MqttAuth mqttAuth) {
        if (this.state != AbstractMqttAuthHandler.MqttAuthState.WAIT_FOR_SERVER) {
            MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, new Mqtt5AuthException(mqttAuth, "Must not receive AUTH with reason code SUCCESS if client side AUTH is pending."));
        } else {
            this.state = AbstractMqttAuthHandler.MqttAuthState.IN_PROGRESS_DONE;
            callMechanismFutureResult(new Supplier() { // from class: com.hivemq.client.internal.mqtt.handler.auth.x
                @Override // java.util.function.Supplier
                public final Object get() {
                    MqttReAuthHandler mqttReAuthHandler = this.f91278a;
                    return mqttReAuthHandler.authMechanism.onReAuthSuccess(mqttReAuthHandler.clientConfig, mqttAuth);
                }
            }, new Consumer() { // from class: com.hivemq.client.internal.mqtt.handler.auth.y
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MqttReAuthHandler.h(this.f91280a, (ChannelHandlerContext) obj);
                }
            }, new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.handler.auth.z
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    MqttDisconnectUtil.disconnect(((ChannelHandlerContext) obj).channel(), Mqtt5DisconnectReasonCode.NOT_AUTHORIZED, new Mqtt5AuthException(mqttAuth, "Server AUTH with reason code SUCCESS not accepted."));
                }
            });
        }
    }

    @Override // com.hivemq.client.internal.mqtt.handler.auth.AbstractMqttAuthHandler
    void readReAuth(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull final MqttAuth mqttAuth) {
        if (!this.clientConfig.getAdvancedConfig().isAllowServerReAuth()) {
            MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, new Mqtt5AuthException(mqttAuth, "Must not receive AUTH with reason code REAUTHENTICATE."));
        } else {
            if (this.state != AbstractMqttAuthHandler.MqttAuthState.NONE) {
                MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, new Mqtt5AuthException(mqttAuth, "Must not receive AUTH with reason code REAUTHENTICATE if reauth is still pending."));
                return;
            }
            final MqttAuthBuilder mqttAuthBuilder = new MqttAuthBuilder(Mqtt5AuthReasonCode.CONTINUE_AUTHENTICATION, getMethod());
            this.state = AbstractMqttAuthHandler.MqttAuthState.IN_PROGRESS_INIT;
            callMechanismFutureResult(new Supplier() { // from class: com.hivemq.client.internal.mqtt.handler.auth.q
                @Override // java.util.function.Supplier
                public final Object get() {
                    MqttReAuthHandler mqttReAuthHandler = this.f91265a;
                    return mqttReAuthHandler.authMechanism.onServerReAuth(mqttReAuthHandler.clientConfig, mqttAuth, mqttAuthBuilder);
                }
            }, new Consumer() { // from class: com.hivemq.client.internal.mqtt.handler.auth.r
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MqttReAuthHandler.m(this.f91268a, mqttAuthBuilder, (ChannelHandlerContext) obj);
                }
            }, new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.handler.auth.s
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    MqttDisconnectUtil.disconnect(((ChannelHandlerContext) obj).channel(), Mqtt5DisconnectReasonCode.NOT_AUTHORIZED, new Mqtt5AuthException(mqttAuth, "Server AUTH with reason code REAUTHENTICATE not accepted."));
                }
            });
        }
    }

    void reauth(@NotNull final CompletableFlow completableFlow) {
        if (this.clientConfig.executeInEventLoop(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.auth.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f91232a.writeReAuth(completableFlow);
            }
        })) {
            return;
        }
        completableFlow.onError(MqttClientStateExceptions.notConnected());
    }
}
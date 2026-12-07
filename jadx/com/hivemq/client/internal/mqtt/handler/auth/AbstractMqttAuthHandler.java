package com.hivemq.client.internal.mqtt.handler.auth;

import com.hivemq.client.internal.logging.InternalLogger;
import com.hivemq.client.internal.logging.InternalLoggerFactory;
import com.hivemq.client.internal.mqtt.MqttClientConfig;
import com.hivemq.client.internal.mqtt.datatypes.MqttUtf8StringImpl;
import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectUtil;
import com.hivemq.client.internal.mqtt.handler.util.MqttTimeoutInboundHandler;
import com.hivemq.client.internal.mqtt.message.auth.MqttAuth;
import com.hivemq.client.internal.mqtt.message.auth.MqttAuthBuilder;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.mqtt.mqtt5.auth.Mqtt5EnhancedAuthMechanism;
import com.hivemq.client.mqtt.mqtt5.exceptions.Mqtt5AuthException;
import com.hivemq.client.mqtt.mqtt5.message.auth.Mqtt5AuthReasonCode;
import com.hivemq.client.mqtt.mqtt5.message.disconnect.Mqtt5DisconnectReasonCode;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractMqttAuthHandler extends MqttTimeoutInboundHandler implements MqttAuthHandler {

    @NotNull
    static final InternalLogger LOGGER = InternalLoggerFactory.getLogger(AbstractMqttAuthHandler.class);

    @NotNull
    final Mqtt5EnhancedAuthMechanism authMechanism;

    @NotNull
    final MqttClientConfig clientConfig;

    @NotNull
    MqttAuthState state = MqttAuthState.NONE;

    /* JADX INFO: renamed from: com.hivemq.client.internal.mqtt.handler.auth.AbstractMqttAuthHandler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$hivemq$client$mqtt$mqtt5$message$auth$Mqtt5AuthReasonCode;

        static {
            int[] iArr = new int[Mqtt5AuthReasonCode.values().length];
            $SwitchMap$com$hivemq$client$mqtt$mqtt5$message$auth$Mqtt5AuthReasonCode = iArr;
            try {
                iArr[Mqtt5AuthReasonCode.CONTINUE_AUTHENTICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hivemq$client$mqtt$mqtt5$message$auth$Mqtt5AuthReasonCode[Mqtt5AuthReasonCode.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hivemq$client$mqtt$mqtt5$message$auth$Mqtt5AuthReasonCode[Mqtt5AuthReasonCode.REAUTHENTICATE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    enum MqttAuthState {
        NONE,
        WAIT_FOR_SERVER,
        IN_PROGRESS_INIT,
        IN_PROGRESS_RESPONSE,
        IN_PROGRESS_DONE
    }

    AbstractMqttAuthHandler(@NotNull MqttClientConfig mqttClientConfig, @NotNull Mqtt5EnhancedAuthMechanism mqtt5EnhancedAuthMechanism) {
        this.clientConfig = mqttClientConfig;
        this.authMechanism = mqtt5EnhancedAuthMechanism;
    }

    public static /* synthetic */ void a(AbstractMqttAuthHandler abstractMqttAuthHandler, Throwable th, BiConsumer biConsumer, Consumer consumer) {
        ChannelHandlerContext channelHandlerContext = abstractMqttAuthHandler.ctx;
        if (channelHandlerContext == null) {
            return;
        }
        if (th == null) {
            consumer.accept(channelHandlerContext);
        } else {
            LOGGER.error("Auth cancelled. Unexpected exception thrown by auth mechanism.", th);
            biConsumer.accept(abstractMqttAuthHandler.ctx, th);
        }
    }

    public static /* synthetic */ void e(AbstractMqttAuthHandler abstractMqttAuthHandler, Throwable th, BiConsumer biConsumer, Boolean bool, Consumer consumer) {
        if (abstractMqttAuthHandler.ctx == null) {
            return;
        }
        if (th != null) {
            LOGGER.error("Auth cancelled. Unexpected exception thrown by auth mechanism.", th);
            biConsumer.accept(abstractMqttAuthHandler.ctx, th);
        } else if (bool == null) {
            LOGGER.error("Auth cancelled. Unexpected null result returned by auth mechanism.");
            biConsumer.accept(abstractMqttAuthHandler.ctx, new NullPointerException("Result returned by auth mechanism must not be null."));
        } else if (bool.booleanValue()) {
            consumer.accept(abstractMqttAuthHandler.ctx);
        } else {
            biConsumer.accept(abstractMqttAuthHandler.ctx, null);
        }
    }

    public static /* synthetic */ void f(AbstractMqttAuthHandler abstractMqttAuthHandler, MqttAuthBuilder mqttAuthBuilder, ChannelHandlerContext channelHandlerContext) {
        abstractMqttAuthHandler.getClass();
        abstractMqttAuthHandler.state = MqttAuthState.WAIT_FOR_SERVER;
        channelHandlerContext.writeAndFlush(mqttAuthBuilder.build()).addListener((GenericFutureListener<? extends Future<? super Void>>) abstractMqttAuthHandler);
    }

    private void readAuthContinue(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull final MqttAuth mqttAuth) {
        if (this.state != MqttAuthState.WAIT_FOR_SERVER) {
            MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, new Mqtt5AuthException(mqttAuth, "Must not receive AUTH with reason code CONTINUE_AUTHENTICATION if client side AUTH is pending."));
            return;
        }
        final MqttAuthBuilder mqttAuthBuilder = new MqttAuthBuilder(Mqtt5AuthReasonCode.CONTINUE_AUTHENTICATION, getMethod());
        this.state = MqttAuthState.IN_PROGRESS_RESPONSE;
        callMechanismFutureResult(new Supplier() { // from class: com.hivemq.client.internal.mqtt.handler.auth.d
            @Override // java.util.function.Supplier
            public final Object get() {
                AbstractMqttAuthHandler abstractMqttAuthHandler = this.f91238a;
                return abstractMqttAuthHandler.authMechanism.onContinue(abstractMqttAuthHandler.clientConfig, mqttAuth, mqttAuthBuilder);
            }
        }, new Consumer() { // from class: com.hivemq.client.internal.mqtt.handler.auth.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                AbstractMqttAuthHandler.f(this.f91241a, mqttAuthBuilder, (ChannelHandlerContext) obj);
            }
        }, new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.handler.auth.f
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                MqttDisconnectUtil.disconnect(((ChannelHandlerContext) obj).channel(), Mqtt5DisconnectReasonCode.NOT_AUTHORIZED, new Mqtt5AuthException(mqttAuth, "Server auth not accepted."));
            }
        });
    }

    private boolean validateAuth(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttAuth mqttAuth) {
        if (mqttAuth.getMethod().equals(getMethod())) {
            return true;
        }
        MqttDisconnectUtil.disconnect(channelHandlerContext.channel(), Mqtt5DisconnectReasonCode.PROTOCOL_ERROR, new Mqtt5AuthException(mqttAuth, "Auth method in AUTH must be the same as in the CONNECT."));
        return false;
    }

    void callMechanism(@NotNull Runnable runnable) {
        try {
            runnable.run();
        } catch (Throwable th) {
            LOGGER.error("Auth cancelled. Unexpected exception thrown by auth mechanism.", th);
        }
    }

    void callMechanismFuture(@NotNull Supplier<CompletableFuture<Void>> supplier, @NotNull final Consumer<ChannelHandlerContext> consumer, @NotNull final BiConsumer<ChannelHandlerContext, Throwable> biConsumer) {
        if (this.ctx == null) {
            return;
        }
        try {
            supplier.get().whenComplete(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.handler.auth.a
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    AbstractMqttAuthHandler abstractMqttAuthHandler = this.f91222a;
                    abstractMqttAuthHandler.clientConfig.executeInEventLoop(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.auth.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractMqttAuthHandler.a(abstractMqttAuthHandler, th, biConsumer, consumer);
                        }
                    });
                }
            });
        } catch (Throwable th) {
            LOGGER.error("Auth cancelled. Unexpected exception thrown by auth mechanism.", th);
            biConsumer.accept(this.ctx, th);
        }
    }

    void callMechanismFutureResult(@NotNull Supplier<CompletableFuture<Boolean>> supplier, @NotNull final Consumer<ChannelHandlerContext> consumer, @NotNull final BiConsumer<ChannelHandlerContext, Throwable> biConsumer) {
        if (this.ctx == null) {
            return;
        }
        try {
            supplier.get().whenComplete(new BiConsumer() { // from class: com.hivemq.client.internal.mqtt.handler.auth.g
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    AbstractMqttAuthHandler abstractMqttAuthHandler = this.f91244a;
                    Throwable th = (Throwable) obj2;
                    abstractMqttAuthHandler.clientConfig.executeInEventLoop(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.auth.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractMqttAuthHandler.e(this.f91227a, th, biConsumer, bool, consumer);
                        }
                    });
                }
            });
        } catch (Throwable th) {
            LOGGER.error("Auth cancelled. Unexpected exception thrown by auth mechanism.", th);
            biConsumer.accept(this.ctx, th);
        }
    }

    @NotNull
    MqttUtf8StringImpl getMethod() {
        return (MqttUtf8StringImpl) Checks.notImplemented(this.authMechanism.getMethod(), MqttUtf8StringImpl.class, "Auth method");
    }

    @Override // com.hivemq.client.internal.mqtt.handler.util.MqttTimeoutInboundHandler
    protected final long getTimeoutMs() {
        return TimeUnit.SECONDS.toMillis(this.authMechanism.getTimeout());
    }

    @Override // com.hivemq.client.internal.mqtt.handler.util.MqttTimeoutInboundHandler
    @NotNull
    protected final Mqtt5DisconnectReasonCode getTimeoutReasonCode() {
        return Mqtt5DisconnectReasonCode.NOT_AUTHORIZED;
    }

    final void readAuth(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttAuth mqttAuth) {
        cancelTimeout();
        if (validateAuth(channelHandlerContext, mqttAuth)) {
            int i10 = AnonymousClass1.$SwitchMap$com$hivemq$client$mqtt$mqtt5$message$auth$Mqtt5AuthReasonCode[mqttAuth.getReasonCode().ordinal()];
            if (i10 == 1) {
                readAuthContinue(channelHandlerContext, mqttAuth);
            } else if (i10 == 2) {
                readAuthSuccess(channelHandlerContext, mqttAuth);
            } else {
                if (i10 != 3) {
                    return;
                }
                readReAuth(channelHandlerContext, mqttAuth);
            }
        }
    }

    abstract void readAuthSuccess(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttAuth mqttAuth);

    abstract void readReAuth(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull MqttAuth mqttAuth);
}
package com.hivemq.client.internal.mqtt.handler.websocket;

import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.FullHttpResponse;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketClientHandshaker;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketHandshakeException;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.ScheduledFuture;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
class MqttWebsocketHandshakeHandler extends ChannelInboundHandlerAdapter {

    @NotNull
    public static final String NAME = "ws.handshake";
    private final int handshakeTimeoutMs;

    @NotNull
    private final WebSocketClientHandshaker handshaker;

    @NotNull
    private final BiConsumer<Channel, Throwable> onError;

    @NotNull
    private final Consumer<Channel> onSuccess;

    @Nullable
    private ScheduledFuture<?> timeoutFuture;
    private boolean handshakeStarted = false;
    private boolean handshakeDone = false;

    MqttWebsocketHandshakeHandler(@NotNull WebSocketClientHandshaker webSocketClientHandshaker, int i10, @NotNull Consumer<Channel> consumer, @NotNull BiConsumer<Channel, Throwable> biConsumer) {
        this.handshaker = webSocketClientHandshaker;
        this.handshakeTimeoutMs = i10;
        this.onSuccess = consumer;
        this.onError = biConsumer;
    }

    public static /* synthetic */ void a(MqttWebsocketHandshakeHandler mqttWebsocketHandshakeHandler, ChannelHandlerContext channelHandlerContext) {
        if (mqttWebsocketHandshakeHandler.setHandshakeDone(channelHandlerContext)) {
            mqttWebsocketHandshakeHandler.onError.accept(channelHandlerContext.channel(), new WebSocketHandshakeException(android.support.v4.media.b.a(new StringBuilder("handshake timed out after "), mqttWebsocketHandshakeHandler.handshakeTimeoutMs, "ms")));
        }
    }

    private void finishHandshake(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull FullHttpResponse fullHttpResponse) {
        if (setHandshakeDone(channelHandlerContext)) {
            try {
                this.handshaker.finishHandshake(channelHandlerContext.channel(), fullHttpResponse);
                this.onSuccess.accept(channelHandlerContext.channel());
            } catch (Throwable th) {
                this.onError.accept(channelHandlerContext.channel(), th);
            }
        }
        fullHttpResponse.release();
    }

    private boolean setHandshakeDone(@NotNull ChannelHandlerContext channelHandlerContext) {
        if (this.handshakeDone) {
            return false;
        }
        this.handshakeDone = true;
        channelHandlerContext.pipeline().remove(this);
        ScheduledFuture<?> scheduledFuture = this.timeoutFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.timeoutFuture = null;
        }
        return true;
    }

    private void startHandshake(@NotNull final ChannelHandlerContext channelHandlerContext) {
        if (this.handshakeStarted) {
            return;
        }
        this.handshakeStarted = true;
        if (this.handshakeTimeoutMs > 0) {
            this.timeoutFuture = channelHandlerContext.channel().eventLoop().schedule(new Runnable() { // from class: com.hivemq.client.internal.mqtt.handler.websocket.b
                @Override // java.lang.Runnable
                public final void run() {
                    MqttWebsocketHandshakeHandler.a(this.f91343a, channelHandlerContext);
                }
            }, this.handshakeTimeoutMs, TimeUnit.MILLISECONDS);
        }
        this.handshaker.handshake(channelHandlerContext.channel(), channelHandlerContext.voidPromise());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelActive(@NotNull ChannelHandlerContext channelHandlerContext) {
        startHandshake(channelHandlerContext);
        channelHandlerContext.fireChannelActive();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelInactive(@NotNull ChannelHandlerContext channelHandlerContext) {
        if (setHandshakeDone(channelHandlerContext)) {
            this.onError.accept(channelHandlerContext.channel(), new WebSocketHandshakeException("connection was closed during handshake"));
        }
        channelHandlerContext.fireChannelInactive();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelRead(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj) {
        if (obj instanceof FullHttpResponse) {
            finishHandshake(channelHandlerContext, (FullHttpResponse) obj);
        } else {
            channelHandlerContext.fireChannelRead(obj);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Throwable th) {
        if (setHandshakeDone(channelHandlerContext)) {
            this.onError.accept(channelHandlerContext.channel(), th);
        } else {
            channelHandlerContext.fireExceptionCaught(th);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler
    public void handlerAdded(@NotNull ChannelHandlerContext channelHandlerContext) {
        if (channelHandlerContext.channel().isActive()) {
            startHandshake(channelHandlerContext);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter
    public boolean isSharable() {
        return false;
    }
}
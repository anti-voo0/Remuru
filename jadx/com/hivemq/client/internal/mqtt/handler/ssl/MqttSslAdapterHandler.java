package com.hivemq.client.internal.mqtt.handler.ssl;

import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter;
import com.hivemq.client.internal.shaded.io.netty.handler.ssl.SslHandler;
import com.hivemq.client.internal.shaded.io.netty.handler.ssl.SslHandshakeCompletionEvent;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: loaded from: classes5.dex */
class MqttSslAdapterHandler extends ChannelInboundHandlerAdapter {

    @NotNull
    public static final String NAME = "ssl.adapter";
    private boolean handshakeDone = false;

    @NotNull
    private final String host;

    @Nullable
    private final HostnameVerifier hostnameVerifier;

    @NotNull
    private final BiConsumer<Channel, Throwable> onError;

    @NotNull
    private final Consumer<Channel> onSuccess;

    @NotNull
    private final SslHandler sslHandler;

    public MqttSslAdapterHandler(@NotNull SslHandler sslHandler, @NotNull String str, @Nullable HostnameVerifier hostnameVerifier, @NotNull Consumer<Channel> consumer, @NotNull BiConsumer<Channel, Throwable> biConsumer) {
        this.sslHandler = sslHandler;
        this.host = str;
        this.hostnameVerifier = hostnameVerifier;
        this.onSuccess = consumer;
        this.onError = biConsumer;
    }

    private void handshakeComplete(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull SslHandshakeCompletionEvent sslHandshakeCompletionEvent) {
        if (setHandshakeDone()) {
            if (!sslHandshakeCompletionEvent.isSuccess()) {
                this.onError.accept(channelHandlerContext.channel(), sslHandshakeCompletionEvent.cause());
                return;
            }
            channelHandlerContext.pipeline().remove(this);
            HostnameVerifier hostnameVerifier = this.hostnameVerifier;
            if (hostnameVerifier == null || hostnameVerifier.verify(this.host, this.sslHandler.engine().getSession())) {
                this.onSuccess.accept(channelHandlerContext.channel());
            } else {
                this.onError.accept(channelHandlerContext.channel(), new SSLHandshakeException("Hostname verification failed"));
            }
        }
    }

    private boolean setHandshakeDone() {
        if (this.handshakeDone) {
            return false;
        }
        this.handshakeDone = true;
        return true;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Throwable th) {
        channelHandlerContext.pipeline().remove(this);
        if (setHandshakeDone()) {
            this.onError.accept(channelHandlerContext.channel(), th);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter
    public boolean isSharable() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void userEventTriggered(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj) {
        if (obj instanceof SslHandshakeCompletionEvent) {
            handshakeComplete(channelHandlerContext, (SslHandshakeCompletionEvent) obj);
        } else {
            channelHandlerContext.fireUserEventTriggered(obj);
        }
    }
}
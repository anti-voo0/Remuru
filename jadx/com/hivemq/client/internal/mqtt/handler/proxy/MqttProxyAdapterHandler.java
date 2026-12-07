package com.hivemq.client.internal.mqtt.handler.proxy;

import com.hivemq.client.internal.mqtt.MqttProxyConfigImpl;
import com.hivemq.client.internal.shaded.io.netty.channel.Channel;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelDuplexHandler;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPipeline;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise;
import com.hivemq.client.internal.shaded.io.netty.handler.proxy.HttpProxyHandler;
import com.hivemq.client.internal.shaded.io.netty.handler.proxy.ProxyHandler;
import com.hivemq.client.internal.shaded.io.netty.handler.proxy.Socks4ProxyHandler;
import com.hivemq.client.internal.shaded.io.netty.handler.proxy.Socks5ProxyHandler;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.Future;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.FutureListener;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.mqtt.MqttProxyProtocol;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.NoSuchElementException;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
class MqttProxyAdapterHandler extends ChannelDuplexHandler implements FutureListener<Channel> {
    private boolean handshakeDone = false;

    @NotNull
    private final BiConsumer<Channel, Throwable> onError;

    @NotNull
    private final Consumer<Channel> onSuccess;

    @NotNull
    private final MqttProxyConfigImpl proxyConfig;

    @NotNull
    private final InetSocketAddress serverAddress;

    @NotNull
    private static final String PROXY_HANDLER_NAME = "proxy";

    @NotNull
    public static final String NAME = "proxy.adapter";

    /* JADX INFO: renamed from: com.hivemq.client.internal.mqtt.handler.proxy.MqttProxyAdapterHandler$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$hivemq$client$mqtt$MqttProxyProtocol;

        static {
            int[] iArr = new int[MqttProxyProtocol.values().length];
            $SwitchMap$com$hivemq$client$mqtt$MqttProxyProtocol = iArr;
            try {
                iArr[MqttProxyProtocol.SOCKS_4.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$hivemq$client$mqtt$MqttProxyProtocol[MqttProxyProtocol.SOCKS_5.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$hivemq$client$mqtt$MqttProxyProtocol[MqttProxyProtocol.HTTP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public MqttProxyAdapterHandler(@NotNull MqttProxyConfigImpl mqttProxyConfigImpl, @NotNull InetSocketAddress inetSocketAddress, @NotNull Consumer<Channel> consumer, @NotNull BiConsumer<Channel, Throwable> biConsumer) {
        this.proxyConfig = mqttProxyConfigImpl;
        this.serverAddress = inetSocketAddress;
        this.onSuccess = consumer;
        this.onError = biConsumer;
    }

    private boolean setHandshakeDone(@NotNull ChannelPipeline channelPipeline) {
        if (this.handshakeDone) {
            return false;
        }
        this.handshakeDone = true;
        channelPipeline.remove(this);
        try {
            channelPipeline.remove("proxy");
        } catch (NoSuchElementException unused) {
        }
        return true;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelDuplexHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    public void connect(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull SocketAddress socketAddress, @Nullable SocketAddress socketAddress2, @NotNull ChannelPromise channelPromise) {
        ProxyHandler socks4ProxyHandler;
        ProxyHandler socks5ProxyHandler;
        Channel channel = channelHandlerContext.channel();
        String rawUsername = this.proxyConfig.getRawUsername();
        String rawPassword = this.proxyConfig.getRawPassword();
        int i10 = AnonymousClass1.$SwitchMap$com$hivemq$client$mqtt$MqttProxyProtocol[this.proxyConfig.getProtocol().ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                socks5ProxyHandler = new Socks5ProxyHandler(socketAddress, rawUsername, rawPassword);
            } else {
                if (i10 != 3) {
                    if (setHandshakeDone(channel.pipeline())) {
                        this.onError.accept(channel, new IllegalStateException("Unknown proxy protocol " + this.proxyConfig.getProtocol()));
                        return;
                    }
                    return;
                }
                if (rawUsername == null && rawPassword == null) {
                    socks4ProxyHandler = new HttpProxyHandler(socketAddress);
                } else {
                    if (rawUsername == null) {
                        rawUsername = "";
                    }
                    if (rawPassword == null) {
                        rawPassword = "";
                    }
                    socks5ProxyHandler = new HttpProxyHandler(socketAddress, rawUsername, rawPassword);
                }
            }
            socks4ProxyHandler = socks5ProxyHandler;
        } else {
            socks4ProxyHandler = new Socks4ProxyHandler(socketAddress, rawUsername);
        }
        socks4ProxyHandler.setConnectTimeoutMillis(this.proxyConfig.getHandshakeTimeoutMs());
        socks4ProxyHandler.connectFuture().addListener(this);
        channel.pipeline().addFirst("proxy", socks4ProxyHandler);
        channelHandlerContext.connect(this.serverAddress, socketAddress2, channelPromise);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void exceptionCaught(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Throwable th) {
        if (setHandshakeDone(channelHandlerContext.pipeline())) {
            this.onError.accept(channelHandlerContext.channel(), th);
        } else {
            channelHandlerContext.fireExceptionCaught(th);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter
    public boolean isSharable() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(@NotNull Future<Channel> future) {
        if (future.isSuccess()) {
            Channel now = future.getNow();
            if (setHandshakeDone(now.pipeline())) {
                this.onSuccess.accept(now);
            }
        }
    }
}
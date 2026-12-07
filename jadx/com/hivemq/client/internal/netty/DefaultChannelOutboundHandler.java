package com.hivemq.client.internal.netty;

import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import java.net.SocketAddress;

/* JADX INFO: loaded from: classes5.dex */
public interface DefaultChannelOutboundHandler extends ChannelOutboundHandler {
    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    default void bind(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull SocketAddress socketAddress, @NotNull ChannelPromise channelPromise) {
        channelHandlerContext.bind(socketAddress, channelPromise);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    default void close(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull ChannelPromise channelPromise) {
        channelHandlerContext.close(channelPromise);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    default void connect(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull SocketAddress socketAddress, @Nullable SocketAddress socketAddress2, @NotNull ChannelPromise channelPromise) {
        channelHandlerContext.connect(socketAddress, socketAddress2, channelPromise);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    default void deregister(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull ChannelPromise channelPromise) {
        channelHandlerContext.deregister(channelPromise);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    default void disconnect(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull ChannelPromise channelPromise) {
        channelHandlerContext.disconnect(channelPromise);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    default void flush(@NotNull ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.flush();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    default void read(@NotNull ChannelHandlerContext channelHandlerContext) {
        channelHandlerContext.read();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    default void write(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj, @NotNull ChannelPromise channelPromise) {
        channelHandlerContext.write(obj, channelPromise);
    }
}
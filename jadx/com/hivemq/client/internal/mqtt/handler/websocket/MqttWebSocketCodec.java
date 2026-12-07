package com.hivemq.client.internal.mqtt.handler.websocket;

import com.hivemq.client.internal.mqtt.handler.disconnect.MqttDisconnectUtil;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelDuplexHandler;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandler;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPromise;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.BinaryWebSocketFrame;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.CloseWebSocketFrame;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.ContinuationWebSocketFrame;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.PingWebSocketFrame;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.PongWebSocketFrame;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame;
import com.hivemq.client.internal.shaded.javax.inject.Inject;
import com.hivemq.client.internal.shaded.javax.inject.Singleton;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Singleton
@ChannelHandler.Sharable
public class MqttWebSocketCodec extends ChannelDuplexHandler {

    @NotNull
    public static final String NAME = "ws.mqtt";

    @Inject
    MqttWebSocketCodec() {
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandlerAdapter, com.hivemq.client.internal.shaded.io.netty.channel.ChannelInboundHandler
    public void channelRead(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj) {
        if (!(obj instanceof WebSocketFrame)) {
            channelHandlerContext.fireChannelRead(obj);
            return;
        }
        WebSocketFrame webSocketFrame = (WebSocketFrame) obj;
        if ((obj instanceof BinaryWebSocketFrame) || (obj instanceof ContinuationWebSocketFrame)) {
            channelHandlerContext.fireChannelRead((Object) webSocketFrame.content());
            return;
        }
        if (obj instanceof TextWebSocketFrame) {
            webSocketFrame.release();
            MqttDisconnectUtil.close(channelHandlerContext.channel(), "Must not receive text websocket frames");
        } else if (obj instanceof CloseWebSocketFrame) {
            webSocketFrame.release();
            channelHandlerContext.close();
        } else if (obj instanceof PingWebSocketFrame) {
            channelHandlerContext.channel().writeAndFlush(new PongWebSocketFrame(webSocketFrame.content()));
        } else {
            webSocketFrame.release();
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerAdapter
    public boolean isSharable() {
        return true;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.channel.ChannelDuplexHandler, com.hivemq.client.internal.shaded.io.netty.channel.ChannelOutboundHandler
    public void write(@NotNull ChannelHandlerContext channelHandlerContext, @NotNull Object obj, @NotNull ChannelPromise channelPromise) {
        if (obj instanceof ByteBuf) {
            channelHandlerContext.write(new BinaryWebSocketFrame((ByteBuf) obj), channelPromise);
        } else {
            channelHandlerContext.write(obj, channelPromise);
        }
    }
}
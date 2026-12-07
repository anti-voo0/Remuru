package com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.Unpooled;

/* JADX INFO: loaded from: classes5.dex */
public class PingWebSocketFrame extends WebSocketFrame {
    public PingWebSocketFrame() {
        super(true, 0, Unpooled.buffer(0));
    }

    public PingWebSocketFrame(ByteBuf byteBuf) {
        super(byteBuf);
    }

    public PingWebSocketFrame(boolean z10, int i10, ByteBuf byteBuf) {
        super(z10, i10, byteBuf);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public PingWebSocketFrame copy() {
        return (PingWebSocketFrame) super.copy();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public PingWebSocketFrame duplicate() {
        return (PingWebSocketFrame) super.duplicate();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public PingWebSocketFrame replace(ByteBuf byteBuf) {
        return new PingWebSocketFrame(isFinalFragment(), rsv(), byteBuf);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public PingWebSocketFrame retainedDuplicate() {
        return (PingWebSocketFrame) super.retainedDuplicate();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public PingWebSocketFrame retain() {
        super.retain();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public PingWebSocketFrame touch() {
        super.touch();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public PingWebSocketFrame retain(int i10) {
        super.retain(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public PingWebSocketFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
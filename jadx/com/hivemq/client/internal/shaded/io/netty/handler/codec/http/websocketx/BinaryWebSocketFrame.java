package com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.Unpooled;

/* JADX INFO: loaded from: classes5.dex */
public class BinaryWebSocketFrame extends WebSocketFrame {
    public BinaryWebSocketFrame() {
        super(Unpooled.buffer(0));
    }

    public BinaryWebSocketFrame(ByteBuf byteBuf) {
        super(byteBuf);
    }

    public BinaryWebSocketFrame(boolean z10, int i10, ByteBuf byteBuf) {
        super(z10, i10, byteBuf);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public BinaryWebSocketFrame copy() {
        return (BinaryWebSocketFrame) super.copy();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public BinaryWebSocketFrame duplicate() {
        return (BinaryWebSocketFrame) super.duplicate();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public BinaryWebSocketFrame replace(ByteBuf byteBuf) {
        return new BinaryWebSocketFrame(isFinalFragment(), rsv(), byteBuf);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public BinaryWebSocketFrame retainedDuplicate() {
        return (BinaryWebSocketFrame) super.retainedDuplicate();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public BinaryWebSocketFrame retain() {
        super.retain();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public BinaryWebSocketFrame touch() {
        super.touch();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public BinaryWebSocketFrame retain(int i10) {
        super.retain(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public BinaryWebSocketFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
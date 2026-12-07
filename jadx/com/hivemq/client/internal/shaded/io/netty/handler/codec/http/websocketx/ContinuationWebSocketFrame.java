package com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.Unpooled;
import com.hivemq.client.internal.shaded.io.netty.util.CharsetUtil;

/* JADX INFO: loaded from: classes5.dex */
public class ContinuationWebSocketFrame extends WebSocketFrame {
    public ContinuationWebSocketFrame() {
        this(Unpooled.buffer(0));
    }

    private static ByteBuf fromText(String str) {
        return (str == null || str.isEmpty()) ? Unpooled.EMPTY_BUFFER : Unpooled.copiedBuffer(str, CharsetUtil.UTF_8);
    }

    public String text() {
        return content().toString(CharsetUtil.UTF_8);
    }

    public ContinuationWebSocketFrame(ByteBuf byteBuf) {
        super(byteBuf);
    }

    public ContinuationWebSocketFrame(boolean z10, int i10, ByteBuf byteBuf) {
        super(z10, i10, byteBuf);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public ContinuationWebSocketFrame copy() {
        return (ContinuationWebSocketFrame) super.copy();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public ContinuationWebSocketFrame duplicate() {
        return (ContinuationWebSocketFrame) super.duplicate();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public ContinuationWebSocketFrame replace(ByteBuf byteBuf) {
        return new ContinuationWebSocketFrame(isFinalFragment(), rsv(), byteBuf);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public ContinuationWebSocketFrame retainedDuplicate() {
        return (ContinuationWebSocketFrame) super.retainedDuplicate();
    }

    public ContinuationWebSocketFrame(boolean z10, int i10, String str) {
        this(z10, i10, fromText(str));
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ContinuationWebSocketFrame retain() {
        super.retain();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ContinuationWebSocketFrame touch() {
        super.touch();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ContinuationWebSocketFrame retain(int i10) {
        super.retain(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ContinuationWebSocketFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
package com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.Unpooled;
import com.hivemq.client.internal.shaded.io.netty.util.CharsetUtil;

/* JADX INFO: loaded from: classes5.dex */
public class TextWebSocketFrame extends WebSocketFrame {
    public TextWebSocketFrame() {
        super(Unpooled.buffer(0));
    }

    private static ByteBuf fromText(String str) {
        return (str == null || str.isEmpty()) ? Unpooled.EMPTY_BUFFER : Unpooled.copiedBuffer(str, CharsetUtil.UTF_8);
    }

    public String text() {
        return content().toString(CharsetUtil.UTF_8);
    }

    public TextWebSocketFrame(String str) {
        super(fromText(str));
    }

    public TextWebSocketFrame(ByteBuf byteBuf) {
        super(byteBuf);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public TextWebSocketFrame copy() {
        return (TextWebSocketFrame) super.copy();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public TextWebSocketFrame duplicate() {
        return (TextWebSocketFrame) super.duplicate();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public TextWebSocketFrame replace(ByteBuf byteBuf) {
        return new TextWebSocketFrame(isFinalFragment(), rsv(), byteBuf);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public TextWebSocketFrame retainedDuplicate() {
        return (TextWebSocketFrame) super.retainedDuplicate();
    }

    public TextWebSocketFrame(boolean z10, int i10, String str) {
        super(z10, i10, fromText(str));
    }

    public TextWebSocketFrame(boolean z10, int i10, ByteBuf byteBuf) {
        super(z10, i10, byteBuf);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public TextWebSocketFrame retain() {
        super.retain();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public TextWebSocketFrame touch() {
        super.touch();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public TextWebSocketFrame retain(int i10) {
        super.retain(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketFrame, com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public TextWebSocketFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
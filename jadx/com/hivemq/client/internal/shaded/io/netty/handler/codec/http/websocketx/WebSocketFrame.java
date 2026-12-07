package com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes5.dex */
public abstract class WebSocketFrame extends DefaultByteBufHolder {
    private final boolean finalFragment;
    private final int rsv;

    protected WebSocketFrame(ByteBuf byteBuf) {
        this(true, 0, byteBuf);
    }

    public boolean isFinalFragment() {
        return this.finalFragment;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public abstract WebSocketFrame replace(ByteBuf byteBuf);

    public int rsv() {
        return this.rsv;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName(this));
        sb2.append("(data: ");
        return bc.a(sb2, contentToString(), ')');
    }

    protected WebSocketFrame(boolean z10, int i10, ByteBuf byteBuf) {
        super(byteBuf);
        this.finalFragment = z10;
        this.rsv = i10;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public WebSocketFrame copy() {
        return (WebSocketFrame) super.copy();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public WebSocketFrame duplicate() {
        return (WebSocketFrame) super.duplicate();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public WebSocketFrame retainedDuplicate() {
        return (WebSocketFrame) super.retainedDuplicate();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public WebSocketFrame retain() {
        super.retain();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public WebSocketFrame touch() {
        super.touch();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public WebSocketFrame retain(int i10) {
        super.retain(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.DefaultByteBufHolder, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public WebSocketFrame touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
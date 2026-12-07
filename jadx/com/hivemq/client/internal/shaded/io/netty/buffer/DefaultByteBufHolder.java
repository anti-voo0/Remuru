package com.hivemq.client.internal.shaded.io.netty.buffer;

import androidx.compose.foundation.layout.bc;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultByteBufHolder implements ByteBufHolder {
    private final ByteBuf data;

    public DefaultByteBufHolder(ByteBuf byteBuf) {
        this.data = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "data");
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public ByteBuf content() {
        return ByteBufUtil.ensureAccessible(this.data);
    }

    protected final String contentToString() {
        return this.data.toString();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public ByteBufHolder copy() {
        return replace(this.data.copy());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public ByteBufHolder duplicate() {
        return replace(this.data.duplicate());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.data.equals(((DefaultByteBufHolder) obj).data);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public int refCnt() {
        return this.data.refCnt();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public boolean release() {
        return this.data.release();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public ByteBufHolder replace(ByteBuf byteBuf) {
        return new DefaultByteBufHolder(byteBuf);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public ByteBufHolder retainedDuplicate() {
        return replace(this.data.retainedDuplicate());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(StringUtil.simpleClassName(this));
        sb2.append('(');
        return bc.a(sb2, contentToString(), ')');
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public boolean release(int i10) {
        return this.data.release(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBufHolder retain() {
        this.data.retain();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBufHolder touch() {
        this.data.touch();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBufHolder retain(int i10) {
        this.data.retain(i10);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBufHolder touch(Object obj) {
        this.data.touch(obj);
        return this;
    }
}
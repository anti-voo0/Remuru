package com.hivemq.client.internal.shaded.io.netty.handler.ssl;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.util.AbstractReferenceCounted;
import com.hivemq.client.internal.shaded.io.netty.util.IllegalReferenceCountException;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;

/* JADX INFO: loaded from: classes5.dex */
class PemValue extends AbstractReferenceCounted implements PemEncoded {
    private final ByteBuf content;
    private final boolean sensitive;

    PemValue(ByteBuf byteBuf, boolean z10) {
        this.content = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "content");
        this.sensitive = z10;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public ByteBuf content() {
        int iRefCnt = refCnt();
        if (iRefCnt > 0) {
            return this.content;
        }
        throw new IllegalReferenceCountException(iRefCnt);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.AbstractReferenceCounted
    protected void deallocate() {
        if (this.sensitive) {
            SslUtils.zeroout(this.content);
        }
        this.content.release();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.ssl.PemEncoded
    public boolean isSensitive() {
        return this.sensitive;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.ssl.PemEncoded, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public PemValue copy() {
        return replace(this.content.copy());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.ssl.PemEncoded, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public PemValue duplicate() {
        return replace(this.content.duplicate());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.ssl.PemEncoded, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public PemValue replace(ByteBuf byteBuf) {
        return new PemValue(byteBuf, this.sensitive);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.ssl.PemEncoded, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufHolder
    public PemValue retainedDuplicate() {
        return replace(this.content.retainedDuplicate());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.AbstractReferenceCounted, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public PemValue retain() {
        return (PemValue) super.retain();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.AbstractReferenceCounted, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public PemValue touch() {
        return (PemValue) super.touch();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.AbstractReferenceCounted, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public PemValue retain(int i10) {
        return (PemValue) super.retain(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public PemValue touch(Object obj) {
        this.content.touch(obj);
        return this;
    }
}
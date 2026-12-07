package com.hivemq.client.internal.shaded.io.netty.buffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class AbstractDerivedByteBuf extends AbstractByteBuf {
    protected AbstractDerivedByteBuf(int i10) {
        super(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuffer internalNioBuffer(int i10, int i11) {
        return nioBuffer(i10, i11);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    final boolean isAccessible() {
        return isAccessible0();
    }

    boolean isAccessible0() {
        return unwrap().isAccessible();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public boolean isContiguous() {
        return unwrap().isContiguous();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.AbstractByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public boolean isReadOnly() {
        return unwrap().isReadOnly();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuffer nioBuffer(int i10, int i11) {
        return unwrap().nioBuffer(i10, i11);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public final int refCnt() {
        return refCnt0();
    }

    int refCnt0() {
        return unwrap().refCnt();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public final boolean release() {
        return release0();
    }

    boolean release0() {
        return unwrap().release();
    }

    ByteBuf retain0() {
        unwrap().retain();
        return this;
    }

    ByteBuf touch0() {
        unwrap().touch();
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public final boolean release(int i10) {
        return release0(i10);
    }

    boolean release0(int i10) {
        return unwrap().release(i10);
    }

    ByteBuf retain0(int i10) {
        unwrap().retain(i10);
        return this;
    }

    ByteBuf touch0(Object obj) {
        unwrap().touch(obj);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public final ByteBuf retain() {
        return retain0();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public final ByteBuf touch() {
        return touch0();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public final ByteBuf retain(int i10) {
        return retain0(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public final ByteBuf touch(Object obj) {
        return touch0(obj);
    }
}
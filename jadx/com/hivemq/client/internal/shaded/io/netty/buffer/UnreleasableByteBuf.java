package com.hivemq.client.internal.shaded.io.netty.buffer;

import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
final class UnreleasableByteBuf extends WrappedByteBuf {
    private SwappedByteBuf swappedBuf;

    UnreleasableByteBuf(ByteBuf byteBuf) {
        super(byteBuf instanceof UnreleasableByteBuf ? byteBuf.unwrap() : byteBuf);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf asReadOnly() {
        return this.buf.isReadOnly() ? this : new UnreleasableByteBuf(this.buf.asReadOnly());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf duplicate() {
        return new UnreleasableByteBuf(this.buf.duplicate());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf order(ByteOrder byteOrder) {
        if (ObjectUtil.checkNotNull(byteOrder, "endianness") == order()) {
            return this;
        }
        SwappedByteBuf swappedByteBuf = this.swappedBuf;
        if (swappedByteBuf != null) {
            return swappedByteBuf;
        }
        SwappedByteBuf swappedByteBuf2 = new SwappedByteBuf(this);
        this.swappedBuf = swappedByteBuf2;
        return swappedByteBuf2;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf readRetainedSlice(int i10) {
        return readSlice(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf readSlice(int i10) {
        return new UnreleasableByteBuf(this.buf.readSlice(i10));
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public boolean release() {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBuf retain() {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf retainedDuplicate() {
        return duplicate();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice() {
        return slice();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf slice() {
        return new UnreleasableByteBuf(this.buf.slice());
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBuf touch() {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public boolean release(int i10) {
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBuf retain(int i10) {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf retainedSlice(int i10, int i11) {
        return slice(i10, i11);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf slice(int i10, int i11) {
        return new UnreleasableByteBuf(this.buf.slice(i10, i11));
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.WrappedByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBuf touch(Object obj) {
        return this;
    }
}
package com.hivemq.client.internal.shaded.io.netty.buffer;

import com.hivemq.client.internal.shaded.io.netty.util.internal.ReferenceCountUpdater;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractReferenceCountedByteBuf extends AbstractByteBuf {
    private volatile int refCnt;
    private static final long REFCNT_FIELD_OFFSET = ReferenceCountUpdater.getUnsafeOffset(AbstractReferenceCountedByteBuf.class, "refCnt");
    private static final AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> AIF_UPDATER = AtomicIntegerFieldUpdater.newUpdater(AbstractReferenceCountedByteBuf.class, "refCnt");
    private static final ReferenceCountUpdater<AbstractReferenceCountedByteBuf> updater = new ReferenceCountUpdater<AbstractReferenceCountedByteBuf>() { // from class: com.hivemq.client.internal.shaded.io.netty.buffer.AbstractReferenceCountedByteBuf.1
        @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.ReferenceCountUpdater
        protected long unsafeOffset() {
            return AbstractReferenceCountedByteBuf.REFCNT_FIELD_OFFSET;
        }

        @Override // com.hivemq.client.internal.shaded.io.netty.util.internal.ReferenceCountUpdater
        protected AtomicIntegerFieldUpdater<AbstractReferenceCountedByteBuf> updater() {
            return AbstractReferenceCountedByteBuf.AIF_UPDATER;
        }
    };

    protected AbstractReferenceCountedByteBuf(int i10) {
        super(i10);
        updater.setInitialValue(this);
    }

    private boolean handleRelease(boolean z10) {
        if (z10) {
            deallocate();
        }
        return z10;
    }

    protected abstract void deallocate();

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    boolean isAccessible() {
        return updater.isLiveNonVolatile(this);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public int refCnt() {
        return updater.refCnt(this);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public boolean release() {
        return handleRelease(updater.release(this));
    }

    protected final void resetRefCnt() {
        updater.resetRefCnt(this);
    }

    protected final void setRefCnt(int i10) {
        updater.setRefCnt(this, i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBuf touch() {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public boolean release(int i10) {
        return handleRelease(updater.release(this, i10));
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBuf touch(Object obj) {
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBuf retain() {
        return (ByteBuf) updater.retain(this);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf, com.hivemq.client.internal.shaded.io.netty.util.ReferenceCounted
    public ByteBuf retain(int i10) {
        return (ByteBuf) updater.retain(this, i10);
    }
}
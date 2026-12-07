package com.hivemq.client.internal.shaded.io.netty.buffer;

import com.hivemq.client.internal.shaded.io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
class UnpooledUnsafeNoCleanerDirectByteBuf extends UnpooledUnsafeDirectByteBuf {
    UnpooledUnsafeNoCleanerDirectByteBuf(ByteBufAllocator byteBufAllocator, int i10, int i11) {
        super(byteBufAllocator, i10, i11);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.UnpooledDirectByteBuf
    protected ByteBuffer allocateDirect(int i10) {
        return PlatformDependent.allocateDirectNoCleaner(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.UnpooledDirectByteBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf capacity(int i10) {
        checkNewCapacity(i10);
        if (i10 == capacity()) {
            return this;
        }
        trimIndicesToCapacity(i10);
        setByteBuffer(reallocateDirect(this.buffer, i10), false);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.UnpooledDirectByteBuf
    protected void freeDirect(ByteBuffer byteBuffer) {
        PlatformDependent.freeDirectNoCleaner(byteBuffer);
    }

    ByteBuffer reallocateDirect(ByteBuffer byteBuffer, int i10) {
        return PlatformDependent.reallocateDirectNoCleaner(byteBuffer, i10);
    }
}
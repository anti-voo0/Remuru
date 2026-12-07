package com.hivemq.client.internal.shaded.io.netty.buffer;

import com.hivemq.client.internal.shaded.io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class WrappedUnpooledUnsafeDirectByteBuf extends UnpooledUnsafeDirectByteBuf {
    WrappedUnpooledUnsafeDirectByteBuf(ByteBufAllocator byteBufAllocator, long j10, int i10, boolean z10) {
        super(byteBufAllocator, PlatformDependent.directBuffer(j10, i10), i10, z10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.UnpooledDirectByteBuf
    protected void freeDirect(ByteBuffer byteBuffer) {
        PlatformDependent.freeMemory(this.memoryAddress);
    }
}
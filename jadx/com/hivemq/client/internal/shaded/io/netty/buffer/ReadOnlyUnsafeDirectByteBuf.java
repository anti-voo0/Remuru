package com.hivemq.client.internal.shaded.io.netty.buffer;

import android.support.v4.media.a;
import com.hivemq.client.internal.shaded.io.netty.util.internal.ObjectUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
final class ReadOnlyUnsafeDirectByteBuf extends ReadOnlyByteBufferBuf {
    private final long memoryAddress;

    ReadOnlyUnsafeDirectByteBuf(ByteBufAllocator byteBufAllocator, ByteBuffer byteBuffer) {
        super(byteBufAllocator, byteBuffer);
        this.memoryAddress = PlatformDependent.directBufferAddress(this.buffer);
    }

    private long addr(int i10) {
        return this.memoryAddress + ((long) i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ReadOnlyByteBufferBuf, com.hivemq.client.internal.shaded.io.netty.buffer.AbstractByteBuf
    protected byte _getByte(int i10) {
        return UnsafeByteBufUtil.getByte(addr(i10));
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ReadOnlyByteBufferBuf, com.hivemq.client.internal.shaded.io.netty.buffer.AbstractByteBuf
    protected int _getInt(int i10) {
        return UnsafeByteBufUtil.getInt(addr(i10));
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ReadOnlyByteBufferBuf, com.hivemq.client.internal.shaded.io.netty.buffer.AbstractByteBuf
    protected long _getLong(int i10) {
        return UnsafeByteBufUtil.getLong(addr(i10));
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ReadOnlyByteBufferBuf, com.hivemq.client.internal.shaded.io.netty.buffer.AbstractByteBuf
    protected short _getShort(int i10) {
        return UnsafeByteBufUtil.getShort(addr(i10));
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ReadOnlyByteBufferBuf, com.hivemq.client.internal.shaded.io.netty.buffer.AbstractByteBuf
    protected int _getUnsignedMedium(int i10) {
        return UnsafeByteBufUtil.getUnsignedMedium(addr(i10));
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ReadOnlyByteBufferBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf copy(int i10, int i11) {
        checkIndex(i10, i11);
        ByteBuf byteBufDirectBuffer = alloc().directBuffer(i11, maxCapacity());
        if (i11 != 0) {
            if (byteBufDirectBuffer.hasMemoryAddress()) {
                PlatformDependent.copyMemory(addr(i10), byteBufDirectBuffer.memoryAddress(), i11);
                byteBufDirectBuffer.setIndex(0, i11);
                return byteBufDirectBuffer;
            }
            byteBufDirectBuffer.writeBytes(this, i10, i11);
        }
        return byteBufDirectBuffer;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ReadOnlyByteBufferBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i10, ByteBuf byteBuf, int i11, int i12) {
        checkIndex(i10, i12);
        ObjectUtil.checkNotNull(byteBuf, "dst");
        if (i11 < 0 || i11 > byteBuf.capacity() - i12) {
            throw new IndexOutOfBoundsException(a.a("dstIndex: ", i11));
        }
        if (byteBuf.hasMemoryAddress()) {
            PlatformDependent.copyMemory(addr(i10), ((long) i11) + byteBuf.memoryAddress(), i12);
            return this;
        }
        if (byteBuf.hasArray()) {
            PlatformDependent.copyMemory(addr(i10), byteBuf.array(), byteBuf.arrayOffset() + i11, i12);
            return this;
        }
        byteBuf.setBytes(i11, this, i10, i12);
        return this;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ReadOnlyByteBufferBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public boolean hasMemoryAddress() {
        return true;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ReadOnlyByteBufferBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public long memoryAddress() {
        return this.memoryAddress;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ReadOnlyByteBufferBuf, com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf
    public ByteBuf getBytes(int i10, byte[] bArr, int i11, int i12) {
        checkIndex(i10, i12);
        ObjectUtil.checkNotNull(bArr, "dst");
        if (i11 < 0 || i11 > bArr.length - i12) {
            throw new IndexOutOfBoundsException(String.format("dstIndex: %d, length: %d (expected: range(0, %d))", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(bArr.length)));
        }
        if (i12 != 0) {
            PlatformDependent.copyMemory(addr(i10), bArr, i11, i12);
        }
        return this;
    }
}
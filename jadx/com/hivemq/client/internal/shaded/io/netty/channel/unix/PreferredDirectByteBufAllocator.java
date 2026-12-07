package com.hivemq.client.internal.shaded.io.netty.channel.unix;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator;
import com.hivemq.client.internal.shaded.io.netty.buffer.CompositeByteBuf;

/* JADX INFO: loaded from: classes5.dex */
public final class PreferredDirectByteBufAllocator implements ByteBufAllocator {
    private ByteBufAllocator allocator;

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf buffer() {
        return this.allocator.directBuffer();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public int calculateNewCapacity(int i10, int i11) {
        return this.allocator.calculateNewCapacity(i10, i11);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public CompositeByteBuf compositeBuffer() {
        return this.allocator.compositeDirectBuffer();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public CompositeByteBuf compositeDirectBuffer() {
        return this.allocator.compositeDirectBuffer();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public CompositeByteBuf compositeHeapBuffer() {
        return this.allocator.compositeHeapBuffer();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf directBuffer() {
        return this.allocator.directBuffer();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf heapBuffer() {
        return this.allocator.heapBuffer();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf ioBuffer() {
        return this.allocator.directBuffer();
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public boolean isDirectBufferPooled() {
        return this.allocator.isDirectBufferPooled();
    }

    public void updateAllocator(ByteBufAllocator byteBufAllocator) {
        this.allocator = byteBufAllocator;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf buffer(int i10) {
        return this.allocator.directBuffer(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public CompositeByteBuf compositeBuffer(int i10) {
        return this.allocator.compositeDirectBuffer(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public CompositeByteBuf compositeDirectBuffer(int i10) {
        return this.allocator.compositeDirectBuffer(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public CompositeByteBuf compositeHeapBuffer(int i10) {
        return this.allocator.compositeHeapBuffer(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf directBuffer(int i10) {
        return this.allocator.directBuffer(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf heapBuffer(int i10) {
        return this.allocator.heapBuffer(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf ioBuffer(int i10) {
        return this.allocator.directBuffer(i10);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf buffer(int i10, int i11) {
        return this.allocator.directBuffer(i10, i11);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf directBuffer(int i10, int i11) {
        return this.allocator.directBuffer(i10, i11);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf heapBuffer(int i10, int i11) {
        return this.allocator.heapBuffer(i10, i11);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.buffer.ByteBufAllocator
    public ByteBuf ioBuffer(int i10, int i11) {
        return this.allocator.directBuffer(i10, i11);
    }
}
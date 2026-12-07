package com.google.crypto.tink.subtle;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;

/* JADX INFO: compiled from: RewindableReadableByteChannel.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 implements ReadableByteChannel, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ub.a("this")
    final ReadableByteChannel f87857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ub.a("this")
    ByteBuffer f87858b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ub.a("this")
    boolean f87859c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @ub.a("this")
    boolean f87860d = false;

    public h0(ReadableByteChannel baseChannel) {
        this.f87857a = baseChannel;
    }

    private synchronized void c(int newLimit) {
        try {
            if (this.f87858b.capacity() < newLimit) {
                int iPosition = this.f87858b.position();
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Math.max(this.f87858b.capacity() * 2, newLimit));
                this.f87858b.rewind();
                byteBufferAllocate.put(this.f87858b);
                byteBufferAllocate.position(iPosition);
                this.f87858b = byteBufferAllocate;
            }
            this.f87858b.limit(newLimit);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a() {
        this.f87859c = false;
    }

    public synchronized void b() throws IOException {
        if (!this.f87859c) {
            throw new IOException("Cannot rewind anymore.");
        }
        ByteBuffer byteBuffer = this.f87858b;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f87859c = false;
        this.f87860d = true;
        this.f87857a.close();
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        return this.f87857a.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer dst) throws IOException {
        if (this.f87860d) {
            return this.f87857a.read(dst);
        }
        int iRemaining = dst.remaining();
        if (iRemaining == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = this.f87858b;
        if (byteBuffer == null) {
            if (!this.f87859c) {
                this.f87860d = true;
                return this.f87857a.read(dst);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iRemaining);
            this.f87858b = byteBufferAllocate;
            int i10 = this.f87857a.read(byteBufferAllocate);
            this.f87858b.flip();
            if (i10 > 0) {
                dst.put(this.f87858b);
            }
            return i10;
        }
        if (byteBuffer.remaining() >= iRemaining) {
            int iLimit = this.f87858b.limit();
            ByteBuffer byteBuffer2 = this.f87858b;
            byteBuffer2.limit(byteBuffer2.position() + iRemaining);
            dst.put(this.f87858b);
            this.f87858b.limit(iLimit);
            if (!this.f87859c && !this.f87858b.hasRemaining()) {
                this.f87858b = null;
                this.f87860d = true;
            }
            return iRemaining;
        }
        int iRemaining2 = this.f87858b.remaining();
        int iPosition = this.f87858b.position();
        int iLimit2 = this.f87858b.limit();
        c((iRemaining - iRemaining2) + iLimit2);
        this.f87858b.position(iLimit2);
        int i11 = this.f87857a.read(this.f87858b);
        this.f87858b.flip();
        this.f87858b.position(iPosition);
        dst.put(this.f87858b);
        if (iRemaining2 == 0 && i11 < 0) {
            return -1;
        }
        int iPosition2 = this.f87858b.position() - iPosition;
        if (!this.f87859c && !this.f87858b.hasRemaining()) {
            this.f87858b = null;
            this.f87860d = true;
        }
        return iPosition2;
    }
}
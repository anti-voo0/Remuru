package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.x1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: SeekableByteChannelDecrypter.java */
/* JADX INFO: loaded from: classes5.dex */
final class c0 implements SeekableByteChannel, AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ub.a("this")
    SeekableByteChannel f87648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @ub.a("this")
    long f87649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @ub.a("this")
    long f87650e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f87652g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ub.a("this")
    SeekableByteChannel f87646a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ub.a("this")
    SeekableByteChannel f87647b = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Deque<x1> f87651f = new ArrayDeque();

    public c0(List<x1> allPrimitives, SeekableByteChannel ciphertextChannel, final byte[] associatedData) throws IOException {
        Iterator<x1> it = allPrimitives.iterator();
        while (it.hasNext()) {
            this.f87651f.add(it.next());
        }
        this.f87648c = ciphertextChannel;
        this.f87649d = -1L;
        this.f87650e = ciphertextChannel.position();
        this.f87652g = (byte[]) associatedData.clone();
    }

    @ub.a("this")
    private synchronized SeekableByteChannel a() throws IOException {
        SeekableByteChannel seekableByteChannelA;
        while (!this.f87651f.isEmpty()) {
            this.f87648c.position(this.f87650e);
            try {
                seekableByteChannelA = this.f87651f.removeFirst().a(this.f87648c, this.f87652g);
                long j10 = this.f87649d;
                if (j10 >= 0) {
                    seekableByteChannelA.position(j10);
                }
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new IOException("No matching key found for the ciphertext in the stream.");
        return seekableByteChannelA;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    @ub.a("this")
    public synchronized void close() throws IOException {
        this.f87648c.close();
    }

    @Override // java.nio.channels.Channel
    @ub.a("this")
    public synchronized boolean isOpen() {
        return this.f87648c.isOpen();
    }

    @Override // java.nio.channels.SeekableByteChannel
    @ub.a("this")
    @y5.a
    public synchronized SeekableByteChannel position(long newPosition) throws IOException {
        try {
            SeekableByteChannel seekableByteChannel = this.f87647b;
            if (seekableByteChannel != null) {
                seekableByteChannel.position(newPosition);
            } else {
                if (newPosition < 0) {
                    throw new IllegalArgumentException("Position must be non-negative");
                }
                this.f87649d = newPosition;
                SeekableByteChannel seekableByteChannel2 = this.f87646a;
                if (seekableByteChannel2 != null) {
                    seekableByteChannel2.position(newPosition);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    @ub.a("this")
    public synchronized int read(ByteBuffer dst) throws IOException {
        if (dst.remaining() == 0) {
            return 0;
        }
        SeekableByteChannel seekableByteChannel = this.f87647b;
        if (seekableByteChannel != null) {
            return seekableByteChannel.read(dst);
        }
        if (this.f87646a == null) {
            this.f87646a = a();
        }
        while (true) {
            try {
                int i10 = this.f87646a.read(dst);
                if (i10 == 0) {
                    return 0;
                }
                this.f87647b = this.f87646a;
                this.f87646a = null;
                return i10;
            } catch (IOException unused) {
                this.f87646a = a();
            }
        }
    }

    @Override // java.nio.channels.SeekableByteChannel
    @ub.a("this")
    public synchronized long size() throws IOException {
        SeekableByteChannel seekableByteChannel;
        seekableByteChannel = this.f87647b;
        if (seekableByteChannel == null) {
            throw new IOException("Cannot determine size before first read()-call.");
        }
        return seekableByteChannel.size();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public SeekableByteChannel truncate(long size) throws IOException {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer src) throws IOException {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel
    @ub.a("this")
    public synchronized long position() throws IOException {
        SeekableByteChannel seekableByteChannel = this.f87647b;
        if (seekableByteChannel != null) {
            return seekableByteChannel.position();
        }
        return this.f87649d;
    }
}
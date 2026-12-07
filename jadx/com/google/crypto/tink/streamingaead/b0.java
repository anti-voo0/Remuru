package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.x1;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ReadableByteChannelDecrypter.java */
/* JADX INFO: loaded from: classes5.dex */
final class b0 implements ReadableByteChannel, AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @ub.a("this")
    com.google.crypto.tink.subtle.h0 f87643c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    byte[] f87645e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @ub.a("this")
    ReadableByteChannel f87641a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @ub.a("this")
    ReadableByteChannel f87642b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Deque<x1> f87644d = new ArrayDeque();

    public b0(List<x1> allPrimitives, ReadableByteChannel ciphertextChannel, final byte[] associatedData) {
        Iterator<x1> it = allPrimitives.iterator();
        while (it.hasNext()) {
            this.f87644d.add(it.next());
        }
        this.f87643c = new com.google.crypto.tink.subtle.h0(ciphertextChannel);
        this.f87645e = (byte[]) associatedData.clone();
    }

    @ub.a("this")
    private synchronized ReadableByteChannel a() throws IOException {
        while (!this.f87644d.isEmpty()) {
            try {
            } catch (GeneralSecurityException unused) {
                this.f87643c.b();
            }
        }
        throw new IOException("No matching key found for the ciphertext in the stream.");
        return this.f87644d.removeFirst().c(this.f87643c, this.f87645e);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f87643c.close();
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        return this.f87643c.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer dst) throws IOException {
        if (dst.remaining() == 0) {
            return 0;
        }
        ReadableByteChannel readableByteChannel = this.f87642b;
        if (readableByteChannel != null) {
            return readableByteChannel.read(dst);
        }
        if (this.f87641a == null) {
            this.f87641a = a();
        }
        while (true) {
            try {
                int i10 = this.f87641a.read(dst);
                if (i10 == 0) {
                    return 0;
                }
                this.f87642b = this.f87641a;
                this.f87641a = null;
                this.f87643c.a();
                return i10;
            } catch (IOException unused) {
                this.f87643c.b();
                this.f87641a = a();
            }
        }
    }
}
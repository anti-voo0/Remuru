package com.google.crypto.tink.subtle;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.WritableByteChannel;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: StreamingAeadEncryptingChannel.java */
/* JADX INFO: loaded from: classes5.dex */
class r0 implements WritableByteChannel, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WritableByteChannel f87988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o0 f87989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ByteBuffer f87990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ByteBuffer f87991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f87992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f87993f = true;

    public r0(b0 streamAead, WritableByteChannel ciphertextChannel, byte[] associatedData) throws GeneralSecurityException, IOException {
        this.f87988a = ciphertextChannel;
        this.f87989b = streamAead.l(associatedData);
        int iJ = streamAead.j();
        this.f87992e = iJ;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iJ);
        this.f87990c = byteBufferAllocate;
        byteBufferAllocate.limit(this.f87992e - streamAead.f());
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(streamAead.h());
        this.f87991d = byteBufferAllocate2;
        byteBufferAllocate2.put(this.f87989b.a());
        this.f87991d.flip();
        ciphertextChannel.write(this.f87991d);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f87993f) {
            while (this.f87991d.remaining() > 0) {
                if (this.f87988a.write(this.f87991d) <= 0) {
                    throw new IOException("Failed to write ciphertext before closing");
                }
            }
            try {
                this.f87991d.clear();
                this.f87990c.flip();
                this.f87989b.b(this.f87990c, true, this.f87991d);
                this.f87991d.flip();
                while (this.f87991d.remaining() > 0) {
                    if (this.f87988a.write(this.f87991d) <= 0) {
                        throw new IOException("Failed to write ciphertext before closing");
                    }
                }
                this.f87988a.close();
                this.f87993f = false;
            } catch (GeneralSecurityException e10) {
                throw new IOException(e10);
            }
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f87993f;
    }

    @Override // java.nio.channels.WritableByteChannel
    public synchronized int write(ByteBuffer pt) throws IOException {
        try {
            if (!this.f87993f) {
                throw new ClosedChannelException();
            }
            if (this.f87991d.remaining() > 0) {
                this.f87988a.write(this.f87991d);
            }
            int iPosition = pt.position();
            while (pt.remaining() > this.f87990c.remaining()) {
                if (this.f87991d.remaining() > 0) {
                    return pt.position() - iPosition;
                }
                int iRemaining = this.f87990c.remaining();
                ByteBuffer byteBufferSlice = pt.slice();
                byteBufferSlice.limit(iRemaining);
                pt.position(pt.position() + iRemaining);
                try {
                    this.f87990c.flip();
                    this.f87991d.clear();
                    if (byteBufferSlice.remaining() != 0) {
                        this.f87989b.c(this.f87990c, byteBufferSlice, false, this.f87991d);
                    } else {
                        this.f87989b.b(this.f87990c, false, this.f87991d);
                    }
                    this.f87991d.flip();
                    this.f87988a.write(this.f87991d);
                    this.f87990c.clear();
                    this.f87990c.limit(this.f87992e);
                } catch (GeneralSecurityException e10) {
                    throw new IOException(e10);
                }
            }
            this.f87990c.put(pt);
            return pt.position() - iPosition;
        } catch (Throwable th) {
            throw th;
        }
    }
}
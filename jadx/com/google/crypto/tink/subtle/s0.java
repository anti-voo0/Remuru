package com.google.crypto.tink.subtle;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: StreamingAeadEncryptingStream.java */
/* JADX INFO: loaded from: classes5.dex */
class s0 extends FilterOutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private o0 f87996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f87997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ByteBuffer f87998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ByteBuffer f87999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f88000e;

    public s0(b0 streamAead, OutputStream ciphertextChannel, byte[] associatedData) throws GeneralSecurityException, IOException {
        super(ciphertextChannel);
        this.f87996a = streamAead.l(associatedData);
        int iJ = streamAead.j();
        this.f87997b = iJ;
        this.f87998c = ByteBuffer.allocate(iJ);
        this.f87999d = ByteBuffer.allocate(streamAead.h());
        this.f87998c.limit(this.f87997b - streamAead.f());
        ByteBuffer byteBufferA = this.f87996a.a();
        byte[] bArr = new byte[byteBufferA.remaining()];
        byteBufferA.get(bArr);
        ((FilterOutputStream) this).out.write(bArr);
        this.f88000e = true;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (this.f88000e) {
            try {
                this.f87998c.flip();
                this.f87999d.clear();
                this.f87996a.b(this.f87998c, true, this.f87999d);
                this.f87999d.flip();
                ((FilterOutputStream) this).out.write(this.f87999d.array(), this.f87999d.position(), this.f87999d.remaining());
                this.f88000e = false;
                super.close();
            } catch (GeneralSecurityException e10) {
                throw new IOException("ptBuffer.remaining():" + this.f87998c.remaining() + " ctBuffer.remaining():" + this.f87999d.remaining(), e10);
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int b10) throws IOException {
        write(new byte[]{(byte) b10});
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] b10) throws IOException {
        write(b10, 0, b10.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] pt, int offset, int length) throws IOException {
        try {
            if (this.f88000e) {
                while (length > this.f87998c.remaining()) {
                    int iRemaining = this.f87998c.remaining();
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(pt, offset, iRemaining);
                    offset += iRemaining;
                    length -= iRemaining;
                    try {
                        this.f87998c.flip();
                        this.f87999d.clear();
                        this.f87996a.c(this.f87998c, byteBufferWrap, false, this.f87999d);
                        this.f87999d.flip();
                        ((FilterOutputStream) this).out.write(this.f87999d.array(), this.f87999d.position(), this.f87999d.remaining());
                        this.f87998c.clear();
                        this.f87998c.limit(this.f87997b);
                    } catch (GeneralSecurityException e10) {
                        throw new IOException(e10);
                    }
                }
                this.f87998c.put(pt, offset, length);
            } else {
                throw new IOException("Trying to write to closed stream");
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
package com.google.crypto.tink.subtle;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: StreamingAeadDecryptingStream.java */
/* JADX INFO: loaded from: classes5.dex */
class q0 extends FilterInputStream implements AutoCloseable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f87969m = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f87970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteBuffer f87971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f87972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f87973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f87974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f87975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f87976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f87977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f87978i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final n0 f87979j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f87980k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f87981l;

    public q0(b0 streamAead, InputStream ciphertextStream, byte[] associatedData) throws GeneralSecurityException, IOException {
        super(ciphertextStream);
        this.f87979j = streamAead.k();
        this.f87972c = streamAead.i();
        this.f87977h = Arrays.copyOf(associatedData, associatedData.length);
        int iH = streamAead.h();
        this.f87980k = iH;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iH + 1);
        this.f87970a = byteBufferAllocate;
        byteBufferAllocate.limit(0);
        this.f87981l = iH - streamAead.f();
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(streamAead.j() + 16);
        this.f87971b = byteBufferAllocate2;
        byteBufferAllocate2.limit(0);
        this.f87973d = false;
        this.f87974e = false;
        this.f87975f = false;
        this.f87978i = 0;
        this.f87976g = false;
    }

    private void a() throws IOException {
        byte b10;
        while (!this.f87974e && this.f87970a.remaining() > 0) {
            int i10 = ((FilterInputStream) this).in.read(this.f87970a.array(), this.f87970a.position(), this.f87970a.remaining());
            if (i10 > 0) {
                ByteBuffer byteBuffer = this.f87970a;
                byteBuffer.position(byteBuffer.position() + i10);
            } else if (i10 == -1) {
                this.f87974e = true;
            } else if (i10 == 0) {
                throw new IOException("Could not read bytes from the ciphertext stream");
            }
        }
        if (this.f87974e) {
            b10 = 0;
        } else {
            ByteBuffer byteBuffer2 = this.f87970a;
            b10 = byteBuffer2.get(byteBuffer2.position() - 1);
            ByteBuffer byteBuffer3 = this.f87970a;
            byteBuffer3.position(byteBuffer3.position() - 1);
        }
        this.f87970a.flip();
        this.f87971b.clear();
        try {
            this.f87979j.b(this.f87970a, this.f87978i, this.f87974e, this.f87971b);
            this.f87978i++;
            this.f87971b.flip();
            this.f87970a.clear();
            if (this.f87974e) {
                return;
            }
            this.f87970a.clear();
            this.f87970a.limit(this.f87980k + 1);
            this.f87970a.put(b10);
        } catch (GeneralSecurityException e10) {
            c();
            throw new IOException(e10.getMessage() + "\n" + toString() + "\nsegmentNr:" + this.f87978i + " endOfCiphertext:" + this.f87974e, e10);
        }
    }

    private void b() throws IOException {
        if (this.f87973d) {
            c();
            throw new IOException("Decryption failed.");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.f87972c);
        while (byteBufferAllocate.remaining() > 0) {
            int i10 = ((FilterInputStream) this).in.read(byteBufferAllocate.array(), byteBufferAllocate.position(), byteBufferAllocate.remaining());
            if (i10 == -1) {
                c();
                throw new IOException("Ciphertext is too short");
            }
            if (i10 == 0) {
                throw new IOException("Could not read bytes from the ciphertext stream");
            }
            byteBufferAllocate.position(byteBufferAllocate.position() + i10);
        }
        byteBufferAllocate.flip();
        try {
            this.f87979j.a(byteBufferAllocate, this.f87977h);
            this.f87973d = true;
        } catch (GeneralSecurityException e10) {
            throw new IOException(e10);
        }
    }

    private void c() {
        this.f87976g = true;
        this.f87971b.limit(0);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() {
        return this.f87971b.remaining();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int readlimit) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        int i10 = read(bArr, 0, 1);
        if (i10 == 1) {
            return bArr[0] & 255;
        }
        if (i10 == -1) {
            return i10;
        }
        throw new IOException("Reading failed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long n10) throws IOException {
        int i10;
        long j10 = this.f87980k;
        if (n10 <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j10, n10);
        byte[] bArr = new byte[iMin];
        long j11 = n10;
        while (j11 > 0 && (i10 = read(bArr, 0, (int) Math.min(iMin, j11))) > 0) {
            j11 -= (long) i10;
        }
        return n10 - j11;
    }

    public synchronized String toString() {
        return "StreamingAeadDecryptingStream\nsegmentNr:" + this.f87978i + "\nciphertextSegmentSize:" + this.f87980k + "\nheaderRead:" + this.f87973d + "\nendOfCiphertext:" + this.f87974e + "\nendOfPlaintext:" + this.f87975f + "\ndecryptionErrorOccured:" + this.f87976g + "\nciphertextSgement position:" + this.f87970a.position() + " limit:" + this.f87970a.limit() + "\nplaintextSegment position:" + this.f87971b.position() + " limit:" + this.f87971b.limit();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] dst) throws IOException {
        return read(dst, 0, dst.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] dst, int offset, int length) throws IOException {
        try {
            if (!this.f87976g) {
                if (!this.f87973d) {
                    b();
                    this.f87970a.clear();
                    this.f87970a.limit(this.f87981l + 1);
                }
                if (this.f87975f) {
                    return -1;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    if (this.f87971b.remaining() == 0) {
                        if (this.f87974e) {
                            this.f87975f = true;
                            break;
                        }
                        a();
                    }
                    int iMin = Math.min(this.f87971b.remaining(), length - i10);
                    this.f87971b.get(dst, i10 + offset, iMin);
                    i10 += iMin;
                }
                if (i10 == 0 && this.f87975f) {
                    return -1;
                }
                return i10;
            }
            throw new IOException("Decryption failed.");
        } catch (Throwable th) {
            throw th;
        }
    }
}
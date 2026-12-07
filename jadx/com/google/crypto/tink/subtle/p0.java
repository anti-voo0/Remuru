package com.google.crypto.tink.subtle;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: StreamingAeadDecryptingChannel.java */
/* JADX INFO: loaded from: classes5.dex */
class p0 implements ReadableByteChannel, AutoCloseable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f87935n = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ReadableByteChannel f87936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f87937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer f87938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f87939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f87940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f87941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f87942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f87943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final byte[] f87944i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f87945j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n0 f87946k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f87947l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f87948m;

    public p0(b0 streamAead, ReadableByteChannel ciphertextChannel, byte[] associatedData) throws GeneralSecurityException, IOException {
        this.f87946k = streamAead.k();
        this.f87936a = ciphertextChannel;
        this.f87939d = ByteBuffer.allocate(streamAead.i());
        this.f87944i = Arrays.copyOf(associatedData, associatedData.length);
        int iH = streamAead.h();
        this.f87947l = iH;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iH + 1);
        this.f87937b = byteBufferAllocate;
        byteBufferAllocate.limit(0);
        this.f87948m = iH - streamAead.f();
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(streamAead.j() + 16);
        this.f87938c = byteBufferAllocate2;
        byteBufferAllocate2.limit(0);
        this.f87940e = false;
        this.f87941f = false;
        this.f87942g = false;
        this.f87945j = 0;
        this.f87943h = true;
    }

    private void a(ByteBuffer buffer) throws IOException {
        int i10;
        do {
            i10 = this.f87936a.read(buffer);
            if (i10 <= 0) {
                break;
            }
        } while (buffer.remaining() > 0);
        if (i10 == -1) {
            this.f87941f = true;
        }
    }

    private void b() {
        this.f87943h = false;
        this.f87938c.limit(0);
    }

    private boolean c() throws IOException {
        if (!this.f87941f) {
            a(this.f87937b);
        }
        byte b10 = 0;
        if (this.f87937b.remaining() > 0 && !this.f87941f) {
            return false;
        }
        if (!this.f87941f) {
            ByteBuffer byteBuffer = this.f87937b;
            b10 = byteBuffer.get(byteBuffer.position() - 1);
            ByteBuffer byteBuffer2 = this.f87937b;
            byteBuffer2.position(byteBuffer2.position() - 1);
        }
        this.f87937b.flip();
        this.f87938c.clear();
        try {
            this.f87946k.b(this.f87937b, this.f87945j, this.f87941f, this.f87938c);
            this.f87945j++;
            this.f87938c.flip();
            this.f87937b.clear();
            if (!this.f87941f) {
                this.f87937b.clear();
                this.f87937b.limit(this.f87947l + 1);
                this.f87937b.put(b10);
            }
            return true;
        } catch (GeneralSecurityException e10) {
            b();
            throw new IOException(e10.getMessage() + "\n" + toString() + "\nsegmentNr:" + this.f87945j + " endOfCiphertext:" + this.f87941f, e10);
        }
    }

    private boolean d() throws IOException {
        if (this.f87941f) {
            throw new IOException("Ciphertext is too short");
        }
        a(this.f87939d);
        if (this.f87939d.remaining() > 0) {
            return false;
        }
        this.f87939d.flip();
        try {
            this.f87946k.a(this.f87939d, this.f87944i);
            this.f87940e = true;
            return true;
        } catch (GeneralSecurityException e10) {
            b();
            throw new IOException(e10);
        }
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f87936a.close();
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        return this.f87936a.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer dst) throws IOException {
        try {
            if (!this.f87943h) {
                throw new IOException("This StreamingAeadDecryptingChannel is in an undefined state");
            }
            if (!this.f87940e) {
                if (!d()) {
                    return 0;
                }
                this.f87937b.clear();
                this.f87937b.limit(this.f87948m + 1);
            }
            if (this.f87942g) {
                return -1;
            }
            int iPosition = dst.position();
            while (true) {
                if (dst.remaining() <= 0) {
                    break;
                }
                if (this.f87938c.remaining() == 0) {
                    if (!this.f87941f) {
                        if (!c()) {
                            break;
                        }
                    } else {
                        this.f87942g = true;
                        break;
                    }
                }
                if (this.f87938c.remaining() <= dst.remaining()) {
                    dst.put(this.f87938c);
                } else {
                    int iRemaining = dst.remaining();
                    ByteBuffer byteBufferDuplicate = this.f87938c.duplicate();
                    byteBufferDuplicate.limit(byteBufferDuplicate.position() + iRemaining);
                    dst.put(byteBufferDuplicate);
                    ByteBuffer byteBuffer = this.f87938c;
                    byteBuffer.position(byteBuffer.position() + iRemaining);
                }
            }
            int iPosition2 = dst.position() - iPosition;
            if (iPosition2 == 0 && this.f87942g) {
                return -1;
            }
            return iPosition2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized String toString() {
        return "StreamingAeadDecryptingChannel\nsegmentNr:" + this.f87945j + "\nciphertextSegmentSize:" + this.f87947l + "\nheaderRead:" + this.f87940e + "\nendOfCiphertext:" + this.f87941f + "\nendOfPlaintext:" + this.f87942g + "\ndefinedState:" + this.f87943h + "\nHeader position:" + this.f87939d.position() + " limit:" + this.f87939d.position() + "\nciphertextSgement position:" + this.f87937b.position() + " limit:" + this.f87937b.limit() + "\nplaintextSegment position:" + this.f87938c.position() + " limit:" + this.f87938c.limit();
    }
}
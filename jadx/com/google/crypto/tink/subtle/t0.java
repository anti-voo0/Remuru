package com.google.crypto.tink.subtle;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.NonWritableChannelException;
import java.nio.channels.SeekableByteChannel;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: StreamingAeadSeekableDecryptingChannel.java */
/* JADX INFO: loaded from: classes5.dex */
class t0 implements SeekableByteChannel, AutoCloseable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f88005t = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SeekableByteChannel f88006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteBuffer f88007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ByteBuffer f88008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ByteBuffer f88009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f88010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f88011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f88012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f88013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final n0 f88014i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f88015j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f88016k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f88017l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f88018m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f88019n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f88020o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f88021p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f88022q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f88023r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f88024s;

    public t0(b0 streamAead, SeekableByteChannel ciphertext, byte[] associatedData) throws GeneralSecurityException, IOException {
        this.f88014i = streamAead.k();
        this.f88006a = ciphertext;
        this.f88009d = ByteBuffer.allocate(streamAead.i());
        int iH = streamAead.h();
        this.f88022q = iH;
        this.f88007b = ByteBuffer.allocate(iH);
        int iJ = streamAead.j();
        this.f88021p = iJ;
        this.f88008c = ByteBuffer.allocate(iJ + 16);
        this.f88015j = 0L;
        this.f88017l = false;
        this.f88019n = -1;
        this.f88018m = false;
        long size = ciphertext.size();
        this.f88010e = size;
        this.f88013h = Arrays.copyOf(associatedData, associatedData.length);
        this.f88020o = ciphertext.isOpen();
        long j10 = iH;
        int i10 = (int) (size / j10);
        int i11 = (int) (size % j10);
        int iG = streamAead.g();
        if (i11 > 0) {
            this.f88011f = i10 + 1;
            if (i11 < iG) {
                throw new IOException("Invalid ciphertext size");
            }
            this.f88012g = i11;
        } else {
            this.f88011f = i10;
            this.f88012g = iH;
        }
        int iF = streamAead.f();
        this.f88023r = iF;
        int i12 = iF - streamAead.i();
        this.f88024s = i12;
        if (i12 < 0) {
            throw new IOException("Invalid ciphertext offset or header length");
        }
        long j11 = (((long) this.f88011f) * ((long) iG)) + ((long) iF);
        if (j11 > size) {
            throw new IOException("Ciphertext is too short");
        }
        this.f88016k = size - j11;
    }

    private int a(long plaintextPosition) {
        return (int) ((plaintextPosition + ((long) this.f88023r)) / ((long) this.f88021p));
    }

    private boolean b() {
        return this.f88015j == this.f88016k && this.f88018m && this.f88019n == this.f88011f - 1 && this.f88008c.remaining() == 0;
    }

    private boolean d(int segmentNr) throws IOException {
        int i10;
        if (segmentNr < 0 || segmentNr >= (i10 = this.f88011f)) {
            throw new IOException("Invalid position");
        }
        boolean z10 = segmentNr == i10 - 1;
        if (segmentNr != this.f88019n) {
            int i11 = this.f88022q;
            long j10 = ((long) segmentNr) * ((long) i11);
            if (z10) {
                i11 = this.f88012g;
            }
            if (segmentNr == 0) {
                int i12 = this.f88023r;
                i11 -= i12;
                j10 = i12;
            }
            this.f88006a.position(j10);
            this.f88007b.clear();
            this.f88007b.limit(i11);
            this.f88019n = segmentNr;
            this.f88018m = false;
        } else if (this.f88018m) {
            return true;
        }
        if (this.f88007b.remaining() > 0) {
            this.f88006a.read(this.f88007b);
        }
        if (this.f88007b.remaining() > 0) {
            return false;
        }
        this.f88007b.flip();
        this.f88008c.clear();
        try {
            this.f88014i.b(this.f88007b, segmentNr, z10, this.f88008c);
            this.f88008c.flip();
            this.f88018m = true;
            return true;
        } catch (GeneralSecurityException e10) {
            this.f88019n = -1;
            throw new IOException("Failed to decrypt", e10);
        }
    }

    private boolean e() throws IOException {
        this.f88006a.position(this.f88009d.position() + this.f88024s);
        this.f88006a.read(this.f88009d);
        if (this.f88009d.remaining() > 0) {
            return false;
        }
        this.f88009d.flip();
        try {
            this.f88014i.a(this.f88009d, this.f88013h);
            this.f88017l = true;
            return true;
        } catch (GeneralSecurityException e10) {
            throw new IOException(e10);
        }
    }

    public synchronized int c(ByteBuffer dst, long start) throws IOException {
        long jPosition = position();
        try {
            position(start);
        } finally {
            position(jPosition);
        }
        return read(dst);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f88006a.close();
        this.f88020o = false;
    }

    public synchronized long f() throws IOException {
        if (!d(this.f88011f - 1)) {
            throw new IOException("could not verify the size");
        }
        return this.f88016k;
    }

    @Override // java.nio.channels.Channel
    public synchronized boolean isOpen() {
        return this.f88020o;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public synchronized long position() {
        return this.f88015j;
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer dst) throws IOException {
        if (!this.f88020o) {
            throw new ClosedChannelException();
        }
        if (!this.f88017l && !e()) {
            return 0;
        }
        int iPosition = dst.position();
        while (dst.remaining() > 0) {
            long j10 = this.f88015j;
            if (j10 < this.f88016k) {
                int iA = a(j10);
                int i10 = (int) (iA == 0 ? this.f88015j : (this.f88015j + ((long) this.f88023r)) % ((long) this.f88021p));
                if (!d(iA)) {
                    break;
                }
                this.f88008c.position(i10);
                if (this.f88008c.remaining() <= dst.remaining()) {
                    this.f88015j += (long) this.f88008c.remaining();
                    dst.put(this.f88008c);
                } else {
                    int iRemaining = dst.remaining();
                    ByteBuffer byteBufferDuplicate = this.f88008c.duplicate();
                    byteBufferDuplicate.limit(byteBufferDuplicate.position() + iRemaining);
                    dst.put(byteBufferDuplicate);
                    this.f88015j += (long) iRemaining;
                    ByteBuffer byteBuffer = this.f88008c;
                    byteBuffer.position(byteBuffer.position() + iRemaining);
                }
            } else {
                break;
            }
        }
        int iPosition2 = dst.position() - iPosition;
        if (iPosition2 == 0 && b()) {
            return -1;
        }
        return iPosition2;
    }

    @Override // java.nio.channels.SeekableByteChannel
    public long size() {
        return this.f88016k;
    }

    public synchronized String toString() {
        StringBuilder sb2;
        String str;
        sb2 = new StringBuilder("StreamingAeadSeekableDecryptingChannel\nciphertextChannel");
        try {
            str = "position:" + this.f88006a.position();
        } catch (IOException unused) {
            str = "position: n/a";
        }
        sb2.append(str);
        sb2.append("\nciphertextChannelSize:");
        sb2.append(this.f88010e);
        sb2.append("\nplaintextSize:");
        sb2.append(this.f88016k);
        sb2.append("\nciphertextSegmentSize:");
        sb2.append(this.f88022q);
        sb2.append("\nnumberOfSegments:");
        sb2.append(this.f88011f);
        sb2.append("\nheaderRead:");
        sb2.append(this.f88017l);
        sb2.append("\nplaintextPosition:");
        sb2.append(this.f88015j);
        sb2.append("\nHeader position:");
        sb2.append(this.f88009d.position());
        sb2.append(" limit:");
        sb2.append(this.f88009d.position());
        sb2.append("\ncurrentSegmentNr:");
        sb2.append(this.f88019n);
        sb2.append("\nciphertextSgement position:");
        sb2.append(this.f88007b.position());
        sb2.append(" limit:");
        sb2.append(this.f88007b.limit());
        sb2.append("\nisCurrentSegmentDecrypted:");
        sb2.append(this.f88018m);
        sb2.append("\nplaintextSegment position:");
        sb2.append(this.f88008c.position());
        sb2.append(" limit:");
        sb2.append(this.f88008c.limit());
        return sb2.toString();
    }

    @Override // java.nio.channels.SeekableByteChannel
    public SeekableByteChannel truncate(long size) throws NonWritableChannelException {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public int write(ByteBuffer src) throws NonWritableChannelException {
        throw new NonWritableChannelException();
    }

    @Override // java.nio.channels.SeekableByteChannel
    @y5.a
    public synchronized SeekableByteChannel position(long newPosition) {
        this.f88015j = newPosition;
        return this;
    }
}
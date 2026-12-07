package org.apache.commons.io.input;

import androidx.collection.n3;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: NullInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class l extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f116171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f116172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f116173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f116174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f116175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f116176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f116177g;

    public l(long j10) {
        this(j10, true, false);
    }

    private int a() throws EOFException {
        this.f116175e = true;
        if (this.f116176f) {
            throw new EOFException();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int available() {
        long j10 = this.f116171a - this.f116172b;
        if (j10 <= 0) {
            return 0;
        }
        if (j10 > n3.f6103c) {
            return Integer.MAX_VALUE;
        }
        return (int) j10;
    }

    public long b() {
        return this.f116172b;
    }

    public long c() {
        return this.f116171a;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f116175e = false;
        this.f116172b = 0L;
        this.f116173c = -1L;
    }

    protected int d() {
        return 0;
    }

    protected void e(byte[] bArr, int i10, int i11) {
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i10) {
        if (!this.f116177g) {
            throw new UnsupportedOperationException("Mark not supported");
        }
        this.f116173c = this.f116172b;
        this.f116174d = i10;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f116177g;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.f116175e) {
            throw new IOException("Read after end of file");
        }
        long j10 = this.f116172b;
        if (j10 == this.f116171a) {
            a();
            return -1;
        }
        this.f116172b = j10 + 1;
        return 0;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        if (!this.f116177g) {
            throw new UnsupportedOperationException("Mark not supported");
        }
        long j10 = this.f116173c;
        if (j10 < 0) {
            throw new IOException("No position has been marked");
        }
        if (this.f116172b > this.f116174d + j10) {
            throw new IOException("Marked position [" + this.f116173c + "] is no longer valid - passed the read limit [" + this.f116174d + "]");
        }
        this.f116172b = j10;
        this.f116175e = false;
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        if (this.f116175e) {
            throw new IOException("Skip after end of file");
        }
        long j11 = this.f116172b;
        long j12 = this.f116171a;
        if (j11 == j12) {
            a();
            return -1;
        }
        long j13 = j11 + j10;
        this.f116172b = j13;
        if (j13 <= j12) {
            return j10;
        }
        long j14 = j10 - (j13 - j12);
        this.f116172b = j12;
        return j14;
    }

    public l(long j10, boolean z10, boolean z11) {
        this.f116173c = -1L;
        this.f116171a = j10;
        this.f116177g = z10;
        this.f116176f = z11;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        if (!this.f116175e) {
            long j10 = this.f116172b;
            long j11 = this.f116171a;
            if (j10 == j11) {
                a();
                return -1;
            }
            long j12 = j10 + ((long) i11);
            this.f116172b = j12;
            if (j12 <= j11) {
                return i11;
            }
            int i12 = i11 - ((int) (j12 - j11));
            this.f116172b = j11;
            return i12;
        }
        throw new IOException("Read after end of file");
    }
}
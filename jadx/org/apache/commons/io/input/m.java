package org.apache.commons.io.input;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: compiled from: NullReader.java */
/* JADX INFO: loaded from: classes7.dex */
public class m extends Reader implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f116178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f116179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f116180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f116181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f116182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f116183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f116184g;

    public m(long j10) {
        this(j10, true, false);
    }

    private int a() throws EOFException {
        this.f116182e = true;
        if (this.f116183f) {
            throw new EOFException();
        }
        return -1;
    }

    public long b() {
        return this.f116179b;
    }

    public long c() {
        return this.f116178a;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f116182e = false;
        this.f116179b = 0L;
        this.f116180c = -1L;
    }

    protected int d() {
        return 0;
    }

    protected void e(char[] cArr, int i10, int i11) {
    }

    @Override // java.io.Reader
    public synchronized void mark(int i10) {
        if (!this.f116184g) {
            throw new UnsupportedOperationException("Mark not supported");
        }
        this.f116180c = this.f116179b;
        this.f116181d = i10;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return this.f116184g;
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        if (this.f116182e) {
            throw new IOException("Read after end of file");
        }
        long j10 = this.f116179b;
        if (j10 == this.f116178a) {
            a();
            return -1;
        }
        this.f116179b = j10 + 1;
        return 0;
    }

    @Override // java.io.Reader
    public synchronized void reset() throws IOException {
        if (!this.f116184g) {
            throw new UnsupportedOperationException("Mark not supported");
        }
        long j10 = this.f116180c;
        if (j10 < 0) {
            throw new IOException("No position has been marked");
        }
        if (this.f116179b > this.f116181d + j10) {
            throw new IOException("Marked position [" + this.f116180c + "] is no longer valid - passed the read limit [" + this.f116181d + "]");
        }
        this.f116179b = j10;
        this.f116182e = false;
    }

    @Override // java.io.Reader
    public long skip(long j10) throws IOException {
        if (this.f116182e) {
            throw new IOException("Skip after end of file");
        }
        long j11 = this.f116179b;
        long j12 = this.f116178a;
        if (j11 == j12) {
            a();
            return -1;
        }
        long j13 = j11 + j10;
        this.f116179b = j13;
        if (j13 <= j12) {
            return j10;
        }
        long j14 = j10 - (j13 - j12);
        this.f116179b = j12;
        return j14;
    }

    public m(long j10, boolean z10, boolean z11) {
        this.f116180c = -1L;
        this.f116178a = j10;
        this.f116184g = z10;
        this.f116183f = z11;
    }

    @Override // java.io.Reader
    public int read(char[] cArr) throws IOException {
        return read(cArr, 0, cArr.length);
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) throws IOException {
        if (!this.f116182e) {
            long j10 = this.f116179b;
            long j11 = this.f116178a;
            if (j10 == j11) {
                a();
                return -1;
            }
            long j12 = j10 + ((long) i11);
            this.f116179b = j12;
            if (j12 <= j11) {
                return i11;
            }
            int i12 = i11 - ((int) (j12 - j11));
            this.f116179b = j11;
            return i12;
        }
        throw new IOException("Read after end of file");
    }
}
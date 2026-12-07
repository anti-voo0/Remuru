package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: BoundedInputStream.java */
/* JADX INFO: loaded from: classes7.dex */
public class c extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f116154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f116155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f116156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f116157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f116158e;

    public c(InputStream inputStream, long j10) {
        this.f116156c = 0L;
        this.f116157d = -1L;
        this.f116158e = true;
        this.f116155b = j10;
        this.f116154a = inputStream;
    }

    public boolean a() {
        return this.f116158e;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        long j10 = this.f116155b;
        if (j10 < 0 || this.f116156c < j10) {
            return this.f116154a.available();
        }
        return 0;
    }

    public void b(boolean z10) {
        this.f116158e = z10;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f116158e) {
            this.f116154a.close();
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i10) {
        this.f116154a.mark(i10);
        this.f116157d = this.f116156c;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.f116154a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        long j10 = this.f116155b;
        if (j10 >= 0 && this.f116156c >= j10) {
            return -1;
        }
        int i10 = this.f116154a.read();
        this.f116156c++;
        return i10;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        this.f116154a.reset();
        this.f116156c = this.f116157d;
    }

    @Override // java.io.InputStream
    public long skip(long j10) throws IOException {
        long j11 = this.f116155b;
        if (j11 >= 0) {
            j10 = Math.min(j10, j11 - this.f116156c);
        }
        long jSkip = this.f116154a.skip(j10);
        this.f116156c += jSkip;
        return jSkip;
    }

    public String toString() {
        return this.f116154a.toString();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        long j10 = this.f116155b;
        if (j10 >= 0 && this.f116156c >= j10) {
            return -1;
        }
        int i12 = this.f116154a.read(bArr, i10, (int) (j10 >= 0 ? Math.min(i11, j10 - this.f116156c) : i11));
        if (i12 == -1) {
            return -1;
        }
        this.f116156c += (long) i12;
        return i12;
    }

    public c(InputStream inputStream) {
        this(inputStream, -1L);
    }
}
package com.google.common.io;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: CountingInputStream.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
public final class p extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f84263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f84264b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(InputStream in) {
        super(in);
        in.getClass();
        this.f84264b = -1L;
    }

    public long a() {
        return this.f84263a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int readlimit) {
        ((FilterInputStream) this).in.mark(readlimit);
        this.f84264b = this.f84263a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i10 = ((FilterInputStream) this).in.read();
        if (i10 != -1) {
            this.f84263a++;
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (!((FilterInputStream) this).in.markSupported()) {
            throw new IOException("Mark not supported");
        }
        if (this.f84264b == -1) {
            throw new IOException("Mark not set");
        }
        ((FilterInputStream) this).in.reset();
        this.f84263a = this.f84264b;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long n10) throws IOException {
        long jSkip = ((FilterInputStream) this).in.skip(n10);
        this.f84263a += jSkip;
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] b10, int off, int len) throws IOException {
        int i10 = ((FilterInputStream) this).in.read(b10, off, len);
        if (i10 != -1) {
            this.f84263a += (long) i10;
        }
        return i10;
    }
}
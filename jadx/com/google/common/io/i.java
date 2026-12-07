package com.google.common.io;

import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.Objects;

/* JADX INFO: compiled from: CharSequenceReader.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
final class i extends Reader implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @tb.a
    private CharSequence f84235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f84236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f84237c;

    public i(CharSequence seq) {
        seq.getClass();
        this.f84235a = seq;
    }

    private void a() throws IOException {
        if (this.f84235a == null) {
            throw new IOException("reader closed");
        }
    }

    private boolean b() {
        return c() > 0;
    }

    private int c() {
        Objects.requireNonNull(this.f84235a);
        return this.f84235a.length() - this.f84236b;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.f84235a = null;
    }

    @Override // java.io.Reader
    public synchronized void mark(int readAheadLimit) throws IOException {
        com.google.common.base.j0.k(readAheadLimit >= 0, "readAheadLimit (%s) may not be negative", readAheadLimit);
        a();
        this.f84237c = this.f84236b;
    }

    @Override // java.io.Reader
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader
    public synchronized int read() throws IOException {
        int iCharAt;
        a();
        Objects.requireNonNull(this.f84235a);
        if (b()) {
            CharSequence charSequence = this.f84235a;
            int i10 = this.f84236b;
            this.f84236b = i10 + 1;
            iCharAt = charSequence.charAt(i10);
        } else {
            iCharAt = -1;
        }
        return iCharAt;
    }

    @Override // java.io.Reader
    public synchronized boolean ready() throws IOException {
        a();
        return true;
    }

    @Override // java.io.Reader
    public synchronized void reset() throws IOException {
        a();
        this.f84236b = this.f84237c;
    }

    @Override // java.io.Reader
    public synchronized long skip(long n10) throws IOException {
        int iMin;
        com.google.common.base.j0.p(n10 >= 0, "n (%s) may not be negative", n10);
        a();
        iMin = (int) Math.min(c(), n10);
        this.f84236b += iMin;
        return iMin;
    }

    @Override // java.io.Reader
    public synchronized int read(char[] cbuf, int off, int len) throws IOException {
        com.google.common.base.j0.f0(off, off + len, cbuf.length);
        a();
        Objects.requireNonNull(this.f84235a);
        if (!b()) {
            return -1;
        }
        int iMin = Math.min(len, c());
        for (int i10 = 0; i10 < iMin; i10++) {
            CharSequence charSequence = this.f84235a;
            int i11 = this.f84236b;
            this.f84236b = i11 + 1;
            cbuf[off + i10] = charSequence.charAt(i11);
        }
        return iMin;
    }

    @Override // java.io.Reader, java.lang.Readable
    public synchronized int read(CharBuffer target) throws IOException {
        target.getClass();
        a();
        Objects.requireNonNull(this.f84235a);
        if (!b()) {
            return -1;
        }
        int iMin = Math.min(target.remaining(), c());
        for (int i10 = 0; i10 < iMin; i10++) {
            CharSequence charSequence = this.f84235a;
            int i11 = this.f84236b;
            this.f84236b = i11 + 1;
            target.put(charSequence.charAt(i11));
        }
        return iMin;
    }
}
package com.google.common.io;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

/* JADX INFO: compiled from: MultiInputStream.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
final class d0 extends InputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<? extends f> f84200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.a
    private InputStream f84201b;

    public d0(Iterator<? extends f> it) throws IOException {
        it.getClass();
        this.f84200a = it;
        a();
    }

    private void a() throws IOException {
        close();
        if (this.f84200a.hasNext()) {
            this.f84201b = this.f84200a.next().m();
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        InputStream inputStream = this.f84201b;
        if (inputStream == null) {
            return 0;
        }
        return inputStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f84201b;
        if (inputStream != null) {
            try {
                inputStream.close();
            } finally {
                this.f84201b = null;
            }
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        while (true) {
            InputStream inputStream = this.f84201b;
            if (inputStream == null) {
                return -1;
            }
            int i10 = inputStream.read();
            if (i10 != -1) {
                return i10;
            }
            a();
        }
    }

    @Override // java.io.InputStream
    public long skip(long n10) throws IOException {
        InputStream inputStream = this.f84201b;
        if (inputStream == null || n10 <= 0) {
            return 0L;
        }
        long jSkip = inputStream.skip(n10);
        if (jSkip != 0) {
            return jSkip;
        }
        if (read() == -1) {
            return 0L;
        }
        return this.f84201b.skip(n10 - 1) + 1;
    }

    @Override // java.io.InputStream
    public int read(byte[] b10, int off, int len) throws IOException {
        b10.getClass();
        while (true) {
            InputStream inputStream = this.f84201b;
            if (inputStream == null) {
                return -1;
            }
            int i10 = inputStream.read(b10, off, len);
            if (i10 != -1) {
                return i10;
            }
            a();
        }
    }
}
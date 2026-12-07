package com.google.common.io;

import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;

/* JADX INFO: compiled from: MultiReader.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@r
class e0 extends Reader implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends k> f84204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.a
    private Reader f84205b;

    e0(Iterator<? extends k> readers) throws IOException {
        this.f84204a = readers;
        a();
    }

    private void a() throws IOException {
        close();
        if (this.f84204a.hasNext()) {
            this.f84205b = this.f84204a.next().m();
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Reader reader = this.f84205b;
        if (reader != null) {
            try {
                reader.close();
            } finally {
                this.f84205b = null;
            }
        }
    }

    @Override // java.io.Reader
    public int read(char[] cbuf, int off, int len) throws IOException {
        cbuf.getClass();
        Reader reader = this.f84205b;
        if (reader == null) {
            return -1;
        }
        int i10 = reader.read(cbuf, off, len);
        if (i10 != -1) {
            return i10;
        }
        a();
        return read(cbuf, off, len);
    }

    @Override // java.io.Reader
    public boolean ready() throws IOException {
        Reader reader = this.f84205b;
        return reader != null && reader.ready();
    }

    @Override // java.io.Reader
    public long skip(long n10) throws IOException {
        com.google.common.base.j0.e(n10 >= 0, "n is negative");
        if (n10 > 0) {
            while (true) {
                Reader reader = this.f84205b;
                if (reader == null) {
                    break;
                }
                long jSkip = reader.skip(n10);
                if (jSkip > 0) {
                    return jSkip;
                }
                a();
            }
        }
        return 0L;
    }
}
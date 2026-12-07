package com.bumptech.glide.load.data;

import androidx.annotation.m1;
import androidx.annotation.o0;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: BufferedOutputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends OutputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final OutputStream f75019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f75020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.engine.bitmap_recycle.b f75021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f75022d;

    public c(@o0 OutputStream outputStream, @o0 com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() throws IOException {
        int i10 = this.f75022d;
        if (i10 > 0) {
            this.f75019a.write(this.f75020b, 0, i10);
            this.f75022d = 0;
        }
    }

    private void b() throws IOException {
        if (this.f75022d == this.f75020b.length) {
            a();
        }
    }

    private void release() {
        byte[] bArr = this.f75020b;
        if (bArr != null) {
            this.f75021c.put(bArr);
            this.f75020b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f75019a.close();
            release();
        } catch (Throwable th) {
            this.f75019a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f75019a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f75020b;
        int i11 = this.f75022d;
        this.f75022d = i11 + 1;
        bArr[i11] = (byte) i10;
        b();
    }

    @m1
    c(@o0 OutputStream outputStream, com.bumptech.glide.load.engine.bitmap_recycle.b bVar, int i10) {
        this.f75019a = outputStream;
        this.f75021c = bVar;
        this.f75020b = (byte[]) bVar.d(i10, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@o0 byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@o0 byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f75022d;
            if (i15 == 0 && i13 >= this.f75020b.length) {
                this.f75019a.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f75020b.length - i15);
            System.arraycopy(bArr, i14, this.f75020b, this.f75022d, iMin);
            this.f75022d += iMin;
            i12 += iMin;
            b();
        } while (i12 < i11);
    }
}
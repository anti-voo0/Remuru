package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.m1;
import androidx.annotation.o0;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: RecyclableBufferedInputStream.java */
/* JADX INFO: loaded from: classes3.dex */
public class a0 extends FilterInputStream implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile byte[] f75662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f75663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f75664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f75665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f75666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f75667f;

    /* JADX INFO: compiled from: RecyclableBufferedInputStream.java */
    static class a extends IOException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final long f75668a = -4338378848813561757L;

        a(String str) {
            super(str);
        }
    }

    public a0(@o0 InputStream inputStream, @o0 com.bumptech.glide.load.engine.bitmap_recycle.b bVar) {
        this(inputStream, bVar, 65536);
    }

    private int a(InputStream inputStream, byte[] bArr) throws IOException {
        int i10 = this.f75665d;
        if (i10 != -1) {
            int i11 = this.f75666e - i10;
            int i12 = this.f75664c;
            if (i11 < i12) {
                if (i10 == 0 && i12 > bArr.length && this.f75663b == bArr.length) {
                    int length = bArr.length * 2;
                    if (length <= i12) {
                        i12 = length;
                    }
                    byte[] bArr2 = (byte[]) this.f75667f.d(i12, byte[].class);
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    this.f75662a = bArr2;
                    this.f75667f.put(bArr);
                    bArr = bArr2;
                } else if (i10 > 0) {
                    System.arraycopy(bArr, i10, bArr, 0, bArr.length - i10);
                }
                int i13 = this.f75666e - this.f75665d;
                this.f75666e = i13;
                this.f75665d = 0;
                this.f75663b = 0;
                int i14 = inputStream.read(bArr, i13, bArr.length - i13);
                int i15 = this.f75666e;
                if (i14 > 0) {
                    i15 += i14;
                }
                this.f75663b = i15;
                return i14;
            }
        }
        int i16 = inputStream.read(bArr);
        if (i16 > 0) {
            this.f75665d = -1;
            this.f75666e = 0;
            this.f75663b = i16;
        }
        return i16;
    }

    private static IOException c() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        InputStream inputStream;
        inputStream = ((FilterInputStream) this).in;
        if (this.f75662a == null || inputStream == null) {
            c();
            throw null;
        }
        return (this.f75663b - this.f75666e) + inputStream.available();
    }

    public synchronized void b() {
        this.f75664c = this.f75662a.length;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f75662a != null) {
            this.f75667f.put(this.f75662a);
            this.f75662a = null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i10) {
        this.f75664c = Math.max(this.f75664c, i10);
        this.f75665d = this.f75666e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        byte[] bArr = this.f75662a;
        InputStream inputStream = ((FilterInputStream) this).in;
        if (bArr == null || inputStream == null) {
            c();
            throw null;
        }
        if (this.f75666e >= this.f75663b && a(inputStream, bArr) == -1) {
            return -1;
        }
        if (bArr != this.f75662a && (bArr = this.f75662a) == null) {
            c();
            throw null;
        }
        int i10 = this.f75663b;
        int i11 = this.f75666e;
        if (i10 - i11 <= 0) {
            return -1;
        }
        this.f75666e = i11 + 1;
        return bArr[i11] & 255;
    }

    public synchronized void release() {
        if (this.f75662a != null) {
            this.f75667f.put(this.f75662a);
            this.f75662a = null;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        if (this.f75662a == null) {
            throw new IOException("Stream is closed");
        }
        int i10 = this.f75665d;
        if (-1 == i10) {
            throw new a("Mark has been invalidated, pos: " + this.f75666e + " markLimit: " + this.f75664c);
        }
        this.f75666e = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j10) throws IOException {
        if (j10 < 1) {
            return 0L;
        }
        byte[] bArr = this.f75662a;
        if (bArr == null) {
            c();
            throw null;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream == null) {
            c();
            throw null;
        }
        int i10 = this.f75663b;
        int i11 = this.f75666e;
        if (i10 - i11 >= j10) {
            this.f75666e = (int) (((long) i11) + j10);
            return j10;
        }
        long j11 = ((long) i10) - ((long) i11);
        this.f75666e = i10;
        if (this.f75665d == -1 || j10 > this.f75664c) {
            return j11 + inputStream.skip(j10 - j11);
        }
        if (a(inputStream, bArr) == -1) {
            return j11;
        }
        int i12 = this.f75663b;
        int i13 = this.f75666e;
        if (i12 - i13 >= j10 - j11) {
            this.f75666e = (int) ((((long) i13) + j10) - j11);
            return j10;
        }
        long j12 = (j11 + ((long) i12)) - ((long) i13);
        this.f75666e = i12;
        return j12;
    }

    @m1
    a0(@o0 InputStream inputStream, @o0 com.bumptech.glide.load.engine.bitmap_recycle.b bVar, int i10) {
        super(inputStream);
        this.f75665d = -1;
        this.f75667f = bVar;
        this.f75662a = (byte[]) bVar.d(i10, byte[].class);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@o0 byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13;
        byte[] bArr2 = this.f75662a;
        if (bArr2 == null) {
            c();
            throw null;
        }
        if (i11 == 0) {
            return 0;
        }
        InputStream inputStream = ((FilterInputStream) this).in;
        if (inputStream != null) {
            int i14 = this.f75666e;
            int i15 = this.f75663b;
            if (i14 < i15) {
                int i16 = i15 - i14 >= i11 ? i11 : i15 - i14;
                System.arraycopy(bArr2, i14, bArr, i10, i16);
                this.f75666e += i16;
                if (i16 == i11 || inputStream.available() == 0) {
                    return i16;
                }
                i10 += i16;
                i12 = i11 - i16;
            } else {
                i12 = i11;
            }
            while (true) {
                if (this.f75665d == -1 && i12 >= bArr2.length) {
                    i13 = inputStream.read(bArr, i10, i12);
                    if (i13 == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                } else {
                    if (a(inputStream, bArr2) == -1) {
                        return i12 != i11 ? i11 - i12 : -1;
                    }
                    if (bArr2 != this.f75662a && (bArr2 = this.f75662a) == null) {
                        c();
                        throw null;
                    }
                    int i17 = this.f75663b;
                    int i18 = this.f75666e;
                    i13 = i17 - i18 >= i12 ? i12 : i17 - i18;
                    System.arraycopy(bArr2, i18, bArr, i10, i13);
                    this.f75666e += i13;
                }
                i12 -= i13;
                if (i12 == 0) {
                    return i11;
                }
                if (inputStream.available() == 0) {
                    return i11 - i12;
                }
                i10 += i13;
            }
        } else {
            c();
            throw null;
        }
    }
}
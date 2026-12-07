package com.bumptech.glide.disklrucache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: StrictLineReader.java */
/* JADX INFO: loaded from: classes3.dex */
class b implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte f74756f = 13;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte f74757g = 10;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f74758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Charset f74759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f74760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f74761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f74762e;

    /* JADX INFO: compiled from: StrictLineReader.java */
    class a extends ByteArrayOutputStream {
        a(int i10) {
            super(i10);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i10 = ((ByteArrayOutputStream) this).count;
            if (i10 > 0 && ((ByteArrayOutputStream) this).buf[i10 - 1] == 13) {
                i10--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i10, b.this.f74759b.name());
            } catch (UnsupportedEncodingException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public b(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void b() throws IOException {
        InputStream inputStream = this.f74758a;
        byte[] bArr = this.f74760c;
        int i10 = inputStream.read(bArr, 0, bArr.length);
        if (i10 == -1) {
            throw new EOFException();
        }
        this.f74761d = 0;
        this.f74762e = i10;
    }

    public boolean c() {
        return this.f74762e == -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f74758a) {
            try {
                if (this.f74760c != null) {
                    this.f74760c = null;
                    this.f74758a.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String d() throws IOException {
        int i10;
        byte[] bArr;
        int i11;
        synchronized (this.f74758a) {
            try {
                if (this.f74760c == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.f74761d >= this.f74762e) {
                    b();
                }
                for (int i12 = this.f74761d; i12 != this.f74762e; i12++) {
                    byte[] bArr2 = this.f74760c;
                    if (bArr2[i12] == 10) {
                        int i13 = this.f74761d;
                        if (i12 != i13) {
                            i11 = i12 - 1;
                            if (bArr2[i11] != 13) {
                                i11 = i12;
                            }
                        }
                        String str = new String(bArr2, i13, i11 - i13, this.f74759b.name());
                        this.f74761d = i12 + 1;
                        return str;
                    }
                }
                a aVar = new a((this.f74762e - this.f74761d) + 80);
                loop1: while (true) {
                    byte[] bArr3 = this.f74760c;
                    int i14 = this.f74761d;
                    aVar.write(bArr3, i14, this.f74762e - i14);
                    this.f74762e = -1;
                    b();
                    i10 = this.f74761d;
                    while (i10 != this.f74762e) {
                        bArr = this.f74760c;
                        if (bArr[i10] == 10) {
                            break loop1;
                        }
                        i10++;
                    }
                }
                int i15 = this.f74761d;
                if (i10 != i15) {
                    aVar.write(bArr, i15, i10 - i15);
                }
                this.f74761d = i10 + 1;
                return aVar.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public b(InputStream inputStream, int i10, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(c.f74764a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f74758a = inputStream;
        this.f74759b = charset;
        this.f74760c = new byte[i10];
    }
}
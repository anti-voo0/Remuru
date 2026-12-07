package org.jsoup.internal;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: SimpleBufferedInput.java */
/* JADX INFO: loaded from: classes7.dex */
class n extends FilterInputStream implements AutoCloseable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f116852f = 8192;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final q<byte[]> f116853g = new q<>(new m());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f116854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f116855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f116856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f116857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f116858e;

    n(InputStream inputStream) {
        super(inputStream);
        this.f116857d = -1;
        this.f116858e = false;
        if (inputStream == null) {
            this.f116858e = true;
        }
    }

    public static /* synthetic */ byte[] a() {
        return new byte[8192];
    }

    private void c(int i10) throws IOException {
        if (i10 == -1) {
            this.f116858e = true;
            super.close();
        }
    }

    private void d() throws IOException {
        if (this.f116858e) {
            return;
        }
        if (this.f116854a == null) {
            this.f116854a = f116853g.b();
        }
        int i10 = this.f116857d;
        if (i10 < 0) {
            this.f116855b = 0;
        } else {
            int i11 = this.f116855b;
            if (i11 >= 8192) {
                if (i10 > 0) {
                    int i12 = i11 - i10;
                    byte[] bArr = this.f116854a;
                    System.arraycopy(bArr, i10, bArr, 0, i12);
                    this.f116855b = i12;
                    this.f116857d = 0;
                } else {
                    this.f116857d = -1;
                    this.f116855b = 0;
                }
            }
        }
        this.f116856c = this.f116855b;
        InputStream inputStream = ((FilterInputStream) this).in;
        byte[] bArr2 = this.f116854a;
        int i13 = this.f116855b;
        int i14 = inputStream.read(bArr2, i13, bArr2.length - i13);
        if (i14 > 0) {
            this.f116856c = this.f116855b + i14;
            while (this.f116854a.length - this.f116856c > 0 && ((FilterInputStream) this).in.available() >= 1) {
                InputStream inputStream2 = ((FilterInputStream) this).in;
                byte[] bArr3 = this.f116854a;
                int i15 = this.f116856c;
                i14 = inputStream2.read(bArr3, i15, bArr3.length - i15);
                if (i14 <= 0) {
                    break;
                } else {
                    this.f116856c += i14;
                }
            }
        }
        c(i14);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        if (this.f116854a != null) {
            int i10 = this.f116856c;
            int i11 = this.f116855b;
            if (i10 - i11 > 0) {
                return i10 - i11;
            }
        }
        if (this.f116858e) {
            return 0;
        }
        return ((FilterInputStream) this).in.available();
    }

    boolean b() {
        return this.f116858e;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (((FilterInputStream) this).in != null) {
            super.close();
        }
        byte[] bArr = this.f116854a;
        if (bArr == null) {
            return;
        }
        f116853g.d(bArr);
        this.f116854a = null;
    }

    byte[] e() {
        org.jsoup.helper.k.q(this.f116854a);
        return this.f116854a;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i10) {
        if (i10 > 8192) {
            throw new IllegalArgumentException("Read-ahead limit is greater than buffer size");
        }
        this.f116857d = this.f116855b;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (this.f116855b >= this.f116856c) {
            d();
            if (this.f116855b >= this.f116856c) {
                return -1;
            }
        }
        byte[] bArrE = e();
        int i10 = this.f116855b;
        this.f116855b = i10 + 1;
        return bArrE[i10] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        int i10 = this.f116857d;
        if (i10 < 0) {
            throw new IOException("Resetting to invalid mark");
        }
        this.f116855b = i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) throws IOException {
        org.jsoup.helper.k.q(bArr);
        if (i10 < 0 || i11 < 0 || i11 > bArr.length - i10) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f116856c - this.f116855b;
        if (i12 <= 0) {
            if (!this.f116858e && this.f116857d < 0) {
                int i13 = ((FilterInputStream) this).in.read(bArr, i10, i11);
                c(i13);
                return i13;
            }
            d();
            i12 = this.f116856c - this.f116855b;
        }
        int iMin = Math.min(i12, i11);
        if (iMin <= 0) {
            return -1;
        }
        System.arraycopy(e(), this.f116855b, bArr, i10, iMin);
        this.f116855b += iMin;
        return iMin;
    }
}
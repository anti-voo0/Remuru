package com.bumptech.glide.load.data;

import androidx.annotation.o0;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ExifOrientationStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends FilterInputStream {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f75026c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f75027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f75028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f75029f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f75030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f75031b;

    static {
        byte[] bArr = {-1, -31, 0, com.google.common.base.c.F, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, com.google.common.base.c.f81830u, 0, 2, 0, 0, 0, 1, 0};
        f75027d = bArr;
        int length = bArr.length;
        f75028e = length;
        f75029f = length + 2;
    }

    public g(InputStream inputStream, int i10) {
        super(inputStream);
        if (i10 < -1 || i10 > 8) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Cannot add invalid orientation: ", i10));
        }
        this.f75030a = (byte) i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i10;
        int i11 = this.f75031b;
        int i12 = (i11 < 2 || i11 > (i10 = f75029f)) ? super.read() : i11 == i10 ? this.f75030a : f75027d[i11 - 2] & 255;
        if (i12 != -1) {
            this.f75031b++;
        }
        return i12;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j10) throws IOException {
        long jSkip = super.skip(j10);
        if (jSkip > 0) {
            this.f75031b = (int) (((long) this.f75031b) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@o0 byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = this.f75031b;
        int i14 = f75029f;
        if (i13 > i14) {
            i12 = super.read(bArr, i10, i11);
        } else if (i13 == i14) {
            bArr[i10] = this.f75030a;
            i12 = 1;
        } else if (i13 < 2) {
            i12 = super.read(bArr, i10, 2 - i13);
        } else {
            int iMin = Math.min(i14 - i13, i11);
            System.arraycopy(f75027d, this.f75031b - 2, bArr, i10, iMin);
            i12 = iMin;
        }
        if (i12 > 0) {
            this.f75031b += i12;
        }
        return i12;
    }
}
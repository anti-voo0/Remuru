package com.google.zxing.pdf417.encoder;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: BarcodeMatrix.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f91085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f91086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f91087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f91088d;

    a(int i10, int i11) {
        b[] bVarArr = new b[i10];
        this.f91085a = bVarArr;
        int length = bVarArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            this.f91085a[i12] = new b(((i11 + 4) * 17) + 1);
        }
        this.f91088d = i11 * 17;
        this.f91087c = i10;
        this.f91086b = -1;
    }

    b a() {
        return this.f91085a[this.f91086b];
    }

    public byte[][] b() {
        return c(1, 1);
    }

    public byte[][] c(int i10, int i11) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f91087c * i11, this.f91088d * i10);
        int i12 = this.f91087c * i11;
        for (int i13 = 0; i13 < i12; i13++) {
            bArr[(i12 - i13) - 1] = this.f91085a[i13 / i11].b(i10);
        }
        return bArr;
    }

    void d(int i10, int i11, byte b10) {
        this.f91085a[i11].c(i10, b10);
    }

    void e() {
        this.f91086b++;
    }
}
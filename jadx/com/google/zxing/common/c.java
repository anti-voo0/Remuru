package com.google.zxing.common;

/* JADX INFO: compiled from: BitSource.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f90615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f90616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f90617c;

    public c(byte[] bArr) {
        this.f90615a = bArr;
    }

    public int a() {
        return ((this.f90615a.length - this.f90616b) * 8) - this.f90617c;
    }

    public int b() {
        return this.f90617c;
    }

    public int c() {
        return this.f90616b;
    }

    public int d(int i10) {
        if (i10 <= 0 || i10 > 32 || i10 > a()) {
            throw new IllegalArgumentException(String.valueOf(i10));
        }
        int i11 = this.f90617c;
        int i12 = 0;
        if (i11 > 0) {
            int i13 = 8 - i11;
            int iMin = Math.min(i10, i13);
            int i14 = i13 - iMin;
            byte[] bArr = this.f90615a;
            int i15 = this.f90616b;
            int i16 = (((255 >> (8 - iMin)) << i14) & bArr[i15]) >> i14;
            i10 -= iMin;
            int i17 = this.f90617c + iMin;
            this.f90617c = i17;
            if (i17 == 8) {
                this.f90617c = 0;
                this.f90616b = i15 + 1;
            }
            i12 = i16;
        }
        if (i10 > 0) {
            while (i10 >= 8) {
                int i18 = i12 << 8;
                byte[] bArr2 = this.f90615a;
                int i19 = this.f90616b;
                i12 = (bArr2[i19] & 255) | i18;
                this.f90616b = i19 + 1;
                i10 -= 8;
            }
            if (i10 > 0) {
                int i20 = 8 - i10;
                int i21 = ((((255 >> i20) << i20) & this.f90615a[this.f90616b]) >> i20) | (i12 << i10);
                this.f90617c += i10;
                return i21;
            }
        }
        return i12;
    }
}
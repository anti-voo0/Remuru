package com.google.zxing;

import androidx.constraintlayout.core.motion.utils.v;

/* JADX INFO: compiled from: RGBLuminanceSource.java */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f90766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f90767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f90768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f90769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f90770g;

    public l(int i10, int i11, int[] iArr) {
        super(i10, i11);
        this.f90767d = i10;
        this.f90768e = i11;
        this.f90769f = 0;
        this.f90770g = 0;
        int i12 = i10 * i11;
        this.f90766c = new byte[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = iArr[i13];
            this.f90766c[i13] = (byte) (((((i14 >> 16) & 255) + ((i14 >> 7) & v.g.f39488r)) + (i14 & 255)) / 4);
        }
    }

    @Override // com.google.zxing.h
    public h a(int i10, int i11, int i12, int i13) {
        return new l(this.f90766c, this.f90767d, this.f90768e, this.f90769f + i10, this.f90770g + i11, i12, i13);
    }

    @Override // com.google.zxing.h
    public byte[] c() {
        int iE = e();
        int iB = b();
        int i10 = this.f90767d;
        if (iE == i10 && iB == this.f90768e) {
            return this.f90766c;
        }
        int i11 = iE * iB;
        byte[] bArr = new byte[i11];
        int i12 = (this.f90770g * i10) + this.f90769f;
        if (iE == i10) {
            System.arraycopy(this.f90766c, i12, bArr, 0, i11);
            return bArr;
        }
        for (int i13 = 0; i13 < iB; i13++) {
            System.arraycopy(this.f90766c, i12, bArr, i13 * iE, iE);
            i12 += this.f90767d;
        }
        return bArr;
    }

    @Override // com.google.zxing.h
    public byte[] d(int i10, byte[] bArr) {
        if (i10 < 0 || i10 >= b()) {
            throw new IllegalArgumentException("Requested row is outside the image: ".concat(String.valueOf(i10)));
        }
        int iE = e();
        if (bArr == null || bArr.length < iE) {
            bArr = new byte[iE];
        }
        System.arraycopy(this.f90766c, ((i10 + this.f90770g) * this.f90767d) + this.f90769f, bArr, 0, iE);
        return bArr;
    }

    @Override // com.google.zxing.h
    public boolean g() {
        return true;
    }

    private l(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        super(i14, i15);
        if (i14 + i12 <= i10 && i15 + i13 <= i11) {
            this.f90766c = bArr;
            this.f90767d = i10;
            this.f90768e = i11;
            this.f90769f = i12;
            this.f90770g = i13;
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }
}
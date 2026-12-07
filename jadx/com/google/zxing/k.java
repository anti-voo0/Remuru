package com.google.zxing;

/* JADX INFO: compiled from: PlanarYUVLuminanceSource.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f90760h = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f90761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f90762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f90763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f90764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f90765g;

    public k(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, boolean z10) {
        super(i14, i15);
        if (i12 + i14 > i10 || i13 + i15 > i11) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f90761c = bArr;
        this.f90762d = i10;
        this.f90763e = i11;
        this.f90764f = i12;
        this.f90765g = i13;
        if (z10) {
            n(i14, i15);
        }
    }

    private void n(int i10, int i11) {
        byte[] bArr = this.f90761c;
        int i12 = (this.f90765g * this.f90762d) + this.f90764f;
        int i13 = 0;
        while (i13 < i11) {
            int i14 = (i10 / 2) + i12;
            int i15 = (i12 + i10) - 1;
            int i16 = i12;
            while (i16 < i14) {
                byte b10 = bArr[i16];
                bArr[i16] = bArr[i15];
                bArr[i15] = b10;
                i16++;
                i15--;
            }
            i13++;
            i12 += this.f90762d;
        }
    }

    @Override // com.google.zxing.h
    public h a(int i10, int i11, int i12, int i13) {
        return new k(this.f90761c, this.f90762d, this.f90763e, this.f90764f + i10, this.f90765g + i11, i12, i13, false);
    }

    @Override // com.google.zxing.h
    public byte[] c() {
        int iE = e();
        int iB = b();
        int i10 = this.f90762d;
        if (iE == i10 && iB == this.f90763e) {
            return this.f90761c;
        }
        int i11 = iE * iB;
        byte[] bArr = new byte[i11];
        int i12 = (this.f90765g * i10) + this.f90764f;
        if (iE == i10) {
            System.arraycopy(this.f90761c, i12, bArr, 0, i11);
            return bArr;
        }
        for (int i13 = 0; i13 < iB; i13++) {
            System.arraycopy(this.f90761c, i12, bArr, i13 * iE, iE);
            i12 += this.f90762d;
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
        System.arraycopy(this.f90761c, ((i10 + this.f90765g) * this.f90762d) + this.f90764f, bArr, 0, iE);
        return bArr;
    }

    public int k() {
        return b() / 2;
    }

    public int l() {
        return e() / 2;
    }

    public int[] m() {
        int iE = e() / 2;
        int iB = b() / 2;
        int[] iArr = new int[iE * iB];
        byte[] bArr = this.f90761c;
        int i10 = (this.f90765g * this.f90762d) + this.f90764f;
        for (int i11 = 0; i11 < iB; i11++) {
            int i12 = i11 * iE;
            for (int i13 = 0; i13 < iE; i13++) {
                iArr[i12 + i13] = ((bArr[(i13 << 1) + i10] & 255) * 65793) | (-16777216);
            }
            i10 += this.f90762d << 1;
        }
        return iArr;
    }
}
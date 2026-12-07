package com.google.zxing;

/* JADX INFO: compiled from: InvertedLuminanceSource.java */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f90753c;

    public g(h hVar) {
        super(hVar.e(), hVar.b());
        this.f90753c = hVar;
    }

    @Override // com.google.zxing.h
    public h a(int i10, int i11, int i12, int i13) {
        return new g(this.f90753c.a(i10, i11, i12, i13));
    }

    @Override // com.google.zxing.h
    public byte[] c() {
        byte[] bArrC = this.f90753c.c();
        int iB = b() * e();
        byte[] bArr = new byte[iB];
        for (int i10 = 0; i10 < iB; i10++) {
            bArr[i10] = (byte) (255 - (bArrC[i10] & 255));
        }
        return bArr;
    }

    @Override // com.google.zxing.h
    public byte[] d(int i10, byte[] bArr) {
        byte[] bArrD = this.f90753c.d(i10, bArr);
        int iE = e();
        for (int i11 = 0; i11 < iE; i11++) {
            bArrD[i11] = (byte) (255 - (bArrD[i11] & 255));
        }
        return bArrD;
    }

    @Override // com.google.zxing.h
    public h f() {
        return this.f90753c;
    }

    @Override // com.google.zxing.h
    public boolean g() {
        return this.f90753c.g();
    }

    @Override // com.google.zxing.h
    public boolean h() {
        return this.f90753c.h();
    }

    @Override // com.google.zxing.h
    public h i() {
        return new g(this.f90753c.i());
    }

    @Override // com.google.zxing.h
    public h j() {
        return new g(this.f90753c.j());
    }
}
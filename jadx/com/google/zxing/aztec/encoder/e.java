package com.google.zxing.aztec.encoder;

import kotlin.text.Typography;

/* JADX INFO: compiled from: SimpleToken.java */
/* JADX INFO: loaded from: classes5.dex */
final class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final short f90484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final short f90485d;

    e(g gVar, int i10, int i11) {
        super(gVar);
        this.f90484c = (short) i10;
        this.f90485d = (short) i11;
    }

    @Override // com.google.zxing.aztec.encoder.g
    void c(com.google.zxing.common.a aVar, byte[] bArr) {
        aVar.c(this.f90484c, this.f90485d);
    }

    public String toString() {
        short s10 = this.f90484c;
        short s11 = this.f90485d;
        return "<" + Integer.toBinaryString((s10 & ((1 << s11) - 1)) | (1 << s11) | (1 << this.f90485d)).substring(1) + Typography.f108791f;
    }
}
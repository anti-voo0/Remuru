package com.google.zxing.datamatrix.encoder;

import org.objectweb.asm.w;

/* JADX INFO: compiled from: DataMatrixSymbolInfo144.java */
/* JADX INFO: loaded from: classes5.dex */
final class d extends k {
    d() {
        super(false, 1558, 620, 22, 22, 36, -1, 62);
    }

    @Override // com.google.zxing.datamatrix.encoder.k
    public int c(int i10) {
        return i10 <= 8 ? w.Q2 : w.P2;
    }

    @Override // com.google.zxing.datamatrix.encoder.k
    public int g() {
        return 10;
    }
}
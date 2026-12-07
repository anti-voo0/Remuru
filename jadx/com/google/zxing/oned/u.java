package com.google.zxing.oned;

import java.util.Map;

/* JADX INFO: compiled from: UPCAWriter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements com.google.zxing.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f90993a = new j();

    @Override // com.google.zxing.r
    public com.google.zxing.common.b a(String str, com.google.zxing.a aVar, int i10, int i11, Map<com.google.zxing.f, ?> map) {
        if (aVar == com.google.zxing.a.UPC_A) {
            return this.f90993a.a("0".concat(String.valueOf(str)), com.google.zxing.a.EAN_13, i10, i11, map);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(aVar)));
    }

    @Override // com.google.zxing.r
    public com.google.zxing.common.b b(String str, com.google.zxing.a aVar, int i10, int i11) {
        return a(str, aVar, i10, i11, null);
    }
}
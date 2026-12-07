package com.google.zxing.oned;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;

/* JADX INFO: compiled from: UPCEANExtensionSupport.java */
/* JADX INFO: loaded from: classes5.dex */
final class x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f90999c = {1, 1, 2};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f91000a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f91001b = new w();

    x() {
    }

    com.google.zxing.n a(int i10, com.google.zxing.common.a aVar, int i11) throws NotFoundException {
        int[] iArrN = y.n(aVar, i11, false, f90999c);
        try {
            return this.f91001b.b(i10, aVar, iArrN);
        } catch (ReaderException unused) {
            return this.f91000a.b(i10, aVar, iArrN);
        }
    }
}
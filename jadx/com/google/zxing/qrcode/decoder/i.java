package com.google.zxing.qrcode.decoder;

import com.google.zxing.p;

/* JADX INFO: compiled from: QRCodeDecoderMetaData.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f91148a;

    i(boolean z10) {
        this.f91148a = z10;
    }

    public void a(p[] pVarArr) {
        if (!this.f91148a || pVarArr == null || pVarArr.length < 3) {
            return;
        }
        p pVar = pVarArr[0];
        pVarArr[0] = pVarArr[2];
        pVarArr[2] = pVar;
    }

    public boolean b() {
        return this.f91148a;
    }
}
package com.google.zxing.qrcode;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.encoder.c;
import com.google.zxing.qrcode.encoder.f;
import com.google.zxing.r;
import java.util.Map;

/* JADX INFO: compiled from: QRCodeWriter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f91133a = 4;

    private static com.google.zxing.common.b c(f fVar, int i10, int i11, int i12) {
        com.google.zxing.qrcode.encoder.b bVarC = fVar.c();
        if (bVarC == null) {
            throw new IllegalStateException();
        }
        int iE = bVarC.e();
        int iD = bVarC.d();
        int i13 = i12 << 1;
        int i14 = iE + i13;
        int i15 = i13 + iD;
        int iMax = Math.max(i10, i14);
        int iMax2 = Math.max(i11, i15);
        int iMin = Math.min(iMax / i14, iMax2 / i15);
        int i16 = (iMax - (iE * iMin)) / 2;
        int i17 = (iMax2 - (iD * iMin)) / 2;
        com.google.zxing.common.b bVar = new com.google.zxing.common.b(iMax, iMax2);
        int i18 = 0;
        while (i18 < iD) {
            int i19 = 0;
            int i20 = i16;
            while (i19 < iE) {
                if (bVarC.b(i19, i18) == 1) {
                    bVar.q(i20, i17, iMin, iMin);
                }
                i19++;
                i20 += iMin;
            }
            i18++;
            i17 += iMin;
        }
        return bVar;
    }

    @Override // com.google.zxing.r
    public com.google.zxing.common.b a(String str, com.google.zxing.a aVar, int i10, int i11, Map<com.google.zxing.f, ?> map) throws WriterException {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (aVar != com.google.zxing.a.QR_CODE) {
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(aVar)));
        }
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Requested dimensions are too small: " + i10 + 'x' + i11);
        }
        com.google.zxing.qrcode.decoder.f fVarValueOf = com.google.zxing.qrcode.decoder.f.L;
        int i12 = 4;
        if (map != null) {
            com.google.zxing.f fVar = com.google.zxing.f.ERROR_CORRECTION;
            if (map.containsKey(fVar)) {
                fVarValueOf = com.google.zxing.qrcode.decoder.f.valueOf(map.get(fVar).toString());
            }
            com.google.zxing.f fVar2 = com.google.zxing.f.MARGIN;
            if (map.containsKey(fVar2)) {
                i12 = Integer.parseInt(map.get(fVar2).toString());
            }
        }
        return c(c.p(str, fVarValueOf, map), i10, i11, i12);
    }

    @Override // com.google.zxing.r
    public com.google.zxing.common.b b(String str, com.google.zxing.a aVar, int i10, int i11) throws WriterException {
        return a(str, aVar, i10, i11, null);
    }
}
package g7;

import com.google.zxing.f;
import com.google.zxing.r;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: compiled from: AztecWriter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements r {
    private static com.google.zxing.common.b c(String str, com.google.zxing.a aVar, int i10, int i11, Charset charset, int i12, int i13) {
        if (aVar == com.google.zxing.a.AZTEC) {
            return d(com.google.zxing.aztec.encoder.c.e(str.getBytes(charset), i12, i13), i10, i11);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(aVar)));
    }

    private static com.google.zxing.common.b d(com.google.zxing.aztec.encoder.a aVar, int i10, int i11) {
        com.google.zxing.common.b bVarC = aVar.c();
        if (bVarC == null) {
            throw new IllegalStateException();
        }
        int iL = bVarC.l();
        int iH = bVarC.h();
        int iMax = Math.max(i10, iL);
        int iMax2 = Math.max(i11, iH);
        int iMin = Math.min(iMax / iL, iMax2 / iH);
        int i12 = (iMax - (iL * iMin)) / 2;
        int i13 = (iMax2 - (iH * iMin)) / 2;
        com.google.zxing.common.b bVar = new com.google.zxing.common.b(iMax, iMax2);
        int i14 = 0;
        while (i14 < iH) {
            int i15 = 0;
            int i16 = i12;
            while (i15 < iL) {
                if (bVarC.e(i15, i14)) {
                    bVar.q(i16, i13, iMin, iMin);
                }
                i15++;
                i16 += iMin;
            }
            i14++;
            i13 += iMin;
        }
        return bVar;
    }

    @Override // com.google.zxing.r
    public com.google.zxing.common.b a(String str, com.google.zxing.a aVar, int i10, int i11, Map<f, ?> map) {
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i12 = 0;
        if (map != null) {
            f fVar = f.CHARACTER_SET;
            if (map.containsKey(fVar)) {
                charsetForName = Charset.forName(map.get(fVar).toString());
            }
            f fVar2 = f.ERROR_CORRECTION;
            i = map.containsKey(fVar2) ? Integer.parseInt(map.get(fVar2).toString()) : 33;
            f fVar3 = f.AZTEC_LAYERS;
            if (map.containsKey(fVar3)) {
                i12 = Integer.parseInt(map.get(fVar3).toString());
            }
        }
        return c(str, aVar, i10, i11, charsetForName, i, i12);
    }

    @Override // com.google.zxing.r
    public com.google.zxing.common.b b(String str, com.google.zxing.a aVar, int i10, int i11) {
        return a(str, aVar, i10, i11, null);
    }
}
package l7;

import com.google.zxing.WriterException;
import com.google.zxing.f;
import com.google.zxing.pdf417.encoder.e;
import com.google.zxing.r;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Map;

/* JADX INFO: compiled from: PDF417Writer.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f111200a = 30;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f111201b = 2;

    private static com.google.zxing.common.b c(byte[][] bArr, int i10) {
        int i11 = i10 * 2;
        com.google.zxing.common.b bVar = new com.google.zxing.common.b(bArr[0].length + i11, bArr.length + i11);
        bVar.b();
        int iH = (bVar.h() - i10) - 1;
        int i12 = 0;
        while (i12 < bArr.length) {
            byte[] bArr2 = bArr[i12];
            for (int i13 = 0; i13 < bArr[0].length; i13++) {
                if (bArr2[i13] == 1) {
                    bVar.p(i13 + i10, iH);
                }
            }
            i12++;
            iH--;
        }
        return bVar;
    }

    private static com.google.zxing.common.b d(e eVar, String str, int i10, int i11, int i12, int i13) throws WriterException {
        boolean z10;
        eVar.e(str, i10);
        byte[][] bArrC = eVar.f().c(1, 4);
        if ((i12 > i11) != (bArrC[0].length < bArrC.length)) {
            bArrC = e(bArrC);
            z10 = true;
        } else {
            z10 = false;
        }
        int iMin = Math.min(i11 / bArrC[0].length, i12 / bArrC.length);
        if (iMin <= 1) {
            return c(bArrC, i13);
        }
        byte[][] bArrC2 = eVar.f().c(iMin, iMin << 2);
        if (z10) {
            bArrC2 = e(bArrC2);
        }
        return c(bArrC2, i13);
    }

    private static byte[][] e(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int length = (bArr.length - i10) - 1;
            for (int i11 = 0; i11 < bArr[0].length; i11++) {
                bArr2[i11][length] = bArr[i10][i11];
            }
        }
        return bArr2;
    }

    @Override // com.google.zxing.r
    public com.google.zxing.common.b a(String str, com.google.zxing.a aVar, int i10, int i11, Map<f, ?> map) throws WriterException {
        if (aVar != com.google.zxing.a.PDF_417) {
            throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(aVar)));
        }
        e eVar = new e(false);
        if (map != null) {
            f fVar = f.PDF417_COMPACT;
            if (map.containsKey(fVar)) {
                eVar.h(Boolean.parseBoolean(map.get(fVar).toString()));
            }
            f fVar2 = f.PDF417_COMPACTION;
            if (map.containsKey(fVar2)) {
                eVar.i(com.google.zxing.pdf417.encoder.c.valueOf(map.get(fVar2).toString()));
            }
            f fVar3 = f.PDF417_DIMENSIONS;
            if (map.containsKey(fVar3)) {
                com.google.zxing.pdf417.encoder.d dVar = (com.google.zxing.pdf417.encoder.d) map.get(fVar3);
                eVar.j(dVar.a(), dVar.c(), dVar.b(), dVar.d());
            }
            f fVar4 = f.MARGIN;
            i = map.containsKey(fVar4) ? Integer.parseInt(map.get(fVar4).toString()) : 30;
            f fVar5 = f.ERROR_CORRECTION;
            i = map.containsKey(fVar5) ? Integer.parseInt(map.get(fVar5).toString()) : 2;
            f fVar6 = f.CHARACTER_SET;
            if (map.containsKey(fVar6)) {
                eVar.k(Charset.forName(map.get(fVar6).toString()));
            }
        }
        return d(eVar, str, i, i10, i11, i);
    }

    @Override // com.google.zxing.r
    public com.google.zxing.common.b b(String str, com.google.zxing.a aVar, int i10, int i11) throws WriterException {
        return a(str, aVar, i10, i11, null);
    }
}
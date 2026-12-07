package i7;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.c;
import com.google.zxing.common.e;
import com.google.zxing.common.g;
import com.google.zxing.datamatrix.decoder.d;
import com.google.zxing.m;
import com.google.zxing.n;
import com.google.zxing.o;
import com.google.zxing.p;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DataMatrixReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p[] f98557b = new p[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f98558a = new d();

    private static com.google.zxing.common.b b(com.google.zxing.common.b bVar) throws NotFoundException {
        int[] iArrK = bVar.k();
        int[] iArrF = bVar.f();
        if (iArrK == null || iArrF == null) {
            throw NotFoundException.a();
        }
        int iD = d(iArrK, bVar);
        int i10 = iArrK[1];
        int i11 = iArrF[1];
        int i12 = iArrK[0];
        int i13 = ((iArrF[0] - i12) + 1) / iD;
        int i14 = ((i11 - i10) + 1) / iD;
        if (i13 <= 0 || i14 <= 0) {
            throw NotFoundException.a();
        }
        int i15 = iD / 2;
        int i16 = i10 + i15;
        int i17 = i12 + i15;
        com.google.zxing.common.b bVar2 = new com.google.zxing.common.b(i13, i14);
        for (int i18 = 0; i18 < i14; i18++) {
            int i19 = (i18 * iD) + i16;
            for (int i20 = 0; i20 < i13; i20++) {
                if (bVar.e((i20 * iD) + i17, i19)) {
                    bVar2.p(i20, i18);
                }
            }
        }
        return bVar2;
    }

    private static int d(int[] iArr, com.google.zxing.common.b bVar) throws NotFoundException {
        int iL = bVar.l();
        int i10 = iArr[0];
        int i11 = iArr[1];
        while (i10 < iL && bVar.e(i10, i11)) {
            i10++;
        }
        if (i10 == iL) {
            throw NotFoundException.a();
        }
        int i12 = i10 - iArr[0];
        if (i12 != 0) {
            return i12;
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.m
    public n a(c cVar, Map<com.google.zxing.d, ?> map) throws NotFoundException, ChecksumException, FormatException {
        p[] pVarArrB;
        e eVarB;
        if (map == null || !map.containsKey(com.google.zxing.d.PURE_BARCODE)) {
            g gVarB = new j7.a(cVar.b()).b();
            e eVarB2 = this.f98558a.b(gVarB.a());
            pVarArrB = gVarB.b();
            eVarB = eVarB2;
        } else {
            eVarB = this.f98558a.b(b(cVar.b()));
            pVarArrB = f98557b;
        }
        n nVar = new n(eVarB.j(), eVarB.g(), pVarArrB, com.google.zxing.a.DATA_MATRIX);
        List listA = eVarB.a();
        if (listA != null) {
            nVar.j(o.BYTE_SEGMENTS, listA);
        }
        String strB = eVarB.b();
        if (strB != null) {
            nVar.j(o.ERROR_CORRECTION_LEVEL, strB);
        }
        return nVar;
    }

    @Override // com.google.zxing.m
    public n c(c cVar) throws NotFoundException, ChecksumException, FormatException {
        return a(cVar, null);
    }

    @Override // com.google.zxing.m
    public void reset() {
    }
}
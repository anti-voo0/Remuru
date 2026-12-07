package k7;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.b;
import com.google.zxing.common.e;
import com.google.zxing.d;
import com.google.zxing.m;
import com.google.zxing.maxicode.decoder.c;
import com.google.zxing.n;
import com.google.zxing.o;
import com.google.zxing.p;
import java.util.Map;

/* JADX INFO: compiled from: MaxiCodeReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p[] f106724b = new p[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f106725c = 30;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f106726d = 33;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f106727a = new c();

    private static b b(b bVar) throws NotFoundException {
        int[] iArrG = bVar.g();
        if (iArrG == null) {
            throw NotFoundException.a();
        }
        int i10 = iArrG[0];
        int i11 = iArrG[1];
        int i12 = iArrG[2];
        int i13 = iArrG[3];
        b bVar2 = new b(30, 33);
        for (int i14 = 0; i14 < 33; i14++) {
            int i15 = (((i13 / 2) + (i14 * i13)) / 33) + i11;
            for (int i16 = 0; i16 < 30; i16++) {
                if (bVar.e((((((i14 & 1) * i12) / 2) + ((i12 / 2) + (i16 * i12))) / 30) + i10, i15)) {
                    bVar2.p(i16, i14);
                }
            }
        }
        return bVar2;
    }

    @Override // com.google.zxing.m
    public n a(com.google.zxing.c cVar, Map<d, ?> map) throws NotFoundException, ChecksumException, FormatException {
        e eVarC = this.f106727a.c(b(cVar.b()), map);
        n nVar = new n(eVarC.j(), eVarC.g(), f106724b, com.google.zxing.a.MAXICODE);
        String strB = eVarC.b();
        if (strB != null) {
            nVar.j(o.ERROR_CORRECTION_LEVEL, strB);
        }
        return nVar;
    }

    @Override // com.google.zxing.m
    public n c(com.google.zxing.c cVar) throws NotFoundException, ChecksumException, FormatException {
        return a(cVar, null);
    }

    @Override // com.google.zxing.m
    public void reset() {
    }
}
package g7;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.e;
import com.google.zxing.d;
import com.google.zxing.m;
import com.google.zxing.n;
import com.google.zxing.o;
import com.google.zxing.p;
import com.google.zxing.q;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AztecReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements m {
    @Override // com.google.zxing.m
    public n a(com.google.zxing.c cVar, Map<d, ?> map) throws NotFoundException, FormatException {
        p[] pVarArrB;
        NotFoundException notFoundException;
        p[] pVarArr;
        FormatException formatException;
        p[] pVarArr2;
        q qVar;
        com.google.zxing.aztec.detector.a aVar = new com.google.zxing.aztec.detector.a(cVar.b());
        e eVarC = null;
        try {
            a aVarB = aVar.b(false);
            pVarArrB = aVarB.b();
            try {
                formatException = null;
                eVarC = new com.google.zxing.aztec.decoder.a().c(aVarB);
                pVarArr = pVarArrB;
                notFoundException = null;
            } catch (FormatException e10) {
                e = e10;
                formatException = e;
                pVarArr = pVarArrB;
                notFoundException = null;
            } catch (NotFoundException e11) {
                e = e11;
                p[] pVarArr3 = pVarArrB;
                notFoundException = e;
                pVarArr = pVarArr3;
                formatException = null;
            }
        } catch (FormatException e12) {
            e = e12;
            pVarArrB = null;
        } catch (NotFoundException e13) {
            e = e13;
            pVarArrB = null;
        }
        if (eVarC == null) {
            try {
                a aVarB2 = aVar.b(true);
                p[] pVarArrB2 = aVarB2.b();
                eVarC = new com.google.zxing.aztec.decoder.a().c(aVarB2);
                pVarArr2 = pVarArrB2;
            } catch (FormatException | NotFoundException e14) {
                if (notFoundException != null) {
                    throw notFoundException;
                }
                if (formatException != null) {
                    throw formatException;
                }
                throw e14;
            }
        } else {
            pVarArr2 = pVarArr;
        }
        if (map != null && (qVar = (q) map.get(d.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (p pVar : pVarArr2) {
                qVar.a(pVar);
            }
        }
        n nVar = new n(eVarC.j(), eVarC.g(), eVarC.e(), pVarArr2, com.google.zxing.a.AZTEC, System.currentTimeMillis());
        List listA = eVarC.a();
        if (listA != null) {
            nVar.j(o.BYTE_SEGMENTS, listA);
        }
        String strB = eVarC.b();
        if (strB != null) {
            nVar.j(o.ERROR_CORRECTION_LEVEL, strB);
        }
        return nVar;
    }

    @Override // com.google.zxing.m
    public n c(com.google.zxing.c cVar) throws NotFoundException, FormatException {
        return a(cVar, null);
    }

    @Override // com.google.zxing.m
    public void reset() {
    }
}
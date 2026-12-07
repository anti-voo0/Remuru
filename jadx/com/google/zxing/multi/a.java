package com.google.zxing.multi;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.d;
import com.google.zxing.m;
import com.google.zxing.n;
import com.google.zxing.p;
import java.util.Map;

/* JADX INFO: compiled from: ByQuadrantReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f90794a;

    public a(m mVar) {
        this.f90794a = mVar;
    }

    private static void b(p[] pVarArr, int i10, int i11) {
        if (pVarArr != null) {
            for (int i12 = 0; i12 < pVarArr.length; i12++) {
                p pVar = pVarArr[i12];
                if (pVar != null) {
                    pVarArr[i12] = new p(pVar.c() + i10, pVar.d() + i11);
                }
            }
        }
    }

    @Override // com.google.zxing.m
    public n a(com.google.zxing.c cVar, Map<d, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int iE = cVar.e() / 2;
        int iD = cVar.d() / 2;
        try {
            try {
                try {
                    try {
                        return this.f90794a.a(cVar.a(0, 0, iE, iD), map);
                    } catch (NotFoundException unused) {
                        int i10 = iE / 2;
                        int i11 = iD / 2;
                        n nVarA = this.f90794a.a(cVar.a(i10, i11, iE, iD), map);
                        b(nVarA.f(), i10, i11);
                        return nVarA;
                    }
                } catch (NotFoundException unused2) {
                    n nVarA2 = this.f90794a.a(cVar.a(iE, iD, iE, iD), map);
                    b(nVarA2.f(), iE, iD);
                    return nVarA2;
                }
            } catch (NotFoundException unused3) {
                n nVarA3 = this.f90794a.a(cVar.a(0, iD, iE, iD), map);
                b(nVarA3.f(), 0, iD);
                return nVarA3;
            }
        } catch (NotFoundException unused4) {
            n nVarA4 = this.f90794a.a(cVar.a(iE, 0, iE, iD), map);
            b(nVarA4.f(), iE, 0);
            return nVarA4;
        }
    }

    @Override // com.google.zxing.m
    public n c(com.google.zxing.c cVar) throws NotFoundException, ChecksumException, FormatException {
        return a(cVar, null);
    }

    @Override // com.google.zxing.m
    public void reset() {
        this.f90794a.reset();
    }
}
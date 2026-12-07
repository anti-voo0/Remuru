package com.google.zxing.oned;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MultiFormatUPCEANReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y[] f90903b = new y[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y[] f90904a;

    public q(Map<com.google.zxing.d, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(com.google.zxing.d.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(com.google.zxing.a.EAN_13)) {
                arrayList.add(new i());
            } else if (collection.contains(com.google.zxing.a.UPC_A)) {
                arrayList.add(new t());
            }
            if (collection.contains(com.google.zxing.a.EAN_8)) {
                arrayList.add(new k());
            }
            if (collection.contains(com.google.zxing.a.UPC_E)) {
                arrayList.add(new a0());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new i());
            arrayList.add(new k());
            arrayList.add(new a0());
        }
        this.f90904a = (y[]) arrayList.toArray(f90903b);
    }

    @Override // com.google.zxing.oned.r
    public com.google.zxing.n b(int i10, com.google.zxing.common.a aVar, Map<com.google.zxing.d, ?> map) throws NotFoundException {
        int[] iArrP = y.p(aVar);
        for (y yVar : this.f90904a) {
            try {
                com.google.zxing.n nVarM = yVar.m(i10, aVar, iArrP, map);
                boolean z10 = nVarM.b() == com.google.zxing.a.EAN_13 && nVarM.g().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(com.google.zxing.d.POSSIBLE_FORMATS);
                boolean z11 = collection == null || collection.contains(com.google.zxing.a.UPC_A);
                if (!z10 || !z11) {
                    return nVarM;
                }
                com.google.zxing.n nVar = new com.google.zxing.n(nVarM.g().substring(1), nVarM.d(), nVarM.f(), com.google.zxing.a.UPC_A);
                nVar.i(nVarM.e());
                return nVar;
            } catch (ReaderException unused) {
            }
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.oned.r, com.google.zxing.m
    public void reset() {
        for (y yVar : this.f90904a) {
            yVar.reset();
        }
    }
}
package com.google.zxing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MultiFormatReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m[] f90756c = new m[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<d, ?> f90757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m[] f90758b;

    private n b(c cVar) throws NotFoundException {
        m[] mVarArr = this.f90758b;
        if (mVarArr != null) {
            for (m mVar : mVarArr) {
                try {
                    return mVar.a(cVar, this.f90757a);
                } catch (ReaderException unused) {
                }
            }
        }
        throw NotFoundException.a();
    }

    @Override // com.google.zxing.m
    public n a(c cVar, Map<d, ?> map) throws NotFoundException {
        e(map);
        return b(cVar);
    }

    @Override // com.google.zxing.m
    public n c(c cVar) throws NotFoundException {
        e(null);
        return b(cVar);
    }

    public n d(c cVar) throws NotFoundException {
        if (this.f90758b == null) {
            e(null);
        }
        return b(cVar);
    }

    public void e(Map<d, ?> map) {
        this.f90757a = map;
        boolean z10 = map != null && map.containsKey(d.TRY_HARDER);
        Collection collection = map == null ? null : (Collection) map.get(d.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            boolean z11 = collection.contains(a.UPC_A) || collection.contains(a.UPC_E) || collection.contains(a.EAN_13) || collection.contains(a.EAN_8) || collection.contains(a.CODABAR) || collection.contains(a.CODE_39) || collection.contains(a.CODE_93) || collection.contains(a.CODE_128) || collection.contains(a.ITF) || collection.contains(a.RSS_14) || collection.contains(a.RSS_EXPANDED);
            if (z11 && !z10) {
                arrayList.add(new com.google.zxing.oned.p(map));
            }
            if (collection.contains(a.QR_CODE)) {
                arrayList.add(new com.google.zxing.qrcode.a());
            }
            if (collection.contains(a.DATA_MATRIX)) {
                arrayList.add(new i7.a());
            }
            if (collection.contains(a.AZTEC)) {
                arrayList.add(new g7.b());
            }
            if (collection.contains(a.PDF_417)) {
                arrayList.add(new l7.b());
            }
            if (collection.contains(a.MAXICODE)) {
                arrayList.add(new k7.a());
            }
            if (z11 && z10) {
                arrayList.add(new com.google.zxing.oned.p(map));
            }
        }
        if (arrayList.isEmpty()) {
            if (!z10) {
                arrayList.add(new com.google.zxing.oned.p(map));
            }
            arrayList.add(new com.google.zxing.qrcode.a());
            arrayList.add(new i7.a());
            arrayList.add(new g7.b());
            arrayList.add(new l7.b());
            arrayList.add(new k7.a());
            if (z10) {
                arrayList.add(new com.google.zxing.oned.p(map));
            }
        }
        this.f90758b = (m[]) arrayList.toArray(f90756c);
    }

    @Override // com.google.zxing.m
    public void reset() {
        m[] mVarArr = this.f90758b;
        if (mVarArr != null) {
            for (m mVar : mVarArr) {
                mVar.reset();
            }
        }
    }
}
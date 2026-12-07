package com.google.zxing.multi.qrcode.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.g;
import com.google.zxing.d;
import com.google.zxing.q;
import com.google.zxing.qrcode.detector.c;
import com.google.zxing.qrcode.detector.f;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: MultiDetector.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g[] f90801c = new g[0];

    public a(com.google.zxing.common.b bVar) {
        super(bVar);
    }

    public g[] n(Map<d, ?> map) throws NotFoundException {
        f[] fVarArrU = new b(h(), map == null ? null : (q) map.get(d.NEED_RESULT_POINT_CALLBACK)).u(map);
        if (fVarArrU.length == 0) {
            throw NotFoundException.a();
        }
        ArrayList arrayList = new ArrayList();
        for (f fVar : fVarArrU) {
            try {
                arrayList.add(j(fVar));
            } catch (ReaderException unused) {
            }
        }
        return arrayList.isEmpty() ? f90801c : (g[]) arrayList.toArray(f90801c);
    }
}
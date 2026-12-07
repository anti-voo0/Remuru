package com.google.zxing.multi.qrcode;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.e;
import com.google.zxing.common.g;
import com.google.zxing.d;
import com.google.zxing.multi.c;
import com.google.zxing.n;
import com.google.zxing.o;
import com.google.zxing.p;
import com.google.zxing.qrcode.decoder.i;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: QRCodeMultiReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends com.google.zxing.qrcode.a implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n[] f90799c = new n[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final p[] f90800d = new p[0];

    /* JADX INFO: compiled from: QRCodeMultiReader.java */
    private static final class b implements Serializable, Comparator<n> {
        private b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(n nVar, n nVar2) {
            Map<o, Object> mapE = nVar.e();
            o oVar = o.STRUCTURED_APPEND_SEQUENCE;
            return Integer.compare(((Integer) mapE.get(oVar)).intValue(), ((Integer) nVar2.e().get(oVar)).intValue());
        }

        b(C0980a c0980a) {
        }
    }

    static List<n> h(List<n> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (n nVar : list) {
            if (nVar.e().containsKey(o.STRUCTURED_APPEND_SEQUENCE)) {
                arrayList2.add(nVar);
            } else {
                arrayList.add(nVar);
            }
        }
        if (arrayList2.isEmpty()) {
            return list;
        }
        Collections.sort(arrayList2, new b());
        StringBuilder sb2 = new StringBuilder();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            n nVar2 = (n) obj;
            sb2.append(nVar2.g());
            byte[] bArrD = nVar2.d();
            byteArrayOutputStream.write(bArrD, 0, bArrD.length);
            Iterable<byte[]> iterable = (Iterable) nVar2.e().get(o.BYTE_SEGMENTS);
            if (iterable != null) {
                for (byte[] bArr : iterable) {
                    byteArrayOutputStream2.write(bArr, 0, bArr.length);
                }
            }
        }
        n nVar3 = new n(sb2.toString(), byteArrayOutputStream.toByteArray(), f90800d, com.google.zxing.a.QR_CODE);
        if (byteArrayOutputStream2.size() > 0) {
            nVar3.j(o.BYTE_SEGMENTS, Collections.singletonList(byteArrayOutputStream2.toByteArray()));
        }
        arrayList.add(nVar3);
        return arrayList;
    }

    @Override // com.google.zxing.multi.c
    public n[] b(com.google.zxing.c cVar) throws NotFoundException {
        return d(cVar, null);
    }

    @Override // com.google.zxing.multi.c
    public n[] d(com.google.zxing.c cVar, Map<d, ?> map) throws NotFoundException {
        ArrayList arrayList = new ArrayList();
        for (g gVar : new com.google.zxing.multi.qrcode.detector.a(cVar.b()).n(map)) {
            try {
                e eVarC = f().c(gVar.a(), map);
                p[] pVarArrB = gVar.b();
                if (eVarC.f() instanceof i) {
                    ((i) eVarC.f()).a(pVarArrB);
                }
                n nVar = new n(eVarC.j(), eVarC.g(), pVarArrB, com.google.zxing.a.QR_CODE);
                List listA = eVarC.a();
                if (listA != null) {
                    nVar.j(o.BYTE_SEGMENTS, listA);
                }
                String strB = eVarC.b();
                if (strB != null) {
                    nVar.j(o.ERROR_CORRECTION_LEVEL, strB);
                }
                if (eVarC.k()) {
                    nVar.j(o.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(eVarC.i()));
                    nVar.j(o.STRUCTURED_APPEND_PARITY, Integer.valueOf(eVarC.h()));
                }
                arrayList.add(nVar);
            } catch (ReaderException unused) {
            }
        }
        return arrayList.isEmpty() ? f90799c : (n[]) h(arrayList).toArray(f90799c);
    }
}
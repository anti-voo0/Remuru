package com.google.zxing.oned;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;

/* JADX INFO: compiled from: UPCAReader.java */
/* JADX INFO: loaded from: classes5.dex */
public final class t extends y {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final y f90992k = new i();

    private static com.google.zxing.n s(com.google.zxing.n nVar) throws FormatException {
        String strG = nVar.g();
        if (strG.charAt(0) != '0') {
            throw FormatException.a();
        }
        com.google.zxing.n nVar2 = new com.google.zxing.n(strG.substring(1), null, nVar.f(), com.google.zxing.a.UPC_A);
        if (nVar.e() != null) {
            nVar2.i(nVar.e());
        }
        return nVar2;
    }

    @Override // com.google.zxing.oned.r, com.google.zxing.m
    public com.google.zxing.n a(com.google.zxing.c cVar, Map<com.google.zxing.d, ?> map) throws NotFoundException, FormatException {
        return s(this.f90992k.a(cVar, map));
    }

    @Override // com.google.zxing.oned.y, com.google.zxing.oned.r
    public com.google.zxing.n b(int i10, com.google.zxing.common.a aVar, Map<com.google.zxing.d, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return s(this.f90992k.b(i10, aVar, map));
    }

    @Override // com.google.zxing.oned.r, com.google.zxing.m
    public com.google.zxing.n c(com.google.zxing.c cVar) throws NotFoundException, FormatException {
        return s(this.f90992k.c(cVar));
    }

    @Override // com.google.zxing.oned.y
    protected int l(com.google.zxing.common.a aVar, int[] iArr, StringBuilder sb2) throws NotFoundException {
        return this.f90992k.l(aVar, iArr, sb2);
    }

    @Override // com.google.zxing.oned.y
    public com.google.zxing.n m(int i10, com.google.zxing.common.a aVar, int[] iArr, Map<com.google.zxing.d, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return s(this.f90992k.m(i10, aVar, iArr, map));
    }

    @Override // com.google.zxing.oned.y
    com.google.zxing.a q() {
        return com.google.zxing.a.UPC_A;
    }
}
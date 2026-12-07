package com.google.zxing.oned.rss.expanded.decoders;

import androidx.compose.material3.ob;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: AI01AndOtherAIs.java */
/* JADX INFO: loaded from: classes5.dex */
final class g extends h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f90965d = 4;

    g(com.google.zxing.common.a aVar) {
        super(aVar);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.j
    public String d() throws NotFoundException, FormatException {
        StringBuilder sbA = ob.a("(01)");
        int length = sbA.length();
        sbA.append(b().f(4, 4));
        g(sbA, 8, length);
        return b().a(sbA, 48);
    }
}
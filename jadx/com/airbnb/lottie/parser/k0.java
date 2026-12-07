package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: ShapePathParser.java */
/* JADX INFO: loaded from: classes3.dex */
class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static c.a f70653a = c.a.a("nm", "ind", "ks", "hd");

    private k0() {
    }

    static com.airbnb.lottie.model.content.q a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        String strO = null;
        int i10 = 0;
        boolean zG = false;
        com.airbnb.lottie.model.animatable.h hVarK = null;
        while (cVar.f()) {
            int iU = cVar.u(f70653a);
            if (iU == 0) {
                strO = cVar.o();
            } else if (iU == 1) {
                i10 = cVar.i();
            } else if (iU == 2) {
                hVarK = d.k(cVar, kVar);
            } else if (iU != 3) {
                cVar.x();
            } else {
                zG = cVar.g();
            }
        }
        return new com.airbnb.lottie.model.content.q(strO, i10, hVarK, zG);
    }
}
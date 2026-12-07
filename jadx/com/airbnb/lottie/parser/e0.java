package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: RepeaterParser.java */
/* JADX INFO: loaded from: classes3.dex */
class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70629a = c.a.a("nm", "c", "o", "tr", "hd");

    private e0() {
    }

    static com.airbnb.lottie.model.content.l a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        String strO = null;
        com.airbnb.lottie.model.animatable.b bVarF = null;
        com.airbnb.lottie.model.animatable.b bVarF2 = null;
        com.airbnb.lottie.model.animatable.l lVarG = null;
        boolean zG = false;
        while (cVar.f()) {
            int iU = cVar.u(f70629a);
            if (iU == 0) {
                strO = cVar.o();
            } else if (iU == 1) {
                bVarF = d.f(cVar, kVar, false);
            } else if (iU == 2) {
                bVarF2 = d.f(cVar, kVar, false);
            } else if (iU == 3) {
                lVarG = c.g(cVar, kVar);
            } else if (iU != 4) {
                cVar.x();
            } else {
                zG = cVar.g();
            }
        }
        return new com.airbnb.lottie.model.content.l(strO, bVarF, bVarF2, lVarG, zG);
    }
}
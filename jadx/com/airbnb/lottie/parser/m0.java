package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.content.s;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: ShapeTrimPathParser.java */
/* JADX INFO: loaded from: classes3.dex */
class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70659a = c.a.a("s", "e", "o", "nm", "m", "hd");

    private m0() {
    }

    static com.airbnb.lottie.model.content.s a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        String strO = null;
        s.a aVarB = null;
        com.airbnb.lottie.model.animatable.b bVarF = null;
        com.airbnb.lottie.model.animatable.b bVarF2 = null;
        com.airbnb.lottie.model.animatable.b bVarF3 = null;
        boolean zG = false;
        while (cVar.f()) {
            int iU = cVar.u(f70659a);
            if (iU == 0) {
                bVarF = d.f(cVar, kVar, false);
            } else if (iU == 1) {
                bVarF2 = d.f(cVar, kVar, false);
            } else if (iU == 2) {
                bVarF3 = d.f(cVar, kVar, false);
            } else if (iU == 3) {
                strO = cVar.o();
            } else if (iU == 4) {
                aVarB = s.a.b(cVar.i());
            } else if (iU != 5) {
                cVar.x();
            } else {
                zG = cVar.g();
            }
        }
        return new com.airbnb.lottie.model.content.s(strO, aVarB, bVarF, bVarF2, bVarF3, zG);
    }
}
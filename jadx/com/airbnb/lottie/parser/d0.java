package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: RectangleShapeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70626a = c.a.a("nm", "p", "s", "r", "hd");

    private d0() {
    }

    static com.airbnb.lottie.model.content.k a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        String strO = null;
        com.airbnb.lottie.model.animatable.m mVarB = null;
        com.airbnb.lottie.model.animatable.f fVarI = null;
        com.airbnb.lottie.model.animatable.b bVarF = null;
        boolean zG = false;
        while (cVar.f()) {
            int iU = cVar.u(f70626a);
            if (iU == 0) {
                strO = cVar.o();
            } else if (iU == 1) {
                mVarB = a.b(cVar, kVar);
            } else if (iU == 2) {
                fVarI = d.i(cVar, kVar);
            } else if (iU == 3) {
                bVarF = d.f(cVar, kVar, true);
            } else if (iU != 4) {
                cVar.x();
            } else {
                zG = cVar.g();
            }
        }
        return new com.airbnb.lottie.model.content.k(strO, mVarB, fVarI, bVarF, zG);
    }
}
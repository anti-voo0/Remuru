package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: CircleShapeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70630a = c.a.a("nm", "p", "s", "hd", "d");

    private f() {
    }

    static com.airbnb.lottie.model.content.b a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar, int i10) throws IOException {
        boolean z10 = i10 == 3;
        boolean zG = false;
        String strO = null;
        com.airbnb.lottie.model.animatable.m mVarB = null;
        com.airbnb.lottie.model.animatable.f fVarI = null;
        while (cVar.f()) {
            int iU = cVar.u(f70630a);
            if (iU == 0) {
                strO = cVar.o();
            } else if (iU == 1) {
                mVarB = a.b(cVar, kVar);
            } else if (iU == 2) {
                fVarI = d.i(cVar, kVar);
            } else if (iU == 3) {
                zG = cVar.g();
            } else if (iU != 4) {
                cVar.v();
                cVar.x();
            } else {
                z10 = cVar.i() == 3;
            }
        }
        return new com.airbnb.lottie.model.content.b(strO, mVarB, fVarI, z10, zG);
    }
}
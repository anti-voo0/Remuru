package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.content.j;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: PolystarShapeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70625a = c.a.a("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

    private c0() {
    }

    static com.airbnb.lottie.model.content.j a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar, int i10) throws IOException {
        boolean zG = false;
        boolean z10 = i10 == 3;
        String strO = null;
        j.a aVarB = null;
        com.airbnb.lottie.model.animatable.b bVarF = null;
        com.airbnb.lottie.model.animatable.m mVarB = null;
        com.airbnb.lottie.model.animatable.b bVarF2 = null;
        com.airbnb.lottie.model.animatable.b bVarF3 = null;
        com.airbnb.lottie.model.animatable.b bVarF4 = null;
        com.airbnb.lottie.model.animatable.b bVarF5 = null;
        com.airbnb.lottie.model.animatable.b bVarF6 = null;
        while (cVar.f()) {
            switch (cVar.u(f70625a)) {
                case 0:
                    strO = cVar.o();
                    break;
                case 1:
                    aVarB = j.a.b(cVar.i());
                    break;
                case 2:
                    bVarF = d.f(cVar, kVar, false);
                    break;
                case 3:
                    mVarB = a.b(cVar, kVar);
                    break;
                case 4:
                    bVarF2 = d.f(cVar, kVar, false);
                    break;
                case 5:
                    bVarF4 = d.f(cVar, kVar, true);
                    break;
                case 6:
                    bVarF6 = d.f(cVar, kVar, false);
                    break;
                case 7:
                    bVarF3 = d.f(cVar, kVar, true);
                    break;
                case 8:
                    bVarF5 = d.f(cVar, kVar, false);
                    break;
                case 9:
                    zG = cVar.g();
                    break;
                case 10:
                    z10 = cVar.i() == 3;
                    break;
                default:
                    cVar.v();
                    cVar.x();
                    break;
            }
        }
        return new com.airbnb.lottie.model.content.j(strO, aVarB, bVarF, mVarB, bVarF2, bVarF3, bVarF4, bVarF5, bVarF6, zG, z10);
    }
}
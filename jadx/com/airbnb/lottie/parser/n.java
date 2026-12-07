package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: FontParser.java */
/* JADX INFO: loaded from: classes3.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70732a = c.a.a("fFamily", "fName", "fStyle", "ascent");

    private n() {
    }

    static com.airbnb.lottie.model.c a(com.airbnb.lottie.parser.moshi.c cVar) throws IOException {
        cVar.c();
        String strO = null;
        String strO2 = null;
        float fH = 0.0f;
        String strO3 = null;
        while (cVar.f()) {
            int iU = cVar.u(f70732a);
            if (iU == 0) {
                strO = cVar.o();
            } else if (iU == 1) {
                strO3 = cVar.o();
            } else if (iU == 2) {
                strO2 = cVar.o();
            } else if (iU != 3) {
                cVar.v();
                cVar.x();
            } else {
                fH = (float) cVar.h();
            }
        }
        cVar.e();
        return new com.airbnb.lottie.model.c(strO, strO3, strO2, fH);
    }
}
package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: FontCharacterParser.java */
/* JADX INFO: loaded from: classes3.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70657a = c.a.a("ch", "size", "w", "style", "fFamily", "data");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f70658b = c.a.a("shapes");

    private m() {
    }

    static com.airbnb.lottie.model.d a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.c();
        double dH = 0.0d;
        String strO = null;
        String strO2 = null;
        char cCharAt = 0;
        double dH2 = 0.0d;
        while (cVar.f()) {
            int iU = cVar.u(f70657a);
            if (iU == 0) {
                cCharAt = cVar.o().charAt(0);
            } else if (iU == 1) {
                dH2 = cVar.h();
            } else if (iU == 2) {
                dH = cVar.h();
            } else if (iU == 3) {
                strO = cVar.o();
            } else if (iU == 4) {
                strO2 = cVar.o();
            } else if (iU != 5) {
                cVar.v();
                cVar.x();
            } else {
                cVar.c();
                while (cVar.f()) {
                    if (cVar.u(f70658b) != 0) {
                        cVar.v();
                        cVar.x();
                    } else {
                        cVar.b();
                        while (cVar.f()) {
                            arrayList.add((com.airbnb.lottie.model.content.p) h.a(cVar, kVar));
                        }
                        cVar.d();
                    }
                }
                cVar.e();
            }
        }
        cVar.e();
        return new com.airbnb.lottie.model.d(arrayList, cCharAt, dH2, dH, strO, strO2);
    }
}
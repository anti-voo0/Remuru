package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: ShapeGroupParser.java */
/* JADX INFO: loaded from: classes3.dex */
class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70645a = c.a.a("nm", "hd", "it");

    private j0() {
    }

    static com.airbnb.lottie.model.content.p a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strO = null;
        boolean zG = false;
        while (cVar.f()) {
            int iU = cVar.u(f70645a);
            if (iU == 0) {
                strO = cVar.o();
            } else if (iU == 1) {
                zG = cVar.g();
            } else if (iU != 2) {
                cVar.x();
            } else {
                cVar.b();
                while (cVar.f()) {
                    com.airbnb.lottie.model.content.c cVarA = h.a(cVar, kVar);
                    if (cVarA != null) {
                        arrayList.add(cVarA);
                    }
                }
                cVar.d();
            }
        }
        return new com.airbnb.lottie.model.content.p(strO, arrayList, zG);
    }
}
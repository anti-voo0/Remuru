package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.content.i;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: MergePathsParser.java */
/* JADX INFO: loaded from: classes3.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70756a = c.a.a("nm", "mm", "hd");

    private y() {
    }

    static com.airbnb.lottie.model.content.i a(com.airbnb.lottie.parser.moshi.c cVar) throws IOException {
        String strO = null;
        boolean zG = false;
        i.a aVarB = null;
        while (cVar.f()) {
            int iU = cVar.u(f70756a);
            if (iU == 0) {
                strO = cVar.o();
            } else if (iU == 1) {
                aVarB = i.a.b(cVar.i());
            } else if (iU != 2) {
                cVar.v();
                cVar.x();
            } else {
                zG = cVar.g();
            }
        }
        return new com.airbnb.lottie.model.content.i(strO, aVarB, zG);
    }
}
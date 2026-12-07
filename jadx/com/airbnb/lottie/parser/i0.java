package com.airbnb.lottie.parser;

import android.graphics.Path;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;
import java.util.Collections;

/* JADX INFO: compiled from: ShapeFillParser.java */
/* JADX INFO: loaded from: classes3.dex */
class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70639a = c.a.a("nm", "c", "o", "fillEnabled", "r", "hd");

    private i0() {
    }

    static com.airbnb.lottie.model.content.o a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        com.airbnb.lottie.model.animatable.d dVar = null;
        String strO = null;
        com.airbnb.lottie.model.animatable.a aVarC = null;
        boolean zG = false;
        boolean zG2 = false;
        int i10 = 1;
        while (cVar.f()) {
            int iU = cVar.u(f70639a);
            if (iU == 0) {
                strO = cVar.o();
            } else if (iU == 1) {
                aVarC = d.c(cVar, kVar);
            } else if (iU == 2) {
                dVar = d.h(cVar, kVar);
            } else if (iU == 3) {
                zG = cVar.g();
            } else if (iU == 4) {
                i10 = cVar.i();
            } else if (iU != 5) {
                cVar.v();
                cVar.x();
            } else {
                zG2 = cVar.g();
            }
        }
        if (dVar == null) {
            dVar = new com.airbnb.lottie.model.animatable.d(Collections.singletonList(new com.airbnb.lottie.value.a(100)));
        }
        return new com.airbnb.lottie.model.content.o(strO, zG, i10 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, aVarC, dVar, zG2);
    }
}
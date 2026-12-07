package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.content.r;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: ShapeStrokeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70655a = c.a.a("nm", "c", "w", "o", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f70656b = c.a.a("n", "v");

    private l0() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static com.airbnb.lottie.model.content.r a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        com.airbnb.lottie.model.animatable.d dVar;
        com.airbnb.lottie.model.animatable.b bVarF;
        ArrayList arrayList = new ArrayList();
        float fH = 0.0f;
        com.airbnb.lottie.model.animatable.d dVarH = null;
        r.b bVar = null;
        r.c cVar2 = null;
        String strO = null;
        com.airbnb.lottie.model.animatable.b bVar2 = null;
        com.airbnb.lottie.model.animatable.a aVarC = null;
        com.airbnb.lottie.model.animatable.b bVarF2 = null;
        boolean zG = false;
        while (cVar.f()) {
            switch (cVar.u(f70655a)) {
                case 0:
                    strO = cVar.o();
                    continue;
                case 1:
                    aVarC = d.c(cVar, kVar);
                    continue;
                case 2:
                    dVar = dVarH;
                    bVarF2 = d.f(cVar, kVar, true);
                    break;
                case 3:
                    dVarH = d.h(cVar, kVar);
                    continue;
                case 4:
                    dVar = dVarH;
                    bVar = r.b.values()[cVar.i() - 1];
                    break;
                case 5:
                    dVar = dVarH;
                    cVar2 = r.c.values()[cVar.i() - 1];
                    break;
                case 6:
                    dVar = dVarH;
                    fH = (float) cVar.h();
                    break;
                case 7:
                    zG = cVar.g();
                    continue;
                case 8:
                    cVar.b();
                    while (cVar.f()) {
                        cVar.c();
                        bVarF = null;
                        String strO2 = null;
                        while (cVar.f()) {
                            int iU = cVar.u(f70656b);
                            if (iU == 0) {
                                strO2 = cVar.o();
                            } else if (iU != 1) {
                                cVar.v();
                                cVar.x();
                            } else {
                                bVarF = d.f(cVar, kVar, true);
                            }
                        }
                        cVar.e();
                        strO2.getClass();
                        switch (strO2) {
                            case "d":
                            case "g":
                                kVar.y(true);
                                arrayList.add(bVarF);
                                break;
                            case "o":
                                bVar2 = bVarF;
                                break;
                        }
                    }
                    cVar.d();
                    if (arrayList.size() == 1) {
                        arrayList.add((com.airbnb.lottie.model.animatable.b) arrayList.get(0));
                    } else {
                        continue;
                    }
                    break;
                default:
                    cVar.x();
                    continue;
            }
            dVarH = dVar;
        }
        com.airbnb.lottie.model.animatable.d dVar2 = dVarH;
        com.airbnb.lottie.model.animatable.d dVar3 = dVar2 == null ? new com.airbnb.lottie.model.animatable.d(Collections.singletonList(new com.airbnb.lottie.value.a(100))) : dVar2;
        if (bVar == null) {
            bVar = r.b.BUTT;
        }
        if (cVar2 == null) {
            cVar2 = r.c.MITER;
        }
        return new com.airbnb.lottie.model.content.r(strO, bVar2, arrayList, aVarC, dVar3, bVarF2, bVar, cVar2, fH, zG);
    }
}
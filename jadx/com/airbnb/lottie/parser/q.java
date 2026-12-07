package com.airbnb.lottie.parser;

import com.airbnb.lottie.model.content.r;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: GradientStrokeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70736a = c.a.a("nm", "g", "o", "t", "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f70737b = c.a.a("p", "k");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f70738c = c.a.a("n", "v");

    private q() {
    }

    static com.airbnb.lottie.model.content.f a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        com.airbnb.lottie.model.content.g gVar;
        com.airbnb.lottie.model.animatable.d dVar;
        ArrayList arrayList = new ArrayList();
        com.airbnb.lottie.model.content.g gVar2 = null;
        String strO = null;
        com.airbnb.lottie.model.animatable.c cVarG = null;
        com.airbnb.lottie.model.animatable.f fVarI = null;
        com.airbnb.lottie.model.animatable.f fVarI2 = null;
        com.airbnb.lottie.model.animatable.b bVarF = null;
        r.b bVar = null;
        r.c cVar2 = null;
        com.airbnb.lottie.model.animatable.b bVar2 = null;
        float fH = 0.0f;
        boolean zG = false;
        com.airbnb.lottie.model.animatable.d dVarH = null;
        while (cVar.f()) {
            switch (cVar.u(f70736a)) {
                case 0:
                    strO = cVar.o();
                    break;
                case 1:
                    gVar = gVar2;
                    dVar = dVarH;
                    cVar.c();
                    int i10 = -1;
                    while (cVar.f()) {
                        int iU = cVar.u(f70737b);
                        if (iU == 0) {
                            i10 = cVar.i();
                        } else if (iU != 1) {
                            cVar.v();
                            cVar.x();
                        } else {
                            cVarG = d.g(cVar, kVar, i10);
                        }
                    }
                    cVar.e();
                    dVarH = dVar;
                    gVar2 = gVar;
                    break;
                case 2:
                    dVarH = d.h(cVar, kVar);
                    break;
                case 3:
                    com.airbnb.lottie.model.animatable.d dVar2 = dVarH;
                    gVar2 = cVar.i() == 1 ? com.airbnb.lottie.model.content.g.LINEAR : com.airbnb.lottie.model.content.g.RADIAL;
                    dVarH = dVar2;
                    break;
                case 4:
                    fVarI = d.i(cVar, kVar);
                    break;
                case 5:
                    fVarI2 = d.i(cVar, kVar);
                    break;
                case 6:
                    gVar = gVar2;
                    dVar = dVarH;
                    bVarF = d.f(cVar, kVar, true);
                    dVarH = dVar;
                    gVar2 = gVar;
                    break;
                case 7:
                    gVar = gVar2;
                    dVar = dVarH;
                    bVar = r.b.values()[cVar.i() - 1];
                    dVarH = dVar;
                    gVar2 = gVar;
                    break;
                case 8:
                    gVar = gVar2;
                    dVar = dVarH;
                    cVar2 = r.c.values()[cVar.i() - 1];
                    dVarH = dVar;
                    gVar2 = gVar;
                    break;
                case 9:
                    gVar = gVar2;
                    dVar = dVarH;
                    fH = (float) cVar.h();
                    dVarH = dVar;
                    gVar2 = gVar;
                    break;
                case 10:
                    gVar = gVar2;
                    zG = cVar.g();
                    gVar2 = gVar;
                    break;
                case 11:
                    cVar.b();
                    while (cVar.f()) {
                        cVar.c();
                        String strO2 = null;
                        com.airbnb.lottie.model.animatable.b bVarF2 = null;
                        while (cVar.f()) {
                            int iU2 = cVar.u(f70738c);
                            if (iU2 != 0) {
                                com.airbnb.lottie.model.content.g gVar3 = gVar2;
                                if (iU2 != 1) {
                                    cVar.v();
                                    cVar.x();
                                } else {
                                    bVarF2 = d.f(cVar, kVar, true);
                                }
                                gVar2 = gVar3;
                            } else {
                                strO2 = cVar.o();
                            }
                        }
                        com.airbnb.lottie.model.content.g gVar4 = gVar2;
                        cVar.e();
                        if (strO2.equals("o")) {
                            bVar2 = bVarF2;
                        } else {
                            if (strO2.equals("d") || strO2.equals("g")) {
                                kVar.y(true);
                                arrayList.add(bVarF2);
                            }
                            gVar2 = gVar4;
                        }
                        gVar2 = gVar4;
                    }
                    gVar = gVar2;
                    cVar.d();
                    if (arrayList.size() == 1) {
                        arrayList.add((com.airbnb.lottie.model.animatable.b) arrayList.get(0));
                    }
                    gVar2 = gVar;
                    break;
                default:
                    cVar.v();
                    cVar.x();
                    break;
            }
        }
        com.airbnb.lottie.model.content.g gVar5 = gVar2;
        com.airbnb.lottie.model.animatable.d dVar3 = dVarH;
        if (dVar3 == null) {
            dVar3 = new com.airbnb.lottie.model.animatable.d(Collections.singletonList(new com.airbnb.lottie.value.a(100)));
        }
        return new com.airbnb.lottie.model.content.f(strO, gVar5, cVarG, dVar3, fVarI, fVarI2, bVarF, bVar, cVar2, fH, arrayList, bVar2, zG);
    }
}
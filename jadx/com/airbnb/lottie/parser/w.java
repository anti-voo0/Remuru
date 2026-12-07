package com.airbnb.lottie.parser;

import android.graphics.Rect;
import androidx.collection.i1;
import androidx.collection.q3;
import com.airbnb.lottie.model.layer.e;
import com.airbnb.lottie.parser.moshi.c;
import com.airbnb.lottie.x0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LottieCompositionMoshiParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70752a = c.a.a("w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static c.a f70753b = c.a.a("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f70754c = c.a.a("list");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c.a f70755d = c.a.a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    public static com.airbnb.lottie.k a(com.airbnb.lottie.parser.moshi.c cVar) throws IOException {
        float f10;
        com.airbnb.lottie.parser.moshi.c cVar2 = cVar;
        float fE = com.airbnb.lottie.utils.j.e();
        i1<com.airbnb.lottie.model.layer.e> i1Var = new i1<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        q3<com.airbnb.lottie.model.d> q3Var = new q3<>();
        com.airbnb.lottie.k kVar = new com.airbnb.lottie.k();
        cVar2.c();
        float fH = 0.0f;
        float fH2 = 0.0f;
        float fH3 = 0.0f;
        int i10 = 0;
        int i11 = 0;
        while (cVar2.f()) {
            switch (cVar2.u(f70752a)) {
                case 0:
                    i10 = cVar.i();
                    cVar2 = cVar;
                    break;
                case 1:
                    i11 = cVar.i();
                    cVar2 = cVar;
                    break;
                case 2:
                    f10 = fE;
                    fH = (float) cVar.h();
                    cVar2 = cVar;
                    fE = f10;
                    break;
                case 3:
                    f10 = fE;
                    fH2 = ((float) cVar.h()) - 0.01f;
                    cVar2 = cVar;
                    fE = f10;
                    break;
                case 4:
                    f10 = fE;
                    fH3 = (float) cVar.h();
                    cVar2 = cVar;
                    fE = f10;
                    break;
                case 5:
                    String[] strArrSplit = cVar2.o().split("\\.");
                    if (!com.airbnb.lottie.utils.j.j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        kVar.a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    cVar2 = cVar;
                    break;
                case 6:
                    e(cVar2, kVar, arrayList, i1Var);
                    cVar2 = cVar;
                    break;
                case 7:
                    b(cVar2, kVar, map, map2);
                    cVar2 = cVar;
                    break;
                case 8:
                    d(cVar2, map3);
                    cVar2 = cVar;
                    break;
                case 9:
                    c(cVar2, kVar, q3Var);
                    cVar2 = cVar;
                    break;
                case 10:
                    f(cVar2, arrayList2);
                    cVar2 = cVar;
                    break;
                default:
                    cVar2.v();
                    cVar2.x();
                    cVar2 = cVar;
                    break;
            }
        }
        float f11 = fE;
        kVar.w(new Rect(0, 0, (int) (i10 * f11), (int) (i11 * f11)), fH, fH2, fH3, arrayList, i1Var, map, map2, q3Var, map3, arrayList2);
        return kVar;
    }

    private static void b(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar, Map<String, List<com.airbnb.lottie.model.layer.e>> map, Map<String, x0> map2) throws IOException {
        cVar.b();
        while (cVar.f()) {
            ArrayList arrayList = new ArrayList();
            i1 i1Var = new i1();
            cVar.c();
            int i10 = 0;
            int i11 = 0;
            String strO = null;
            String strO2 = null;
            String strO3 = null;
            while (cVar.f()) {
                int iU = cVar.u(f70753b);
                if (iU == 0) {
                    strO = cVar.o();
                } else if (iU == 1) {
                    cVar.b();
                    while (cVar.f()) {
                        com.airbnb.lottie.model.layer.e eVarB = v.b(cVar, kVar);
                        i1Var.m(eVarB.d(), eVarB);
                        arrayList.add(eVarB);
                    }
                    cVar.d();
                } else if (iU == 2) {
                    i10 = cVar.i();
                } else if (iU == 3) {
                    i11 = cVar.i();
                } else if (iU == 4) {
                    strO2 = cVar.o();
                } else if (iU != 5) {
                    cVar.v();
                    cVar.x();
                } else {
                    strO3 = cVar.o();
                }
            }
            cVar.e();
            if (strO2 != null) {
                x0 x0Var = new x0(i10, i11, strO, strO2, strO3);
                map2.put(x0Var.e(), x0Var);
            } else {
                map.put(strO, arrayList);
            }
        }
        cVar.d();
    }

    private static void c(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar, q3<com.airbnb.lottie.model.d> q3Var) throws IOException {
        cVar.b();
        while (cVar.f()) {
            com.airbnb.lottie.model.d dVarA = m.a(cVar, kVar);
            q3Var.n(dVarA.hashCode(), dVarA);
        }
        cVar.d();
    }

    private static void d(com.airbnb.lottie.parser.moshi.c cVar, Map<String, com.airbnb.lottie.model.c> map) throws IOException {
        cVar.c();
        while (cVar.f()) {
            if (cVar.u(f70754c) != 0) {
                cVar.v();
                cVar.x();
            } else {
                cVar.b();
                while (cVar.f()) {
                    com.airbnb.lottie.model.c cVarA = n.a(cVar);
                    map.put(cVarA.c(), cVarA);
                }
                cVar.d();
            }
        }
        cVar.e();
    }

    private static void e(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar, List<com.airbnb.lottie.model.layer.e> list, i1<com.airbnb.lottie.model.layer.e> i1Var) throws IOException {
        cVar.b();
        int i10 = 0;
        while (cVar.f()) {
            com.airbnb.lottie.model.layer.e eVarB = v.b(cVar, kVar);
            if (eVarB.f() == e.a.IMAGE) {
                i10++;
            }
            list.add(eVarB);
            i1Var.m(eVarB.d(), eVarB);
            if (i10 > 4) {
                com.airbnb.lottie.utils.d.e("You have " + i10 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        cVar.d();
    }

    private static void f(com.airbnb.lottie.parser.moshi.c cVar, List<com.airbnb.lottie.model.h> list) throws IOException {
        cVar.b();
        while (cVar.f()) {
            cVar.c();
            float fH = 0.0f;
            String strO = null;
            float fH2 = 0.0f;
            while (cVar.f()) {
                int iU = cVar.u(f70755d);
                if (iU == 0) {
                    strO = cVar.o();
                } else if (iU == 1) {
                    fH = (float) cVar.h();
                } else if (iU != 2) {
                    cVar.v();
                    cVar.x();
                } else {
                    fH2 = (float) cVar.h();
                }
            }
            cVar.e();
            list.add(new com.airbnb.lottie.model.h(strO, fH, fH2));
        }
        cVar.d();
    }
}
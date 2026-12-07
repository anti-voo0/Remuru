package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: AnimatableTransformParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70623a = c.a.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f70624b = c.a.a("k");

    private c() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean a(com.airbnb.lottie.model.animatable.e eVar) {
        if (eVar != null) {
            return eVar.c() && ((PointF) ((com.airbnb.lottie.value.a) eVar.b().get(0)).f70816b).equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean b(com.airbnb.lottie.model.animatable.m<PointF, PointF> mVar) {
        if (mVar != null) {
            return !(mVar instanceof com.airbnb.lottie.model.animatable.i) && mVar.c() && ((PointF) ((com.airbnb.lottie.value.a) mVar.b().get(0)).f70816b).equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean c(com.airbnb.lottie.model.animatable.b bVar) {
        if (bVar != null) {
            return bVar.c() && ((Float) ((com.airbnb.lottie.value.a) bVar.b().get(0)).f70816b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean d(com.airbnb.lottie.model.animatable.g gVar) {
        if (gVar != null) {
            return gVar.c() && ((com.airbnb.lottie.value.k) ((com.airbnb.lottie.value.a) gVar.b().get(0)).f70816b).a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean e(com.airbnb.lottie.model.animatable.b bVar) {
        if (bVar != null) {
            return bVar.c() && ((Float) ((com.airbnb.lottie.value.a) bVar.b().get(0)).f70816b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean f(com.airbnb.lottie.model.animatable.b bVar) {
        if (bVar != null) {
            return bVar.c() && ((Float) ((com.airbnb.lottie.value.a) bVar.b().get(0)).f70816b).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static com.airbnb.lottie.model.animatable.l g(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        com.airbnb.lottie.model.animatable.b bVarF;
        com.airbnb.lottie.k kVar2 = kVar;
        boolean z10 = cVar.r() == c.b.BEGIN_OBJECT;
        if (z10) {
            cVar.c();
        }
        com.airbnb.lottie.model.animatable.b bVar = null;
        com.airbnb.lottie.model.animatable.e eVarA = null;
        com.airbnb.lottie.model.animatable.m mVarB = null;
        com.airbnb.lottie.model.animatable.g gVarJ = null;
        com.airbnb.lottie.model.animatable.b bVarF2 = null;
        com.airbnb.lottie.model.animatable.b bVarF3 = null;
        com.airbnb.lottie.model.animatable.d dVarH = null;
        com.airbnb.lottie.model.animatable.b bVarF4 = null;
        com.airbnb.lottie.model.animatable.b bVarF5 = null;
        while (cVar.f()) {
            switch (cVar.u(f70623a)) {
                case 0:
                    cVar.c();
                    while (cVar.f()) {
                        if (cVar.u(f70624b) != 0) {
                            cVar.v();
                            cVar.x();
                        } else {
                            eVarA = a.a(cVar, kVar);
                        }
                    }
                    cVar.e();
                    kVar2 = kVar;
                    break;
                case 1:
                    mVarB = a.b(cVar, kVar);
                    kVar2 = kVar;
                    break;
                case 2:
                    gVarJ = d.j(cVar, kVar);
                    kVar2 = kVar;
                    break;
                case 3:
                    kVar2.a("Lottie doesn't support 3D layers.");
                    bVarF = d.f(cVar, kVar2, false);
                    if (!bVarF.b().isEmpty()) {
                        bVarF.b().add(new com.airbnb.lottie.value.a(kVar2, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(kVar2.f())));
                    } else if (((com.airbnb.lottie.value.a) bVarF.b().get(0)).f70816b == 0) {
                        bVarF.b().set(0, new com.airbnb.lottie.value.a(kVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(kVar.f())));
                    }
                    kVar2 = kVar;
                    bVar = bVarF;
                    break;
                case 4:
                    bVarF = d.f(cVar, kVar2, false);
                    if (!bVarF.b().isEmpty()) {
                    }
                    kVar2 = kVar;
                    bVar = bVarF;
                    break;
                case 5:
                    dVarH = d.h(cVar, kVar);
                    break;
                case 6:
                    bVarF4 = d.f(cVar, kVar2, false);
                    break;
                case 7:
                    bVarF5 = d.f(cVar, kVar2, false);
                    break;
                case 8:
                    bVarF2 = d.f(cVar, kVar2, false);
                    break;
                case 9:
                    bVarF3 = d.f(cVar, kVar2, false);
                    break;
                default:
                    cVar.v();
                    cVar.x();
                    break;
            }
        }
        if (z10) {
            cVar.e();
        }
        com.airbnb.lottie.model.animatable.e eVar = a(eVarA) ? null : eVarA;
        if (b(mVarB)) {
            mVarB = null;
        }
        return new com.airbnb.lottie.model.animatable.l(eVar, mVarB, d(gVarJ) ? null : gVarJ, c(bVar) ? null : bVar, dVarH, bVarF4, bVarF5, f(bVarF2) ? null : bVarF2, e(bVarF3) ? null : bVarF3);
    }
}
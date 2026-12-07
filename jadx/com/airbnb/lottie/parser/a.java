package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: AnimatablePathValueParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70618a = c.a.a("k", "x", "y");

    private a() {
    }

    public static com.airbnb.lottie.model.animatable.e a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (cVar.r() == c.b.BEGIN_ARRAY) {
            cVar.b();
            while (cVar.f()) {
                arrayList.add(z.a(cVar, kVar));
            }
            cVar.d();
            u.b(arrayList);
        } else {
            arrayList.add(new com.airbnb.lottie.value.a(s.e(cVar, com.airbnb.lottie.utils.j.e())));
        }
        return new com.airbnb.lottie.model.animatable.e(arrayList);
    }

    static com.airbnb.lottie.model.animatable.m<PointF, PointF> b(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        cVar.c();
        com.airbnb.lottie.model.animatable.e eVarA = null;
        com.airbnb.lottie.model.animatable.b bVarF = null;
        boolean z10 = false;
        com.airbnb.lottie.model.animatable.b bVarF2 = null;
        while (cVar.r() != c.b.END_OBJECT) {
            int iU = cVar.u(f70618a);
            if (iU == 0) {
                eVarA = a(cVar, kVar);
            } else if (iU != 1) {
                if (iU != 2) {
                    cVar.v();
                    cVar.x();
                } else if (cVar.r() == c.b.STRING) {
                    cVar.x();
                    z10 = true;
                } else {
                    bVarF = d.f(cVar, kVar, true);
                }
            } else if (cVar.r() == c.b.STRING) {
                cVar.x();
                z10 = true;
            } else {
                bVarF2 = d.f(cVar, kVar, true);
            }
        }
        cVar.e();
        if (z10) {
            kVar.a("Lottie doesn't support expressions.");
        }
        return eVarA != null ? eVarA : new com.airbnb.lottie.model.animatable.i(bVarF2, bVarF);
    }
}
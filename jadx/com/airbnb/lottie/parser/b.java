package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: AnimatableTextPropertiesParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70620a = c.a.a("a");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f70621b = c.a.a("fc", "sc", "sw", "t");

    private b() {
    }

    public static com.airbnb.lottie.model.animatable.k a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        cVar.c();
        com.airbnb.lottie.model.animatable.k kVarB = null;
        while (cVar.f()) {
            if (cVar.u(f70620a) != 0) {
                cVar.v();
                cVar.x();
            } else {
                kVarB = b(cVar, kVar);
            }
        }
        cVar.e();
        return kVarB == null ? new com.airbnb.lottie.model.animatable.k(null, null, null, null) : kVarB;
    }

    private static com.airbnb.lottie.model.animatable.k b(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        cVar.c();
        com.airbnb.lottie.model.animatable.a aVarC = null;
        com.airbnb.lottie.model.animatable.a aVarC2 = null;
        com.airbnb.lottie.model.animatable.b bVarF = null;
        com.airbnb.lottie.model.animatable.b bVarF2 = null;
        while (cVar.f()) {
            int iU = cVar.u(f70621b);
            if (iU == 0) {
                aVarC = d.c(cVar, kVar);
            } else if (iU == 1) {
                aVarC2 = d.c(cVar, kVar);
            } else if (iU == 2) {
                bVarF = d.f(cVar, kVar, true);
            } else if (iU != 3) {
                cVar.v();
                cVar.x();
            } else {
                bVarF2 = d.f(cVar, kVar, true);
            }
        }
        cVar.e();
        return new com.airbnb.lottie.model.animatable.k(aVarC, aVarC2, bVarF, bVarF2);
    }
}
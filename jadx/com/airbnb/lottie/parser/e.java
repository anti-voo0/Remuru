package com.airbnb.lottie.parser;

import androidx.annotation.q0;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: BlurEffectParser.java */
/* JADX INFO: loaded from: classes3.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70627a = c.a.a("ef");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f70628b = c.a.a("ty", "v");

    e() {
    }

    @q0
    private static com.airbnb.lottie.model.content.a a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        cVar.c();
        com.airbnb.lottie.model.content.a aVar = null;
        while (true) {
            boolean z10 = false;
            while (cVar.f()) {
                int iU = cVar.u(f70628b);
                if (iU != 0) {
                    if (iU != 1) {
                        cVar.v();
                        cVar.x();
                    } else if (z10) {
                        aVar = new com.airbnb.lottie.model.content.a(d.f(cVar, kVar, true));
                    } else {
                        cVar.x();
                    }
                } else if (cVar.i() == 0) {
                    z10 = true;
                }
            }
            cVar.e();
            return aVar;
        }
    }

    @q0
    static com.airbnb.lottie.model.content.a b(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        com.airbnb.lottie.model.content.a aVar = null;
        while (cVar.f()) {
            if (cVar.u(f70627a) != 0) {
                cVar.v();
                cVar.x();
            } else {
                cVar.b();
                while (cVar.f()) {
                    com.airbnb.lottie.model.content.a aVarA = a(cVar, kVar);
                    if (aVarA != null) {
                        aVar = aVarA;
                    }
                }
                cVar.d();
            }
        }
        return aVar;
    }
}
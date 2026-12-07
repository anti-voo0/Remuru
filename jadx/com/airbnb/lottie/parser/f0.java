package com.airbnb.lottie.parser;

import androidx.annotation.q0;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: RoundedCornersParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70631a = c.a.a("nm", "r", "hd");

    private f0() {
    }

    @q0
    static com.airbnb.lottie.model.content.m a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        boolean zG = false;
        String strO = null;
        com.airbnb.lottie.model.animatable.b bVarF = null;
        while (cVar.f()) {
            int iU = cVar.u(f70631a);
            if (iU == 0) {
                strO = cVar.o();
            } else if (iU == 1) {
                bVarF = d.f(cVar, kVar, true);
            } else if (iU != 2) {
                cVar.x();
            } else {
                zG = cVar.g();
            }
        }
        if (zG) {
            return null;
        }
        return new com.airbnb.lottie.model.content.m(strO, bVarF);
    }
}
package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: ScaleXYParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class g0 implements n0<com.airbnb.lottie.value.k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f70633a = new g0();

    private g0() {
    }

    @Override // com.airbnb.lottie.parser.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.value.k a(com.airbnb.lottie.parser.moshi.c cVar, float f10) throws IOException {
        boolean z10 = cVar.r() == c.b.BEGIN_ARRAY;
        if (z10) {
            cVar.b();
        }
        float fH = (float) cVar.h();
        float fH2 = (float) cVar.h();
        while (cVar.f()) {
            cVar.x();
        }
        if (z10) {
            cVar.d();
        }
        return new com.airbnb.lottie.value.k((fH / 100.0f) * f10, (fH2 / 100.0f) * f10);
    }
}
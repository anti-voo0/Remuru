package com.airbnb.lottie.parser;

import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: PathKeyframeParser.java */
/* JADX INFO: loaded from: classes3.dex */
class z {
    private z() {
    }

    static com.airbnb.lottie.animation.keyframe.i a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        return new com.airbnb.lottie.animation.keyframe.i(kVar, t.c(cVar, kVar, com.airbnb.lottie.utils.j.e(), a0.f70619a, cVar.r() == c.b.BEGIN_OBJECT, false));
    }
}
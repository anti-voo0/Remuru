package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: PointFParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class b0 implements n0<PointF> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b0 f70622a = new b0();

    private b0() {
    }

    @Override // com.airbnb.lottie.parser.n0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF a(com.airbnb.lottie.parser.moshi.c cVar, float f10) throws IOException {
        c.b bVarR = cVar.r();
        if (bVarR == c.b.BEGIN_ARRAY) {
            return s.e(cVar, f10);
        }
        if (bVarR == c.b.BEGIN_OBJECT) {
            return s.e(cVar, f10);
        }
        if (bVarR != c.b.NUMBER) {
            throw new IllegalArgumentException("Cannot convert json to point. Next token is " + bVarR);
        }
        PointF pointF = new PointF(((float) cVar.h()) * f10, ((float) cVar.h()) * f10);
        while (cVar.f()) {
            cVar.x();
        }
        return pointF;
    }
}
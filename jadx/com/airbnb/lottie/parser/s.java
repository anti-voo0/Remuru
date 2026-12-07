package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.PointF;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: JsonUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70740a = c.a.a("x", "y");

    /* JADX INFO: compiled from: JsonUtils.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f70741a;

        static {
            int[] iArr = new int[c.b.values().length];
            f70741a = iArr;
            try {
                iArr[c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70741a[c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f70741a[c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private s() {
    }

    private static PointF a(com.airbnb.lottie.parser.moshi.c cVar, float f10) throws IOException {
        cVar.b();
        float fH = (float) cVar.h();
        float fH2 = (float) cVar.h();
        while (cVar.r() != c.b.END_ARRAY) {
            cVar.x();
        }
        cVar.d();
        return new PointF(fH * f10, fH2 * f10);
    }

    private static PointF b(com.airbnb.lottie.parser.moshi.c cVar, float f10) throws IOException {
        float fH = (float) cVar.h();
        float fH2 = (float) cVar.h();
        while (cVar.f()) {
            cVar.x();
        }
        return new PointF(fH * f10, fH2 * f10);
    }

    private static PointF c(com.airbnb.lottie.parser.moshi.c cVar, float f10) throws IOException {
        cVar.c();
        float fG = 0.0f;
        float fG2 = 0.0f;
        while (cVar.f()) {
            int iU = cVar.u(f70740a);
            if (iU == 0) {
                fG = g(cVar);
            } else if (iU != 1) {
                cVar.v();
                cVar.x();
            } else {
                fG2 = g(cVar);
            }
        }
        cVar.e();
        return new PointF(fG * f10, fG2 * f10);
    }

    @androidx.annotation.l
    static int d(com.airbnb.lottie.parser.moshi.c cVar) throws IOException {
        cVar.b();
        int iH = (int) (cVar.h() * 255.0d);
        int iH2 = (int) (cVar.h() * 255.0d);
        int iH3 = (int) (cVar.h() * 255.0d);
        while (cVar.f()) {
            cVar.x();
        }
        cVar.d();
        return Color.argb(255, iH, iH2, iH3);
    }

    static PointF e(com.airbnb.lottie.parser.moshi.c cVar, float f10) throws IOException {
        int i10 = a.f70741a[cVar.r().ordinal()];
        if (i10 == 1) {
            return b(cVar, f10);
        }
        if (i10 == 2) {
            return a(cVar, f10);
        }
        if (i10 == 3) {
            return c(cVar, f10);
        }
        throw new IllegalArgumentException("Unknown point starts with " + cVar.r());
    }

    static List<PointF> f(com.airbnb.lottie.parser.moshi.c cVar, float f10) throws IOException {
        ArrayList arrayList = new ArrayList();
        cVar.b();
        while (cVar.r() == c.b.BEGIN_ARRAY) {
            cVar.b();
            arrayList.add(e(cVar, f10));
            cVar.d();
        }
        cVar.d();
        return arrayList;
    }

    static float g(com.airbnb.lottie.parser.moshi.c cVar) throws IOException {
        c.b bVarR = cVar.r();
        int i10 = a.f70741a[bVarR.ordinal()];
        if (i10 == 1) {
            return (float) cVar.h();
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarR);
        }
        cVar.b();
        float fH = (float) cVar.h();
        while (cVar.f()) {
            cVar.x();
        }
        cVar.d();
        return fH;
    }
}
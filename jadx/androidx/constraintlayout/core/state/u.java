package androidx.constraintlayout.core.state;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.state.t;
import java.lang.reflect.Array;

/* JADX INFO: compiled from: TransitionParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class u {
    private static int a(String str, String... strArr) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (strArr[i10].equals(str)) {
                return i10;
            }
        }
        return 0;
    }

    private static void b(androidx.constraintlayout.core.motion.utils.u uVar, int i10, String str, String... strArr) {
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (strArr[i11].equals(str)) {
                uVar.b(i10, i11);
            }
        }
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static void c(@o0 androidx.constraintlayout.core.parser.h hVar, @o0 t tVar) throws CLParsingException {
        tVar.b0();
        String strU0 = hVar.u0("pathMotionArc");
        androidx.constraintlayout.core.motion.utils.u uVar = new androidx.constraintlayout.core.motion.utils.u();
        boolean z10 = true;
        boolean z11 = false;
        if (strU0 != null) {
            switch (strU0) {
                case "startVertical":
                    uVar.b(509, 1);
                    break;
                case "startHorizontal":
                    uVar.b(509, 2);
                    break;
                case "flip":
                    uVar.b(509, 3);
                    break;
                case "none":
                    uVar.b(509, 0);
                    break;
                case "above":
                    uVar.b(509, 5);
                    break;
                case "below":
                    uVar.b(509, 4);
                    break;
            }
            z11 = true;
        }
        String strU02 = hVar.u0("interpolator");
        if (strU02 != null) {
            uVar.c(v.h.f39504o, strU02);
            z11 = true;
        }
        float fI0 = hVar.i0("staggered");
        if (Float.isNaN(fI0)) {
            z10 = z11;
        } else {
            uVar.a(v.h.f39505p, fI0);
        }
        if (z10) {
            tVar.d0(uVar);
        }
        androidx.constraintlayout.core.parser.h hVarN0 = hVar.n0("onSwipe");
        if (hVarN0 != null) {
            i(hVarN0, tVar);
        }
        g(hVar, tVar);
    }

    @Deprecated
    public static void d(androidx.constraintlayout.core.parser.h hVar, t tVar, d dVar) throws CLParsingException {
        c(hVar, tVar);
    }

    private static void e(androidx.constraintlayout.core.parser.h hVar, t tVar) throws CLParsingException {
        androidx.constraintlayout.core.parser.a aVarE0;
        androidx.constraintlayout.core.motion.b[][] bVarArr;
        androidx.constraintlayout.core.parser.h hVar2;
        int i10;
        boolean z10 = true;
        androidx.constraintlayout.core.parser.a aVarE02 = hVar.e0("target");
        if (aVarE02 == null || (aVarE0 = hVar.e0("frames")) == null) {
            return;
        }
        String strU0 = hVar.u0("transitionEasing");
        String[] strArr = {"scaleX", "scaleY", "translationX", "translationY", "translationZ", "rotationX", "rotationY", "rotationZ", "alpha"};
        int[] iArr = {311, 312, 304, 305, 306, 308, 309, 310, 303};
        boolean[] zArr = {false, false, true, true, true, false, false, false, false};
        int size = aVarE0.size();
        androidx.constraintlayout.core.motion.utils.u[] uVarArr = new androidx.constraintlayout.core.motion.utils.u[size];
        for (int i11 = 0; i11 < aVarE0.size(); i11++) {
            uVarArr[i11] = new androidx.constraintlayout.core.motion.utils.u();
        }
        int i12 = 0;
        for (int i13 = 9; i12 < i13; i13 = 9) {
            String str = strArr[i12];
            int i14 = iArr[i12];
            boolean z11 = zArr[i12];
            androidx.constraintlayout.core.parser.a aVarE03 = hVar.e0(str);
            boolean z12 = z10;
            if (aVarE03 != null && aVarE03.size() != size) {
                throw new CLParsingException(android.support.v4.media.d.a("incorrect size for ", str, " array, not matching targets array!"), hVar);
            }
            if (aVarE03 != null) {
                for (int i15 = 0; i15 < size; i15++) {
                    float fA = aVarE03.getFloat(i15);
                    if (z11) {
                        fA = tVar.f39721r.a(fA);
                    }
                    uVarArr[i15].a(i14, fA);
                }
            } else {
                float fI0 = hVar.i0(str);
                if (!Float.isNaN(fI0)) {
                    if (z11) {
                        fI0 = tVar.f39721r.a(fI0);
                    }
                    for (int i16 = 0; i16 < size; i16++) {
                        uVarArr[i16].a(i14, fI0);
                    }
                }
            }
            i12++;
            z10 = z12;
        }
        boolean z13 = z10;
        int i17 = 0;
        androidx.constraintlayout.core.parser.e eVarP0 = hVar.p0("custom");
        if (eVarP0 == null || !(eVarP0 instanceof androidx.constraintlayout.core.parser.h)) {
            bVarArr = null;
        } else {
            androidx.constraintlayout.core.parser.h hVar3 = (androidx.constraintlayout.core.parser.h) eVarP0;
            int size2 = hVar3.size();
            int size3 = aVarE0.size();
            int[] iArr2 = new int[2];
            iArr2[z13 ? 1 : 0] = size2;
            iArr2[0] = size3;
            bVarArr = (androidx.constraintlayout.core.motion.b[][]) Array.newInstance((Class<?>) androidx.constraintlayout.core.motion.b.class, iArr2);
            int i18 = 0;
            while (i18 < size2) {
                androidx.constraintlayout.core.parser.f fVar = (androidx.constraintlayout.core.parser.f) hVar3.U(i18);
                String strE = fVar.e();
                if (fVar.D0() instanceof androidx.constraintlayout.core.parser.a) {
                    androidx.constraintlayout.core.parser.a aVar = (androidx.constraintlayout.core.parser.a) fVar.D0();
                    int size4 = aVar.size();
                    if (size4 != size || size4 <= 0) {
                        hVar2 = hVar3;
                    } else {
                        int i19 = i17;
                        if (aVar.U(i19) instanceof androidx.constraintlayout.core.parser.g) {
                            int i20 = i19;
                            while (i20 < size) {
                                bVarArr[i20][i18] = new androidx.constraintlayout.core.motion.b(strE, v.b.f39384k, aVar.U(i20).l());
                                i20++;
                                hVar3 = hVar3;
                            }
                            hVar2 = hVar3;
                        } else {
                            hVar2 = hVar3;
                            int i21 = 0;
                            while (i21 < size) {
                                long jH = b.h(aVar.U(i21).e());
                                if (jH != -1) {
                                    i10 = i21;
                                    bVarArr[i21][i18] = new androidx.constraintlayout.core.motion.b(strE, v.b.f39385l, (int) jH);
                                } else {
                                    i10 = i21;
                                }
                                i21 = i10 + 1;
                            }
                        }
                    }
                } else {
                    hVar2 = hVar3;
                    androidx.constraintlayout.core.parser.e eVarD0 = fVar.D0();
                    if (eVarD0 instanceof androidx.constraintlayout.core.parser.g) {
                        float fL = eVarD0.l();
                        for (int i22 = 0; i22 < size; i22++) {
                            bVarArr[i22][i18] = new androidx.constraintlayout.core.motion.b(strE, v.b.f39384k, fL);
                        }
                    } else {
                        long jH2 = b.h(eVarD0.e());
                        if (jH2 != -1) {
                            int i23 = 0;
                            while (i23 < size) {
                                bVarArr[i23][i18] = new androidx.constraintlayout.core.motion.b(strE, v.b.f39385l, (int) jH2);
                                i23++;
                                size2 = size2;
                                jH2 = jH2;
                            }
                        }
                    }
                }
                i18++;
                size2 = size2;
                hVar3 = hVar2;
                i17 = 0;
            }
        }
        String strU02 = hVar.u0("curveFit");
        for (int i24 = 0; i24 < aVarE02.size(); i24++) {
            for (int i25 = 0; i25 < size; i25++) {
                String strQ0 = aVarE02.q0(i24);
                androidx.constraintlayout.core.motion.utils.u uVar = uVarArr[i25];
                if (strU02 != null) {
                    uVar.b(v.g.f39486p, a(strU02, "spline", "linear"));
                }
                uVar.e(501, strU0);
                uVar.b(100, aVarE0.getInt(i25));
                tVar.q(strQ0, uVar, bVarArr != null ? bVarArr[i25] : null);
            }
        }
    }

    private static void f(androidx.constraintlayout.core.parser.h hVar, t tVar) throws CLParsingException {
        androidx.constraintlayout.core.parser.a aVarA0 = hVar.a0("target");
        androidx.constraintlayout.core.parser.a aVarA02 = hVar.a0("frames");
        String strU0 = hVar.u0("transitionEasing");
        String[] strArr = {"scaleX", "scaleY", "translationX", "translationY", "translationZ", "rotationX", "rotationY", "rotationZ", "alpha", "period", "offset", "phase"};
        int[] iArr = {311, 312, 304, 305, 306, 308, 309, 310, 403, 423, 424, v.c.f39412w};
        int[] iArr2 = {0, 0, 1, 1, 1, 0, 0, 0, 0, 0, 2, 0};
        int size = aVarA02.size();
        androidx.constraintlayout.core.motion.utils.u[] uVarArr = new androidx.constraintlayout.core.motion.utils.u[size];
        for (int i10 = 0; i10 < size; i10++) {
            uVarArr[i10] = new androidx.constraintlayout.core.motion.utils.u();
        }
        boolean z10 = false;
        for (int i11 = 0; i11 < 12; i11++) {
            if (hVar.v0(strArr[i11]) && iArr2[i11] == 1) {
                z10 = true;
            }
        }
        int i12 = 0;
        for (int i13 = 12; i12 < i13; i13 = 12) {
            String str = strArr[i12];
            int i14 = iArr[i12];
            int i15 = iArr2[i12];
            androidx.constraintlayout.core.parser.a aVarE0 = hVar.e0(str);
            String[] strArr2 = strArr;
            if (aVarE0 != null && aVarE0.size() != size) {
                throw new CLParsingException("incorrect size for $attrName array, not matching targets array!", hVar);
            }
            if (aVarE0 != null) {
                int i16 = 0;
                while (i16 < size) {
                    float fA = aVarE0.getFloat(i16);
                    int i17 = i16;
                    if (i15 == 1) {
                        fA = tVar.f39721r.a(fA);
                    } else if (i15 == 2 && z10) {
                        fA = tVar.f39721r.a(fA);
                    }
                    uVarArr[i17].a(i14, fA);
                    i16 = i17 + 1;
                }
            } else {
                float fI0 = hVar.i0(str);
                if (Float.isNaN(fI0)) {
                    i12++;
                    strArr = strArr2;
                } else {
                    if (i15 == 1) {
                        fI0 = tVar.f39721r.a(fI0);
                    } else if (i15 == 2 && z10) {
                        fI0 = tVar.f39721r.a(fI0);
                    }
                    for (int i18 = 0; i18 < size; i18++) {
                        uVarArr[i18].a(i14, fI0);
                    }
                }
            }
            i12++;
            strArr = strArr2;
        }
        String strU02 = hVar.u0("curveFit");
        String strU03 = hVar.u0("easing");
        String strU04 = hVar.u0("waveShape");
        String strU05 = hVar.u0("customWave");
        for (int i19 = 0; i19 < aVarA0.size(); i19++) {
            for (int i20 = 0; i20 < size; i20++) {
                String strQ0 = aVarA0.q0(i19);
                androidx.constraintlayout.core.motion.utils.u uVar = uVarArr[i20];
                if (strU02 != null) {
                    if (strU02.equals("linear")) {
                        uVar.b(401, 1);
                    } else if (strU02.equals("spline")) {
                        uVar.b(401, 0);
                    }
                }
                uVar.e(501, strU0);
                if (strU03 != null) {
                    uVar.c(420, strU03);
                }
                if (strU04 != null) {
                    uVar.c(421, strU04);
                }
                if (strU05 != null) {
                    uVar.c(422, strU05);
                }
                uVar.b(100, aVarA02.getInt(i20));
                tVar.r(strQ0, uVar);
            }
        }
    }

    public static void g(androidx.constraintlayout.core.parser.h hVar, t tVar) throws CLParsingException {
        androidx.constraintlayout.core.parser.h hVarN0 = hVar.n0("KeyFrames");
        if (hVarN0 == null) {
            return;
        }
        androidx.constraintlayout.core.parser.a aVarE0 = hVarN0.e0("KeyPositions");
        if (aVarE0 != null) {
            for (int i10 = 0; i10 < aVarE0.size(); i10++) {
                androidx.constraintlayout.core.parser.e eVarU = aVarE0.U(i10);
                if (eVarU instanceof androidx.constraintlayout.core.parser.h) {
                    h((androidx.constraintlayout.core.parser.h) eVarU, tVar);
                }
            }
        }
        androidx.constraintlayout.core.parser.a aVarE02 = hVarN0.e0("KeyAttributes");
        if (aVarE02 != null) {
            for (int i11 = 0; i11 < aVarE02.size(); i11++) {
                androidx.constraintlayout.core.parser.e eVarU2 = aVarE02.U(i11);
                if (eVarU2 instanceof androidx.constraintlayout.core.parser.h) {
                    e((androidx.constraintlayout.core.parser.h) eVarU2, tVar);
                }
            }
        }
        androidx.constraintlayout.core.parser.a aVarE03 = hVarN0.e0("KeyCycles");
        if (aVarE03 != null) {
            for (int i12 = 0; i12 < aVarE03.size(); i12++) {
                androidx.constraintlayout.core.parser.e eVarU3 = aVarE03.U(i12);
                if (eVarU3 instanceof androidx.constraintlayout.core.parser.h) {
                    f((androidx.constraintlayout.core.parser.h) eVarU3, tVar);
                }
            }
        }
    }

    private static void h(androidx.constraintlayout.core.parser.h hVar, t tVar) throws CLParsingException {
        androidx.constraintlayout.core.motion.utils.u uVar = new androidx.constraintlayout.core.motion.utils.u();
        androidx.constraintlayout.core.parser.a aVarA0 = hVar.a0("target");
        androidx.constraintlayout.core.parser.a aVarA02 = hVar.a0("frames");
        androidx.constraintlayout.core.parser.a aVarE0 = hVar.e0("percentX");
        androidx.constraintlayout.core.parser.a aVarE02 = hVar.e0("percentY");
        androidx.constraintlayout.core.parser.a aVarE03 = hVar.e0("percentWidth");
        androidx.constraintlayout.core.parser.a aVarE04 = hVar.e0("percentHeight");
        String strU0 = hVar.u0("pathMotionArc");
        String strU02 = hVar.u0("transitionEasing");
        String strU03 = hVar.u0("curveFit");
        String strU04 = hVar.u0("type");
        if (strU04 == null) {
            strU04 = "parentRelative";
        }
        if (aVarE0 == null || aVarA02.size() == aVarE0.size()) {
            if (aVarE02 == null || aVarA02.size() == aVarE02.size()) {
                int i10 = 0;
                while (i10 < aVarA0.size()) {
                    String strQ0 = aVarA0.q0(i10);
                    int iA = a(strU04, "deltaRelative", "pathRelative", "parentRelative");
                    uVar.h();
                    uVar.b(v.g.f39488r, iA);
                    if (strU03 != null) {
                        b(uVar, v.g.f39486p, strU03, "spline", "linear");
                    }
                    uVar.e(501, strU02);
                    if (strU0 != null) {
                        b(uVar, 509, strU0, "none", "startVertical", "startHorizontal", "flip", "below", "above");
                    }
                    int i11 = 0;
                    while (i11 < aVarA02.size()) {
                        uVar.b(100, aVarA02.getInt(i11));
                        j(uVar, v.g.f39484n, aVarE0, i11);
                        j(uVar, 507, aVarE02, i11);
                        j(uVar, 503, aVarE03, i11);
                        j(uVar, 504, aVarE04, i11);
                        tVar.t(strQ0, uVar);
                        i11++;
                        strU04 = strU04;
                    }
                    i10++;
                    strU04 = strU04;
                }
            }
        }
    }

    private static void i(androidx.constraintlayout.core.parser.c cVar, t tVar) {
        String strU0 = cVar.u0("anchor");
        int iA = a(cVar.u0("side"), t.b.B);
        int iA2 = a(cVar.u0("direction"), t.b.L);
        float fI0 = cVar.i0("scale");
        float fI02 = cVar.i0("threshold");
        float fI03 = cVar.i0("maxVelocity");
        float fI04 = cVar.i0("maxAccel");
        String strU02 = cVar.u0("limitBounds");
        int iA3 = a(cVar.u0("mode"), t.b.O);
        int iA4 = a(cVar.u0("touchUp"), t.b.X);
        float fI05 = cVar.i0("springMass");
        float fI06 = cVar.i0("springStiffness");
        float fI07 = cVar.i0("springDamping");
        float fI08 = cVar.i0("stopThreshold");
        int iA5 = a(cVar.u0("springBoundary"), t.b.f39736c0);
        String strU03 = cVar.u0("around");
        t.b bVarY = tVar.y();
        bVarY.f39744a = strU0;
        bVarY.j(iA);
        bVarY.l(iA2);
        bVarY.m(fI0);
        bVarY.n(fI02);
        bVarY.q(fI03);
        bVarY.p(fI04);
        bVarY.f39748e = strU02;
        bVarY.k(iA3);
        bVarY.r(iA4);
        bVarY.v(fI05);
        bVarY.w(fI06);
        bVarY.u(fI07);
        bVarY.x(fI08);
        bVarY.t(iA5);
        bVarY.s(strU03);
    }

    private static void j(androidx.constraintlayout.core.motion.utils.u uVar, int i10, androidx.constraintlayout.core.parser.a aVar, int i11) throws CLParsingException {
        if (aVar != null) {
            uVar.a(i10, aVar.getFloat(i11));
        }
    }
}
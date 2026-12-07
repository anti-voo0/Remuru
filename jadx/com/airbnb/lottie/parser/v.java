package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.model.layer.e;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LayerParser.java */
/* JADX INFO: loaded from: classes3.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70748a = c.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f70749b = c.a.a("d", "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c.a f70750c = c.a.a("ty", "nm");

    /* JADX INFO: compiled from: LayerParser.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f70751a;

        static {
            int[] iArr = new int[e.b.values().length];
            f70751a = iArr;
            try {
                iArr[e.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f70751a[e.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private v() {
    }

    public static com.airbnb.lottie.model.layer.e a(com.airbnb.lottie.k kVar) {
        Rect rectB = kVar.b();
        List list = Collections.EMPTY_LIST;
        return new com.airbnb.lottie.model.layer.e(list, kVar, "__container", -1L, e.a.PRE_COMP, -1L, null, list, new com.airbnb.lottie.model.animatable.l(), 0, 0, 0, 0.0f, 0.0f, rectB.width(), rectB.height(), null, null, list, e.b.NONE, null, false, null, null);
    }

    public static com.airbnb.lottie.model.layer.e b(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        Float f10;
        e.b bVar = e.b.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        cVar.c();
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        e.b bVar2 = bVar;
        com.airbnb.lottie.model.animatable.l lVarG = null;
        com.airbnb.lottie.model.animatable.j jVarD = null;
        com.airbnb.lottie.model.animatable.k kVarA = null;
        com.airbnb.lottie.model.animatable.b bVarF = null;
        com.airbnb.lottie.model.content.a aVarB = null;
        j jVarB = null;
        float fH = 0.0f;
        float f11 = 0.0f;
        float fH2 = 0.0f;
        float fH3 = 0.0f;
        float fH4 = 0.0f;
        long jI = 0;
        int iE = 0;
        int iE2 = 0;
        int color = 0;
        boolean zG = false;
        long jI2 = -1;
        float fH5 = 1.0f;
        String strO = "UNSET";
        String strO2 = null;
        String strO3 = null;
        e.a aVar = null;
        while (cVar.f()) {
            switch (cVar.u(f70748a)) {
                case 0:
                    strO = cVar.o();
                    break;
                case 1:
                    jI = cVar.i();
                    break;
                case 2:
                    strO2 = cVar.o();
                    break;
                case 3:
                    int i10 = cVar.i();
                    aVar = e.a.UNKNOWN;
                    if (i10 < aVar.ordinal()) {
                        aVar = e.a.values()[i10];
                    }
                    break;
                case 4:
                    jI2 = cVar.i();
                    break;
                case 5:
                    iE = (int) (com.airbnb.lottie.utils.j.e() * cVar.i());
                    break;
                case 6:
                    iE2 = (int) (com.airbnb.lottie.utils.j.e() * cVar.i());
                    break;
                case 7:
                    color = Color.parseColor(cVar.o());
                    break;
                case 8:
                    lVarG = c.g(cVar, kVar);
                    break;
                case 9:
                    int i11 = cVar.i();
                    if (i11 < e.b.values().length) {
                        bVar2 = e.b.values()[i11];
                        int i12 = a.f70751a[bVar2.ordinal()];
                        if (i12 == 1) {
                            kVar.a("Unsupported matte type: Luma");
                        } else if (i12 == 2) {
                            kVar.a("Unsupported matte type: Luma Inverted");
                        }
                        kVar.v(1);
                    } else {
                        kVar.a("Unsupported matte type: " + i11);
                    }
                    break;
                case 10:
                    cVar.b();
                    while (cVar.f()) {
                        arrayList.add(x.a(cVar, kVar));
                    }
                    kVar.v(arrayList.size());
                    cVar.d();
                    break;
                case 11:
                    cVar.b();
                    while (cVar.f()) {
                        com.airbnb.lottie.model.content.c cVarA = h.a(cVar, kVar);
                        if (cVarA != null) {
                            arrayList2.add(cVarA);
                        }
                    }
                    cVar.d();
                    break;
                case 12:
                    cVar.c();
                    while (cVar.f()) {
                        int iU = cVar.u(f70749b);
                        if (iU == 0) {
                            jVarD = d.d(cVar, kVar);
                        } else if (iU != 1) {
                            cVar.v();
                            cVar.x();
                        } else {
                            cVar.b();
                            if (cVar.f()) {
                                kVarA = b.a(cVar, kVar);
                            }
                            while (cVar.f()) {
                                cVar.x();
                            }
                            cVar.d();
                        }
                    }
                    cVar.e();
                    break;
                case 13:
                    cVar.b();
                    ArrayList arrayList3 = new ArrayList();
                    while (cVar.f()) {
                        cVar.c();
                        while (cVar.f()) {
                            int iU2 = cVar.u(f70750c);
                            if (iU2 == 0) {
                                int i13 = cVar.i();
                                if (i13 == 29) {
                                    aVarB = e.b(cVar, kVar);
                                } else if (i13 == 25) {
                                    jVarB = new k().b(cVar, kVar);
                                }
                            } else if (iU2 != 1) {
                                cVar.v();
                                cVar.x();
                            } else {
                                arrayList3.add(cVar.o());
                            }
                        }
                        cVar.e();
                    }
                    cVar.d();
                    kVar.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    break;
                case 14:
                    fH5 = (float) cVar.h();
                    break;
                case 15:
                    fH4 = (float) cVar.h();
                    break;
                case 16:
                    fH2 = (float) (cVar.h() * ((double) com.airbnb.lottie.utils.j.e()));
                    break;
                case 17:
                    fH3 = (float) (cVar.h() * ((double) com.airbnb.lottie.utils.j.e()));
                    break;
                case 18:
                    fH = (float) cVar.h();
                    break;
                case 19:
                    f11 = (float) cVar.h();
                    break;
                case 20:
                    bVarF = d.f(cVar, kVar, false);
                    break;
                case 21:
                    strO3 = cVar.o();
                    break;
                case 22:
                    zG = cVar.g();
                    break;
                default:
                    cVar.v();
                    cVar.x();
                    break;
            }
        }
        cVar.e();
        ArrayList arrayList4 = new ArrayList();
        if (fH > 0.0f) {
            f10 = fValueOf;
            arrayList4.add(new com.airbnb.lottie.value.a(kVar, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fH)));
        } else {
            f10 = fValueOf;
        }
        if (f11 <= 0.0f) {
            f11 = kVar.f();
        }
        arrayList4.add(new com.airbnb.lottie.value.a(kVar, fValueOf2, fValueOf2, null, fH, Float.valueOf(f11)));
        arrayList4.add(new com.airbnb.lottie.value.a(kVar, f10, f10, null, f11, Float.valueOf(Float.MAX_VALUE)));
        if (strO.endsWith(".ai") || "ai".equals(strO3)) {
            kVar.a("Convert your Illustrator layers to shape layers.");
        }
        return new com.airbnb.lottie.model.layer.e(arrayList2, kVar, strO, jI, aVar, jI2, strO2, arrayList, lVarG, iE, iE2, color, fH5, fH4, fH2, fH3, jVarD, kVarA, arrayList4, bVar2, bVarF, zG, aVarB, jVarB);
    }
}
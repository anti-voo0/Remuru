package com.airbnb.lottie.parser;

import androidx.annotation.q0;
import com.airbnb.lottie.parser.moshi.c;
import java.io.IOException;

/* JADX INFO: compiled from: ContentModelParser.java */
/* JADX INFO: loaded from: classes3.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c.a f70634a = c.a.a("ty", "d");

    private h() {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @q0
    static com.airbnb.lottie.model.content.c a(com.airbnb.lottie.parser.moshi.c cVar, com.airbnb.lottie.k kVar) throws IOException {
        com.airbnb.lottie.model.content.c cVarA;
        String strO;
        byte b10 = 1;
        cVar.c();
        int i10 = 2;
        while (true) {
            cVarA = null;
            if (!cVar.f()) {
                strO = null;
                break;
            }
            int iU = cVar.u(f70634a);
            if (iU == 0) {
                strO = cVar.o();
                break;
            }
            if (iU != 1) {
                cVar.v();
                cVar.x();
            } else {
                i10 = cVar.i();
            }
        }
        if (strO == null) {
            return null;
        }
        switch (strO.hashCode()) {
            case 3239:
                b10 = !strO.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                if (!strO.equals("fl")) {
                    b10 = -1;
                }
                break;
            case 3295:
                b10 = !strO.equals("gf") ? (byte) -1 : (byte) 2;
                break;
            case 3307:
                b10 = !strO.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b10 = !strO.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b10 = !strO.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b10 = !strO.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b10 = !strO.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b10 = !strO.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b10 = !strO.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b10 = !strO.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b10 = !strO.equals("st") ? (byte) -1 : com.google.common.base.c.f81822m;
                break;
            case 3705:
                b10 = !strO.equals("tm") ? (byte) -1 : com.google.common.base.c.f81823n;
                break;
            case 3710:
                b10 = !strO.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                cVarA = f.a(cVar, kVar, i10);
                break;
            case 1:
                cVarA = i0.a(cVar, kVar);
                break;
            case 2:
                cVarA = p.a(cVar, kVar);
                break;
            case 3:
                cVarA = j0.a(cVar, kVar);
                break;
            case 4:
                cVarA = q.a(cVar, kVar);
                break;
            case 5:
                cVarA = y.a(cVar);
                kVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                cVarA = d0.a(cVar, kVar);
                break;
            case 7:
                cVarA = f0.a(cVar, kVar);
                break;
            case 8:
                cVarA = e0.a(cVar, kVar);
                break;
            case 9:
                cVarA = k0.a(cVar, kVar);
                break;
            case 10:
                cVarA = c0.a(cVar, kVar, i10);
                break;
            case 11:
                cVarA = l0.a(cVar, kVar);
                break;
            case 12:
                cVarA = m0.a(cVar, kVar);
                break;
            case 13:
                cVarA = c.g(cVar, kVar);
                break;
            default:
                com.airbnb.lottie.utils.d.e("Unknown shape type ".concat(strO));
                break;
        }
        while (cVar.f()) {
            cVar.x();
        }
        cVar.e();
        return cVarA;
    }
}
package com.google.zxing;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: ResultPoint.java */
/* JADX INFO: loaded from: classes5.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f91012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f91013b;

    public p(float f10, float f11) {
        this.f91012a = f10;
        this.f91013b = f11;
    }

    private static float a(p pVar, p pVar2, p pVar3) {
        float f10 = pVar2.f91012a;
        float f11 = pVar2.f91013b;
        return ((pVar.f91013b - f11) * (pVar3.f91012a - f10)) - ((pVar.f91012a - f10) * (pVar3.f91013b - f11));
    }

    public static float b(p pVar, p pVar2) {
        return h7.a.a(pVar.f91012a, pVar.f91013b, pVar2.f91012a, pVar2.f91013b);
    }

    public static void e(p[] pVarArr) {
        p pVar;
        p pVar2;
        p pVar3;
        float fB = b(pVarArr[0], pVarArr[1]);
        float fB2 = b(pVarArr[1], pVarArr[2]);
        float fB3 = b(pVarArr[0], pVarArr[2]);
        if (fB2 >= fB && fB2 >= fB3) {
            pVar = pVarArr[0];
            pVar2 = pVarArr[1];
            pVar3 = pVarArr[2];
        } else if (fB3 < fB2 || fB3 < fB) {
            pVar = pVarArr[2];
            pVar2 = pVarArr[0];
            pVar3 = pVarArr[1];
        } else {
            pVar = pVarArr[1];
            pVar2 = pVarArr[0];
            pVar3 = pVarArr[2];
        }
        if (a(pVar2, pVar, pVar3) < 0.0f) {
            p pVar4 = pVar3;
            pVar3 = pVar2;
            pVar2 = pVar4;
        }
        pVarArr[0] = pVar2;
        pVarArr[1] = pVar;
        pVarArr[2] = pVar3;
    }

    public final float c() {
        return this.f91012a;
    }

    public final float d() {
        return this.f91013b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f91012a == pVar.f91012a && this.f91013b == pVar.f91013b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f91013b) + (Float.floatToIntBits(this.f91012a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f91012a);
        sb2.append(StringUtil.COMMA);
        return androidx.compose.animation.e.a(sb2, this.f91013b, ')');
    }
}
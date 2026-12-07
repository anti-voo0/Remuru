package com.airbnb.lottie.animation.content;

import android.graphics.PointF;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.airbnb.lottie.animation.keyframe.a;
import com.airbnb.lottie.w0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: RoundedCornersContent.java */
/* JADX INFO: loaded from: classes3.dex */
public class r implements t, a.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f69876e = 0.5519f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w0 f69877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.airbnb.lottie.animation.keyframe.a<Float, Float> f69879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.model.content.n f69880d;

    public r(w0 w0Var, com.airbnb.lottie.model.layer.b bVar, com.airbnb.lottie.model.content.m mVar) {
        this.f69877a = w0Var;
        this.f69878b = mVar.c();
        com.airbnb.lottie.animation.keyframe.a<Float, Float> aVarA = mVar.b().a();
        this.f69879c = aVarA;
        bVar.i(aVarA);
        aVarA.a(this);
    }

    private static int b(int i10, int i11) {
        int i12 = i10 / i11;
        return ((i10 ^ i11) >= 0 || i11 * i12 == i10) ? i12 : i12 - 1;
    }

    private static int g(int i10, int i11) {
        return i10 - (b(i10, i11) * i11);
    }

    @o0
    private com.airbnb.lottie.model.content.n i(com.airbnb.lottie.model.content.n nVar) {
        List<com.airbnb.lottie.model.a> listA = nVar.a();
        boolean zD = nVar.d();
        int size = listA.size() - 1;
        int i10 = 0;
        while (size >= 0) {
            com.airbnb.lottie.model.a aVar = listA.get(size);
            com.airbnb.lottie.model.a aVar2 = listA.get(g(size - 1, listA.size()));
            PointF pointFC = (size != 0 || zD) ? aVar2.c() : nVar.b();
            i10 = (((size != 0 || zD) ? aVar2.b() : pointFC).equals(pointFC) && aVar.a().equals(pointFC) && !(!nVar.d() && size == 0 && size == listA.size() - 1)) ? i10 + 2 : i10 + 1;
            size--;
        }
        com.airbnb.lottie.model.content.n nVar2 = this.f69880d;
        if (nVar2 == null || nVar2.a().size() != i10) {
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new com.airbnb.lottie.model.a());
            }
            this.f69880d = new com.airbnb.lottie.model.content.n(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f69880d.e(zD);
        return this.f69880d;
    }

    @Override // com.airbnb.lottie.animation.keyframe.a.b
    public void d() {
        this.f69877a.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.c
    public void e(List<c> list, List<c> list2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    @Override // com.airbnb.lottie.animation.content.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public com.airbnb.lottie.model.content.n f(com.airbnb.lottie.model.content.n nVar) {
        boolean z10;
        List<com.airbnb.lottie.model.a> list;
        List<com.airbnb.lottie.model.a> listA = nVar.a();
        if (listA.size() > 2) {
            float fFloatValue = this.f69879c.h().floatValue();
            if (fFloatValue != 0.0f) {
                com.airbnb.lottie.model.content.n nVarI = i(nVar);
                nVarI.f(nVar.b().x, nVar.b().y);
                List<com.airbnb.lottie.model.a> listA2 = nVarI.a();
                boolean zD = nVar.d();
                int i10 = 0;
                int i11 = 0;
                while (i10 < listA.size()) {
                    com.airbnb.lottie.model.a aVar = listA.get(i10);
                    com.airbnb.lottie.model.a aVar2 = listA.get(g(i10 - 1, listA.size()));
                    com.airbnb.lottie.model.a aVar3 = listA.get(g(i10 - 2, listA.size()));
                    PointF pointFC = (i10 != 0 || zD) ? aVar2.c() : nVar.b();
                    PointF pointFB = (i10 != 0 || zD) ? aVar2.b() : pointFC;
                    PointF pointFA = aVar.a();
                    PointF pointFC2 = aVar3.c();
                    PointF pointFC3 = aVar.c();
                    if (nVar.d() || i10 != 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                        if (i10 != listA.size() - 1) {
                        }
                    }
                    if (pointFB.equals(pointFC) && pointFA.equals(pointFC) && !z10) {
                        float f10 = pointFC.x;
                        float f11 = f10 - pointFC2.x;
                        float f12 = pointFC.y;
                        float f13 = f12 - pointFC2.y;
                        float f14 = pointFC3.x - f10;
                        float f15 = pointFC3.y - f12;
                        list = listA;
                        float fHypot = (float) Math.hypot(f11, f13);
                        float fHypot2 = (float) Math.hypot(f14, f15);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f16 = pointFC.x;
                        float fA = androidx.appcompat.graphics.drawable.d.a(pointFC2.x, f16, fMin, f16);
                        float f17 = pointFC.y;
                        float fA2 = androidx.appcompat.graphics.drawable.d.a(pointFC2.y, f17, fMin, f17);
                        float fA3 = androidx.appcompat.graphics.drawable.d.a(pointFC3.x, f16, fMin2, f16);
                        float fA4 = androidx.appcompat.graphics.drawable.d.a(pointFC3.y, f17, fMin2, f17);
                        float f18 = fA - ((fA - f16) * f69876e);
                        float f19 = fA2 - ((fA2 - f17) * f69876e);
                        float f20 = fA3 - ((fA3 - f16) * f69876e);
                        float f21 = fA4 - ((fA4 - f17) * f69876e);
                        com.airbnb.lottie.model.a aVar4 = listA2.get(g(i11 - 1, listA2.size()));
                        com.airbnb.lottie.model.a aVar5 = listA2.get(i11);
                        aVar4.e(fA, fA2);
                        aVar4.g(fA, fA2);
                        if (i10 == 0) {
                            nVarI.f(fA, fA2);
                        }
                        aVar5.d(f18, f19);
                        com.airbnb.lottie.model.a aVar6 = listA2.get(i11 + 1);
                        aVar5.e(f20, f21);
                        aVar5.g(fA3, fA4);
                        aVar6.d(fA3, fA4);
                        i11 += 2;
                    } else {
                        list = listA;
                        com.airbnb.lottie.model.a aVar7 = listA2.get(g(i11 - 1, listA2.size()));
                        com.airbnb.lottie.model.a aVar8 = listA2.get(i11);
                        aVar7.e(aVar2.b().x, aVar2.b().y);
                        aVar7.g(aVar2.c().x, aVar2.c().y);
                        aVar8.d(aVar.a().x, aVar.a().y);
                        i11++;
                    }
                    i10++;
                    listA = list;
                }
                return nVarI;
            }
        }
        return nVar;
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69878b;
    }

    public com.airbnb.lottie.animation.keyframe.a<Float, Float> h() {
        return this.f69879c;
    }
}
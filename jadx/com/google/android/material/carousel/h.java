package com.google.android.material.carousel;

import android.content.Context;
import androidx.annotation.o0;
import com.google.android.material.carousel.k;
import k5.a;

/* JADX INFO: compiled from: CarouselStrategyHelper.java */
/* JADX INFO: loaded from: classes4.dex */
final class h {
    private h() {
    }

    static float a(float f10, float f11, int i10) {
        return (Math.max(0, i10 - 1) * f11) + f10;
    }

    static float b(float f10, float f11, int i10) {
        return i10 > 0 ? (f11 / 2.0f) + f10 : f10;
    }

    static k c(@o0 Context context, float f10, int i10, @o0 a aVar) {
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float fMin = Math.min(f(context) + f10, aVar.f78466f);
        float f16 = fMin / 2.0f;
        float f17 = 0.0f - f16;
        float fB = b(0.0f, aVar.f78462b, aVar.f78463c);
        float fJ = j(0.0f, a(fB, aVar.f78462b, (int) Math.floor(aVar.f78463c / 2.0f)), aVar.f78462b, aVar.f78463c);
        float fB2 = b(fJ, aVar.f78465e, aVar.f78464d);
        float fJ2 = j(fJ, a(fB2, aVar.f78465e, (int) Math.floor(aVar.f78464d / 2.0f)), aVar.f78465e, aVar.f78464d);
        float fB3 = b(fJ2, aVar.f78466f, aVar.f78467g);
        float fJ3 = j(fJ2, a(fB3, aVar.f78466f, aVar.f78467g), aVar.f78466f, aVar.f78467g);
        float fB4 = b(fJ3, aVar.f78465e, aVar.f78464d);
        float fB5 = b(j(fJ3, a(fB4, aVar.f78465e, (int) Math.ceil(aVar.f78464d / 2.0f)), aVar.f78465e, aVar.f78464d), aVar.f78462b, aVar.f78463c);
        float f18 = f16 + i10;
        float fB6 = g.b(fMin, aVar.f78466f, f10);
        float fB7 = g.b(aVar.f78462b, aVar.f78466f, f10);
        float fB8 = g.b(aVar.f78465e, aVar.f78466f, f10);
        k.b bVar = new k.b(aVar.f78466f, i10);
        bVar.d(f17, fB6, fMin, false, true);
        if (aVar.f78463c > 0) {
            f12 = fB3;
            float f19 = aVar.f78462b;
            int iFloor = (int) Math.floor(r0 / 2.0f);
            f13 = fB4;
            f11 = fB2;
            bVar.h(fB, fB7, f19, iFloor, false);
            bVar = bVar;
            f14 = fB7;
        } else {
            f11 = fB2;
            f12 = fB3;
            f13 = fB4;
            f14 = fB7;
        }
        if (aVar.f78464d > 0) {
            k.b bVar2 = bVar;
            bVar2.h(f11, fB8, aVar.f78465e, (int) Math.floor(r9 / 2.0f), false);
            bVar = bVar2;
            f15 = fB8;
        } else {
            f15 = fB8;
        }
        k.b bVar3 = bVar;
        bVar3.h(f12, 0.0f, aVar.f78466f, aVar.f78467g, true);
        k.b bVar4 = bVar3;
        if (aVar.f78464d > 0) {
            bVar4.h(f13, f15, aVar.f78465e, (int) Math.ceil(r1 / 2.0f), false);
            bVar4 = bVar4;
        }
        if (aVar.f78463c > 0) {
            bVar4.h(fB5, f14, aVar.f78462b, (int) Math.ceil(r0 / 2.0f), false);
        }
        bVar4.a(f18, fB6, fMin);
        return bVar4.i();
    }

    static k d(@o0 Context context, float f10, int i10, @o0 a aVar, int i11) {
        return i11 == 1 ? c(context, f10, i10, aVar) : e(context, f10, i10, aVar);
    }

    static k e(@o0 Context context, float f10, int i10, @o0 a aVar) {
        float fMin = Math.min(f(context) + f10, aVar.f78466f);
        float f11 = fMin / 2.0f;
        float fB = b(0.0f, aVar.f78466f, aVar.f78467g);
        float fJ = j(0.0f, a(fB, aVar.f78466f, aVar.f78467g), aVar.f78466f, aVar.f78467g);
        float fB2 = b(fJ, aVar.f78465e, aVar.f78464d);
        float fB3 = b(j(fJ, fB2, aVar.f78465e, aVar.f78464d), aVar.f78462b, aVar.f78463c);
        float f12 = i10 + f11;
        float fB4 = g.b(fMin, aVar.f78466f, f10);
        float fB5 = g.b(aVar.f78462b, aVar.f78466f, f10);
        float fB6 = g.b(aVar.f78465e, aVar.f78466f, f10);
        k.b bVar = new k.b(aVar.f78466f, i10);
        bVar.d(0.0f - f11, fB4, fMin, false, true);
        bVar.h(fB, 0.0f, aVar.f78466f, aVar.f78467g, true);
        if (aVar.f78464d > 0) {
            bVar.b(fB2, fB6, aVar.f78465e);
        }
        int i11 = aVar.f78463c;
        if (i11 > 0) {
            bVar.h(fB3, fB5, aVar.f78462b, i11, false);
        }
        bVar.a(f12, fB4, fMin);
        return bVar.i();
    }

    static float f(@o0 Context context) {
        return context.getResources().getDimension(a.f.I1);
    }

    static float g(@o0 Context context) {
        return context.getResources().getDimension(a.f.K1);
    }

    static float h(@o0 Context context) {
        return context.getResources().getDimension(a.f.L1);
    }

    static int i(int[] iArr) {
        int i10 = Integer.MIN_VALUE;
        for (int i11 : iArr) {
            if (i11 > i10) {
                i10 = i11;
            }
        }
        return i10;
    }

    static float j(float f10, float f11, float f12, int i10) {
        return i10 > 0 ? (f12 / 2.0f) + f11 : f10;
    }
}
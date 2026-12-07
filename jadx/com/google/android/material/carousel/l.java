package com.google.android.material.carousel;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.compose.runtime.l2;
import com.google.android.material.carousel.g;
import com.google.android.material.carousel.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: KeylineStateList.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f78510h = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f78511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<k> f78512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<k> f78513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f78514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float[] f78515e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f78516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f78517g;

    /* JADX INFO: compiled from: KeylineStateList.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f78518a;

        static {
            int[] iArr = new int[g.a.values().length];
            f78518a = iArr;
            try {
                iArr[g.a.CONTAINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private l(@o0 k kVar, List<k> list, List<k> list2) {
        this.f78511a = kVar;
        this.f78512b = Collections.unmodifiableList(list);
        this.f78513c = Collections.unmodifiableList(list2);
        float f10 = ((k) androidx.appcompat.view.menu.d.a(list, 1)).d().f78502a - kVar.d().f78502a;
        this.f78516f = f10;
        float f11 = kVar.k().f78502a - ((k) androidx.appcompat.view.menu.d.a(list2, 1)).k().f78502a;
        this.f78517g = f11;
        this.f78514d = m(f10, list, true);
        this.f78515e = m(f11, list2, false);
    }

    private k a(List<k> list, float f10, float[] fArr) {
        float[] fArrO = o(list, f10, fArr);
        return fArrO[0] >= 0.5f ? list.get((int) fArrO[2]) : list.get((int) fArrO[1]);
    }

    private static int b(k kVar, float f10) {
        for (int iJ = kVar.j(); iJ < kVar.h().size(); iJ++) {
            if (f10 == kVar.h().get(iJ).f78504c) {
                return iJ;
            }
        }
        return kVar.h().size() - 1;
    }

    private static int c(k kVar) {
        for (int i10 = 0; i10 < kVar.h().size(); i10++) {
            if (!kVar.h().get(i10).f78506e) {
                return i10;
            }
        }
        return -1;
    }

    private static int d(k kVar, float f10) {
        for (int iC = kVar.c() - 1; iC >= 0; iC--) {
            if (f10 == kVar.h().get(iC).f78504c) {
                return iC;
            }
        }
        return 0;
    }

    private static int e(k kVar) {
        for (int size = kVar.h().size() - 1; size >= 0; size--) {
            if (!kVar.h().get(size).f78506e) {
                return size;
            }
        }
        return -1;
    }

    static l f(b bVar, k kVar, float f10, float f11, float f12, g.a aVar) {
        return new l(kVar, p(bVar, kVar, f10, f11, aVar), n(bVar, kVar, f10, f12, aVar));
    }

    private static float[] m(float f10, List<k> list, boolean z10) {
        int size = list.size();
        float[] fArr = new float[size];
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            k kVar = list.get(i11);
            k kVar2 = list.get(i10);
            fArr[i10] = i10 == size + (-1) ? 1.0f : fArr[i11] + ((z10 ? kVar2.d().f78502a - kVar.d().f78502a : kVar.k().f78502a - kVar2.k().f78502a) / f10);
            i10++;
        }
        return fArr;
    }

    private static List<k> n(b bVar, k kVar, float f10, float f11, g.a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(kVar);
        int iE = e(kVar);
        int iD = bVar.i() ? bVar.d() : bVar.b();
        if (!r(bVar, kVar) && iE != -1) {
            int iJ = iE - kVar.j();
            float f12 = kVar.d().f78503b - (kVar.d().f78505d / 2.0f);
            if (iJ <= 0 && kVar.i().f78507f > 0.0f) {
                arrayList.add(x(kVar, (f12 - kVar.i().f78507f) - f11, iD));
                return arrayList;
            }
            float f13 = 0.0f;
            int i10 = 0;
            while (i10 < iJ) {
                k kVar2 = (k) l2.a(arrayList, 1);
                int i11 = iE - i10;
                float f14 = f13 + kVar.h().get(i11).f78507f;
                int i12 = i11 + 1;
                int i13 = iD;
                k kVarT = t(kVar2, iE, i12 < kVar.h().size() ? d(kVar2, kVar.h().get(i12).f78504c) + 1 : 0, f12 - f14, kVar.c() + i10 + 1, kVar.j() + i10 + 1, i13);
                iD = i13;
                if (i10 == iJ - 1 && f11 > 0.0f) {
                    kVarT = u(kVarT, f11, iD, false, f10, aVar);
                }
                arrayList.add(kVarT);
                i10++;
                f13 = f14;
            }
        } else if (f11 > 0.0f) {
            arrayList.add(u(kVar, f11, iD, false, f10, aVar));
        }
        return arrayList;
    }

    private static float[] o(List<k> list, float f10, float[] fArr) {
        int size = list.size();
        float f11 = fArr[0];
        int i10 = 1;
        while (i10 < size) {
            float f12 = fArr[i10];
            if (f10 <= f12) {
                return new float[]{com.google.android.material.animation.c.b(0.0f, 1.0f, f11, f12, f10), i10 - 1, i10};
            }
            i10++;
            f11 = f12;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    private static List<k> p(b bVar, k kVar, float f10, float f11, g.a aVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(kVar);
        int iC = c(kVar);
        int iD = bVar.i() ? bVar.d() : bVar.b();
        if (!q(kVar) && iC != -1) {
            int iC2 = kVar.c() - iC;
            float f12 = kVar.d().f78503b - (kVar.d().f78505d / 2.0f);
            if (iC2 <= 0 && kVar.b().f78507f > 0.0f) {
                arrayList.add(x(kVar, f12 + kVar.b().f78507f + f11, iD));
                return arrayList;
            }
            int i10 = 0;
            float f13 = 0.0f;
            while (i10 < iC2) {
                k kVar2 = (k) l2.a(arrayList, 1);
                int i11 = iC + i10;
                int size = kVar.h().size() - 1;
                f13 += kVar.h().get(i11).f78507f;
                int i12 = i11 - 1;
                if (i12 >= 0) {
                    size = b(kVar2, kVar.h().get(i12).f78504c) - 1;
                }
                int i13 = iD;
                k kVarT = t(kVar2, iC, size, f12 + f13, (kVar.c() - i10) - 1, (kVar.j() - i10) - 1, i13);
                if (i10 == iC2 - 1 && f11 > 0.0f) {
                    kVarT = u(kVarT, f11, i13, true, f10, aVar);
                    i13 = i13;
                }
                arrayList.add(kVarT);
                i10++;
                iD = i13;
            }
        } else if (f11 > 0.0f) {
            arrayList.add(u(kVar, f11, iD, true, f10, aVar));
        }
        return arrayList;
    }

    private static boolean q(k kVar) {
        return kVar.b().f78503b - (kVar.b().f78505d / 2.0f) >= 0.0f && kVar.b() == kVar.e();
    }

    private static boolean r(b bVar, k kVar) {
        int iB = bVar.b();
        if (bVar.i()) {
            iB = bVar.d();
        }
        return (kVar.i().f78505d / 2.0f) + kVar.i().f78503b <= ((float) iB) && kVar.i() == kVar.l();
    }

    private static k s(List<k> list, float f10, float[] fArr) {
        float[] fArrO = o(list, f10, fArr);
        return k.o(list.get((int) fArrO[1]), list.get((int) fArrO[2]), fArrO[0]);
    }

    private static k t(k kVar, int i10, int i11, float f10, int i12, int i13, int i14) {
        ArrayList arrayList = new ArrayList(kVar.h());
        arrayList.add(i11, (k.c) arrayList.remove(i10));
        k.b bVar = new k.b(kVar.g(), i14);
        int i15 = 0;
        while (i15 < arrayList.size()) {
            k.c cVar = (k.c) arrayList.get(i15);
            float f11 = cVar.f78505d;
            bVar.e((f11 / 2.0f) + f10, cVar.f78504c, f11, i15 >= i12 && i15 <= i13, cVar.f78506e, cVar.f78507f);
            f10 += cVar.f78505d;
            i15++;
        }
        return bVar.i();
    }

    @o0
    private static k u(@o0 k kVar, float f10, int i10, boolean z10, float f11, g.a aVar) {
        return a.f78518a[aVar.ordinal()] != 1 ? w(kVar, f10, i10, z10) : v(kVar, f10, i10, z10, f11);
    }

    private static k v(k kVar, float f10, int i10, boolean z10, float f11) {
        ArrayList arrayList = new ArrayList(kVar.h());
        k.b bVar = new k.b(kVar.g(), i10);
        float fM = f10 / kVar.m();
        float f12 = z10 ? f10 : 0.0f;
        int i11 = 0;
        while (i11 < arrayList.size()) {
            k.c cVar = (k.c) arrayList.get(i11);
            if (cVar.f78506e) {
                bVar.e(cVar.f78503b, cVar.f78504c, cVar.f78505d, false, true, cVar.f78507f);
            } else {
                boolean z11 = i11 >= kVar.c() && i11 <= kVar.j();
                float f13 = cVar.f78505d - fM;
                float fB = g.b(f13, kVar.g(), f11);
                float f14 = (f13 / 2.0f) + f12;
                float fAbs = Math.abs(f14 - cVar.f78503b);
                bVar.f(f14, fB, f13, z11, false, cVar.f78507f, z10 ? fAbs : 0.0f, z10 ? 0.0f : fAbs);
                f12 += f13;
            }
            i11++;
        }
        return bVar.i();
    }

    @o0
    private static k w(@o0 k kVar, float f10, int i10, boolean z10) {
        ArrayList arrayList = new ArrayList(kVar.h());
        k.b bVar = new k.b(kVar.g(), i10);
        boolean z11 = true;
        int size = z10 ? 0 : arrayList.size() - 1;
        int i11 = 0;
        while (i11 < arrayList.size()) {
            k.c cVar = (k.c) arrayList.get(i11);
            if (cVar.f78506e && i11 == size) {
                bVar.e(cVar.f78503b, cVar.f78504c, cVar.f78505d, false, true, cVar.f78507f);
            } else {
                float f11 = cVar.f78503b;
                float f12 = z10 ? f11 + f10 : f11 - f10;
                float f13 = z10 ? f10 : 0.0f;
                float f14 = z10 ? 0.0f : f10;
                boolean z12 = (i11 < kVar.c() || i11 > kVar.j()) ? false : z11;
                float f15 = f12;
                float f16 = cVar.f78504c;
                float f17 = cVar.f78505d;
                bVar.f(f15, f16, f17, z12, cVar.f78506e, Math.abs(z10 ? Math.max(0.0f, ((f17 / 2.0f) + f15) - i10) : Math.min(0.0f, f15 - (f17 / 2.0f))), f13, f14);
            }
            i11++;
            z11 = true;
        }
        return bVar.i();
    }

    private static k x(k kVar, float f10, int i10) {
        return t(kVar, 0, 0, f10, kVar.c(), kVar.j(), i10);
    }

    k g() {
        return this.f78511a;
    }

    k h() {
        return (k) androidx.appcompat.view.menu.d.a(this.f78513c, 1);
    }

    Map<Integer, k> i(int i10, int i11, int i12, boolean z10) {
        float fG = this.f78511a.g();
        HashMap map = new HashMap();
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (i13 >= i10) {
                break;
            }
            int i15 = z10 ? (i10 - i13) - 1 : i13;
            if (i15 * fG * (z10 ? -1 : 1) > i12 - this.f78517g || i13 >= i10 - this.f78513c.size()) {
                Integer numValueOf = Integer.valueOf(i15);
                List<k> list = this.f78513c;
                map.put(numValueOf, list.get(o1.a.e(i14, 0, list.size() - 1)));
                i14++;
            }
            i13++;
        }
        int i16 = 0;
        for (int i17 = i10 - 1; i17 >= 0; i17--) {
            int i18 = z10 ? (i10 - i17) - 1 : i17;
            if (i18 * fG * (z10 ? -1 : 1) < i11 + this.f78516f || i17 < this.f78512b.size()) {
                Integer numValueOf2 = Integer.valueOf(i18);
                List<k> list2 = this.f78512b;
                map.put(numValueOf2, list2.get(o1.a.e(i16, 0, list2.size() - 1)));
                i16++;
            }
        }
        return map;
    }

    @o0
    public k j(float f10, float f11, float f12) {
        return k(f10, f11, f12, false);
    }

    k k(float f10, float f11, float f12, boolean z10) {
        float fB;
        List<k> list;
        float[] fArr;
        float f13 = this.f78516f + f11;
        float f14 = f12 - this.f78517g;
        float f15 = l().b().f78508g;
        float f16 = h().b().f78509h;
        if (this.f78516f == f15) {
            f13 += f15;
        }
        if (this.f78517g == f16) {
            f14 -= f16;
        }
        if (f10 < f13) {
            fB = com.google.android.material.animation.c.b(1.0f, 0.0f, f11, f13, f10);
            list = this.f78512b;
            fArr = this.f78514d;
        } else {
            if (f10 <= f14) {
                return this.f78511a;
            }
            fB = com.google.android.material.animation.c.b(0.0f, 1.0f, f14, f12, f10);
            list = this.f78513c;
            fArr = this.f78515e;
        }
        return z10 ? a(list, fB, fArr) : s(list, fB, fArr);
    }

    k l() {
        return (k) androidx.appcompat.view.menu.d.a(this.f78512b, 1);
    }
}
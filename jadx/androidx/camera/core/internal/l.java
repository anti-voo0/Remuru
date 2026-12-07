package androidx.camera.core.internal;

import android.util.Rational;
import android.util.Size;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.utils.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SupportedOutputSizesSorterLegacy.java */
/* JADX INFO: loaded from: classes.dex */
class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5057e = "SupportedOutputSizesCollector";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rational f5060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f5061d;

    l(@o0 h0 h0Var, @q0 Rational rational) {
        this.f5058a = h0Var.t();
        this.f5059b = h0Var.l();
        this.f5060c = rational;
        boolean z10 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z10 = false;
        }
        this.f5061d = z10;
    }

    @q0
    private static Size a(@q0 Size size, int i10, int i11, int i12) {
        return (size == null || !e(i10, i11, i12)) ? size : new Size(size.getHeight(), size.getWidth());
    }

    @q0
    private static Rational b(@q0 Size size, @o0 List<Size> list) {
        if (size == null) {
            return null;
        }
        ArrayList arrayList = (ArrayList) k.k(list);
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj = arrayList.get(i10);
            i10++;
            Rational rational = (Rational) obj;
            if (androidx.camera.core.impl.utils.b.b(size, rational, androidx.camera.core.internal.utils.c.f5072c)) {
                return rational;
            }
        }
        return new Rational(size.getWidth(), size.getHeight());
    }

    private Rational c(@o0 u1 u1Var, @o0 List<Size> list) {
        if (u1Var.d0()) {
            return k.n(u1Var.f0(), this.f5061d);
        }
        Size sizeD = d(u1Var);
        if (sizeD != null) {
            return b(sizeD, list);
        }
        return null;
    }

    @q0
    private Size d(@o0 u1 u1Var) {
        return a(u1Var.H(null), u1Var.z(0), this.f5059b, this.f5058a);
    }

    private static boolean e(int i10, int i11, int i12) {
        int iB = androidx.camera.core.impl.utils.e.b(androidx.camera.core.impl.utils.e.c(i10), i12, 1 == i11);
        return iB == 90 || iB == 270;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0039  */
    @o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    List<Size> f(@o0 List<Size> list, @o0 s3<?> s3Var) {
        if (list.isEmpty()) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new androidx.camera.core.impl.utils.g(true));
        ArrayList arrayList2 = new ArrayList();
        u1 u1Var = (u1) s3Var;
        Size sizeK = u1Var.k(null);
        int i10 = 0;
        Size size = (Size) arrayList.get(0);
        if (sizeK != null) {
            if (androidx.camera.core.internal.utils.c.c(size) < sizeK.getHeight() * sizeK.getWidth()) {
                sizeK = size;
            }
        }
        Size sizeD = d(u1Var);
        Size size2 = androidx.camera.core.internal.utils.c.f5072c;
        int iC = androidx.camera.core.internal.utils.c.c(size2);
        if (androidx.camera.core.internal.utils.c.c(sizeK) < iC) {
            size2 = androidx.camera.core.internal.utils.c.f5070a;
        } else if (sizeD != null) {
            if (sizeD.getHeight() * sizeD.getWidth() < iC) {
                size2 = sizeD;
            }
        }
        int size3 = arrayList.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj = arrayList.get(i11);
            i11++;
            Size size4 = (Size) obj;
            if (androidx.camera.core.internal.utils.c.c(size4) <= sizeK.getHeight() * sizeK.getWidth()) {
                if (size4.getHeight() * size4.getWidth() >= androidx.camera.core.internal.utils.c.c(size2) && !arrayList2.contains(size4)) {
                    arrayList2.add(size4);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            throw new IllegalArgumentException("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = " + size2 + "\nmaxSize = " + sizeK + "\ninitial size list: " + arrayList);
        }
        Rational rationalC = c(u1Var, arrayList2);
        if (sizeD == null) {
            sizeD = u1Var.h0(null);
        }
        ArrayList arrayList3 = new ArrayList();
        new HashMap();
        if (rationalC == null) {
            arrayList3.addAll(arrayList2);
            if (sizeD != null) {
                k.q(arrayList3, sizeD, true);
                return arrayList3;
            }
        } else {
            Map<Rational, List<Size>> mapO = k.o(arrayList2);
            if (sizeD != null) {
                HashMap map = (HashMap) mapO;
                Iterator it = map.keySet().iterator();
                while (it.hasNext()) {
                    k.q((List) map.get((Rational) it.next()), sizeD, true);
                }
            }
            HashMap map2 = (HashMap) mapO;
            ArrayList arrayList4 = new ArrayList(map2.keySet());
            Collections.sort(arrayList4, new b.a(rationalC, this.f5060c));
            int size5 = arrayList4.size();
            while (i10 < size5) {
                Object obj2 = arrayList4.get(i10);
                i10++;
                for (Size size6 : (List) map2.get((Rational) obj2)) {
                    if (!arrayList3.contains(size6)) {
                        arrayList3.add(size6);
                    }
                }
            }
        }
        return arrayList3;
    }
}
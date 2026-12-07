package com.google.android.material.color.utilities;

import androidx.annotation.c1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Score.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class n6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f78924a = 48.0d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final double f78925b = 0.7d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final double f78926c = 0.3d;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final double f78927d = 0.1d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final double f78928e = 5.0d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final double f78929f = 0.01d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f78930g = -12417548;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f78931h = 4;

    /* JADX INFO: compiled from: Score.java */
    private static class a implements Comparator<b> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            return Double.compare(bVar2.f78933b, bVar.f78933b);
        }
    }

    /* JADX INFO: compiled from: Score.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f78932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final double f78933b;

        public b(l lVar, double d10) {
            this.f78932a = lVar;
            this.f78933b = d10;
        }
    }

    private n6() {
    }

    public static List<Integer> a(Map<Integer, Integer> map) {
        return d(map, 4, f78930g, true);
    }

    public static List<Integer> b(Map<Integer, Integer> map, int i10) {
        return d(map, i10, f78930g, true);
    }

    public static List<Integer> c(Map<Integer, Integer> map, int i10, int i11) {
        return d(map, i10, i11, true);
    }

    public static List<Integer> d(Map<Integer, Integer> map, int i10, int i11, boolean z10) {
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[360];
        double d10 = 0.0d;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            l lVarB = l.b(entry.getKey().intValue());
            arrayList.add(lVarB);
            int iFloor = (int) Math.floor(lVarB.d());
            int iIntValue = entry.getValue().intValue();
            iArr[iFloor] = iArr[iFloor] + iIntValue;
            d10 += (double) iIntValue;
        }
        double[] dArr = new double[360];
        int i12 = 0;
        for (int i13 = 0; i13 < 360; i13++) {
            double d11 = ((double) iArr[i13]) / d10;
            for (int i14 = i13 - 14; i14 < i13 + 16; i14++) {
                int iH = u5.h(i14);
                dArr[iH] = dArr[iH] + d11;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i15 = 0;
        while (i15 < size) {
            Object obj = arrayList.get(i15);
            i15++;
            l lVar = (l) obj;
            double d12 = dArr[u5.h((int) Math.round(lVar.d()))];
            if (!z10 || (lVar.c() >= f78928e && d12 > f78929f)) {
                arrayList2.add(new b(lVar, ((lVar.c() - f78924a) * (lVar.c() < f78924a ? f78927d : f78926c)) + (d12 * 100.0d * f78925b)));
            }
        }
        Collections.sort(arrayList2, new a());
        ArrayList arrayList3 = new ArrayList();
        for (int i16 = 90; i16 >= 15; i16--) {
            arrayList3.clear();
            int size2 = arrayList2.size();
            int i17 = 0;
            while (i17 < size2) {
                Object obj2 = arrayList2.get(i17);
                i17++;
                l lVar2 = ((b) obj2).f78932a;
                int size3 = arrayList3.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size3) {
                        arrayList3.add(lVar2);
                        break;
                    }
                    Object obj3 = arrayList3.get(i18);
                    i18++;
                    if (u5.c(lVar2.d(), ((l) obj3).d()) < i16) {
                        break;
                    }
                }
                if (arrayList3.size() >= i10) {
                    break;
                }
            }
            if (arrayList3.size() >= i10) {
                break;
            }
        }
        ArrayList arrayList4 = new ArrayList();
        if (arrayList3.isEmpty()) {
            arrayList4.add(Integer.valueOf(i11));
            return arrayList4;
        }
        int size4 = arrayList3.size();
        while (i12 < size4) {
            Object obj4 = arrayList3.get(i12);
            i12++;
            arrayList4.add(Integer.valueOf(((l) obj4).k()));
        }
        return arrayList4;
    }
}
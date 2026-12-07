package com.google.android.material.color.utilities;

import androidx.annotation.c1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TonalPalette.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class r6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map<Integer, Integer> f78949a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l f78950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double f78951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    double f78952d;

    /* JADX INFO: compiled from: TonalPalette.java */
    private static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final double f78953d = 200.0d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final double f78954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final double f78955b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<Integer, Double> f78956c = new HashMap();

        public a(double d10, double d11) {
            this.f78954a = d10;
            this.f78955b = d11;
        }

        private double b(int i10) {
            if (this.f78956c.get(Integer.valueOf(i10)) == null) {
                this.f78956c.put(Integer.valueOf(i10), Double.valueOf(l.a(this.f78954a, f78953d, i10).c()));
            }
            return this.f78956c.get(Integer.valueOf(i10)).doubleValue();
        }

        public l a() {
            int i10 = 100;
            int i11 = 0;
            while (i11 < i10) {
                int i12 = (i11 + i10) / 2;
                int i13 = i12 + 1;
                boolean z10 = b(i12) < b(i13);
                if (b(i12) >= this.f78955b - 0.01d) {
                    if (Math.abs(i11 - 50) < Math.abs(i10 - 50)) {
                        i10 = i12;
                    } else {
                        if (i11 == i12) {
                            return l.a(this.f78954a, this.f78955b, i11);
                        }
                        i11 = i12;
                    }
                } else if (z10) {
                    i11 = i13;
                } else {
                    i10 = i12;
                }
            }
            return l.a(this.f78954a, this.f78955b, i11);
        }
    }

    private r6(double d10, double d11, l lVar) {
        this.f78951c = d10;
        this.f78952d = d11;
        this.f78950b = lVar;
    }

    public static r6 a(l lVar) {
        return new r6(lVar.d(), lVar.c(), lVar);
    }

    public static r6 b(double d10, double d11) {
        return new r6(d10, d11, new a(d10, d11).a());
    }

    public static r6 c(int i10) {
        return a(l.b(i10));
    }

    public double d() {
        return this.f78952d;
    }

    public l e(double d10) {
        return l.a(this.f78951c, this.f78952d, d10);
    }

    public double f() {
        return this.f78951c;
    }

    public l g() {
        return this.f78950b;
    }

    public int h(int i10) {
        Integer numValueOf = this.f78949a.get(Integer.valueOf(i10));
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(l.a(this.f78951c, this.f78952d, i10).k());
            this.f78949a.put(Integer.valueOf(i10), numValueOf);
        }
        return numValueOf.intValue();
    }
}
package com.google.zxing.pdf417.decoder;

import java.util.Formatter;

/* JADX INFO: compiled from: DetectionResultColumn.java */
/* JADX INFO: loaded from: classes5.dex */
class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f91076c = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f91077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d[] f91078b;

    g(c cVar) {
        this.f91077a = new c(cVar);
        this.f91078b = new d[(cVar.e() - cVar.g()) + 1];
    }

    final c a() {
        return this.f91077a;
    }

    final d b(int i10) {
        return this.f91078b[e(i10)];
    }

    final d c(int i10) {
        d dVar;
        d dVar2;
        d dVarB = b(i10);
        if (dVarB != null) {
            return dVarB;
        }
        for (int i11 = 1; i11 < 5; i11++) {
            int iE = e(i10) - i11;
            if (iE >= 0 && (dVar2 = this.f91078b[iE]) != null) {
                return dVar2;
            }
            int iE2 = e(i10) + i11;
            d[] dVarArr = this.f91078b;
            if (iE2 < dVarArr.length && (dVar = dVarArr[iE2]) != null) {
                return dVar;
            }
        }
        return null;
    }

    final d[] d() {
        return this.f91078b;
    }

    final int e(int i10) {
        return i10 - this.f91077a.g();
    }

    final void f(int i10, d dVar) {
        this.f91078b[e(i10)] = dVar;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i10 = 0;
            for (d dVar : this.f91078b) {
                if (dVar == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i10));
                    i10++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i10), Integer.valueOf(dVar.c()), Integer.valueOf(dVar.e()));
                    i10++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    formatter.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }
}
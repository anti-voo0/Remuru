package com.google.zxing.datamatrix.encoder;

import org.apache.http.HttpStatus;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: SymbolInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public class k {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final k[] f90741i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static k[] f90742j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f90743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f90744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f90745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f90746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f90747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f90748f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f90749g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f90750h;

    static {
        k[] kVarArr = {new k(false, 3, 5, 8, 8, 1, 3, 5), new k(false, 5, 7, 10, 10, 1, 5, 7), new k(true, 5, 7, 16, 6, 1, 5, 7), new k(false, 8, 10, 12, 12, 1, 8, 10), new k(true, 10, 11, 14, 6, 2, 10, 11), new k(false, 12, 12, 14, 14, 1, 12, 12), new k(true, 16, 14, 24, 10, 1, 16, 14), new k(false, 18, 14, 16, 16, 1, 18, 14), new k(false, 22, 18, 18, 18, 1, 22, 18), new k(true, 22, 18, 16, 10, 2, 22, 18), new k(false, 30, 20, 20, 20, 1, 30, 20), new k(true, 32, 24, 16, 14, 2, 32, 24), new k(false, 36, 24, 22, 22, 1, 36, 24), new k(false, 44, 28, 24, 24, 1, 44, 28), new k(true, 49, 28, 22, 14, 2, 49, 28), new k(false, 62, 36, 14, 14, 4, 62, 36), new k(false, 86, 42, 16, 16, 4, 86, 42), new k(false, w.f117640a2, 48, 18, 18, 4, w.f117640a2, 48), new k(false, 144, 56, 20, 20, 4, 144, 56), new k(false, w.f117681i3, 68, 22, 22, 4, w.f117681i3, 68), new k(false, 204, 84, 24, 24, 4, 102, 42), new k(false, 280, w.Y1, 14, 14, 16, 140, 56), new k(false, 368, 144, 16, 16, 16, 92, 36), new k(false, 456, 192, 18, 18, 16, w.f117640a2, 48), new k(false, 576, 224, 20, 20, 16, 144, 56), new k(false, 696, 272, 22, 22, 16, w.f117681i3, 68), new k(false, 816, 336, 24, 24, 16, 136, 56), new k(false, 1050, HttpStatus.SC_REQUEST_TIMEOUT, 18, 18, 36, w.f117686j3, 68), new k(false, 1304, 496, 20, 20, 36, w.X2, 62), new d()};
        f90741i = kVarArr;
        f90742j = kVarArr;
    }

    public k(boolean z10, int i10, int i11, int i12, int i13, int i14) {
        this(z10, i10, i11, i12, i13, i14, i10, i11);
    }

    private int f() {
        int i10 = this.f90748f;
        int i11 = 1;
        if (i10 != 1) {
            i11 = 2;
            if (i10 != 2 && i10 != 4) {
                if (i10 == 16) {
                    return 4;
                }
                if (i10 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i11;
    }

    private int l() {
        int i10 = this.f90748f;
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        if (i10 == 4) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public static k m(int i10) {
        return o(i10, l.FORCE_NONE, null, null, true);
    }

    public static k n(int i10, l lVar) {
        return o(i10, lVar, null, null, true);
    }

    public static k o(int i10, l lVar, com.google.zxing.e eVar, com.google.zxing.e eVar2, boolean z10) {
        for (k kVar : f90742j) {
            if (!(lVar == l.FORCE_SQUARE && kVar.f90743a) && ((lVar != l.FORCE_RECTANGLE || kVar.f90743a) && ((eVar == null || (kVar.k() >= eVar.b() && kVar.j() >= eVar.a())) && ((eVar2 == null || (kVar.k() <= eVar2.b() && kVar.j() <= eVar2.a())) && i10 <= kVar.f90744b)))) {
                return kVar;
            }
        }
        if (z10) {
            throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i10)));
        }
        return null;
    }

    private static k p(int i10, l lVar, boolean z10) {
        return o(i10, lVar, null, null, z10);
    }

    public static k q(int i10, boolean z10, boolean z11) {
        return o(i10, z10 ? l.FORCE_NONE : l.FORCE_SQUARE, null, null, z11);
    }

    public static void r(k[] kVarArr) {
        f90742j = kVarArr;
    }

    public int a() {
        return this.f90744b + this.f90745c;
    }

    public final int b() {
        return this.f90744b;
    }

    public int c(int i10) {
        return this.f90749g;
    }

    public final int d() {
        return this.f90745c;
    }

    public final int e(int i10) {
        return this.f90750h;
    }

    public int g() {
        return this.f90744b / this.f90749g;
    }

    public final int h() {
        return l() * this.f90747e;
    }

    public final int i() {
        return f() * this.f90746d;
    }

    public final int j() {
        return h() + (l() << 1);
    }

    public final int k() {
        return i() + (f() << 1);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f90743a ? "Rectangular Symbol:" : "Square Symbol:");
        sb2.append(" data region ");
        sb2.append(this.f90746d);
        sb2.append('x');
        sb2.append(this.f90747e);
        sb2.append(", symbol size ");
        sb2.append(k());
        sb2.append('x');
        sb2.append(j());
        sb2.append(", symbol data size ");
        sb2.append(i());
        sb2.append('x');
        sb2.append(h());
        sb2.append(", codewords ");
        sb2.append(this.f90744b);
        sb2.append('+');
        sb2.append(this.f90745c);
        return sb2.toString();
    }

    k(boolean z10, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f90743a = z10;
        this.f90744b = i10;
        this.f90745c = i11;
        this.f90746d = i12;
        this.f90747e = i13;
        this.f90748f = i14;
        this.f90749g = i15;
        this.f90750h = i16;
    }
}
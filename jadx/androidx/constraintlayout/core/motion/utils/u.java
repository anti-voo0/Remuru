package androidx.constraintlayout.core.motion.utils;

import androidx.collection.j0;
import java.util.Arrays;

/* JADX INFO: compiled from: TypedBundle.java */
/* JADX INFO: loaded from: classes2.dex */
public class u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f39325m = 4;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f39326n = 10;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f39327o = 10;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f39328p = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int[] f39329a = new int[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f39330b = new int[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f39331c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f39332d = new int[10];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float[] f39333e = new float[10];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f39334f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int[] f39335g = new int[5];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String[] f39336h = new String[5];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f39337i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int[] f39338j = new int[4];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean[] f39339k = new boolean[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f39340l = 0;

    public void a(int i10, float f10) {
        int i11 = this.f39334f;
        int[] iArr = this.f39332d;
        if (i11 >= iArr.length) {
            this.f39332d = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f39333e;
            this.f39333e = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f39332d;
        int i12 = this.f39334f;
        iArr2[i12] = i10;
        float[] fArr2 = this.f39333e;
        this.f39334f = i12 + 1;
        fArr2[i12] = f10;
    }

    public void b(int i10, int i11) {
        int i12 = this.f39331c;
        int[] iArr = this.f39329a;
        if (i12 >= iArr.length) {
            this.f39329a = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f39330b;
            this.f39330b = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f39329a;
        int i13 = this.f39331c;
        iArr3[i13] = i10;
        int[] iArr4 = this.f39330b;
        this.f39331c = i13 + 1;
        iArr4[i13] = i11;
    }

    public void c(int i10, String str) {
        int i11 = this.f39337i;
        int[] iArr = this.f39335g;
        if (i11 >= iArr.length) {
            this.f39335g = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f39336h;
            this.f39336h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f39335g;
        int i12 = this.f39337i;
        iArr2[i12] = i10;
        String[] strArr2 = this.f39336h;
        this.f39337i = i12 + 1;
        strArr2[i12] = str;
    }

    public void d(int i10, boolean z10) {
        int i11 = this.f39340l;
        int[] iArr = this.f39338j;
        if (i11 >= iArr.length) {
            this.f39338j = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f39339k;
            this.f39339k = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f39338j;
        int i12 = this.f39340l;
        iArr2[i12] = i10;
        boolean[] zArr2 = this.f39339k;
        this.f39340l = i12 + 1;
        zArr2[i12] = z10;
    }

    public void e(int i10, String str) {
        if (str != null) {
            c(i10, str);
        }
    }

    public void f(u uVar) {
        for (int i10 = 0; i10 < this.f39331c; i10++) {
            uVar.b(this.f39329a[i10], this.f39330b[i10]);
        }
        for (int i11 = 0; i11 < this.f39334f; i11++) {
            uVar.a(this.f39332d[i11], this.f39333e[i11]);
        }
        for (int i12 = 0; i12 < this.f39337i; i12++) {
            uVar.c(this.f39335g[i12], this.f39336h[i12]);
        }
        for (int i13 = 0; i13 < this.f39340l; i13++) {
            uVar.d(this.f39338j[i13], this.f39339k[i13]);
        }
    }

    public void g(v vVar) {
        for (int i10 = 0; i10 < this.f39331c; i10++) {
            vVar.b(this.f39329a[i10], this.f39330b[i10]);
        }
        for (int i11 = 0; i11 < this.f39334f; i11++) {
            vVar.c(this.f39332d[i11], this.f39333e[i11]);
        }
        for (int i12 = 0; i12 < this.f39337i; i12++) {
            vVar.e(this.f39335g[i12], this.f39336h[i12]);
        }
        for (int i13 = 0; i13 < this.f39340l; i13++) {
            vVar.d(this.f39338j[i13], this.f39339k[i13]);
        }
    }

    public void h() {
        this.f39340l = 0;
        this.f39337i = 0;
        this.f39334f = 0;
        this.f39331c = 0;
    }

    public int i(int i10) {
        for (int i11 = 0; i11 < this.f39331c; i11++) {
            if (this.f39329a[i11] == i10) {
                return this.f39330b[i11];
            }
        }
        return -1;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("TypedBundle{mCountInt=");
        sb2.append(this.f39331c);
        sb2.append(", mCountFloat=");
        sb2.append(this.f39334f);
        sb2.append(", mCountString=");
        sb2.append(this.f39337i);
        sb2.append(", mCountBoolean=");
        return j0.a(sb2, this.f39340l, '}');
    }
}
package com.google.zxing.common.reedsolomon;

import androidx.collection.j0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: GenericGF.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f90659h = new a(4201, 4096, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f90660i = new a(androidx.media3.exoplayer.analytics.b.f50393m0, 1024, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f90661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f90662k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f90663l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f90664m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f90665n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f90666o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f90667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f90668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f90669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f90670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f90671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f90672f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f90673g;

    static {
        a aVar = new a(67, 64, 1);
        f90661j = aVar;
        f90662k = new a(19, 16, 1);
        f90663l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f90664m = aVar2;
        f90665n = aVar2;
        f90666o = aVar;
    }

    public a(int i10, int i11, int i12) {
        this.f90672f = i10;
        this.f90671e = i11;
        this.f90673g = i12;
        this.f90667a = new int[i11];
        this.f90668b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f90667a[i14] = i13;
            i13 <<= 1;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f90668b[this.f90667a[i15]] = i15;
        }
        this.f90669c = new b(this, new int[]{0});
        this.f90670d = new b(this, new int[]{1});
    }

    static int a(int i10, int i11) {
        return i10 ^ i11;
    }

    b b(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f90669c;
        }
        int[] iArr = new int[i10 + 1];
        iArr[0] = i11;
        return new b(this, iArr);
    }

    int c(int i10) {
        return this.f90667a[i10];
    }

    public int d() {
        return this.f90673g;
    }

    b e() {
        return this.f90670d;
    }

    public int f() {
        return this.f90671e;
    }

    b g() {
        return this.f90669c;
    }

    int h(int i10) {
        if (i10 != 0) {
            return this.f90667a[(this.f90671e - this.f90668b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    int i(int i10) {
        if (i10 != 0) {
            return this.f90668b[i10];
        }
        throw new IllegalArgumentException();
    }

    int j(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return 0;
        }
        int[] iArr = this.f90667a;
        int[] iArr2 = this.f90668b;
        return iArr[(iArr2[i10] + iArr2[i11]) % (this.f90671e - 1)];
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("GF(0x");
        sb2.append(Integer.toHexString(this.f90672f));
        sb2.append(StringUtil.COMMA);
        return j0.a(sb2, this.f90671e, ')');
    }
}
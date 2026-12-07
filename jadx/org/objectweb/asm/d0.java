package org.objectweb.asm;

import androidx.core.view.u0;

/* JADX INFO: compiled from: TypeReference.java */
/* JADX INFO: loaded from: classes7.dex */
public class d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f117346b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f117347c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f117348d = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f117349e = 17;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f117350f = 18;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f117351g = 19;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f117352h = 20;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f117353i = 21;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f117354j = 22;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f117355k = 23;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f117356l = 64;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f117357m = 65;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f117358n = 66;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f117359o = 67;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f117360p = 68;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f117361q = 69;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f117362r = 70;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f117363s = 71;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f117364t = 72;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f117365u = 73;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f117366v = 74;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f117367w = 75;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f117368a;

    public d0(int i10) {
        this.f117368a = i10;
    }

    public static d0 j(int i10) {
        return new d0((i10 << 8) | 385875968);
    }

    public static d0 k(int i10) {
        return new d0((i10 << 16) | 369098752);
    }

    public static d0 l(int i10) {
        return new d0(((i10 & 65535) << 8) | 268435456);
    }

    public static d0 m(int i10) {
        return new d0((i10 << 8) | 1107296256);
    }

    public static d0 n(int i10, int i11) {
        return new d0((i10 << 24) | i11);
    }

    public static d0 o(int i10, int i11, int i12) {
        return new d0((i10 << 24) | (i11 << 16) | (i12 << 8));
    }

    public static d0 p(int i10, int i11) {
        return new d0((i10 << 24) | (i11 << 16));
    }

    public static d0 q(int i10) {
        return new d0(i10 << 24);
    }

    static void r(int i10, d dVar) {
        int i11 = i10 >>> 24;
        if (i11 != 0 && i11 != 1) {
            switch (i11) {
                case 16:
                case 17:
                case 18:
                case 23:
                    break;
                case 19:
                case 20:
                case 21:
                    dVar.g(i11);
                    return;
                case 22:
                    break;
                default:
                    switch (i11) {
                        case 66:
                        case 67:
                        case f117360p /* 68 */:
                        case f117361q /* 69 */:
                        case f117362r /* 70 */:
                            break;
                        case 71:
                        case 72:
                        case f117365u /* 73 */:
                        case f117366v /* 74 */:
                        case 75:
                            dVar.i(i10);
                            return;
                        default:
                            throw new IllegalArgumentException();
                    }
                    break;
            }
            dVar.e(i11, (i10 & 16776960) >> 8);
            return;
        }
        dVar.k(i10 >>> 16);
    }

    public int a() {
        return (this.f117368a & 16776960) >> 8;
    }

    public int b() {
        return (this.f117368a & 16711680) >> 16;
    }

    public int c() {
        return this.f117368a >>> 24;
    }

    public int d() {
        return (short) ((this.f117368a & 16776960) >> 8);
    }

    public int e() {
        return (this.f117368a & 16776960) >> 8;
    }

    public int f() {
        return this.f117368a & 255;
    }

    public int g() {
        return (this.f117368a & u0.f44268f) >> 8;
    }

    public int h() {
        return (this.f117368a & 16711680) >> 16;
    }

    public int i() {
        return this.f117368a;
    }
}
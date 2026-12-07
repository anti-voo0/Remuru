package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.e;

/* JADX INFO: compiled from: Optimizer.java */
/* JADX INFO: loaded from: classes2.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f40105a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f40106b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f40107c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f40108d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f40109e = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f40110f = 16;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f40111g = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f40112h = 64;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f40113i = 128;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f40114j = 256;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f40115k = 512;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f40116l = 1024;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f40117m = 257;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static boolean[] f40118n = new boolean[3];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f40119o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f40120p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f40121q = 2;

    static void a(f fVar, androidx.constraintlayout.core.e eVar, e eVar2) {
        eVar2.f40033t = -1;
        eVar2.f40035u = -1;
        e.b bVar = fVar.f39998b0[0];
        e.b bVar2 = e.b.WRAP_CONTENT;
        if (bVar != bVar2 && eVar2.f39998b0[0] == e.b.MATCH_PARENT) {
            int i10 = eVar2.Q.f39966g;
            int iM0 = fVar.m0() - eVar2.S.f39966g;
            d dVar = eVar2.Q;
            dVar.f39968i = eVar.s(dVar);
            d dVar2 = eVar2.S;
            dVar2.f39968i = eVar.s(dVar2);
            eVar.f(eVar2.Q.f39968i, i10);
            eVar.f(eVar2.S.f39968i, iM0);
            eVar2.f40033t = 2;
            eVar2.D1(i10, iM0);
        }
        if (fVar.f39998b0[1] == bVar2 || eVar2.f39998b0[1] != e.b.MATCH_PARENT) {
            return;
        }
        int i11 = eVar2.R.f39966g;
        int iD = fVar.D() - eVar2.T.f39966g;
        d dVar3 = eVar2.R;
        dVar3.f39968i = eVar.s(dVar3);
        d dVar4 = eVar2.T;
        dVar4.f39968i = eVar.s(dVar4);
        eVar.f(eVar2.R.f39968i, i11);
        eVar.f(eVar2.T.f39968i, iD);
        if (eVar2.f40022n0 > 0 || eVar2.l0() == 8) {
            d dVar5 = eVar2.U;
            dVar5.f39968i = eVar.s(dVar5);
            eVar.f(eVar2.U.f39968i, eVar2.f40022n0 + i11);
        }
        eVar2.f40035u = 2;
        eVar2.Y1(i11, iD);
    }

    public static final boolean b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
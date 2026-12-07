package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: compiled from: RunGroup.java */
/* JADX INFO: loaded from: classes2.dex */
class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f39893h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f39894i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f39895j = 2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f39896k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    p f39899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f39900d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f39902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f39903g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39897a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f39898b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<p> f39901e = new ArrayList<>();

    m(p pVar, int i10) {
        this.f39899c = null;
        this.f39900d = null;
        int i11 = f39896k;
        this.f39902f = i11;
        f39896k = i11 + 1;
        this.f39899c = pVar;
        this.f39900d = pVar;
        this.f39903g = i10;
    }

    private boolean c(p pVar, int i10) {
        f fVar;
        p pVar2;
        f fVar2;
        p pVar3;
        if (!pVar.f39924b.f40007g[i10]) {
            return false;
        }
        for (d dVar : pVar.f39930h.f39879k) {
            if ((dVar instanceof f) && (pVar3 = (fVar2 = (f) dVar).f39872d) != pVar && fVar2 == pVar3.f39930h) {
                if (pVar instanceof c) {
                    ArrayList<p> arrayList = ((c) pVar).f39856k;
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        p pVar4 = arrayList.get(i11);
                        i11++;
                        c(pVar4, i10);
                    }
                } else if (!(pVar instanceof k)) {
                    pVar.f39924b.f40007g[i10] = false;
                }
                c(fVar2.f39872d, i10);
            }
        }
        for (d dVar2 : pVar.f39931i.f39879k) {
            if ((dVar2 instanceof f) && (pVar2 = (fVar = (f) dVar2).f39872d) != pVar && fVar == pVar2.f39930h) {
                if (pVar instanceof c) {
                    ArrayList<p> arrayList2 = ((c) pVar).f39856k;
                    int size2 = arrayList2.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        p pVar5 = arrayList2.get(i12);
                        i12++;
                        c(pVar5, i10);
                    }
                } else if (!(pVar instanceof k)) {
                    pVar.f39924b.f40007g[i10] = false;
                }
                c(fVar.f39872d, i10);
            }
        }
        return false;
    }

    private long e(f fVar, long j10) {
        p pVar = fVar.f39872d;
        if (pVar instanceof k) {
            return j10;
        }
        int size = fVar.f39879k.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = fVar.f39879k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f39872d != pVar) {
                    jMin = Math.min(jMin, e(fVar2, ((long) fVar2.f39874f) + j10));
                }
            }
        }
        if (fVar != pVar.f39931i) {
            return jMin;
        }
        long j11 = j10 - pVar.j();
        return Math.min(Math.min(jMin, e(pVar.f39930h, j11)), j11 - ((long) pVar.f39930h.f39874f));
    }

    private long f(f fVar, long j10) {
        p pVar = fVar.f39872d;
        if (pVar instanceof k) {
            return j10;
        }
        int size = fVar.f39879k.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = fVar.f39879k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f39872d != pVar) {
                    jMax = Math.max(jMax, f(fVar2, ((long) fVar2.f39874f) + j10));
                }
            }
        }
        if (fVar != pVar.f39930h) {
            return jMax;
        }
        long j11 = j10 + pVar.j();
        return Math.max(Math.max(jMax, f(pVar.f39931i, j11)), j11 - ((long) pVar.f39931i.f39874f));
    }

    public void a(p pVar) {
        this.f39901e.add(pVar);
        this.f39900d = pVar;
    }

    public long b(androidx.constraintlayout.core.widgets.f fVar, int i10) {
        p pVar = this.f39899c;
        if (!(pVar instanceof c) ? i10 != 0 ? (pVar instanceof n) : (pVar instanceof l) : ((c) pVar).f39928f == i10) {
            return 0L;
        }
        f fVar2 = (i10 == 0 ? fVar.f40003e : fVar.f40005f).f39930h;
        f fVar3 = (i10 == 0 ? fVar.f40003e : fVar.f40005f).f39931i;
        boolean zContains = pVar.f39930h.f39880l.contains(fVar2);
        boolean zContains2 = this.f39899c.f39931i.f39880l.contains(fVar3);
        long j10 = this.f39899c.j();
        if (!zContains || !zContains2) {
            if (zContains) {
                return Math.max(f(this.f39899c.f39930h, r12.f39874f), ((long) this.f39899c.f39930h.f39874f) + j10);
            }
            if (zContains2) {
                return Math.max(-e(this.f39899c.f39931i, r12.f39874f), ((long) (-this.f39899c.f39931i.f39874f)) + j10);
            }
            p pVar2 = this.f39899c;
            return (pVar2.j() + ((long) pVar2.f39930h.f39874f)) - ((long) this.f39899c.f39931i.f39874f);
        }
        long jF = f(this.f39899c.f39930h, 0L);
        long jE = e(this.f39899c.f39931i, 0L);
        long j11 = jF - j10;
        p pVar3 = this.f39899c;
        int i11 = pVar3.f39931i.f39874f;
        if (j11 >= (-i11)) {
            j11 += (long) i11;
        }
        long j12 = pVar3.f39930h.f39874f;
        long j13 = ((-jE) - j10) - j12;
        if (j13 >= j12) {
            j13 -= j12;
        }
        float fU = pVar3.f39924b.u(i10);
        float f10 = fU > 0.0f ? (long) ((j11 / (1.0f - fU)) + (j13 / fU)) : 0L;
        long jA = ((long) ((f10 * fU) + 0.5f)) + j10 + ((long) androidx.appcompat.graphics.drawable.d.a(1.0f, fU, f10, 0.5f));
        p pVar4 = this.f39899c;
        return (((long) pVar4.f39930h.f39874f) + jA) - ((long) pVar4.f39931i.f39874f);
    }

    public void d(boolean z10, boolean z11) {
        if (z10) {
            p pVar = this.f39899c;
            if (pVar instanceof l) {
                c(pVar, 0);
            }
        }
        if (z11) {
            p pVar2 = this.f39899c;
            if (pVar2 instanceof n) {
                c(pVar2, 1);
            }
        }
    }
}
package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.f;
import androidx.constraintlayout.core.widgets.analyzer.p;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.e;

/* JADX INFO: compiled from: HorizontalWidgetRun.java */
/* JADX INFO: loaded from: classes2.dex */
public class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f39891k = new int[2];

    /* JADX INFO: compiled from: HorizontalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39892a;

        static {
            int[] iArr = new int[p.b.values().length];
            f39892a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39892a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39892a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(androidx.constraintlayout.core.widgets.e eVar) {
        super(eVar);
        this.f39930h.f39873e = f.a.LEFT;
        this.f39931i.f39873e = f.a.RIGHT;
        this.f39928f = 0;
    }

    private void u(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02c5  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.p, androidx.constraintlayout.core.widgets.analyzer.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(d dVar) {
        float f10;
        float fA;
        int iA;
        int i10 = a.f39892a[this.f39932j.ordinal()];
        if (i10 != 1 && i10 != 2 && i10 == 3) {
            androidx.constraintlayout.core.widgets.e eVar = this.f39924b;
            q(dVar, eVar.Q, eVar.S, 0);
            return;
        }
        if (!this.f39927e.f39878j && this.f39926d == e.b.MATCH_CONSTRAINT) {
            androidx.constraintlayout.core.widgets.e eVar2 = this.f39924b;
            int i11 = eVar2.f40039w;
            if (i11 == 2) {
                androidx.constraintlayout.core.widgets.e eVarU = eVar2.U();
                if (eVarU != null) {
                    if (eVarU.f40003e.f39927e.f39878j) {
                        this.f39927e.e((int) ((r1.f39875g * this.f39924b.B) + 0.5f));
                    }
                }
            } else if (i11 == 3) {
                int i12 = eVar2.f40041x;
                if (i12 == 0 || i12 == 3) {
                    n nVar = eVar2.f40005f;
                    f fVar = nVar.f39930h;
                    f fVar2 = nVar.f39931i;
                    boolean z10 = eVar2.Q.f39965f != null;
                    boolean z11 = eVar2.R.f39965f != null;
                    boolean z12 = eVar2.S.f39965f != null;
                    boolean z13 = eVar2.T.f39965f != null;
                    int iB = eVar2.B();
                    if (z10 && z11 && z12 && z13) {
                        float fA2 = this.f39924b.A();
                        if (fVar.f39878j && fVar2.f39878j) {
                            f fVar3 = this.f39930h;
                            if (fVar3.f39871c && this.f39931i.f39871c) {
                                u(f39891k, this.f39930h.f39874f + fVar3.f39880l.get(0).f39875g, this.f39931i.f39880l.get(0).f39875g - this.f39931i.f39874f, fVar.f39874f + fVar.f39875g, fVar2.f39875g - fVar2.f39874f, fA2, iB);
                                this.f39927e.e(f39891k[0]);
                                this.f39924b.f40005f.f39927e.e(f39891k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f39930h;
                        if (fVar4.f39878j) {
                            f fVar5 = this.f39931i;
                            if (fVar5.f39878j) {
                                if (!fVar.f39871c || !fVar2.f39871c) {
                                    return;
                                }
                                u(f39891k, fVar4.f39875g + fVar4.f39874f, fVar5.f39875g - fVar5.f39874f, fVar.f39874f + fVar.f39880l.get(0).f39875g, fVar2.f39880l.get(0).f39875g - fVar2.f39874f, fA2, iB);
                                this.f39927e.e(f39891k[0]);
                                this.f39924b.f40005f.f39927e.e(f39891k[1]);
                            }
                        }
                        f fVar6 = this.f39930h;
                        if (!fVar6.f39871c || !this.f39931i.f39871c || !fVar.f39871c || !fVar2.f39871c) {
                            return;
                        }
                        u(f39891k, this.f39930h.f39874f + fVar6.f39880l.get(0).f39875g, this.f39931i.f39880l.get(0).f39875g - this.f39931i.f39874f, fVar.f39874f + fVar.f39880l.get(0).f39875g, fVar2.f39880l.get(0).f39875g - fVar2.f39874f, fA2, iB);
                        this.f39927e.e(f39891k[0]);
                        this.f39924b.f40005f.f39927e.e(f39891k[1]);
                    } else if (z10 && z12) {
                        if (!this.f39930h.f39871c || !this.f39931i.f39871c) {
                            return;
                        }
                        float fA3 = this.f39924b.A();
                        int i13 = this.f39930h.f39880l.get(0).f39875g + this.f39930h.f39874f;
                        int i14 = this.f39931i.f39880l.get(0).f39875g - this.f39931i.f39874f;
                        if (iB == -1 || iB == 0) {
                            int iG = g(i14 - i13, 0);
                            int i15 = (int) ((iG * fA3) + 0.5f);
                            int iG2 = g(i15, 1);
                            if (i15 != iG2) {
                                iG = (int) ((iG2 / fA3) + 0.5f);
                            }
                            this.f39927e.e(iG);
                            this.f39924b.f40005f.f39927e.e(iG2);
                        } else if (iB == 1) {
                            int iG3 = g(i14 - i13, 0);
                            int i16 = (int) ((iG3 / fA3) + 0.5f);
                            int iG4 = g(i16, 1);
                            if (i16 != iG4) {
                                iG3 = (int) ((iG4 * fA3) + 0.5f);
                            }
                            this.f39927e.e(iG3);
                            this.f39924b.f40005f.f39927e.e(iG4);
                        }
                    } else if (z11 && z13) {
                        if (!fVar.f39871c || !fVar2.f39871c) {
                            return;
                        }
                        float fA4 = this.f39924b.A();
                        int i17 = fVar.f39880l.get(0).f39875g + fVar.f39874f;
                        int i18 = fVar2.f39880l.get(0).f39875g - fVar2.f39874f;
                        if (iB == -1) {
                            int iG5 = g(i18 - i17, 1);
                            int i19 = (int) ((iG5 / fA4) + 0.5f);
                            int iG6 = g(i19, 0);
                            if (i19 != iG6) {
                                iG5 = (int) ((iG6 * fA4) + 0.5f);
                            }
                            this.f39927e.e(iG6);
                            this.f39924b.f40005f.f39927e.e(iG5);
                        } else if (iB == 0) {
                            int iG7 = g(i18 - i17, 1);
                            int i20 = (int) ((iG7 * fA4) + 0.5f);
                            int iG8 = g(i20, 0);
                            if (i20 != iG8) {
                                iG7 = (int) ((iG8 / fA4) + 0.5f);
                            }
                            this.f39927e.e(iG8);
                            this.f39924b.f40005f.f39927e.e(iG7);
                        } else if (iB == 1) {
                        }
                    }
                } else {
                    int iB2 = eVar2.B();
                    if (iB2 != -1) {
                        if (iB2 == 0) {
                            iA = (int) ((r1.f40005f.f39927e.f39875g / this.f39924b.A()) + 0.5f);
                        } else if (iB2 != 1) {
                            iA = 0;
                        } else {
                            androidx.constraintlayout.core.widgets.e eVar3 = this.f39924b;
                            f10 = eVar3.f40005f.f39927e.f39875g;
                            fA = eVar3.A();
                        }
                        this.f39927e.e(iA);
                    } else {
                        androidx.constraintlayout.core.widgets.e eVar4 = this.f39924b;
                        f10 = eVar4.f40005f.f39927e.f39875g;
                        fA = eVar4.A();
                    }
                    iA = (int) ((fA * f10) + 0.5f);
                    this.f39927e.e(iA);
                }
            }
        }
        f fVar7 = this.f39930h;
        if (fVar7.f39871c) {
            f fVar8 = this.f39931i;
            if (fVar8.f39871c) {
                if (fVar7.f39878j && fVar8.f39878j && this.f39927e.f39878j) {
                    return;
                }
                if (!this.f39927e.f39878j && this.f39926d == e.b.MATCH_CONSTRAINT) {
                    androidx.constraintlayout.core.widgets.e eVar5 = this.f39924b;
                    if (eVar5.f40039w == 0 && !eVar5.B0()) {
                        f fVar9 = this.f39930h.f39880l.get(0);
                        f fVar10 = this.f39931i.f39880l.get(0);
                        int i21 = fVar9.f39875g;
                        f fVar11 = this.f39930h;
                        int i22 = i21 + fVar11.f39874f;
                        int i23 = fVar10.f39875g + this.f39931i.f39874f;
                        fVar11.e(i22);
                        this.f39931i.e(i23);
                        this.f39927e.e(i23 - i22);
                        return;
                    }
                }
                if (!this.f39927e.f39878j && this.f39926d == e.b.MATCH_CONSTRAINT && this.f39923a == 1 && this.f39930h.f39880l.size() > 0 && this.f39931i.f39880l.size() > 0) {
                    int iMin = Math.min((this.f39931i.f39880l.get(0).f39875g + this.f39931i.f39874f) - (this.f39930h.f39880l.get(0).f39875g + this.f39930h.f39874f), this.f39927e.f39881m);
                    androidx.constraintlayout.core.widgets.e eVar6 = this.f39924b;
                    int i24 = eVar6.A;
                    int iMax = Math.max(eVar6.f40045z, iMin);
                    if (i24 > 0) {
                        iMax = Math.min(i24, iMax);
                    }
                    this.f39927e.e(iMax);
                }
                if (this.f39927e.f39878j) {
                    f fVar12 = this.f39930h.f39880l.get(0);
                    f fVar13 = this.f39931i.f39880l.get(0);
                    int i25 = fVar12.f39875g + this.f39930h.f39874f;
                    int i26 = fVar13.f39875g + this.f39931i.f39874f;
                    float fE = this.f39924b.E();
                    if (fVar12 == fVar13) {
                        i25 = fVar12.f39875g;
                        i26 = fVar13.f39875g;
                        fE = 0.5f;
                    }
                    this.f39930h.e((int) ((((i26 - i25) - this.f39927e.f39875g) * fE) + i25 + 0.5f));
                    this.f39931i.e(this.f39930h.f39875g + this.f39927e.f39875g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void d() {
        androidx.constraintlayout.core.widgets.e eVarU;
        androidx.constraintlayout.core.widgets.e eVarU2;
        androidx.constraintlayout.core.widgets.e eVar = this.f39924b;
        if (eVar.f39995a) {
            this.f39927e.e(eVar.m0());
        }
        if (this.f39927e.f39878j) {
            e.b bVar = this.f39926d;
            e.b bVar2 = e.b.MATCH_PARENT;
            if (bVar == bVar2 && (eVarU = this.f39924b.U()) != null && (eVarU.H() == e.b.FIXED || eVarU.H() == bVar2)) {
                b(this.f39930h, eVarU.f40003e.f39930h, this.f39924b.Q.g());
                b(this.f39931i, eVarU.f40003e.f39931i, -this.f39924b.S.g());
                return;
            }
        } else {
            e.b bVarH = this.f39924b.H();
            this.f39926d = bVarH;
            if (bVarH != e.b.MATCH_CONSTRAINT) {
                e.b bVar3 = e.b.MATCH_PARENT;
                if (bVarH == bVar3 && (eVarU2 = this.f39924b.U()) != null && (eVarU2.H() == e.b.FIXED || eVarU2.H() == bVar3)) {
                    int iM0 = (eVarU2.m0() - this.f39924b.Q.g()) - this.f39924b.S.g();
                    b(this.f39930h, eVarU2.f40003e.f39930h, this.f39924b.Q.g());
                    b(this.f39931i, eVarU2.f40003e.f39931i, -this.f39924b.S.g());
                    this.f39927e.e(iM0);
                    return;
                }
                if (this.f39926d == e.b.FIXED) {
                    this.f39927e.e(this.f39924b.m0());
                }
            }
        }
        g gVar = this.f39927e;
        if (gVar.f39878j) {
            androidx.constraintlayout.core.widgets.e eVar2 = this.f39924b;
            if (eVar2.f39995a) {
                androidx.constraintlayout.core.widgets.d[] dVarArr = eVar2.Y;
                androidx.constraintlayout.core.widgets.d dVar = dVarArr[0];
                androidx.constraintlayout.core.widgets.d dVar2 = dVar.f39965f;
                if (dVar2 != null && dVarArr[1].f39965f != null) {
                    if (eVar2.B0()) {
                        this.f39930h.f39874f = this.f39924b.Y[0].g();
                        this.f39931i.f39874f = -this.f39924b.Y[1].g();
                        return;
                    }
                    f fVarH = h(this.f39924b.Y[0]);
                    if (fVarH != null) {
                        b(this.f39930h, fVarH, this.f39924b.Y[0].g());
                    }
                    f fVarH2 = h(this.f39924b.Y[1]);
                    if (fVarH2 != null) {
                        b(this.f39931i, fVarH2, -this.f39924b.Y[1].g());
                    }
                    this.f39930h.f39870b = true;
                    this.f39931i.f39870b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f39930h, fVarH3, this.f39924b.Y[0].g());
                        b(this.f39931i, this.f39930h, this.f39927e.f39875g);
                        return;
                    }
                    return;
                }
                androidx.constraintlayout.core.widgets.d dVar3 = dVarArr[1];
                if (dVar3.f39965f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f39931i, fVarH4, -this.f39924b.Y[1].g());
                        b(this.f39930h, this.f39931i, -this.f39927e.f39875g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof androidx.constraintlayout.core.widgets.i) || eVar2.U() == null || this.f39924b.r(d.a.CENTER).f39965f != null) {
                    return;
                }
                b(this.f39930h, this.f39924b.U().f40003e.f39930h, this.f39924b.o0());
                b(this.f39931i, this.f39930h, this.f39927e.f39875g);
                return;
            }
        }
        if (this.f39926d == e.b.MATCH_CONSTRAINT) {
            androidx.constraintlayout.core.widgets.e eVar3 = this.f39924b;
            int i10 = eVar3.f40039w;
            if (i10 == 2) {
                androidx.constraintlayout.core.widgets.e eVarU3 = eVar3.U();
                if (eVarU3 != null) {
                    g gVar2 = eVarU3.f40005f.f39927e;
                    this.f39927e.f39880l.add(gVar2);
                    gVar2.f39879k.add(this.f39927e);
                    g gVar3 = this.f39927e;
                    gVar3.f39870b = true;
                    gVar3.f39879k.add(this.f39930h);
                    this.f39927e.f39879k.add(this.f39931i);
                }
            } else if (i10 == 3) {
                if (eVar3.f40041x == 3) {
                    this.f39930h.f39869a = this;
                    this.f39931i.f39869a = this;
                    n nVar = eVar3.f40005f;
                    nVar.f39930h.f39869a = this;
                    nVar.f39931i.f39869a = this;
                    gVar.f39869a = this;
                    if (eVar3.D0()) {
                        this.f39927e.f39880l.add(this.f39924b.f40005f.f39927e);
                        this.f39924b.f40005f.f39927e.f39879k.add(this.f39927e);
                        n nVar2 = this.f39924b.f40005f;
                        nVar2.f39927e.f39869a = this;
                        this.f39927e.f39880l.add(nVar2.f39930h);
                        this.f39927e.f39880l.add(this.f39924b.f40005f.f39931i);
                        this.f39924b.f40005f.f39930h.f39879k.add(this.f39927e);
                        this.f39924b.f40005f.f39931i.f39879k.add(this.f39927e);
                    } else if (this.f39924b.B0()) {
                        this.f39924b.f40005f.f39927e.f39880l.add(this.f39927e);
                        this.f39927e.f39879k.add(this.f39924b.f40005f.f39927e);
                    } else {
                        this.f39924b.f40005f.f39927e.f39880l.add(this.f39927e);
                    }
                } else {
                    g gVar4 = eVar3.f40005f.f39927e;
                    gVar.f39880l.add(gVar4);
                    gVar4.f39879k.add(this.f39927e);
                    this.f39924b.f40005f.f39930h.f39879k.add(this.f39927e);
                    this.f39924b.f40005f.f39931i.f39879k.add(this.f39927e);
                    g gVar5 = this.f39927e;
                    gVar5.f39870b = true;
                    gVar5.f39879k.add(this.f39930h);
                    this.f39927e.f39879k.add(this.f39931i);
                    this.f39930h.f39880l.add(this.f39927e);
                    this.f39931i.f39880l.add(this.f39927e);
                }
            }
        }
        androidx.constraintlayout.core.widgets.e eVar4 = this.f39924b;
        androidx.constraintlayout.core.widgets.d[] dVarArr2 = eVar4.Y;
        androidx.constraintlayout.core.widgets.d dVar4 = dVarArr2[0];
        androidx.constraintlayout.core.widgets.d dVar5 = dVar4.f39965f;
        if (dVar5 != null && dVarArr2[1].f39965f != null) {
            if (eVar4.B0()) {
                this.f39930h.f39874f = this.f39924b.Y[0].g();
                this.f39931i.f39874f = -this.f39924b.Y[1].g();
                return;
            }
            f fVarH5 = h(this.f39924b.Y[0]);
            f fVarH6 = h(this.f39924b.Y[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.f39932j = p.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f39930h, fVarH7, this.f39924b.Y[0].g());
                c(this.f39931i, this.f39930h, 1, this.f39927e);
                return;
            }
            return;
        }
        androidx.constraintlayout.core.widgets.d dVar6 = dVarArr2[1];
        if (dVar6.f39965f != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f39931i, fVarH8, -this.f39924b.Y[1].g());
                c(this.f39930h, this.f39931i, -1, this.f39927e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof androidx.constraintlayout.core.widgets.i) || eVar4.U() == null) {
            return;
        }
        b(this.f39930h, this.f39924b.U().f40003e.f39930h, this.f39924b.o0());
        c(this.f39931i, this.f39930h, 1, this.f39927e);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    public void e() {
        f fVar = this.f39930h;
        if (fVar.f39878j) {
            this.f39924b.g2(fVar.f39875g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void f() {
        this.f39925c = null;
        this.f39930h.c();
        this.f39931i.c();
        this.f39927e.c();
        this.f39929g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void n() {
        this.f39929g = false;
        this.f39930h.c();
        this.f39930h.f39878j = false;
        this.f39931i.c();
        this.f39931i.f39878j = false;
        this.f39927e.f39878j = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    boolean p() {
        return this.f39926d != e.b.MATCH_CONSTRAINT || this.f39924b.f40039w == 0;
    }

    public String toString() {
        return "HorizontalRun " + this.f39924b.y();
    }
}
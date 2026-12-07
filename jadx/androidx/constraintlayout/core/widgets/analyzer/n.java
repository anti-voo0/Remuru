package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.f;
import androidx.constraintlayout.core.widgets.analyzer.p;
import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.e;

/* JADX INFO: compiled from: VerticalWidgetRun.java */
/* JADX INFO: loaded from: classes2.dex */
public class n extends p {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final boolean f39904m = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f39905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f39906l;

    /* JADX INFO: compiled from: VerticalWidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39907a;

        static {
            int[] iArr = new int[p.b.values().length];
            f39907a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39907a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39907a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(androidx.constraintlayout.core.widgets.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f39905k = fVar;
        this.f39906l = null;
        this.f39930h.f39873e = f.a.TOP;
        this.f39931i.f39873e = f.a.BOTTOM;
        fVar.f39873e = f.a.BASELINE;
        this.f39928f = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p, androidx.constraintlayout.core.widgets.analyzer.d
    public void a(d dVar) {
        float f10;
        float fA;
        int iA;
        int i10 = a.f39907a[this.f39932j.ordinal()];
        if (i10 != 1 && i10 != 2 && i10 == 3) {
            androidx.constraintlayout.core.widgets.e eVar = this.f39924b;
            q(dVar, eVar.R, eVar.T, 1);
            return;
        }
        g gVar = this.f39927e;
        if (gVar.f39871c && !gVar.f39878j && this.f39926d == e.b.MATCH_CONSTRAINT) {
            androidx.constraintlayout.core.widgets.e eVar2 = this.f39924b;
            int i11 = eVar2.f40041x;
            if (i11 == 2) {
                androidx.constraintlayout.core.widgets.e eVarU = eVar2.U();
                if (eVarU != null) {
                    if (eVarU.f40005f.f39927e.f39878j) {
                        this.f39927e.e((int) ((r7.f39875g * this.f39924b.E) + 0.5f));
                    }
                }
            } else if (i11 == 3 && eVar2.f40003e.f39927e.f39878j) {
                int iB = eVar2.B();
                if (iB != -1) {
                    if (iB == 0) {
                        iA = (int) ((this.f39924b.A() * r7.f40003e.f39927e.f39875g) + 0.5f);
                    } else if (iB != 1) {
                        iA = 0;
                    } else {
                        androidx.constraintlayout.core.widgets.e eVar3 = this.f39924b;
                        f10 = eVar3.f40003e.f39927e.f39875g;
                        fA = eVar3.A();
                    }
                    this.f39927e.e(iA);
                } else {
                    androidx.constraintlayout.core.widgets.e eVar4 = this.f39924b;
                    f10 = eVar4.f40003e.f39927e.f39875g;
                    fA = eVar4.A();
                }
                iA = (int) ((f10 / fA) + 0.5f);
                this.f39927e.e(iA);
            }
        }
        f fVar = this.f39930h;
        if (fVar.f39871c) {
            f fVar2 = this.f39931i;
            if (fVar2.f39871c) {
                if (fVar.f39878j && fVar2.f39878j && this.f39927e.f39878j) {
                    return;
                }
                if (!this.f39927e.f39878j && this.f39926d == e.b.MATCH_CONSTRAINT) {
                    androidx.constraintlayout.core.widgets.e eVar5 = this.f39924b;
                    if (eVar5.f40039w == 0 && !eVar5.D0()) {
                        f fVar3 = this.f39930h.f39880l.get(0);
                        f fVar4 = this.f39931i.f39880l.get(0);
                        int i12 = fVar3.f39875g;
                        f fVar5 = this.f39930h;
                        int i13 = i12 + fVar5.f39874f;
                        int i14 = fVar4.f39875g + this.f39931i.f39874f;
                        fVar5.e(i13);
                        this.f39931i.e(i14);
                        this.f39927e.e(i14 - i13);
                        return;
                    }
                }
                if (!this.f39927e.f39878j && this.f39926d == e.b.MATCH_CONSTRAINT && this.f39923a == 1 && this.f39930h.f39880l.size() > 0 && this.f39931i.f39880l.size() > 0) {
                    f fVar6 = this.f39930h.f39880l.get(0);
                    int i15 = (this.f39931i.f39880l.get(0).f39875g + this.f39931i.f39874f) - (fVar6.f39875g + this.f39930h.f39874f);
                    g gVar2 = this.f39927e;
                    int i16 = gVar2.f39881m;
                    if (i15 < i16) {
                        gVar2.e(i15);
                    } else {
                        gVar2.e(i16);
                    }
                }
                if (this.f39927e.f39878j && this.f39930h.f39880l.size() > 0 && this.f39931i.f39880l.size() > 0) {
                    f fVar7 = this.f39930h.f39880l.get(0);
                    f fVar8 = this.f39931i.f39880l.get(0);
                    int i17 = fVar7.f39875g + this.f39930h.f39874f;
                    int i18 = fVar8.f39875g + this.f39931i.f39874f;
                    float fG0 = this.f39924b.g0();
                    if (fVar7 == fVar8) {
                        i17 = fVar7.f39875g;
                        i18 = fVar8.f39875g;
                        fG0 = 0.5f;
                    }
                    this.f39930h.e((int) ((((i18 - i17) - this.f39927e.f39875g) * fG0) + i17 + 0.5f));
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
            this.f39927e.e(eVar.D());
        }
        if (!this.f39927e.f39878j) {
            this.f39926d = this.f39924b.j0();
            if (this.f39924b.q0()) {
                this.f39906l = new androidx.constraintlayout.core.widgets.analyzer.a(this);
            }
            e.b bVar = this.f39926d;
            if (bVar != e.b.MATCH_CONSTRAINT) {
                if (bVar == e.b.MATCH_PARENT && (eVarU2 = this.f39924b.U()) != null && eVarU2.j0() == e.b.FIXED) {
                    int iD = (eVarU2.D() - this.f39924b.R.g()) - this.f39924b.T.g();
                    b(this.f39930h, eVarU2.f40005f.f39930h, this.f39924b.R.g());
                    b(this.f39931i, eVarU2.f40005f.f39931i, -this.f39924b.T.g());
                    this.f39927e.e(iD);
                    return;
                }
                if (this.f39926d == e.b.FIXED) {
                    this.f39927e.e(this.f39924b.D());
                }
            }
        } else if (this.f39926d == e.b.MATCH_PARENT && (eVarU = this.f39924b.U()) != null && eVarU.j0() == e.b.FIXED) {
            b(this.f39930h, eVarU.f40005f.f39930h, this.f39924b.R.g());
            b(this.f39931i, eVarU.f40005f.f39931i, -this.f39924b.T.g());
            return;
        }
        g gVar = this.f39927e;
        boolean z10 = gVar.f39878j;
        if (z10) {
            androidx.constraintlayout.core.widgets.e eVar2 = this.f39924b;
            if (eVar2.f39995a) {
                androidx.constraintlayout.core.widgets.d[] dVarArr = eVar2.Y;
                androidx.constraintlayout.core.widgets.d dVar = dVarArr[2];
                androidx.constraintlayout.core.widgets.d dVar2 = dVar.f39965f;
                if (dVar2 != null && dVarArr[3].f39965f != null) {
                    if (eVar2.D0()) {
                        this.f39930h.f39874f = this.f39924b.Y[2].g();
                        this.f39931i.f39874f = -this.f39924b.Y[3].g();
                    } else {
                        f fVarH = h(this.f39924b.Y[2]);
                        if (fVarH != null) {
                            b(this.f39930h, fVarH, this.f39924b.Y[2].g());
                        }
                        f fVarH2 = h(this.f39924b.Y[3]);
                        if (fVarH2 != null) {
                            b(this.f39931i, fVarH2, -this.f39924b.Y[3].g());
                        }
                        this.f39930h.f39870b = true;
                        this.f39931i.f39870b = true;
                    }
                    if (this.f39924b.q0()) {
                        b(this.f39905k, this.f39930h, this.f39924b.t());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f39930h, fVarH3, this.f39924b.Y[2].g());
                        b(this.f39931i, this.f39930h, this.f39927e.f39875g);
                        if (this.f39924b.q0()) {
                            b(this.f39905k, this.f39930h, this.f39924b.t());
                            return;
                        }
                        return;
                    }
                    return;
                }
                androidx.constraintlayout.core.widgets.d dVar3 = dVarArr[3];
                if (dVar3.f39965f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f39931i, fVarH4, -this.f39924b.Y[3].g());
                        b(this.f39930h, this.f39931i, -this.f39927e.f39875g);
                    }
                    if (this.f39924b.q0()) {
                        b(this.f39905k, this.f39930h, this.f39924b.t());
                        return;
                    }
                    return;
                }
                androidx.constraintlayout.core.widgets.d dVar4 = dVarArr[4];
                if (dVar4.f39965f != null) {
                    f fVarH5 = h(dVar4);
                    if (fVarH5 != null) {
                        b(this.f39905k, fVarH5, 0);
                        b(this.f39930h, this.f39905k, -this.f39924b.t());
                        b(this.f39931i, this.f39930h, this.f39927e.f39875g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof androidx.constraintlayout.core.widgets.i) || eVar2.U() == null || this.f39924b.r(d.a.CENTER).f39965f != null) {
                    return;
                }
                b(this.f39930h, this.f39924b.U().f40005f.f39930h, this.f39924b.p0());
                b(this.f39931i, this.f39930h, this.f39927e.f39875g);
                if (this.f39924b.q0()) {
                    b(this.f39905k, this.f39930h, this.f39924b.t());
                    return;
                }
                return;
            }
        }
        if (z10 || this.f39926d != e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            androidx.constraintlayout.core.widgets.e eVar3 = this.f39924b;
            int i10 = eVar3.f40041x;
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
            } else if (i10 == 3 && !eVar3.D0()) {
                androidx.constraintlayout.core.widgets.e eVar4 = this.f39924b;
                if (eVar4.f40039w != 3) {
                    g gVar4 = eVar4.f40003e.f39927e;
                    this.f39927e.f39880l.add(gVar4);
                    gVar4.f39879k.add(this.f39927e);
                    g gVar5 = this.f39927e;
                    gVar5.f39870b = true;
                    gVar5.f39879k.add(this.f39930h);
                    this.f39927e.f39879k.add(this.f39931i);
                }
            }
        }
        androidx.constraintlayout.core.widgets.e eVar5 = this.f39924b;
        androidx.constraintlayout.core.widgets.d[] dVarArr2 = eVar5.Y;
        androidx.constraintlayout.core.widgets.d dVar5 = dVarArr2[2];
        androidx.constraintlayout.core.widgets.d dVar6 = dVar5.f39965f;
        if (dVar6 != null && dVarArr2[3].f39965f != null) {
            if (eVar5.D0()) {
                this.f39930h.f39874f = this.f39924b.Y[2].g();
                this.f39931i.f39874f = -this.f39924b.Y[3].g();
            } else {
                f fVarH6 = h(this.f39924b.Y[2]);
                f fVarH7 = h(this.f39924b.Y[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.f39932j = p.b.CENTER;
            }
            if (this.f39924b.q0()) {
                c(this.f39905k, this.f39930h, 1, this.f39906l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = h(dVar5);
            if (fVarH8 != null) {
                b(this.f39930h, fVarH8, this.f39924b.Y[2].g());
                c(this.f39931i, this.f39930h, 1, this.f39927e);
                if (this.f39924b.q0()) {
                    c(this.f39905k, this.f39930h, 1, this.f39906l);
                }
                e.b bVar2 = this.f39926d;
                e.b bVar3 = e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f39924b.A() > 0.0f) {
                    l lVar = this.f39924b.f40003e;
                    if (lVar.f39926d == bVar3) {
                        lVar.f39927e.f39879k.add(this.f39927e);
                        this.f39927e.f39880l.add(this.f39924b.f40003e.f39927e);
                        this.f39927e.f39869a = this;
                    }
                }
            }
        } else {
            androidx.constraintlayout.core.widgets.d dVar7 = dVarArr2[3];
            if (dVar7.f39965f != null) {
                f fVarH9 = h(dVar7);
                if (fVarH9 != null) {
                    b(this.f39931i, fVarH9, -this.f39924b.Y[3].g());
                    c(this.f39930h, this.f39931i, -1, this.f39927e);
                    if (this.f39924b.q0()) {
                        c(this.f39905k, this.f39930h, 1, this.f39906l);
                    }
                }
            } else {
                androidx.constraintlayout.core.widgets.d dVar8 = dVarArr2[4];
                if (dVar8.f39965f != null) {
                    f fVarH10 = h(dVar8);
                    if (fVarH10 != null) {
                        b(this.f39905k, fVarH10, 0);
                        c(this.f39930h, this.f39905k, -1, this.f39906l);
                        c(this.f39931i, this.f39930h, 1, this.f39927e);
                    }
                } else if (!(eVar5 instanceof androidx.constraintlayout.core.widgets.i) && eVar5.U() != null) {
                    b(this.f39930h, this.f39924b.U().f40005f.f39930h, this.f39924b.p0());
                    c(this.f39931i, this.f39930h, 1, this.f39927e);
                    if (this.f39924b.q0()) {
                        c(this.f39905k, this.f39930h, 1, this.f39906l);
                    }
                    e.b bVar4 = this.f39926d;
                    e.b bVar5 = e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f39924b.A() > 0.0f) {
                        l lVar2 = this.f39924b.f40003e;
                        if (lVar2.f39926d == bVar5) {
                            lVar2.f39927e.f39879k.add(this.f39927e);
                            this.f39927e.f39880l.add(this.f39924b.f40003e.f39927e);
                            this.f39927e.f39869a = this;
                        }
                    }
                }
            }
        }
        if (this.f39927e.f39880l.size() == 0) {
            this.f39927e.f39871c = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    public void e() {
        f fVar = this.f39930h;
        if (fVar.f39878j) {
            this.f39924b.h2(fVar.f39875g);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    void f() {
        this.f39925c = null;
        this.f39930h.c();
        this.f39931i.c();
        this.f39905k.c();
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
        this.f39905k.c();
        this.f39905k.f39878j = false;
        this.f39927e.f39878j = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.p
    boolean p() {
        return this.f39926d != e.b.MATCH_CONSTRAINT || this.f39924b.f40041x == 0;
    }

    public String toString() {
        return "VerticalRun " + this.f39924b.y();
    }
}
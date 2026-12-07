package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.d;
import androidx.constraintlayout.core.widgets.e;

/* JADX INFO: compiled from: WidgetRun.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f39923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    androidx.constraintlayout.core.widgets.e f39924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f39925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e.b f39926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f39927e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f39928f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f39929g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f39930h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f39931i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected b f39932j = b.NONE;

    /* JADX INFO: compiled from: WidgetRun.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f39933a;

        static {
            int[] iArr = new int[d.a.values().length];
            f39933a = iArr;
            try {
                iArr[d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39933a[d.a.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39933a[d.a.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39933a[d.a.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f39933a[d.a.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: WidgetRun.java */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public p(androidx.constraintlayout.core.widgets.e eVar) {
        this.f39924b = eVar;
    }

    private void o(int i10, int i11) {
        int i12 = this.f39923a;
        if (i12 == 0) {
            this.f39927e.e(g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f39927e.e(Math.min(g(this.f39927e.f39881m, i10), i11));
            return;
        }
        if (i12 == 2) {
            androidx.constraintlayout.core.widgets.e eVarU = this.f39924b.U();
            if (eVarU != null) {
                if ((i10 == 0 ? eVarU.f40003e : eVarU.f40005f).f39927e.f39878j) {
                    this.f39927e.e(g((int) ((r9.f39875g * (i10 == 0 ? this.f39924b.B : this.f39924b.E)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        androidx.constraintlayout.core.widgets.e eVar = this.f39924b;
        p pVar = eVar.f40003e;
        e.b bVar = pVar.f39926d;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && pVar.f39923a == 3) {
            n nVar = eVar.f40005f;
            if (nVar.f39926d == bVar2 && nVar.f39923a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            pVar = eVar.f40005f;
        }
        if (pVar.f39927e.f39878j) {
            float fA = eVar.A();
            this.f39927e.e(i10 == 1 ? (int) ((pVar.f39927e.f39875g / fA) + 0.5f) : (int) ((fA * pVar.f39927e.f39875g) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public void a(d dVar) {
    }

    protected final void b(f fVar, f fVar2, int i10) {
        fVar.f39880l.add(fVar2);
        fVar.f39874f = i10;
        fVar2.f39879k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.f39880l.add(fVar2);
        fVar.f39880l.add(this.f39927e);
        fVar.f39876h = i10;
        fVar.f39877i = gVar;
        fVar2.f39879k.add(fVar);
        gVar.f39879k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i10, int i11) {
        if (i11 == 0) {
            androidx.constraintlayout.core.widgets.e eVar = this.f39924b;
            int i12 = eVar.A;
            int iMax = Math.max(eVar.f40045z, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            androidx.constraintlayout.core.widgets.e eVar2 = this.f39924b;
            int i13 = eVar2.D;
            int iMax2 = Math.max(eVar2.C, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    protected final f h(androidx.constraintlayout.core.widgets.d dVar) {
        androidx.constraintlayout.core.widgets.d dVar2 = dVar.f39965f;
        if (dVar2 == null) {
            return null;
        }
        androidx.constraintlayout.core.widgets.e eVar = dVar2.f39963d;
        int i10 = a.f39933a[dVar2.f39964e.ordinal()];
        if (i10 == 1) {
            return eVar.f40003e.f39930h;
        }
        if (i10 == 2) {
            return eVar.f40003e.f39931i;
        }
        if (i10 == 3) {
            return eVar.f40005f.f39930h;
        }
        if (i10 == 4) {
            return eVar.f40005f.f39905k;
        }
        if (i10 != 5) {
            return null;
        }
        return eVar.f40005f.f39931i;
    }

    protected final f i(androidx.constraintlayout.core.widgets.d dVar, int i10) {
        androidx.constraintlayout.core.widgets.d dVar2 = dVar.f39965f;
        if (dVar2 == null) {
            return null;
        }
        androidx.constraintlayout.core.widgets.e eVar = dVar2.f39963d;
        p pVar = i10 == 0 ? eVar.f40003e : eVar.f40005f;
        int i11 = a.f39933a[dVar2.f39964e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f39931i;
        }
        return pVar.f39930h;
    }

    public long j() {
        if (this.f39927e.f39878j) {
            return r0.f39875g;
        }
        return 0L;
    }

    public boolean k() {
        int size = this.f39930h.f39880l.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f39930h.f39880l.get(i11).f39872d != this) {
                i10++;
            }
        }
        int size2 = this.f39931i.f39880l.size();
        for (int i12 = 0; i12 < size2; i12++) {
            if (this.f39931i.f39880l.get(i12).f39872d != this) {
                i10++;
            }
        }
        return i10 >= 2;
    }

    public boolean l() {
        return this.f39927e.f39878j;
    }

    public boolean m() {
        return this.f39929g;
    }

    abstract void n();

    abstract boolean p();

    protected void q(d dVar, androidx.constraintlayout.core.widgets.d dVar2, androidx.constraintlayout.core.widgets.d dVar3, int i10) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f39878j && fVarH2.f39878j) {
            int iG = dVar2.g() + fVarH.f39875g;
            int iG2 = fVarH2.f39875g - dVar3.g();
            int i11 = iG2 - iG;
            if (!this.f39927e.f39878j && this.f39926d == e.b.MATCH_CONSTRAINT) {
                o(i10, i11);
            }
            g gVar = this.f39927e;
            if (gVar.f39878j) {
                if (gVar.f39875g == i11) {
                    this.f39930h.e(iG);
                    this.f39931i.e(iG2);
                    return;
                }
                float fE = i10 == 0 ? this.f39924b.E() : this.f39924b.g0();
                if (fVarH == fVarH2) {
                    iG = fVarH.f39875g;
                    iG2 = fVarH2.f39875g;
                    fE = 0.5f;
                }
                this.f39930h.e((int) ((((iG2 - iG) - this.f39927e.f39875g) * fE) + iG + 0.5f));
                this.f39931i.e(this.f39930h.f39875g + this.f39927e.f39875g);
            }
        }
    }

    protected void r(d dVar) {
    }

    protected void s(d dVar) {
    }

    public long t(int i10) {
        g gVar = this.f39927e;
        if (!gVar.f39878j) {
            return 0L;
        }
        long j10 = gVar.f39875g;
        return k() ? j10 + ((long) (this.f39930h.f39874f - this.f39931i.f39874f)) : i10 == 0 ? j10 + ((long) this.f39930h.f39874f) : j10 - ((long) this.f39931i.f39874f);
    }
}
package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.e;
import java.util.ArrayList;

/* JADX INFO: compiled from: ChainHead.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f39936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f39937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f39938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f39939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f39940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f39941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f39942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList<e> f39943h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f39944i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f39945j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f39946k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f39947l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f39948m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f39949n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f39950o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f39951p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f39952q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f39953r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f39954s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f39955t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f39956u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f39957v;

    public c(e eVar, int i10, boolean z10) {
        this.f39936a = eVar;
        this.f39951p = i10;
        this.f39952q = z10;
    }

    private void b() {
        int i10 = this.f39951p * 2;
        e eVar = this.f39936a;
        this.f39950o = true;
        e eVar2 = eVar;
        boolean z10 = false;
        while (!z10) {
            this.f39944i++;
            e[] eVarArr = eVar.P0;
            int i11 = this.f39951p;
            e eVar3 = null;
            eVarArr[i11] = null;
            eVar.O0[i11] = null;
            if (eVar.l0() != 8) {
                this.f39947l++;
                e.b bVarZ = eVar.z(this.f39951p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarZ != bVar) {
                    this.f39948m = eVar.M(this.f39951p) + this.f39948m;
                }
                int iG = eVar.Y[i10].g() + this.f39948m;
                this.f39948m = iG;
                int i12 = i10 + 1;
                this.f39948m = eVar.Y[i12].g() + iG;
                int iG2 = eVar.Y[i10].g() + this.f39949n;
                this.f39949n = iG2;
                this.f39949n = eVar.Y[i12].g() + iG2;
                if (this.f39937b == null) {
                    this.f39937b = eVar;
                }
                this.f39939d = eVar;
                e.b[] bVarArr = eVar.f39998b0;
                int i13 = this.f39951p;
                if (bVarArr[i13] == bVar) {
                    int i14 = eVar.f40043y[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f39945j++;
                        float f10 = eVar.N0[i13];
                        if (f10 > 0.0f) {
                            this.f39946k += f10;
                        }
                        if (k(eVar, i13)) {
                            if (f10 < 0.0f) {
                                this.f39953r = true;
                            } else {
                                this.f39954s = true;
                            }
                            if (this.f39943h == null) {
                                this.f39943h = new ArrayList<>();
                            }
                            this.f39943h.add(eVar);
                        }
                        if (this.f39941f == null) {
                            this.f39941f = eVar;
                        }
                        e eVar4 = this.f39942g;
                        if (eVar4 != null) {
                            eVar4.O0[this.f39951p] = eVar;
                        }
                        this.f39942g = eVar;
                    }
                    if (this.f39951p == 0) {
                        if (eVar.f40039w != 0 || eVar.f40045z != 0 || eVar.A != 0) {
                            this.f39950o = false;
                        }
                    } else if (eVar.f40041x != 0 || eVar.C != 0 || eVar.D != 0) {
                        this.f39950o = false;
                    }
                    if (eVar.f40006f0 != 0.0f) {
                        this.f39950o = false;
                        this.f39956u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.P0[this.f39951p] = eVar;
            }
            d dVar = eVar.Y[i10 + 1].f39965f;
            if (dVar != null) {
                e eVar5 = dVar.f39963d;
                d dVar2 = eVar5.Y[i10].f39965f;
                if (dVar2 != null && dVar2.f39963d == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z10 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f39937b;
        if (eVar6 != null) {
            this.f39948m -= eVar6.Y[i10].g();
        }
        e eVar7 = this.f39939d;
        if (eVar7 != null) {
            this.f39948m -= eVar7.Y[i10 + 1].g();
        }
        this.f39938c = eVar;
        if (this.f39951p == 0 && this.f39952q) {
            this.f39940e = eVar;
        } else {
            this.f39940e = this.f39936a;
        }
        this.f39955t = this.f39954s && this.f39953r;
    }

    private static boolean k(e eVar, int i10) {
        if (eVar.l0() == 8 || eVar.f39998b0[i10] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = eVar.f40043y[i10];
        return i11 == 0 || i11 == 3;
    }

    public void a() {
        if (!this.f39957v) {
            b();
        }
        this.f39957v = true;
    }

    public e c() {
        return this.f39936a;
    }

    public e d() {
        return this.f39941f;
    }

    public e e() {
        return this.f39937b;
    }

    public e f() {
        return this.f39940e;
    }

    public e g() {
        return this.f39938c;
    }

    public e h() {
        return this.f39942g;
    }

    public e i() {
        return this.f39939d;
    }

    public float j() {
        return this.f39946k;
    }
}
package androidx.constraintlayout.core;

import androidx.camera.core.k;
import androidx.compose.material3.ob;
import androidx.constraintlayout.core.e;
import androidx.constraintlayout.core.i;
import java.util.ArrayList;

/* JADX INFO: compiled from: ArrayRow.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements e.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f38589g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final boolean f38590h = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f38595e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f38591a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f38592b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f38593c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<i> f38594d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f38596f = false;

    /* JADX INFO: compiled from: ArrayRow.java */
    public interface a {
        void clear();

        int e();

        int f(i iVar);

        boolean g(i iVar);

        i h(int i10);

        void i(i iVar, float f10);

        float j(i iVar);

        void k(float f10);

        void l(i iVar, float f10, boolean z10);

        void m();

        float n(i iVar, boolean z10);

        int o();

        void p();

        float q(b bVar, boolean z10);

        float r(int i10);
    }

    public b() {
    }

    private i B(boolean[] zArr, i iVar) {
        i.a aVar;
        int iE = this.f38595e.e();
        i iVar2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iE; i10++) {
            float fR = this.f38595e.r(i10);
            if (fR < 0.0f) {
                i iVarH = this.f38595e.h(i10);
                if ((zArr == null || !zArr[iVarH.f38845c]) && iVarH != iVar && (((aVar = iVarH.f38852j) == i.a.SLACK || aVar == i.a.ERROR) && fR < f10)) {
                    f10 = fR;
                    iVar2 = iVarH;
                }
            }
        }
        return iVar2;
    }

    private boolean z(i iVar, e eVar) {
        return iVar.f38855m <= 1;
    }

    public i A(i iVar) {
        return B(null, iVar);
    }

    void C(i iVar) {
        i iVar2 = this.f38591a;
        if (iVar2 != null) {
            this.f38595e.i(iVar2, -1.0f);
            this.f38591a.f38846d = -1;
            this.f38591a = null;
        }
        float fN = this.f38595e.n(iVar, true) * (-1.0f);
        this.f38591a = iVar;
        if (fN == 1.0f) {
            return;
        }
        this.f38592b /= fN;
        this.f38595e.k(fN);
    }

    public void D() {
        this.f38591a = null;
        this.f38595e.clear();
        this.f38592b = 0.0f;
        this.f38596f = false;
    }

    int E() {
        return this.f38595e.o() + (this.f38591a != null ? 4 : 0) + 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    String F() {
        boolean z10;
        String strA = k.a(this.f38591a == null ? "0" : "" + this.f38591a, " = ");
        if (this.f38592b != 0.0f) {
            StringBuilder sbA = ob.a(strA);
            sbA.append(this.f38592b);
            strA = sbA.toString();
            z10 = true;
        } else {
            z10 = false;
        }
        int iE = this.f38595e.e();
        for (int i10 = 0; i10 < iE; i10++) {
            i iVarH = this.f38595e.h(i10);
            if (iVarH != null) {
                float fR = this.f38595e.r(i10);
                if (fR != 0.0f) {
                    String string = iVarH.toString();
                    if (!z10) {
                        if (fR < 0.0f) {
                            strA = k.a(strA, "- ");
                            fR *= -1.0f;
                        }
                        strA = fR == 1.0f ? k.a(strA, string) : strA + fR + " " + string;
                        z10 = true;
                    } else if (fR > 0.0f) {
                        strA = k.a(strA, " + ");
                        if (fR == 1.0f) {
                        }
                        z10 = true;
                    } else {
                        strA = k.a(strA, " - ");
                        fR *= -1.0f;
                        if (fR == 1.0f) {
                        }
                        z10 = true;
                    }
                }
            }
        }
        return !z10 ? k.a(strA, "0.0") : strA;
    }

    public void G(e eVar, i iVar, boolean z10) {
        if (iVar == null || !iVar.f38856n) {
            return;
        }
        float fJ = this.f38595e.j(iVar);
        this.f38592b = (iVar.f38858p * fJ) + this.f38592b;
        this.f38595e.n(iVar, z10);
        if (z10) {
            iVar.g(this);
        }
        this.f38595e.l(eVar.f38788o.f38600d[iVar.f38857o], fJ, z10);
        if (e.f38772y && this.f38595e.e() == 0) {
            this.f38596f = true;
            eVar.f38775b = true;
        }
    }

    @Override // androidx.constraintlayout.core.e.a
    public void a(e eVar, i iVar, boolean z10) {
        if (iVar == null || !iVar.f38849g) {
            return;
        }
        float fJ = this.f38595e.j(iVar);
        this.f38592b = (iVar.f38848f * fJ) + this.f38592b;
        this.f38595e.n(iVar, z10);
        if (z10) {
            iVar.g(this);
        }
        if (e.f38772y && this.f38595e.e() == 0) {
            this.f38596f = true;
            eVar.f38775b = true;
        }
    }

    @Override // androidx.constraintlayout.core.e.a
    public void b(e eVar, b bVar, boolean z10) {
        float fQ = this.f38595e.q(bVar, z10);
        this.f38592b = (bVar.f38592b * fQ) + this.f38592b;
        if (z10) {
            bVar.f38591a.g(this);
        }
        if (e.f38772y && this.f38591a != null && this.f38595e.e() == 0) {
            this.f38596f = true;
            eVar.f38775b = true;
        }
    }

    @Override // androidx.constraintlayout.core.e.a
    public i c(e eVar, boolean[] zArr) {
        return B(zArr, null);
    }

    @Override // androidx.constraintlayout.core.e.a
    public void clear() {
        this.f38595e.clear();
        this.f38591a = null;
        this.f38592b = 0.0f;
    }

    @Override // androidx.constraintlayout.core.e.a
    public void d(e eVar) {
        if (eVar.f38781h.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int iE = this.f38595e.e();
            for (int i10 = 0; i10 < iE; i10++) {
                i iVarH = this.f38595e.h(i10);
                if (iVarH.f38846d != -1 || iVarH.f38849g || iVarH.f38856n) {
                    this.f38594d.add(iVarH);
                }
            }
            int size = this.f38594d.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    i iVar = this.f38594d.get(i11);
                    if (iVar.f38849g) {
                        a(eVar, iVar, true);
                    } else if (iVar.f38856n) {
                        G(eVar, iVar, true);
                    } else {
                        b(eVar, eVar.f38781h[iVar.f38846d], true);
                    }
                }
                this.f38594d.clear();
            } else {
                z10 = true;
            }
        }
        if (e.f38772y && this.f38591a != null && this.f38595e.e() == 0) {
            this.f38596f = true;
            eVar.f38775b = true;
        }
    }

    @Override // androidx.constraintlayout.core.e.a
    public void e(e.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f38591a = null;
            this.f38595e.clear();
            for (int i10 = 0; i10 < bVar.f38595e.e(); i10++) {
                this.f38595e.l(bVar.f38595e.h(i10), bVar.f38595e.r(i10), true);
            }
        }
    }

    @Override // androidx.constraintlayout.core.e.a
    public void f(i iVar) {
        int i10 = iVar.f38847e;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f38595e.i(iVar, f10);
    }

    public b g(e eVar, int i10) {
        this.f38595e.i(eVar.q(i10, "ep"), 1.0f);
        this.f38595e.i(eVar.q(i10, "em"), -1.0f);
        return this;
    }

    @Override // androidx.constraintlayout.core.e.a
    public i getKey() {
        return this.f38591a;
    }

    b h(i iVar, int i10) {
        this.f38595e.i(iVar, i10);
        return this;
    }

    boolean i(e eVar) {
        boolean z10;
        i iVarJ = j(eVar);
        if (iVarJ == null) {
            z10 = true;
        } else {
            C(iVarJ);
            z10 = false;
        }
        if (this.f38595e.e() == 0) {
            this.f38596f = true;
        }
        return z10;
    }

    @Override // androidx.constraintlayout.core.e.a
    public boolean isEmpty() {
        return this.f38591a == null && this.f38592b == 0.0f && this.f38595e.e() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    i j(e eVar) {
        int iE = this.f38595e.e();
        i iVar = null;
        i iVar2 = null;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < iE; i10++) {
            float fR = this.f38595e.r(i10);
            i iVarH = this.f38595e.h(i10);
            if (iVarH.f38852j == i.a.UNRESTRICTED) {
                if (iVar == null) {
                    z10 = iVarH.f38855m <= 1;
                } else if (f10 > fR) {
                    if (iVarH.f38855m <= 1) {
                    }
                } else if (!z10 && iVarH.f38855m <= 1) {
                    f10 = fR;
                    iVar = iVarH;
                    z10 = true;
                }
                f10 = fR;
                iVar = iVarH;
            } else if (iVar == null && fR < 0.0f) {
                if (iVar2 == null) {
                    z11 = iVarH.f38855m <= 1;
                } else if (f11 > fR) {
                    if (iVarH.f38855m <= 1) {
                    }
                } else if (!z11 && iVarH.f38855m <= 1) {
                    f11 = fR;
                    iVar2 = iVarH;
                    z11 = true;
                }
                f11 = fR;
                iVar2 = iVarH;
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    b k(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11) {
        if (iVar2 == iVar3) {
            this.f38595e.i(iVar, 1.0f);
            this.f38595e.i(iVar4, 1.0f);
            this.f38595e.i(iVar2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f38595e.i(iVar, 1.0f);
            this.f38595e.i(iVar2, -1.0f);
            this.f38595e.i(iVar3, -1.0f);
            this.f38595e.i(iVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f38592b = (-i10) + i11;
                return this;
            }
        } else {
            if (f10 <= 0.0f) {
                this.f38595e.i(iVar, -1.0f);
                this.f38595e.i(iVar2, 1.0f);
                this.f38592b = i10;
                return this;
            }
            if (f10 >= 1.0f) {
                this.f38595e.i(iVar4, -1.0f);
                this.f38595e.i(iVar3, 1.0f);
                this.f38592b = -i11;
                return this;
            }
            float f11 = 1.0f - f10;
            this.f38595e.i(iVar, f11 * 1.0f);
            this.f38595e.i(iVar2, f11 * (-1.0f));
            this.f38595e.i(iVar3, (-1.0f) * f10);
            this.f38595e.i(iVar4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f38592b = (i11 * f10) + ((-i10) * f11);
                return this;
            }
        }
        return this;
    }

    b l(i iVar, int i10) {
        this.f38591a = iVar;
        float f10 = i10;
        iVar.f38848f = f10;
        this.f38592b = f10;
        this.f38596f = true;
        return this;
    }

    b m(i iVar, i iVar2, float f10) {
        this.f38595e.i(iVar, -1.0f);
        this.f38595e.i(iVar2, f10);
        return this;
    }

    public b n(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f38595e.i(iVar, -1.0f);
        this.f38595e.i(iVar2, 1.0f);
        this.f38595e.i(iVar3, f10);
        this.f38595e.i(iVar4, -f10);
        return this;
    }

    public b o(float f10, float f11, float f12, i iVar, int i10, i iVar2, int i11, i iVar3, int i12, i iVar4, int i13) {
        if (f11 == 0.0f || f10 == f12) {
            this.f38592b = ((-i10) - i11) + i12 + i13;
            this.f38595e.i(iVar, 1.0f);
            this.f38595e.i(iVar2, -1.0f);
            this.f38595e.i(iVar4, 1.0f);
            this.f38595e.i(iVar3, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.f38592b = (i13 * f13) + (i12 * f13) + ((-i10) - i11);
        this.f38595e.i(iVar, 1.0f);
        this.f38595e.i(iVar2, -1.0f);
        this.f38595e.i(iVar4, f13);
        this.f38595e.i(iVar3, -f13);
        return this;
    }

    public b p(float f10, float f11, float f12, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f38592b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f38595e.i(iVar, 1.0f);
            this.f38595e.i(iVar2, -1.0f);
            this.f38595e.i(iVar4, 1.0f);
            this.f38595e.i(iVar3, -1.0f);
            return this;
        }
        if (f10 == 0.0f) {
            this.f38595e.i(iVar, 1.0f);
            this.f38595e.i(iVar2, -1.0f);
            return this;
        }
        if (f12 == 0.0f) {
            this.f38595e.i(iVar3, 1.0f);
            this.f38595e.i(iVar4, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.f38595e.i(iVar, 1.0f);
        this.f38595e.i(iVar2, -1.0f);
        this.f38595e.i(iVar4, f13);
        this.f38595e.i(iVar3, -f13);
        return this;
    }

    public b q(i iVar, int i10) {
        if (i10 < 0) {
            this.f38592b = i10 * (-1);
            this.f38595e.i(iVar, 1.0f);
            return this;
        }
        this.f38592b = i10;
        this.f38595e.i(iVar, -1.0f);
        return this;
    }

    public b r(i iVar, i iVar2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f38592b = i10;
        }
        if (z10) {
            this.f38595e.i(iVar, 1.0f);
            this.f38595e.i(iVar2, -1.0f);
            return this;
        }
        this.f38595e.i(iVar, -1.0f);
        this.f38595e.i(iVar2, 1.0f);
        return this;
    }

    public b s(i iVar, int i10, i iVar2) {
        this.f38592b = i10;
        this.f38595e.i(iVar, -1.0f);
        return this;
    }

    public b t(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f38592b = i10;
        }
        if (z10) {
            this.f38595e.i(iVar, 1.0f);
            this.f38595e.i(iVar2, -1.0f);
            this.f38595e.i(iVar3, -1.0f);
            return this;
        }
        this.f38595e.i(iVar, -1.0f);
        this.f38595e.i(iVar2, 1.0f);
        this.f38595e.i(iVar3, 1.0f);
        return this;
    }

    public String toString() {
        return F();
    }

    public b u(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f38592b = i10;
        }
        if (z10) {
            this.f38595e.i(iVar, 1.0f);
            this.f38595e.i(iVar2, -1.0f);
            this.f38595e.i(iVar3, 1.0f);
            return this;
        }
        this.f38595e.i(iVar, -1.0f);
        this.f38595e.i(iVar2, 1.0f);
        this.f38595e.i(iVar3, -1.0f);
        return this;
    }

    public b v(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f38595e.i(iVar3, 0.5f);
        this.f38595e.i(iVar4, 0.5f);
        this.f38595e.i(iVar, -0.5f);
        this.f38595e.i(iVar2, -0.5f);
        this.f38592b = -f10;
        return this;
    }

    void w() {
        float f10 = this.f38592b;
        if (f10 < 0.0f) {
            this.f38592b = f10 * (-1.0f);
            this.f38595e.m();
        }
    }

    boolean x() {
        i iVar = this.f38591a;
        if (iVar != null) {
            return iVar.f38852j == i.a.UNRESTRICTED || this.f38592b >= 0.0f;
        }
        return false;
    }

    boolean y(i iVar) {
        return this.f38595e.g(iVar);
    }

    public b(c cVar) {
        this.f38595e = new androidx.constraintlayout.core.a(this, cVar);
    }
}
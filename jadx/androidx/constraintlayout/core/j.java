package androidx.constraintlayout.core;

import androidx.camera.core.k;
import androidx.compose.material3.ob;
import androidx.constraintlayout.core.b;
import java.util.Arrays;

/* JADX INFO: compiled from: SolverVariableValues.java */
/* JADX INFO: loaded from: classes2.dex */
public class j implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final boolean f38860n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final boolean f38861o = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static float f38862p = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38863a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f38864b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f38865c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f38866d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f38867e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f38868f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f38869g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f38870h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f38871i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f38872j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f38873k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f38874l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f38875m;

    j(b bVar, c cVar) {
        this.f38874l = bVar;
        this.f38875m = cVar;
        clear();
    }

    private void a(i iVar, int i10) {
        int[] iArr;
        int i11 = iVar.f38845c % this.f38865c;
        int[] iArr2 = this.f38866d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f38867e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f38867e[i10] = -1;
    }

    private void b(int i10, i iVar, float f10) {
        this.f38868f[i10] = iVar.f38845c;
        this.f38869g[i10] = f10;
        this.f38870h[i10] = -1;
        this.f38871i[i10] = -1;
        iVar.a(this.f38874l);
        iVar.f38855m++;
        this.f38872j++;
    }

    private void c() {
        for (int i10 = 0; i10 < this.f38865c; i10++) {
            if (this.f38866d[i10] != -1) {
                String string = hashCode() + " hash [" + i10 + "] => ";
                int i11 = this.f38866d[i10];
                boolean z10 = false;
                while (!z10) {
                    StringBuilder sbA = androidx.camera.core.processing.util.e.a(string, " ");
                    sbA.append(this.f38868f[i11]);
                    string = sbA.toString();
                    int i12 = this.f38867e[i11];
                    if (i12 != -1) {
                        i11 = i12;
                    } else {
                        z10 = true;
                    }
                }
                System.out.println(string);
            }
        }
    }

    private int d() {
        for (int i10 = 0; i10 < this.f38864b; i10++) {
            if (this.f38868f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void s() {
        int i10 = this.f38864b * 2;
        this.f38868f = Arrays.copyOf(this.f38868f, i10);
        this.f38869g = Arrays.copyOf(this.f38869g, i10);
        this.f38870h = Arrays.copyOf(this.f38870h, i10);
        this.f38871i = Arrays.copyOf(this.f38871i, i10);
        this.f38867e = Arrays.copyOf(this.f38867e, i10);
        for (int i11 = this.f38864b; i11 < i10; i11++) {
            this.f38868f[i11] = -1;
            this.f38867e[i11] = -1;
        }
        this.f38864b = i10;
    }

    private void t(int i10, i iVar, float f10) {
        int iD = d();
        b(iD, iVar, f10);
        if (i10 != -1) {
            this.f38870h[iD] = i10;
            int[] iArr = this.f38871i;
            iArr[iD] = iArr[i10];
            iArr[i10] = iD;
        } else {
            this.f38870h[iD] = -1;
            if (this.f38872j > 0) {
                this.f38871i[iD] = this.f38873k;
                this.f38873k = iD;
            } else {
                this.f38871i[iD] = -1;
            }
        }
        int i11 = this.f38871i[iD];
        if (i11 != -1) {
            this.f38870h[i11] = iD;
        }
        a(iVar, iD);
    }

    private void u(i iVar) {
        int[] iArr;
        int i10;
        int i11 = iVar.f38845c;
        int i12 = i11 % this.f38865c;
        int[] iArr2 = this.f38866d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f38868f[i13] == i11) {
            int[] iArr3 = this.f38867e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f38867e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f38868f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f38868f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void clear() {
        int i10 = this.f38872j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarH = h(i11);
            if (iVarH != null) {
                iVarH.g(this.f38874l);
            }
        }
        for (int i12 = 0; i12 < this.f38864b; i12++) {
            this.f38868f[i12] = -1;
            this.f38867e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f38865c; i13++) {
            this.f38866d[i13] = -1;
        }
        this.f38872j = 0;
        this.f38873k = -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int e() {
        return this.f38872j;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int f(i iVar) {
        if (this.f38872j != 0 && iVar != null) {
            int i10 = iVar.f38845c;
            int i11 = this.f38866d[i10 % this.f38865c];
            if (i11 == -1) {
                return -1;
            }
            if (this.f38868f[i11] == i10) {
                return i11;
            }
            do {
                i11 = this.f38867e[i11];
                if (i11 == -1) {
                    break;
                }
            } while (this.f38868f[i11] != i10);
            if (i11 != -1 && this.f38868f[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public boolean g(i iVar) {
        return f(iVar) != -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public i h(int i10) {
        int i11 = this.f38872j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f38873k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f38875m.f38600d[this.f38868f[i12]];
            }
            i12 = this.f38871i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void i(i iVar, float f10) {
        float f11 = f38862p;
        if (f10 > (-f11) && f10 < f11) {
            n(iVar, true);
            return;
        }
        if (this.f38872j == 0) {
            b(0, iVar, f10);
            a(iVar, 0);
            this.f38873k = 0;
            return;
        }
        int iF = f(iVar);
        if (iF != -1) {
            this.f38869g[iF] = f10;
            return;
        }
        if (this.f38872j + 1 >= this.f38864b) {
            s();
        }
        int i10 = this.f38872j;
        int i11 = this.f38873k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f38868f[i11];
            int i15 = iVar.f38845c;
            if (i14 == i15) {
                this.f38869g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f38871i[i11];
            if (i11 == -1) {
                break;
            }
        }
        t(i12, iVar, f10);
    }

    @Override // androidx.constraintlayout.core.b.a
    public float j(i iVar) {
        int iF = f(iVar);
        if (iF != -1) {
            return this.f38869g[iF];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void k(float f10) {
        int i10 = this.f38872j;
        int i11 = this.f38873k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f38869g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f38871i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public void l(i iVar, float f10, boolean z10) {
        float f11 = f38862p;
        if (f10 <= (-f11) || f10 >= f11) {
            int iF = f(iVar);
            if (iF == -1) {
                i(iVar, f10);
                return;
            }
            float[] fArr = this.f38869g;
            float f12 = fArr[iF] + f10;
            fArr[iF] = f12;
            float f13 = f38862p;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iF] = 0.0f;
            n(iVar, z10);
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public void m() {
        int i10 = this.f38872j;
        int i11 = this.f38873k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f38869g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f38871i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public float n(i iVar, boolean z10) {
        int iF = f(iVar);
        if (iF == -1) {
            return 0.0f;
        }
        u(iVar);
        float f10 = this.f38869g[iF];
        if (this.f38873k == iF) {
            this.f38873k = this.f38871i[iF];
        }
        this.f38868f[iF] = -1;
        int[] iArr = this.f38870h;
        int i10 = iArr[iF];
        if (i10 != -1) {
            int[] iArr2 = this.f38871i;
            iArr2[i10] = iArr2[iF];
        }
        int i11 = this.f38871i[iF];
        if (i11 != -1) {
            iArr[i11] = iArr[iF];
        }
        this.f38872j--;
        iVar.f38855m--;
        if (z10) {
            iVar.g(this.f38874l);
        }
        return f10;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int o() {
        return 0;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void p() {
        int i10 = this.f38872j;
        System.out.print("{ ");
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarH = h(i11);
            if (iVarH != null) {
                System.out.print(iVarH + " = " + r(i11) + " ");
            }
        }
        System.out.println(" }");
    }

    @Override // androidx.constraintlayout.core.b.a
    public float q(b bVar, boolean z10) {
        float fJ = j(bVar.f38591a);
        n(bVar.f38591a, z10);
        j jVar = (j) bVar.f38595e;
        int iE = jVar.e();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iE) {
            int i12 = jVar.f38868f[i11];
            if (i12 != -1) {
                l(this.f38875m.f38600d[i12], jVar.f38869g[i11] * fJ, z10);
                i10++;
            }
            i11++;
        }
        return fJ;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float r(int i10) {
        int i11 = this.f38872j;
        int i12 = this.f38873k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f38869g[i12];
            }
            i12 = this.f38871i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    public String toString() {
        String strA;
        String strA2;
        String strA3 = hashCode() + " { ";
        int i10 = this.f38872j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarH = h(i11);
            if (iVarH != null) {
                String str = strA3 + iVarH + " = " + r(i11) + " ";
                int iF = f(iVarH);
                String strA4 = k.a(str, "[p: ");
                if (this.f38870h[iF] != -1) {
                    StringBuilder sbA = ob.a(strA4);
                    sbA.append(this.f38875m.f38600d[this.f38868f[this.f38870h[iF]]]);
                    strA = sbA.toString();
                } else {
                    strA = k.a(strA4, "none");
                }
                String strA5 = k.a(strA, ", n: ");
                if (this.f38871i[iF] != -1) {
                    StringBuilder sbA2 = ob.a(strA5);
                    sbA2.append(this.f38875m.f38600d[this.f38868f[this.f38871i[iF]]]);
                    strA2 = sbA2.toString();
                } else {
                    strA2 = k.a(strA5, "none");
                }
                strA3 = k.a(strA2, "]");
            }
        }
        return k.a(strA3, " }");
    }
}
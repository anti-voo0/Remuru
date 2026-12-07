package androidx.constraintlayout.core;

import androidx.camera.core.k;
import androidx.compose.material3.ob;
import androidx.constraintlayout.core.b;
import java.util.Arrays;

/* JADX INFO: compiled from: ArrayLinkedVariables.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final boolean f38575l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f38576m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f38577n = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f38579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f38580c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f38578a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f38581d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f38582e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f38583f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f38584g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f38585h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38586i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38587j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f38588k = false;

    a(b bVar, c cVar) {
        this.f38579b = bVar;
        this.f38580c = cVar;
    }

    public int a() {
        return this.f38586i;
    }

    public final int b(int i10) {
        return this.f38583f[i10];
    }

    public final int c(int i10) {
        return this.f38584g[i10];
    }

    @Override // androidx.constraintlayout.core.b.a
    public final void clear() {
        int i10 = this.f38586i;
        for (int i11 = 0; i10 != -1 && i11 < this.f38578a; i11++) {
            i iVar = this.f38580c.f38600d[this.f38583f[i10]];
            if (iVar != null) {
                iVar.g(this.f38579b);
            }
            i10 = this.f38584g[i10];
        }
        this.f38586i = -1;
        this.f38587j = -1;
        this.f38588k = false;
        this.f38578a = 0;
    }

    i d() {
        i iVar = this.f38582e;
        if (iVar != null) {
            return iVar;
        }
        int i10 = this.f38586i;
        i iVar2 = null;
        for (int i11 = 0; i10 != -1 && i11 < this.f38578a; i11++) {
            if (this.f38585h[i10] < 0.0f) {
                i iVar3 = this.f38580c.f38600d[this.f38583f[i10]];
                if (iVar2 == null || iVar2.f38847e < iVar3.f38847e) {
                    iVar2 = iVar3;
                }
            }
            i10 = this.f38584g[i10];
        }
        return iVar2;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int e() {
        return this.f38578a;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int f(i iVar) {
        int i10 = this.f38586i;
        if (i10 == -1) {
            return -1;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f38578a; i11++) {
            if (this.f38583f[i10] == iVar.f38845c) {
                return i10;
            }
            i10 = this.f38584g[i10];
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.b.a
    public boolean g(i iVar) {
        int i10 = this.f38586i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f38578a; i11++) {
            if (this.f38583f[i10] == iVar.f38845c) {
                return true;
            }
            i10 = this.f38584g[i10];
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.b.a
    public i h(int i10) {
        int i11 = this.f38586i;
        for (int i12 = 0; i11 != -1 && i12 < this.f38578a; i12++) {
            if (i12 == i10) {
                return this.f38580c.f38600d[this.f38583f[i11]];
            }
            i11 = this.f38584g[i11];
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.b.a
    public final void i(i iVar, float f10) {
        if (f10 == 0.0f) {
            n(iVar, true);
            return;
        }
        int i10 = this.f38586i;
        if (i10 == -1) {
            this.f38586i = 0;
            this.f38585h[0] = f10;
            this.f38583f[0] = iVar.f38845c;
            this.f38584g[0] = -1;
            iVar.f38855m++;
            iVar.a(this.f38579b);
            this.f38578a++;
            if (this.f38588k) {
                return;
            }
            int i11 = this.f38587j + 1;
            this.f38587j = i11;
            int[] iArr = this.f38583f;
            if (i11 >= iArr.length) {
                this.f38588k = true;
                this.f38587j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f38578a; i13++) {
            int i14 = this.f38583f[i10];
            int i15 = iVar.f38845c;
            if (i14 == i15) {
                this.f38585h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f38584g[i10];
        }
        int length = this.f38587j;
        int i16 = length + 1;
        if (this.f38588k) {
            int[] iArr2 = this.f38583f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f38583f;
        if (length >= iArr3.length && this.f38578a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f38583f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f38583f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f38581d * 2;
            this.f38581d = i18;
            this.f38588k = false;
            this.f38587j = length - 1;
            this.f38585h = Arrays.copyOf(this.f38585h, i18);
            this.f38583f = Arrays.copyOf(this.f38583f, this.f38581d);
            this.f38584g = Arrays.copyOf(this.f38584g, this.f38581d);
        }
        this.f38583f[length] = iVar.f38845c;
        this.f38585h[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f38584g;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f38584g[length] = this.f38586i;
            this.f38586i = length;
        }
        iVar.f38855m++;
        iVar.a(this.f38579b);
        int i19 = this.f38578a + 1;
        this.f38578a = i19;
        if (!this.f38588k) {
            this.f38587j++;
        }
        int[] iArr7 = this.f38583f;
        if (i19 >= iArr7.length) {
            this.f38588k = true;
        }
        if (this.f38587j >= iArr7.length) {
            this.f38588k = true;
            this.f38587j = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public final float j(i iVar) {
        int i10 = this.f38586i;
        for (int i11 = 0; i10 != -1 && i11 < this.f38578a; i11++) {
            if (this.f38583f[i10] == iVar.f38845c) {
                return this.f38585h[i10];
            }
            i10 = this.f38584g[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void k(float f10) {
        int i10 = this.f38586i;
        for (int i11 = 0; i10 != -1 && i11 < this.f38578a; i11++) {
            float[] fArr = this.f38585h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f38584g[i10];
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public void l(i iVar, float f10, boolean z10) {
        float f11 = f38577n;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f38586i;
            if (i10 == -1) {
                this.f38586i = 0;
                this.f38585h[0] = f10;
                this.f38583f[0] = iVar.f38845c;
                this.f38584g[0] = -1;
                iVar.f38855m++;
                iVar.a(this.f38579b);
                this.f38578a++;
                if (this.f38588k) {
                    return;
                }
                int i11 = this.f38587j + 1;
                this.f38587j = i11;
                int[] iArr = this.f38583f;
                if (i11 >= iArr.length) {
                    this.f38588k = true;
                    this.f38587j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f38578a; i13++) {
                int i14 = this.f38583f[i10];
                int i15 = iVar.f38845c;
                if (i14 == i15) {
                    float[] fArr = this.f38585h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f38577n;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f38586i) {
                            this.f38586i = this.f38584g[i10];
                        } else {
                            int[] iArr2 = this.f38584g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            iVar.g(this.f38579b);
                        }
                        if (this.f38588k) {
                            this.f38587j = i10;
                        }
                        iVar.f38855m--;
                        this.f38578a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f38584g[i10];
            }
            int length = this.f38587j;
            int i16 = length + 1;
            if (this.f38588k) {
                int[] iArr3 = this.f38583f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f38583f;
            if (length >= iArr4.length && this.f38578a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f38583f;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f38583f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f38581d * 2;
                this.f38581d = i18;
                this.f38588k = false;
                this.f38587j = length - 1;
                this.f38585h = Arrays.copyOf(this.f38585h, i18);
                this.f38583f = Arrays.copyOf(this.f38583f, this.f38581d);
                this.f38584g = Arrays.copyOf(this.f38584g, this.f38581d);
            }
            this.f38583f[length] = iVar.f38845c;
            this.f38585h[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f38584g;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f38584g[length] = this.f38586i;
                this.f38586i = length;
            }
            iVar.f38855m++;
            iVar.a(this.f38579b);
            this.f38578a++;
            if (!this.f38588k) {
                this.f38587j++;
            }
            int i19 = this.f38587j;
            int[] iArr8 = this.f38583f;
            if (i19 >= iArr8.length) {
                this.f38588k = true;
                this.f38587j = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public void m() {
        int i10 = this.f38586i;
        for (int i11 = 0; i10 != -1 && i11 < this.f38578a; i11++) {
            float[] fArr = this.f38585h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f38584g[i10];
        }
    }

    @Override // androidx.constraintlayout.core.b.a
    public final float n(i iVar, boolean z10) {
        if (this.f38582e == iVar) {
            this.f38582e = null;
        }
        int i10 = this.f38586i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f38578a) {
            if (this.f38583f[i10] == iVar.f38845c) {
                if (i10 == this.f38586i) {
                    this.f38586i = this.f38584g[i10];
                } else {
                    int[] iArr = this.f38584g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    iVar.g(this.f38579b);
                }
                iVar.f38855m--;
                this.f38578a--;
                this.f38583f[i10] = -1;
                if (this.f38588k) {
                    this.f38587j = i10;
                }
                return this.f38585h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f38584g[i10];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.b.a
    public int o() {
        return (this.f38583f.length * 12) + 36;
    }

    @Override // androidx.constraintlayout.core.b.a
    public void p() {
        int i10 = this.f38578a;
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
        b.a aVar = bVar.f38595e;
        int iE = aVar.e();
        for (int i10 = 0; i10 < iE; i10++) {
            i iVarH = aVar.h(i10);
            l(iVarH, aVar.j(iVarH) * fJ, z10);
        }
        return fJ;
    }

    @Override // androidx.constraintlayout.core.b.a
    public float r(int i10) {
        int i11 = this.f38586i;
        for (int i12 = 0; i11 != -1 && i12 < this.f38578a; i12++) {
            if (i12 == i10) {
                return this.f38585h[i11];
            }
            i11 = this.f38584g[i11];
        }
        return 0.0f;
    }

    public final float s(int i10) {
        return this.f38585h[i10];
    }

    boolean t() {
        int i10 = this.f38586i;
        for (int i11 = 0; i10 != -1 && i11 < this.f38578a; i11++) {
            if (this.f38585h[i10] > 0.0f) {
                return true;
            }
            i10 = this.f38584g[i10];
        }
        return false;
    }

    public String toString() {
        int i10 = this.f38586i;
        String string = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f38578a; i11++) {
            StringBuilder sbA = ob.a(k.a(string, " -> "));
            sbA.append(this.f38585h[i10]);
            sbA.append(" : ");
            StringBuilder sbA2 = ob.a(sbA.toString());
            sbA2.append(this.f38580c.f38600d[this.f38583f[i10]]);
            string = sbA2.toString();
            i10 = this.f38584g[i10];
        }
        return string;
    }
}
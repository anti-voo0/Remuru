package androidx.constraintlayout.core;

import androidx.compose.material3.ob;
import androidx.constraintlayout.core.b;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: PriorityGoalRow.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends androidx.constraintlayout.core.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f38821o = 1.0E-4f;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final boolean f38822p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f38823q = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f38824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i[] f38825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i[] f38826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f38827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    b f38828m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    c f38829n;

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class a implements Comparator<i> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i iVar, i iVar2) {
            return iVar.f38845c - iVar2.f38845c;
        }
    }

    /* JADX INFO: compiled from: PriorityGoalRow.java */
    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f38831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h f38832b;

        b(h hVar) {
            this.f38832b = hVar;
        }

        public void a(i iVar) {
            for (int i10 = 0; i10 < 9; i10++) {
                float[] fArr = this.f38831a.f38851i;
                float f10 = fArr[i10] + iVar.f38851i[i10];
                fArr[i10] = f10;
                if (Math.abs(f10) < 1.0E-4f) {
                    this.f38831a.f38851i[i10] = 0.0f;
                }
            }
        }

        public boolean b(i iVar, float f10) {
            boolean z10 = true;
            if (!this.f38831a.f38843a) {
                for (int i10 = 0; i10 < 9; i10++) {
                    float f11 = iVar.f38851i[i10];
                    if (f11 != 0.0f) {
                        float f12 = f11 * f10;
                        if (Math.abs(f12) < 1.0E-4f) {
                            f12 = 0.0f;
                        }
                        this.f38831a.f38851i[i10] = f12;
                    } else {
                        this.f38831a.f38851i[i10] = 0.0f;
                    }
                }
                return true;
            }
            for (int i11 = 0; i11 < 9; i11++) {
                float[] fArr = this.f38831a.f38851i;
                float f13 = (iVar.f38851i[i11] * f10) + fArr[i11];
                fArr[i11] = f13;
                if (Math.abs(f13) < 1.0E-4f) {
                    this.f38831a.f38851i[i11] = 0.0f;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                h.this.J(this.f38831a);
            }
            return false;
        }

        public void c(i iVar) {
            this.f38831a = iVar;
        }

        public final boolean d() {
            for (int i10 = 8; i10 >= 0; i10--) {
                float f10 = this.f38831a.f38851i[i10];
                if (f10 > 0.0f) {
                    return false;
                }
                if (f10 < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public final boolean e() {
            for (int i10 = 0; i10 < 9; i10++) {
                if (this.f38831a.f38851i[i10] != 0.0f) {
                    return false;
                }
            }
            return true;
        }

        public final boolean f(i iVar) {
            int i10 = 8;
            while (true) {
                if (i10 < 0) {
                    break;
                }
                float f10 = iVar.f38851i[i10];
                float f11 = this.f38831a.f38851i[i10];
                if (f11 == f10) {
                    i10--;
                } else if (f11 < f10) {
                    return true;
                }
            }
            return false;
        }

        public void g() {
            Arrays.fill(this.f38831a.f38851i, 0.0f);
        }

        public String toString() {
            String string = "[ ";
            if (this.f38831a != null) {
                for (int i10 = 0; i10 < 9; i10++) {
                    StringBuilder sbA = ob.a(string);
                    sbA.append(this.f38831a.f38851i[i10]);
                    sbA.append(" ");
                    string = sbA.toString();
                }
            }
            StringBuilder sbA2 = androidx.camera.core.processing.util.e.a(string, "] ");
            sbA2.append(this.f38831a);
            return sbA2.toString();
        }
    }

    public h(c cVar) {
        super(cVar);
        this.f38824i = 128;
        this.f38825j = new i[128];
        this.f38826k = new i[128];
        this.f38827l = 0;
        this.f38828m = new b(this);
        this.f38829n = cVar;
    }

    private void I(i iVar) {
        int i10;
        int i11 = this.f38827l + 1;
        i[] iVarArr = this.f38825j;
        if (i11 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f38825j = iVarArr2;
            this.f38826k = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f38825j;
        int i12 = this.f38827l;
        iVarArr3[i12] = iVar;
        int i13 = i12 + 1;
        this.f38827l = i13;
        if (i13 > 1 && iVarArr3[i12].f38845c > iVar.f38845c) {
            int i14 = 0;
            while (true) {
                i10 = this.f38827l;
                if (i14 >= i10) {
                    break;
                }
                this.f38826k[i14] = this.f38825j[i14];
                i14++;
            }
            Arrays.sort(this.f38826k, 0, i10, new a());
            for (int i15 = 0; i15 < this.f38827l; i15++) {
                this.f38825j[i15] = this.f38826k[i15];
            }
        }
        iVar.f38843a = true;
        iVar.a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J(i iVar) {
        int i10 = 0;
        while (i10 < this.f38827l) {
            if (this.f38825j[i10] == iVar) {
                while (true) {
                    int i11 = this.f38827l;
                    if (i10 >= i11 - 1) {
                        this.f38827l = i11 - 1;
                        iVar.f38843a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f38825j;
                        int i12 = i10 + 1;
                        iVarArr[i10] = iVarArr[i12];
                        i10 = i12;
                    }
                }
            } else {
                i10++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.e.a
    public void b(e eVar, androidx.constraintlayout.core.b bVar, boolean z10) {
        i iVar = bVar.f38591a;
        if (iVar == null) {
            return;
        }
        b.a aVar = bVar.f38595e;
        int iE = aVar.e();
        for (int i10 = 0; i10 < iE; i10++) {
            i iVarH = aVar.h(i10);
            float fR = aVar.r(i10);
            this.f38828m.c(iVarH);
            if (this.f38828m.b(iVar, fR)) {
                I(iVarH);
            }
            this.f38592b = (bVar.f38592b * fR) + this.f38592b;
        }
        J(iVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.e.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public i c(e eVar, boolean[] zArr) {
        int i10 = -1;
        for (int i11 = 0; i11 < this.f38827l; i11++) {
            i iVar = this.f38825j[i11];
            if (!zArr[iVar.f38845c]) {
                this.f38828m.c(iVar);
                if (i10 == -1) {
                    if (this.f38828m.d()) {
                        i10 = i11;
                    }
                } else if (this.f38828m.f(this.f38825j[i10])) {
                }
            }
        }
        if (i10 == -1) {
            return null;
        }
        return this.f38825j[i10];
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.e.a
    public void clear() {
        this.f38827l = 0;
        this.f38592b = 0.0f;
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.e.a
    public void f(i iVar) {
        this.f38828m.c(iVar);
        this.f38828m.g();
        iVar.f38851i[iVar.f38847e] = 1.0f;
        I(iVar);
    }

    @Override // androidx.constraintlayout.core.b, androidx.constraintlayout.core.e.a
    public boolean isEmpty() {
        return this.f38827l == 0;
    }

    @Override // androidx.constraintlayout.core.b
    public String toString() {
        String string = " goal -> (" + this.f38592b + ") : ";
        for (int i10 = 0; i10 < this.f38827l; i10++) {
            this.f38828m.c(this.f38825j[i10]);
            StringBuilder sbA = ob.a(string);
            sbA.append(this.f38828m);
            sbA.append(" ");
            string = sbA.toString();
        }
        return string;
    }
}
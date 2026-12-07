package androidx.constraintlayout.core;

import androidx.camera.core.k;
import androidx.compose.material3.ob;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: SolverVariable.java */
/* JADX INFO: loaded from: classes2.dex */
public class i implements Comparable<i> {
    public static final int A = 6;
    public static final int B = 7;
    public static final int C = 8;
    private static int D = 1;
    private static int E = 1;
    private static int F = 1;
    private static int G = 1;
    private static int H = 1;
    static final int I = 9;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final boolean f38834r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final boolean f38835s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final boolean f38836t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f38837u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f38838v = 1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f38839w = 2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f38840x = 3;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f38841y = 4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f38842z = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f38843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f38846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f38848f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f38849g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float[] f38850h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    float[] f38851i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    a f38852j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    b[] f38853k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f38854l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f38855m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f38856n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f38857o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    float f38858p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    HashSet<b> f38859q;

    /* JADX INFO: compiled from: SolverVariable.java */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(String str, a aVar) {
        this.f38845c = -1;
        this.f38846d = -1;
        this.f38847e = 0;
        this.f38849g = false;
        this.f38850h = new float[9];
        this.f38851i = new float[9];
        this.f38853k = new b[16];
        this.f38854l = 0;
        this.f38855m = 0;
        this.f38856n = false;
        this.f38857o = -1;
        this.f38858p = 0.0f;
        this.f38859q = null;
        this.f38844b = str;
        this.f38852j = aVar;
    }

    private static String e(a aVar, String str) {
        if (str != null) {
            StringBuilder sbA = ob.a(str);
            sbA.append(E);
            return sbA.toString();
        }
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            StringBuilder sb2 = new StringBuilder("U");
            int i10 = F + 1;
            F = i10;
            sb2.append(i10);
            return sb2.toString();
        }
        if (iOrdinal == 1) {
            StringBuilder sb3 = new StringBuilder("C");
            int i11 = G + 1;
            G = i11;
            sb3.append(i11);
            return sb3.toString();
        }
        if (iOrdinal == 2) {
            StringBuilder sb4 = new StringBuilder("S");
            int i12 = D + 1;
            D = i12;
            sb4.append(i12);
            return sb4.toString();
        }
        if (iOrdinal == 3) {
            StringBuilder sb5 = new StringBuilder("e");
            int i13 = E + 1;
            E = i13;
            sb5.append(i13);
            return sb5.toString();
        }
        if (iOrdinal != 4) {
            throw new AssertionError(aVar.name());
        }
        StringBuilder sb6 = new StringBuilder("V");
        int i14 = H + 1;
        H = i14;
        sb6.append(i14);
        return sb6.toString();
    }

    static void f() {
        E++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f38854l;
            if (i10 >= i11) {
                b[] bVarArr = this.f38853k;
                if (i11 >= bVarArr.length) {
                    this.f38853k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f38853k;
                int i12 = this.f38854l;
                bVarArr2[i12] = bVar;
                this.f38854l = i12 + 1;
                return;
            }
            if (this.f38853k[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    void b() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f38850h[i10] = 0.0f;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(i iVar) {
        return this.f38845c - iVar.f38845c;
    }

    public String d() {
        return this.f38844b;
    }

    public final void g(b bVar) {
        int i10 = this.f38854l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f38853k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f38853k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f38854l--;
                return;
            }
            i11++;
        }
    }

    public void h() {
        this.f38844b = null;
        this.f38852j = a.UNKNOWN;
        this.f38847e = 0;
        this.f38845c = -1;
        this.f38846d = -1;
        this.f38848f = 0.0f;
        this.f38849g = false;
        this.f38856n = false;
        this.f38857o = -1;
        this.f38858p = 0.0f;
        int i10 = this.f38854l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f38853k[i11] = null;
        }
        this.f38854l = 0;
        this.f38855m = 0;
        this.f38843a = false;
        Arrays.fill(this.f38851i, 0.0f);
    }

    public void i(e eVar, float f10) {
        this.f38848f = f10;
        this.f38849g = true;
        this.f38856n = false;
        this.f38857o = -1;
        this.f38858p = 0.0f;
        int i10 = this.f38854l;
        this.f38846d = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f38853k[i11].a(eVar, this, false);
        }
        this.f38854l = 0;
    }

    public void j(String str) {
        this.f38844b = str;
    }

    public void k(e eVar, i iVar, float f10) {
        this.f38856n = true;
        this.f38857o = iVar.f38845c;
        this.f38858p = f10;
        int i10 = this.f38854l;
        this.f38846d = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f38853k[i11].G(eVar, this, false);
        }
        this.f38854l = 0;
        eVar.x();
    }

    public void l(a aVar, String str) {
        this.f38852j = aVar;
    }

    String m() {
        String strA = this + "[";
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = true;
        while (i10 < this.f38850h.length) {
            StringBuilder sbA = ob.a(strA);
            sbA.append(this.f38850h[i10]);
            String string = sbA.toString();
            float[] fArr = this.f38850h;
            float f10 = fArr[i10];
            if (f10 > 0.0f) {
                z10 = false;
            } else if (f10 < 0.0f) {
                z10 = true;
            }
            if (f10 != 0.0f) {
                z11 = false;
            }
            strA = i10 < fArr.length - 1 ? k.a(string, ", ") : k.a(string, "] ");
            i10++;
        }
        if (z10) {
            strA = k.a(strA, " (-)");
        }
        return z11 ? k.a(strA, " (*)") : strA;
    }

    public final void n(e eVar, b bVar) {
        int i10 = this.f38854l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f38853k[i11].b(eVar, bVar, false);
        }
        this.f38854l = 0;
    }

    public String toString() {
        if (this.f38844b != null) {
            return "" + this.f38844b;
        }
        return "" + this.f38845c;
    }

    public i(a aVar, String str) {
        this.f38845c = -1;
        this.f38846d = -1;
        this.f38847e = 0;
        this.f38849g = false;
        this.f38850h = new float[9];
        this.f38851i = new float[9];
        this.f38853k = new b[16];
        this.f38854l = 0;
        this.f38855m = 0;
        this.f38856n = false;
        this.f38857o = -1;
        this.f38858p = 0.0f;
        this.f38859q = null;
        this.f38852j = aVar;
    }
}
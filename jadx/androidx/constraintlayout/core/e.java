package androidx.constraintlayout.core;

import androidx.camera.camera2.internal.y4;
import androidx.camera.core.k;
import androidx.compose.material3.ob;
import androidx.constraintlayout.core.i;
import androidx.constraintlayout.core.widgets.d;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: LinearSystem.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static boolean A = true;
    public static boolean B = false;
    public static f C = null;
    public static long D = 0;
    public static long E = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final boolean f38766s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final boolean f38767t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final boolean f38768u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final boolean f38769v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static boolean f38770w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static boolean f38771x = true;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static boolean f38772y = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static boolean f38773z = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f38778e;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final c f38788o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f38791r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f38774a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f38775b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f38776c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap<String, i> f38777d = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f38779f = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f38780g = 32;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f38782i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f38783j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean[] f38784k = new boolean[32];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f38785l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f38786m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f38787n = 32;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private i[] f38789p = new i[1000];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f38790q = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    androidx.constraintlayout.core.b[] f38781h = new androidx.constraintlayout.core.b[32];

    /* JADX INFO: compiled from: LinearSystem.java */
    interface a {
        void a(e eVar, i iVar, boolean z10);

        void b(e eVar, androidx.constraintlayout.core.b bVar, boolean z10);

        i c(e eVar, boolean[] zArr);

        void clear();

        void d(e eVar);

        void e(a aVar);

        void f(i iVar);

        i getKey();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: LinearSystem.java */
    static class b extends androidx.constraintlayout.core.b {
        b(c cVar) {
            this.f38595e = new j(this, cVar);
        }
    }

    public e() {
        U();
        c cVar = new c();
        this.f38788o = cVar;
        this.f38778e = new h(cVar);
        if (B) {
            this.f38791r = new b(cVar);
        } else {
            this.f38791r = new androidx.constraintlayout.core.b(cVar);
        }
    }

    private int C(a aVar) throws Exception {
        float f10;
        long j10;
        for (int i10 = 0; i10 < this.f38786m; i10++) {
            androidx.constraintlayout.core.b bVar = this.f38781h[i10];
            if (bVar.f38591a.f38852j != i.a.UNRESTRICTED) {
                float f11 = 0.0f;
                if (bVar.f38592b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        f fVar = C;
                        long j11 = 1;
                        if (fVar != null) {
                            fVar.f38806o++;
                        }
                        i11++;
                        float f12 = Float.MAX_VALUE;
                        int i12 = 0;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        while (true) {
                            if (i12 >= this.f38786m) {
                                break;
                            }
                            androidx.constraintlayout.core.b bVar2 = this.f38781h[i12];
                            if (bVar2.f38591a.f38852j == i.a.UNRESTRICTED || bVar2.f38596f || bVar2.f38592b >= f11) {
                                f10 = f11;
                                j10 = j11;
                            } else if (A) {
                                int iE = bVar2.f38595e.e();
                                int i16 = 0;
                                while (i16 < iE) {
                                    float f13 = f11;
                                    i iVarH = bVar2.f38595e.h(i16);
                                    long j12 = j11;
                                    float fJ = bVar2.f38595e.j(iVarH);
                                    if (fJ > f13) {
                                        for (int i17 = 0; i17 < 9; i17++) {
                                            float f14 = iVarH.f38850h[i17] / fJ;
                                            if ((f14 < f12 && i17 == i15) || i17 > i15) {
                                                i15 = i17;
                                                i14 = iVarH.f38845c;
                                                i13 = i12;
                                                f12 = f14;
                                            }
                                        }
                                    }
                                    i16++;
                                    f11 = f13;
                                    j11 = j12;
                                }
                                f10 = f11;
                                j10 = j11;
                            } else {
                                f10 = f11;
                                j10 = j11;
                                for (int i18 = 1; i18 < this.f38785l; i18++) {
                                    i iVar = this.f38788o.f38600d[i18];
                                    float fJ2 = bVar2.f38595e.j(iVar);
                                    if (fJ2 > f10) {
                                        for (int i19 = 0; i19 < 9; i19++) {
                                            float f15 = iVar.f38850h[i19] / fJ2;
                                            if ((f15 < f12 && i19 == i15) || i19 > i15) {
                                                i15 = i19;
                                                f12 = f15;
                                                i13 = i12;
                                                i14 = i18;
                                            }
                                        }
                                    }
                                }
                            }
                            i12++;
                            f11 = f10;
                            j11 = j10;
                        }
                        float f16 = f11;
                        long j13 = j11;
                        if (i13 != -1) {
                            androidx.constraintlayout.core.b bVar3 = this.f38781h[i13];
                            bVar3.f38591a.f38846d = -1;
                            f fVar2 = C;
                            if (fVar2 != null) {
                                fVar2.f38805n += j13;
                            }
                            bVar3.C(this.f38788o.f38600d[i14]);
                            i iVar2 = bVar3.f38591a;
                            iVar2.f38846d = i13;
                            iVar2.n(this, bVar3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f38785l / 2) {
                            z10 = true;
                        }
                        f11 = f16;
                    }
                    return i11;
                }
            }
        }
        return 0;
    }

    private String F(int i10) {
        int i11 = i10 * 4;
        int i12 = i11 / 1024;
        int i13 = i12 / 1024;
        return i13 > 0 ? y4.a("", i13, " Mb") : i12 > 0 ? y4.a("", i12, " Kb") : y4.a("", i11, " bytes");
    }

    private String G(int i10) {
        return i10 == 1 ? "LOW" : i10 == 2 ? "MEDIUM" : i10 == 3 ? "HIGH" : i10 == 4 ? "HIGHEST" : i10 == 5 ? "EQUALITY" : i10 == 8 ? "FIXED" : i10 == 6 ? "BARRIER" : "NONE";
    }

    public static f J() {
        return C;
    }

    private void Q() {
        int i10 = this.f38779f * 2;
        this.f38779f = i10;
        this.f38781h = (androidx.constraintlayout.core.b[]) Arrays.copyOf(this.f38781h, i10);
        c cVar = this.f38788o;
        cVar.f38600d = (i[]) Arrays.copyOf(cVar.f38600d, this.f38779f);
        int i11 = this.f38779f;
        this.f38784k = new boolean[i11];
        this.f38780g = i11;
        this.f38787n = i11;
        f fVar = C;
        if (fVar != null) {
            fVar.f38799h++;
            fVar.f38811t = Math.max(fVar.f38811t, i11);
            f fVar2 = C;
            fVar2.E = fVar2.f38811t;
        }
    }

    private int T(a aVar, boolean z10) {
        f fVar = C;
        if (fVar != null) {
            fVar.f38803l++;
        }
        for (int i10 = 0; i10 < this.f38785l; i10++) {
            this.f38784k[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            f fVar2 = C;
            if (fVar2 != null) {
                fVar2.f38804m++;
            }
            i11++;
            if (i11 < this.f38785l * 2) {
                if (aVar.getKey() != null) {
                    this.f38784k[aVar.getKey().f38845c] = true;
                }
                i iVarC = aVar.c(this, this.f38784k);
                if (iVarC != null) {
                    boolean[] zArr = this.f38784k;
                    int i12 = iVarC.f38845c;
                    if (!zArr[i12]) {
                        zArr[i12] = true;
                    }
                }
                if (iVarC != null) {
                    float f10 = Float.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < this.f38786m; i14++) {
                        androidx.constraintlayout.core.b bVar = this.f38781h[i14];
                        if (bVar.f38591a.f38852j != i.a.UNRESTRICTED && !bVar.f38596f && bVar.y(iVarC)) {
                            float fJ = bVar.f38595e.j(iVarC);
                            if (fJ < 0.0f) {
                                float f11 = (-bVar.f38592b) / fJ;
                                if (f11 < f10) {
                                    i13 = i14;
                                    f10 = f11;
                                }
                            }
                        }
                    }
                    if (i13 > -1) {
                        androidx.constraintlayout.core.b bVar2 = this.f38781h[i13];
                        bVar2.f38591a.f38846d = -1;
                        f fVar3 = C;
                        if (fVar3 != null) {
                            fVar3.f38805n++;
                        }
                        bVar2.C(iVarC);
                        i iVar = bVar2.f38591a;
                        iVar.f38846d = i13;
                        iVar.n(this, bVar2);
                    }
                } else {
                    z11 = true;
                }
            }
            return i11;
        }
        return i11;
    }

    private void U() {
        int i10 = 0;
        if (B) {
            while (i10 < this.f38786m) {
                androidx.constraintlayout.core.b bVar = this.f38781h[i10];
                if (bVar != null) {
                    this.f38788o.f38597a.b(bVar);
                }
                this.f38781h[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.f38786m) {
            androidx.constraintlayout.core.b bVar2 = this.f38781h[i10];
            if (bVar2 != null) {
                this.f38788o.f38598b.b(bVar2);
            }
            this.f38781h[i10] = null;
            i10++;
        }
    }

    private i a(i.a aVar, String str) {
        i iVarA = this.f38788o.f38599c.a();
        if (iVarA == null) {
            iVarA = new i(aVar, str);
            iVarA.f38852j = aVar;
        } else {
            iVarA.h();
            iVarA.l(aVar, str);
        }
        int i10 = this.f38790q;
        int i11 = this.f38774a;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            this.f38774a = i12;
            this.f38789p = (i[]) Arrays.copyOf(this.f38789p, i12);
        }
        i[] iVarArr = this.f38789p;
        int i13 = this.f38790q;
        this.f38790q = i13 + 1;
        iVarArr[i13] = iVarA;
        return iVarA;
    }

    private void l(androidx.constraintlayout.core.b bVar) {
        int i10;
        if (f38772y && bVar.f38596f) {
            bVar.f38591a.i(this, bVar.f38592b);
        } else {
            androidx.constraintlayout.core.b[] bVarArr = this.f38781h;
            int i11 = this.f38786m;
            bVarArr[i11] = bVar;
            i iVar = bVar.f38591a;
            iVar.f38846d = i11;
            this.f38786m = i11 + 1;
            iVar.n(this, bVar);
        }
        if (f38772y && this.f38775b) {
            int i12 = 0;
            while (i12 < this.f38786m) {
                if (this.f38781h[i12] == null) {
                    System.out.println("WTF");
                }
                androidx.constraintlayout.core.b bVar2 = this.f38781h[i12];
                if (bVar2 != null && bVar2.f38596f) {
                    bVar2.f38591a.i(this, bVar2.f38592b);
                    if (B) {
                        this.f38788o.f38597a.b(bVar2);
                    } else {
                        this.f38788o.f38598b.b(bVar2);
                    }
                    this.f38781h[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f38786m;
                        if (i13 >= i10) {
                            break;
                        }
                        androidx.constraintlayout.core.b[] bVarArr2 = this.f38781h;
                        int i15 = i13 - 1;
                        androidx.constraintlayout.core.b bVar3 = bVarArr2[i13];
                        bVarArr2[i15] = bVar3;
                        i iVar2 = bVar3.f38591a;
                        if (iVar2.f38846d == i13) {
                            iVar2.f38846d = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f38781h[i14] = null;
                    }
                    this.f38786m = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f38775b = false;
        }
    }

    private void p() {
        for (int i10 = 0; i10 < this.f38786m; i10++) {
            androidx.constraintlayout.core.b bVar = this.f38781h[i10];
            bVar.f38591a.f38848f = bVar.f38592b;
        }
    }

    public static androidx.constraintlayout.core.b u(e eVar, i iVar, i iVar2, float f10) {
        return eVar.t().m(iVar, iVar2, f10);
    }

    private i w(String str, i.a aVar) {
        f fVar = C;
        if (fVar != null) {
            fVar.f38807p++;
        }
        if (this.f38785l + 1 >= this.f38780g) {
            Q();
        }
        i iVarA = a(aVar, null);
        iVarA.j(str);
        int i10 = this.f38776c + 1;
        this.f38776c = i10;
        this.f38785l++;
        iVarA.f38845c = i10;
        if (this.f38777d == null) {
            this.f38777d = new HashMap<>();
        }
        this.f38777d.put(str, iVarA);
        this.f38788o.f38600d[this.f38776c] = iVarA;
        return iVarA;
    }

    private void y() {
        z();
        String strA = "";
        for (int i10 = 0; i10 < this.f38786m; i10++) {
            StringBuilder sbA = ob.a(strA);
            sbA.append(this.f38781h[i10]);
            strA = k.a(sbA.toString(), "\n");
        }
        StringBuilder sbA2 = ob.a(strA);
        sbA2.append(this.f38778e);
        sbA2.append("\n");
        System.out.println(sbA2.toString());
    }

    private void z() {
        StringBuilder sb2 = new StringBuilder("Display Rows (");
        sb2.append(this.f38786m);
        sb2.append("x");
        System.out.println(android.support.v4.media.b.a(sb2, this.f38785l, ")\n"));
    }

    void A() {
        int iE = 0;
        for (int i10 = 0; i10 < this.f38779f; i10++) {
            androidx.constraintlayout.core.b bVar = this.f38781h[i10];
            if (bVar != null) {
                iE += bVar.E();
            }
        }
        int iE2 = 0;
        for (int i11 = 0; i11 < this.f38786m; i11++) {
            androidx.constraintlayout.core.b bVar2 = this.f38781h[i11];
            if (bVar2 != null) {
                iE2 += bVar2.E();
            }
        }
        PrintStream printStream = System.out;
        StringBuilder sb2 = new StringBuilder("Linear System -> Table size: ");
        sb2.append(this.f38779f);
        sb2.append(" (");
        int i12 = this.f38779f;
        sb2.append(F(i12 * i12));
        sb2.append(") -- row sizes: ");
        sb2.append(F(iE));
        sb2.append(", actual size: ");
        sb2.append(F(iE2));
        sb2.append(" rows: ");
        sb2.append(this.f38786m);
        sb2.append("/");
        sb2.append(this.f38787n);
        sb2.append(" cols: ");
        sb2.append(this.f38785l);
        sb2.append("/");
        sb2.append(this.f38780g);
        sb2.append(" 0 occupied cells, ");
        sb2.append(F(0));
        printStream.println(sb2.toString());
    }

    public void B() {
        z();
        String strA = "";
        for (int i10 = 0; i10 < this.f38786m; i10++) {
            if (this.f38781h[i10].f38591a.f38852j == i.a.UNRESTRICTED) {
                StringBuilder sbA = ob.a(strA);
                sbA.append(this.f38781h[i10].F());
                strA = k.a(sbA.toString(), "\n");
            }
        }
        StringBuilder sbA2 = ob.a(strA);
        sbA2.append(this.f38778e);
        sbA2.append("\n");
        System.out.println(sbA2.toString());
    }

    public void D(f fVar) {
        C = fVar;
    }

    public c E() {
        return this.f38788o;
    }

    a H() {
        return this.f38778e;
    }

    public int I() {
        int iE = 0;
        for (int i10 = 0; i10 < this.f38786m; i10++) {
            androidx.constraintlayout.core.b bVar = this.f38781h[i10];
            if (bVar != null) {
                iE += bVar.E();
            }
        }
        return iE;
    }

    public int K() {
        return this.f38786m;
    }

    public int L() {
        return this.f38776c;
    }

    public int M(Object obj) {
        i iVarJ = ((androidx.constraintlayout.core.widgets.d) obj).j();
        if (iVarJ != null) {
            return (int) (iVarJ.f38848f + 0.5f);
        }
        return 0;
    }

    androidx.constraintlayout.core.b N(int i10) {
        return this.f38781h[i10];
    }

    float O(String str) {
        return P(str, i.a.UNRESTRICTED).f38848f;
    }

    i P(String str, i.a aVar) {
        if (this.f38777d == null) {
            this.f38777d = new HashMap<>();
        }
        i iVar = this.f38777d.get(str);
        return iVar == null ? w(str, aVar) : iVar;
    }

    public void R() throws Exception {
        f fVar = C;
        if (fVar != null) {
            fVar.f38800i++;
        }
        if (this.f38778e.isEmpty()) {
            p();
            return;
        }
        if (!this.f38782i && !this.f38783j) {
            S(this.f38778e);
            return;
        }
        f fVar2 = C;
        if (fVar2 != null) {
            fVar2.f38813v++;
        }
        for (int i10 = 0; i10 < this.f38786m; i10++) {
            if (!this.f38781h[i10].f38596f) {
                S(this.f38778e);
                return;
            }
        }
        f fVar3 = C;
        if (fVar3 != null) {
            fVar3.f38812u++;
        }
        p();
    }

    void S(a aVar) throws Exception {
        f fVar = C;
        if (fVar != null) {
            fVar.f38817z++;
            fVar.A = Math.max(fVar.A, this.f38785l);
            f fVar2 = C;
            fVar2.B = Math.max(fVar2.B, this.f38786m);
        }
        C(aVar);
        T(aVar, false);
        p();
    }

    public void V(androidx.constraintlayout.core.b bVar) {
        i iVar;
        int i10;
        if (!bVar.f38596f || (iVar = bVar.f38591a) == null) {
            return;
        }
        int i11 = iVar.f38846d;
        if (i11 != -1) {
            while (true) {
                i10 = this.f38786m;
                if (i11 >= i10 - 1) {
                    break;
                }
                androidx.constraintlayout.core.b[] bVarArr = this.f38781h;
                int i12 = i11 + 1;
                androidx.constraintlayout.core.b bVar2 = bVarArr[i12];
                i iVar2 = bVar2.f38591a;
                if (iVar2.f38846d == i12) {
                    iVar2.f38846d = i11;
                }
                bVarArr[i11] = bVar2;
                i11 = i12;
            }
            this.f38786m = i10 - 1;
        }
        i iVar3 = bVar.f38591a;
        if (!iVar3.f38849g) {
            iVar3.i(this, bVar.f38592b);
        }
        if (B) {
            this.f38788o.f38597a.b(bVar);
        } else {
            this.f38788o.f38598b.b(bVar);
        }
    }

    public void W() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f38788o;
            i[] iVarArr = cVar.f38600d;
            if (i10 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i10];
            if (iVar != null) {
                iVar.h();
            }
            i10++;
        }
        cVar.f38599c.c(this.f38789p, this.f38790q);
        this.f38790q = 0;
        Arrays.fill(this.f38788o.f38600d, (Object) null);
        HashMap<String, i> map = this.f38777d;
        if (map != null) {
            map.clear();
        }
        this.f38776c = 0;
        this.f38778e.clear();
        this.f38785l = 1;
        for (int i11 = 0; i11 < this.f38786m; i11++) {
            androidx.constraintlayout.core.b bVar = this.f38781h[i11];
            if (bVar != null) {
                bVar.f38593c = false;
            }
        }
        U();
        this.f38786m = 0;
        if (B) {
            this.f38791r = new b(this.f38788o);
        } else {
            this.f38791r = new androidx.constraintlayout.core.b(this.f38788o);
        }
    }

    public void b(androidx.constraintlayout.core.widgets.e eVar, androidx.constraintlayout.core.widgets.e eVar2, float f10, int i10) {
        d.a aVar = d.a.LEFT;
        i iVarS = s(eVar.r(aVar));
        d.a aVar2 = d.a.TOP;
        i iVarS2 = s(eVar.r(aVar2));
        d.a aVar3 = d.a.RIGHT;
        i iVarS3 = s(eVar.r(aVar3));
        d.a aVar4 = d.a.BOTTOM;
        i iVarS4 = s(eVar.r(aVar4));
        i iVarS5 = s(eVar2.r(aVar));
        i iVarS6 = s(eVar2.r(aVar2));
        i iVarS7 = s(eVar2.r(aVar3));
        i iVarS8 = s(eVar2.r(aVar4));
        androidx.constraintlayout.core.b bVarT = t();
        double d10 = f10;
        double d11 = i10;
        bVarT.v(iVarS2, iVarS4, iVarS6, iVarS8, (float) (Math.sin(d10) * d11));
        d(bVarT);
        androidx.constraintlayout.core.b bVarT2 = t();
        bVarT2.v(iVarS, iVarS3, iVarS5, iVarS7, (float) (Math.cos(d10) * d11));
        d(bVarT2);
    }

    public void c(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11, int i12) {
        androidx.constraintlayout.core.b bVarT = t();
        bVarT.k(iVar, iVar2, i10, f10, iVar3, iVar4, i11);
        if (i12 != 8) {
            bVarT.g(this, i12);
        }
        d(bVarT);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(androidx.constraintlayout.core.b bVar) {
        i iVarA;
        if (bVar == null) {
            return;
        }
        f fVar = C;
        if (fVar != null) {
            fVar.f38801j++;
            if (bVar.f38596f) {
                fVar.f38802k++;
            }
        }
        boolean z10 = true;
        if (this.f38786m + 1 >= this.f38787n || this.f38785l + 1 >= this.f38780g) {
            Q();
        }
        boolean z11 = false;
        if (!bVar.f38596f) {
            bVar.d(this);
            if (bVar.isEmpty()) {
                return;
            }
            bVar.w();
            if (bVar.i(this)) {
                i iVarR = r();
                bVar.f38591a = iVarR;
                int i10 = this.f38786m;
                l(bVar);
                if (this.f38786m == i10 + 1) {
                    this.f38791r.e(bVar);
                    T(this.f38791r, true);
                    if (iVarR.f38846d == -1) {
                        if (bVar.f38591a == iVarR && (iVarA = bVar.A(iVarR)) != null) {
                            f fVar2 = C;
                            if (fVar2 != null) {
                                fVar2.f38805n++;
                            }
                            bVar.C(iVarA);
                        }
                        if (!bVar.f38596f) {
                            bVar.f38591a.n(this, bVar);
                        }
                        if (B) {
                            this.f38788o.f38597a.b(bVar);
                        } else {
                            this.f38788o.f38598b.b(bVar);
                        }
                        this.f38786m--;
                    }
                } else {
                    z10 = false;
                }
                if (!bVar.x()) {
                    return;
                } else {
                    z11 = z10;
                }
            }
        }
        if (z11) {
            return;
        }
        l(bVar);
    }

    public androidx.constraintlayout.core.b e(i iVar, i iVar2, int i10, int i11) {
        f fVar = C;
        if (fVar != null) {
            fVar.U++;
        }
        if (f38771x && i11 == 8 && iVar2.f38849g && iVar.f38846d == -1) {
            iVar.i(this, iVar2.f38848f + i10);
            return null;
        }
        androidx.constraintlayout.core.b bVarT = t();
        bVarT.r(iVar, iVar2, i10);
        if (i11 != 8) {
            bVarT.g(this, i11);
        }
        d(bVarT);
        return bVarT;
    }

    public void f(i iVar, int i10) {
        f fVar = C;
        if (fVar != null) {
            fVar.U++;
        }
        if (f38771x && iVar.f38846d == -1) {
            float f10 = i10;
            iVar.i(this, f10);
            for (int i11 = 0; i11 < this.f38776c + 1; i11++) {
                i iVar2 = this.f38788o.f38600d[i11];
                if (iVar2 != null && iVar2.f38856n && iVar2.f38857o == iVar.f38845c) {
                    iVar2.i(this, iVar2.f38858p + f10);
                }
            }
            return;
        }
        int i12 = iVar.f38846d;
        if (i12 == -1) {
            androidx.constraintlayout.core.b bVarT = t();
            bVarT.l(iVar, i10);
            d(bVarT);
            return;
        }
        androidx.constraintlayout.core.b bVar = this.f38781h[i12];
        if (bVar.f38596f) {
            bVar.f38592b = i10;
            return;
        }
        if (bVar.f38595e.e() == 0) {
            bVar.f38596f = true;
            bVar.f38592b = i10;
        } else {
            androidx.constraintlayout.core.b bVarT2 = t();
            bVarT2.q(iVar, i10);
            d(bVarT2);
        }
    }

    public void g(i iVar, i iVar2, int i10, boolean z10) {
        androidx.constraintlayout.core.b bVarT = t();
        i iVarV = v();
        iVarV.f38847e = 0;
        bVarT.t(iVar, iVar2, iVarV, i10);
        d(bVarT);
    }

    public void h(i iVar, i iVar2, int i10, int i11) {
        androidx.constraintlayout.core.b bVarT = t();
        i iVarV = v();
        iVarV.f38847e = 0;
        bVarT.t(iVar, iVar2, iVarV, i10);
        if (i11 != 8) {
            m(bVarT, (int) (bVarT.f38595e.j(iVarV) * (-1.0f)), i11);
        }
        d(bVarT);
    }

    public void i(i iVar, i iVar2, int i10, boolean z10) {
        androidx.constraintlayout.core.b bVarT = t();
        i iVarV = v();
        iVarV.f38847e = 0;
        bVarT.u(iVar, iVar2, iVarV, i10);
        d(bVarT);
    }

    public void j(i iVar, i iVar2, int i10, int i11) {
        androidx.constraintlayout.core.b bVarT = t();
        i iVarV = v();
        iVarV.f38847e = 0;
        bVarT.u(iVar, iVar2, iVarV, i10);
        if (i11 != 8) {
            m(bVarT, (int) (bVarT.f38595e.j(iVarV) * (-1.0f)), i11);
        }
        d(bVarT);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f10, int i10) {
        androidx.constraintlayout.core.b bVarT = t();
        bVarT.n(iVar, iVar2, iVar3, iVar4, f10);
        if (i10 != 8) {
            bVarT.g(this, i10);
        }
        d(bVarT);
    }

    void m(androidx.constraintlayout.core.b bVar, int i10, int i11) {
        bVar.h(q(i11, null), i10);
    }

    public void n(i iVar, i iVar2, int i10) {
        if (iVar.f38846d != -1 || i10 != 0) {
            e(iVar, iVar2, i10, 8);
            return;
        }
        if (iVar2.f38856n) {
            iVar2 = this.f38788o.f38600d[iVar2.f38857o];
        }
        if (iVar.f38856n) {
            i iVar3 = this.f38788o.f38600d[iVar.f38857o];
        } else {
            iVar.k(this, iVar2, 0.0f);
        }
    }

    final void o() {
        int i10;
        int i11 = 0;
        while (i11 < this.f38786m) {
            androidx.constraintlayout.core.b bVar = this.f38781h[i11];
            if (bVar.f38595e.e() == 0) {
                bVar.f38596f = true;
            }
            if (bVar.f38596f) {
                i iVar = bVar.f38591a;
                iVar.f38848f = bVar.f38592b;
                iVar.g(bVar);
                int i12 = i11;
                while (true) {
                    i10 = this.f38786m - 1;
                    if (i12 >= i10) {
                        break;
                    }
                    androidx.constraintlayout.core.b[] bVarArr = this.f38781h;
                    int i13 = i12 + 1;
                    bVarArr[i12] = bVarArr[i13];
                    i12 = i13;
                }
                this.f38781h[i10] = null;
                this.f38786m = i10;
                i11--;
                if (B) {
                    this.f38788o.f38597a.b(bVar);
                } else {
                    this.f38788o.f38598b.b(bVar);
                }
            }
            i11++;
        }
    }

    public i q(int i10, String str) {
        f fVar = C;
        if (fVar != null) {
            fVar.f38808q++;
        }
        if (this.f38785l + 1 >= this.f38780g) {
            Q();
        }
        i iVarA = a(i.a.ERROR, str);
        int i11 = this.f38776c + 1;
        this.f38776c = i11;
        this.f38785l++;
        iVarA.f38845c = i11;
        iVarA.f38847e = i10;
        this.f38788o.f38600d[i11] = iVarA;
        this.f38778e.f(iVarA);
        return iVarA;
    }

    public i r() {
        f fVar = C;
        if (fVar != null) {
            fVar.f38810s++;
        }
        if (this.f38785l + 1 >= this.f38780g) {
            Q();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f38776c + 1;
        this.f38776c = i10;
        this.f38785l++;
        iVarA.f38845c = i10;
        this.f38788o.f38600d[i10] = iVarA;
        return iVarA;
    }

    public i s(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f38785l + 1 >= this.f38780g) {
            Q();
        }
        if (!(obj instanceof androidx.constraintlayout.core.widgets.d)) {
            return null;
        }
        androidx.constraintlayout.core.widgets.d dVar = (androidx.constraintlayout.core.widgets.d) obj;
        i iVarJ = dVar.j();
        if (iVarJ == null) {
            dVar.z(this.f38788o);
            iVarJ = dVar.j();
        }
        int i10 = iVarJ.f38845c;
        if (i10 != -1 && i10 <= this.f38776c && this.f38788o.f38600d[i10] != null) {
            return iVarJ;
        }
        if (i10 != -1) {
            iVarJ.h();
        }
        int i11 = this.f38776c + 1;
        this.f38776c = i11;
        this.f38785l++;
        iVarJ.f38845c = i11;
        iVarJ.f38852j = i.a.UNRESTRICTED;
        this.f38788o.f38600d[i11] = iVarJ;
        return iVarJ;
    }

    public androidx.constraintlayout.core.b t() {
        androidx.constraintlayout.core.b bVarA;
        if (B) {
            bVarA = this.f38788o.f38597a.a();
            if (bVarA == null) {
                bVarA = new b(this.f38788o);
                E++;
            } else {
                bVarA.D();
            }
        } else {
            bVarA = this.f38788o.f38598b.a();
            if (bVarA == null) {
                bVarA = new androidx.constraintlayout.core.b(this.f38788o);
                D++;
            } else {
                bVarA.D();
            }
        }
        i.f();
        return bVarA;
    }

    public i v() {
        f fVar = C;
        if (fVar != null) {
            fVar.f38809r++;
        }
        if (this.f38785l + 1 >= this.f38780g) {
            Q();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f38776c + 1;
        this.f38776c = i10;
        this.f38785l++;
        iVarA.f38845c = i10;
        this.f38788o.f38600d[i10] = iVarA;
        return iVarA;
    }

    public void x() {
        z();
        String strA = android.support.v4.media.b.a(new StringBuilder(" num vars "), this.f38776c, "\n");
        for (int i10 = 0; i10 < this.f38776c + 1; i10++) {
            i iVar = this.f38788o.f38600d[i10];
            if (iVar != null && iVar.f38849g) {
                strA = strA + " $[" + i10 + "] => " + iVar + " = " + iVar.f38848f + "\n";
            }
        }
        String strA2 = k.a(strA, "\n");
        for (int i11 = 0; i11 < this.f38776c + 1; i11++) {
            i[] iVarArr = this.f38788o.f38600d;
            i iVar2 = iVarArr[i11];
            if (iVar2 != null && iVar2.f38856n) {
                strA2 = strA2 + " ~[" + i11 + "] => " + iVar2 + " = " + iVarArr[iVar2.f38857o] + " + " + iVar2.f38858p + "\n";
            }
        }
        String strA3 = k.a(strA2, "\n\n #  ");
        for (int i12 = 0; i12 < this.f38786m; i12++) {
            StringBuilder sbA = ob.a(strA3);
            sbA.append(this.f38781h[i12].F());
            strA3 = k.a(sbA.toString(), "\n #  ");
        }
        if (this.f38778e != null) {
            StringBuilder sbA2 = androidx.camera.core.processing.util.e.a(strA3, "Goal: ");
            sbA2.append(this.f38778e);
            sbA2.append("\n");
            strA3 = sbA2.toString();
        }
        System.out.println(strA3);
    }
}
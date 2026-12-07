package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.state.v;
import androidx.constraintlayout.core.widgets.analyzer.p;
import androidx.constraintlayout.core.widgets.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: ConstraintWidget.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {
    public static float A1 = 0.5f;
    private static final boolean U0 = false;
    private static final boolean V0 = false;
    protected static final int W0 = 1;
    protected static final int X0 = 2;
    private static final boolean Y0 = false;
    public static final int Z0 = 0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final int f39969a1 = 1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final int f39970b1 = 2;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final int f39971c1 = 3;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final int f39972d1 = 4;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final int f39973e1 = -1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final int f39974f1 = 0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final int f39975g1 = 1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final int f39976h1 = 2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final int f39977i1 = 0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final int f39978j1 = 4;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static final int f39979k1 = 8;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final int f39980l1 = 0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static final int f39981m1 = 1;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final int f39982n1 = 2;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final int f39983o1 = 0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final int f39984p1 = 1;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static final int f39985q1 = 2;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final int f39986r1 = 3;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private static final int f39987s1 = -2;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public static final int f39988t1 = 0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final int f39989u1 = 1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final int f39990v1 = 2;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final int f39991w1 = 3;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final int f39992x1 = 4;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    static final int f39993y1 = 0;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    static final int f39994z1 = 1;
    public int A;
    int A0;
    public float B;
    int B0;
    public int C;
    boolean C0;
    public int D;
    boolean D0;
    public float E;
    boolean E0;
    public boolean F;
    boolean F0;
    public boolean G;
    boolean G0;
    int H;
    boolean H0;
    float I;
    boolean I0;
    private int[] J;
    int J0;
    public float K;
    int K0;
    private boolean L;
    boolean L0;
    private boolean M;
    boolean M0;
    private boolean N;
    public float[] N0;
    private int O;
    protected e[] O0;
    private int P;
    protected e[] P0;
    public d Q;
    e Q0;
    public d R;
    e R0;
    public d S;
    public int S0;
    public d T;
    public int T0;
    public d U;
    d V;
    d W;
    public d X;
    public d[] Y;
    protected ArrayList<d> Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f39995a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean[] f39996a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p[] f39997b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public b[] f39998b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.c f39999c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public e f40000c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.c f40001d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    int f40002d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.l f40003e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    int f40004e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.n f40005f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f40006f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean[] f40007g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected int f40008g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f40009h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected int f40010h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f40011i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    protected int f40012i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f40013j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    int f40014j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f40015k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    int f40016k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f40017l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    protected int f40018l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f40019m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    protected int f40020m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public v f40021n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    int f40022n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f40023o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    protected int f40024o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f40025p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    protected int f40026p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f40027q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    float f40028q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f40029r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    float f40030r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f40031s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Object f40032s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f40033t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f40034t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f40035u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f40036u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f40037v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private boolean f40038v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f40039w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private String f40040w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f40041x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private String f40042x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int[] f40043y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    int f40044y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f40045z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    int f40046z0;

    /* JADX INFO: compiled from: ConstraintWidget.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f40047a;

        static {
            int[] iArr = new int[d.a.values().length];
            f40047a = iArr;
            try {
                iArr[d.a.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f40047a[d.a.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f40047a[d.a.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f40047a[d.a.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f40047a[d.a.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f40047a[d.a.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f40047a[d.a.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f40047a[d.a.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f40047a[d.a.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* JADX INFO: compiled from: ConstraintWidget.java */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public e() {
        this.f39995a = false;
        this.f39997b = new p[2];
        this.f40003e = null;
        this.f40005f = null;
        this.f40007g = new boolean[]{true, true};
        this.f40009h = false;
        this.f40011i = true;
        this.f40013j = false;
        this.f40015k = true;
        this.f40017l = -1;
        this.f40019m = -1;
        this.f40021n = new v(this);
        this.f40025p = false;
        this.f40027q = false;
        this.f40029r = false;
        this.f40031s = false;
        this.f40033t = -1;
        this.f40035u = -1;
        this.f40037v = 0;
        this.f40039w = 0;
        this.f40041x = 0;
        this.f40043y = new int[2];
        this.f40045z = 0;
        this.A = 0;
        this.B = 1.0f;
        this.C = 0;
        this.D = 0;
        this.E = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.J = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.K = Float.NaN;
        this.L = false;
        this.N = false;
        this.O = 0;
        this.P = 0;
        d dVar = new d(this, d.a.LEFT);
        this.Q = dVar;
        d dVar2 = new d(this, d.a.TOP);
        this.R = dVar2;
        d dVar3 = new d(this, d.a.RIGHT);
        this.S = dVar3;
        d dVar4 = new d(this, d.a.BOTTOM);
        this.T = dVar4;
        d dVar5 = new d(this, d.a.BASELINE);
        this.U = dVar5;
        this.V = new d(this, d.a.CENTER_X);
        this.W = new d(this, d.a.CENTER_Y);
        d dVar6 = new d(this, d.a.CENTER);
        this.X = dVar6;
        this.Y = new d[]{dVar, dVar3, dVar2, dVar4, dVar5, dVar6};
        this.Z = new ArrayList<>();
        this.f39996a0 = new boolean[2];
        b bVar = b.FIXED;
        this.f39998b0 = new b[]{bVar, bVar};
        this.f40000c0 = null;
        this.f40002d0 = 0;
        this.f40004e0 = 0;
        this.f40006f0 = 0.0f;
        this.f40008g0 = -1;
        this.f40010h0 = 0;
        this.f40012i0 = 0;
        this.f40014j0 = 0;
        this.f40016k0 = 0;
        this.f40018l0 = 0;
        this.f40020m0 = 0;
        this.f40022n0 = 0;
        float f10 = A1;
        this.f40028q0 = f10;
        this.f40030r0 = f10;
        this.f40034t0 = 0;
        this.f40036u0 = 0;
        this.f40038v0 = false;
        this.f40040w0 = null;
        this.f40042x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new e[]{null, null};
        this.P0 = new e[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        d();
    }

    private void Z0(StringBuilder sb2, String str, d dVar) {
        if (dVar.f39965f == null) {
            return;
        }
        sb2.append(str);
        sb2.append(" : [ '");
        sb2.append(dVar.f39965f);
        sb2.append("',");
        sb2.append(dVar.f39966g);
        sb2.append(",");
        sb2.append(dVar.f39967h);
        sb2.append(",");
        sb2.append(" ] ,\n");
    }

    private void a1(StringBuilder sb2, String str, float f10, float f11) {
        if (f10 == f11) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(f10);
        sb2.append(",\n");
    }

    private void b1(StringBuilder sb2, String str, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        androidx.compose.runtime.composer.gapbuffer.changelist.l.a(sb2, str, " :   ", i10, ",\n");
    }

    private void c0(StringBuilder sb2, String str, int i10, int i11, int i12, int i13, int i14, int i15, float f10, b bVar, float f11) {
        sb2.append(str);
        sb2.append(" :  {\n");
        c1(sb2, "      behavior", bVar.toString(), b.FIXED.toString());
        b1(sb2, "      size", i10, 0);
        b1(sb2, "      min", i11, 0);
        b1(sb2, "      max", i12, Integer.MAX_VALUE);
        b1(sb2, "      matchMin", i14, 0);
        b1(sb2, "      matchDef", i15, 0);
        a1(sb2, "      matchPercent", f10, 1.0f);
        sb2.append("    },\n");
    }

    private void c1(StringBuilder sb2, String str, String str2, String str3) {
        if (str3.equals(str2)) {
            return;
        }
        androidx.constraintlayout.core.dsl.p.a(sb2, str, " :   ", str2, ",\n");
    }

    private void d() {
        this.Z.add(this.Q);
        this.Z.add(this.R);
        this.Z.add(this.S);
        this.Z.add(this.T);
        this.Z.add(this.V);
        this.Z.add(this.W);
        this.Z.add(this.X);
        this.Z.add(this.U);
    }

    private void d0(StringBuilder sb2, String str, d dVar) {
        if (dVar.f39965f == null) {
            return;
        }
        androidx.concurrent.futures.a.a(sb2, "    ", str, " : [ '");
        sb2.append(dVar.f39965f);
        sb2.append("'");
        if (dVar.f39967h != Integer.MIN_VALUE || dVar.f39966g != 0) {
            sb2.append(",");
            sb2.append(dVar.f39966g);
            if (dVar.f39967h != Integer.MIN_VALUE) {
                sb2.append(",");
                sb2.append(dVar.f39967h);
                sb2.append(",");
            }
        }
        sb2.append(" ] ,\n");
    }

    private void d1(StringBuilder sb2, d dVar, float f10) {
        if (dVar.f39965f == null || Float.isNaN(f10)) {
            return;
        }
        sb2.append("circle : [ '");
        sb2.append(dVar.f39965f);
        sb2.append("',");
        sb2.append(dVar.f39966g);
        sb2.append(",");
        sb2.append(f10);
        sb2.append(",");
        sb2.append(" ] ,\n");
    }

    private void e1(StringBuilder sb2, String str, float f10, int i10) {
        if (f10 == 0.0f) {
            return;
        }
        sb2.append(str);
        sb2.append(" :  [");
        sb2.append(f10);
        sb2.append(",");
        sb2.append(i10);
        sb2.append("");
        sb2.append("],\n");
    }

    private void f1(StringBuilder sb2, String str, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11) {
        sb2.append(str);
        sb2.append(" :  {\n");
        b1(sb2, "size", i10, Integer.MIN_VALUE);
        b1(sb2, "min", i11, 0);
        b1(sb2, "max", i12, Integer.MAX_VALUE);
        b1(sb2, "matchMin", i14, 0);
        b1(sb2, "matchDef", i15, 0);
        b1(sb2, "matchPercent", i15, 1);
        a1(sb2, "matchConstraintPercent", f10, 1.0f);
        a1(sb2, "weight", f11, 1.0f);
        b1(sb2, "override", i13, 1);
        sb2.append("},\n");
    }

    /* JADX WARN: Removed duplicated region for block: B:369:0x0550  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void i(androidx.constraintlayout.core.e eVar, boolean z10, boolean z11, boolean z12, boolean z13, androidx.constraintlayout.core.i iVar, androidx.constraintlayout.core.i iVar2, b bVar, boolean z14, d dVar, d dVar2, int i10, int i11, int i12, int i13, float f10, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i14, int i15, int i16, int i17, float f11, boolean z20) {
        boolean z21;
        boolean z22;
        boolean z23;
        int iMin;
        boolean z24;
        int i18;
        int i19;
        androidx.constraintlayout.core.i iVar3;
        int i20;
        androidx.constraintlayout.core.i iVar4;
        boolean z25;
        boolean z26;
        int i21;
        int i22;
        androidx.constraintlayout.core.i iVarS;
        androidx.constraintlayout.core.i iVarS2;
        d dVar3;
        androidx.constraintlayout.core.i iVar5;
        androidx.constraintlayout.core.i iVar6;
        androidx.constraintlayout.core.i iVar7;
        androidx.constraintlayout.core.i iVar8;
        int i23;
        boolean z27;
        int i24;
        int i25;
        boolean z28;
        boolean z29;
        boolean z30;
        androidx.constraintlayout.core.i iVar9;
        e eVar2;
        androidx.constraintlayout.core.i iVar10;
        e eVar3;
        e eVar4;
        androidx.constraintlayout.core.i iVar11;
        androidx.constraintlayout.core.i iVar12;
        boolean z31;
        int i26;
        int iMax;
        int i27;
        int iMin2;
        androidx.constraintlayout.core.i iVar13;
        int i28;
        boolean z32;
        int i29;
        int i30;
        boolean z33;
        boolean z34;
        e eVar5;
        int i31;
        e eVar6;
        androidx.constraintlayout.core.e eVar7 = eVar;
        androidx.constraintlayout.core.i iVarS3 = eVar7.s(dVar);
        androidx.constraintlayout.core.i iVarS4 = eVar7.s(dVar2);
        androidx.constraintlayout.core.i iVarS5 = eVar7.s(dVar.k());
        androidx.constraintlayout.core.i iVarS6 = eVar7.s(dVar2.k());
        androidx.constraintlayout.core.f fVar = androidx.constraintlayout.core.e.C;
        if (fVar != null) {
            fVar.C++;
        }
        boolean zP = dVar.p();
        boolean zP2 = dVar2.p();
        boolean zP3 = this.X.p();
        int i32 = zP2 ? (zP ? 1 : 0) + 1 : zP ? 1 : 0;
        if (zP3) {
            i32++;
        }
        int i33 = z15 ? 3 : i14;
        int iOrdinal = bVar.ordinal();
        boolean z35 = (iOrdinal == 0 || iOrdinal == 1 || iOrdinal != 2 || i33 == 4) ? false : true;
        int i34 = this.f40017l;
        if (i34 == -1 || !z10) {
            i34 = i11;
            z21 = z35;
        } else {
            this.f40017l = -1;
            z21 = false;
        }
        int i35 = this.f40019m;
        if (i35 == -1 || z10) {
            z22 = z21;
        } else {
            this.f40019m = -1;
            i34 = i35;
            z22 = false;
        }
        int i36 = i34;
        if (this.f40036u0 == 8) {
            z23 = false;
            iMin = 0;
        } else {
            z23 = z22;
            iMin = i36;
        }
        if (z20) {
            if (!zP && !zP2 && !zP3) {
                eVar7.f(iVarS3, i10);
            } else if (zP && !zP2) {
                z24 = z23;
                i18 = 8;
                eVar7.e(iVarS3, iVarS5, dVar.g(), 8);
            }
            z24 = z23;
            i18 = 8;
        } else {
            z24 = z23;
            i18 = 8;
        }
        if (!z24) {
            if (z14) {
                eVar7.e(iVarS4, iVarS3, 0, 3);
                if (i12 > 0) {
                    eVar7.h(iVarS4, iVarS3, i12, 8);
                }
                if (i13 < Integer.MAX_VALUE) {
                    eVar7.j(iVarS4, iVarS3, i13, 8);
                }
            } else {
                eVar7.e(iVarS4, iVarS3, iMin, i18);
            }
            i22 = i17;
            iVar3 = iVarS4;
            i20 = i32;
            iVar4 = iVarS6;
            z25 = z24;
            z26 = z13;
            i21 = i16;
        } else if (i32 == 2 || z15 || !(i33 == 1 || i33 == 0)) {
            int i37 = i16 == -2 ? iMin : i16;
            int i38 = i17 == -2 ? iMin : i17;
            if (iMin > 0 && i33 != 1) {
                iMin = 0;
            }
            if (i37 > 0) {
                eVar7.h(iVarS4, iVarS3, i37, 8);
                iMin = Math.max(iMin, i37);
            }
            if (i38 > 0) {
                if (!z11 || i33 != 1) {
                    eVar7.j(iVarS4, iVarS3, i38, 8);
                }
                iMin = Math.min(iMin, i38);
            }
            if (i33 == 1) {
                if (z11) {
                    eVar7.e(iVarS4, iVarS3, iMin, 8);
                } else if (z17) {
                    eVar7.e(iVarS4, iVarS3, iMin, 5);
                    eVar7.j(iVarS4, iVarS3, iMin, 8);
                } else {
                    eVar7.e(iVarS4, iVarS3, iMin, 5);
                    eVar7.j(iVarS4, iVarS3, iMin, 8);
                }
                iVar3 = iVarS4;
                iVar4 = iVarS6;
                z25 = z24;
                z26 = z13;
                i21 = i37;
                i22 = i38;
                i20 = i32;
            } else {
                if (i33 == 2) {
                    d.a aVarL = dVar.l();
                    d.a aVar = d.a.TOP;
                    if (aVarL == aVar || dVar.l() == d.a.BOTTOM) {
                        iVarS = eVar7.s(this.f40000c0.r(aVar));
                        iVarS2 = eVar7.s(this.f40000c0.r(d.a.BOTTOM));
                    } else {
                        iVarS = eVar7.s(this.f40000c0.r(d.a.LEFT));
                        iVarS2 = eVar7.s(this.f40000c0.r(d.a.RIGHT));
                    }
                    androidx.constraintlayout.core.i iVar14 = iVarS2;
                    iVar3 = iVarS4;
                    i19 = i38;
                    i20 = i32;
                    iVar4 = iVarS6;
                    eVar7.d(eVar7.t().n(iVar3, iVarS3, iVar14, iVarS, f11));
                    if (z11) {
                        z24 = false;
                    }
                    z26 = z13;
                    z25 = z24;
                } else {
                    i19 = i38;
                    iVar3 = iVarS4;
                    i20 = i32;
                    iVar4 = iVarS6;
                    z25 = z24;
                    z26 = true;
                }
                i21 = i37;
                i22 = i19;
            }
        } else {
            int iMax2 = Math.max(i16, iMin);
            if (i17 > 0) {
                iMax2 = Math.min(i17, iMax2);
            }
            eVar7.e(iVarS4, iVarS3, iMax2, 8);
            i21 = i16;
            i22 = i17;
            iVar3 = iVarS4;
            i20 = i32;
            iVar4 = iVarS6;
            z25 = false;
            z26 = z13;
        }
        if (!z20 || z17) {
            if (i20 < 2 && z11 && z26) {
                eVar7.h(iVarS3, iVar, 0, 8);
                boolean z36 = z10 || this.U.f39965f == null;
                if (!z10 && (dVar3 = this.U.f39965f) != null) {
                    e eVar8 = dVar3.f39963d;
                    if (eVar8.f40006f0 != 0.0f) {
                        b[] bVarArr = eVar8.f39998b0;
                        b bVar2 = bVarArr[0];
                        b bVar3 = b.MATCH_CONSTRAINT;
                        if (bVar2 == bVar3) {
                            z36 = true;
                            if (bVarArr[1] != bVar3) {
                                z36 = false;
                            }
                        }
                    }
                }
                if (z36) {
                    eVar7.h(iVar2, iVar3, 0, 8);
                    return;
                }
                return;
            }
            return;
        }
        if (!zP && !zP2 && !zP3) {
            iVar10 = iVar4;
            i27 = 5;
            z31 = z11;
            i31 = i27;
        } else if (!zP || zP2) {
            if (!zP && zP2) {
                eVar7.e(iVar3, iVar4, -dVar2.g(), 8);
                if (z11) {
                    if (this.f40013j && iVarS3.f38849g && (eVar5 = this.f40000c0) != null) {
                        f fVar2 = (f) eVar5;
                        if (z10) {
                            fVar2.v2(dVar);
                        } else {
                            fVar2.A2(dVar);
                        }
                    } else {
                        eVar7.h(iVarS3, iVar, 0, 5);
                        i27 = 5;
                        iVar10 = iVar4;
                        z31 = z11;
                        i31 = i27;
                    }
                }
            } else if (zP && zP2) {
                e eVar9 = dVar.f39965f.f39963d;
                e eVar10 = dVar2.f39965f.f39963d;
                e eVarU = U();
                int i39 = 6;
                if (z25) {
                    if (i33 == 0) {
                        if (i22 != 0 || i21 != 0) {
                            z33 = true;
                            z34 = false;
                            z27 = true;
                            i24 = 5;
                            i25 = 5;
                        } else if (iVarS5.f38849g && iVar4.f38849g) {
                            eVar7.e(iVarS3, iVarS5, dVar.g(), 8);
                            eVar7.e(iVar3, iVar4, -dVar2.g(), 8);
                            return;
                        } else {
                            z33 = false;
                            z34 = true;
                            z27 = false;
                            i24 = 8;
                            i25 = 8;
                        }
                        if ((eVar9 instanceof androidx.constraintlayout.core.widgets.a) || (eVar10 instanceof androidx.constraintlayout.core.widgets.a)) {
                            eVar7 = eVar;
                            z28 = z33;
                            iVar5 = iVarS3;
                            z29 = z34;
                            iVar6 = iVar4;
                            iVar7 = iVarS5;
                            i23 = 6;
                            i25 = 4;
                        } else {
                            eVar7 = eVar;
                            z28 = z33;
                            iVar5 = iVarS3;
                            z29 = z34;
                            iVar6 = iVar4;
                            iVar7 = iVarS5;
                            i23 = 6;
                        }
                    } else {
                        if (i33 == 2) {
                            if ((eVar9 instanceof androidx.constraintlayout.core.widgets.a) || (eVar10 instanceof androidx.constraintlayout.core.widgets.a)) {
                                eVar7 = eVar;
                                iVar5 = iVarS3;
                                iVar6 = iVar4;
                                iVar7 = iVarS5;
                                i23 = 6;
                                z27 = true;
                                i24 = 5;
                            } else {
                                eVar7 = eVar;
                                iVar5 = iVarS3;
                                iVar6 = iVar4;
                                iVar7 = iVarS5;
                                i23 = 6;
                                z27 = true;
                                i24 = 5;
                                i25 = 5;
                                z28 = true;
                                z29 = false;
                            }
                        } else if (i33 == 1) {
                            eVar7 = eVar;
                            iVar5 = iVarS3;
                            iVar6 = iVar4;
                            iVar7 = iVarS5;
                            i23 = 6;
                            z27 = true;
                            i24 = 8;
                        } else if (i33 == 3) {
                            if (this.H == -1) {
                                if (z18) {
                                    eVar7 = eVar;
                                    iVar5 = iVarS3;
                                    iVar6 = iVar4;
                                    iVar7 = iVarS5;
                                    i23 = z11 ? 5 : 4;
                                } else {
                                    eVar7 = eVar;
                                    iVar5 = iVarS3;
                                    iVar6 = iVar4;
                                    iVar7 = iVarS5;
                                    i23 = 8;
                                }
                                z27 = true;
                                i24 = 8;
                            } else {
                                if (z15) {
                                    if (i15 == 2 || i15 == 1) {
                                        i29 = 5;
                                        i30 = 4;
                                    } else {
                                        i29 = 8;
                                        i30 = 5;
                                    }
                                    i24 = i29;
                                    i25 = i30;
                                    iVar5 = iVarS3;
                                    iVar6 = iVar4;
                                    iVar7 = iVarS5;
                                    i23 = 6;
                                    z27 = true;
                                } else if (i22 > 0) {
                                    eVar7 = eVar;
                                    iVar5 = iVarS3;
                                    iVar6 = iVar4;
                                    iVar7 = iVarS5;
                                    i23 = 6;
                                    z27 = true;
                                    i24 = 5;
                                } else {
                                    if (i22 != 0 || i21 != 0) {
                                        eVar7 = eVar;
                                        iVar5 = iVarS3;
                                        iVar6 = iVar4;
                                        iVar7 = iVarS5;
                                        i23 = 6;
                                        z27 = true;
                                        i24 = 5;
                                        i25 = 4;
                                    } else if (z18) {
                                        i24 = (eVar9 == eVarU || eVar10 == eVarU) ? 5 : 4;
                                        iVar5 = iVarS3;
                                        iVar6 = iVar4;
                                        iVar7 = iVarS5;
                                        i23 = 6;
                                        z27 = true;
                                        i25 = 4;
                                    } else {
                                        eVar7 = eVar;
                                        iVar5 = iVarS3;
                                        iVar6 = iVar4;
                                        iVar7 = iVarS5;
                                        i23 = 6;
                                        z27 = true;
                                        i24 = 5;
                                        i25 = 8;
                                    }
                                    z28 = true;
                                    z29 = true;
                                }
                                z28 = true;
                                z29 = true;
                                eVar7 = eVar;
                            }
                            i25 = 5;
                            z28 = true;
                            z29 = true;
                        } else {
                            eVar7 = eVar;
                            iVar5 = iVarS3;
                            iVar6 = iVar4;
                            iVar7 = iVarS5;
                            i23 = 6;
                            z27 = false;
                            i24 = 5;
                            i25 = 4;
                            z28 = false;
                            z29 = false;
                        }
                        i25 = 4;
                        z28 = true;
                        z29 = false;
                    }
                    iVar8 = iVar2;
                } else {
                    if (iVarS5.f38849g && iVar4.f38849g) {
                        androidx.constraintlayout.core.i iVar15 = iVar4;
                        eVar.c(iVarS3, iVarS5, dVar.g(), f10, iVar15, iVar3, dVar2.g(), 8);
                        if (z11 && z26) {
                            int iG = dVar2.f39965f != null ? dVar2.g() : 0;
                            if (iVar15 != iVar2) {
                                eVar.h(iVar2, iVar3, iG, 5);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    eVar7 = eVar;
                    iVar5 = iVarS3;
                    iVar6 = iVar4;
                    iVar7 = iVarS5;
                    iVar8 = iVar2;
                    i23 = 6;
                    z27 = true;
                    i24 = 5;
                    i25 = 4;
                    z28 = true;
                    z29 = false;
                }
                if (z27 && iVar7 == iVar6 && eVar9 != eVarU) {
                    z27 = false;
                    z30 = false;
                } else {
                    z30 = true;
                }
                if (z28) {
                    if (z25 || z16 || z18 || iVar7 != iVar || iVar6 != iVar8) {
                        iVar13 = iVar5;
                        iVar12 = iVar7;
                        i28 = i23;
                        z32 = z11;
                    } else {
                        iVar13 = iVar5;
                        iVar12 = iVar7;
                        i28 = 8;
                        z32 = false;
                        i24 = 8;
                        z30 = false;
                    }
                    eVar3 = eVar10;
                    z11 = z32;
                    eVar2 = eVar9;
                    eVar4 = eVarU;
                    iVar9 = iVar;
                    androidx.constraintlayout.core.i iVar16 = iVar3;
                    eVar7.c(iVar13, iVar12, dVar.g(), f10, iVar6, iVar16, dVar2.g(), i28);
                    androidx.constraintlayout.core.i iVar17 = iVar6;
                    iVar11 = iVar13;
                    iVar10 = iVar17;
                    iVar3 = iVar16;
                } else {
                    iVar9 = iVar;
                    eVar2 = eVar9;
                    iVar10 = iVar6;
                    eVar3 = eVar10;
                    eVar4 = eVarU;
                    iVar11 = iVar5;
                    iVar12 = iVar7;
                }
                z31 = z11;
                if (this.f40036u0 == 8 && !dVar2.n()) {
                    return;
                }
                if (z27) {
                    int i40 = (!z31 || iVar12 == iVar10 || z25 || !((eVar2 instanceof androidx.constraintlayout.core.widgets.a) || (eVar3 instanceof androidx.constraintlayout.core.widgets.a))) ? i24 : 6;
                    eVar7.h(iVar11, iVar12, dVar.g(), i40);
                    eVar7.j(iVar3, iVar10, -dVar2.g(), i40);
                    i24 = i40;
                }
                if (!z31 || !z19 || (eVar2 instanceof androidx.constraintlayout.core.widgets.a) || (eVar3 instanceof androidx.constraintlayout.core.widgets.a) || eVar3 == eVar4) {
                    i26 = i24;
                    iMax = i25;
                } else {
                    i26 = 6;
                    iMax = 6;
                    z30 = true;
                }
                if (z30) {
                    if (z29 && (!z18 || z12)) {
                        if (eVar2 != eVar4 && eVar3 != eVar4) {
                            i39 = iMax;
                        }
                        if ((eVar2 instanceof h) || (eVar3 instanceof h)) {
                            i39 = 5;
                        }
                        if ((eVar2 instanceof androidx.constraintlayout.core.widgets.a) || (eVar3 instanceof androidx.constraintlayout.core.widgets.a)) {
                            i39 = 5;
                        }
                        iMax = Math.max(z18 ? 5 : i39, iMax);
                    }
                    if (z31) {
                        iMin2 = Math.min(i26, iMax);
                        if (z15 && !z18 && (eVar2 == eVar4 || eVar3 == eVar4)) {
                            iMin2 = 4;
                        }
                    } else {
                        iMin2 = iMax;
                    }
                    eVar7.e(iVar11, iVar12, dVar.g(), iMin2);
                    eVar7.e(iVar3, iVar10, -dVar2.g(), iMin2);
                }
                if (z31) {
                    int iG2 = iVar9 == iVar12 ? dVar.g() : 0;
                    if (iVar12 != iVar9) {
                        eVar7.h(iVar11, iVar9, iG2, 5);
                    }
                }
                if (!z31 || !z25 || i12 != 0 || i21 != 0) {
                    i27 = 5;
                    i31 = i27;
                } else if (z25 && i33 == 3) {
                    eVar7.h(iVar3, iVar11, 0, 8);
                    i27 = 5;
                    i31 = i27;
                } else {
                    i27 = 5;
                    eVar7.h(iVar3, iVar11, 0, 5);
                    i31 = i27;
                }
            }
            iVar10 = iVar4;
            i27 = 5;
            z31 = z11;
            i31 = i27;
        } else {
            androidx.constraintlayout.core.i iVar18 = iVar4;
            i31 = (z11 && (dVar.f39965f.f39963d instanceof androidx.constraintlayout.core.widgets.a)) ? 8 : 5;
            iVar10 = iVar18;
            z31 = z11;
        }
        if (z31 && z26) {
            int iG3 = dVar2.f39965f != null ? dVar2.g() : 0;
            if (iVar10 != iVar2) {
                if (!this.f40013j || !iVar3.f38849g || (eVar6 = this.f40000c0) == null) {
                    eVar7.h(iVar2, iVar3, iG3, i31);
                    return;
                }
                f fVar3 = (f) eVar6;
                if (z10) {
                    fVar3.u2(dVar2);
                } else {
                    fVar3.z2(dVar2);
                }
            }
        }
    }

    private boolean x0(int i10) {
        d dVar;
        d dVar2;
        int i11 = i10 * 2;
        d[] dVarArr = this.Y;
        d dVar3 = dVarArr[i11];
        d dVar4 = dVar3.f39965f;
        return (dVar4 == null || dVar4.f39965f == dVar3 || (dVar2 = (dVar = dVarArr[i11 + 1]).f39965f) == null || dVar2.f39965f != dVar) ? false : true;
    }

    public float A() {
        return this.f40006f0;
    }

    public boolean A0(int i10) {
        return this.f39996a0[i10];
    }

    public void A1(boolean z10) {
        this.G = z10;
    }

    public int B() {
        return this.f40008g0;
    }

    public boolean B0() {
        d dVar = this.Q;
        d dVar2 = dVar.f39965f;
        if (dVar2 != null && dVar2.f39965f == dVar) {
            return true;
        }
        d dVar3 = this.S;
        d dVar4 = dVar3.f39965f;
        return dVar4 != null && dVar4.f39965f == dVar3;
    }

    public void B1(float f10) {
        this.f40028q0 = f10;
    }

    public boolean C() {
        return this.L;
    }

    public boolean C0() {
        return this.M;
    }

    public void C1(int i10) {
        this.J0 = i10;
    }

    public int D() {
        if (this.f40036u0 == 8) {
            return 0;
        }
        return this.f40004e0;
    }

    public boolean D0() {
        d dVar = this.R;
        d dVar2 = dVar.f39965f;
        if (dVar2 != null && dVar2.f39965f == dVar) {
            return true;
        }
        d dVar3 = this.T;
        d dVar4 = dVar3.f39965f;
        return dVar4 != null && dVar4.f39965f == dVar3;
    }

    public void D1(int i10, int i11) {
        this.f40010h0 = i10;
        int i12 = i11 - i10;
        this.f40002d0 = i12;
        int i13 = this.f40024o0;
        if (i12 < i13) {
            this.f40002d0 = i13;
        }
    }

    public float E() {
        return this.f40028q0;
    }

    public boolean E0() {
        return this.N;
    }

    public void E1(b bVar) {
        this.f39998b0[0] = bVar;
    }

    public e F() {
        if (!B0()) {
            return null;
        }
        e eVar = this;
        e eVar2 = null;
        while (eVar2 == null && eVar != null) {
            d dVarR = eVar.r(d.a.LEFT);
            d dVarK = dVarR == null ? null : dVarR.k();
            e eVarI = dVarK == null ? null : dVarK.i();
            if (eVarI == U()) {
                return eVar;
            }
            d dVarK2 = eVarI == null ? null : eVarI.r(d.a.RIGHT).k();
            if (dVarK2 == null || dVarK2.i() == eVar) {
                eVar = eVarI;
            } else {
                eVar2 = eVar;
            }
        }
        return eVar2;
    }

    public boolean F0() {
        return this.f40011i && this.f40036u0 != 8;
    }

    public void F1(int i10, int i11, int i12, float f10) {
        this.f40039w = i10;
        this.f40045z = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.A = i12;
        this.B = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f40039w = 2;
    }

    public int G() {
        return this.J0;
    }

    public boolean G0() {
        if (this.f40025p) {
            return true;
        }
        return this.Q.o() && this.S.o();
    }

    public void G1(float f10) {
        this.N0[0] = f10;
    }

    public b H() {
        return this.f39998b0[0];
    }

    public boolean H0() {
        if (this.f40027q) {
            return true;
        }
        return this.R.o() && this.T.o();
    }

    protected void H1(int i10, boolean z10) {
        this.f39996a0[i10] = z10;
    }

    public int I() {
        d dVar = this.Q;
        int i10 = dVar != null ? dVar.f39966g : 0;
        d dVar2 = this.S;
        return dVar2 != null ? i10 + dVar2.f39966g : i10;
    }

    public boolean I0() {
        return this.f40000c0 == null;
    }

    public void I1(boolean z10) {
        this.M = z10;
    }

    public int J() {
        return this.O;
    }

    public boolean J0() {
        return this.f40041x == 0 && this.f40006f0 == 0.0f && this.C == 0 && this.D == 0 && this.f39998b0[1] == b.MATCH_CONSTRAINT;
    }

    public void J1(boolean z10) {
        this.N = z10;
    }

    public int K() {
        return this.P;
    }

    public boolean K0() {
        return this.f40039w == 0 && this.f40006f0 == 0.0f && this.f40045z == 0 && this.A == 0 && this.f39998b0[0] == b.MATCH_CONSTRAINT;
    }

    public void K1(int i10, int i11) {
        this.O = i10;
        this.P = i11;
        O1(false);
    }

    public int L() {
        return o0();
    }

    public boolean L0() {
        return this.f40031s;
    }

    public void L1(int i10, int i11) {
        if (i11 == 0) {
            d2(i10);
        } else if (i11 == 1) {
            z1(i10);
        }
    }

    public int M(int i10) {
        if (i10 == 0) {
            return m0();
        }
        if (i10 == 1) {
            return D();
        }
        return 0;
    }

    public boolean M0() {
        return this.F;
    }

    public void M1(int i10) {
        this.J[1] = i10;
    }

    public int N() {
        return this.J[1];
    }

    public void N0() {
        this.f40029r = true;
    }

    public void N1(int i10) {
        this.J[0] = i10;
    }

    public int O() {
        return this.J[0];
    }

    public void O0() {
        this.f40031s = true;
    }

    public void O1(boolean z10) {
        this.f40011i = z10;
    }

    public int P() {
        return this.f40026p0;
    }

    public boolean P0(int i10) {
        char c10 = i10 == 0 ? (char) 1 : (char) 0;
        b[] bVarArr = this.f39998b0;
        b bVar = bVarArr[i10];
        b bVar2 = bVarArr[c10];
        b bVar3 = b.MATCH_CONSTRAINT;
        return bVar == bVar3 && bVar2 == bVar3;
    }

    public void P1(int i10) {
        if (i10 < 0) {
            this.f40026p0 = 0;
        } else {
            this.f40026p0 = i10;
        }
    }

    public int Q() {
        return this.f40024o0;
    }

    public boolean Q0() {
        b[] bVarArr = this.f39998b0;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    public void Q1(int i10) {
        if (i10 < 0) {
            this.f40024o0 = 0;
        } else {
            this.f40024o0 = i10;
        }
    }

    public e R(int i10) {
        d dVar;
        d dVar2;
        if (i10 != 0) {
            if (i10 == 1 && (dVar2 = (dVar = this.T).f39965f) != null && dVar2.f39965f == dVar) {
                return dVar2.f39963d;
            }
            return null;
        }
        d dVar3 = this.S;
        d dVar4 = dVar3.f39965f;
        if (dVar4 == null || dVar4.f39965f != dVar3) {
            return null;
        }
        return dVar4.f39963d;
    }

    public void R0() {
        this.Q.x();
        this.R.x();
        this.S.x();
        this.T.x();
        this.U.x();
        this.V.x();
        this.W.x();
        this.X.x();
        this.f40000c0 = null;
        this.K = Float.NaN;
        this.f40002d0 = 0;
        this.f40004e0 = 0;
        this.f40006f0 = 0.0f;
        this.f40008g0 = -1;
        this.f40010h0 = 0;
        this.f40012i0 = 0;
        this.f40018l0 = 0;
        this.f40020m0 = 0;
        this.f40022n0 = 0;
        this.f40024o0 = 0;
        this.f40026p0 = 0;
        float f10 = A1;
        this.f40028q0 = f10;
        this.f40030r0 = f10;
        b[] bVarArr = this.f39998b0;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f40032s0 = null;
        this.f40034t0 = 0;
        this.f40036u0 = 0;
        this.f40042x0 = null;
        this.G0 = false;
        this.H0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.L0 = false;
        this.M0 = false;
        float[] fArr = this.N0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f40033t = -1;
        this.f40035u = -1;
        int[] iArr = this.J;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f40039w = 0;
        this.f40041x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.f40045z = 0;
        this.C = 0;
        this.f40009h = false;
        this.H = -1;
        this.I = 1.0f;
        this.I0 = false;
        boolean[] zArr = this.f40007g;
        zArr[0] = true;
        zArr[1] = true;
        this.N = false;
        boolean[] zArr2 = this.f39996a0;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f40011i = true;
        int[] iArr2 = this.f40043y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f40017l = -1;
        this.f40019m = -1;
    }

    public void R1(int i10, int i11) {
        this.f40018l0 = i10;
        this.f40020m0 = i11;
    }

    public int S() {
        int iMax = this.f40004e0;
        if (this.f39998b0[1] == b.MATCH_CONSTRAINT) {
            if (this.f40041x == 1) {
                iMax = Math.max(this.C, iMax);
            } else {
                iMax = this.C;
                if (iMax > 0) {
                    this.f40004e0 = iMax;
                } else {
                    iMax = 0;
                }
            }
            int i10 = this.D;
            if (i10 > 0 && i10 < iMax) {
                return i10;
            }
        }
        return iMax;
    }

    public void S0() {
        U0();
        W1(A1);
        B1(A1);
    }

    public void S1(int i10, int i11) {
        this.f40010h0 = i10;
        this.f40012i0 = i11;
    }

    public int T() {
        int i10 = this.f40002d0;
        int iMax = 0;
        if (this.f39998b0[0] != b.MATCH_CONSTRAINT) {
            return i10;
        }
        if (this.f40039w == 1) {
            iMax = Math.max(this.f40045z, i10);
        } else {
            int i11 = this.f40045z;
            if (i11 > 0) {
                this.f40002d0 = i11;
                iMax = i11;
            }
        }
        int i12 = this.A;
        return (i12 <= 0 || i12 >= iMax) ? iMax : i12;
    }

    public void T0(d dVar) {
        if (U() != null && (U() instanceof f)) {
            ((f) U()).getClass();
        }
        d dVarR = r(d.a.LEFT);
        d dVarR2 = r(d.a.RIGHT);
        d dVarR3 = r(d.a.TOP);
        d dVarR4 = r(d.a.BOTTOM);
        d dVarR5 = r(d.a.CENTER);
        d dVarR6 = r(d.a.CENTER_X);
        d dVarR7 = r(d.a.CENTER_Y);
        if (dVar == dVarR5) {
            if (dVarR.p() && dVarR2.p() && dVarR.k() == dVarR2.k()) {
                dVarR.x();
                dVarR2.x();
            }
            if (dVarR3.p() && dVarR4.p() && dVarR3.k() == dVarR4.k()) {
                dVarR3.x();
                dVarR4.x();
            }
            this.f40028q0 = 0.5f;
            this.f40030r0 = 0.5f;
        } else if (dVar == dVarR6) {
            if (dVarR.p() && dVarR2.p() && dVarR.k().i() == dVarR2.k().i()) {
                dVarR.x();
                dVarR2.x();
            }
            this.f40028q0 = 0.5f;
        } else if (dVar == dVarR7) {
            if (dVarR3.p() && dVarR4.p() && dVarR3.k().i() == dVarR4.k().i()) {
                dVarR3.x();
                dVarR4.x();
            }
            this.f40030r0 = 0.5f;
        } else if (dVar == dVarR || dVar == dVarR2) {
            if (dVarR.p() && dVarR.k() == dVarR2.k()) {
                dVarR5.x();
            }
        } else if ((dVar == dVarR3 || dVar == dVarR4) && dVarR3.p() && dVarR3.k() == dVarR4.k()) {
            dVarR5.x();
        }
        dVar.x();
    }

    public void T1(e eVar) {
        this.f40000c0 = eVar;
    }

    public e U() {
        return this.f40000c0;
    }

    public void U0() {
        e eVarU = U();
        if (eVarU != null && (eVarU instanceof f)) {
            ((f) U()).getClass();
        }
        int size = this.Z.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.Z.get(i10).x();
        }
    }

    void U1(int i10, int i11) {
        if (i11 == 0) {
            this.f40014j0 = i10;
        } else if (i11 == 1) {
            this.f40016k0 = i10;
        }
    }

    public e V(int i10) {
        d dVar;
        d dVar2;
        if (i10 != 0) {
            if (i10 == 1 && (dVar2 = (dVar = this.R).f39965f) != null && dVar2.f39965f == dVar) {
                return dVar2.f39963d;
            }
            return null;
        }
        d dVar3 = this.Q;
        d dVar4 = dVar3.f39965f;
        if (dVar4 == null || dVar4.f39965f != dVar3) {
            return null;
        }
        return dVar4.f39963d;
    }

    public void V0() {
        this.f40025p = false;
        this.f40027q = false;
        this.f40029r = false;
        this.f40031s = false;
        int size = this.Z.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.Z.get(i10).y();
        }
    }

    public void V1(String str) {
        this.f40042x0 = str;
    }

    int W(int i10) {
        if (i10 == 0) {
            return this.f40014j0;
        }
        if (i10 == 1) {
            return this.f40016k0;
        }
        return 0;
    }

    public void W0(androidx.constraintlayout.core.c cVar) {
        this.Q.z(cVar);
        this.R.z(cVar);
        this.S.z(cVar);
        this.T.z(cVar);
        this.U.z(cVar);
        this.X.z(cVar);
        this.V.z(cVar);
        this.W.z(cVar);
    }

    public void W1(float f10) {
        this.f40030r0 = f10;
    }

    public int X() {
        return o0() + this.f40002d0;
    }

    public void X0() {
        this.f40029r = false;
        this.f40031s = false;
    }

    public void X1(int i10) {
        this.K0 = i10;
    }

    protected int Y() {
        return this.f40010h0 + this.f40018l0;
    }

    public StringBuilder Y0(StringBuilder sb2) {
        sb2.append("{\n");
        Z0(sb2, "left", this.Q);
        Z0(sb2, "top", this.R);
        Z0(sb2, "right", this.S);
        Z0(sb2, "bottom", this.T);
        Z0(sb2, "baseline", this.U);
        Z0(sb2, "centerX", this.V);
        Z0(sb2, "centerY", this.W);
        d1(sb2, this.X, this.K);
        f1(sb2, "width", this.f40002d0, this.f40024o0, this.J[0], this.f40017l, this.f40045z, this.f40039w, this.B, this.N0[0]);
        f1(sb2, "height", this.f40004e0, this.f40026p0, this.J[1], this.f40019m, this.C, this.f40041x, this.E, this.N0[1]);
        e1(sb2, "dimensionRatio", this.f40006f0, this.f40008g0);
        a1(sb2, "horizontalBias", this.f40028q0, A1);
        a1(sb2, "verticalBias", this.f40030r0, A1);
        sb2.append("}\n");
        return sb2;
    }

    public void Y1(int i10, int i11) {
        this.f40012i0 = i10;
        int i12 = i11 - i10;
        this.f40004e0 = i12;
        int i13 = this.f40026p0;
        if (i12 < i13) {
            this.f40004e0 = i13;
        }
    }

    protected int Z() {
        return this.f40012i0 + this.f40020m0;
    }

    public void Z1(b bVar) {
        this.f39998b0[1] = bVar;
    }

    public p a0(int i10) {
        if (i10 == 0) {
            return this.f40003e;
        }
        if (i10 == 1) {
            return this.f40005f;
        }
        return null;
    }

    public void a2(int i10, int i11, int i12, float f10) {
        this.f40041x = i10;
        this.C = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.D = i12;
        this.E = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f40041x = 2;
    }

    public void b0(StringBuilder sb2) {
        sb2.append("  " + this.f40023o + ":{\n");
        StringBuilder sb3 = new StringBuilder("    actualWidth:");
        sb3.append(this.f40002d0);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("    actualHeight:" + this.f40004e0);
        sb2.append("\n");
        sb2.append("    actualLeft:" + this.f40010h0);
        sb2.append("\n");
        sb2.append("    actualTop:" + this.f40012i0);
        sb2.append("\n");
        d0(sb2, "left", this.Q);
        d0(sb2, "top", this.R);
        d0(sb2, "right", this.S);
        d0(sb2, "bottom", this.T);
        d0(sb2, "baseline", this.U);
        d0(sb2, "centerX", this.V);
        d0(sb2, "centerY", this.W);
        c0(sb2, "    width", this.f40002d0, this.f40024o0, this.J[0], this.f40017l, this.f40045z, this.f40039w, this.B, this.f39998b0[0], this.N0[0]);
        c0(sb2, "    height", this.f40004e0, this.f40026p0, this.J[1], this.f40019m, this.C, this.f40041x, this.E, this.f39998b0[1], this.N0[1]);
        e1(sb2, "    dimensionRatio", this.f40006f0, this.f40008g0);
        a1(sb2, "    horizontalBias", this.f40028q0, A1);
        a1(sb2, "    verticalBias", this.f40030r0, A1);
        b1(sb2, "    horizontalChainStyle", this.J0, 0);
        b1(sb2, "    verticalChainStyle", this.K0, 0);
        sb2.append("  }");
    }

    public void b2(float f10) {
        this.N0[1] = f10;
    }

    public void c2(int i10) {
        this.f40036u0 = i10;
    }

    public void d2(int i10) {
        this.f40002d0 = i10;
        int i11 = this.f40024o0;
        if (i10 < i11) {
            this.f40002d0 = i11;
        }
    }

    public void e(f fVar, androidx.constraintlayout.core.e eVar, HashSet<e> hashSet, int i10, boolean z10) {
        if (z10) {
            if (!hashSet.contains(this)) {
                return;
            }
            k.a(fVar, eVar, this);
            hashSet.remove(this);
            g(eVar, fVar.T2(64));
        }
        if (i10 == 0) {
            HashSet<d> hashSetE = this.Q.e();
            if (hashSetE != null) {
                Iterator<d> it = hashSetE.iterator();
                while (it.hasNext()) {
                    it.next().f39963d.e(fVar, eVar, hashSet, i10, true);
                }
            }
            HashSet<d> hashSetE2 = this.S.e();
            if (hashSetE2 != null) {
                Iterator<d> it2 = hashSetE2.iterator();
                while (it2.hasNext()) {
                    it2.next().f39963d.e(fVar, eVar, hashSet, i10, true);
                }
                return;
            }
            return;
        }
        HashSet<d> hashSetE3 = this.R.e();
        if (hashSetE3 != null) {
            Iterator<d> it3 = hashSetE3.iterator();
            while (it3.hasNext()) {
                it3.next().f39963d.e(fVar, eVar, hashSet, i10, true);
            }
        }
        HashSet<d> hashSetE4 = this.T.e();
        if (hashSetE4 != null) {
            Iterator<d> it4 = hashSetE4.iterator();
            while (it4.hasNext()) {
                it4.next().f39963d.e(fVar, eVar, hashSet, i10, true);
            }
        }
        HashSet<d> hashSetE5 = this.U.e();
        if (hashSetE5 != null) {
            Iterator<d> it5 = hashSetE5.iterator();
            while (it5.hasNext()) {
                it5.next().f39963d.e(fVar, eVar, hashSet, i10, true);
            }
        }
    }

    public int e0() {
        return p0();
    }

    public void e2(boolean z10) {
        this.F = z10;
    }

    boolean f() {
        return (this instanceof n) || (this instanceof h);
    }

    public String f0() {
        return this.f40042x0;
    }

    public void f2(int i10) {
        if (i10 < 0 || i10 > 3) {
            return;
        }
        this.f40037v = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:323:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(androidx.constraintlayout.core.e eVar, boolean z10) {
        boolean z11;
        boolean z12;
        e eVar2;
        e eVar3;
        boolean zB0;
        boolean zD0;
        int i10;
        androidx.constraintlayout.core.i iVar;
        androidx.constraintlayout.core.i iVar2;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z13;
        int i15;
        boolean z14;
        b bVar;
        b bVar2;
        boolean z15;
        boolean z16;
        androidx.constraintlayout.core.i iVar3;
        boolean z17;
        androidx.constraintlayout.core.i iVar4;
        b bVar3;
        boolean z18;
        b bVar4;
        androidx.constraintlayout.core.i iVar5;
        androidx.constraintlayout.core.i iVar6;
        int i16;
        boolean z19;
        boolean z20;
        boolean z21;
        androidx.constraintlayout.core.i iVar7;
        androidx.constraintlayout.core.i iVar8;
        androidx.constraintlayout.core.i iVar9;
        int i17;
        char c10;
        int i18;
        int i19;
        e eVar4;
        androidx.constraintlayout.core.i iVar10;
        androidx.constraintlayout.core.i iVar11;
        androidx.constraintlayout.core.e eVar5;
        androidx.constraintlayout.core.f fVar;
        androidx.constraintlayout.core.widgets.analyzer.n nVar;
        androidx.constraintlayout.core.widgets.analyzer.l lVar;
        int i20;
        int i21;
        int i22;
        androidx.constraintlayout.core.widgets.analyzer.l lVar2;
        androidx.constraintlayout.core.widgets.analyzer.n nVar2;
        androidx.constraintlayout.core.e eVar6 = eVar;
        androidx.constraintlayout.core.i iVarS = eVar6.s(this.Q);
        androidx.constraintlayout.core.i iVarS2 = eVar6.s(this.S);
        androidx.constraintlayout.core.i iVarS3 = eVar6.s(this.R);
        androidx.constraintlayout.core.i iVarS4 = eVar6.s(this.T);
        androidx.constraintlayout.core.i iVarS5 = eVar6.s(this.U);
        e eVar7 = this.f40000c0;
        if (eVar7 != null) {
            b[] bVarArr = eVar7.f39998b0;
            b bVar5 = bVarArr[0];
            b bVar6 = b.WRAP_CONTENT;
            z12 = bVar5 == bVar6;
            z11 = bVarArr[1] == bVar6;
            int i23 = this.f40037v;
            if (i23 == 1) {
                z11 = false;
            } else if (i23 == 2) {
                z12 = false;
            } else if (i23 == 3) {
                z11 = false;
                z12 = false;
            }
        }
        if (this.f40036u0 == 8 && !this.f40038v0 && !s0()) {
            boolean[] zArr = this.f39996a0;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z22 = this.f40025p;
        if (z22 || this.f40027q) {
            if (z22) {
                eVar6.f(iVarS, this.f40010h0);
                eVar6.f(iVarS2, this.f40010h0 + this.f40002d0);
                if (z12 && (eVar3 = this.f40000c0) != null) {
                    if (this.f40015k) {
                        f fVar2 = (f) eVar3;
                        fVar2.v2(this.Q);
                        fVar2.u2(this.S);
                    } else {
                        eVar6.h(eVar6.s(eVar3.S), iVarS2, 0, 5);
                    }
                }
            }
            if (this.f40027q) {
                eVar6.f(iVarS3, this.f40012i0);
                eVar6.f(iVarS4, this.f40012i0 + this.f40004e0);
                if (this.U.n()) {
                    eVar6.f(iVarS5, this.f40012i0 + this.f40022n0);
                }
                if (z11 && (eVar2 = this.f40000c0) != null) {
                    if (this.f40015k) {
                        f fVar3 = (f) eVar2;
                        fVar3.A2(this.R);
                        fVar3.z2(this.T);
                    } else {
                        eVar6.h(eVar6.s(eVar2.T), iVarS4, 0, 5);
                    }
                }
            }
            if (this.f40025p && this.f40027q) {
                this.f40025p = false;
                this.f40027q = false;
                return;
            }
        }
        androidx.constraintlayout.core.f fVar4 = androidx.constraintlayout.core.e.C;
        if (fVar4 != null) {
            fVar4.F++;
        }
        if (z10 && (lVar2 = this.f40003e) != null && (nVar2 = this.f40005f) != null) {
            androidx.constraintlayout.core.widgets.analyzer.f fVar5 = lVar2.f39930h;
            if (fVar5.f39878j && lVar2.f39931i.f39878j && nVar2.f39930h.f39878j && nVar2.f39931i.f39878j) {
                if (fVar4 != null) {
                    fVar4.f38814w++;
                }
                eVar6.f(iVarS, fVar5.f39875g);
                eVar6.f(iVarS2, this.f40003e.f39931i.f39875g);
                eVar6.f(iVarS3, this.f40005f.f39930h.f39875g);
                eVar6.f(iVarS4, this.f40005f.f39931i.f39875g);
                eVar6.f(iVarS5, this.f40005f.f39905k.f39875g);
                if (this.f40000c0 != null) {
                    if (z12 && this.f40007g[0] && !B0()) {
                        eVar6.h(eVar6.s(this.f40000c0.S), iVarS2, 0, 8);
                    }
                    if (z11 && this.f40007g[1] && !D0()) {
                        eVar6.h(eVar6.s(this.f40000c0.T), iVarS4, 0, 8);
                    }
                }
                this.f40025p = false;
                this.f40027q = false;
                return;
            }
        }
        if (fVar4 != null) {
            fVar4.f38815x++;
        }
        if (this.f40000c0 != null) {
            if (x0(0)) {
                ((f) this.f40000c0).r2(this, 0);
                zB0 = true;
                i22 = 1;
            } else {
                zB0 = B0();
                i22 = 1;
            }
            if (x0(i22)) {
                ((f) this.f40000c0).r2(this, i22);
                zD0 = true;
            } else {
                zD0 = D0();
            }
            if (!zB0 && z12 && this.f40036u0 != 8 && this.Q.f39965f == null && this.S.f39965f == null) {
                eVar6.h(eVar6.s(this.f40000c0.S), iVarS2, 0, 1);
            }
            if (!zD0 && z11 && this.f40036u0 != 8 && this.R.f39965f == null && this.T.f39965f == null && this.U == null) {
                eVar6.h(eVar6.s(this.f40000c0.T), iVarS4, 0, 1);
            }
        } else {
            zB0 = false;
            zD0 = false;
        }
        int i24 = this.f40002d0;
        int i25 = this.f40024o0;
        if (i24 >= i25) {
            i25 = i24;
        }
        int i26 = this.f40004e0;
        int i27 = this.f40026p0;
        if (i26 >= i27) {
            i27 = i26;
        }
        b[] bVarArr2 = this.f39998b0;
        b bVar7 = bVarArr2[0];
        b bVar8 = b.MATCH_CONSTRAINT;
        boolean z23 = bVar7 != bVar8;
        b bVar9 = bVarArr2[1];
        boolean z24 = zB0;
        boolean z25 = bVar9 != bVar8;
        boolean z26 = zD0;
        int i28 = this.f40008g0;
        this.H = i28;
        int i29 = i27;
        float f10 = this.f40006f0;
        this.I = f10;
        int i30 = this.f40039w;
        int i31 = this.f40041x;
        if (f10 > 0.0f) {
            i10 = i25;
            if (this.f40036u0 != 8) {
                i12 = (bVar7 == bVar8 && i30 == 0) ? 3 : i30;
                int i32 = (bVar9 == bVar8 && i31 == 0) ? 3 : i31;
                if (bVar7 == bVar8 && bVar9 == bVar8) {
                    iVar = iVarS2;
                    i21 = 3;
                    if (i12 == 3 && i32 == 3) {
                        i2(z12, z11, z23, z25);
                    }
                    iVar2 = iVarS4;
                    i11 = i29;
                    z13 = true;
                    i13 = i32;
                    i14 = i10;
                    int[] iArr = this.f40043y;
                    iArr[0] = i12;
                    iArr[1] = i13;
                    this.f40009h = z13;
                    if (!z13) {
                        int i33 = this.H;
                        i15 = -1;
                        z14 = i33 == 0 || i33 == -1;
                        boolean z27 = z13 && ((i20 = this.H) == 1 || i20 == i15);
                        bVar = this.f39998b0[0];
                        bVar2 = b.WRAP_CONTENT;
                        if (bVar == bVar2 && (this instanceof f)) {
                            z15 = z14;
                            z16 = true;
                        } else {
                            z15 = z14;
                            z16 = false;
                        }
                        if (z16) {
                            i14 = 0;
                        }
                        boolean z28 = !this.X.p();
                        boolean[] zArr2 = this.f39996a0;
                        boolean z29 = zArr2[0];
                        boolean z30 = zArr2[1];
                        if (this.f40033t == 2 || this.f40025p) {
                            iVar3 = iVarS;
                            z17 = z13;
                            iVar4 = iVar2;
                            bVar3 = bVar8;
                            z18 = z11;
                            bVar4 = bVar2;
                            z21 = z12;
                            iVar6 = iVarS3;
                            iVar5 = iVarS5;
                            z20 = z24;
                            z19 = z26;
                            i16 = i12;
                        } else {
                            if (z10 && (lVar = this.f40003e) != null) {
                                androidx.constraintlayout.core.widgets.analyzer.f fVar6 = lVar.f39930h;
                                if (fVar6.f39878j && lVar.f39931i.f39878j) {
                                    if (z10) {
                                        eVar6.f(iVarS, fVar6.f39875g);
                                        androidx.constraintlayout.core.i iVar12 = iVar;
                                        eVar6.f(iVar12, this.f40003e.f39931i.f39875g);
                                        if (this.f40000c0 != null && z12 && this.f40007g[0] && !B0()) {
                                            eVar6.h(eVar6.s(this.f40000c0.S), iVar12, 0, 8);
                                        }
                                        iVar3 = iVarS;
                                        z17 = z13;
                                        iVar4 = iVar2;
                                        bVar3 = bVar8;
                                        z18 = z11;
                                        bVar4 = bVar2;
                                        iVar = iVar12;
                                    }
                                    z21 = z12;
                                    iVar6 = iVarS3;
                                    iVar5 = iVarS5;
                                    z20 = z24;
                                    z19 = z26;
                                    i16 = i12;
                                }
                            }
                            androidx.constraintlayout.core.i iVar13 = iVar;
                            e eVar8 = this.f40000c0;
                            androidx.constraintlayout.core.i iVarS6 = eVar8 != null ? eVar6.s(eVar8.S) : null;
                            e eVar9 = this.f40000c0;
                            androidx.constraintlayout.core.i iVarS7 = eVar9 != null ? eVar6.s(eVar9.Q) : null;
                            boolean z31 = this.f40007g[0];
                            b[] bVarArr3 = this.f39998b0;
                            b bVar10 = bVarArr3[0];
                            d dVar = this.Q;
                            i16 = i12;
                            d dVar2 = this.S;
                            z17 = z13;
                            z21 = z12;
                            int i34 = this.f40010h0;
                            boolean z32 = z15;
                            androidx.constraintlayout.core.i iVar14 = iVarS7;
                            int i35 = this.f40024o0;
                            int i36 = this.J[0];
                            float f11 = this.f40028q0;
                            boolean z33 = bVarArr3[1] == bVar8;
                            iVar3 = iVarS;
                            iVar4 = iVar2;
                            bVar3 = bVar8;
                            z18 = z11;
                            iVar5 = iVarS5;
                            z20 = z24;
                            z19 = z26;
                            bVar4 = bVar2;
                            iVar = iVar13;
                            iVar6 = iVarS3;
                            eVar6 = eVar;
                            i(eVar6, true, z21, z18, z31, iVar14, iVarS6, bVar10, z16, dVar, dVar2, i34, i14, i35, i36, f11, z32, z33, z20, z19, z29, i16, i13, this.f40045z, this.A, this.B, z28);
                        }
                        if (!z10 || (nVar = this.f40005f) == null) {
                            iVar7 = iVar6;
                            iVar8 = iVar4;
                            iVar9 = iVar5;
                            i17 = 0;
                            c10 = 1;
                            i18 = 8;
                            i19 = 1;
                        } else {
                            androidx.constraintlayout.core.widgets.analyzer.f fVar7 = nVar.f39930h;
                            if (fVar7.f39878j && nVar.f39931i.f39878j) {
                                int i37 = fVar7.f39875g;
                                iVar7 = iVar6;
                                eVar6.f(iVar7, i37);
                                iVar8 = iVar4;
                                eVar6.f(iVar8, this.f40005f.f39931i.f39875g);
                                iVar9 = iVar5;
                                eVar6.f(iVar9, this.f40005f.f39905k.f39875g);
                                e eVar10 = this.f40000c0;
                                if (eVar10 == null || z19 || !z18) {
                                    i17 = 0;
                                    c10 = 1;
                                } else {
                                    c10 = 1;
                                    if (this.f40007g[1]) {
                                        i17 = 0;
                                        i18 = 8;
                                        eVar6.h(eVar6.s(eVar10.T), iVar8, 0, 8);
                                        i19 = i17;
                                    } else {
                                        i17 = 0;
                                    }
                                }
                                i18 = 8;
                                i19 = i17;
                            }
                        }
                        if ((this.f40035u == 2 ? i17 : i19) == 0 || this.f40027q) {
                            eVar4 = this;
                            iVar10 = iVar7;
                            iVar11 = iVar8;
                        } else {
                            boolean z34 = (this.f39998b0[c10] == bVar4 && (this instanceof f)) ? c10 : i17;
                            int i38 = z34 != 0 ? i17 : i11;
                            e eVar11 = this.f40000c0;
                            androidx.constraintlayout.core.i iVarS8 = eVar11 != null ? eVar6.s(eVar11.T) : null;
                            e eVar12 = this.f40000c0;
                            androidx.constraintlayout.core.i iVarS9 = eVar12 != null ? eVar6.s(eVar12.R) : null;
                            if (this.f40022n0 <= 0) {
                                boolean z35 = z28;
                                if (this.f40036u0 == i18) {
                                    d dVar3 = this.U;
                                    if (dVar3.f39965f != null) {
                                        eVar6.e(iVar9, iVar7, t(), i18);
                                        eVar6.e(iVar9, eVar6.s(this.U.f39965f), this.U.g(), i18);
                                        if (z18) {
                                            eVar6.h(iVarS8, eVar6.s(this.T), i17, 5);
                                        }
                                        z35 = i17;
                                    } else if (this.f40036u0 == i18) {
                                        eVar6.e(iVar9, iVar7, dVar3.g(), i18);
                                        z35 = z28;
                                    } else {
                                        eVar6.e(iVar9, iVar7, t(), i18);
                                        z35 = z28;
                                    }
                                }
                                boolean z36 = this.f40007g[c10];
                                b[] bVarArr4 = this.f39998b0;
                                int i39 = i17;
                                char c11 = c10;
                                iVar10 = iVar7;
                                iVar11 = iVar8;
                                i(eVar, false, z18, z21, z36, iVarS9, iVarS8, bVarArr4[c10], z34, this.R, this.T, this.f40012i0, i38, this.f40026p0, this.J[c11], this.f40030r0, z27, bVarArr4[i39] == bVar3 ? c11 : i39, z19, z20, z30, i13, i16, this.C, this.D, this.E, z35);
                                eVar4 = this;
                            }
                        }
                        if (!z17) {
                            eVar5 = eVar;
                        } else if (eVar4.H == 1) {
                            eVar.k(iVar11, iVar10, iVar, iVar3, eVar4.I, 8);
                            eVar5 = eVar;
                        } else {
                            eVar.k(iVar, iVar3, iVar11, iVar10, eVar4.I, 8);
                            eVar5 = eVar;
                        }
                        if (eVar4.X.p()) {
                            eVar5.b(eVar4, eVar4.X.k().i(), (float) Math.toRadians(eVar4.K + 90.0f), eVar4.X.g());
                        }
                        eVar4.f40025p = false;
                        eVar4.f40027q = false;
                        fVar = androidx.constraintlayout.core.e.C;
                        if (fVar != null) {
                            fVar.S = eVar5.K();
                            androidx.constraintlayout.core.e.C.T = eVar5.L();
                            return;
                        }
                        return;
                    }
                    i15 = -1;
                    if (z13) {
                    }
                    bVar = this.f39998b0[0];
                    bVar2 = b.WRAP_CONTENT;
                    if (bVar == bVar2) {
                        z15 = z14;
                        z16 = false;
                    }
                    if (z16) {
                    }
                    boolean z282 = !this.X.p();
                    boolean[] zArr22 = this.f39996a0;
                    boolean z292 = zArr22[0];
                    boolean z302 = zArr22[1];
                    if (this.f40033t == 2) {
                        iVar3 = iVarS;
                        z17 = z13;
                        iVar4 = iVar2;
                        bVar3 = bVar8;
                        z18 = z11;
                        bVar4 = bVar2;
                        z21 = z12;
                        iVar6 = iVarS3;
                        iVar5 = iVarS5;
                        z20 = z24;
                        z19 = z26;
                        i16 = i12;
                    }
                    if (z10) {
                        iVar7 = iVar6;
                        iVar8 = iVar4;
                        iVar9 = iVar5;
                        i17 = 0;
                        c10 = 1;
                        i18 = 8;
                        i19 = 1;
                    }
                    if ((this.f40035u == 2 ? i17 : i19) == 0) {
                        eVar4 = this;
                        iVar10 = iVar7;
                        iVar11 = iVar8;
                    }
                    if (!z17) {
                    }
                    if (eVar4.X.p()) {
                    }
                    eVar4.f40025p = false;
                    eVar4.f40027q = false;
                    fVar = androidx.constraintlayout.core.e.C;
                    if (fVar != null) {
                    }
                } else {
                    iVar = iVarS2;
                    i21 = 3;
                }
                if (bVar7 == bVar8 && i12 == i21) {
                    this.H = 0;
                    int i40 = (int) (i26 * f10);
                    if (bVar9 != bVar8) {
                        i12 = 4;
                        iVar2 = iVarS4;
                        i11 = i29;
                        i13 = i32;
                        i14 = i40;
                    } else {
                        iVar2 = iVarS4;
                        i11 = i29;
                        i13 = i32;
                        i14 = i40;
                        z13 = true;
                    }
                } else {
                    if (bVar9 == bVar8 && i32 == i21) {
                        this.H = 1;
                        if (i28 == -1) {
                            this.I = 1.0f / f10;
                        }
                        i11 = (int) (this.I * i24);
                        if (bVar7 != bVar8) {
                            iVar2 = iVarS4;
                            i14 = i10;
                            z13 = false;
                            i13 = 4;
                        } else {
                            iVar2 = iVarS4;
                        }
                    } else {
                        iVar2 = iVarS4;
                        i11 = i29;
                    }
                    z13 = true;
                    i13 = i32;
                    i14 = i10;
                }
                int[] iArr2 = this.f40043y;
                iArr2[0] = i12;
                iArr2[1] = i13;
                this.f40009h = z13;
                if (!z13) {
                }
                if (z13) {
                }
                bVar = this.f39998b0[0];
                bVar2 = b.WRAP_CONTENT;
                if (bVar == bVar2) {
                }
                if (z16) {
                }
                boolean z2822 = !this.X.p();
                boolean[] zArr222 = this.f39996a0;
                boolean z2922 = zArr222[0];
                boolean z3022 = zArr222[1];
                if (this.f40033t == 2) {
                }
                if (z10) {
                }
                if ((this.f40035u == 2 ? i17 : i19) == 0) {
                }
                if (!z17) {
                }
                if (eVar4.X.p()) {
                }
                eVar4.f40025p = false;
                eVar4.f40027q = false;
                fVar = androidx.constraintlayout.core.e.C;
                if (fVar != null) {
                }
            }
            z13 = false;
            int[] iArr22 = this.f40043y;
            iArr22[0] = i12;
            iArr22[1] = i13;
            this.f40009h = z13;
            if (!z13) {
            }
            if (z13) {
            }
            bVar = this.f39998b0[0];
            bVar2 = b.WRAP_CONTENT;
            if (bVar == bVar2) {
            }
            if (z16) {
            }
            boolean z28222 = !this.X.p();
            boolean[] zArr2222 = this.f39996a0;
            boolean z29222 = zArr2222[0];
            boolean z30222 = zArr2222[1];
            if (this.f40033t == 2) {
            }
            if (z10) {
            }
            if ((this.f40035u == 2 ? i17 : i19) == 0) {
            }
            if (!z17) {
            }
            if (eVar4.X.p()) {
            }
            eVar4.f40025p = false;
            eVar4.f40027q = false;
            fVar = androidx.constraintlayout.core.e.C;
            if (fVar != null) {
            }
        } else {
            i10 = i25;
        }
        iVar = iVarS2;
        iVar2 = iVarS4;
        i11 = i29;
        i12 = i30;
        i13 = i31;
        i14 = i10;
        z13 = false;
        int[] iArr222 = this.f40043y;
        iArr222[0] = i12;
        iArr222[1] = i13;
        this.f40009h = z13;
        if (!z13) {
        }
        if (z13) {
        }
        bVar = this.f39998b0[0];
        bVar2 = b.WRAP_CONTENT;
        if (bVar == bVar2) {
        }
        if (z16) {
        }
        boolean z282222 = !this.X.p();
        boolean[] zArr22222 = this.f39996a0;
        boolean z292222 = zArr22222[0];
        boolean z302222 = zArr22222[1];
        if (this.f40033t == 2) {
        }
        if (z10) {
        }
        if ((this.f40035u == 2 ? i17 : i19) == 0) {
        }
        if (!z17) {
        }
        if (eVar4.X.p()) {
        }
        eVar4.f40025p = false;
        eVar4.f40027q = false;
        fVar = androidx.constraintlayout.core.e.C;
        if (fVar != null) {
        }
    }

    public float g0() {
        return this.f40030r0;
    }

    public void g1(boolean z10) {
        this.f40038v0 = z10;
    }

    public void g2(int i10) {
        this.f40010h0 = i10;
    }

    public boolean h() {
        return this.f40036u0 != 8;
    }

    public e h0() {
        if (!D0()) {
            return null;
        }
        e eVar = this;
        e eVar2 = null;
        while (eVar2 == null && eVar != null) {
            d dVarR = eVar.r(d.a.TOP);
            d dVarK = dVarR == null ? null : dVarR.k();
            e eVarI = dVarK == null ? null : dVarK.i();
            if (eVarI == U()) {
                return eVar;
            }
            d dVarK2 = eVarI == null ? null : eVarI.r(d.a.BOTTOM).k();
            if (dVarK2 == null || dVarK2.i() == eVar) {
                eVar = eVarI;
            } else {
                eVar2 = eVar;
            }
        }
        return eVar2;
    }

    public void h1(int i10) {
        this.f40022n0 = i10;
        this.L = i10 > 0;
    }

    public void h2(int i10) {
        this.f40012i0 = i10;
    }

    public int i0() {
        return this.K0;
    }

    public void i1(Object obj) {
        this.f40032s0 = obj;
    }

    public void i2(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (this.H == -1) {
            if (z12 && !z13) {
                this.H = 0;
            } else if (!z12 && z13) {
                this.H = 1;
                if (this.f40008g0 == -1) {
                    this.I = 1.0f / this.I;
                }
            }
        }
        if (this.H == 0 && (!this.R.p() || !this.T.p())) {
            this.H = 1;
        } else if (this.H == 1 && (!this.Q.p() || !this.S.p())) {
            this.H = 0;
        }
        if (this.H == -1 && (!this.R.p() || !this.T.p() || !this.Q.p() || !this.S.p())) {
            if (this.R.p() && this.T.p()) {
                this.H = 0;
            } else if (this.Q.p() && this.S.p()) {
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
        if (this.H == -1) {
            int i10 = this.f40045z;
            if (i10 > 0 && this.C == 0) {
                this.H = 0;
            } else {
                if (i10 != 0 || this.C <= 0) {
                    return;
                }
                this.I = 1.0f / this.I;
                this.H = 1;
            }
        }
    }

    public void j(d.a aVar, e eVar, d.a aVar2) {
        k(aVar, eVar, aVar2, 0);
    }

    public b j0() {
        return this.f39998b0[1];
    }

    public void j1(int i10) {
        if (i10 >= 0) {
            this.f40034t0 = i10;
        } else {
            this.f40034t0 = 0;
        }
    }

    public void j2(boolean z10, boolean z11) {
        int i10;
        int i11;
        boolean zM = z10 & this.f40003e.m();
        boolean zM2 = z11 & this.f40005f.m();
        androidx.constraintlayout.core.widgets.analyzer.l lVar = this.f40003e;
        int i12 = lVar.f39930h.f39875g;
        androidx.constraintlayout.core.widgets.analyzer.n nVar = this.f40005f;
        int i13 = nVar.f39930h.f39875g;
        int i14 = lVar.f39931i.f39875g;
        int i15 = nVar.f39931i.f39875g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i12 = 0;
            i15 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (zM) {
            this.f40010h0 = i12;
        }
        if (zM2) {
            this.f40012i0 = i13;
        }
        if (this.f40036u0 == 8) {
            this.f40002d0 = 0;
            this.f40004e0 = 0;
            return;
        }
        if (zM) {
            if (this.f39998b0[0] == b.FIXED && i17 < (i11 = this.f40002d0)) {
                i17 = i11;
            }
            this.f40002d0 = i17;
            int i19 = this.f40024o0;
            if (i17 < i19) {
                this.f40002d0 = i19;
            }
        }
        if (zM2) {
            if (this.f39998b0[1] == b.FIXED && i18 < (i10 = this.f40004e0)) {
                i18 = i10;
            }
            this.f40004e0 = i18;
            int i20 = this.f40026p0;
            if (i18 < i20) {
                this.f40004e0 = i20;
            }
        }
    }

    public void k(d.a aVar, e eVar, d.a aVar2, int i10) {
        d.a aVar3;
        d.a aVar4;
        boolean z10;
        d.a aVar5 = d.a.CENTER;
        if (aVar == aVar5) {
            if (aVar2 != aVar5) {
                d.a aVar6 = d.a.LEFT;
                if (aVar2 == aVar6 || aVar2 == d.a.RIGHT) {
                    k(aVar6, eVar, aVar2, 0);
                    k(d.a.RIGHT, eVar, aVar2, 0);
                    r(aVar5).a(eVar.r(aVar2), 0);
                    return;
                }
                d.a aVar7 = d.a.TOP;
                if (aVar2 == aVar7 || aVar2 == d.a.BOTTOM) {
                    k(aVar7, eVar, aVar2, 0);
                    k(d.a.BOTTOM, eVar, aVar2, 0);
                    r(aVar5).a(eVar.r(aVar2), 0);
                    return;
                }
                return;
            }
            d.a aVar8 = d.a.LEFT;
            d dVarR = r(aVar8);
            d.a aVar9 = d.a.RIGHT;
            d dVarR2 = r(aVar9);
            d.a aVar10 = d.a.TOP;
            d dVarR3 = r(aVar10);
            d.a aVar11 = d.a.BOTTOM;
            d dVarR4 = r(aVar11);
            boolean z11 = true;
            if ((dVarR == null || !dVarR.p()) && (dVarR2 == null || !dVarR2.p())) {
                k(aVar8, eVar, aVar8, 0);
                k(aVar9, eVar, aVar9, 0);
                z10 = true;
            } else {
                z10 = false;
            }
            if ((dVarR3 == null || !dVarR3.p()) && (dVarR4 == null || !dVarR4.p())) {
                k(aVar10, eVar, aVar10, 0);
                k(aVar11, eVar, aVar11, 0);
            } else {
                z11 = false;
            }
            if (z10 && z11) {
                r(aVar5).a(eVar.r(aVar5), 0);
                return;
            }
            if (z10) {
                d.a aVar12 = d.a.CENTER_X;
                r(aVar12).a(eVar.r(aVar12), 0);
                return;
            } else {
                if (z11) {
                    d.a aVar13 = d.a.CENTER_Y;
                    r(aVar13).a(eVar.r(aVar13), 0);
                    return;
                }
                return;
            }
        }
        d.a aVar14 = d.a.CENTER_X;
        if (aVar == aVar14 && (aVar2 == (aVar4 = d.a.LEFT) || aVar2 == d.a.RIGHT)) {
            d dVarR5 = r(aVar4);
            d dVarR6 = eVar.r(aVar2);
            d dVarR7 = r(d.a.RIGHT);
            dVarR5.a(dVarR6, 0);
            dVarR7.a(dVarR6, 0);
            r(aVar14).a(dVarR6, 0);
            return;
        }
        d.a aVar15 = d.a.CENTER_Y;
        if (aVar == aVar15 && (aVar2 == (aVar3 = d.a.TOP) || aVar2 == d.a.BOTTOM)) {
            d dVarR8 = eVar.r(aVar2);
            r(aVar3).a(dVarR8, 0);
            r(d.a.BOTTOM).a(dVarR8, 0);
            r(aVar15).a(dVarR8, 0);
            return;
        }
        if (aVar == aVar14 && aVar2 == aVar14) {
            d.a aVar16 = d.a.LEFT;
            r(aVar16).a(eVar.r(aVar16), 0);
            d.a aVar17 = d.a.RIGHT;
            r(aVar17).a(eVar.r(aVar17), 0);
            r(aVar14).a(eVar.r(aVar2), 0);
            return;
        }
        if (aVar == aVar15 && aVar2 == aVar15) {
            d.a aVar18 = d.a.TOP;
            r(aVar18).a(eVar.r(aVar18), 0);
            d.a aVar19 = d.a.BOTTOM;
            r(aVar19).a(eVar.r(aVar19), 0);
            r(aVar15).a(eVar.r(aVar2), 0);
            return;
        }
        d dVarR9 = r(aVar);
        d dVarR10 = eVar.r(aVar2);
        if (dVarR9.v(dVarR10)) {
            d.a aVar20 = d.a.BASELINE;
            if (aVar == aVar20) {
                d dVarR11 = r(d.a.TOP);
                d dVarR12 = r(d.a.BOTTOM);
                if (dVarR11 != null) {
                    dVarR11.x();
                }
                if (dVarR12 != null) {
                    dVarR12.x();
                }
            } else if (aVar == d.a.TOP || aVar == d.a.BOTTOM) {
                d dVarR13 = r(aVar20);
                if (dVarR13 != null) {
                    dVarR13.x();
                }
                d dVarR14 = r(aVar5);
                if (dVarR14.k() != dVarR10) {
                    dVarR14.x();
                }
                d dVarH = r(aVar).h();
                d dVarR15 = r(aVar15);
                if (dVarR15.p()) {
                    dVarH.x();
                    dVarR15.x();
                }
            } else if (aVar == d.a.LEFT || aVar == d.a.RIGHT) {
                d dVarR16 = r(aVar5);
                if (dVarR16.k() != dVarR10) {
                    dVarR16.x();
                }
                d dVarH2 = r(aVar).h();
                d dVarR17 = r(aVar14);
                if (dVarR17.p()) {
                    dVarH2.x();
                    dVarR17.x();
                }
            }
            dVarR9.a(dVarR10, i10);
        }
    }

    public int k0() {
        int i10 = this.Q != null ? this.R.f39966g : 0;
        return this.S != null ? i10 + this.T.f39966g : i10;
    }

    public void k1(String str) {
        this.f40040w0 = str;
    }

    public void k2(androidx.constraintlayout.core.e eVar, boolean z10) {
        androidx.constraintlayout.core.widgets.analyzer.n nVar;
        androidx.constraintlayout.core.widgets.analyzer.l lVar;
        int iM = eVar.M(this.Q);
        int iM2 = eVar.M(this.R);
        int iM3 = eVar.M(this.S);
        int iM4 = eVar.M(this.T);
        if (z10 && (lVar = this.f40003e) != null) {
            androidx.constraintlayout.core.widgets.analyzer.f fVar = lVar.f39930h;
            if (fVar.f39878j) {
                androidx.constraintlayout.core.widgets.analyzer.f fVar2 = lVar.f39931i;
                if (fVar2.f39878j) {
                    iM = fVar.f39875g;
                    iM3 = fVar2.f39875g;
                }
            }
        }
        if (z10 && (nVar = this.f40005f) != null) {
            androidx.constraintlayout.core.widgets.analyzer.f fVar3 = nVar.f39930h;
            if (fVar3.f39878j) {
                androidx.constraintlayout.core.widgets.analyzer.f fVar4 = nVar.f39931i;
                if (fVar4.f39878j) {
                    iM2 = fVar3.f39875g;
                    iM4 = fVar4.f39875g;
                }
            }
        }
        int i10 = iM4 - iM2;
        if (iM3 - iM < 0 || i10 < 0 || iM == Integer.MIN_VALUE || iM == Integer.MAX_VALUE || iM2 == Integer.MIN_VALUE || iM2 == Integer.MAX_VALUE || iM3 == Integer.MIN_VALUE || iM3 == Integer.MAX_VALUE || iM4 == Integer.MIN_VALUE || iM4 == Integer.MAX_VALUE) {
            iM = 0;
            iM4 = 0;
            iM2 = 0;
            iM3 = 0;
        }
        w1(iM, iM2, iM3, iM4);
    }

    public void l(d dVar, d dVar2, int i10) {
        if (dVar.i() == this) {
            k(dVar.l(), dVar2.i(), dVar2.l(), i10);
        }
    }

    public int l0() {
        return this.f40036u0;
    }

    public void l1(androidx.constraintlayout.core.e eVar, String str) {
        this.f40040w0 = str;
        androidx.constraintlayout.core.i iVarS = eVar.s(this.Q);
        androidx.constraintlayout.core.i iVarS2 = eVar.s(this.R);
        androidx.constraintlayout.core.i iVarS3 = eVar.s(this.S);
        androidx.constraintlayout.core.i iVarS4 = eVar.s(this.T);
        iVarS.j(str + ".left");
        iVarS2.j(str + ".top");
        iVarS3.j(str + ".right");
        iVarS4.j(str + ".bottom");
        eVar.s(this.U).j(str + ".baseline");
    }

    public void m(e eVar, float f10, int i10) {
        d.a aVar = d.a.CENTER;
        v0(aVar, eVar, aVar, i10, 0);
        this.K = f10;
    }

    public int m0() {
        if (this.f40036u0 == 8) {
            return 0;
        }
        return this.f40002d0;
    }

    public void m1(int i10, int i11) {
        this.f40002d0 = i10;
        int i12 = this.f40024o0;
        if (i10 < i12) {
            this.f40002d0 = i12;
        }
        this.f40004e0 = i11;
        int i13 = this.f40026p0;
        if (i11 < i13) {
            this.f40004e0 = i13;
        }
    }

    public void n(e eVar, HashMap<e, e> map) {
        this.f40033t = eVar.f40033t;
        this.f40035u = eVar.f40035u;
        this.f40039w = eVar.f40039w;
        this.f40041x = eVar.f40041x;
        int[] iArr = this.f40043y;
        int[] iArr2 = eVar.f40043y;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f40045z = eVar.f40045z;
        this.A = eVar.A;
        this.C = eVar.C;
        this.D = eVar.D;
        this.E = eVar.E;
        this.F = eVar.F;
        this.G = eVar.G;
        this.H = eVar.H;
        this.I = eVar.I;
        int[] iArr3 = eVar.J;
        this.J = Arrays.copyOf(iArr3, iArr3.length);
        this.K = eVar.K;
        this.L = eVar.L;
        this.M = eVar.M;
        this.Q.x();
        this.R.x();
        this.S.x();
        this.T.x();
        this.U.x();
        this.V.x();
        this.W.x();
        this.X.x();
        this.f39998b0 = (b[]) Arrays.copyOf(this.f39998b0, 2);
        this.f40000c0 = this.f40000c0 == null ? null : map.get(eVar.f40000c0);
        this.f40002d0 = eVar.f40002d0;
        this.f40004e0 = eVar.f40004e0;
        this.f40006f0 = eVar.f40006f0;
        this.f40008g0 = eVar.f40008g0;
        this.f40010h0 = eVar.f40010h0;
        this.f40012i0 = eVar.f40012i0;
        this.f40014j0 = eVar.f40014j0;
        this.f40016k0 = eVar.f40016k0;
        this.f40018l0 = eVar.f40018l0;
        this.f40020m0 = eVar.f40020m0;
        this.f40022n0 = eVar.f40022n0;
        this.f40024o0 = eVar.f40024o0;
        this.f40026p0 = eVar.f40026p0;
        this.f40028q0 = eVar.f40028q0;
        this.f40030r0 = eVar.f40030r0;
        this.f40032s0 = eVar.f40032s0;
        this.f40034t0 = eVar.f40034t0;
        this.f40036u0 = eVar.f40036u0;
        this.f40038v0 = eVar.f40038v0;
        this.f40040w0 = eVar.f40040w0;
        this.f40042x0 = eVar.f40042x0;
        this.f40044y0 = eVar.f40044y0;
        this.f40046z0 = eVar.f40046z0;
        this.A0 = eVar.A0;
        this.B0 = eVar.B0;
        this.C0 = eVar.C0;
        this.D0 = eVar.D0;
        this.E0 = eVar.E0;
        this.F0 = eVar.F0;
        this.G0 = eVar.G0;
        this.H0 = eVar.H0;
        this.J0 = eVar.J0;
        this.K0 = eVar.K0;
        this.L0 = eVar.L0;
        this.M0 = eVar.M0;
        float[] fArr = this.N0;
        float[] fArr2 = eVar.N0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        e[] eVarArr = this.O0;
        e[] eVarArr2 = eVar.O0;
        eVarArr[0] = eVarArr2[0];
        eVarArr[1] = eVarArr2[1];
        e[] eVarArr3 = this.P0;
        e[] eVarArr4 = eVar.P0;
        eVarArr3[0] = eVarArr4[0];
        eVarArr3[1] = eVarArr4[1];
        e eVar2 = eVar.Q0;
        this.Q0 = eVar2 == null ? null : map.get(eVar2);
        e eVar3 = eVar.R0;
        this.R0 = eVar3 != null ? map.get(eVar3) : null;
    }

    public int n0() {
        return this.f40037v;
    }

    public void n1(float f10, int i10) {
        this.f40006f0 = f10;
        this.f40008g0 = i10;
    }

    public void o(androidx.constraintlayout.core.e eVar) {
        eVar.s(this.Q);
        eVar.s(this.R);
        eVar.s(this.S);
        eVar.s(this.T);
        if (this.f40022n0 > 0) {
            eVar.s(this.U);
        }
    }

    public int o0() {
        e eVar = this.f40000c0;
        return (eVar == null || !(eVar instanceof f)) ? this.f40010h0 : ((f) eVar).J1 + this.f40010h0;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0086 A[PHI: r0
      0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void o1(String str) {
        float fAbs;
        int i10 = 0;
        if (str == null || str.length() == 0) {
            this.f40006f0 = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i11 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            i11 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            i = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
            String strSubstring2 = str.substring(i);
            fAbs = strSubstring2.length() > 0 ? Float.parseFloat(strSubstring2) : i10;
        } else {
            String strSubstring3 = str.substring(i, iIndexOf2);
            String strSubstring4 = str.substring(iIndexOf2 + 1);
            if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                float f10 = Float.parseFloat(strSubstring3);
                float f11 = Float.parseFloat(strSubstring4);
                if (f10 > 0.0f && f11 > 0.0f) {
                    fAbs = i11 == 1 ? Math.abs(f11 / f10) : Math.abs(f10 / f11);
                }
            }
        }
        i10 = (fAbs > i10 ? 1 : (fAbs == i10 ? 0 : -1));
        if (i10 > 0) {
            this.f40006f0 = fAbs;
            this.f40008g0 = i11;
        }
    }

    public void p() {
        this.f40011i = true;
    }

    public int p0() {
        e eVar = this.f40000c0;
        return (eVar == null || !(eVar instanceof f)) ? this.f40012i0 : ((f) eVar).K1 + this.f40012i0;
    }

    public void p1(int i10) {
        if (this.L) {
            int i11 = i10 - this.f40022n0;
            int i12 = this.f40004e0 + i11;
            this.f40012i0 = i11;
            this.R.A(i11);
            this.T.A(i12);
            this.U.A(i10);
            this.f40027q = true;
        }
    }

    public void q() {
        if (this.f40003e == null) {
            this.f40003e = new androidx.constraintlayout.core.widgets.analyzer.l(this);
        }
        if (this.f40005f == null) {
            this.f40005f = new androidx.constraintlayout.core.widgets.analyzer.n(this);
        }
    }

    public boolean q0() {
        return this.L;
    }

    public void q1(int i10, int i11, int i12, int i13, int i14, int i15) {
        w1(i10, i11, i12, i13);
        h1(i14);
        if (i15 == 0) {
            this.f40025p = true;
            this.f40027q = false;
        } else if (i15 == 1) {
            this.f40025p = false;
            this.f40027q = true;
        } else if (i15 == 2) {
            this.f40025p = true;
            this.f40027q = true;
        } else {
            this.f40025p = false;
            this.f40027q = false;
        }
    }

    public d r(d.a aVar) {
        switch (a.f40047a[aVar.ordinal()]) {
            case 1:
                return this.Q;
            case 2:
                return this.R;
            case 3:
                return this.S;
            case 4:
                return this.T;
            case 5:
                return this.U;
            case 6:
                return this.X;
            case 7:
                return this.V;
            case 8:
                return this.W;
            case 9:
                return null;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    public boolean r0(int i10) {
        if (i10 == 0) {
            return (this.Q.f39965f != null ? 1 : 0) + (this.S.f39965f != null ? 1 : 0) < 2;
        }
        return ((this.R.f39965f != null ? 1 : 0) + (this.T.f39965f != null ? 1 : 0)) + (this.U.f39965f != null ? 1 : 0) < 2;
    }

    public void r1(int i10, int i11) {
        if (this.f40025p) {
            return;
        }
        this.Q.A(i10);
        this.S.A(i11);
        this.f40010h0 = i10;
        this.f40002d0 = i11 - i10;
        this.f40025p = true;
    }

    public ArrayList<d> s() {
        return this.Z;
    }

    public boolean s0() {
        int size = this.Z.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.Z.get(i10).n()) {
                return true;
            }
        }
        return false;
    }

    public void s1(int i10) {
        this.Q.A(i10);
        this.f40010h0 = i10;
    }

    public int t() {
        return this.f40022n0;
    }

    public boolean t0() {
        return (this.f40017l == -1 && this.f40019m == -1) ? false : true;
    }

    public void t1(int i10) {
        this.R.A(i10);
        this.f40012i0 = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f40042x0 != null ? android.support.v4.media.c.a(new StringBuilder("type: "), this.f40042x0, " ") : "");
        sb2.append(this.f40040w0 != null ? android.support.v4.media.c.a(new StringBuilder("id: "), this.f40040w0, " ") : "");
        sb2.append("(");
        sb2.append(this.f40010h0);
        sb2.append(", ");
        sb2.append(this.f40012i0);
        sb2.append(") - (");
        sb2.append(this.f40002d0);
        sb2.append(" x ");
        return android.support.v4.media.b.a(sb2, this.f40004e0, ")");
    }

    public float u(int i10) {
        if (i10 == 0) {
            return this.f40028q0;
        }
        if (i10 == 1) {
            return this.f40030r0;
        }
        return -1.0f;
    }

    public boolean u0(int i10, int i11) {
        d dVar;
        d dVar2;
        if (i10 == 0) {
            d dVar3 = this.Q.f39965f;
            if (dVar3 == null || !dVar3.o() || (dVar2 = this.S.f39965f) == null || !dVar2.o()) {
                return false;
            }
            return (this.S.f39965f.f() - this.S.g()) - (this.Q.g() + this.Q.f39965f.f()) >= i11;
        }
        d dVar4 = this.R.f39965f;
        if (dVar4 == null || !dVar4.o() || (dVar = this.T.f39965f) == null || !dVar.o()) {
            return false;
        }
        return (this.T.f39965f.f() - this.T.g()) - (this.R.g() + this.R.f39965f.f()) >= i11;
    }

    public void u1(int i10, int i11) {
        if (this.f40027q) {
            return;
        }
        this.R.A(i10);
        this.T.A(i11);
        this.f40012i0 = i10;
        this.f40004e0 = i11 - i10;
        if (this.L) {
            this.U.A(i10 + this.f40022n0);
        }
        this.f40027q = true;
    }

    public int v() {
        return p0() + this.f40004e0;
    }

    public void v0(d.a aVar, e eVar, d.a aVar2, int i10, int i11) {
        r(aVar).b(eVar.r(aVar2), i10, i11, true);
    }

    public void v1(int i10, int i11, int i12) {
        if (i12 == 0) {
            D1(i10, i11);
        } else if (i12 == 1) {
            Y1(i10, i11);
        }
    }

    public Object w() {
        return this.f40032s0;
    }

    public boolean w0() {
        return this.f40038v0;
    }

    public void w1(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        this.f40010h0 = i10;
        this.f40012i0 = i11;
        if (this.f40036u0 == 8) {
            this.f40002d0 = 0;
            this.f40004e0 = 0;
            return;
        }
        b[] bVarArr = this.f39998b0;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i16 < (i15 = this.f40002d0)) {
            i16 = i15;
        }
        if (bVarArr[1] == bVar2 && i17 < (i14 = this.f40004e0)) {
            i17 = i14;
        }
        this.f40002d0 = i16;
        this.f40004e0 = i17;
        int i18 = this.f40026p0;
        if (i17 < i18) {
            this.f40004e0 = i18;
        }
        int i19 = this.f40024o0;
        if (i16 < i19) {
            this.f40002d0 = i19;
        }
        int i20 = this.A;
        if (i20 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.f40002d0 = Math.min(this.f40002d0, i20);
        }
        int i21 = this.D;
        if (i21 > 0 && this.f39998b0[1] == b.MATCH_CONSTRAINT) {
            this.f40004e0 = Math.min(this.f40004e0, i21);
        }
        int i22 = this.f40002d0;
        if (i16 != i22) {
            this.f40017l = i22;
        }
        int i23 = this.f40004e0;
        if (i17 != i23) {
            this.f40019m = i23;
        }
    }

    public int x() {
        return this.f40034t0;
    }

    public void x1(d.a aVar, int i10) {
        int i11 = a.f40047a[aVar.ordinal()];
        if (i11 == 1) {
            this.Q.f39967h = i10;
            return;
        }
        if (i11 == 2) {
            this.R.f39967h = i10;
            return;
        }
        if (i11 == 3) {
            this.S.f39967h = i10;
        } else if (i11 == 4) {
            this.T.f39967h = i10;
        } else {
            if (i11 != 5) {
                return;
            }
            this.U.f39967h = i10;
        }
    }

    public String y() {
        return this.f40040w0;
    }

    public boolean y0() {
        return this.G;
    }

    public void y1(boolean z10) {
        this.L = z10;
    }

    public b z(int i10) {
        if (i10 == 0) {
            return H();
        }
        if (i10 == 1) {
            return j0();
        }
        return null;
    }

    public boolean z0() {
        return this.f40029r;
    }

    public void z1(int i10) {
        this.f40004e0 = i10;
        int i11 = this.f40026p0;
        if (i10 < i11) {
            this.f40004e0 = i11;
        }
    }

    public e(String str) {
        this.f39995a = false;
        this.f39997b = new p[2];
        this.f40003e = null;
        this.f40005f = null;
        this.f40007g = new boolean[]{true, true};
        this.f40009h = false;
        this.f40011i = true;
        this.f40013j = false;
        this.f40015k = true;
        this.f40017l = -1;
        this.f40019m = -1;
        this.f40021n = new v(this);
        this.f40025p = false;
        this.f40027q = false;
        this.f40029r = false;
        this.f40031s = false;
        this.f40033t = -1;
        this.f40035u = -1;
        this.f40037v = 0;
        this.f40039w = 0;
        this.f40041x = 0;
        this.f40043y = new int[2];
        this.f40045z = 0;
        this.A = 0;
        this.B = 1.0f;
        this.C = 0;
        this.D = 0;
        this.E = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.J = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.K = Float.NaN;
        this.L = false;
        this.N = false;
        this.O = 0;
        this.P = 0;
        d dVar = new d(this, d.a.LEFT);
        this.Q = dVar;
        d dVar2 = new d(this, d.a.TOP);
        this.R = dVar2;
        d dVar3 = new d(this, d.a.RIGHT);
        this.S = dVar3;
        d dVar4 = new d(this, d.a.BOTTOM);
        this.T = dVar4;
        d dVar5 = new d(this, d.a.BASELINE);
        this.U = dVar5;
        this.V = new d(this, d.a.CENTER_X);
        this.W = new d(this, d.a.CENTER_Y);
        d dVar6 = new d(this, d.a.CENTER);
        this.X = dVar6;
        this.Y = new d[]{dVar, dVar3, dVar2, dVar4, dVar5, dVar6};
        this.Z = new ArrayList<>();
        this.f39996a0 = new boolean[2];
        b bVar = b.FIXED;
        this.f39998b0 = new b[]{bVar, bVar};
        this.f40000c0 = null;
        this.f40002d0 = 0;
        this.f40004e0 = 0;
        this.f40006f0 = 0.0f;
        this.f40008g0 = -1;
        this.f40010h0 = 0;
        this.f40012i0 = 0;
        this.f40014j0 = 0;
        this.f40016k0 = 0;
        this.f40018l0 = 0;
        this.f40020m0 = 0;
        this.f40022n0 = 0;
        float f10 = A1;
        this.f40028q0 = f10;
        this.f40030r0 = f10;
        this.f40034t0 = 0;
        this.f40036u0 = 0;
        this.f40038v0 = false;
        this.f40040w0 = null;
        this.f40042x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new e[]{null, null};
        this.P0 = new e[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        d();
        k1(str);
    }

    public e(int i10, int i11, int i12, int i13) {
        this.f39995a = false;
        this.f39997b = new p[2];
        this.f40003e = null;
        this.f40005f = null;
        this.f40007g = new boolean[]{true, true};
        this.f40009h = false;
        this.f40011i = true;
        this.f40013j = false;
        this.f40015k = true;
        this.f40017l = -1;
        this.f40019m = -1;
        this.f40021n = new v(this);
        this.f40025p = false;
        this.f40027q = false;
        this.f40029r = false;
        this.f40031s = false;
        this.f40033t = -1;
        this.f40035u = -1;
        this.f40037v = 0;
        this.f40039w = 0;
        this.f40041x = 0;
        this.f40043y = new int[2];
        this.f40045z = 0;
        this.A = 0;
        this.B = 1.0f;
        this.C = 0;
        this.D = 0;
        this.E = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.J = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.K = Float.NaN;
        this.L = false;
        this.N = false;
        this.O = 0;
        this.P = 0;
        d dVar = new d(this, d.a.LEFT);
        this.Q = dVar;
        d dVar2 = new d(this, d.a.TOP);
        this.R = dVar2;
        d dVar3 = new d(this, d.a.RIGHT);
        this.S = dVar3;
        d dVar4 = new d(this, d.a.BOTTOM);
        this.T = dVar4;
        d dVar5 = new d(this, d.a.BASELINE);
        this.U = dVar5;
        this.V = new d(this, d.a.CENTER_X);
        this.W = new d(this, d.a.CENTER_Y);
        d dVar6 = new d(this, d.a.CENTER);
        this.X = dVar6;
        this.Y = new d[]{dVar, dVar3, dVar2, dVar4, dVar5, dVar6};
        this.Z = new ArrayList<>();
        this.f39996a0 = new boolean[2];
        b bVar = b.FIXED;
        this.f39998b0 = new b[]{bVar, bVar};
        this.f40000c0 = null;
        this.f40006f0 = 0.0f;
        this.f40008g0 = -1;
        this.f40014j0 = 0;
        this.f40016k0 = 0;
        this.f40018l0 = 0;
        this.f40020m0 = 0;
        this.f40022n0 = 0;
        float f10 = A1;
        this.f40028q0 = f10;
        this.f40030r0 = f10;
        this.f40034t0 = 0;
        this.f40036u0 = 0;
        this.f40038v0 = false;
        this.f40040w0 = null;
        this.f40042x0 = null;
        this.I0 = false;
        this.J0 = 0;
        this.K0 = 0;
        this.N0 = new float[]{-1.0f, -1.0f};
        this.O0 = new e[]{null, null};
        this.P0 = new e[]{null, null};
        this.Q0 = null;
        this.R0 = null;
        this.S0 = -1;
        this.T0 = -1;
        this.f40010h0 = i10;
        this.f40012i0 = i11;
        this.f40002d0 = i12;
        this.f40004e0 = i13;
        d();
    }

    public e(String str, int i10, int i11, int i12, int i13) {
        this(i10, i11, i12, i13);
        k1(str);
    }

    public e(int i10, int i11) {
        this(0, 0, i10, i11);
    }

    public e(String str, int i10, int i11) {
        this(0, 0, i10, i11);
        k1(str);
    }
}
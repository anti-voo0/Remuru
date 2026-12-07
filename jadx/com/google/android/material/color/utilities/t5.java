package com.google.android.material.color.utilities;

import androidx.annotation.c1;
import java.util.function.Function;

/* JADX INFO: compiled from: MaterialDynamicColors.java */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class t5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f78968a;

    public t5() {
        this.f78968a = false;
    }

    public static /* synthetic */ s6 B(t5 t5Var, k kVar) {
        return new s6(t5Var.Y2(), t5Var.X2(), 10.0d, t6.NEARER, false);
    }

    public static Double B0(t5 t5Var, k kVar) {
        if (t5Var.r2(kVar)) {
            return Double.valueOf(j.d(t5Var.S2().f78885c.apply(kVar).doubleValue(), 4.5d));
        }
        if (kVar.f78895c == u6.MONOCHROME) {
            return Double.valueOf(kVar.f78896d ? 0.0d : 100.0d);
        }
        return Double.valueOf(kVar.f78896d ? 90.0d : 30.0d);
    }

    public static /* synthetic */ s6 C(t5 t5Var, k kVar) {
        return new s6(t5Var.l2(), t5Var.k2(), 10.0d, t6.NEARER, false);
    }

    public static /* synthetic */ Double C1(k kVar) {
        if (s2(kVar)) {
            return Double.valueOf(kVar.f78896d ? 90.0d : 25.0d);
        }
        return Double.valueOf(kVar.f78896d ? 80.0d : 40.0d);
    }

    public static Double D(k kVar) {
        return Double.valueOf(kVar.f78899g.f78950b.e());
    }

    public static Double G1(t5 t5Var, k kVar) {
        if (t5Var.r2(kVar)) {
            return Double.valueOf(kVar.f78894b.e());
        }
        if (kVar.f78895c == u6.MONOCHROME) {
            return Double.valueOf(kVar.f78896d ? 85.0d : 25.0d);
        }
        return Double.valueOf(kVar.f78896d ? 30.0d : 90.0d);
    }

    public static /* synthetic */ Double J0(k kVar) {
        if (s2(kVar)) {
            return Double.valueOf(kVar.f78896d ? 100.0d : 0.0d);
        }
        return Double.valueOf(kVar.f78896d ? 80.0d : 40.0d);
    }

    public static /* synthetic */ Double L0(k kVar) {
        if (s2(kVar)) {
            return Double.valueOf(kVar.f78896d ? 10.0d : 90.0d);
        }
        return Double.valueOf(kVar.f78896d ? 20.0d : 100.0d);
    }

    public static /* synthetic */ Double M(k kVar) {
        if (s2(kVar)) {
            return Double.valueOf(kVar.f78896d ? 10.0d : 100.0d);
        }
        return Double.valueOf(kVar.f78896d ? 20.0d : 100.0d);
    }

    public static Double N(k kVar) {
        return Double.valueOf(kVar.f78898f.f78950b.e());
    }

    public static /* synthetic */ Double Q(t5 t5Var, k kVar) {
        t5Var.getClass();
        if (s2(kVar)) {
            return Double.valueOf(kVar.f78896d ? 60.0d : 49.0d);
        }
        if (t5Var.r2(kVar)) {
            return Double.valueOf(g.a(kVar.f78900h.e(kVar.f78894b.e())).e());
        }
        return Double.valueOf(kVar.f78896d ? 30.0d : 90.0d);
    }

    public static /* synthetic */ s6 X1(t5 t5Var, k kVar) {
        return new s6(t5Var.p3(), t5Var.q3(), 10.0d, t6.LIGHTER, true);
    }

    public static /* synthetic */ s6 Z0(t5 t5Var, k kVar) {
        return new s6(t5Var.Y2(), t5Var.X2(), 10.0d, t6.NEARER, false);
    }

    public static /* synthetic */ s6 a(t5 t5Var, k kVar) {
        return new s6(t5Var.T2(), t5Var.U2(), 10.0d, t6.LIGHTER, true);
    }

    public static Double a0(t5 t5Var, k kVar) {
        t5Var.getClass();
        boolean z10 = kVar.f78896d;
        double d10 = z10 ? 30.0d : 90.0d;
        if (kVar.f78895c == u6.MONOCHROME) {
            return Double.valueOf(z10 ? 30.0d : 85.0d);
        }
        if (!t5Var.r2(kVar)) {
            return Double.valueOf(d10);
        }
        r6 r6Var = kVar.f78899g;
        return Double.valueOf(m2(r6Var.f78951c, r6Var.f78952d, d10, !kVar.f78896d));
    }

    public static /* synthetic */ Double a1(k kVar) {
        if (s2(kVar)) {
            return Double.valueOf(kVar.f78896d ? 10.0d : 90.0d);
        }
        return Double.valueOf(kVar.f78896d ? 20.0d : 100.0d);
    }

    public static Double a2(k kVar) {
        return Double.valueOf(kVar.f78901i.f78950b.e());
    }

    public static Double c2(k kVar) {
        return Double.valueOf(kVar.f78900h.f78950b.e());
    }

    public static /* synthetic */ s6 e1(t5 t5Var, k kVar) {
        return new s6(t5Var.Z2(), t5Var.a3(), 10.0d, t6.LIGHTER, true);
    }

    public static /* synthetic */ s6 f(t5 t5Var, k kVar) {
        return new s6(t5Var.T2(), t5Var.U2(), 10.0d, t6.LIGHTER, true);
    }

    public static /* synthetic */ Double g1(t5 t5Var, k kVar) {
        t5Var.getClass();
        if (s2(kVar)) {
            return Double.valueOf(kVar.f78896d ? 0.0d : 100.0d);
        }
        if (t5Var.r2(kVar)) {
            return Double.valueOf(j.d(t5Var.o3().f78885c.apply(kVar).doubleValue(), 4.5d));
        }
        return Double.valueOf(kVar.f78896d ? 90.0d : 30.0d);
    }

    public static /* synthetic */ Double l(t5 t5Var, k kVar) {
        t5Var.getClass();
        if (s2(kVar)) {
            return Double.valueOf(kVar.f78896d ? 90.0d : 10.0d);
        }
        if (t5Var.r2(kVar)) {
            return Double.valueOf(j.d(t5Var.Y2().f78885c.apply(kVar).doubleValue(), 4.5d));
        }
        return Double.valueOf(kVar.f78896d ? 90.0d : 30.0d);
    }

    public static /* synthetic */ s6 l1(t5 t5Var, k kVar) {
        return new s6(t5Var.S2(), t5Var.R2(), 10.0d, t6.NEARER, false);
    }

    static double m2(double d10, double d11, double d12, boolean z10) {
        l lVarA = l.a(d10, d11, d12);
        if (lVarA.c() < d11) {
            double dC = lVarA.c();
            while (lVarA.c() < d11) {
                d12 += z10 ? -1.0d : 1.0d;
                l lVarA2 = l.a(d10, d11, d12);
                if (dC > lVarA2.c() || Math.abs(lVarA2.c() - d11) < 0.4d) {
                    return d12;
                }
                if (Math.abs(lVarA2.c() - d11) < Math.abs(lVarA.c() - d11)) {
                    lVarA = lVarA2;
                }
                dC = Math.max(dC, lVarA2.c());
            }
        }
        return d12;
    }

    public static /* synthetic */ Double p(k kVar) {
        if (s2(kVar)) {
            return Double.valueOf(kVar.f78896d ? 90.0d : 10.0d);
        }
        return Double.valueOf(kVar.f78896d ? 90.0d : 30.0d);
    }

    public static /* synthetic */ s6 p0(t5 t5Var, k kVar) {
        return new s6(t5Var.l2(), t5Var.k2(), 10.0d, t6.NEARER, false);
    }

    private boolean r2(k kVar) {
        u6 u6Var;
        u6 u6Var2;
        return !(!this.f78968a || (u6Var2 = kVar.f78895c) == u6.MONOCHROME || u6Var2 == u6.NEUTRAL) || (u6Var = kVar.f78895c) == u6.FIDELITY || u6Var == u6.CONTENT;
    }

    private static boolean s2(k kVar) {
        return kVar.f78895c == u6.MONOCHROME;
    }

    public static /* synthetic */ s6 t(t5 t5Var, k kVar) {
        return new s6(t5Var.S2(), t5Var.R2(), 10.0d, t6.NEARER, false);
    }

    public static /* synthetic */ s6 t0(t5 t5Var, k kVar) {
        return new s6(t5Var.Z2(), t5Var.a3(), 10.0d, t6.LIGHTER, true);
    }

    public static Double u0(k kVar) {
        return Double.valueOf(kVar.f78902j.f78950b.e());
    }

    public static /* synthetic */ s6 u1(t5 t5Var, k kVar) {
        return new s6(t5Var.p3(), t5Var.q3(), 10.0d, t6.LIGHTER, true);
    }

    public static /* synthetic */ s6 y1(t5 t5Var, k kVar) {
        return new s6(t5Var.o3(), t5Var.n3(), 10.0d, t6.NEARER, false);
    }

    public static /* synthetic */ s6 z0(t5 t5Var, k kVar) {
        return new s6(t5Var.o3(), t5Var.n3(), 10.0d, t6.NEARER, false);
    }

    @androidx.annotation.o0
    public j A2() {
        return new j("on_error_container", new g1(), new h1(), false, new Function() { // from class: com.google.android.material.color.utilities.i1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78882a.l2();
            }
        }, null, new e(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @androidx.annotation.o0
    public j B2() {
        return new j("on_primary", new u3(), new v3(), false, new Function() { // from class: com.google.android.material.color.utilities.w3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78983a.R2();
            }
        }, null, new e(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @androidx.annotation.o0
    public j C2() {
        return new j("on_primary_container", new r4(), new Function() { // from class: com.google.android.material.color.utilities.s4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.B0(this.f78959a, (k) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.t4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78967a.S2();
            }
        }, null, new e(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @androidx.annotation.o0
    public j D2() {
        return new j("on_primary_fixed", new p0(), new q0(), false, new Function() { // from class: com.google.android.material.color.utilities.r0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78946a.U2();
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.s0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78957a.T2();
            }
        }, new e(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @androidx.annotation.o0
    public j E2() {
        return new j("on_primary_fixed_variant", new e4(), new f4(), false, new Function() { // from class: com.google.android.material.color.utilities.g4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78876a.U2();
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.h4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78880a.T2();
            }
        }, new e(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @androidx.annotation.o0
    public j F2() {
        return new j("on_secondary", new o(), new p(), false, new Function() { // from class: com.google.android.material.color.utilities.q
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78939a.X2();
            }
        }, null, new e(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @androidx.annotation.o0
    public j G2() {
        return new j("on_secondary_container", new m0(), new Function() { // from class: com.google.android.material.color.utilities.n0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.l(this.f78922a, (k) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.o0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78934a.Y2();
            }
        }, null, new e(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @androidx.annotation.o0
    public j H2() {
        return new j("on_secondary_fixed", new b0(), new c0(), false, new Function() { // from class: com.google.android.material.color.utilities.d0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78832a.a3();
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.e0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78865a.Z2();
            }
        }, new e(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @androidx.annotation.o0
    public j I2() {
        return new j("on_secondary_fixed_variant", new w1(), new x1(), false, new Function() { // from class: com.google.android.material.color.utilities.y1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78986a.a3();
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.z1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78988a.Z2();
            }
        }, new e(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @androidx.annotation.o0
    public j J2() {
        return new j("on_surface", new w4(), new h5(), false, new s5(this), null, new e(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @androidx.annotation.o0
    public j K2() {
        return new j("on_surface_variant", new b1(), new c1(), false, new s5(this), null, new e(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @androidx.annotation.o0
    public j L2() {
        return new j("on_tertiary", new p3(), new a4(), false, new Function() { // from class: com.google.android.material.color.utilities.l4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78912a.n3();
            }
        }, null, new e(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @androidx.annotation.o0
    public j M2() {
        return new j("on_tertiary_container", new i0(), new Function() { // from class: com.google.android.material.color.utilities.k0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.g1(this.f78904a, (k) obj);
            }
        }, false, new Function() { // from class: com.google.android.material.color.utilities.l0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78910a.o3();
            }
        }, null, new e(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @androidx.annotation.o0
    public j N2() {
        return new j("on_tertiary_fixed", new v2(), new w2(), false, new Function() { // from class: com.google.android.material.color.utilities.x2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78984a.q3();
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.y2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78987a.p3();
            }
        }, new e(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @androidx.annotation.o0
    public j O2() {
        return new j("on_tertiary_fixed_variant", new j2(), new k2(), false, new Function() { // from class: com.google.android.material.color.utilities.l2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78911a.q3();
            }
        }, new Function() { // from class: com.google.android.material.color.utilities.m2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78918a.p3();
            }
        }, new e(3.0d, 4.5d, 7.0d, 11.0d), null);
    }

    @androidx.annotation.o0
    public j P2() {
        return new j("outline", new w(), new x(), false, new s5(this), null, new e(1.5d, 3.0d, 4.5d, 7.0d), null);
    }

    @androidx.annotation.o0
    public j Q2() {
        return new j("outline_variant", new q3(), new r3(), false, new s5(this), null, new e(1.0d, 1.0d, 3.0d, 4.5d), null);
    }

    @androidx.annotation.o0
    public j R2() {
        return new j("primary", new s1(), new t1(), true, new s5(this), null, new e(3.0d, 4.5d, 7.0d, 7.0d), new Function() { // from class: com.google.android.material.color.utilities.u1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.l1(this.f78969a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j S2() {
        return new j("primary_container", new f3(), new Function() { // from class: com.google.android.material.color.utilities.g3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.G1(this.f78875a, (k) obj);
            }
        }, true, new s5(this), null, new e(1.0d, 1.0d, 3.0d, 4.5d), new Function() { // from class: com.google.android.material.color.utilities.h3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.t(this.f78879a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j T2() {
        return new j("primary_fixed", new j5(), new k5(), true, new s5(this), null, new e(1.0d, 1.0d, 3.0d, 4.5d), new Function() { // from class: com.google.android.material.color.utilities.l5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.a(this.f78913a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j U2() {
        return new j("primary_fixed_dim", new m5(), new n5(), true, new s5(this), null, new e(1.0d, 1.0d, 3.0d, 4.5d), new Function() { // from class: com.google.android.material.color.utilities.o5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.f(this.f78937a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j V2() {
        return j.f("primary_palette_key_color", new g2(), new h2());
    }

    @androidx.annotation.o0
    public j W2() {
        return new j("scrim", new v1(), new f5(), false, null, null, null, null);
    }

    @androidx.annotation.o0
    public j X2() {
        return new j("secondary", new r(), new s(), true, new s5(this), null, new e(3.0d, 4.5d, 7.0d, 7.0d), new Function() { // from class: com.google.android.material.color.utilities.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.B(this.f78966a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j Y2() {
        return new j("secondary_container", new r2(), new Function() { // from class: com.google.android.material.color.utilities.s2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.a0(this.f78958a, (k) obj);
            }
        }, true, new s5(this), null, new e(1.0d, 1.0d, 3.0d, 4.5d), new Function() { // from class: com.google.android.material.color.utilities.u2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.Z0(this.f78970a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j Z2() {
        return new j("secondary_fixed", new b4(), new c4(), true, new s5(this), null, new e(1.0d, 1.0d, 3.0d, 4.5d), new Function() { // from class: com.google.android.material.color.utilities.d4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.e1(this.f78834a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j a3() {
        return new j("secondary_fixed_dim", new u4(), new v4(), true, new s5(this), null, new e(1.0d, 1.0d, 3.0d, 4.5d), new Function() { // from class: com.google.android.material.color.utilities.x4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.t0(this.f78985a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j b3() {
        return j.f("secondary_palette_key_color", new n2(), new o2());
    }

    @androidx.annotation.o0
    public j c3() {
        return new j("shadow", new e5(), new f5(), false, null, null, null, null);
    }

    @androidx.annotation.o0
    public j d3() {
        return new j("surface", new n(), new i2(), true, null, null, null, null);
    }

    @androidx.annotation.o0
    public j e3() {
        return new j("surface_bright", new s3(), new t3(), true, null, null, null, null);
    }

    @androidx.annotation.o0
    public j f3() {
        return new j("surface_container", new z0(), new a1(), true, null, null, null, null);
    }

    @androidx.annotation.o0
    public j g2() {
        return new j("background", new i3(), new j3(), true, null, null, null, null);
    }

    @androidx.annotation.o0
    public j g3() {
        return new j("surface_container_high", new k3(), new l3(), true, null, null, null, null);
    }

    @androidx.annotation.o0
    public j h2() {
        return j.f("control_activated", new e2(), new f2());
    }

    @androidx.annotation.o0
    public j h3() {
        return new j("surface_container_highest", new g5(), new i5(), true, null, null, null, null);
    }

    @androidx.annotation.o0
    public j i2() {
        return new j("control_highlight", new b3(), new c3(), false, null, null, null, null, new d3());
    }

    @androidx.annotation.o0
    public j i3() {
        return new j("surface_container_low", new p2(), new q2(), true, null, null, null, null);
    }

    @androidx.annotation.o0
    public j j2() {
        return j.f("control_normal", new q1(), new b2());
    }

    @androidx.annotation.o0
    public j j3() {
        return new j("surface_container_lowest", new u(), new v(), true, null, null, null, null);
    }

    @androidx.annotation.o0
    public j k2() {
        return new j("error", new t0(), new v0(), true, new s5(this), null, new e(3.0d, 4.5d, 7.0d, 7.0d), new Function() { // from class: com.google.android.material.color.utilities.w0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.C(this.f78982a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j k3() {
        return new j("surface_dim", new u0(), new f1(), true, null, null, null, null);
    }

    @androidx.annotation.o0
    public j l2() {
        return new j("error_container", new l1(), new m1(), true, new s5(this), null, new e(1.0d, 1.0d, 3.0d, 4.5d), new Function() { // from class: com.google.android.material.color.utilities.n1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.p0(this.f78923a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j l3() {
        return new j("surface_tint", new z(), new a0(), true, null, null, null, null);
    }

    @androidx.annotation.o0
    public j m3() {
        return new j("surface_variant", new y4(), new z4(), true, null, null, null, null);
    }

    @androidx.annotation.o0
    public j n2(@androidx.annotation.o0 k kVar) {
        return kVar.f78896d ? e3() : k3();
    }

    @androidx.annotation.o0
    public j n3() {
        return new j("tertiary", new a2(), new c2(), true, new s5(this), null, new e(3.0d, 4.5d, 7.0d, 7.0d), new Function() { // from class: com.google.android.material.color.utilities.d2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.y1(this.f78833a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j o2() {
        return new j("inverse_on_surface", new f0(), new g0(), false, new Function() { // from class: com.google.android.material.color.utilities.h0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78878a.q2();
            }
        }, null, new e(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    @androidx.annotation.o0
    public j o3() {
        return new j("tertiary_container", new p5(), new Function() { // from class: com.google.android.material.color.utilities.q5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.Q(this.f78940a, (k) obj);
            }
        }, true, new s5(this), null, new e(1.0d, 1.0d, 3.0d, 4.5d), new Function() { // from class: com.google.android.material.color.utilities.r5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.z0(this.f78948a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j p2() {
        return new j("inverse_primary", new x3(), new y3(), false, new Function() { // from class: com.google.android.material.color.utilities.z3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78989a.q2();
            }
        }, null, new e(3.0d, 4.5d, 7.0d, 7.0d), null);
    }

    @androidx.annotation.o0
    public j p3() {
        return new j("tertiary_fixed", new o1(), new p1(), true, new s5(this), null, new e(1.0d, 1.0d, 3.0d, 4.5d), new Function() { // from class: com.google.android.material.color.utilities.r1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.X1(this.f78947a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j q2() {
        return new j("inverse_surface", new d1(), new e1(), false, null, null, null, null);
    }

    @androidx.annotation.o0
    public j q3() {
        return new j("tertiary_fixed_dim", new i4(), new j4(), true, new s5(this), null, new e(1.0d, 1.0d, 3.0d, 4.5d), new Function() { // from class: com.google.android.material.color.utilities.k4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return t5.u1(this.f78905a, (k) obj);
            }
        });
    }

    @androidx.annotation.o0
    public j r3() {
        return j.f("tertiary_palette_key_color", new z2(), new a3());
    }

    @androidx.annotation.o0
    public j s3() {
        return j.f("text_hint_inverse", new c5(), new d5());
    }

    @androidx.annotation.o0
    public j t3() {
        return j.f("text_primary_inverse", new x0(), new y0());
    }

    @androidx.annotation.o0
    public j u3() {
        return j.f("text_primary_inverse_disable_only", new p4(), new q4());
    }

    @androidx.annotation.o0
    public j v3() {
        return j.f("text_secondary_and_tertiary_inverse", new j1(), new k1());
    }

    @androidx.annotation.o0
    public j w2() {
        return j.f("neutral_palette_key_color", new y(), new j0());
    }

    @androidx.annotation.o0
    public j w3() {
        return j.f("text_secondary_and_tertiary_inverse_disabled", new t2(), new e3());
    }

    @androidx.annotation.o0
    public j x2() {
        return j.f("neutral_variant_palette_key_color", new a5(), new b5());
    }

    @androidx.annotation.o0
    public j y2() {
        return new j("on_background", new m3(), new n3(), false, new Function() { // from class: com.google.android.material.color.utilities.o3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78935a.g2();
            }
        }, null, new e(3.0d, 3.0d, 4.5d, 7.0d), null);
    }

    @androidx.annotation.o0
    public j z2() {
        return new j("on_error", new m4(), new n4(), false, new Function() { // from class: com.google.android.material.color.utilities.o4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f78936a.k2();
            }
        }, null, new e(4.5d, 7.0d, 11.0d, 21.0d), null);
    }

    public t5(boolean z10) {
        this.f78968a = z10;
    }
}
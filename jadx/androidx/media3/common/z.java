package androidx.media3.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.UUID;

/* JADX INFO: compiled from: C.java */
/* JADX INFO: loaded from: classes3.dex */
public final class z {
    public static final int A = 0;
    public static final int A0 = 1;

    @androidx.media3.common.util.h1
    @Deprecated
    public static final int A1 = 2;

    @androidx.media3.common.util.h1
    public static final int A2 = 3;
    public static final int A3 = 16384;
    public static final int B = 3;

    @androidx.media3.common.util.h1
    @Deprecated
    public static final int B0 = 1;
    public static final int B1 = 3;

    @androidx.media3.common.util.h1
    public static final int B2 = 4;
    public static final int B3 = 32768;
    public static final int C = 2;
    public static final int C0 = 0;

    @androidx.media3.common.util.h1
    @Deprecated
    public static final int C1 = 3;

    @androidx.media3.common.util.h1
    public static final int C2 = 5;

    @androidx.media3.common.util.h1
    public static final int C3 = 0;

    @androidx.media3.common.util.h1
    public static final int D = 268435456;

    @androidx.media3.common.util.h1
    @Deprecated
    public static final int D0 = 0;
    public static final int D1 = 4;

    @androidx.media3.common.util.h1
    public static final int D2 = 2;

    @androidx.media3.common.util.h1
    public static final int D3 = 1;
    public static final int E = 21;
    public static final int E0 = 1;

    @androidx.media3.common.util.h1
    @Deprecated
    public static final int E1 = 4;

    @androidx.media3.common.util.h1
    public static final int E2 = 1;

    @androidx.media3.common.util.h1
    public static final int E3 = 2;

    @androidx.media3.common.util.h1
    public static final int F = 1342177280;
    public static final int F0 = 4;

    @androidx.media3.common.util.h1
    public static final int F1 = -1;

    @androidx.media3.common.util.h1
    public static final int F2 = 6;

    @androidx.media3.common.util.h1
    public static final int F3 = 3;
    public static final int G = 22;
    public static final int G0 = 11;

    @androidx.media3.common.util.h1
    public static final int G1 = -2;

    @androidx.media3.common.util.h1
    public static final int G2 = 1;

    @androidx.media3.common.util.h1
    public static final int G3 = 4;

    @androidx.media3.common.util.h1
    public static final int H = 1610612736;
    public static final int H0 = 12;

    @androidx.media3.common.util.h1
    public static final int H1 = -3;

    @androidx.media3.common.util.h1
    public static final int H2 = 3;

    @androidx.media3.common.util.h1
    public static final int H3 = 4;
    public static final int I = 4;
    public static final int I0 = 13;

    @androidx.media3.common.util.h1
    public static final int I1 = -4;

    @androidx.media3.common.util.h1
    public static final int I2 = 2;

    @androidx.media3.common.util.h1
    public static final int I3 = 3;

    @androidx.media3.common.util.h1
    public static final int J = 1879048192;
    public static final int J0 = 16;

    @androidx.media3.common.util.h1
    public static final int J1 = -5;

    @androidx.media3.common.util.h1
    public static final int J2 = 10;

    @androidx.media3.common.util.h1
    public static final int J3 = 2;
    public static final int K = 9;
    public static final int K0 = 14;

    @androidx.media3.common.util.h1
    public static final int K1 = 0;

    @androidx.media3.common.util.h1
    public static final int K2 = 6;

    @androidx.media3.common.util.h1
    public static final int K3 = 1;
    public static final int L = 10;
    public static final int L0 = 1;

    @androidx.media3.common.util.h1
    public static final int L1 = 1;

    @androidx.media3.common.util.h1
    public static final int L2 = 7;

    @androidx.media3.common.util.h1
    public static final int L3 = 0;
    public static final int M = 11;
    public static final int M0 = 5;

    @androidx.media3.common.util.h1
    public static final int M1 = 2;

    @androidx.media3.common.util.h1
    public static final int M2 = 2;

    @androidx.media3.common.util.h1
    public static final int M3 = 0;
    public static final int N = 12;
    public static final int N0 = 9;

    @androidx.media3.common.util.h1
    public static final int N1 = 3;

    @androidx.media3.common.util.h1
    public static final int N2 = 1;

    @androidx.media3.common.util.h1
    public static final int N3 = 1;
    public static final int O = 16;
    public static final int O0 = 8;

    @androidx.media3.common.util.h1
    public static final int O1 = 4;

    @androidx.media3.common.util.h1
    public static final int O2 = 0;

    @androidx.media3.common.util.h1
    public static final int O3 = 2;
    public static final int P = 15;
    public static final int P0 = 7;

    @androidx.media3.common.util.h1
    public static final int P1 = 5;

    @androidx.media3.common.util.h1
    public static final int P2 = 1;

    @androidx.media3.common.util.h1
    public static final int P3 = 3;

    @androidx.media3.common.util.h1
    public static final int Q = 1073741824;
    public static final int Q0 = 10;

    @androidx.media3.common.util.h1
    public static final int Q1 = 6;

    @androidx.media3.common.util.h1
    public static final int Q2 = 2;

    @androidx.media3.common.util.h1
    public static final int Q3 = 9729;
    public static final int R = 5;
    public static final int R0 = 6;

    @androidx.media3.common.util.h1
    public static final int R1 = 7;

    @androidx.media3.common.util.h1
    public static final int R2 = 3;

    @androidx.media3.common.util.h1
    public static final int R3 = 9987;
    public static final int S = 6;
    public static final int S0 = 0;

    @androidx.media3.common.util.h1
    public static final int S1 = 8;

    @androidx.media3.common.util.h1
    public static final int S2 = 0;
    public static final int T = 18;
    public static final int T0 = 2;

    @androidx.media3.common.util.h1
    public static final int T1 = 10000;

    @androidx.media3.common.util.h1
    public static final int T2 = -1000;
    public static final int U = 17;
    public static final int U0 = 3;
    public static final int U1 = -2;

    @androidx.media3.common.util.h1
    public static final int U2 = -2000;
    public static final int V = 7;
    public static final int V0 = 1;
    public static final int V1 = -1;

    @androidx.media3.common.util.h1
    public static final int V2 = -3000;
    public static final int W = 8;
    public static final int W0 = 3;
    public static final int W1 = 0;

    @androidx.media3.common.util.h1
    public static final int W2 = -4000;
    public static final int X = 30;
    public static final int X0 = 2;
    public static final int X1 = 1;

    @androidx.media3.common.util.h1
    public static final int X2 = -4000;
    public static final int Y = 14;

    @androidx.media3.common.util.h1
    public static final int Y0 = 1;
    public static final int Y1 = 2;

    @androidx.media3.common.util.h1
    public static final int Y2 = 0;
    public static final int Z = 20;

    @androidx.media3.common.util.h1
    public static final int Z0 = 2;
    public static final int Z1 = 3;

    @androidx.media3.common.util.h1
    public static final int Z2 = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f49198a = Long.MIN_VALUE;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49199a0 = 31;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49200a1 = 1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public static final int f49201a2 = 4;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49202a3 = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f49203b = -9223372036854775807L;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f49204b0 = 0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49205b1 = 4;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public static final int f49206b2 = 5;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49207b3 = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f49208c = -1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int f49209c0 = 1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49210c1 = 67108864;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public static final int f49211c2 = 6;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49212c3 = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f49213d = -1;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int f49214d0 = 4;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49215d1 = 134217728;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public static final int f49216d2 = 10000;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49217d3 = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f49218e = -3.4028235E38f;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int f49219e0 = 8;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49220e1 = 268435456;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49221e2 = 0;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49222e3 = 9;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49223f = -2147483647;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int f49224f0 = 3;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49225f1 = 536870912;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49226f2 = 1;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49227f3 = 10;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f49228g = -1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final int f49229g0 = 5;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49230g1 = 1073741824;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49231g2 = 2;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49232g3 = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49233h = -1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int f49234h0 = 2;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49235h1 = 0;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49236h2 = 3;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49237h3 = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final long f49238i = 1000;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int f49239i0 = 1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49240i1 = 1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49241i2 = 4;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49242i3 = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final long f49243j = 1000000;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int f49244j0 = 0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49245j1 = -1;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49246j2 = 10000;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    public static final int f49247j3 = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final long f49248k = 1000000000;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final int f49249k0 = 10;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49250k1 = 0;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49251k2 = 65536;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    public static final int f49252k3 = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49253l = 8;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int f49254l0 = 3;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49255l1 = 1;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public static final long f49256l2 = 5000;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    public static final int f49257l3 = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49258m = 4;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final int f49259m0 = 1;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49260m1 = 1;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    public static final long f49261m2 = 15000;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    public static final int f49262m3 = 1;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final int f49264n0 = 2;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49265n1 = 2;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public static final long f49266n2 = 3000;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public static final int f49267n3 = 2;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final int f49269o0 = 4;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49270o1 = 1;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    public static final int f49272o3 = 4;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f49274p0 = 8;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49275p1 = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public static final int f49277p3 = 8;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final int f49279q0 = 16;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49280q1 = 0;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    public static final int f49282q3 = 16;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49283r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49284r0 = 0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final int f49285r1 = 1;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    public static final int f49287r3 = 32;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f49288s = 0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49289s0 = 1;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final int f49290s1 = 2;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public static final UUID f49291s2;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    public static final int f49292s3 = 64;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f49293t = 1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49294t0 = 2;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public static final int f49295t1 = 4;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    public static final UUID f49296t2;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    public static final int f49297t3 = 128;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f49298u = 2;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final int f49299u0 = 3;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    public static final UUID f49301u2;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    public static final int f49302u3 = 256;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f49303v = 10000;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f49304v0 = 3;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final int f49305v1 = 0;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public static final UUID f49306v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public static final int f49307v3 = 512;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49308w = 0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final int f49309w0 = 2;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f49310w1 = 0;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final UUID f49311w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    public static final int f49312w3 = 1024;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49313x = 1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f49314x0 = 2;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final int f49315x1 = 1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49316x2 = 0;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    public static final int f49317x3 = 2048;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49318y = 2;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final int f49319y0 = 4;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f49320y1 = 1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49321y2 = 1;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    public static final int f49322y3 = 4096;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49323z = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f49324z0 = 4;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public static final int f49325z1 = 2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f49326z2 = 2;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    public static final int f49327z3 = 8192;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final String f49273p = "ssai";

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final String f49286r2 = "cbcs";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final String f49278q = "csai";

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final String f49281q2 = "cens";

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final String f49276p2 = "cbc1";

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final String f49271o2 = "cenc";

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final String f49300u1 = "und";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final String f49263n = "serif";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final String f49268o = "sans-serif";

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a0 {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b0 {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c0 {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d0 {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e0 {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @SuppressLint({"UniqueConstants"})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface f0 {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface g0 {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface h0 {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface i0 {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface k {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface l {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface n {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface p {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface q {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface r {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface s {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface t {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface u {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface v {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface w {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface x {
    }

    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface y {
    }

    /* JADX INFO: renamed from: androidx.media3.common.z$z, reason: collision with other inner class name */
    /* JADX INFO: compiled from: C.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @SuppressLint({"UniqueConstants"})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0432z {
    }

    static {
        f49283r = Build.VERSION.SDK_INT >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
        f49291s2 = new UUID(0L, 0L);
        f49296t2 = new UUID(1186680826959645954L, -5988876978535335093L);
        f49301u2 = new UUID(-2129748144642739255L, 8654423357094679310L);
        f49306v2 = new UUID(-1301668207276963122L, -6645017420763422227L);
        f49311w2 = new UUID(-7348484286925749626L, -6083546864340672619L);
    }

    private z() {
    }

    @y5.l(imports = {"androidx.media3.common.util.Util"}, replacement = "Util.generateAudioSessionIdV21(context)")
    @androidx.media3.common.util.h1
    @Deprecated
    public static int a(Context context) {
        return androidx.media3.common.util.r1.Y(context);
    }

    @y5.l(imports = {"androidx.media3.common.util.Util"}, replacement = "Util.getErrorCodeForMediaDrmErrorCode(mediaDrmErrorCode)")
    @androidx.media3.common.util.h1
    @Deprecated
    public static int b(int i10) {
        return androidx.media3.common.util.r1.y0(i10);
    }

    @y5.l(imports = {"androidx.media3.common.util.Util"}, replacement = "Util.getFormatSupportString(formatSupport)")
    @androidx.media3.common.util.h1
    @Deprecated
    public static String c(int i10) {
        return androidx.media3.common.util.r1.A0(i10);
    }

    @y5.l(imports = {"androidx.media3.common.util.Util"}, replacement = "Util.msToUs(timeMs)")
    @androidx.media3.common.util.h1
    @Deprecated
    public static long d(long j10) {
        return androidx.media3.common.util.r1.N1(j10);
    }

    @y5.l(imports = {"androidx.media3.common.util.Util"}, replacement = "Util.usToMs(timeUs)")
    @androidx.media3.common.util.h1
    @Deprecated
    public static long e(long j10) {
        return androidx.media3.common.util.r1.Q2(j10);
    }
}
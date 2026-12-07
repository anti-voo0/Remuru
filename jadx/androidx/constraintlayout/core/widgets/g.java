package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: Flow.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends n {

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final int f40060p2 = 0;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public static final int f40061q2 = 1;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    public static final int f40062r2 = 2;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public static final int f40063s2 = 0;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    public static final int f40064t2 = 1;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    public static final int f40065u2 = 2;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public static final int f40066v2 = 3;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final int f40067w2 = 0;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final int f40068x2 = 1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public static final int f40069y2 = 2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public static final int f40070z2 = 3;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    private e[] f40084n2;
    private int Q1 = -1;
    private int R1 = -1;
    private int S1 = -1;
    private int T1 = -1;
    private int U1 = -1;
    private int V1 = -1;
    private float W1 = 0.5f;
    private float X1 = 0.5f;
    private float Y1 = 0.5f;
    private float Z1 = 0.5f;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private float f40071a2 = 0.5f;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private float f40072b2 = 0.5f;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    private int f40073c2 = 0;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private int f40074d2 = 0;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private int f40075e2 = 2;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    private int f40076f2 = 2;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private int f40077g2 = 0;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private int f40078h2 = -1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private int f40079i2 = 0;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private ArrayList<a> f40080j2 = new ArrayList<>();

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    private e[] f40081k2 = null;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    private e[] f40082l2 = null;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    private int[] f40083m2 = null;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    private int f40085o2 = 0;

    /* JADX INFO: compiled from: Flow.java */
    private class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f40086a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private d f40089d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f40090e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private d f40091f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f40092g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f40093h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f40094i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f40095j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f40096k;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f40102q;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f40087b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f40088c = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f40097l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f40098m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f40099n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f40100o = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f40101p = 0;

        a(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11) {
            this.f40093h = 0;
            this.f40094i = 0;
            this.f40095j = 0;
            this.f40096k = 0;
            this.f40102q = 0;
            this.f40086a = i10;
            this.f40089d = dVar;
            this.f40090e = dVar2;
            this.f40091f = dVar3;
            this.f40092g = dVar4;
            this.f40093h = g.this.t2();
            this.f40094i = g.this.v2();
            this.f40095j = g.this.u2();
            this.f40096k = g.this.s2();
            this.f40102q = i11;
        }

        private void h() {
            this.f40097l = 0;
            this.f40098m = 0;
            this.f40087b = null;
            this.f40088c = 0;
            int i10 = this.f40100o;
            for (int i11 = 0; i11 < i10 && this.f40099n + i11 < g.this.f40085o2; i11++) {
                e eVar = g.this.f40084n2[this.f40099n + i11];
                if (this.f40086a == 0) {
                    int iM0 = eVar.m0();
                    int i12 = g.this.f40073c2;
                    if (eVar.l0() == 8) {
                        i12 = 0;
                    }
                    this.f40097l = iM0 + i12 + this.f40097l;
                    int iF3 = g.this.f3(eVar, this.f40102q);
                    if (this.f40087b == null || this.f40088c < iF3) {
                        this.f40087b = eVar;
                        this.f40088c = iF3;
                        this.f40098m = iF3;
                    }
                } else {
                    int iG3 = g.this.g3(eVar, this.f40102q);
                    int iF32 = g.this.f3(eVar, this.f40102q);
                    int i13 = g.this.f40074d2;
                    if (eVar.l0() == 8) {
                        i13 = 0;
                    }
                    this.f40098m = iF32 + i13 + this.f40098m;
                    if (this.f40087b == null || this.f40088c < iG3) {
                        this.f40087b = eVar;
                        this.f40088c = iG3;
                        this.f40097l = iG3;
                    }
                }
            }
        }

        public void b(e eVar) {
            if (this.f40086a == 0) {
                int iG3 = g.this.g3(eVar, this.f40102q);
                if (eVar.H() == e.b.MATCH_CONSTRAINT) {
                    this.f40101p++;
                    iG3 = 0;
                }
                this.f40097l = iG3 + (eVar.l0() != 8 ? g.this.f40073c2 : 0) + this.f40097l;
                int iF3 = g.this.f3(eVar, this.f40102q);
                if (this.f40087b == null || this.f40088c < iF3) {
                    this.f40087b = eVar;
                    this.f40088c = iF3;
                    this.f40098m = iF3;
                }
            } else {
                int iG32 = g.this.g3(eVar, this.f40102q);
                int iF32 = g.this.f3(eVar, this.f40102q);
                if (eVar.j0() == e.b.MATCH_CONSTRAINT) {
                    this.f40101p++;
                    iF32 = 0;
                }
                this.f40098m = iF32 + (eVar.l0() != 8 ? g.this.f40074d2 : 0) + this.f40098m;
                if (this.f40087b == null || this.f40088c < iG32) {
                    this.f40087b = eVar;
                    this.f40088c = iG32;
                    this.f40097l = iG32;
                }
            }
            this.f40100o++;
        }

        public void c() {
            this.f40088c = 0;
            this.f40087b = null;
            this.f40097l = 0;
            this.f40098m = 0;
            this.f40099n = 0;
            this.f40100o = 0;
            this.f40101p = 0;
        }

        public void d(boolean z10, int i10, boolean z11) {
            e eVar;
            int i11;
            char c10;
            float f10;
            float f11;
            int i12 = this.f40100o;
            for (int i13 = 0; i13 < i12 && this.f40099n + i13 < g.this.f40085o2; i13++) {
                e eVar2 = g.this.f40084n2[this.f40099n + i13];
                if (eVar2 != null) {
                    eVar2.U0();
                }
            }
            if (i12 == 0 || this.f40087b == null) {
                return;
            }
            boolean z12 = z11 && i10 == 0;
            int i14 = -1;
            int i15 = -1;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = z10 ? (i12 - 1) - i16 : i16;
                if (this.f40099n + i17 >= g.this.f40085o2) {
                    break;
                }
                e eVar3 = g.this.f40084n2[this.f40099n + i17];
                if (eVar3 != null && eVar3.l0() == 0) {
                    if (i14 == -1) {
                        i14 = i16;
                    }
                    i15 = i16;
                }
            }
            e eVar4 = null;
            if (this.f40086a != 0) {
                e eVar5 = this.f40087b;
                eVar5.C1(g.this.Q1);
                int i18 = this.f40093h;
                if (i10 > 0) {
                    i18 += g.this.f40073c2;
                }
                if (z10) {
                    eVar5.S.a(this.f40091f, i18);
                    if (z11) {
                        eVar5.Q.a(this.f40089d, this.f40095j);
                    }
                    if (i10 > 0) {
                        this.f40091f.f39963d.Q.a(eVar5.S, 0);
                    }
                } else {
                    eVar5.Q.a(this.f40089d, i18);
                    if (z11) {
                        eVar5.S.a(this.f40091f, this.f40095j);
                    }
                    if (i10 > 0) {
                        this.f40089d.f39963d.S.a(eVar5.Q, 0);
                    }
                }
                for (int i19 = 0; i19 < i12 && this.f40099n + i19 < g.this.f40085o2; i19++) {
                    e eVar6 = g.this.f40084n2[this.f40099n + i19];
                    if (eVar6 != null) {
                        if (i19 == 0) {
                            eVar6.l(eVar6.R, this.f40090e, this.f40094i);
                            int i20 = g.this.R1;
                            float f12 = g.this.X1;
                            if (this.f40099n == 0 && g.this.T1 != -1) {
                                i20 = g.this.T1;
                                f12 = g.this.Z1;
                            } else if (z11 && g.this.V1 != -1) {
                                i20 = g.this.V1;
                                f12 = g.this.f40072b2;
                            }
                            eVar6.X1(i20);
                            eVar6.W1(f12);
                        }
                        if (i19 == i12 - 1) {
                            eVar6.l(eVar6.T, this.f40092g, this.f40096k);
                        }
                        if (eVar4 != null) {
                            eVar6.R.a(eVar4.T, g.this.f40074d2);
                            if (i19 == i14) {
                                eVar6.R.B(this.f40094i);
                            }
                            eVar4.T.a(eVar6.R, 0);
                            if (i19 == i15 + 1) {
                                eVar4.T.B(this.f40096k);
                            }
                        }
                        if (eVar6 == eVar5) {
                            eVar4 = eVar6;
                        } else if (z10) {
                            int i21 = g.this.f40075e2;
                            if (i21 == 0) {
                                eVar6.S.a(eVar5.S, 0);
                            } else if (i21 == 1) {
                                eVar6.Q.a(eVar5.Q, 0);
                            } else if (i21 == 2) {
                                eVar6.Q.a(eVar5.Q, 0);
                                eVar6.S.a(eVar5.S, 0);
                            }
                            eVar4 = eVar6;
                        } else {
                            int i22 = g.this.f40075e2;
                            if (i22 == 0) {
                                eVar6.Q.a(eVar5.Q, 0);
                            } else if (i22 == 1) {
                                eVar6.S.a(eVar5.S, 0);
                            } else if (i22 == 2) {
                                if (z12) {
                                    eVar6.Q.a(this.f40089d, this.f40093h);
                                    eVar6.S.a(this.f40091f, this.f40095j);
                                } else {
                                    eVar6.Q.a(eVar5.Q, 0);
                                    eVar6.S.a(eVar5.S, 0);
                                }
                            }
                            eVar4 = eVar6;
                        }
                    }
                }
                return;
            }
            e eVar7 = this.f40087b;
            eVar7.X1(g.this.R1);
            int i23 = this.f40094i;
            if (i10 > 0) {
                i23 += g.this.f40074d2;
            }
            eVar7.R.a(this.f40090e, i23);
            if (z11) {
                eVar7.T.a(this.f40092g, this.f40096k);
            }
            if (i10 > 0) {
                this.f40090e.f39963d.T.a(eVar7.R, 0);
            }
            char c11 = 3;
            if (g.this.f40076f2 != 3 || eVar7.q0()) {
                eVar = eVar7;
            } else {
                for (int i24 = 0; i24 < i12; i24++) {
                    int i25 = z10 ? (i12 - 1) - i24 : i24;
                    if (this.f40099n + i25 >= g.this.f40085o2) {
                        break;
                    }
                    eVar = g.this.f40084n2[this.f40099n + i25];
                    if (eVar.q0()) {
                        break;
                    }
                }
                eVar = eVar7;
            }
            int i26 = 0;
            while (i26 < i12) {
                int i27 = z10 ? (i12 - 1) - i26 : i26;
                if (this.f40099n + i27 >= g.this.f40085o2) {
                    return;
                }
                e eVar8 = g.this.f40084n2[this.f40099n + i27];
                if (eVar8 == null) {
                    eVar8 = eVar4;
                    c10 = c11;
                } else {
                    if (i26 == 0) {
                        i11 = 1;
                        eVar8.l(eVar8.Q, this.f40089d, this.f40093h);
                    } else {
                        i11 = 1;
                    }
                    if (i27 == 0) {
                        int i28 = g.this.Q1;
                        float f13 = g.this.W1;
                        if (z10) {
                            f13 = 1.0f - f13;
                        }
                        if (this.f40099n != 0 || g.this.S1 == -1) {
                            if (z11 && g.this.U1 != -1) {
                                i28 = g.this.U1;
                                if (z10) {
                                    f11 = g.this.f40071a2;
                                    f10 = 1.0f - f11;
                                    f13 = f10;
                                } else {
                                    f10 = g.this.f40071a2;
                                    f13 = f10;
                                }
                            }
                            eVar8.C1(i28);
                            eVar8.B1(f13);
                        } else {
                            i28 = g.this.S1;
                            if (z10) {
                                f11 = g.this.Y1;
                                f10 = 1.0f - f11;
                                f13 = f10;
                                eVar8.C1(i28);
                                eVar8.B1(f13);
                            } else {
                                f10 = g.this.Y1;
                                f13 = f10;
                                eVar8.C1(i28);
                                eVar8.B1(f13);
                            }
                        }
                    }
                    if (i26 == i12 - 1) {
                        eVar8.l(eVar8.S, this.f40091f, this.f40095j);
                    }
                    if (eVar4 != null) {
                        eVar8.Q.a(eVar4.S, g.this.f40073c2);
                        if (i26 == i14) {
                            eVar8.Q.B(this.f40093h);
                        }
                        eVar4.S.a(eVar8.Q, 0);
                        if (i26 == i15 + 1) {
                            eVar4.S.B(this.f40095j);
                        }
                    }
                    if (eVar8 != eVar7) {
                        c10 = 3;
                        if (g.this.f40076f2 == 3 && eVar.q0() && eVar8 != eVar && eVar8.q0()) {
                            eVar8.U.a(eVar.U, 0);
                        } else {
                            int i29 = g.this.f40076f2;
                            if (i29 == 0) {
                                eVar8.R.a(eVar7.R, 0);
                            } else if (i29 == i11) {
                                eVar8.T.a(eVar7.T, 0);
                            } else if (z12) {
                                eVar8.R.a(this.f40090e, this.f40094i);
                                eVar8.T.a(this.f40092g, this.f40096k);
                            } else {
                                eVar8.R.a(eVar7.R, 0);
                                eVar8.T.a(eVar7.T, 0);
                            }
                        }
                    } else {
                        c10 = 3;
                    }
                }
                i26++;
                c11 = c10;
                eVar4 = eVar8;
            }
        }

        public int e() {
            return this.f40086a == 1 ? this.f40098m - g.this.f40074d2 : this.f40098m;
        }

        public int f() {
            return this.f40086a == 0 ? this.f40097l - g.this.f40073c2 : this.f40097l;
        }

        public void g(int i10) {
            int i11 = this.f40101p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f40100o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12 && this.f40099n + i14 < g.this.f40085o2; i14++) {
                e eVar = g.this.f40084n2[this.f40099n + i14];
                if (this.f40086a == 0) {
                    if (eVar != null && eVar.H() == e.b.MATCH_CONSTRAINT && eVar.f40039w == 0) {
                        g.this.x2(eVar, e.b.FIXED, i13, eVar.j0(), eVar.D());
                    }
                } else if (eVar != null && eVar.j0() == e.b.MATCH_CONSTRAINT && eVar.f40041x == 0) {
                    int i15 = i13;
                    g.this.x2(eVar, eVar.H(), eVar.m0(), e.b.FIXED, i15);
                    i13 = i15;
                }
            }
            h();
        }

        public void i(int i10) {
            this.f40099n = i10;
        }

        public void j(int i10, d dVar, d dVar2, d dVar3, d dVar4, int i11, int i12, int i13, int i14, int i15) {
            this.f40086a = i10;
            this.f40089d = dVar;
            this.f40090e = dVar2;
            this.f40091f = dVar3;
            this.f40092g = dVar4;
            this.f40093h = i11;
            this.f40094i = i12;
            this.f40095j = i13;
            this.f40096k = i14;
            this.f40102q = i15;
        }
    }

    private void d3(boolean z10) {
        e eVar;
        float f10;
        int i10;
        if (this.f40083m2 == null || this.f40082l2 == null || this.f40081k2 == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f40085o2; i11++) {
            this.f40084n2[i11].U0();
        }
        int[] iArr = this.f40083m2;
        int i12 = iArr[0];
        int i13 = iArr[1];
        float f11 = this.W1;
        e eVar2 = null;
        int i14 = 0;
        while (i14 < i12) {
            if (z10) {
                i10 = (i12 - i14) - 1;
                f10 = 1.0f - this.W1;
            } else {
                f10 = f11;
                i10 = i14;
            }
            e eVar3 = this.f40082l2[i10];
            if (eVar3 != null && eVar3.l0() != 8) {
                if (i14 == 0) {
                    eVar3.l(eVar3.Q, this.Q, t2());
                    eVar3.C1(this.Q1);
                    eVar3.B1(f10);
                }
                if (i14 == i12 - 1) {
                    eVar3.l(eVar3.S, this.S, u2());
                }
                if (i14 > 0 && eVar2 != null) {
                    eVar3.l(eVar3.Q, eVar2.S, this.f40073c2);
                    eVar2.l(eVar2.S, eVar3.Q, 0);
                }
                eVar2 = eVar3;
            }
            i14++;
            f11 = f10;
        }
        for (int i15 = 0; i15 < i13; i15++) {
            e eVar4 = this.f40081k2[i15];
            if (eVar4 != null && eVar4.l0() != 8) {
                if (i15 == 0) {
                    eVar4.l(eVar4.R, this.R, v2());
                    eVar4.X1(this.R1);
                    eVar4.W1(this.X1);
                }
                if (i15 == i13 - 1) {
                    eVar4.l(eVar4.T, this.T, s2());
                }
                if (i15 > 0 && eVar2 != null) {
                    eVar4.l(eVar4.R, eVar2.T, this.f40074d2);
                    eVar2.l(eVar2.T, eVar4.R, 0);
                }
                eVar2 = eVar4;
            }
        }
        for (int i16 = 0; i16 < i12; i16++) {
            for (int i17 = 0; i17 < i13; i17++) {
                int i18 = (i17 * i12) + i16;
                if (this.f40079i2 == 1) {
                    i18 = (i16 * i13) + i17;
                }
                e[] eVarArr = this.f40084n2;
                if (i18 < eVarArr.length && (eVar = eVarArr[i18]) != null && eVar.l0() != 8) {
                    e eVar5 = this.f40082l2[i16];
                    e eVar6 = this.f40081k2[i17];
                    if (eVar != eVar5) {
                        eVar.l(eVar.Q, eVar5.Q, 0);
                        eVar.l(eVar.S, eVar5.S, 0);
                    }
                    if (eVar != eVar6) {
                        eVar.l(eVar.R, eVar6.R, 0);
                        eVar.l(eVar.T, eVar6.T, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int f3(e eVar, int i10) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.j0() == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f40041x;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.E * i10);
                if (i12 != eVar.D()) {
                    eVar.O1(true);
                    x2(eVar, eVar.H(), eVar.m0(), e.b.FIXED, i12);
                }
                return i12;
            }
            eVar2 = eVar;
            if (i11 == 1) {
                return eVar2.D();
            }
            if (i11 == 3) {
                return (int) ((eVar2.m0() * eVar2.f40006f0) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int g3(e eVar, int i10) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.H() == e.b.MATCH_CONSTRAINT) {
            int i11 = eVar.f40039w;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (eVar.B * i10);
                if (i12 != eVar.m0()) {
                    eVar.O1(true);
                    x2(eVar, e.b.FIXED, i12, eVar.j0(), eVar.D());
                }
                return i12;
            }
            eVar2 = eVar;
            if (i11 == 1) {
                return eVar2.m0();
            }
            if (i11 == 3) {
                return (int) ((eVar2.D() * eVar2.f40006f0) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.m0();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void h3(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        int iCeil;
        int iCeil2;
        e eVar;
        if (i11 == 0) {
            int i13 = this.f40078h2;
            if (i13 <= 0) {
                i13 = 0;
                int iG3 = 0;
                for (int i14 = 0; i14 < i10; i14++) {
                    if (i14 > 0) {
                        iG3 += this.f40073c2;
                    }
                    e eVar2 = eVarArr[i14];
                    if (eVar2 != null) {
                        iG3 += g3(eVar2, i12);
                        if (iG3 > i12) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                }
            }
            iCeil2 = i13;
            iCeil = 0;
        } else {
            iCeil = this.f40078h2;
            if (iCeil <= 0) {
                iCeil = 0;
                int iF3 = 0;
                for (int i15 = 0; i15 < i10; i15++) {
                    if (i15 > 0) {
                        iF3 += this.f40074d2;
                    }
                    e eVar3 = eVarArr[i15];
                    if (eVar3 != null) {
                        iF3 += f3(eVar3, i12);
                        if (iF3 > i12) {
                            break;
                        } else {
                            iCeil++;
                        }
                    }
                }
            }
            iCeil2 = 0;
        }
        if (this.f40083m2 == null) {
            this.f40083m2 = new int[2];
        }
        boolean z10 = (iCeil == 0 && i11 == 1) || (iCeil2 == 0 && i11 == 0);
        while (!z10) {
            if (i11 == 0) {
                iCeil = (int) Math.ceil(i10 / iCeil2);
            } else {
                iCeil2 = (int) Math.ceil(i10 / iCeil);
            }
            e[] eVarArr2 = this.f40082l2;
            if (eVarArr2 == null || eVarArr2.length < iCeil2) {
                this.f40082l2 = new e[iCeil2];
            } else {
                Arrays.fill(eVarArr2, (Object) null);
            }
            e[] eVarArr3 = this.f40081k2;
            if (eVarArr3 == null || eVarArr3.length < iCeil) {
                this.f40081k2 = new e[iCeil];
            } else {
                Arrays.fill(eVarArr3, (Object) null);
            }
            for (int i16 = 0; i16 < iCeil2; i16++) {
                for (int i17 = 0; i17 < iCeil; i17++) {
                    int i18 = (i17 * iCeil2) + i16;
                    if (i11 == 1) {
                        i18 = (i16 * iCeil) + i17;
                    }
                    if (i18 < eVarArr.length && (eVar = eVarArr[i18]) != null) {
                        int iG32 = g3(eVar, i12);
                        e eVar4 = this.f40082l2[i16];
                        if (eVar4 == null || eVar4.m0() < iG32) {
                            this.f40082l2[i16] = eVar;
                        }
                        int iF32 = f3(eVar, i12);
                        e eVar5 = this.f40081k2[i17];
                        if (eVar5 == null || eVar5.D() < iF32) {
                            this.f40081k2[i17] = eVar;
                        }
                    }
                }
            }
            int iG33 = 0;
            for (int i19 = 0; i19 < iCeil2; i19++) {
                e eVar6 = this.f40082l2[i19];
                if (eVar6 != null) {
                    if (i19 > 0) {
                        iG33 += this.f40073c2;
                    }
                    iG33 += g3(eVar6, i12);
                }
            }
            int iF33 = 0;
            for (int i20 = 0; i20 < iCeil; i20++) {
                e eVar7 = this.f40081k2[i20];
                if (eVar7 != null) {
                    if (i20 > 0) {
                        iF33 += this.f40074d2;
                    }
                    iF33 += f3(eVar7, i12);
                }
            }
            iArr[0] = iG33;
            iArr[1] = iF33;
            if (i11 != 0) {
                if (iF33 > i12 && iCeil > 1) {
                    iCeil--;
                }
            } else if (iG33 > i12 && iCeil2 > 1) {
                iCeil2--;
            }
            while (!z10) {
            }
        }
        int[] iArr2 = this.f40083m2;
        iArr2[0] = iCeil2;
        iArr2[1] = iCeil;
    }

    private void i3(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        g gVar;
        int i14;
        d dVar;
        int i15;
        g gVar2 = this;
        if (i10 == 0) {
            return;
        }
        gVar2.f40080j2.clear();
        int i16 = i12;
        a aVar = gVar2.new a(i11, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i16);
        gVar2.f40080j2.add(aVar);
        if (i11 == 0) {
            i13 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i18 < i10) {
                e eVar = eVarArr[i18];
                int iG3 = gVar2.g3(eVar, i16);
                if (eVar.H() == e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i19 = i13;
                boolean z10 = (i17 == i16 || (gVar2.f40073c2 + i17) + iG3 > i16) && aVar.f40087b != null;
                if (!z10 && i18 > 0 && (i15 = gVar2.f40078h2) > 0 && i18 % i15 == 0) {
                    z10 = true;
                }
                if (z10) {
                    aVar = gVar2.new a(i11, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i16);
                    aVar.i(i18);
                    gVar2.f40080j2.add(aVar);
                } else {
                    if (i18 > 0) {
                        i17 = gVar2.f40073c2 + iG3 + i17;
                    }
                    aVar.b(eVar);
                    i18++;
                    i13 = i19;
                }
                i17 = iG3;
                aVar.b(eVar);
                i18++;
                i13 = i19;
            }
        } else {
            i13 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i21 < i10) {
                e eVar2 = eVarArr[i21];
                int iF3 = gVar2.f3(eVar2, i16);
                if (eVar2.j0() == e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i22 = i13;
                boolean z11 = (i20 == i16 || (gVar2.f40074d2 + i20) + iF3 > i16) && aVar.f40087b != null;
                if (!z11 && i21 > 0 && (i14 = gVar2.f40078h2) > 0 && i21 % i14 == 0) {
                    z11 = true;
                }
                if (z11) {
                    aVar = gVar2.new a(i11, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i16);
                    gVar = gVar2;
                    aVar.i(i21);
                    gVar.f40080j2.add(aVar);
                } else {
                    gVar = gVar2;
                    if (i21 > 0) {
                        i20 = gVar.f40074d2 + iF3 + i20;
                    }
                    aVar.b(eVar2);
                    i21++;
                    i16 = i12;
                    i13 = i22;
                    gVar2 = gVar;
                }
                i20 = iF3;
                aVar.b(eVar2);
                i21++;
                i16 = i12;
                i13 = i22;
                gVar2 = gVar;
            }
        }
        g gVar3 = gVar2;
        int size = gVar3.f40080j2.size();
        d dVar2 = gVar3.Q;
        d dVar3 = gVar3.R;
        d dVar4 = gVar3.S;
        d dVar5 = gVar3.T;
        int iT2 = gVar3.t2();
        int iV2 = gVar3.v2();
        int iU2 = gVar3.u2();
        int iS2 = gVar3.s2();
        e.b bVarH = gVar3.H();
        e.b bVar = e.b.WRAP_CONTENT;
        boolean z12 = bVarH == bVar || gVar3.j0() == bVar;
        if (i13 > 0 && z12) {
            for (int i23 = 0; i23 < size; i23++) {
                a aVar2 = gVar3.f40080j2.get(i23);
                if (i11 == 0) {
                    aVar2.g(i12 - aVar2.f());
                } else {
                    aVar2.g(i12 - aVar2.e());
                }
            }
        }
        d dVar6 = dVar2;
        int iS22 = iS2;
        int i24 = 0;
        int iU22 = iU2;
        int i25 = iV2;
        int i26 = iT2;
        d dVar7 = dVar5;
        d dVar8 = dVar4;
        d dVar9 = dVar3;
        int i27 = 0;
        for (int i28 = 0; i28 < size; i28++) {
            a aVar3 = gVar3.f40080j2.get(i28);
            if (i11 == 0) {
                if (i28 < size - 1) {
                    dVar7 = gVar3.f40080j2.get(i28 + 1).f40087b.R;
                    iS22 = 0;
                } else {
                    dVar7 = gVar3.T;
                    iS22 = gVar3.s2();
                }
                d dVar10 = aVar3.f40087b.T;
                int i29 = i27;
                aVar3.j(i11, dVar6, dVar9, dVar8, dVar7, i26, i25, iU22, iS22, i12);
                int iMax = Math.max(i24, aVar3.f());
                int iE = aVar3.e() + i29;
                if (i28 > 0) {
                    iE += gVar3.f40074d2;
                }
                i27 = iE;
                i24 = iMax;
                dVar9 = dVar10;
                i25 = 0;
            } else {
                int i30 = i24;
                int i31 = i27;
                if (i28 < size - 1) {
                    dVar = gVar3.f40080j2.get(i28 + 1).f40087b.Q;
                    iU22 = 0;
                } else {
                    dVar = gVar3.S;
                    iU22 = gVar3.u2();
                }
                dVar8 = dVar;
                d dVar11 = aVar3.f40087b.S;
                aVar3.j(i11, dVar6, dVar9, dVar8, dVar7, i26, i25, iU22, iS22, i12);
                int iF = aVar3.f() + i30;
                int iMax2 = Math.max(i31, aVar3.e());
                if (i28 > 0) {
                    iF += gVar3.f40073c2;
                }
                int i32 = iF;
                i27 = iMax2;
                i24 = i32;
                i26 = 0;
                dVar6 = dVar11;
            }
        }
        iArr[0] = i24;
        iArr[1] = i27;
    }

    private void j3(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        g gVar;
        int i14;
        boolean z10;
        d dVar;
        int i15;
        g gVar2 = this;
        if (i10 == 0) {
            return;
        }
        gVar2.f40080j2.clear();
        int i16 = i12;
        a aVar = gVar2.new a(i11, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i16);
        gVar2.f40080j2.add(aVar);
        boolean z11 = true;
        if (i11 == 0) {
            int i17 = 0;
            i13 = 0;
            int i18 = 0;
            int i19 = 0;
            while (i19 < i10) {
                i17++;
                e eVar = eVarArr[i19];
                int iG3 = gVar2.g3(eVar, i16);
                if (eVar.H() == e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i20 = i13;
                boolean z12 = (i18 == i16 || (gVar2.f40073c2 + i18) + iG3 > i16) && aVar.f40087b != null;
                if (!z12 && i19 > 0 && (i15 = gVar2.f40078h2) > 0 && i17 > i15) {
                    z12 = true;
                }
                if (z12) {
                    aVar = gVar2.new a(i11, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i16);
                    aVar.i(i19);
                    gVar2.f40080j2.add(aVar);
                    i17 = 1;
                } else {
                    if (i19 > 0) {
                        i18 = gVar2.f40073c2 + iG3 + i18;
                    }
                    aVar.b(eVar);
                    i19++;
                    i13 = i20;
                }
                i18 = iG3;
                aVar.b(eVar);
                i19++;
                i13 = i20;
            }
        } else {
            int i21 = 0;
            i13 = 0;
            int i22 = 0;
            int i23 = 0;
            while (i23 < i10) {
                i21++;
                e eVar2 = eVarArr[i23];
                int iF3 = gVar2.f3(eVar2, i16);
                if (eVar2.j0() == e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i24 = i13;
                boolean z13 = (i22 == i16 || (gVar2.f40074d2 + i22) + iF3 > i16) && aVar.f40087b != null;
                if (!z13 && i23 > 0 && (i14 = gVar2.f40078h2) > 0 && i21 > i14) {
                    z13 = true;
                }
                if (z13) {
                    aVar = gVar2.new a(i11, gVar2.Q, gVar2.R, gVar2.S, gVar2.T, i16);
                    gVar = gVar2;
                    aVar.i(i23);
                    gVar.f40080j2.add(aVar);
                    i21 = 1;
                } else {
                    gVar = gVar2;
                    if (i23 > 0) {
                        i22 = gVar.f40074d2 + iF3 + i22;
                    }
                    aVar.b(eVar2);
                    i23++;
                    i16 = i12;
                    i13 = i24;
                    gVar2 = gVar;
                }
                i22 = iF3;
                aVar.b(eVar2);
                i23++;
                i16 = i12;
                i13 = i24;
                gVar2 = gVar;
            }
        }
        g gVar3 = gVar2;
        int size = gVar3.f40080j2.size();
        d dVar2 = gVar3.Q;
        d dVar3 = gVar3.R;
        d dVar4 = gVar3.S;
        d dVar5 = gVar3.T;
        int iT2 = gVar3.t2();
        int iV2 = gVar3.v2();
        int iU2 = gVar3.u2();
        int iS2 = gVar3.s2();
        e.b bVarH = gVar3.H();
        e.b bVar = e.b.WRAP_CONTENT;
        boolean z14 = bVarH == bVar || gVar3.j0() == bVar;
        if (i13 > 0 && z14) {
            for (int i25 = 0; i25 < size; i25++) {
                a aVar2 = gVar3.f40080j2.get(i25);
                if (i11 == 0) {
                    aVar2.g(i12 - aVar2.f());
                } else {
                    aVar2.g(i12 - aVar2.e());
                }
            }
        }
        d dVar6 = dVar3;
        int iS22 = iS2;
        int i26 = 0;
        int i27 = 0;
        int iU22 = iU2;
        int i28 = iV2;
        int i29 = iT2;
        d dVar7 = dVar5;
        d dVar8 = dVar4;
        d dVar9 = dVar2;
        int i30 = 0;
        while (i27 < size) {
            a aVar3 = gVar3.f40080j2.get(i27);
            if (i11 == 0) {
                if (i27 < size - 1) {
                    dVar7 = gVar3.f40080j2.get(i27 + 1).f40087b.R;
                    iS22 = 0;
                } else {
                    dVar7 = gVar3.T;
                    iS22 = gVar3.s2();
                }
                z10 = z11;
                d dVar10 = aVar3.f40087b.T;
                int i31 = i26;
                aVar3.j(i11, dVar9, dVar6, dVar8, dVar7, i29, i28, iU22, iS22, i12);
                int iMax = Math.max(i30, aVar3.f());
                int iE = aVar3.e() + i31;
                if (i27 > 0) {
                    iE += gVar3.f40074d2;
                }
                i26 = iE;
                i30 = iMax;
                dVar6 = dVar10;
                i28 = 0;
            } else {
                int i32 = i30;
                z10 = z11;
                int i33 = i26;
                if (i27 < size - 1) {
                    dVar = gVar3.f40080j2.get(i27 + 1).f40087b.Q;
                    iU22 = 0;
                } else {
                    dVar = gVar3.S;
                    iU22 = gVar3.u2();
                }
                dVar8 = dVar;
                d dVar11 = aVar3.f40087b.S;
                aVar3.j(i11, dVar9, dVar6, dVar8, dVar7, i29, i28, iU22, iS22, i12);
                int iF = aVar3.f() + i32;
                int iMax2 = Math.max(i33, aVar3.e());
                if (i27 > 0) {
                    iF += gVar3.f40073c2;
                }
                int i34 = iF;
                i26 = iMax2;
                i30 = i34;
                i29 = 0;
                dVar9 = dVar11;
            }
            i27++;
            z11 = z10;
        }
        iArr[0] = i30;
        iArr[z11 ? 1 : 0] = i26;
    }

    private void k3(e[] eVarArr, int i10, int i11, int i12, int[] iArr) {
        a aVar;
        if (i10 == 0) {
            return;
        }
        if (this.f40080j2.size() == 0) {
            aVar = new a(i11, this.Q, this.R, this.S, this.T, i12);
            this.f40080j2.add(aVar);
        } else {
            a aVar2 = this.f40080j2.get(0);
            aVar2.c();
            aVar2.j(i11, this.Q, this.R, this.S, this.T, t2(), v2(), u2(), s2(), i12);
            aVar = aVar2;
        }
        for (int i13 = 0; i13 < i10; i13++) {
            aVar.b(eVarArr[i13]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    public void A3(float f10) {
        this.X1 = f10;
    }

    public void B3(int i10) {
        this.f40074d2 = i10;
    }

    public void C3(int i10) {
        this.R1 = i10;
    }

    public void D3(int i10) {
        this.f40077g2 = i10;
    }

    public float e3() {
        return this.f40078h2;
    }

    @Override // androidx.constraintlayout.core.widgets.e
    public void g(androidx.constraintlayout.core.e eVar, boolean z10) {
        super.g(eVar, z10);
        boolean z11 = U() != null && ((f) U()).P2();
        int i10 = this.f40077g2;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = this.f40080j2.size();
                int i11 = 0;
                while (i11 < size) {
                    this.f40080j2.get(i11).d(z11, i11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2) {
                d3(z11);
            } else if (i10 == 3) {
                int size2 = this.f40080j2.size();
                int i12 = 0;
                while (i12 < size2) {
                    this.f40080j2.get(i12).d(z11, i12, i12 == size2 + (-1));
                    i12++;
                }
            }
        } else if (this.f40080j2.size() > 0) {
            this.f40080j2.get(0).d(z11, 0, true);
        }
        A2(false);
    }

    public void l3(float f10) {
        this.Y1 = f10;
    }

    public void m3(int i10) {
        this.S1 = i10;
    }

    @Override // androidx.constraintlayout.core.widgets.j, androidx.constraintlayout.core.widgets.e
    public void n(e eVar, HashMap<e, e> map) {
        super.n(eVar, map);
        g gVar = (g) eVar;
        this.Q1 = gVar.Q1;
        this.R1 = gVar.R1;
        this.S1 = gVar.S1;
        this.T1 = gVar.T1;
        this.U1 = gVar.U1;
        this.V1 = gVar.V1;
        this.W1 = gVar.W1;
        this.X1 = gVar.X1;
        this.Y1 = gVar.Y1;
        this.Z1 = gVar.Z1;
        this.f40071a2 = gVar.f40071a2;
        this.f40072b2 = gVar.f40072b2;
        this.f40073c2 = gVar.f40073c2;
        this.f40074d2 = gVar.f40074d2;
        this.f40075e2 = gVar.f40075e2;
        this.f40076f2 = gVar.f40076f2;
        this.f40077g2 = gVar.f40077g2;
        this.f40078h2 = gVar.f40078h2;
        this.f40079i2 = gVar.f40079i2;
    }

    public void n3(float f10) {
        this.Z1 = f10;
    }

    public void o3(int i10) {
        this.T1 = i10;
    }

    public void p3(int i10) {
        this.f40075e2 = i10;
    }

    public void q3(float f10) {
        this.W1 = f10;
    }

    public void r3(int i10) {
        this.f40073c2 = i10;
    }

    public void s3(int i10) {
        this.Q1 = i10;
    }

    public void t3(float f10) {
        this.f40071a2 = f10;
    }

    public void u3(int i10) {
        this.U1 = i10;
    }

    public void v3(float f10) {
        this.f40072b2 = f10;
    }

    @Override // androidx.constraintlayout.core.widgets.n
    public void w2(int i10, int i11, int i12, int i13) {
        int i14;
        e[] eVarArr;
        if (this.C1 > 0 && !y2()) {
            B2(0, 0);
            A2(false);
            return;
        }
        int iT2 = t2();
        int iU2 = u2();
        int iV2 = v2();
        int iS2 = s2();
        int[] iArr = new int[2];
        int i15 = (i11 - iT2) - iU2;
        int i16 = this.f40079i2;
        if (i16 == 1) {
            i15 = (i13 - iV2) - iS2;
        }
        int i17 = i15;
        if (i16 == 0) {
            if (this.Q1 == -1) {
                this.Q1 = 0;
            }
            if (this.R1 == -1) {
                this.R1 = 0;
            }
        } else {
            if (this.Q1 == -1) {
                this.Q1 = 0;
            }
            if (this.R1 == -1) {
                this.R1 = 0;
            }
        }
        e[] eVarArr2 = this.B1;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            i14 = this.C1;
            if (i18 >= i14) {
                break;
            }
            if (this.B1[i18].l0() == 8) {
                i19++;
            }
            i18++;
        }
        if (i19 > 0) {
            e[] eVarArr3 = new e[i14 - i19];
            int i20 = 0;
            i14 = 0;
            while (i20 < this.C1) {
                e eVar = this.B1[i20];
                e[] eVarArr4 = eVarArr3;
                if (eVar.l0() != 8) {
                    eVarArr4[i14] = eVar;
                    i14++;
                }
                i20++;
                eVarArr3 = eVarArr4;
            }
            eVarArr = eVarArr3;
        } else {
            eVarArr = eVarArr2;
        }
        int i21 = i14;
        this.f40084n2 = eVarArr;
        this.f40085o2 = i21;
        int i22 = this.f40077g2;
        if (i22 == 0) {
            k3(eVarArr, i21, this.f40079i2, i17, iArr);
        } else if (i22 == 1) {
            i3(eVarArr, i21, this.f40079i2, i17, iArr);
        } else if (i22 == 2) {
            h3(eVarArr, i21, this.f40079i2, i17, iArr);
        } else if (i22 == 3) {
            j3(eVarArr, i21, this.f40079i2, i17, iArr);
        }
        int iMin = iArr[0] + iT2 + iU2;
        int iMin2 = iArr[1] + iV2 + iS2;
        if (i10 == 1073741824) {
            iMin = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i11);
        } else if (i10 != 0) {
            iMin = 0;
        }
        if (i12 == 1073741824) {
            iMin2 = i13;
        } else if (i12 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i13);
        } else if (i12 != 0) {
            iMin2 = 0;
        }
        B2(iMin, iMin2);
        d2(iMin);
        z1(iMin2);
        A2(this.C1 > 0);
    }

    public void w3(int i10) {
        this.V1 = i10;
    }

    public void x3(int i10) {
        this.f40078h2 = i10;
    }

    public void y3(int i10) {
        this.f40079i2 = i10;
    }

    public void z3(int i10) {
        this.f40076f2 = i10;
    }
}
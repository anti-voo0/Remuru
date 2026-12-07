package org.objectweb.asm;

import org.objectweb.asm.c;

/* JADX INFO: compiled from: MethodWriter.java */
/* JADX INFO: loaded from: classes7.dex */
final class t extends s {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    static final int f117585d0 = 0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    static final int f117586e0 = 1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    static final int f117587f0 = 2;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    static final int f117588g0 = 3;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    static final int f117589h0 = 4;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final int f117590i0 = 0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final int[] f117591j0 = {0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 1, 1, 1, 2, 2, 1, 1, 1, 0, 0, 1, 2, 1, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, 0, -1, -1, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -3, -4, -3, -4, -3, -3, -3, -3, -1, -2, 1, 1, 1, 2, 2, 2, 0, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -2, -1, -2, -1, -2, 0, 1, 0, 1, -1, -1, 0, 0, 1, 1, -1, 0, -1, 0, 0, 0, -3, -1, -1, -3, -3, -1, -1, -1, -1, -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, 0, 1, 0, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, -1, -1, 0, 0};
    private final int[] A;
    private final int B;
    private b C;
    private b D;
    private int E;
    private b[] F;
    private int G;
    private b[] H;
    private b I;
    private b J;
    private d K;
    private int L;
    private d M;
    private c N;
    private final int O;
    private r P;
    private r Q;
    private r R;
    private int S;
    private int T;
    private int U;
    private int V;
    private int[] W;
    private int[] X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f117592a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f117593b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f117594c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a0 f117595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f117596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f117597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f117598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f117599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f117600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f117601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f117602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d f117603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private q f117604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private q f117605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f117606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f117607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f117608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private d f117609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f117610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private d f117611t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f117612u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private d f117613v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private b f117614w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b f117615x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private c f117616y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f117617z;

    t(a0 a0Var, int i10, String str, String str2, String str3, String[] strArr, int i11) {
        super(w.f117662f, null);
        this.f117603l = new d();
        this.f117595d = a0Var;
        this.f117596e = "<init>".equals(str) ? 262144 | i10 : i10;
        this.f117597f = a0Var.D(str);
        this.f117598g = str;
        this.f117599h = a0Var.D(str2);
        this.f117600i = str2;
        this.B = str3 == null ? 0 : a0Var.D(str3);
        if (strArr == null || strArr.length <= 0) {
            this.f117617z = 0;
            this.A = null;
        } else {
            int length = strArr.length;
            this.f117617z = length;
            this.A = new int[length];
            for (int i12 = 0; i12 < this.f117617z; i12++) {
                this.A[i12] = a0Var.e(strArr[i12]).f117797a;
            }
        }
        this.O = i11;
        if (i11 != 0) {
            int iG = b0.g(str2) >> 2;
            iG = (i10 & 8) != 0 ? iG - 1 : iG;
            this.f117602k = iG;
            this.U = iG;
            r rVar = new r();
            this.P = rVar;
            o(rVar);
        }
    }

    private void G(int i10, r rVar) {
        r rVar2 = this.R;
        rVar2.f117571m = new l(i10, rVar, rVar2.f117571m);
    }

    private void J() {
        q qVar = this.f117604m;
        while (true) {
            if (qVar == null) {
                break;
            }
            String str = qVar.f117545e;
            int iG = o.g(this.f117595d, str != null ? str : "java/lang/Throwable");
            r rVarE = qVar.f117543c.e();
            rVarE.f117560b = (short) (rVarE.f117560b | 2);
            r rVarE2 = qVar.f117542b.e();
            for (r rVarE3 = qVar.f117541a.e(); rVarE3 != rVarE2; rVarE3 = rVarE3.f117570l) {
                rVarE3.f117571m = new l(iG, rVarE, rVarE3.f117571m);
            }
            qVar = qVar.f117546f;
        }
        o oVar = this.P.f117569k;
        oVar.u(this.f117595d, this.f117596e, this.f117600i, this.f117602k);
        oVar.a(this);
        r rVar = this.P;
        rVar.f117572n = r.B;
        int iMax = 0;
        while (rVar != r.B) {
            r rVar2 = rVar.f117572n;
            rVar.f117572n = null;
            rVar.f117560b = (short) (rVar.f117560b | 8);
            int iJ = rVar.f117569k.j() + rVar.f117567i;
            if (iJ > iMax) {
                iMax = iJ;
            }
            for (l lVar = rVar.f117571m; lVar != null; lVar = lVar.f117489c) {
                r rVarE4 = lVar.f117488b.e();
                if (rVar.f117569k.m(this.f117595d, rVarE4.f117569k, lVar.f117487a) && rVarE4.f117572n == null) {
                    rVarE4.f117572n = rVar2;
                    rVar2 = rVarE4;
                }
            }
            rVar = rVar2;
        }
        for (r rVar3 = this.P; rVar3 != null; rVar3 = rVar3.f117570l) {
            if ((rVar3.f117560b & 10) == 10) {
                rVar3.f117569k.a(this);
            }
            if ((rVar3.f117560b & 8) == 0) {
                r rVar4 = rVar3.f117570l;
                int i10 = rVar3.f117563e;
                int i11 = (rVar4 == null ? this.f117603l.f117345b : rVar4.f117563e) - 1;
                if (i11 >= i10) {
                    for (int i12 = i10; i12 < i11; i12++) {
                        this.f117603l.f117344a[i12] = 0;
                    }
                    this.f117603l.f117344a[i11] = -65;
                    W(i10, 0, 1);
                    this.X[3] = this.f117595d.I("java/lang/Throwable") | 8388608;
                    V();
                    this.f117604m = q.d(this.f117604m, rVar3, rVar4);
                    iMax = Math.max(iMax, 1);
                }
            }
        }
        this.f117601j = iMax;
    }

    private void K() {
        for (q qVar = this.f117604m; qVar != null; qVar = qVar.f117546f) {
            r rVar = qVar.f117543c;
            r rVar2 = qVar.f117542b;
            for (r rVar3 = qVar.f117541a; rVar3 != rVar2; rVar3 = rVar3.f117570l) {
                if ((rVar3.f117560b & 16) == 0) {
                    rVar3.f117571m = new l(Integer.MAX_VALUE, rVar, rVar3.f117571m);
                } else {
                    l lVar = rVar3.f117571m.f117489c;
                    lVar.f117489c = new l(Integer.MAX_VALUE, rVar, lVar.f117489c);
                }
            }
        }
        if (this.Y) {
            this.P.g((short) 1);
            short s10 = 1;
            for (short s11 = 1; s11 <= s10; s11 = (short) (s11 + 1)) {
                for (r rVar4 = this.P; rVar4 != null; rVar4 = rVar4.f117570l) {
                    if ((rVar4.f117560b & 16) != 0 && rVar4.f117568j == s11) {
                        r rVar5 = rVar4.f117571m.f117489c.f117488b;
                        if (rVar5.f117568j == 0) {
                            s10 = (short) (s10 + 1);
                            rVar5.g(s10);
                        }
                    }
                }
            }
            for (r rVar6 = this.P; rVar6 != null; rVar6 = rVar6.f117570l) {
                if ((rVar6.f117560b & 16) != 0) {
                    rVar6.f117571m.f117489c.f117488b.d(rVar6);
                }
            }
        }
        r rVar7 = this.P;
        rVar7.f117572n = r.B;
        int i10 = this.f117601j;
        while (rVar7 != r.B) {
            r rVar8 = rVar7.f117572n;
            short s12 = rVar7.f117565g;
            int i11 = rVar7.f117567i + s12;
            if (i11 > i10) {
                i10 = i11;
            }
            l lVar2 = rVar7.f117571m;
            if ((rVar7.f117560b & 16) != 0) {
                lVar2 = lVar2.f117489c;
            }
            rVar7 = rVar8;
            while (lVar2 != null) {
                r rVar9 = lVar2.f117488b;
                if (rVar9.f117572n == null) {
                    int i12 = lVar2.f117487a;
                    rVar9.f117565g = (short) (i12 == Integer.MAX_VALUE ? 1 : i12 + s12);
                    rVar9.f117572n = rVar7;
                    rVar7 = rVar9;
                }
                lVar2 = lVar2.f117489c;
            }
        }
        this.f117601j = i10;
    }

    private void M() {
        int i10 = this.O;
        if (i10 != 4) {
            if (i10 == 1) {
                this.R.f117567i = (short) this.T;
                this.R = null;
                return;
            }
            return;
        }
        r rVar = new r();
        rVar.f117569k = new o(rVar);
        d dVar = this.f117603l;
        rVar.j(dVar.f117344a, dVar.f117345b);
        this.Q.f117570l = rVar;
        this.Q = rVar;
        this.R = null;
    }

    private void P(int i10, int i11) {
        while (i10 < i11) {
            o.s(this.f117595d, this.X[i10], this.f117613v);
            i10++;
        }
    }

    private void Q() {
        char c10;
        int i10;
        int[] iArr = this.X;
        int i11 = iArr[1];
        int i12 = iArr[2];
        int i13 = 0;
        int i14 = 3;
        if (this.f117595d.R() < 50) {
            this.f117613v.k(this.X[0]).k(i11);
            int i15 = i11 + 3;
            P(3, i15);
            this.f117613v.k(i12);
            P(i15, i12 + i15);
            return;
        }
        int i16 = this.f117612u == 0 ? this.X[0] : (this.X[0] - this.W[0]) - 1;
        int i17 = this.W[1];
        int i18 = i11 - i17;
        if (i12 == 0) {
            switch (i18) {
                case -3:
                case -2:
                case -1:
                    c10 = 248;
                    break;
                case 0:
                    c10 = i16 >= 64 ? (char) 251 : (char) 0;
                    break;
                case 1:
                case 2:
                case 3:
                    c10 = 252;
                    break;
                default:
                    c10 = 255;
                    break;
            }
        } else {
            c10 = (i18 == 0 && i12 == 1) ? i16 < 63 ? '@' : (char) 247 : (char) 255;
        }
        if (c10 != 255) {
            int i19 = 3;
            while (i13 < i17 && i13 < i11) {
                i10 = i14;
                if (this.X[i19] != this.W[i19]) {
                    c10 = 255;
                } else {
                    i19++;
                    i13++;
                    i14 = i10;
                }
            }
            i10 = i14;
        } else {
            i10 = i14;
        }
        if (c10 == 0) {
            this.f117613v.g(i16);
            return;
        }
        if (c10 == '@') {
            this.f117613v.g(i16 + 64);
            P(i11 + 3, i11 + 4);
            return;
        }
        if (c10 == 247) {
            this.f117613v.g(247).k(i16);
            P(i11 + 3, i11 + 4);
            return;
        }
        if (c10 == 248) {
            this.f117613v.g(i18 + 251).k(i16);
            return;
        }
        if (c10 == 251) {
            this.f117613v.g(251).k(i16);
            return;
        }
        if (c10 == 252) {
            int i20 = i10;
            this.f117613v.g(i18 + 251).k(i16);
            P(i17 + i20, i11 + i20);
        } else {
            this.f117613v.g(255).k(i16).k(i11);
            int i21 = i11 + 3;
            P(i10, i21);
            this.f117613v.k(i12);
            P(i21, i12 + i21);
        }
    }

    private void R(Object obj) {
        if (obj instanceof Integer) {
            this.f117613v.g(((Integer) obj).intValue());
        } else if (obj instanceof String) {
            this.f117613v.g(7).k(this.f117595d.e((String) obj).f117797a);
        } else {
            this.f117613v.g(8).k(((r) obj).f117563e);
        }
    }

    private void X(r rVar, r[] rVarArr) {
        r rVar2 = this.R;
        if (rVar2 != null) {
            int i10 = this.O;
            if (i10 == 4) {
                rVar2.f117569k.d(w.f117666f3, 0, null, null);
                G(0, rVar);
                r rVarE = rVar.e();
                rVarE.f117560b = (short) (rVarE.f117560b | 2);
                for (r rVar3 : rVarArr) {
                    G(0, rVar3);
                    r rVarE2 = rVar3.e();
                    rVarE2.f117560b = (short) (rVarE2.f117560b | 2);
                }
            } else if (i10 == 1) {
                int i11 = this.S - 1;
                this.S = i11;
                G(i11, rVar);
                for (r rVar4 : rVarArr) {
                    G(this.S, rVar4);
                }
            }
            M();
        }
    }

    @Override // org.objectweb.asm.s
    public void A(int i10, int i11, r rVar, r... rVarArr) {
        d dVar = this.f117603l;
        this.f117592a0 = dVar.f117345b;
        dVar.g(w.f117661e3).h(null, 0, (4 - (this.f117603l.f117345b % 4)) % 4);
        rVar.i(this.f117603l, this.f117592a0, true);
        this.f117603l.i(i10).i(i11);
        for (r rVar2 : rVarArr) {
            rVar2.i(this.f117603l, this.f117592a0, true);
        }
        X(rVar, rVarArr);
    }

    @Override // org.objectweb.asm.s
    public a B(int i10, c0 c0Var, String str, boolean z10) {
        if (z10) {
            b bVarI = b.i(this.f117595d, i10, c0Var, str, this.f117614w);
            this.f117614w = bVarI;
            return bVarI;
        }
        b bVarI2 = b.i(this.f117595d, i10, c0Var, str, this.f117615x);
        this.f117615x = bVarI2;
        return bVarI2;
    }

    @Override // org.objectweb.asm.s
    public void C(r rVar, r rVar2, r rVar3, String str) {
        q qVar = new q(rVar, rVar2, rVar3, str != null ? this.f117595d.e(str).f117797a : 0, str);
        if (this.f117604m == null) {
            this.f117604m = qVar;
        } else {
            this.f117605n.f117546f = qVar;
        }
        this.f117605n = qVar;
    }

    @Override // org.objectweb.asm.s
    public a D(int i10, c0 c0Var, String str, boolean z10) {
        if (z10) {
            b bVarI = b.i(this.f117595d, i10, c0Var, str, this.I);
            this.I = bVarI;
            return bVarI;
        }
        b bVarI2 = b.i(this.f117595d, i10, c0Var, str, this.J);
        this.J = bVarI2;
        return bVarI2;
    }

    @Override // org.objectweb.asm.s
    public void E(int i10, String str) {
        this.f117592a0 = this.f117603l.f117345b;
        z zVarE = this.f117595d.e(str);
        this.f117603l.e(i10, zVarE.f117797a);
        r rVar = this.R;
        if (rVar != null) {
            int i11 = this.O;
            if (i11 == 4 || i11 == 3) {
                rVar.f117569k.d(i10, this.f117592a0, zVarE, this.f117595d);
            } else if (i10 == 187) {
                int i12 = this.S + 1;
                if (i12 > this.T) {
                    this.T = i12;
                }
                this.S = i12;
            }
        }
    }

    @Override // org.objectweb.asm.s
    public void F(int i10, int i11) {
        d dVar = this.f117603l;
        this.f117592a0 = dVar.f117345b;
        if (i11 < 4 && i10 != 169) {
            dVar.g((i10 < 54 ? ((i10 - 21) << 2) + 26 : ((i10 - 54) << 2) + 59) + i11);
        } else if (i11 >= 256) {
            dVar.g(196).e(i10, i11);
        } else {
            dVar.c(i10, i11);
        }
        r rVar = this.R;
        if (rVar != null) {
            int i12 = this.O;
            if (i12 == 4 || i12 == 3) {
                rVar.f117569k.d(i10, i11, null, null);
            } else if (i10 == 169) {
                rVar.f117560b = (short) (rVar.f117560b | 64);
                rVar.f117566h = (short) this.S;
                M();
            } else {
                int i13 = this.S + f117591j0[i10];
                if (i13 > this.T) {
                    this.T = i13;
                }
                this.S = i13;
            }
        }
        int i14 = this.O;
        if (i14 != 0) {
            int i15 = (i10 == 22 || i10 == 24 || i10 == 55 || i10 == 57) ? i11 + 2 : i11 + 1;
            if (i15 > this.f117602k) {
                this.f117602k = i15;
            }
        }
        if (i10 < 54 || i14 != 4 || this.f117604m == null) {
            return;
        }
        o(new r());
    }

    boolean H(e eVar, boolean z10, boolean z11, int i10, int i11, int i12) {
        if (eVar == this.f117595d.S() && i10 == this.f117599h && i11 == this.B) {
            if (z11 == ((this.f117596e & 131072) != 0)) {
                if (z10 != (this.f117595d.R() < 49 && (this.f117596e & 4096) != 0)) {
                    return false;
                }
                if (i12 == 0) {
                    if (this.f117617z != 0) {
                        return false;
                    }
                } else if (eVar.P(i12) == this.f117617z) {
                    int i13 = i12 + 2;
                    for (int i14 = 0; i14 < this.f117617z; i14++) {
                        if (eVar.P(i13) != this.A[i14]) {
                            return false;
                        }
                        i13 += 2;
                    }
                }
                return true;
            }
        }
        return false;
    }

    final void I(c.a aVar) {
        aVar.b(this.N);
        aVar.b(this.f117616y);
    }

    int L() {
        int iA;
        if (this.f117593b0 != 0) {
            return this.f117594c0 + 6;
        }
        int i10 = this.f117603l.f117345b;
        if (i10 <= 0) {
            iA = 8;
        } else {
            if (i10 > 65535) {
                throw new MethodTooLargeException(this.f117595d.O(), this.f117598g, this.f117600i, this.f117603l.f117345b);
            }
            this.f117595d.D("Code");
            iA = this.f117603l.f117345b + 16 + q.b(this.f117604m) + 8;
            if (this.f117613v != null) {
                this.f117595d.D(this.f117595d.R() >= 50 ? "StackMapTable" : "StackMap");
                iA += this.f117613v.f117345b + 8;
            }
            if (this.f117607p != null) {
                this.f117595d.D("LineNumberTable");
                iA += this.f117607p.f117345b + 8;
            }
            if (this.f117609r != null) {
                this.f117595d.D("LocalVariableTable");
                iA += this.f117609r.f117345b + 8;
            }
            if (this.f117611t != null) {
                this.f117595d.D("LocalVariableTypeTable");
                iA += this.f117611t.f117345b + 8;
            }
            b bVar = this.f117614w;
            if (bVar != null) {
                iA += bVar.f("RuntimeVisibleTypeAnnotations");
            }
            b bVar2 = this.f117615x;
            if (bVar2 != null) {
                iA += bVar2.f("RuntimeInvisibleTypeAnnotations");
            }
            c cVar = this.f117616y;
            if (cVar != null) {
                a0 a0Var = this.f117595d;
                d dVar = this.f117603l;
                iA += cVar.c(a0Var, dVar.f117344a, dVar.f117345b, this.f117601j, this.f117602k);
            }
        }
        if (this.f117617z > 0) {
            this.f117595d.D("Exceptions");
            iA = androidx.compose.runtime.composer.gapbuffer.b.a(this.f117617z, 2, 8, iA);
        }
        int iB = iA + c.b(this.f117595d, this.f117596e, this.B) + b.g(this.C, this.D, this.I, this.J);
        b[] bVarArr = this.F;
        if (bVarArr != null) {
            int length = this.E;
            if (length == 0) {
                length = bVarArr.length;
            }
            iB += b.h("RuntimeVisibleParameterAnnotations", bVarArr, length);
        }
        b[] bVarArr2 = this.H;
        if (bVarArr2 != null) {
            int length2 = this.G;
            if (length2 == 0) {
                length2 = bVarArr2.length;
            }
            iB += b.h("RuntimeInvisibleParameterAnnotations", bVarArr2, length2);
        }
        if (this.K != null) {
            this.f117595d.D("AnnotationDefault");
            iB += this.K.f117345b + 6;
        }
        if (this.M != null) {
            this.f117595d.D("MethodParameters");
            iB += this.M.f117345b + 7;
        }
        c cVar2 = this.N;
        return cVar2 != null ? iB + cVar2.a(this.f117595d) : iB;
    }

    boolean N() {
        return this.Z;
    }

    boolean O() {
        return this.f117612u > 0;
    }

    void S(d dVar) {
        int iD;
        d dVar2 = dVar;
        boolean z10 = this.f117595d.R() < 49;
        dVar2.k((~(z10 ? 4096 : 0)) & this.f117596e).k(this.f117597f).k(this.f117599h);
        if (this.f117593b0 != 0) {
            dVar2.h(this.f117595d.S().f117378c, this.f117593b0, this.f117594c0);
            return;
        }
        int iD2 = this.f117603l.f117345b > 0 ? 1 : 0;
        if (this.f117617z > 0) {
            iD2++;
        }
        int i10 = this.f117596e;
        if ((i10 & 4096) != 0 && z10) {
            iD2++;
        }
        if (this.B != 0) {
            iD2++;
        }
        if ((131072 & i10) != 0) {
            iD2++;
        }
        if (this.C != null) {
            iD2++;
        }
        if (this.D != null) {
            iD2++;
        }
        if (this.F != null) {
            iD2++;
        }
        if (this.H != null) {
            iD2++;
        }
        if (this.I != null) {
            iD2++;
        }
        if (this.J != null) {
            iD2++;
        }
        if (this.K != null) {
            iD2++;
        }
        if (this.M != null) {
            iD2++;
        }
        c cVar = this.N;
        if (cVar != null) {
            iD2 += cVar.d();
        }
        dVar2.k(iD2);
        int i11 = this.f117603l.f117345b;
        if (i11 > 0) {
            int iB = i11 + 10 + q.b(this.f117604m);
            d dVar3 = this.f117613v;
            if (dVar3 != null) {
                iB += dVar3.f117345b + 8;
                iD = 1;
            } else {
                iD = 0;
            }
            d dVar4 = this.f117607p;
            if (dVar4 != null) {
                iB += dVar4.f117345b + 8;
                iD++;
            }
            d dVar5 = this.f117609r;
            if (dVar5 != null) {
                iB += dVar5.f117345b + 8;
                iD++;
            }
            d dVar6 = this.f117611t;
            if (dVar6 != null) {
                iB += dVar6.f117345b + 8;
                iD++;
            }
            b bVar = this.f117614w;
            if (bVar != null) {
                iB += bVar.f("RuntimeVisibleTypeAnnotations");
                iD++;
            }
            b bVar2 = this.f117615x;
            if (bVar2 != null) {
                iB += bVar2.f("RuntimeInvisibleTypeAnnotations");
                iD++;
            }
            c cVar2 = this.f117616y;
            if (cVar2 != null) {
                a0 a0Var = this.f117595d;
                d dVar7 = this.f117603l;
                iB += cVar2.c(a0Var, dVar7.f117344a, dVar7.f117345b, this.f117601j, this.f117602k);
                iD += this.f117616y.d();
            }
            d dVarI = dVar2.k(this.f117595d.D("Code")).i(iB).k(this.f117601j).k(this.f117602k).i(this.f117603l.f117345b);
            d dVar8 = this.f117603l;
            dVarI.h(dVar8.f117344a, 0, dVar8.f117345b);
            q.c(this.f117604m, dVar2);
            dVar2.k(iD);
            if (this.f117613v != null) {
                d dVarK = dVar2.k(this.f117595d.D(this.f117595d.R() >= 50 ? "StackMapTable" : "StackMap")).i(this.f117613v.f117345b + 2).k(this.f117612u);
                d dVar9 = this.f117613v;
                dVarK.h(dVar9.f117344a, 0, dVar9.f117345b);
            }
            if (this.f117607p != null) {
                d dVarK2 = dVar2.k(this.f117595d.D("LineNumberTable")).i(this.f117607p.f117345b + 2).k(this.f117606o);
                d dVar10 = this.f117607p;
                dVarK2.h(dVar10.f117344a, 0, dVar10.f117345b);
            }
            if (this.f117609r != null) {
                d dVarK3 = dVar2.k(this.f117595d.D("LocalVariableTable")).i(this.f117609r.f117345b + 2).k(this.f117608q);
                d dVar11 = this.f117609r;
                dVarK3.h(dVar11.f117344a, 0, dVar11.f117345b);
            }
            if (this.f117611t != null) {
                d dVarK4 = dVar2.k(this.f117595d.D("LocalVariableTypeTable")).i(this.f117611t.f117345b + 2).k(this.f117610s);
                d dVar12 = this.f117611t;
                dVarK4.h(dVar12.f117344a, 0, dVar12.f117345b);
            }
            b bVar3 = this.f117614w;
            if (bVar3 != null) {
                bVar3.k(this.f117595d.D("RuntimeVisibleTypeAnnotations"), dVar2);
            }
            b bVar4 = this.f117615x;
            if (bVar4 != null) {
                bVar4.k(this.f117595d.D("RuntimeInvisibleTypeAnnotations"), dVar2);
            }
            c cVar3 = this.f117616y;
            if (cVar3 != null) {
                a0 a0Var2 = this.f117595d;
                d dVar13 = this.f117603l;
                cVar3.j(a0Var2, dVar13.f117344a, dVar13.f117345b, this.f117601j, this.f117602k, dVar);
                dVar2 = dVar;
            }
        }
        if (this.f117617z > 0) {
            dVar2.k(this.f117595d.D("Exceptions")).i((this.f117617z * 2) + 2).k(this.f117617z);
            for (int i12 : this.A) {
                dVar2.k(i12);
            }
        }
        c.h(this.f117595d, this.f117596e, this.B, dVar2);
        b.l(this.f117595d, this.C, this.D, this.I, this.J, dVar2);
        if (this.F != null) {
            int iD3 = this.f117595d.D("RuntimeVisibleParameterAnnotations");
            b[] bVarArr = this.F;
            int length = this.E;
            if (length == 0) {
                length = bVarArr.length;
            }
            b.m(iD3, bVarArr, length, dVar2);
        }
        if (this.H != null) {
            int iD4 = this.f117595d.D("RuntimeInvisibleParameterAnnotations");
            b[] bVarArr2 = this.H;
            int length2 = this.G;
            if (length2 == 0) {
                length2 = bVarArr2.length;
            }
            b.m(iD4, bVarArr2, length2, dVar2);
        }
        if (this.K != null) {
            d dVarI2 = dVar2.k(this.f117595d.D("AnnotationDefault")).i(this.K.f117345b);
            d dVar14 = this.K;
            dVarI2.h(dVar14.f117344a, 0, dVar14.f117345b);
        }
        if (this.M != null) {
            d dVarG = dVar2.k(this.f117595d.D("MethodParameters")).i(this.M.f117345b + 1).g(this.L);
            d dVar15 = this.M;
            dVarG.h(dVar15.f117344a, 0, dVar15.f117345b);
        }
        c cVar4 = this.N;
        if (cVar4 != null) {
            cVar4.i(this.f117595d, dVar2);
        }
    }

    void T(int i10, int i11) {
        this.f117593b0 = i10 + 6;
        this.f117594c0 = i11 - 6;
    }

    void U(int i10, int i11) {
        this.X[i10] = i11;
    }

    void V() {
        if (this.W != null) {
            if (this.f117613v == null) {
                this.f117613v = new d();
            }
            Q();
            this.f117612u++;
        }
        this.W = this.X;
        this.X = null;
    }

    int W(int i10, int i11, int i12) {
        int i13 = i11 + 3 + i12;
        int[] iArr = this.X;
        if (iArr == null || iArr.length < i13) {
            this.X = new int[i13];
        }
        int[] iArr2 = this.X;
        iArr2[0] = i10;
        iArr2[1] = i11;
        iArr2[2] = i12;
        return 3;
    }

    @Override // org.objectweb.asm.s
    public void a(int i10, boolean z10) {
        if (z10) {
            this.E = i10;
        } else {
            this.G = i10;
        }
    }

    @Override // org.objectweb.asm.s
    public a b(String str, boolean z10) {
        if (z10) {
            b bVarJ = b.j(this.f117595d, str, this.C);
            this.C = bVarJ;
            return bVarJ;
        }
        b bVarJ2 = b.j(this.f117595d, str, this.D);
        this.D = bVarJ2;
        return bVarJ2;
    }

    @Override // org.objectweb.asm.s
    public a c() {
        d dVar = new d();
        this.K = dVar;
        return new b(this.f117595d, false, dVar, null);
    }

    @Override // org.objectweb.asm.s
    public void d(c cVar) {
        cVar.getClass();
        cVar.f117334c = this.N;
        this.N = cVar;
    }

    @Override // org.objectweb.asm.s
    public void e() {
    }

    @Override // org.objectweb.asm.s
    public void f() {
    }

    @Override // org.objectweb.asm.s
    public void g(int i10, String str, String str2, String str3) {
        int i11;
        int i12;
        this.f117592a0 = this.f117603l.f117345b;
        z zVarJ = this.f117595d.j(str, str2, str3);
        this.f117603l.e(i10, zVarJ.f117797a);
        r rVar = this.R;
        if (rVar != null) {
            int i13 = this.O;
            if (i13 == 4 || i13 == 3) {
                rVar.f117569k.d(i10, 0, zVarJ, this.f117595d);
                return;
            }
            char cCharAt = str3.charAt(0);
            int i14 = -2;
            switch (i10) {
                case w.f117701m3 /* 178 */:
                    i11 = this.S + ((cCharAt == 'D' || cCharAt == 'J') ? 2 : 1);
                    break;
                case w.f117706n3 /* 179 */:
                    i12 = this.S;
                    if (cCharAt != 'D' && cCharAt != 'J') {
                        i14 = -1;
                    }
                    i11 = i12 + i14;
                    break;
                case w.f117711o3 /* 180 */:
                    i11 = this.S + ((cCharAt == 'D' || cCharAt == 'J') ? 1 : 0);
                    break;
                default:
                    i12 = this.S;
                    if (cCharAt == 'D' || cCharAt == 'J') {
                        i14 = -3;
                    }
                    i11 = i12 + i14;
                    break;
            }
            if (i11 > this.T) {
                this.T = i11;
            }
            this.S = i11;
        }
    }

    @Override // org.objectweb.asm.s
    public void h(int i10, int i11, Object[] objArr, int i12, Object[] objArr2) {
        int i13;
        int i14;
        int i15 = this.O;
        if (i15 == 4) {
            return;
        }
        int i16 = 3;
        if (i15 == 3) {
            r rVar = this.R;
            o oVar = rVar.f117569k;
            if (oVar == null) {
                k kVar = new k(rVar);
                rVar.f117569k = kVar;
                kVar.u(this.f117595d, this.f117596e, this.f117600i, i11);
                this.R.f117569k.a(this);
                i13 = i12;
            } else {
                if (i10 == -1) {
                    oVar.t(this.f117595d, i11, objArr, i12, objArr2);
                    i13 = i12;
                } else {
                    i13 = i12;
                }
                this.R.f117569k.a(this);
            }
        } else {
            i13 = i12;
            if (i10 == -1) {
                if (this.W == null) {
                    int iG = b0.g(this.f117600i) >> 2;
                    o oVar2 = new o(new r());
                    oVar2.u(this.f117595d, this.f117596e, this.f117600i, iG);
                    oVar2.a(this);
                }
                this.U = i11;
                W(this.f117603l.f117345b, i11, i12);
                int i17 = 0;
                while (i17 < i11) {
                    this.X[i16] = o.e(this.f117595d, objArr[i17]);
                    i17++;
                    i16++;
                }
                int i18 = 0;
                while (i18 < i13) {
                    this.X[i16] = o.e(this.f117595d, objArr2[i18]);
                    i18++;
                    i16++;
                }
                V();
            } else {
                if (this.f117595d.R() < 50) {
                    throw new IllegalArgumentException("Class versions V1_5 or less must use F_NEW frames.");
                }
                if (this.f117613v == null) {
                    this.f117613v = new d();
                    i14 = this.f117603l.f117345b;
                } else {
                    i14 = (this.f117603l.f117345b - this.V) - 1;
                    if (i14 < 0) {
                        if (i10 != 3) {
                            throw new IllegalStateException();
                        }
                        return;
                    }
                }
                if (i10 == 0) {
                    this.U = i11;
                    this.f117613v.g(255).k(i14).k(i11);
                    for (int i19 = 0; i19 < i11; i19++) {
                        R(objArr[i19]);
                    }
                    this.f117613v.k(i12);
                    for (int i20 = 0; i20 < i13; i20++) {
                        R(objArr2[i20]);
                    }
                } else if (i10 == 1) {
                    this.U += i11;
                    this.f117613v.g(i11 + 251).k(i14);
                    for (int i21 = 0; i21 < i11; i21++) {
                        R(objArr[i21]);
                    }
                } else if (i10 == 2) {
                    this.U -= i11;
                    this.f117613v.g(251 - i11).k(i14);
                } else if (i10 != 3) {
                    if (i10 != 4) {
                        throw new IllegalArgumentException();
                    }
                    if (i14 < 64) {
                        this.f117613v.g(i14 + 64);
                    } else {
                        this.f117613v.g(247).k(i14);
                    }
                    R(objArr2[0]);
                } else if (i14 < 64) {
                    this.f117613v.g(i14);
                } else {
                    this.f117613v.g(251).k(i14);
                }
                this.V = this.f117603l.f117345b;
                this.f117612u++;
            }
        }
        if (this.O == 2) {
            this.S = i13;
            for (int i22 = 0; i22 < i13; i22++) {
                Object obj = objArr2[i22];
                if (obj == w.D0 || obj == w.C0) {
                    this.S++;
                }
            }
            int i23 = this.S;
            if (i23 > this.T) {
                this.T = i23;
            }
        }
        this.f117601j = Math.max(this.f117601j, i12);
        this.f117602k = Math.max(this.f117602k, this.U);
    }

    @Override // org.objectweb.asm.s
    public void i(int i10, int i11) {
        int i12;
        int i13;
        d dVar = this.f117603l;
        this.f117592a0 = dVar.f117345b;
        if (i10 > 255 || i11 > 127 || i11 < -128) {
            d dVarG = dVar.g(196);
            dVarG.e(132, i10);
            dVarG.k(i11);
        } else {
            dVar.g(132).c(i10, i11);
        }
        r rVar = this.R;
        if (rVar != null && ((i13 = this.O) == 4 || i13 == 3)) {
            rVar.f117569k.d(132, i10, null, null);
        }
        if (this.O == 0 || (i12 = i10 + 1) <= this.f117602k) {
            return;
        }
        this.f117602k = i12;
    }

    @Override // org.objectweb.asm.s
    public void j(int i10) {
        d dVar = this.f117603l;
        this.f117592a0 = dVar.f117345b;
        dVar.g(i10);
        r rVar = this.R;
        if (rVar != null) {
            int i11 = this.O;
            if (i11 == 4 || i11 == 3) {
                rVar.f117569k.d(i10, 0, null, null);
            } else {
                int i12 = this.S + f117591j0[i10];
                if (i12 > this.T) {
                    this.T = i12;
                }
                this.S = i12;
            }
            if ((i10 < 172 || i10 > 177) && i10 != 191) {
                return;
            }
            M();
        }
    }

    @Override // org.objectweb.asm.s
    public a k(int i10, c0 c0Var, String str, boolean z10) {
        if (z10) {
            b bVarI = b.i(this.f117595d, (i10 & (-16776961)) | (this.f117592a0 << 8), c0Var, str, this.f117614w);
            this.f117614w = bVarI;
            return bVarI;
        }
        b bVarI2 = b.i(this.f117595d, (i10 & (-16776961)) | (this.f117592a0 << 8), c0Var, str, this.f117615x);
        this.f117615x = bVarI2;
        return bVarI2;
    }

    @Override // org.objectweb.asm.s
    public void l(int i10, int i11) {
        d dVar = this.f117603l;
        this.f117592a0 = dVar.f117345b;
        if (i10 == 17) {
            dVar.e(i10, i11);
        } else {
            dVar.c(i10, i11);
        }
        r rVar = this.R;
        if (rVar != null) {
            int i12 = this.O;
            if (i12 == 4 || i12 == 3) {
                rVar.f117569k.d(i10, i11, null, null);
            } else if (i10 != 188) {
                int i13 = this.S + 1;
                if (i13 > this.T) {
                    this.T = i13;
                }
                this.S = i13;
            }
        }
    }

    @Override // org.objectweb.asm.s
    public void m(String str, String str2, p pVar, Object... objArr) {
        this.f117592a0 = this.f117603l.f117345b;
        z zVarO = this.f117595d.o(str, str2, pVar, objArr);
        this.f117603l.e(w.f117741u3, zVarO.f117797a);
        this.f117603l.k(0);
        r rVar = this.R;
        if (rVar != null) {
            int i10 = this.O;
            if (i10 == 4 || i10 == 3) {
                rVar.f117569k.d(w.f117741u3, 0, zVarO, this.f117595d);
                return;
            }
            int iA = zVarO.a();
            int i11 = this.S + ((iA & 3) - (iA >> 2)) + 1;
            if (i11 > this.T) {
                this.T = i11;
            }
            this.S = i11;
        }
    }

    @Override // org.objectweb.asm.s
    public void n(int i10, r rVar) {
        boolean z10;
        d dVar = this.f117603l;
        int i11 = dVar.f117345b;
        this.f117592a0 = i11;
        int i12 = i10 >= 200 ? i10 - 33 : i10;
        if ((rVar.f117560b & 4) == 0 || rVar.f117563e - i11 >= -32768) {
            if (i12 != i10) {
                dVar.g(i10);
                d dVar2 = this.f117603l;
                rVar.i(dVar2, dVar2.f117345b - 1, true);
            } else {
                dVar.g(i12);
                d dVar3 = this.f117603l;
                rVar.i(dVar3, dVar3.f117345b - 1, false);
            }
            z10 = false;
        } else {
            if (i12 == 167) {
                dVar.g(200);
            } else if (i12 == 168) {
                dVar.g(201);
            } else {
                dVar.g(i12 >= 198 ? i12 ^ 1 : ((i12 + 1) ^ 1) - 1);
                this.f117603l.k(8);
                this.f117603l.g(220);
                this.Z = true;
                z10 = true;
                d dVar4 = this.f117603l;
                rVar.i(dVar4, dVar4.f117345b - 1, true);
            }
            z10 = false;
            d dVar42 = this.f117603l;
            rVar.i(dVar42, dVar42.f117345b - 1, true);
        }
        r rVar2 = this.R;
        if (rVar2 != null) {
            int i13 = this.O;
            r rVar3 = null;
            if (i13 == 4) {
                rVar2.f117569k.d(i12, 0, null, null);
                r rVarE = rVar.e();
                rVarE.f117560b = (short) (rVarE.f117560b | 2);
                G(0, rVar);
                if (i12 != 167) {
                    rVar3 = new r();
                }
            } else if (i13 == 3) {
                rVar2.f117569k.d(i12, 0, null, null);
            } else if (i13 == 2) {
                this.S += f117591j0[i12];
            } else if (i12 == 168) {
                short s10 = rVar.f117560b;
                if ((s10 & 32) == 0) {
                    rVar.f117560b = (short) (s10 | 32);
                    this.Y = true;
                }
                rVar2.f117560b = (short) (rVar2.f117560b | 16);
                G(this.S + 1, rVar);
                rVar3 = new r();
            } else {
                int i14 = this.S + f117591j0[i12];
                this.S = i14;
                G(i14, rVar);
            }
            if (rVar3 != null) {
                if (z10) {
                    rVar3.f117560b = (short) (rVar3.f117560b | 2);
                }
                o(rVar3);
            }
            if (i12 == 167) {
                M();
            }
        }
    }

    @Override // org.objectweb.asm.s
    public void o(r rVar) {
        boolean z10 = this.Z;
        d dVar = this.f117603l;
        this.Z = z10 | rVar.j(dVar.f117344a, dVar.f117345b);
        short s10 = rVar.f117560b;
        if ((s10 & 1) != 0) {
            return;
        }
        int i10 = this.O;
        if (i10 == 4) {
            r rVar2 = this.R;
            if (rVar2 != null) {
                if (rVar.f117563e == rVar2.f117563e) {
                    rVar2.f117560b = (short) ((s10 & 2) | rVar2.f117560b);
                    rVar.f117569k = rVar2.f117569k;
                    return;
                }
                G(0, rVar);
            }
            r rVar3 = this.Q;
            if (rVar3 != null) {
                if (rVar.f117563e == rVar3.f117563e) {
                    rVar3.f117560b = (short) (rVar3.f117560b | (rVar.f117560b & 2));
                    rVar.f117569k = rVar3.f117569k;
                    this.R = rVar3;
                    return;
                }
                rVar3.f117570l = rVar;
            }
            this.Q = rVar;
            this.R = rVar;
            rVar.f117569k = new o(rVar);
            return;
        }
        if (i10 == 3) {
            r rVar4 = this.R;
            if (rVar4 == null) {
                this.R = rVar;
                return;
            } else {
                rVar4.f117569k.f117527a = rVar;
                return;
            }
        }
        if (i10 != 1) {
            if (i10 == 2 && this.R == null) {
                this.R = rVar;
                return;
            }
            return;
        }
        r rVar5 = this.R;
        if (rVar5 != null) {
            rVar5.f117567i = (short) this.T;
            G(this.S, rVar);
        }
        this.R = rVar;
        this.S = 0;
        this.T = 0;
        r rVar6 = this.Q;
        if (rVar6 != null) {
            rVar6.f117570l = rVar;
        }
        this.Q = rVar;
    }

    @Override // org.objectweb.asm.s
    public void p(Object obj) {
        char cCharAt;
        this.f117592a0 = this.f117603l.f117345b;
        z zVarD = this.f117595d.d(obj);
        int i10 = zVarD.f117797a;
        int i11 = zVarD.f117798b;
        boolean z10 = i11 == 5 || i11 == 6 || (i11 == 17 && ((cCharAt = zVarD.f117801e.charAt(0)) == 'J' || cCharAt == 'D'));
        if (z10) {
            this.f117603l.e(20, i10);
        } else if (i10 >= 256) {
            this.f117603l.e(19, i10);
        } else {
            this.f117603l.c(18, i10);
        }
        r rVar = this.R;
        if (rVar != null) {
            int i12 = this.O;
            if (i12 == 4 || i12 == 3) {
                rVar.f117569k.d(18, 0, zVarD, this.f117595d);
                return;
            }
            int i13 = this.S + (z10 ? 2 : 1);
            if (i13 > this.T) {
                this.T = i13;
            }
            this.S = i13;
        }
    }

    @Override // org.objectweb.asm.s
    public void q(int i10, r rVar) {
        if (this.f117607p == null) {
            this.f117607p = new d();
        }
        this.f117606o++;
        this.f117607p.k(rVar.f117563e);
        this.f117607p.k(i10);
    }

    @Override // org.objectweb.asm.s
    public void r(String str, String str2, String str3, r rVar, r rVar2, int i10) {
        if (str3 != null) {
            if (this.f117611t == null) {
                this.f117611t = new d();
            }
            this.f117610s++;
            this.f117611t.k(rVar.f117563e).k(rVar2.f117563e - rVar.f117563e).k(this.f117595d.D(str)).k(this.f117595d.D(str3)).k(i10);
        }
        if (this.f117609r == null) {
            this.f117609r = new d();
        }
        this.f117608q++;
        this.f117609r.k(rVar.f117563e).k(rVar2.f117563e - rVar.f117563e).k(this.f117595d.D(str)).k(this.f117595d.D(str2)).k(i10);
        if (this.O != 0) {
            char cCharAt = str2.charAt(0);
            int i11 = i10 + ((cCharAt == 'J' || cCharAt == 'D') ? 2 : 1);
            if (i11 > this.f117602k) {
                this.f117602k = i11;
            }
        }
    }

    @Override // org.objectweb.asm.s
    public a s(int i10, c0 c0Var, r[] rVarArr, r[] rVarArr2, int[] iArr, String str, boolean z10) {
        d dVar = new d();
        dVar.g(i10 >>> 24);
        dVar.k(rVarArr.length);
        for (int i11 = 0; i11 < rVarArr.length; i11++) {
            dVar.k(rVarArr[i11].f117563e);
            dVar.k(rVarArr2[i11].f117563e - rVarArr[i11].f117563e);
            dVar.k(iArr[i11]);
        }
        c0.e(c0Var, dVar);
        dVar.k(this.f117595d.D(str));
        dVar.k(0);
        if (z10) {
            b bVar = new b(this.f117595d, true, dVar, this.f117614w);
            this.f117614w = bVar;
            return bVar;
        }
        b bVar2 = new b(this.f117595d, true, dVar, this.f117615x);
        this.f117615x = bVar2;
        return bVar2;
    }

    @Override // org.objectweb.asm.s
    public void t(r rVar, int[] iArr, r[] rVarArr) {
        d dVar = this.f117603l;
        this.f117592a0 = dVar.f117345b;
        dVar.g(w.f117666f3).h(null, 0, (4 - (this.f117603l.f117345b % 4)) % 4);
        rVar.i(this.f117603l, this.f117592a0, true);
        this.f117603l.i(rVarArr.length);
        for (int i10 = 0; i10 < rVarArr.length; i10++) {
            this.f117603l.i(iArr[i10]);
            rVarArr[i10].i(this.f117603l, this.f117592a0, true);
        }
        X(rVar, rVarArr);
    }

    @Override // org.objectweb.asm.s
    public void u(int i10, int i11) {
        int i12 = this.O;
        if (i12 == 4) {
            J();
            return;
        }
        if (i12 == 1) {
            K();
        } else if (i12 == 2) {
            this.f117601j = this.T;
        } else {
            this.f117601j = i10;
            this.f117602k = i11;
        }
    }

    @Override // org.objectweb.asm.s
    public void w(int i10, String str, String str2, String str3, boolean z10) {
        this.f117592a0 = this.f117603l.f117345b;
        z zVarX = this.f117595d.x(str, str2, str3, z10);
        if (i10 == 185) {
            d dVar = this.f117603l;
            dVar.e(w.f117736t3, zVarX.f117797a);
            dVar.c(zVarX.a() >> 2, 0);
        } else {
            this.f117603l.e(i10, zVarX.f117797a);
        }
        r rVar = this.R;
        if (rVar != null) {
            int i11 = this.O;
            if (i11 == 4 || i11 == 3) {
                rVar.f117569k.d(i10, 0, zVarX, this.f117595d);
                return;
            }
            int iA = zVarX.a();
            int i12 = (iA & 3) - (iA >> 2);
            int i13 = i10 == 184 ? this.S + i12 + 1 : this.S + i12;
            if (i13 > this.T) {
                this.T = i13;
            }
            this.S = i13;
        }
    }

    @Override // org.objectweb.asm.s
    public void x(String str, int i10) {
        this.f117592a0 = this.f117603l.f117345b;
        z zVarE = this.f117595d.e(str);
        d dVar = this.f117603l;
        dVar.e(w.E3, zVarE.f117797a);
        dVar.g(i10);
        r rVar = this.R;
        if (rVar != null) {
            int i11 = this.O;
            if (i11 == 4 || i11 == 3) {
                rVar.f117569k.d(w.E3, i10, zVarE, this.f117595d);
            } else {
                this.S = (1 - i10) + this.S;
            }
        }
    }

    @Override // org.objectweb.asm.s
    public void y(String str, int i10) {
        if (this.M == null) {
            this.M = new d();
        }
        this.L++;
        this.M.k(str == null ? 0 : this.f117595d.D(str)).k(i10);
    }

    @Override // org.objectweb.asm.s
    public a z(int i10, String str, boolean z10) {
        if (z10) {
            if (this.F == null) {
                this.F = new b[b0.d(this.f117600i).length];
            }
            b[] bVarArr = this.F;
            b bVarJ = b.j(this.f117595d, str, bVarArr[i10]);
            bVarArr[i10] = bVarJ;
            return bVarJ;
        }
        if (this.H == null) {
            this.H = new b[b0.d(this.f117600i).length];
        }
        b[] bVarArr2 = this.H;
        b bVarJ2 = b.j(this.f117595d, str, bVarArr2[i10]);
        bVarArr2[i10] = bVarJ2;
        return bVarJ2;
    }
}
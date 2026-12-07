package org.objectweb.asm;

import org.objectweb.asm.c;

/* JADX INFO: compiled from: ClassWriter.java */
/* JADX INFO: loaded from: classes7.dex */
public class g extends f {
    public static final int J = 1;
    public static final int K = 2;
    private int A;
    private int B;
    private d C;
    private int D;
    private d E;
    private y F;
    private y G;
    private c H;
    private int I;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f117386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f117387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a0 f117388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f117389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f117390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f117391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f117392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f117393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private n f117394k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private n f117395l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private t f117396m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private t f117397n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f117398o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f117399p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f117400q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f117401r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f117402s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f117403t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private d f117404u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private b f117405v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private b f117406w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b f117407x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private b f117408y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private v f117409z;

    public g(e eVar, int i10) {
        super(w.f117662f, null);
        this.f117386c = i10;
        this.f117388e = eVar == null ? new a0(this) : new a0(this, eVar);
        if ((i10 & 2) != 0) {
            this.I = 4;
        } else if ((i10 & 1) != 0) {
            this.I = 1;
        } else {
            this.I = 0;
        }
    }

    private byte[] G(byte[] bArr, boolean z10) {
        c[] cVarArrP = p();
        this.f117394k = null;
        this.f117395l = null;
        this.f117396m = null;
        this.f117397n = null;
        this.f117405v = null;
        this.f117406w = null;
        this.f117407x = null;
        this.f117408y = null;
        this.f117409z = null;
        this.A = 0;
        this.B = 0;
        this.C = null;
        this.D = 0;
        this.E = null;
        this.F = null;
        this.G = null;
        this.H = null;
        this.I = z10 ? 3 : 0;
        new e(bArr, 0, false).b(this, cVarArrP, (z10 ? 8 : 0) | 256);
        return H();
    }

    private c[] p() {
        c.a aVar = new c.a();
        aVar.b(this.H);
        for (n nVar = this.f117394k; nVar != null; nVar = (n) nVar.f117491b) {
            nVar.e(aVar);
        }
        for (t tVar = this.f117396m; tVar != null; tVar = (t) tVar.f117575b) {
            tVar.I(aVar);
        }
        for (y yVar = this.F; yVar != null; yVar = (y) yVar.f117768b) {
            yVar.f(aVar);
        }
        return aVar.d();
    }

    public int A(String str, String str2, String str3, boolean z10) {
        return this.f117388e.x(str, str2, str3, z10).f117797a;
    }

    public int B(String str) {
        return this.f117388e.w(str).f117797a;
    }

    public int C(String str) {
        return this.f117388e.y(str).f117797a;
    }

    public int D(String str, String str2) {
        return this.f117388e.z(str, str2);
    }

    public int E(String str) {
        return this.f117388e.B(str).f117797a;
    }

    public int F(String str) {
        return this.f117388e.D(str);
    }

    public byte[] H() {
        int iJ;
        int iG;
        int i10;
        int i11;
        int i12;
        int i13;
        int iD;
        int iA;
        int i14;
        int i15;
        int i16 = (this.f117392i * 2) + 24;
        int i17 = 0;
        for (n nVar = this.f117394k; nVar != null; nVar = (n) nVar.f117491b) {
            i17++;
            i16 += nVar.f();
        }
        int i18 = 0;
        for (t tVar = this.f117396m; tVar != null; tVar = (t) tVar.f117575b) {
            i18++;
            i16 += tVar.L();
        }
        d dVar = this.f117399p;
        if (dVar != null) {
            i16 += dVar.f117345b + 8;
            this.f117388e.D("InnerClasses");
            iJ = 1;
        } else {
            iJ = 0;
        }
        if (this.f117400q != 0) {
            iJ++;
            i16 += 10;
            this.f117388e.D("EnclosingMethod");
        }
        if ((this.f117389f & 4096) != 0 && (this.f117387d & 65535) < 49) {
            iJ++;
            i16 += 6;
            this.f117388e.D("Synthetic");
        }
        if (this.f117402s != 0) {
            iJ++;
            i16 += 8;
            this.f117388e.D("Signature");
        }
        if (this.f117403t != 0) {
            iJ++;
            i16 += 8;
            this.f117388e.D("SourceFile");
        }
        d dVar2 = this.f117404u;
        if (dVar2 != null) {
            iJ++;
            i16 += dVar2.f117345b + 6;
            this.f117388e.D("SourceDebugExtension");
        }
        if ((this.f117389f & 131072) != 0) {
            iJ++;
            i16 += 6;
            this.f117388e.D("Deprecated");
        }
        b bVar = this.f117405v;
        if (bVar != null) {
            iJ++;
            i16 += bVar.f("RuntimeVisibleAnnotations");
        }
        b bVar2 = this.f117406w;
        if (bVar2 != null) {
            iJ++;
            i16 += bVar2.f("RuntimeInvisibleAnnotations");
        }
        b bVar3 = this.f117407x;
        if (bVar3 != null) {
            iJ++;
            i16 += bVar3.f("RuntimeVisibleTypeAnnotations");
        }
        b bVar4 = this.f117408y;
        if (bVar4 != null) {
            iJ++;
            i16 += bVar4.f("RuntimeInvisibleTypeAnnotations");
        }
        if (this.f117388e.L() > 0) {
            iJ++;
            i16 += this.f117388e.L();
        }
        v vVar = this.f117409z;
        if (vVar != null) {
            iJ += vVar.j();
            i16 += this.f117409z.i();
        }
        if (this.A != 0) {
            iJ++;
            i16 += 8;
            this.f117388e.D("NestHost");
        }
        d dVar3 = this.C;
        if (dVar3 != null) {
            iJ++;
            i16 += dVar3.f117345b + 8;
            this.f117388e.D("NestMembers");
        }
        d dVar4 = this.E;
        if (dVar4 != null) {
            iJ++;
            i16 += dVar4.f117345b + 8;
            this.f117388e.D("PermittedSubclasses");
        }
        int i19 = i16;
        if ((this.f117389f & 65536) == 0 && this.F == null) {
            i12 = i19;
            iG = 0;
            i10 = iJ;
            i11 = 0;
        } else {
            iG = 0;
            int i20 = 0;
            for (y yVar = this.F; yVar != null; yVar = (y) yVar.f117768b) {
                i20++;
                iG += yVar.g();
            }
            int i21 = iG + 8 + i19;
            i10 = iJ + 1;
            this.f117388e.D("Record");
            i11 = i20;
            i12 = i21;
        }
        c cVar = this.H;
        if (cVar != null) {
            i13 = i11;
            iD = i10 + cVar.d();
            iA = i12 + this.H.a(this.f117388e);
        } else {
            i13 = i11;
            iD = i10;
            iA = i12;
        }
        int iQ = iA + this.f117388e.Q();
        int iP = this.f117388e.P();
        if (iP > 65535) {
            throw new ClassTooLargeException(this.f117388e.O(), iP);
        }
        d dVar5 = new d(iQ);
        dVar5.i(-889275714);
        dVar5.i(this.f117387d);
        this.f117388e.e0(dVar5);
        dVar5.k((~((this.f117387d & 65535) < 49 ? 4096 : 0)) & this.f117389f);
        dVar5.k(this.f117390g);
        dVar5.k(this.f117391h);
        dVar5.k(this.f117392i);
        for (int i22 = 0; i22 < this.f117392i; i22++) {
            dVar5.k(this.f117393j[i22]);
        }
        dVar5.k(i17);
        for (n nVar2 = this.f117394k; nVar2 != null; nVar2 = (n) nVar2.f117491b) {
            nVar2.g(dVar5);
        }
        dVar5.k(i18);
        boolean zO = false;
        boolean zN = false;
        for (t tVar2 = this.f117396m; tVar2 != null; tVar2 = (t) tVar2.f117575b) {
            zO |= tVar2.O();
            zN |= tVar2.N();
            tVar2.S(dVar5);
        }
        dVar5.k(iD);
        if (this.f117399p != null) {
            dVar5.k(this.f117388e.D("InnerClasses"));
            dVar5.i(this.f117399p.f117345b + 2);
            dVar5.k(this.f117398o);
            d dVar6 = this.f117399p;
            dVar5.h(dVar6.f117344a, 0, dVar6.f117345b);
        }
        if (this.f117400q != 0) {
            dVar5.k(this.f117388e.D("EnclosingMethod"));
            dVar5.i(4);
            dVar5.k(this.f117400q);
            dVar5.k(this.f117401r);
        }
        if ((this.f117389f & 4096) != 0 && (this.f117387d & 65535) < 49) {
            dVar5.k(this.f117388e.D("Synthetic"));
            dVar5.i(0);
        }
        if (this.f117402s != 0) {
            dVar5.k(this.f117388e.D("Signature"));
            i14 = 2;
            dVar5.i(2);
            dVar5.k(this.f117402s);
        } else {
            i14 = 2;
        }
        if (this.f117403t != 0) {
            dVar5.k(this.f117388e.D("SourceFile"));
            dVar5.i(i14);
            dVar5.k(this.f117403t);
        }
        d dVar7 = this.f117404u;
        if (dVar7 != null) {
            int i23 = dVar7.f117345b;
            dVar5.k(this.f117388e.D("SourceDebugExtension"));
            dVar5.i(i23);
            i15 = 0;
            dVar5.h(this.f117404u.f117344a, 0, i23);
        } else {
            i15 = 0;
        }
        if ((this.f117389f & 131072) != 0) {
            dVar5.k(this.f117388e.D("Deprecated"));
            dVar5.i(i15);
        }
        b.l(this.f117388e, this.f117405v, this.f117406w, this.f117407x, this.f117408y, dVar5);
        this.f117388e.d0(dVar5);
        v vVar2 = this.f117409z;
        if (vVar2 != null) {
            vVar2.k(dVar5);
        }
        if (this.A != 0) {
            dVar5.k(this.f117388e.D("NestHost"));
            dVar5.i(2);
            dVar5.k(this.A);
        }
        if (this.C != null) {
            dVar5.k(this.f117388e.D("NestMembers"));
            dVar5.i(this.C.f117345b + 2);
            dVar5.k(this.B);
            d dVar8 = this.C;
            dVar5.h(dVar8.f117344a, 0, dVar8.f117345b);
        }
        if (this.E != null) {
            dVar5.k(this.f117388e.D("PermittedSubclasses"));
            dVar5.i(this.E.f117345b + 2);
            dVar5.k(this.D);
            d dVar9 = this.E;
            dVar5.h(dVar9.f117344a, 0, dVar9.f117345b);
        }
        if ((this.f117389f & 65536) != 0 || this.F != null) {
            dVar5.k(this.f117388e.D("Record"));
            dVar5.i(iG + 2);
            dVar5.k(i13);
            for (y yVar2 = this.F; yVar2 != null; yVar2 = (y) yVar2.f117768b) {
                yVar2.h(dVar5);
            }
        }
        c cVar2 = this.H;
        if (cVar2 != null) {
            cVar2.i(this.f117388e, dVar5);
        }
        return zN ? G(dVar5.f117344a, zO) : dVar5.f117344a;
    }

    @Override // org.objectweb.asm.f
    public final void a(int i10, int i11, String str, String str2, String str3, String[] strArr) {
        this.f117387d = i10;
        this.f117389f = i11;
        int i12 = i10 & 65535;
        this.f117390g = this.f117388e.f0(i12, str);
        if (str2 != null) {
            this.f117402s = this.f117388e.D(str2);
        }
        this.f117391h = str3 == null ? 0 : this.f117388e.e(str3).f117797a;
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            this.f117392i = length;
            this.f117393j = new int[length];
            for (int i13 = 0; i13 < this.f117392i; i13++) {
                this.f117393j[i13] = this.f117388e.e(strArr[i13]).f117797a;
            }
        }
        if (this.I != 1 || i12 < 51) {
            return;
        }
        this.I = 2;
    }

    @Override // org.objectweb.asm.f
    public final a b(String str, boolean z10) {
        if (z10) {
            b bVarJ = b.j(this.f117388e, str, this.f117405v);
            this.f117405v = bVarJ;
            return bVarJ;
        }
        b bVarJ2 = b.j(this.f117388e, str, this.f117406w);
        this.f117406w = bVarJ2;
        return bVarJ2;
    }

    @Override // org.objectweb.asm.f
    public final void c(c cVar) {
        cVar.f117334c = this.H;
        this.H = cVar;
    }

    @Override // org.objectweb.asm.f
    public final void d() {
    }

    @Override // org.objectweb.asm.f
    public final m e(int i10, String str, String str2, String str3, Object obj) {
        n nVar = new n(this.f117388e, i10, str, str2, str3, obj);
        if (this.f117394k == null) {
            this.f117394k = nVar;
        } else {
            this.f117395l.f117491b = nVar;
        }
        this.f117395l = nVar;
        return nVar;
    }

    @Override // org.objectweb.asm.f
    public final void f(String str, String str2, String str3, int i10) {
        if (this.f117399p == null) {
            this.f117399p = new d();
        }
        z zVarE = this.f117388e.e(str);
        if (zVarE.f117803g == 0) {
            this.f117398o++;
            this.f117399p.k(zVarE.f117797a);
            this.f117399p.k(str2 == null ? 0 : this.f117388e.e(str2).f117797a);
            this.f117399p.k(str3 != null ? this.f117388e.D(str3) : 0);
            this.f117399p.k(i10);
            zVarE.f117803g = this.f117398o;
        }
    }

    @Override // org.objectweb.asm.f
    public final s g(int i10, String str, String str2, String str3, String[] strArr) {
        t tVar = new t(this.f117388e, i10, str, str2, str3, strArr, this.I);
        if (this.f117396m == null) {
            this.f117396m = tVar;
        } else {
            this.f117397n.f117575b = tVar;
        }
        this.f117397n = tVar;
        return tVar;
    }

    @Override // org.objectweb.asm.f
    public final u h(String str, int i10, String str2) {
        a0 a0Var = this.f117388e;
        v vVar = new v(a0Var, a0Var.y(str).f117797a, i10, str2 == null ? 0 : this.f117388e.D(str2));
        this.f117409z = vVar;
        return vVar;
    }

    @Override // org.objectweb.asm.f
    public final void i(String str) {
        this.A = this.f117388e.e(str).f117797a;
    }

    @Override // org.objectweb.asm.f
    public final void j(String str) {
        if (this.C == null) {
            this.C = new d();
        }
        this.B++;
        this.C.k(this.f117388e.e(str).f117797a);
    }

    @Override // org.objectweb.asm.f
    public final void k(String str, String str2, String str3) {
        this.f117400q = this.f117388e.e(str).f117797a;
        if (str2 == null || str3 == null) {
            return;
        }
        this.f117401r = this.f117388e.z(str2, str3);
    }

    @Override // org.objectweb.asm.f
    public final void l(String str) {
        if (this.E == null) {
            this.E = new d();
        }
        this.D++;
        this.E.k(this.f117388e.e(str).f117797a);
    }

    @Override // org.objectweb.asm.f
    public final x m(String str, String str2, String str3) {
        y yVar = new y(this.f117388e, str, str2, str3);
        if (this.F == null) {
            this.F = yVar;
        } else {
            this.G.f117768b = yVar;
        }
        this.G = yVar;
        return yVar;
    }

    @Override // org.objectweb.asm.f
    public final void n(String str, String str2) {
        if (str != null) {
            this.f117403t = this.f117388e.D(str);
        }
        if (str2 != null) {
            d dVar = new d();
            dVar.a(str2, 0, Integer.MAX_VALUE);
            this.f117404u = dVar;
        }
    }

    @Override // org.objectweb.asm.f
    public final a o(int i10, c0 c0Var, String str, boolean z10) {
        if (z10) {
            b bVarI = b.i(this.f117388e, i10, c0Var, str, this.f117407x);
            this.f117407x = bVarI;
            return bVarI;
        }
        b bVarI2 = b.i(this.f117388e, i10, c0Var, str, this.f117408y);
        this.f117408y = bVarI2;
        return bVarI2;
    }

    protected ClassLoader q() {
        return getClass().getClassLoader();
    }

    protected String r(String str, String str2) {
        ClassLoader classLoaderQ = q();
        try {
            Class<?> cls = Class.forName(str.replace('/', org.apache.commons.io.j.f116242a), false, classLoaderQ);
            try {
                Class<?> cls2 = Class.forName(str2.replace('/', org.apache.commons.io.j.f116242a), false, classLoaderQ);
                if (cls.isAssignableFrom(cls2)) {
                    return str;
                }
                if (cls2.isAssignableFrom(cls)) {
                    return str2;
                }
                if (cls.isInterface() || cls2.isInterface()) {
                    return "java/lang/Object";
                }
                do {
                    cls = cls.getSuperclass();
                } while (!cls.isAssignableFrom(cls2));
                return cls.getName().replace(org.apache.commons.io.j.f116242a, '/');
            } catch (ClassNotFoundException e10) {
                throw new TypeNotPresentException(str2, e10);
            }
        } catch (ClassNotFoundException e11) {
            throw new TypeNotPresentException(str, e11);
        }
    }

    public boolean s(int i10) {
        return (this.f117386c & i10) == i10;
    }

    public int t(String str) {
        return this.f117388e.e(str).f117797a;
    }

    public int u(Object obj) {
        return this.f117388e.d(obj).f117797a;
    }

    public int v(String str, String str2, p pVar, Object... objArr) {
        return this.f117388e.g(str, str2, pVar, objArr).f117797a;
    }

    public int w(String str, String str2, String str3) {
        return this.f117388e.j(str, str2, str3).f117797a;
    }

    @Deprecated
    public int x(int i10, String str, String str2, String str3) {
        return y(i10, str, str2, str3, i10 == 9);
    }

    public int y(int i10, String str, String str2, String str3, boolean z10) {
        return this.f117388e.u(i10, str, str2, str3, z10).f117797a;
    }

    public int z(String str, String str2, p pVar, Object... objArr) {
        return this.f117388e.o(str, str2, pVar, objArr).f117797a;
    }

    public g(int i10) {
        this(null, i10);
    }
}
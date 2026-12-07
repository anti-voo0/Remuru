package androidx.media3.extractor.ts;

import android.util.SparseArray;
import androidx.media3.common.a0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.container.h;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: H264Reader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class p implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f57516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f57517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f57518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f57519d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f57523h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f57525j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a1 f57526k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f57527l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f57528m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f57530o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean[] f57524i = new boolean[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f57520e = new w(7, 128);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f57521f = new w(8, 128);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w f57522g = new w(6, 128);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f57529n = -9223372036854775807L;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final s0 f57531p = new s0();

    /* JADX INFO: compiled from: H264Reader.java */
    private static final class b {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final int f57532t = 128;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a1 f57533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f57534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f57535c;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final androidx.media3.container.k f57538f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f57539g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f57540h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f57541i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f57542j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f57543k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f57544l;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f57547o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f57548p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f57549q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f57550r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f57551s;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SparseArray<h.m> f57536d = new SparseArray<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final SparseArray<h.l> f57537e = new SparseArray<>();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private a f57545m = new a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private a f57546n = new a();

        /* JADX INFO: compiled from: H264Reader.java */
        private static final class a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private static final int f57552q = 2;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private static final int f57553r = 7;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f57554a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f57555b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @androidx.annotation.q0
            private h.m f57556c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f57557d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f57558e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f57559f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f57560g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f57561h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f57562i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f57563j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f57564k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f57565l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f57566m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private int f57567n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f57568o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f57569p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a aVar) {
                int i10;
                int i11;
                int i12;
                boolean z10;
                if (!this.f57554a) {
                    return false;
                }
                if (!aVar.f57554a) {
                    return true;
                }
                h.m mVar = this.f57556c;
                mVar.getClass();
                h.m mVar2 = aVar.f57556c;
                mVar2.getClass();
                return (this.f57559f == aVar.f57559f && this.f57560g == aVar.f57560g && this.f57561h == aVar.f57561h && (!this.f57562i || !aVar.f57562i || this.f57563j == aVar.f57563j) && (((i10 = this.f57557d) == (i11 = aVar.f57557d) || (i10 != 0 && i11 != 0)) && (((i12 = mVar.f49701n) != 0 || mVar2.f49701n != 0 || (this.f57566m == aVar.f57566m && this.f57567n == aVar.f57567n)) && ((i12 != 1 || mVar2.f49701n != 1 || (this.f57568o == aVar.f57568o && this.f57569p == aVar.f57569p)) && (z10 = this.f57564k) == aVar.f57564k && (!z10 || this.f57565l == aVar.f57565l))))) ? false : true;
            }

            public void b() {
                this.f57555b = false;
                this.f57554a = false;
            }

            public boolean d() {
                if (!this.f57555b) {
                    return false;
                }
                int i10 = this.f57558e;
                return i10 == 7 || i10 == 2;
            }

            public void e(h.m mVar, int i10, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13, int i14, int i15, int i16, int i17, int i18) {
                this.f57556c = mVar;
                this.f57557d = i10;
                this.f57558e = i11;
                this.f57559f = i12;
                this.f57560g = i13;
                this.f57561h = z10;
                this.f57562i = z11;
                this.f57563j = z12;
                this.f57564k = z13;
                this.f57565l = i14;
                this.f57566m = i15;
                this.f57567n = i16;
                this.f57568o = i17;
                this.f57569p = i18;
                this.f57554a = true;
                this.f57555b = true;
            }

            public void f(int i10) {
                this.f57558e = i10;
                this.f57555b = true;
            }

            a(a aVar) {
            }
        }

        public b(a1 a1Var, boolean z10, boolean z11) {
            this.f57533a = a1Var;
            this.f57534b = z10;
            this.f57535c = z11;
            byte[] bArr = new byte[128];
            this.f57539g = bArr;
            this.f57538f = new androidx.media3.container.k(bArr, 0, 0);
            g();
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void d(int i10) {
            long j10 = this.f57549q;
            if (j10 != -9223372036854775807L) {
                long j11 = this.f57542j;
                long j12 = this.f57548p;
                if (j11 == j12) {
                    return;
                }
                int i11 = (int) (j11 - j12);
                this.f57533a.g(j10, this.f57550r ? 1 : 0, i11, i10, null);
            }
        }

        private void h() {
            boolean zD = this.f57534b ? this.f57546n.d() : this.f57551s;
            boolean z10 = this.f57550r;
            int i10 = this.f57541i;
            boolean z11 = true;
            if (i10 != 5 && (!zD || i10 != 1)) {
                z11 = false;
            }
            this.f57550r = z10 | z11;
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x0109  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x010c  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0123  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0129  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0161  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(byte[] bArr, int i10, int i11) {
            boolean z10;
            boolean z11;
            boolean zE;
            boolean z12;
            int i12;
            int i13;
            int i14;
            int iH;
            int i15;
            int iH2;
            if (this.f57543k) {
                int i16 = i11 - i10;
                byte[] bArr2 = this.f57539g;
                int length = bArr2.length;
                int i17 = this.f57540h;
                if (length < i17 + i16) {
                    this.f57539g = Arrays.copyOf(bArr2, (i17 + i16) * 2);
                }
                System.arraycopy(bArr, i10, this.f57539g, this.f57540h, i16);
                int i18 = this.f57540h + i16;
                this.f57540h = i18;
                this.f57538f.j(this.f57539g, 0, i18);
                if (this.f57538f.c(8)) {
                    this.f57538f.l();
                    int iF = this.f57538f.f(2);
                    this.f57538f.m(5);
                    if (this.f57538f.d()) {
                        this.f57538f.i();
                        if (this.f57538f.d()) {
                            int i19 = this.f57538f.i();
                            if (!this.f57535c) {
                                this.f57543k = false;
                                this.f57546n.f(i19);
                                return;
                            }
                            if (this.f57538f.d()) {
                                int i20 = this.f57538f.i();
                                if (this.f57537e.indexOfKey(i20) < 0) {
                                    this.f57543k = false;
                                    return;
                                }
                                h.l lVar = this.f57537e.get(i20);
                                h.m mVar = this.f57536d.get(lVar.f49686b);
                                if (mVar.f49698k) {
                                    if (!this.f57538f.c(2)) {
                                        return;
                                    } else {
                                        this.f57538f.m(2);
                                    }
                                }
                                if (this.f57538f.c(mVar.f49700m)) {
                                    int iF2 = this.f57538f.f(mVar.f49700m);
                                    if (mVar.f49699l) {
                                        z10 = false;
                                        z11 = false;
                                    } else {
                                        if (!this.f57538f.c(1)) {
                                            return;
                                        }
                                        boolean zE2 = this.f57538f.e();
                                        if (zE2) {
                                            if (this.f57538f.c(1)) {
                                                z10 = zE2;
                                                z11 = true;
                                                zE = this.f57538f.e();
                                                z12 = this.f57541i != 5;
                                                if (z12) {
                                                    i12 = 0;
                                                } else if (!this.f57538f.d()) {
                                                    return;
                                                } else {
                                                    i12 = this.f57538f.i();
                                                }
                                                i13 = mVar.f49701n;
                                                if (i13 != 0) {
                                                    if (!this.f57538f.c(mVar.f49702o)) {
                                                        return;
                                                    }
                                                    int iF3 = this.f57538f.f(mVar.f49702o);
                                                    if (lVar.f49687c && !z10) {
                                                        if (this.f57538f.d()) {
                                                            iH = this.f57538f.h();
                                                            i14 = iF3;
                                                            i15 = 0;
                                                            iH2 = i15;
                                                            this.f57546n.e(mVar, iF, i19, iF2, i20, z10, z11, zE, z12, i12, i14, iH, i15, iH2);
                                                            this.f57543k = false;
                                                        }
                                                        return;
                                                    }
                                                    i14 = iF3;
                                                    iH = 0;
                                                } else {
                                                    if (i13 == 1 && !mVar.f49703p) {
                                                        if (this.f57538f.d()) {
                                                            int iH3 = this.f57538f.h();
                                                            if (!lVar.f49687c || z10) {
                                                                i15 = iH3;
                                                                i14 = 0;
                                                                iH = 0;
                                                                iH2 = 0;
                                                            } else {
                                                                if (!this.f57538f.d()) {
                                                                    return;
                                                                }
                                                                iH2 = this.f57538f.h();
                                                                i15 = iH3;
                                                                i14 = 0;
                                                                iH = 0;
                                                            }
                                                            this.f57546n.e(mVar, iF, i19, iF2, i20, z10, z11, zE, z12, i12, i14, iH, i15, iH2);
                                                            this.f57543k = false;
                                                        }
                                                        return;
                                                    }
                                                    i14 = 0;
                                                    iH = 0;
                                                }
                                                i15 = iH;
                                                iH2 = i15;
                                                this.f57546n.e(mVar, iF, i19, iF2, i20, z10, z11, zE, z12, i12, i14, iH, i15, iH2);
                                                this.f57543k = false;
                                            }
                                            return;
                                        }
                                        z10 = zE2;
                                        z11 = false;
                                    }
                                    zE = z11;
                                    if (this.f57541i != 5) {
                                    }
                                    if (z12) {
                                    }
                                    i13 = mVar.f49701n;
                                    if (i13 != 0) {
                                    }
                                    i15 = iH;
                                    iH2 = i15;
                                    this.f57546n.e(mVar, iF, i19, iF2, i20, z10, z11, zE, z12, i12, i14, iH, i15, iH2);
                                    this.f57543k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public boolean b(long j10, int i10, boolean z10) {
            if (this.f57541i == 9 || (this.f57535c && this.f57546n.c(this.f57545m))) {
                if (z10 && this.f57547o) {
                    d(i10 + ((int) (j10 - this.f57542j)));
                }
                this.f57548p = this.f57542j;
                this.f57549q = this.f57544l;
                this.f57550r = false;
                this.f57547o = true;
            }
            h();
            this.f57541i = 24;
            return this.f57550r;
        }

        public boolean c() {
            return this.f57535c;
        }

        public void e(h.l lVar) {
            this.f57537e.append(lVar.f49685a, lVar);
        }

        public void f(h.m mVar) {
            this.f57536d.append(mVar.f49691d, mVar);
        }

        public void g() {
            this.f57543k = false;
            this.f57547o = false;
            this.f57546n.b();
        }

        public void i(long j10, int i10, long j11, boolean z10) {
            this.f57541i = i10;
            this.f57544l = j11;
            this.f57542j = j10;
            this.f57551s = z10;
            if (!this.f57534b || i10 != 1) {
                if (!this.f57535c) {
                    return;
                }
                if (i10 != 5 && i10 != 1 && i10 != 2) {
                    return;
                }
            }
            a aVar = this.f57545m;
            this.f57545m = this.f57546n;
            this.f57546n = aVar;
            aVar.b();
            this.f57540h = 0;
            this.f57543k = true;
        }
    }

    public p(g0 g0Var, boolean z10, boolean z11, String str) {
        this.f57516a = g0Var;
        this.f57517b = z10;
        this.f57518c = z11;
        this.f57519d = str;
    }

    @xc.d({"output", "sampleReader"})
    private void f() {
        this.f57526k.getClass();
        r1.o(this.f57527l);
    }

    @xc.m({"output", "sampleReader"})
    private void g(long j10, int i10, int i11, long j11) {
        if (!this.f57528m || this.f57527l.c()) {
            this.f57520e.b(i11);
            this.f57521f.b(i11);
            if (this.f57528m) {
                if (this.f57520e.c()) {
                    w wVar = this.f57520e;
                    h.m mVarG = androidx.media3.container.h.G(wVar.f57714d, 3, wVar.f57715e);
                    this.f57516a.f(mVarG.f49707t);
                    this.f57527l.f(mVarG);
                    this.f57520e.d();
                } else if (this.f57521f.c()) {
                    w wVar2 = this.f57521f;
                    this.f57527l.e(androidx.media3.container.h.E(wVar2.f57714d, 3, wVar2.f57715e));
                    this.f57521f.d();
                }
            } else if (this.f57520e.c() && this.f57521f.c()) {
                ArrayList arrayList = new ArrayList();
                w wVar3 = this.f57520e;
                arrayList.add(Arrays.copyOf(wVar3.f57714d, wVar3.f57715e));
                w wVar4 = this.f57521f;
                arrayList.add(Arrays.copyOf(wVar4.f57714d, wVar4.f57715e));
                w wVar5 = this.f57520e;
                h.m mVarG2 = androidx.media3.container.h.G(wVar5.f57714d, 3, wVar5.f57715e);
                w wVar6 = this.f57521f;
                h.l lVarE = androidx.media3.container.h.E(wVar6.f57714d, 3, wVar6.f57715e);
                String strG = androidx.media3.common.util.m.g(mVarG2.f49688a, mVarG2.f49689b, mVarG2.f49690c);
                a1 a1Var = this.f57526k;
                m0.b bVar = new m0.b();
                bVar.k0(this.f57525j);
                bVar.X(this.f57519d);
                bVar.A0("video/avc");
                bVar.V(strG);
                bVar.H0(mVarG2.f49693f);
                bVar.i0(mVarG2.f49694g);
                a0.b bVar2 = new a0.b();
                bVar2.d(mVarG2.f49704q);
                bVar2.c(mVarG2.f49705r);
                bVar2.e(mVarG2.f49706s);
                bVar2.g(mVarG2.f49696i + 8);
                bVar2.b(mVarG2.f49697j + 8);
                bVar.W(bVar2.a());
                bVar.v0(mVarG2.f49695h);
                bVar.l0(arrayList);
                bVar.q0(mVarG2.f49707t);
                a1Var.e(bVar.Q());
                this.f57528m = true;
                this.f57516a.f(mVarG2.f49707t);
                this.f57527l.f(mVarG2);
                this.f57527l.e(lVarE);
                this.f57520e.d();
                this.f57521f.d();
            }
        }
        if (this.f57522g.b(i11)) {
            w wVar7 = this.f57522g;
            this.f57531p.h0(this.f57522g.f57714d, androidx.media3.container.h.P(wVar7.f57714d, wVar7.f57715e));
            this.f57531p.j0(4);
            this.f57516a.c(j11, this.f57531p);
        }
        if (this.f57527l.b(j10, i10, this.f57528m)) {
            this.f57530o = false;
        }
    }

    @xc.m({"sampleReader"})
    private void h(byte[] bArr, int i10, int i11) {
        if (!this.f57528m || this.f57527l.c()) {
            this.f57520e.a(bArr, i10, i11);
            this.f57521f.a(bArr, i10, i11);
        }
        this.f57522g.a(bArr, i10, i11);
        this.f57527l.a(bArr, i10, i11);
    }

    @xc.m({"sampleReader"})
    private void i(long j10, int i10, long j11) {
        if (!this.f57528m || this.f57527l.c()) {
            this.f57520e.e(i10);
            this.f57521f.e(i10);
        }
        this.f57522g.e(i10);
        this.f57527l.i(j10, i10, j11, this.f57530o);
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) {
        int i10;
        f();
        int iG = s0Var.g();
        int iJ = s0Var.j();
        byte[] bArrF = s0Var.f();
        this.f57523h += (long) s0Var.a();
        this.f57526k.b(s0Var, s0Var.a());
        while (true) {
            int iF = androidx.media3.container.h.f(bArrF, iG, iJ, this.f57524i);
            if (iF == iJ) {
                h(bArrF, iG, iJ);
                return;
            }
            int iL = androidx.media3.container.h.l(bArrF, iF);
            if (iF <= 0 || bArrF[iF - 1] != 0) {
                i10 = 3;
            } else {
                iF--;
                i10 = 4;
            }
            int i11 = iF;
            int i12 = i10;
            int i13 = i11 - iG;
            if (i13 > 0) {
                h(bArrF, iG, i11);
            }
            int i14 = iJ - i11;
            long j10 = this.f57523h - ((long) i14);
            g(j10, i14, i13 < 0 ? -i13 : 0, this.f57529n);
            i(j10, iL, this.f57529n);
            iG = i11 + i12;
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        this.f57523h = 0L;
        this.f57530o = false;
        this.f57529n = -9223372036854775807L;
        androidx.media3.container.h.c(this.f57524i);
        this.f57520e.d();
        this.f57521f.d();
        this.f57522g.d();
        this.f57516a.b();
        b bVar = this.f57527l;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        this.f57525j = eVar.b();
        a1 a1VarB = uVar.b(eVar.c(), 2);
        this.f57526k = a1VarB;
        this.f57527l = new b(a1VarB, this.f57517b, this.f57518c);
        this.f57516a.d(uVar, eVar);
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        this.f57529n = j10;
        this.f57530o |= (i10 & 2) != 0;
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
        f();
        if (z10) {
            this.f57516a.e();
            g(this.f57523h, 0, 0, this.f57529n);
            i(this.f57523h, 9, this.f57529n);
            g(this.f57523h, 0, 0, this.f57529n);
        }
    }
}
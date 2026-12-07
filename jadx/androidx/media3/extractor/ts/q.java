package androidx.media3.extractor.ts;

import androidx.media3.common.a0;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.container.h;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;
import java.util.Collections;

/* JADX INFO: compiled from: H265Reader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class q implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f57575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f57576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f57577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a1 f57578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f57579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f57580f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f57587m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean[] f57581g = new boolean[3];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f57582h = new w(32, 128);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final w f57583i = new w(33, 128);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w f57584j = new w(34, 128);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w f57585k = new w(39, 128);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final w f57586l = new w(40, 128);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f57588n = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final s0 f57589o = new s0();

    /* JADX INFO: compiled from: H265Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f57590n = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a1 f57591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f57592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f57593c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f57594d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f57595e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f57596f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f57597g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f57598h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f57599i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f57600j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f57601k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f57602l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f57603m;

        public a(a1 a1Var) {
            this.f57591a = a1Var;
        }

        private static boolean b(int i10) {
            return (32 <= i10 && i10 <= 35) || i10 == 39;
        }

        private static boolean c(int i10) {
            return i10 < 32 || i10 == 40;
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
            long j10 = this.f57602l;
            if (j10 != -9223372036854775807L) {
                long j11 = this.f57592b;
                long j12 = this.f57601k;
                if (j11 == j12) {
                    return;
                }
                int i11 = (int) (j11 - j12);
                this.f57591a.g(j10, this.f57603m ? 1 : 0, i11, i10, null);
            }
        }

        public void a(long j10, int i10, boolean z10) {
            if (this.f57600j && this.f57597g) {
                this.f57603m = this.f57593c;
                this.f57600j = false;
            } else if (this.f57598h || this.f57597g) {
                if (z10 && this.f57599i) {
                    d(i10 + ((int) (j10 - this.f57592b)));
                }
                this.f57601k = this.f57592b;
                this.f57602l = this.f57595e;
                this.f57603m = this.f57593c;
                this.f57599i = true;
            }
        }

        public void e(byte[] bArr, int i10, int i11) {
            if (this.f57596f) {
                int i12 = this.f57594d;
                int i13 = (i10 + 2) - i12;
                if (i13 >= i11) {
                    this.f57594d = (i11 - i10) + i12;
                } else {
                    this.f57597g = (bArr[i13] & 128) != 0;
                    this.f57596f = false;
                }
            }
        }

        public void f() {
            this.f57596f = false;
            this.f57597g = false;
            this.f57598h = false;
            this.f57599i = false;
            this.f57600j = false;
        }

        public void g(long j10, int i10, int i11, long j11, boolean z10) {
            this.f57597g = false;
            this.f57598h = false;
            this.f57595e = j11;
            this.f57594d = 0;
            this.f57592b = j10;
            if (!c(i11)) {
                if (this.f57599i && !this.f57600j) {
                    if (z10) {
                        d(i10);
                    }
                    this.f57599i = false;
                }
                if (b(i11)) {
                    this.f57598h = !this.f57600j;
                    this.f57600j = true;
                }
            }
            boolean z11 = i11 >= 16 && i11 <= 21;
            this.f57593c = z11;
            this.f57596f = z11 || i11 <= 9;
        }
    }

    public q(g0 g0Var, String str) {
        this.f57575a = g0Var;
        this.f57576b = str;
    }

    @xc.d({"output", "sampleReader"})
    private void f() {
        this.f57578d.getClass();
        r1.o(this.f57579e);
    }

    @xc.m({"output", "sampleReader"})
    private void g(long j10, int i10, int i11, long j11) {
        this.f57579e.a(j10, i10, this.f57580f);
        if (!this.f57580f) {
            this.f57582h.b(i11);
            this.f57583i.b(i11);
            this.f57584j.b(i11);
            if (this.f57582h.c() && this.f57583i.c() && this.f57584j.c()) {
                androidx.media3.common.m0 m0VarI = i(this.f57577c, this.f57582h, this.f57583i, this.f57584j, this.f57576b);
                this.f57578d.e(m0VarI);
                com.google.common.base.j0.g0(m0VarI.f48330r != -1);
                this.f57575a.f(m0VarI.f48330r);
                this.f57580f = true;
            }
        }
        if (this.f57585k.b(i11)) {
            w wVar = this.f57585k;
            this.f57589o.h0(this.f57585k.f57714d, androidx.media3.container.h.P(wVar.f57714d, wVar.f57715e));
            this.f57589o.l0(5);
            this.f57575a.c(j11, this.f57589o);
        }
        if (this.f57586l.b(i11)) {
            w wVar2 = this.f57586l;
            this.f57589o.h0(this.f57586l.f57714d, androidx.media3.container.h.P(wVar2.f57714d, wVar2.f57715e));
            this.f57589o.l0(5);
            this.f57575a.c(j11, this.f57589o);
        }
    }

    @xc.m({"sampleReader"})
    private void h(byte[] bArr, int i10, int i11) {
        this.f57579e.e(bArr, i10, i11);
        if (!this.f57580f) {
            this.f57582h.a(bArr, i10, i11);
            this.f57583i.a(bArr, i10, i11);
            this.f57584j.a(bArr, i10, i11);
        }
        this.f57585k.a(bArr, i10, i11);
        this.f57586l.a(bArr, i10, i11);
    }

    private static androidx.media3.common.m0 i(@androidx.annotation.q0 String str, w wVar, w wVar2, w wVar3, String str2) {
        int i10 = wVar.f57715e;
        byte[] bArr = new byte[wVar2.f57715e + i10 + wVar3.f57715e];
        System.arraycopy(wVar.f57714d, 0, bArr, 0, i10);
        System.arraycopy(wVar2.f57714d, 0, bArr, wVar.f57715e, wVar2.f57715e);
        System.arraycopy(wVar3.f57714d, 0, bArr, wVar.f57715e + wVar2.f57715e, wVar3.f57715e);
        h.C0433h c0433hY = androidx.media3.container.h.y(wVar2.f57714d, 3, wVar2.f57715e, null);
        h.c cVar = c0433hY.f49661c;
        String strL = cVar != null ? androidx.media3.common.util.m.l(cVar.f49635a, cVar.f49636b, cVar.f49637c, cVar.f49638d, cVar.f49639e, cVar.f49640f) : null;
        m0.b bVar = new m0.b();
        bVar.k0(str);
        bVar.X(str2);
        bVar.A0("video/hevc");
        bVar.V(strL);
        bVar.H0(c0433hY.f49666h);
        bVar.i0(c0433hY.f49667i);
        bVar.c0(c0433hY.f49668j);
        bVar.b0(c0433hY.f49669k);
        a0.b bVar2 = new a0.b();
        bVar2.d(c0433hY.f49672n);
        bVar2.c(c0433hY.f49673o);
        bVar2.e(c0433hY.f49674p);
        bVar2.g(c0433hY.f49663e + 8);
        bVar2.b(c0433hY.f49664f + 8);
        bVar.W(bVar2.a());
        bVar.v0(c0433hY.f49670l);
        bVar.q0(c0433hY.f49671m);
        bVar.r0(c0433hY.f49660b + 1);
        bVar.l0(Collections.singletonList(bArr));
        return bVar.Q();
    }

    @xc.m({"sampleReader"})
    private void j(long j10, int i10, int i11, long j11) {
        this.f57579e.g(j10, i10, i11, j11, this.f57580f);
        if (!this.f57580f) {
            this.f57582h.e(i11);
            this.f57583i.e(i11);
            this.f57584j.e(i11);
        }
        this.f57585k.e(i11);
        this.f57586l.e(i11);
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) {
        int i10;
        f();
        while (s0Var.a() > 0) {
            int iG = s0Var.g();
            int iJ = s0Var.j();
            byte[] bArrF = s0Var.f();
            this.f57587m += (long) s0Var.a();
            this.f57578d.b(s0Var, s0Var.a());
            while (iG < iJ) {
                int iF = androidx.media3.container.h.f(bArrF, iG, iJ, this.f57581g);
                if (iF == iJ) {
                    h(bArrF, iG, iJ);
                    return;
                }
                int iJ2 = androidx.media3.container.h.j(bArrF, iF);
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
                long j10 = this.f57587m - ((long) i14);
                g(j10, i14, i13 < 0 ? -i13 : 0, this.f57588n);
                j(j10, i14, iJ2, this.f57588n);
                iG = i11 + i12;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        this.f57587m = 0L;
        this.f57588n = -9223372036854775807L;
        androidx.media3.container.h.c(this.f57581g);
        this.f57582h.d();
        this.f57583i.d();
        this.f57584j.d();
        this.f57585k.d();
        this.f57586l.d();
        this.f57575a.b();
        a aVar = this.f57579e;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        this.f57577c = eVar.b();
        a1 a1VarB = uVar.b(eVar.c(), 2);
        this.f57578d = a1VarB;
        this.f57579e = new a(a1VarB);
        this.f57575a.d(uVar, eVar);
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        this.f57588n = j10;
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
        f();
        if (z10) {
            this.f57575a.e();
            g(this.f57587m, 0, 0, this.f57588n);
            j(this.f57587m, 0, 48, this.f57588n);
        }
    }
}
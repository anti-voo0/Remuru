package androidx.media3.extractor.ts;

import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: H263Reader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class o implements m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f57473n = 176;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f57474o = 178;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f57475p = 179;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f57476q = 181;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f57477r = 182;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f57478s = 31;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f57479t = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f57481v = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private final p0 f57482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f57483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final s0 f57484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean[] f57485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f57486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final w f57487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f57488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f57489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f57490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a1 f57491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f57492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f57493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f57472m = "H263Reader";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final float[] f57480u = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: compiled from: H263Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f57494f = {0, 0, 1};

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f57495g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f57496h = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f57497i = 2;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f57498j = 3;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final int f57499k = 4;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f57500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f57501b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f57503d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f57504e;

        public a(int i10) {
            this.f57504e = new byte[i10];
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f57500a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f57504e;
                int length = bArr2.length;
                int i13 = this.f57502c;
                if (length < i13 + i12) {
                    this.f57504e = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f57504e, this.f57502c, i12);
                this.f57502c += i12;
            }
        }

        public boolean b(int i10, int i11) {
            int i12 = this.f57501b;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i10 == 179 || i10 == 181) {
                                this.f57502c -= i11;
                                this.f57500a = false;
                                return true;
                            }
                        } else if ((i10 & 240) != 32) {
                            androidx.media3.common.util.c0.n("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            this.f57503d = this.f57502c;
                            this.f57501b = 4;
                        }
                    } else if (i10 > 31) {
                        androidx.media3.common.util.c0.n("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.f57501b = 3;
                    }
                } else if (i10 != 181) {
                    androidx.media3.common.util.c0.n("H263Reader", "Unexpected start code value");
                    c();
                } else {
                    this.f57501b = 2;
                }
            } else if (i10 == 176) {
                this.f57501b = 1;
                this.f57500a = true;
            }
            byte[] bArr = f57494f;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f57500a = false;
            this.f57502c = 0;
            this.f57501b = 0;
        }
    }

    /* JADX INFO: compiled from: H263Reader.java */
    private static final class b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f57505i = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f57506j = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a1 f57507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f57508b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f57509c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f57510d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f57511e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f57512f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f57513g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f57514h;

        public b(a1 a1Var) {
            this.f57507a = a1Var;
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f57509c) {
                int i12 = this.f57512f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f57512f = (i11 - i10) + i12;
                } else {
                    this.f57510d = ((bArr[i13] & 192) >> 6) == 0;
                    this.f57509c = false;
                }
            }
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
        public void b(long j10, int i10, boolean z10) {
            com.google.common.base.j0.g0(this.f57514h != -9223372036854775807L);
            if (this.f57511e == 182 && z10 && this.f57508b) {
                this.f57507a.g(this.f57514h, this.f57510d ? 1 : 0, (int) (j10 - this.f57513g), i10, null);
            }
            if (this.f57511e != 179) {
                this.f57513g = j10;
            }
        }

        public void c(int i10, long j10) {
            this.f57511e = i10;
            this.f57510d = false;
            this.f57508b = i10 == 182 || i10 == 179;
            this.f57509c = i10 == 182;
            this.f57512f = 0;
            this.f57514h = j10;
        }

        public void d() {
            this.f57508b = false;
            this.f57509c = false;
            this.f57510d = false;
            this.f57511e = -1;
        }
    }

    public o(String str) {
        this(null, str);
    }

    private static androidx.media3.common.m0 f(a aVar, int i10, String str, String str2) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f57504e, aVar.f57502c);
        r0 r0Var = new r0(bArrCopyOf, bArrCopyOf.length);
        r0Var.t(i10);
        r0Var.t(4);
        r0Var.r();
        r0Var.s(8);
        if (r0Var.g()) {
            r0Var.s(4);
            r0Var.s(3);
        }
        int iH = r0Var.h(4);
        float f10 = 1.0f;
        if (iH == 15) {
            int iH2 = r0Var.h(8);
            int iH3 = r0Var.h(8);
            if (iH3 == 0) {
                androidx.media3.common.util.c0.n("H263Reader", "Invalid aspect ratio");
            } else {
                f10 = iH2 / iH3;
            }
        } else {
            float[] fArr = f57480u;
            if (iH < fArr.length) {
                f10 = fArr[iH];
            } else {
                androidx.media3.common.util.c0.n("H263Reader", "Invalid aspect ratio");
            }
        }
        if (r0Var.g()) {
            r0Var.s(2);
            r0Var.s(1);
            if (r0Var.g()) {
                r0Var.s(15);
                r0Var.r();
                r0Var.s(15);
                r0Var.r();
                r0Var.s(15);
                r0Var.r();
                r0Var.s(3);
                r0Var.s(11);
                r0Var.r();
                r0Var.s(15);
                r0Var.r();
            }
        }
        if (r0Var.h(2) != 0) {
            androidx.media3.common.util.c0.n("H263Reader", "Unhandled video object layer shape");
        }
        r0Var.r();
        int iH4 = r0Var.h(16);
        r0Var.r();
        if (r0Var.g()) {
            if (iH4 == 0) {
                androidx.media3.common.util.c0.n("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = iH4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                r0Var.s(i11);
            }
        }
        r0Var.r();
        int iH5 = r0Var.h(13);
        r0Var.r();
        int iH6 = r0Var.h(13);
        r0Var.r();
        r0Var.r();
        m0.b bVar = new m0.b();
        bVar.k0(str);
        bVar.X(str2);
        bVar.A0("video/mp4v-es");
        bVar.H0(iH5);
        bVar.i0(iH6);
        bVar.v0(f10);
        bVar.l0(Collections.singletonList(bArrCopyOf));
        return bVar.Q();
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) {
        this.f57488g.getClass();
        this.f57491j.getClass();
        int iG = s0Var.g();
        int iJ = s0Var.j();
        byte[] bArrF = s0Var.f();
        this.f57489h += (long) s0Var.a();
        this.f57491j.b(s0Var, s0Var.a());
        while (true) {
            int iF = androidx.media3.container.h.f(bArrF, iG, iJ, this.f57485d);
            if (iF == iJ) {
                break;
            }
            int i10 = iF + 3;
            int i11 = s0Var.f()[i10] & 255;
            int i12 = iF - iG;
            int i13 = 0;
            if (!this.f57492k) {
                if (i12 > 0) {
                    this.f57486e.a(bArrF, iG, iF);
                }
                if (this.f57486e.b(i11, i12 < 0 ? -i12 : 0)) {
                    a1 a1Var = this.f57491j;
                    a aVar = this.f57486e;
                    int i14 = aVar.f57503d;
                    String str = this.f57490i;
                    str.getClass();
                    a1Var.e(f(aVar, i14, str, this.f57483b));
                    this.f57492k = true;
                }
            }
            this.f57488g.a(bArrF, iG, iF);
            w wVar = this.f57487f;
            if (wVar != null) {
                if (i12 > 0) {
                    wVar.a(bArrF, iG, iF);
                } else {
                    i13 = -i12;
                }
                if (this.f57487f.b(i13)) {
                    w wVar2 = this.f57487f;
                    int iP = androidx.media3.container.h.P(wVar2.f57714d, wVar2.f57715e);
                    s0 s0Var2 = this.f57484c;
                    r1.o(s0Var2);
                    s0Var2.h0(this.f57487f.f57714d, iP);
                    this.f57482a.b(this.f57493l, this.f57484c);
                }
                if (i11 == 178 && s0Var.f()[iF + 2] == 1) {
                    this.f57487f.e(i11);
                }
            }
            int i15 = iJ - iF;
            this.f57488g.b(this.f57489h - ((long) i15), i15, this.f57492k);
            this.f57488g.c(i11, this.f57493l);
            iG = i10;
        }
        if (!this.f57492k) {
            this.f57486e.a(bArrF, iG, iJ);
        }
        this.f57488g.a(bArrF, iG, iJ);
        w wVar3 = this.f57487f;
        if (wVar3 != null) {
            wVar3.a(bArrF, iG, iJ);
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        androidx.media3.container.h.c(this.f57485d);
        this.f57486e.c();
        b bVar = this.f57488g;
        if (bVar != null) {
            bVar.d();
        }
        w wVar = this.f57487f;
        if (wVar != null) {
            wVar.d();
        }
        this.f57489h = 0L;
        this.f57493l = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        this.f57490i = eVar.b();
        a1 a1VarB = uVar.b(eVar.c(), 2);
        this.f57491j = a1VarB;
        this.f57488g = new b(a1VarB);
        p0 p0Var = this.f57482a;
        if (p0Var != null) {
            p0Var.c(uVar, eVar);
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        this.f57493l = j10;
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
        this.f57488g.getClass();
        if (z10) {
            this.f57488g.b(this.f57489h, 0, this.f57492k);
            this.f57488g.d();
        }
    }

    o(@androidx.annotation.q0 p0 p0Var, String str) {
        this.f57482a = p0Var;
        this.f57483b = str;
        this.f57485d = new boolean[4];
        this.f57486e = new a(128);
        this.f57493l = -9223372036854775807L;
        if (p0Var != null) {
            this.f57487f = new w(178, 128);
            this.f57484c = new s0();
        } else {
            this.f57487f = null;
            this.f57484c = null;
        }
    }
}
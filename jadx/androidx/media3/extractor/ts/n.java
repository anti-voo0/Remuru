package androidx.media3.extractor.ts;

import android.util.Pair;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: H262Reader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class n implements m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f57444r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f57445s = 179;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f57446t = 181;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f57447u = 184;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f57448v = 178;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final double[] f57449w = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f57450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a1 f57451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final p0 f57452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f57453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    private final s0 f57454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final w f57455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean[] f57456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f57457h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f57458i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f57459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f57460k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f57461l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f57462m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f57463n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f57464o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f57465p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f57466q;

    /* JADX INFO: compiled from: H262Reader.java */
    private static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final byte[] f57467e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f57468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f57469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f57471d;

        public a(int i10) {
            this.f57471d = new byte[i10];
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f57468a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f57471d;
                int length = bArr2.length;
                int i13 = this.f57469b;
                if (length < i13 + i12) {
                    this.f57471d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f57471d, this.f57469b, i12);
                this.f57469b += i12;
            }
        }

        public boolean b(int i10, int i11) {
            if (this.f57468a) {
                int i12 = this.f57469b - i11;
                this.f57469b = i12;
                if (this.f57470c != 0 || i10 != 181) {
                    this.f57468a = false;
                    return true;
                }
                this.f57470c = i12;
            } else if (i10 == 179) {
                this.f57468a = true;
            }
            byte[] bArr = f57467e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f57468a = false;
            this.f57469b = 0;
            this.f57470c = 0;
        }
    }

    public n(String str) {
        this(null, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Pair<androidx.media3.common.m0, Long> f(a aVar, String str, String str2) {
        float f10;
        int i10;
        float f11;
        int i11;
        long j10;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f57471d, aVar.f57469b);
        int i12 = bArrCopyOf[4] & 255;
        byte b10 = bArrCopyOf[5];
        int i13 = (i12 << 4) | ((b10 & 255) >> 4);
        int i14 = ((b10 & com.google.common.base.c.f81826q) << 8) | (bArrCopyOf[6] & 255);
        int i15 = (bArrCopyOf[7] & 240) >> 4;
        if (i15 == 2) {
            f10 = i14 * 4;
            i10 = i13 * 3;
        } else if (i15 == 3) {
            f10 = i14 * 16;
            i10 = i13 * 9;
        } else {
            if (i15 != 4) {
                f11 = 1.0f;
                m0.b bVar = new m0.b();
                bVar.k0(str);
                bVar.X(str2);
                bVar.A0("video/mpeg2");
                bVar.H0(i13);
                bVar.i0(i14);
                bVar.v0(f11);
                bVar.l0(Collections.singletonList(bArrCopyOf));
                androidx.media3.common.m0 m0VarQ = bVar.Q();
                i11 = (bArrCopyOf[7] & com.google.common.base.c.f81826q) - 1;
                if (i11 < 0) {
                    double[] dArr = f57449w;
                    if (i11 < dArr.length) {
                        double d10 = dArr[i11];
                        byte b11 = bArrCopyOf[aVar.f57470c + 9];
                        int i16 = (b11 & 96) >> 5;
                        int i17 = b11 & com.google.common.base.c.I;
                        if (i16 != i17) {
                            d10 *= (((double) i16) + 1.0d) / ((double) (i17 + 1));
                        }
                        j10 = (long) (1000000.0d / d10);
                    } else {
                        j10 = 0;
                    }
                }
                return Pair.create(m0VarQ, Long.valueOf(j10));
            }
            f10 = i14 * org.objectweb.asm.w.f117675h2;
            i10 = i13 * 100;
        }
        f11 = f10 / i10;
        m0.b bVar2 = new m0.b();
        bVar2.k0(str);
        bVar2.X(str2);
        bVar2.A0("video/mpeg2");
        bVar2.H0(i13);
        bVar2.i0(i14);
        bVar2.v0(f11);
        bVar2.l0(Collections.singletonList(bArrCopyOf));
        androidx.media3.common.m0 m0VarQ2 = bVar2.Q();
        i11 = (bArrCopyOf[7] & com.google.common.base.c.f81826q) - 1;
        if (i11 < 0) {
        }
        return Pair.create(m0VarQ2, Long.valueOf(j10));
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0138  */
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
    @Override // androidx.media3.extractor.ts.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(s0 s0Var) {
        int i10;
        long j10;
        boolean z10;
        int i11;
        this.f57451b.getClass();
        int iG = s0Var.g();
        int iJ = s0Var.j();
        byte[] bArrF = s0Var.f();
        this.f57458i += (long) s0Var.a();
        this.f57451b.b(s0Var, s0Var.a());
        while (true) {
            int iF = androidx.media3.container.h.f(bArrF, iG, iJ, this.f57456g);
            if (iF == iJ) {
                break;
            }
            int i12 = iF + 3;
            int i13 = s0Var.f()[i12] & 255;
            int i14 = iF - iG;
            if (!this.f57460k) {
                if (i14 > 0) {
                    this.f57457h.a(bArrF, iG, iF);
                }
                if (this.f57457h.b(i13, i14 < 0 ? -i14 : 0)) {
                    a aVar = this.f57457h;
                    String str = this.f57450a;
                    str.getClass();
                    Pair<androidx.media3.common.m0, Long> pairF = f(aVar, str, this.f57453d);
                    this.f57451b.e((androidx.media3.common.m0) pairF.first);
                    this.f57461l = ((Long) pairF.second).longValue();
                    this.f57460k = true;
                }
            }
            w wVar = this.f57455f;
            if (wVar != null) {
                if (i14 > 0) {
                    wVar.a(bArrF, iG, iF);
                    i11 = 0;
                } else {
                    i11 = -i14;
                }
                if (this.f57455f.b(i11)) {
                    w wVar2 = this.f57455f;
                    int iP = androidx.media3.container.h.P(wVar2.f57714d, wVar2.f57715e);
                    s0 s0Var2 = this.f57454e;
                    r1.o(s0Var2);
                    s0Var2.h0(this.f57455f.f57714d, iP);
                    this.f57452c.b(this.f57464o, this.f57454e);
                }
                if (i13 == 178 && s0Var.f()[iF + 2] == 1) {
                    this.f57455f.e(i13);
                }
            }
            if (i13 == 0 || i13 == 179) {
                int i15 = iJ - iF;
                if (this.f57466q && this.f57460k) {
                    long j11 = this.f57464o;
                    if (j11 != -9223372036854775807L) {
                        i10 = iJ;
                        this.f57451b.g(j11, this.f57465p ? 1 : 0, ((int) (this.f57458i - this.f57463n)) - i15, i15, null);
                    }
                    if (this.f57459j) {
                        this.f57463n = this.f57458i - ((long) i15);
                        j10 = this.f57462m;
                        if (j10 == -9223372036854775807L) {
                        }
                        this.f57464o = j10;
                        this.f57465p = false;
                        this.f57462m = -9223372036854775807L;
                        z10 = true;
                        this.f57459j = true;
                        this.f57466q = i13 == 0 ? z10 : false;
                    }
                } else {
                    i10 = iJ;
                    if (this.f57459j || this.f57466q) {
                        this.f57463n = this.f57458i - ((long) i15);
                        j10 = this.f57462m;
                        if (j10 == -9223372036854775807L) {
                            long j12 = this.f57464o;
                            j10 = j12 != -9223372036854775807L ? j12 + this.f57461l : -9223372036854775807L;
                        }
                        this.f57464o = j10;
                        this.f57465p = false;
                        this.f57462m = -9223372036854775807L;
                        z10 = true;
                        this.f57459j = true;
                    } else {
                        z10 = true;
                    }
                    this.f57466q = i13 == 0 ? z10 : false;
                }
            } else {
                if (i13 == 184) {
                    this.f57465p = true;
                }
                i10 = iJ;
            }
            iJ = i10;
            iG = i12;
        }
        if (!this.f57460k) {
            this.f57457h.a(bArrF, iG, iJ);
        }
        w wVar3 = this.f57455f;
        if (wVar3 != null) {
            wVar3.a(bArrF, iG, iJ);
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        androidx.media3.container.h.c(this.f57456g);
        this.f57457h.c();
        w wVar = this.f57455f;
        if (wVar != null) {
            wVar.d();
        }
        this.f57458i = 0L;
        this.f57459j = false;
        this.f57462m = -9223372036854775807L;
        this.f57464o = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        this.f57450a = eVar.b();
        this.f57451b = uVar.b(eVar.c(), 2);
        p0 p0Var = this.f57452c;
        if (p0Var != null) {
            p0Var.c(uVar, eVar);
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        this.f57462m = j10;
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
    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
        this.f57451b.getClass();
        if (z10) {
            boolean z11 = this.f57465p;
            this.f57451b.g(this.f57464o, z11 ? 1 : 0, (int) (this.f57458i - this.f57463n), 0, null);
        }
    }

    n(@androidx.annotation.q0 p0 p0Var, String str) {
        this.f57452c = p0Var;
        this.f57453d = str;
        this.f57456g = new boolean[4];
        this.f57457h = new a(128);
        if (p0Var != null) {
            this.f57455f = new w(178, 128);
            this.f57454e = new s0();
        } else {
            this.f57455f = null;
            this.f57454e = null;
        }
        this.f57462m = -9223372036854775807L;
        this.f57464o = -9223372036854775807L;
    }
}
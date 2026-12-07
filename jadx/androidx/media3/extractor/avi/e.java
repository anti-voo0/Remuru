package androidx.media3.extractor.avi;

import androidx.media3.common.util.r1;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t;
import androidx.media3.extractor.t0;
import com.google.common.base.j0;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: ChunkReader.java */
/* JADX INFO: loaded from: classes3.dex */
final class e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f55167o = 512;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f55168p = 1667497984;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f55169q = 1650720768;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f55170r = 1651965952;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f55171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a1 f55172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f55173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f55174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f55175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f55176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f55178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f55179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f55180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f55181k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f55182l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long[] f55183m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f55184n;

    public e(int i10, d dVar, a1 a1Var) {
        this.f55171a = dVar;
        int iC = dVar.c();
        boolean z10 = true;
        if (iC != 1 && iC != 2) {
            z10 = false;
        }
        j0.d(z10);
        this.f55173c = d(i10, iC == 2 ? f55168p : f55170r);
        this.f55175e = dVar.a();
        this.f55172b = a1Var;
        this.f55174d = iC == 2 ? d(i10, f55169q) : -1;
        this.f55182l = -1L;
        this.f55183m = new long[512];
        this.f55184n = new int[512];
        this.f55176f = dVar.f55164e;
    }

    private static int d(int i10, int i11) {
        return (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48) | i11;
    }

    private long e(int i10) {
        return (this.f55175e * ((long) i10)) / ((long) this.f55176f);
    }

    private t0 h(int i10) {
        return new t0(((long) this.f55184n[i10]) * e(1), this.f55183m[i10]);
    }

    public void a() {
        this.f55179i++;
    }

    public void b(long j10, boolean z10) {
        if (this.f55182l == -1) {
            this.f55182l = j10;
        }
        if (z10) {
            if (this.f55181k == this.f55184n.length) {
                long[] jArr = this.f55183m;
                this.f55183m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                int[] iArr = this.f55184n;
                this.f55184n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
            }
            long[] jArr2 = this.f55183m;
            int i10 = this.f55181k;
            jArr2[i10] = j10;
            this.f55184n[i10] = this.f55180j;
            this.f55181k = i10 + 1;
        }
        this.f55180j++;
    }

    public void c() {
        int i10;
        this.f55183m = Arrays.copyOf(this.f55183m, this.f55181k);
        this.f55184n = Arrays.copyOf(this.f55184n, this.f55181k);
        if (!k() || this.f55171a.f55166g == 0 || (i10 = this.f55181k) <= 0) {
            return;
        }
        this.f55176f = i10;
    }

    public long f() {
        return e(this.f55179i);
    }

    public long g() {
        return e(1);
    }

    public s0.a i(long j10) {
        if (this.f55181k == 0) {
            t0 t0Var = new t0(0L, this.f55182l);
            return new s0.a(t0Var, t0Var);
        }
        int iE = (int) (j10 / e(1));
        int iM = r1.m(this.f55184n, iE, true, true);
        if (this.f55184n[iM] == iE) {
            t0 t0VarH = h(iM);
            return new s0.a(t0VarH, t0VarH);
        }
        t0 t0VarH2 = h(iM);
        int i10 = iM + 1;
        return i10 < this.f55183m.length ? new s0.a(t0VarH2, h(i10)) : new s0.a(t0VarH2, t0VarH2);
    }

    public boolean j(int i10) {
        return this.f55173c == i10 || this.f55174d == i10;
    }

    public boolean k() {
        return (this.f55173c & f55170r) == f55170r;
    }

    public boolean l() {
        return Arrays.binarySearch(this.f55184n, this.f55179i) >= 0;
    }

    public boolean m() {
        return (this.f55173c & f55168p) == f55168p;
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
    public boolean n(t tVar) throws IOException {
        int i10 = this.f55178h;
        int iF = i10 - this.f55172b.f(tVar, i10, false);
        this.f55178h = iF;
        boolean z10 = iF == 0;
        if (z10) {
            if (this.f55177g > 0) {
                this.f55172b.g(e(this.f55179i), l() ? 1 : 0, this.f55177g, 0, null);
            }
            a();
        }
        return z10;
    }

    public void o(int i10) {
        this.f55177g = i10;
        this.f55178h = i10;
    }

    public void p(long j10) {
        if (this.f55181k == 0) {
            this.f55179i = 0;
        } else {
            this.f55179i = this.f55184n[r1.n(this.f55183m, j10, true, true)];
        }
    }
}
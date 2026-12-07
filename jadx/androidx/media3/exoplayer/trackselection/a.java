package androidx.media3.exoplayer.trackselection;

import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.o4;
import androidx.media3.common.q4;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.trackselection.v;
import com.google.common.collect.j8;
import com.google.common.collect.k6;
import com.google.common.collect.k8;
import com.google.common.collect.n7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: AdaptiveTrackSelection.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class a extends c {
    private static final String A = "AdaptiveTrackSelection";
    public static final int B = 10000;
    public static final int C = 25000;
    public static final int D = 25000;
    public static final int E = 1279;
    public static final int F = 719;
    public static final float G = 0.7f;
    public static final float H = 0.75f;
    private static final long I = 1000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.d f53884k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f53885l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f53886m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f53887n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f53888o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f53889p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f53890q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f53891r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final k6<C0449a> f53892s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final androidx.media3.common.util.k f53893t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f53894u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f53895v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f53896w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f53897x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @q0
    private androidx.media3.exoplayer.source.chunk.n f53898y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f53899z;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.trackselection.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static final class C0449a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f53900a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f53901b;

        public C0449a(long j10, long j11) {
            this.f53900a = j10;
            this.f53901b = j11;
        }

        public boolean equals(@q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0449a)) {
                return false;
            }
            C0449a c0449a = (C0449a) obj;
            return this.f53900a == c0449a.f53900a && this.f53901b == c0449a.f53901b;
        }

        public int hashCode() {
            return (((int) this.f53900a) * 31) + ((int) this.f53901b);
        }
    }

    /* JADX INFO: compiled from: AdaptiveTrackSelection.java */
    public static class b implements v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f53902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f53903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f53904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f53905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f53906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f53907f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f53908g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final androidx.media3.common.util.k f53909h;

        public b() {
            this(10000, 25000, 25000, 0.7f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
        @Override // androidx.media3.exoplayer.trackselection.v.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final v[] a(v.a[] aVarArr, androidx.media3.exoplayer.upstream.d dVar, s0.b bVar, o4 o4Var) {
            androidx.media3.exoplayer.upstream.d dVar2;
            v vVarB;
            k6 k6VarC = a.C(aVarArr);
            v[] vVarArr = new v[aVarArr.length];
            int i10 = 0;
            while (i10 < aVarArr.length) {
                v.a aVar = aVarArr[i10];
                if (aVar != null) {
                    int[] iArr = aVar.f54045b;
                    if (iArr.length == 0) {
                        dVar2 = dVar;
                    } else {
                        if (iArr.length == 1) {
                            vVarB = new w(aVar.f54044a, iArr[0], aVar.f54046c);
                            dVar2 = dVar;
                        } else {
                            dVar2 = dVar;
                            vVarB = b(aVar.f54044a, iArr, aVar.f54046c, dVar2, (k6) k6VarC.get(i10));
                        }
                        vVarArr[i10] = vVarB;
                    }
                }
                i10++;
                dVar = dVar2;
            }
            return vVarArr;
        }

        protected a b(q4 q4Var, int[] iArr, int i10, androidx.media3.exoplayer.upstream.d dVar, k6<C0449a> k6Var) {
            return new a(q4Var, iArr, i10, dVar, this.f53902a, this.f53903b, this.f53904c, this.f53905d, this.f53906e, this.f53907f, this.f53908g, k6Var, this.f53909h);
        }

        public b(int i10, int i11, int i12, float f10) {
            this(i10, i11, i12, a.E, a.F, f10, 0.75f, androidx.media3.common.util.k.f48919a);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10) {
            this(i10, i11, i12, i13, i14, f10, 0.75f, androidx.media3.common.util.k.f48919a);
        }

        public b(int i10, int i11, int i12, float f10, float f11, androidx.media3.common.util.k kVar) {
            this(i10, i11, i12, a.E, a.F, f10, f11, kVar);
        }

        public b(int i10, int i11, int i12, int i13, int i14, float f10, float f11, androidx.media3.common.util.k kVar) {
            this.f53902a = i10;
            this.f53903b = i11;
            this.f53904c = i12;
            this.f53905d = i13;
            this.f53906e = i14;
            this.f53907f = f10;
            this.f53908g = f11;
            this.f53909h = kVar;
        }
    }

    public a(q4 q4Var, int[] iArr, androidx.media3.exoplayer.upstream.d dVar) {
        this(q4Var, iArr, 0, dVar, 10000L, 25000L, 25000L, E, F, 0.7f, 0.75f, k6.I(), androidx.media3.common.util.k.f48919a);
    }

    private int B(long j10, long j11) {
        long jD = D(j11);
        int i10 = 0;
        for (int i11 = 0; i11 < this.f53916d; i11++) {
            if (j10 == Long.MIN_VALUE || !b(i11, j10)) {
                m0 m0VarQ = q(i11);
                if (A(m0VarQ, m0VarQ.f48322j, jD)) {
                    return i11;
                }
                i10 = i11;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static k6<k6<C0449a>> C(v.a[] aVarArr) {
        ArrayList arrayList = new ArrayList();
        for (v.a aVar : aVarArr) {
            if (aVar == null || aVar.f54045b.length <= 1) {
                arrayList.add(null);
            } else {
                k6.a aVarS = k6.s();
                aVarS.j(new C0449a(0L, 0L));
                arrayList.add(aVarS);
            }
        }
        long[][] jArrH = H(aVarArr);
        int[] iArr = new int[jArrH.length];
        long[] jArr = new long[jArrH.length];
        for (int i10 = 0; i10 < jArrH.length; i10++) {
            long[] jArr2 = jArrH[i10];
            jArr[i10] = jArr2.length == 0 ? 0L : jArr2[0];
        }
        z(arrayList, jArr);
        k6<Integer> k6VarI = I(jArrH);
        for (int i11 = 0; i11 < k6VarI.size(); i11++) {
            int iIntValue = k6VarI.get(i11).intValue();
            int i12 = iArr[iIntValue] + 1;
            iArr[iIntValue] = i12;
            jArr[iIntValue] = jArrH[iIntValue][i12];
            z(arrayList, jArr);
        }
        for (int i13 = 0; i13 < aVarArr.length; i13++) {
            if (arrayList.get(i13) != null) {
                jArr[i13] = jArr[i13] * 2;
            }
        }
        z(arrayList, jArr);
        k6.a aVar2 = new k6.a();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            k6.a aVar3 = (k6.a) arrayList.get(i14);
            aVar2.j(aVar3 == null ? k6.I() : aVar3.e());
        }
        return aVar2.e();
    }

    private long D(long j10) {
        long J = J(j10);
        if (this.f53892s.isEmpty()) {
            return J;
        }
        int i10 = 1;
        while (i10 < this.f53892s.size() - 1 && this.f53892s.get(i10).f53900a < J) {
            i10++;
        }
        C0449a c0449a = this.f53892s.get(i10 - 1);
        C0449a c0449a2 = this.f53892s.get(i10);
        long j11 = c0449a.f53900a;
        float f10 = (J - j11) / (c0449a2.f53900a - j11);
        return c0449a.f53901b + ((long) (f10 * (c0449a2.f53901b - r2)));
    }

    private long E(List<? extends androidx.media3.exoplayer.source.chunk.n> list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        androidx.media3.exoplayer.source.chunk.n nVar = (androidx.media3.exoplayer.source.chunk.n) n7.w(list);
        long j10 = nVar.f53062g;
        if (j10 != -9223372036854775807L) {
            long j11 = nVar.f53063h;
            if (j11 != -9223372036854775807L) {
                return j11 - j10;
            }
        }
        return -9223372036854775807L;
    }

    private long G(androidx.media3.exoplayer.source.chunk.o[] oVarArr, List<? extends androidx.media3.exoplayer.source.chunk.n> list) {
        int i10 = this.f53895v;
        if (i10 < oVarArr.length && oVarArr[i10].next()) {
            androidx.media3.exoplayer.source.chunk.o oVar = oVarArr[this.f53895v];
            return oVar.a() - oVar.c();
        }
        for (androidx.media3.exoplayer.source.chunk.o oVar2 : oVarArr) {
            if (oVar2.next()) {
                return oVar2.a() - oVar2.c();
            }
        }
        return E(list);
    }

    private static long[][] H(v.a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            v.a aVar = aVarArr[i10];
            if (aVar == null) {
                jArr[i10] = new long[0];
            } else {
                jArr[i10] = new long[aVar.f54045b.length];
                int i11 = 0;
                while (true) {
                    int[] iArr = aVar.f54045b;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    long j10 = aVar.f54044a.c(iArr[i11]).f48322j;
                    long[] jArr2 = jArr[i10];
                    if (j10 == -1) {
                        j10 = 0;
                    }
                    jArr2[i11] = j10;
                    i11++;
                }
                Arrays.sort(jArr[i10]);
            }
        }
        return jArr;
    }

    private static k6<Integer> I(long[][] jArr) {
        j8 j8VarA = k8.h().b(2).a();
        for (int i10 = 0; i10 < jArr.length; i10++) {
            long[] jArr2 = jArr[i10];
            if (jArr2.length > 1) {
                int length = jArr2.length;
                double[] dArr = new double[length];
                int i11 = 0;
                while (true) {
                    long[] jArr3 = jArr[i10];
                    double dLog = 0.0d;
                    if (i11 >= jArr3.length) {
                        break;
                    }
                    long j10 = jArr3[i11];
                    if (j10 != -1) {
                        dLog = Math.log(j10);
                    }
                    dArr[i11] = dLog;
                    i11++;
                }
                int i12 = length - 1;
                double d10 = dArr[i12] - dArr[0];
                int i13 = 0;
                while (i13 < i12) {
                    double d11 = dArr[i13];
                    i13++;
                    j8VarA.put(Double.valueOf(d10 == 0.0d ? 1.0d : (((d11 + dArr[i13]) * 0.5d) - dArr[0]) / d10), Integer.valueOf(i10));
                }
            }
        }
        return k6.z(j8VarA.values());
    }

    private long J(long j10) {
        long jD = this.f53884k.d();
        this.f53899z = jD;
        long j11 = (long) (jD * this.f53890q);
        long jB = this.f53884k.b();
        if (jB == -9223372036854775807L || j10 == -9223372036854775807L) {
            return (long) (j11 / this.f53894u);
        }
        float f10 = j10;
        return (long) ((j11 * Math.max((f10 / this.f53894u) - jB, 0.0f)) / f10);
    }

    private long K(long j10, long j11) {
        if (j10 == -9223372036854775807L) {
            return this.f53885l;
        }
        if (j11 != -9223372036854775807L) {
            j10 -= j11;
        }
        return Math.min((long) (j10 * this.f53891r), this.f53885l);
    }

    private static void z(List<k6.a<C0449a>> list, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            k6.a<C0449a> aVar = list.get(i10);
            if (aVar != null) {
                aVar.j(new C0449a(j10, jArr[i10]));
            }
        }
    }

    protected boolean A(m0 m0Var, int i10, long j10) {
        return ((long) i10) <= j10;
    }

    protected long F() {
        return this.f53887n;
    }

    protected boolean L(long j10, List<? extends androidx.media3.exoplayer.source.chunk.n> list) {
        long j11 = this.f53897x;
        if (j11 == -9223372036854775807L || j10 - j11 >= 1000) {
            return true;
        }
        return (list.isEmpty() || ((androidx.media3.exoplayer.source.chunk.n) n7.w(list)).equals(this.f53898y)) ? false : true;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public long a() {
        return this.f53899z;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int c() {
        return this.f53895v;
    }

    @Override // androidx.media3.exoplayer.trackselection.c, androidx.media3.exoplayer.trackselection.v
    @androidx.annotation.i
    public void e() {
        this.f53898y = null;
    }

    @Override // androidx.media3.exoplayer.trackselection.c, androidx.media3.exoplayer.trackselection.v
    @androidx.annotation.i
    public void k() {
        this.f53897x = -9223372036854775807L;
        this.f53898y = null;
    }

    @Override // androidx.media3.exoplayer.trackselection.c, androidx.media3.exoplayer.trackselection.v
    public int l(long j10, List<? extends androidx.media3.exoplayer.source.chunk.n> list) {
        int i10;
        int i11;
        long jElapsedRealtime = this.f53893t.elapsedRealtime();
        if (!L(jElapsedRealtime, list)) {
            return list.size();
        }
        this.f53897x = jElapsedRealtime;
        this.f53898y = list.isEmpty() ? null : (androidx.media3.exoplayer.source.chunk.n) n7.w(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jM0 = r1.M0(list.get(size - 1).f53062g - j10, this.f53894u);
        long jF = F();
        if (jM0 >= jF) {
            m0 m0VarQ = q(B(jElapsedRealtime, E(list)));
            for (int i12 = 0; i12 < size; i12++) {
                androidx.media3.exoplayer.source.chunk.n nVar = list.get(i12);
                m0 m0Var = nVar.f53059d;
                if (r1.M0(nVar.f53062g - j10, this.f53894u) >= jF && m0Var.f48322j < m0VarQ.f48322j && (i10 = m0Var.f48336x) != -1 && i10 <= this.f53889p && (i11 = m0Var.f48335w) != -1 && i11 <= this.f53888o && i10 < m0VarQ.f48336x) {
                    return i12;
                }
            }
        }
        return size;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public void r(long j10, long j11, long j12, List<? extends androidx.media3.exoplayer.source.chunk.n> list, androidx.media3.exoplayer.source.chunk.o[] oVarArr) {
        long jElapsedRealtime = this.f53893t.elapsedRealtime();
        long jG = G(oVarArr, list);
        int i10 = this.f53896w;
        if (i10 == 0) {
            this.f53896w = 1;
            this.f53895v = B(jElapsedRealtime, jG);
            return;
        }
        int i11 = this.f53895v;
        int iP = list.isEmpty() ? -1 : p(((androidx.media3.exoplayer.source.chunk.n) n7.w(list)).f53059d);
        if (iP != -1) {
            i10 = ((androidx.media3.exoplayer.source.chunk.n) n7.w(list)).f53060e;
            i11 = iP;
        }
        int iB = B(jElapsedRealtime, jG);
        if (iB != i11 && !b(i11, jElapsedRealtime)) {
            m0 m0VarQ = q(i11);
            m0 m0VarQ2 = q(iB);
            long jK = K(j12, jG);
            int i12 = m0VarQ2.f48322j;
            int i13 = m0VarQ.f48322j;
            if ((i12 > i13 && j11 < jK) || (i12 < i13 && j11 >= this.f53886m)) {
                iB = i11;
            }
        }
        if (iB != i11) {
            i10 = 3;
        }
        this.f53896w = i10;
        this.f53895v = iB;
    }

    @Override // androidx.media3.exoplayer.trackselection.c, androidx.media3.exoplayer.trackselection.v
    public void s(float f10) {
        this.f53894u = f10;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    @q0
    public Object t() {
        return null;
    }

    @Override // androidx.media3.exoplayer.trackselection.v
    public int v() {
        return this.f53896w;
    }

    protected a(q4 q4Var, int[] iArr, int i10, androidx.media3.exoplayer.upstream.d dVar, long j10, long j11, long j12, int i11, int i12, float f10, float f11, List<C0449a> list, androidx.media3.common.util.k kVar) {
        long j13;
        super(q4Var, iArr, i10);
        if (j12 < j10) {
            androidx.media3.common.util.c0.n("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j13 = j10;
        } else {
            j13 = j12;
        }
        this.f53884k = dVar;
        this.f53885l = j10 * 1000;
        this.f53886m = j11 * 1000;
        this.f53887n = j13 * 1000;
        this.f53888o = i11;
        this.f53889p = i12;
        this.f53890q = f10;
        this.f53891r = f11;
        this.f53892s = k6.z(list);
        this.f53893t = kVar;
        this.f53894u = 1.0f;
        this.f53896w = 0;
        this.f53897x = -9223372036854775807L;
        this.f53899z = -2147483647L;
    }
}
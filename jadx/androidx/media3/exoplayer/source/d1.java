package androidx.media3.exoplayer.source;

import androidx.media3.common.StreamKey;
import androidx.media3.common.m0;
import androidx.media3.common.q4;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.w3;
import com.google.common.collect.k6;
import com.google.common.collect.w7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: compiled from: MergingMediaPeriod.java */
/* JADX INFO: loaded from: classes3.dex */
final class d1 implements r0, r0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0[] f53151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean[] f53152b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f53154d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private r0.a f53157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private f2 f53158h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private r1 f53160j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayList<r0> f53155e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap<q4, q4> f53156f = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap<q1, Integer> f53153c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r0[] f53159i = new r0[0];

    /* JADX INFO: compiled from: MergingMediaPeriod.java */
    private static final class a extends androidx.media3.exoplayer.trackselection.x {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final q4 f53161d;

        public a(androidx.media3.exoplayer.trackselection.v vVar, q4 q4Var) {
            super(vVar);
            this.f53161d = q4Var;
        }

        @Override // androidx.media3.exoplayer.trackselection.x
        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (super.equals(obj) && (obj instanceof a)) {
                return this.f53161d.equals(((a) obj).f53161d);
            }
            return false;
        }

        @Override // androidx.media3.exoplayer.trackselection.x
        public int hashCode() {
            return this.f53161d.hashCode() + (super.hashCode() * 31);
        }

        @Override // androidx.media3.exoplayer.trackselection.x, androidx.media3.exoplayer.trackselection.b0
        public q4 i() {
            return this.f53161d;
        }

        @Override // androidx.media3.exoplayer.trackselection.x, androidx.media3.exoplayer.trackselection.v
        public androidx.media3.common.m0 n() {
            return this.f53161d.c(w().m());
        }

        @Override // androidx.media3.exoplayer.trackselection.x, androidx.media3.exoplayer.trackselection.b0
        public int p(androidx.media3.common.m0 m0Var) {
            return w().h(this.f53161d.d(m0Var));
        }

        @Override // androidx.media3.exoplayer.trackselection.x, androidx.media3.exoplayer.trackselection.b0
        public androidx.media3.common.m0 q(int i10) {
            return this.f53161d.c(w().d(i10));
        }
    }

    public d1(h hVar, long[] jArr, r0... r0VarArr) {
        this.f53154d = hVar;
        this.f53151a = r0VarArr;
        this.f53160j = hVar.a();
        this.f53152b = new boolean[r0VarArr.length];
        for (int i10 = 0; i10 < r0VarArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f53152b[i10] = true;
                this.f53151a[i10] = new a2(r0VarArr[i10], j10);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean a() {
        return this.f53160j.a();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long c(long j10, o5 o5Var) {
        r0[] r0VarArr = this.f53159i;
        return (r0VarArr.length > 0 ? r0VarArr[0] : this.f53151a[0]).c(j10, o5Var);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long d() {
        return this.f53160j.d();
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public void e(long j10) {
        this.f53160j.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean f(w3 w3Var) {
        if (this.f53155e.isEmpty()) {
            return this.f53160j.f(w3Var);
        }
        int size = this.f53155e.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f53155e.get(i10).f(w3Var);
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long g() {
        return this.f53160j.g();
    }

    @Override // androidx.media3.exoplayer.source.r0.a
    public void h(r0 r0Var) {
        this.f53155e.remove(r0Var);
        if (!this.f53155e.isEmpty()) {
            return;
        }
        int i10 = 0;
        for (r0 r0Var2 : this.f53151a) {
            i10 += r0Var2.p().f53199a;
        }
        q4[] q4VarArr = new q4[i10];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            r0[] r0VarArr = this.f53151a;
            if (i11 >= r0VarArr.length) {
                this.f53158h = new f2(q4VarArr);
                r0.a aVar = this.f53157g;
                aVar.getClass();
                aVar.h(this);
                return;
            }
            f2 f2VarP = r0VarArr[i11].p();
            int i13 = f2VarP.f53199a;
            int i14 = 0;
            while (i14 < i13) {
                q4 q4VarC = f2VarP.c(i14);
                androidx.media3.common.m0[] m0VarArr = new androidx.media3.common.m0[q4VarC.f48570a];
                for (int i15 = 0; i15 < q4VarC.f48570a; i15++) {
                    androidx.media3.common.m0 m0VarC = q4VarC.c(i15);
                    m0.b bVarB = m0VarC.b();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i11);
                    sb2.append(":");
                    String str = m0VarC.f48313a;
                    if (str == null) {
                        str = "";
                    }
                    sb2.append(str);
                    bVarB.k0(sb2.toString());
                    if (m0VarC.f48326n != null) {
                        bVarB.w0(i11 + ":" + m0VarC.f48326n);
                    }
                    m0VarArr[i15] = bVarB.Q();
                }
                q4 q4Var = new q4(i11 + ":" + q4VarC.f48571b, m0VarArr);
                this.f53156f.put(q4Var, q4VarC);
                q4VarArr[i12] = q4Var;
                i14++;
                i12++;
            }
            i11++;
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public List i(List list) {
        return k6.I();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long j(long j10) {
        long j11 = this.f53159i[0].j(j10);
        int i10 = 1;
        while (true) {
            r0[] r0VarArr = this.f53159i;
            if (i10 >= r0VarArr.length) {
                return j11;
            }
            if (r0VarArr[i10].j(j11) != j11) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long k() {
        long j10 = -9223372036854775807L;
        for (r0 r0Var : this.f53159i) {
            long jK = r0Var.k();
            if (jK == -9223372036854775807L) {
                if (j10 != -9223372036854775807L && r0Var.j(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == -9223372036854775807L) {
                for (r0 r0Var2 : this.f53159i) {
                    if (r0Var2 == r0Var) {
                        break;
                    }
                    if (r0Var2.j(jK) != jK) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j10 = jK;
            } else if (jK != j10) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long l(long j10) {
        boolean z10 = true;
        for (r0 r0Var : this.f53151a) {
            z10 &= r0Var.l(j10) == j10;
        }
        if (z10) {
            return j10;
        }
        return Long.MIN_VALUE;
    }

    public r0 n(int i10) {
        return this.f53152b[i10] ? ((a2) this.f53151a[i10]).b() : this.f53151a[i10];
    }

    public k6<StreamKey> o(List<androidx.media3.exoplayer.trackselection.v> list) {
        return k6.I();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public f2 p() {
        f2 f2Var = this.f53158h;
        f2Var.getClass();
        return f2Var;
    }

    @Override // androidx.media3.exoplayer.source.r1.a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void m(r0 r0Var) {
        r0.a aVar = this.f53157g;
        aVar.getClass();
        aVar.m(this);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long s(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
        int[] iArr = new int[vVarArr.length];
        int[] iArr2 = new int[vVarArr.length];
        int i10 = 0;
        for (int i11 = 0; i11 < vVarArr.length; i11++) {
            q1 q1Var = q1VarArr[i11];
            Integer num = q1Var == null ? null : this.f53153c.get(q1Var);
            iArr[i11] = num == null ? -1 : num.intValue();
            androidx.media3.exoplayer.trackselection.v vVar = vVarArr[i11];
            if (vVar != null) {
                String str = vVar.i().f48571b;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i11] = -1;
            }
        }
        this.f53153c.clear();
        int length = vVarArr.length;
        q1[] q1VarArr2 = new q1[length];
        q1[] q1VarArr3 = new q1[vVarArr.length];
        androidx.media3.exoplayer.trackselection.v[] vVarArr2 = new androidx.media3.exoplayer.trackselection.v[vVarArr.length];
        ArrayList arrayList = new ArrayList(this.f53151a.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < this.f53151a.length) {
            for (int i13 = i10; i13 < vVarArr.length; i13++) {
                q1VarArr3[i13] = iArr[i13] == i12 ? q1VarArr[i13] : null;
                if (iArr2[i13] == i12) {
                    androidx.media3.exoplayer.trackselection.v vVar2 = vVarArr[i13];
                    vVar2.getClass();
                    q4 q4Var = this.f53156f.get(vVar2.i());
                    q4Var.getClass();
                    vVarArr2[i13] = new a(vVar2, q4Var);
                } else {
                    vVarArr2[i13] = null;
                }
            }
            int i14 = i12;
            long jS = this.f53151a[i12].s(vVarArr2, zArr, q1VarArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = jS;
            } else if (jS != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < vVarArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    q1 q1Var2 = q1VarArr3[i15];
                    q1Var2.getClass();
                    q1VarArr2[i15] = q1VarArr3[i15];
                    this.f53153c.put(q1Var2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    com.google.common.base.j0.g0(q1VarArr3[i15] == null);
                }
            }
            if (z10) {
                arrayList.add(this.f53151a[i14]);
            }
            i12 = i14 + 1;
            i10 = 0;
        }
        int i16 = i10;
        System.arraycopy(q1VarArr2, i16, q1VarArr, i16, length);
        this.f53159i = (r0[]) arrayList.toArray(new r0[i16]);
        this.f53160j = this.f53154d.c(arrayList, w7.D(arrayList, new c1()));
        return j11;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void u() throws IOException {
        for (r0 r0Var : this.f53151a) {
            r0Var.u();
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void v(r0.a aVar, long j10) {
        this.f53157g = aVar;
        Collections.addAll(this.f53155e, this.f53151a);
        for (r0 r0Var : this.f53151a) {
            r0Var.v(this, j10);
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void x(long j10, boolean z10) {
        for (r0 r0Var : this.f53159i) {
            r0Var.x(j10, z10);
        }
    }
}
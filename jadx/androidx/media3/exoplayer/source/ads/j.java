package androidx.media3.exoplayer.source.ads;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.media3.common.StreamKey;
import androidx.media3.common.b;
import androidx.media3.common.m0;
import androidx.media3.common.o4;
import androidx.media3.common.q4;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.z0;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.drm.n0;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.a0;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.c0;
import androidx.media3.exoplayer.source.f2;
import androidx.media3.exoplayer.source.g0;
import androidx.media3.exoplayer.source.q1;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.source.u;
import androidx.media3.exoplayer.trackselection.v;
import androidx.media3.exoplayer.w3;
import com.google.common.base.j0;
import com.google.common.collect.m6;
import com.google.common.collect.mb;
import com.google.common.collect.n7;
import com.google.common.collect.s;
import com.google.common.collect.v7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: ServerSideAdInsertionMediaSource.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class j extends androidx.media3.exoplayer.source.a implements s0.c, a1, q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final s0 f52973h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private final a f52977l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @q0
    @b0("this")
    private Handler f52978m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private e f52979n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final v7<Pair<Long, Object>, e> f52974i = s.I();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m6<Object, androidx.media3.common.b> f52980o = m6.r();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a1.a f52975j = a0(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final q.a f52976k = U(null);

    /* JADX INFO: compiled from: ServerSideAdInsertionMediaSource.java */
    public interface a {
        boolean a(o4 o4Var);
    }

    /* JADX INFO: compiled from: ServerSideAdInsertionMediaSource.java */
    @m1
    static final class b implements r0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f52981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s0.b f52982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a1.a f52983c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final q.a f52984d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public r0.a f52985e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f52986f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean[] f52987g = new boolean[0];

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f52988h;

        public b(e eVar, s0.b bVar, a1.a aVar, q.a aVar2) {
            this.f52981a = eVar;
            this.f52982b = bVar;
            this.f52983c = aVar;
            this.f52984d = aVar2;
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public boolean a() {
            return this.f52981a.s(this);
        }

        public void b() {
            r0.a aVar = this.f52985e;
            if (aVar != null) {
                aVar.h(this);
            }
            this.f52988h = true;
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long c(long j10, o5 o5Var) {
            return this.f52981a.j(this, j10, o5Var);
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public long d() {
            return this.f52981a.k(this);
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public void e(long j10) {
            this.f52981a.F(this, j10);
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public boolean f(w3 w3Var) {
            return this.f52981a.f(this, w3Var);
        }

        @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
        public long g() {
            return this.f52981a.o(this);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public List<StreamKey> i(List<v> list) {
            return this.f52981a.p(list);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long j(long j10) {
            return this.f52981a.I(this, j10);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long k() {
            return this.f52981a.E(this);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long l(long j10) {
            return Long.MIN_VALUE;
        }

        @Override // androidx.media3.exoplayer.source.r0
        public f2 p() {
            return this.f52981a.r();
        }

        @Override // androidx.media3.exoplayer.source.r0
        public long s(v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
            if (this.f52987g.length == 0) {
                this.f52987g = new boolean[q1VarArr.length];
            }
            return this.f52981a.J(this, vVarArr, zArr, q1VarArr, zArr2, j10);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public void u() throws IOException {
            this.f52981a.x();
        }

        @Override // androidx.media3.exoplayer.source.r0
        public void v(r0.a aVar, long j10) {
            this.f52985e = aVar;
            this.f52981a.C(this, j10);
        }

        @Override // androidx.media3.exoplayer.source.r0
        public void x(long j10, boolean z10) {
            this.f52981a.g(this, j10, z10);
        }
    }

    /* JADX INFO: compiled from: ServerSideAdInsertionMediaSource.java */
    private static final class c implements q1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f52989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f52990b;

        public c(b bVar, int i10) {
            this.f52989a = bVar;
            this.f52990b = i10;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public void b() throws IOException {
            this.f52989a.f52981a.w(this.f52990b);
        }

        @Override // androidx.media3.exoplayer.source.q1
        public boolean isReady() {
            return this.f52989a.f52981a.t(this.f52990b);
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            b bVar = this.f52989a;
            return bVar.f52981a.D(bVar, this.f52990b, s3Var, decoderInputBuffer, i10);
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int r(long j10) {
            b bVar = this.f52989a;
            return bVar.f52981a.K(bVar, this.f52990b, j10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ServerSideAdInsertionMediaSource.java */
    static final class d extends a0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final m6<Object, androidx.media3.common.b> f52991f;

        public d(o4 o4Var, m6<Object, androidx.media3.common.b> m6Var) {
            super(o4Var);
            j0.g0(o4Var.y() == 1);
            o4.b bVar = new o4.b();
            for (int i10 = 0; i10 < o4Var.p(); i10++) {
                o4Var.n(i10, bVar, true);
                Object obj = bVar.f48500b;
                obj.getClass();
                j0.g0(m6Var.containsKey(obj));
            }
            this.f52991f = m6Var;
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public o4.b n(int i10, o4.b bVar, boolean z10) {
            super.n(i10, bVar, true);
            androidx.media3.common.b bVar2 = this.f52991f.get(bVar.f48500b);
            bVar2.getClass();
            long j10 = bVar.f48502d;
            long jF = j10 == -9223372036854775807L ? bVar2.f47794d : k.f(j10, -1, bVar2);
            o4.b bVar3 = new o4.b();
            long jF2 = 0;
            for (int i11 = 0; i11 < i10 + 1; i11++) {
                this.f52912e.n(i11, bVar3, true);
                androidx.media3.common.b bVar4 = this.f52991f.get(bVar3.f48500b);
                bVar4.getClass();
                if (i11 == 0) {
                    jF2 = -k.f(-bVar3.f48503e, -1, bVar4);
                }
                if (i11 != i10) {
                    jF2 = k.f(bVar3.f48502d, -1, bVar4) + jF2;
                }
            }
            bVar.x(bVar.f48499a, bVar.f48500b, bVar.f48501c, jF, jF2, bVar2, bVar.f48504f);
            return bVar;
        }

        @Override // androidx.media3.exoplayer.source.a0, androidx.media3.common.o4
        public o4.d x(int i10, o4.d dVar, long j10) {
            super.x(i10, dVar, j10);
            o4.b bVar = new o4.b();
            n(dVar.f48533n, bVar, true);
            Object obj = bVar.f48500b;
            obj.getClass();
            androidx.media3.common.b bVar2 = this.f52991f.get(obj);
            bVar2.getClass();
            long jF = k.f(dVar.f48535p, -1, bVar2);
            if (dVar.f48532m == -9223372036854775807L) {
                long j11 = bVar2.f47794d;
                if (j11 != -9223372036854775807L) {
                    dVar.f48532m = j11 - jF;
                }
            } else {
                o4.b bVarN = super.n(dVar.f48534o, bVar, true);
                long j12 = bVarN.f48503e;
                androidx.media3.common.b bVar3 = this.f52991f.get(bVarN.f48500b);
                bVar3.getClass();
                n(dVar.f48534o, bVar, false);
                dVar.f48532m = bVar.f48503e + k.f(dVar.f48532m - j12, -1, bVar3);
            }
            dVar.f48535p = jF;
            return dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ServerSideAdInsertionMediaSource.java */
    static final class e implements r0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r0 f52992a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Object f52995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.media3.common.b f52996e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        private b f52997f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f52998g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f52999h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<b> f52993b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<Long, Pair<c0, g0>> f52994c = new HashMap();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public v[] f53000i = new v[0];

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public q1[] f53001j = new q1[0];

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public g0[] f53002k = new g0[0];

        public e(r0 r0Var, Object obj, androidx.media3.common.b bVar) {
            this.f52992a = r0Var;
            this.f52995d = obj;
            this.f52996e = bVar;
        }

        private int i(g0 g0Var) {
            String str;
            if (g0Var.f53208c == null) {
                return -1;
            }
            int i10 = 0;
            loop0: while (true) {
                v[] vVarArr = this.f53000i;
                if (i10 >= vVarArr.length) {
                    return -1;
                }
                v vVar = vVarArr[i10];
                if (vVar != null) {
                    q4 q4VarI = vVar.i();
                    boolean z10 = g0Var.f53207b == 0 && q4VarI.equals(this.f52992a.p().c(0));
                    for (int i11 = 0; i11 < q4VarI.f48570a; i11++) {
                        m0 m0VarC = q4VarI.c(i11);
                        if (m0VarC.equals(g0Var.f53208c) || (z10 && (str = m0VarC.f48313a) != null && str.equals(g0Var.f53208c.f48313a))) {
                            break loop0;
                        }
                    }
                }
                i10++;
            }
            return i10;
        }

        private long n(b bVar, long j10) {
            if (j10 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            long jD = k.d(j10, bVar.f52982b, this.f52996e);
            if (jD >= j.A0(bVar, this.f52996e)) {
                return Long.MIN_VALUE;
            }
            return jD;
        }

        private long q(b bVar, long j10) {
            long j11 = bVar.f52986f;
            return j10 < j11 ? k.g(j11, bVar.f52982b, this.f52996e) - (bVar.f52986f - j10) : k.g(j10, bVar.f52982b, this.f52996e);
        }

        private void v(b bVar, int i10) {
            g0 g0Var;
            boolean[] zArr = bVar.f52987g;
            if (zArr[i10] || (g0Var = this.f53002k[i10]) == null) {
                return;
            }
            zArr[i10] = true;
            bVar.f52983c.k(j.y0(bVar, g0Var, this.f52996e));
        }

        public void A(c0 c0Var) {
            this.f52994c.remove(Long.valueOf(c0Var.f53015a));
        }

        public void B(c0 c0Var, g0 g0Var) {
            this.f52994c.put(Long.valueOf(c0Var.f53015a), Pair.create(c0Var, g0Var));
        }

        public void C(b bVar, long j10) {
            bVar.f52986f = j10;
            if (this.f52998g) {
                if (this.f52999h) {
                    bVar.b();
                }
            } else {
                this.f52998g = true;
                this.f52992a.v(this, k.g(j10, bVar.f52982b, this.f52996e));
            }
        }

        public int D(b bVar, int i10, s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i11) {
            long jK = k(bVar);
            q1 q1Var = this.f53001j[i10];
            r1.o(q1Var);
            int iO = q1Var.o(s3Var, decoderInputBuffer, i11 | 5);
            long jN = n(bVar, decoderInputBuffer.f50214f);
            if ((iO == -4 && jN == Long.MIN_VALUE) || (iO == -3 && jK == Long.MIN_VALUE && !decoderInputBuffer.f50213e)) {
                v(bVar, i10);
                decoderInputBuffer.f();
                decoderInputBuffer.e(4);
                return -4;
            }
            if (iO == -4) {
                v(bVar, i10);
                this.f53001j[i10].o(s3Var, decoderInputBuffer, i11);
                decoderInputBuffer.f50214f = jN;
            }
            return iO;
        }

        public long E(b bVar) {
            if (!bVar.equals(this.f52993b.get(0))) {
                return -9223372036854775807L;
            }
            long jK = this.f52992a.k();
            if (jK == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return k.d(jK, bVar.f52982b, this.f52996e);
        }

        public void F(b bVar, long j10) {
            this.f52992a.e(q(bVar, j10));
        }

        public void G(s0 s0Var) {
            s0Var.r(this.f52992a);
        }

        public void H(b bVar) {
            if (bVar.equals(this.f52997f)) {
                this.f52997f = null;
                this.f52994c.clear();
            }
            this.f52993b.remove(bVar);
        }

        public long I(b bVar, long j10) {
            return k.d(this.f52992a.j(k.g(j10, bVar.f52982b, this.f52996e)), bVar.f52982b, this.f52996e);
        }

        public long J(b bVar, v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
            bVar.f52986f = j10;
            if (!bVar.equals(this.f52993b.get(0))) {
                for (int i10 = 0; i10 < vVarArr.length; i10++) {
                    v vVar = vVarArr[i10];
                    boolean z10 = true;
                    if (vVar != null) {
                        if (zArr[i10] && q1VarArr[i10] != null) {
                            z10 = false;
                        }
                        zArr2[i10] = z10;
                        if (z10) {
                            q1VarArr[i10] = Objects.equals(this.f53000i[i10], vVar) ? new c(bVar, i10) : new u();
                        }
                    } else {
                        q1VarArr[i10] = null;
                        zArr2[i10] = true;
                    }
                }
                return j10;
            }
            this.f53000i = (v[]) Arrays.copyOf(vVarArr, vVarArr.length);
            long jG = k.g(j10, bVar.f52982b, this.f52996e);
            q1[] q1VarArr2 = this.f53001j;
            q1[] q1VarArr3 = q1VarArr2.length == 0 ? new q1[vVarArr.length] : (q1[]) Arrays.copyOf(q1VarArr2, q1VarArr2.length);
            long jS = this.f52992a.s(vVarArr, zArr, q1VarArr3, zArr2, jG);
            this.f53001j = (q1[]) Arrays.copyOf(q1VarArr3, q1VarArr3.length);
            this.f53002k = (g0[]) Arrays.copyOf(this.f53002k, q1VarArr3.length);
            for (int i11 = 0; i11 < q1VarArr3.length; i11++) {
                if (q1VarArr3[i11] == null) {
                    q1VarArr[i11] = null;
                    this.f53002k[i11] = null;
                } else if (q1VarArr[i11] == null || zArr2[i11]) {
                    q1VarArr[i11] = new c(bVar, i11);
                    this.f53002k[i11] = null;
                }
            }
            return k.d(jS, bVar.f52982b, this.f52996e);
        }

        public int K(b bVar, int i10, long j10) {
            long jG = k.g(j10, bVar.f52982b, this.f52996e);
            q1 q1Var = this.f53001j[i10];
            r1.o(q1Var);
            return q1Var.r(jG);
        }

        public void L(androidx.media3.common.b bVar) {
            this.f52996e = bVar;
        }

        public void d(b bVar) {
            this.f52993b.add(bVar);
        }

        public boolean e(s0.b bVar, long j10) {
            b bVar2 = (b) n7.w(this.f52993b);
            return k.g(j10, bVar, this.f52996e) == k.g(j.A0(bVar2, this.f52996e), bVar2.f52982b, this.f52996e);
        }

        public boolean f(b bVar, w3 w3Var) {
            b bVar2 = this.f52997f;
            if (bVar2 != null && !bVar.equals(bVar2)) {
                for (Pair<c0, g0> pair : this.f52994c.values()) {
                    bVar2.f52983c.q((c0) pair.first, j.y0(bVar2, (g0) pair.second, this.f52996e));
                    bVar.f52983c.z((c0) pair.first, j.y0(bVar, (g0) pair.second, this.f52996e), 0);
                }
            }
            this.f52997f = bVar;
            long jQ = q(bVar, w3Var.f55035a);
            r0 r0Var = this.f52992a;
            w3.b bVarA = w3Var.a();
            bVarA.f(jQ);
            return r0Var.f(bVarA.d());
        }

        public void g(b bVar, long j10, boolean z10) {
            this.f52992a.x(k.g(j10, bVar.f52982b, this.f52996e), z10);
        }

        @Override // androidx.media3.exoplayer.source.r0.a
        public void h(r0 r0Var) {
            this.f52999h = true;
            for (int i10 = 0; i10 < this.f52993b.size(); i10++) {
                this.f52993b.get(i10).b();
            }
        }

        public long j(b bVar, long j10, o5 o5Var) {
            return k.d(this.f52992a.c(k.g(j10, bVar.f52982b, this.f52996e), o5Var), bVar.f52982b, this.f52996e);
        }

        public long k(b bVar) {
            return n(bVar, this.f52992a.d());
        }

        @q0
        public b l(@q0 g0 g0Var) {
            if (g0Var == null || g0Var.f53211f == -9223372036854775807L) {
                return null;
            }
            for (int i10 = 0; i10 < this.f52993b.size(); i10++) {
                b bVar = this.f52993b.get(i10);
                if (bVar.f52988h) {
                    long jD = k.d(r1.N1(g0Var.f53211f), bVar.f52982b, this.f52996e);
                    long jA0 = j.A0(bVar, this.f52996e);
                    if (jD >= 0 && jD < jA0) {
                        return bVar;
                    }
                }
            }
            return null;
        }

        public long o(b bVar) {
            return n(bVar, this.f52992a.g());
        }

        public List<StreamKey> p(List<v> list) {
            return this.f52992a.i(list);
        }

        public f2 r() {
            return this.f52992a.p();
        }

        public boolean s(b bVar) {
            return bVar.equals(this.f52997f) && this.f52992a.a();
        }

        public boolean t(int i10) {
            q1 q1Var = this.f53001j[i10];
            r1.o(q1Var);
            return q1Var.isReady();
        }

        public boolean u() {
            return this.f52993b.isEmpty();
        }

        public void w(int i10) throws IOException {
            q1 q1Var = this.f53001j[i10];
            r1.o(q1Var);
            q1Var.b();
        }

        public void x() throws IOException {
            this.f52992a.u();
        }

        @Override // androidx.media3.exoplayer.source.r1.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void m(r0 r0Var) {
            b bVar = this.f52997f;
            if (bVar == null) {
                return;
            }
            r0.a aVar = bVar.f52985e;
            aVar.getClass();
            aVar.m(this.f52997f);
        }

        public void z(b bVar, g0 g0Var) {
            int i10 = i(g0Var);
            if (i10 != -1) {
                this.f53002k[i10] = g0Var;
                bVar.f52987g[i10] = true;
            }
        }
    }

    public j(s0 s0Var, @q0 a aVar) {
        this.f52973h = s0Var;
        this.f52977l = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long A0(b bVar, androidx.media3.common.b bVar2) {
        s0.b bVar3 = bVar.f52982b;
        if (bVar3.c()) {
            b.C0428b c0428bH = bVar2.h(bVar3.f53723b);
            if (c0428bH.f47810b == -1) {
                return 0L;
            }
            return c0428bH.f47815g[bVar3.f53724c];
        }
        int i10 = bVar3.f53726e;
        if (i10 == -1) {
            return Long.MAX_VALUE;
        }
        long j10 = bVar2.h(i10).f47809a;
        if (j10 == Long.MIN_VALUE) {
            return Long.MAX_VALUE;
        }
        return j10;
    }

    @q0
    private b B0(@q0 s0.b bVar, @q0 g0 g0Var, boolean z10) {
        if (bVar == null) {
            return null;
        }
        List<e> list = this.f52974i.get(new Pair<>(Long.valueOf(bVar.f53725d), bVar.f53722a));
        if (list.isEmpty()) {
            return null;
        }
        if (z10) {
            e eVar = (e) n7.w(list);
            return eVar.f52997f != null ? eVar.f52997f : (b) n7.w(eVar.f52993b);
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            b bVarL = list.get(i10).l(g0Var);
            if (bVarL != null) {
                return bVarL;
            }
        }
        return (b) list.get(0).f52993b.get(0);
    }

    private void C0() {
        e eVar = this.f52979n;
        if (eVar != null) {
            eVar.G(this.f52973h);
            this.f52979n = null;
        }
    }

    public static /* synthetic */ void v0(j jVar, m6 m6Var, o4 o4Var) {
        androidx.media3.common.b bVar;
        for (e eVar : jVar.f52974i.values()) {
            androidx.media3.common.b bVar2 = (androidx.media3.common.b) m6Var.get(eVar.f52995d);
            if (bVar2 != null) {
                eVar.L(bVar2);
            }
        }
        e eVar2 = jVar.f52979n;
        if (eVar2 != null && (bVar = (androidx.media3.common.b) m6Var.get(eVar2.f52995d)) != null) {
            jVar.f52979n.L(bVar);
        }
        jVar.f52980o = m6Var;
        jVar.p0(new d(o4Var, m6Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 y0(b bVar, g0 g0Var, androidx.media3.common.b bVar2) {
        return new g0(g0Var.f53206a, g0Var.f53207b, g0Var.f53208c, g0Var.f53209d, g0Var.f53210e, z0(g0Var.f53211f, bVar, bVar2), z0(g0Var.f53212g, bVar, bVar2));
    }

    private static long z0(long j10, b bVar, androidx.media3.common.b bVar2) {
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jN1 = r1.N1(j10);
        s0.b bVar3 = bVar.f52982b;
        return r1.Q2(bVar3.c() ? k.e(jN1, bVar3.f53723b, bVar3.f53724c, bVar2) : k.f(jN1, -1, bVar2));
    }

    @Override // androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        e eVar;
        Pair<Long, Object> pair = new Pair<>(Long.valueOf(bVar.f53725d), bVar.f53722a);
        e eVar2 = this.f52979n;
        boolean z10 = false;
        if (eVar2 != null) {
            if (eVar2.f52995d.equals(bVar.f53722a)) {
                eVar = this.f52979n;
                this.f52974i.put(pair, eVar);
                z10 = true;
            } else {
                this.f52979n.G(this.f52973h);
                eVar = null;
            }
            this.f52979n = null;
        } else {
            eVar = null;
        }
        if (eVar == null && ((eVar = (e) n7.x(this.f52974i.get(pair), null)) == null || !eVar.e(bVar, j10))) {
            androidx.media3.common.b bVar3 = this.f52980o.get(bVar.f53722a);
            bVar3.getClass();
            e eVar3 = new e(this.f52973h.D(new s0.b(bVar.f53722a, bVar.f53725d), bVar2, k.g(j10, bVar, bVar3)), bVar.f53722a, bVar3);
            this.f52974i.put(pair, eVar3);
            eVar = eVar3;
        }
        b bVar4 = new b(eVar, bVar, a0(bVar), U(bVar));
        eVar.d(bVar4);
        if (z10 && eVar.f53000i.length > 0) {
            bVar4.j(j10);
        }
        return bVar4;
    }

    public void D0(final m6<Object, androidx.media3.common.b> m6Var, final o4 o4Var) {
        j0.d(!m6Var.isEmpty());
        Object obj = m6Var.values().b().get(0).f47791a;
        obj.getClass();
        mb<Map.Entry<Object, androidx.media3.common.b>> it = m6Var.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Object, androidx.media3.common.b> next = it.next();
            Object key = next.getKey();
            androidx.media3.common.b value = next.getValue();
            j0.d(obj.equals(value.f47791a));
            androidx.media3.common.b bVar = this.f52980o.get(key);
            if (bVar != null) {
                for (int i10 = value.f47795e; i10 < value.f47792b; i10++) {
                    b.C0428b c0428bH = value.h(i10);
                    j0.d(c0428bH.f47819k);
                    if (i10 < bVar.f47792b && k.c(value, i10) < k.c(bVar, i10)) {
                        b.C0428b c0428bH2 = value.h(i10 + 1);
                        j0.d(c0428bH.f47818j + c0428bH2.f47818j == bVar.h(i10).f47818j);
                        j0.d(c0428bH.f47809a + c0428bH.f47818j == c0428bH2.f47809a);
                    }
                    if (c0428bH.f47809a == Long.MIN_VALUE) {
                        j0.d(k.c(value, i10) == 0);
                    }
                }
            }
        }
        synchronized (this) {
            try {
                Handler handler = this.f52978m;
                if (handler == null) {
                    this.f52980o = m6Var;
                } else {
                    handler.post(new Runnable() { // from class: androidx.media3.exoplayer.source.ads.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            j.v0(this.f52970a, m6Var, o4Var);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.s0.c
    public void G(s0 s0Var, o4 o4Var) {
        a aVar = this.f52977l;
        if ((aVar == null || !aVar.a(o4Var)) && !this.f52980o.isEmpty()) {
            p0(new d(o4Var, this.f52980o));
        }
    }

    @Override // androidx.media3.exoplayer.source.a1
    public void H(int i10, @q0 s0.b bVar, c0 c0Var, g0 g0Var, IOException iOException, boolean z10) {
        b bVarB0 = B0(bVar, g0Var, true);
        if (bVarB0 == null) {
            this.f52975j.t(c0Var, g0Var, iOException, z10);
            return;
        }
        if (z10) {
            bVarB0.f52981a.A(c0Var);
        }
        a1.a aVar = bVarB0.f52983c;
        androidx.media3.common.b bVar2 = this.f52980o.get(bVarB0.f52982b.f53722a);
        bVar2.getClass();
        aVar.t(c0Var, y0(bVarB0, g0Var, bVar2), iOException, z10);
    }

    @Override // androidx.media3.exoplayer.source.a1
    public void K(int i10, @q0 s0.b bVar, c0 c0Var, g0 g0Var) {
        b bVarB0 = B0(bVar, g0Var, true);
        if (bVarB0 == null) {
            this.f52975j.n(c0Var, g0Var);
            return;
        }
        bVarB0.f52981a.A(c0Var);
        a1.a aVar = bVarB0.f52983c;
        androidx.media3.common.b bVar2 = this.f52980o.get(bVarB0.f52982b.f53722a);
        bVar2.getClass();
        aVar.n(c0Var, y0(bVarB0, g0Var, bVar2));
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void M(z0 z0Var) {
        this.f52973h.M(z0Var);
    }

    @Override // androidx.media3.exoplayer.source.a1
    public void N(int i10, @q0 s0.b bVar, g0 g0Var) {
        b bVarB0 = B0(bVar, g0Var, false);
        if (bVarB0 == null) {
            this.f52975j.k(g0Var);
            return;
        }
        bVarB0.f52981a.z(bVarB0, g0Var);
        a1.a aVar = bVarB0.f52983c;
        androidx.media3.common.b bVar2 = this.f52980o.get(bVarB0.f52982b.f53722a);
        bVar2.getClass();
        aVar.k(y0(bVarB0, g0Var, bVar2));
    }

    @Override // androidx.media3.exoplayer.source.s0
    public boolean R(z0 z0Var) {
        return this.f52973h.R(z0Var);
    }

    @Override // androidx.media3.exoplayer.drm.q
    public void V(int i10, @q0 s0.b bVar) {
        b bVarB0 = B0(bVar, null, false);
        if (bVarB0 == null) {
            this.f52976k.m();
        } else {
            bVarB0.f52984d.m();
        }
    }

    @Override // androidx.media3.exoplayer.source.a1
    public void Z(int i10, s0.b bVar, g0 g0Var) {
        b bVarB0 = B0(bVar, g0Var, false);
        if (bVarB0 == null) {
            this.f52975j.C(g0Var);
            return;
        }
        a1.a aVar = bVarB0.f52983c;
        androidx.media3.common.b bVar2 = this.f52980o.get(bVarB0.f52982b.f53722a);
        bVar2.getClass();
        aVar.C(y0(bVarB0, g0Var, bVar2));
    }

    @Override // androidx.media3.exoplayer.source.s0
    public z0 b() {
        return this.f52973h.b();
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void d0() {
        C0();
        this.f52973h.P(this);
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void e0() {
        this.f52973h.L(this);
    }

    @Override // androidx.media3.exoplayer.source.a1
    public void h0(int i10, @q0 s0.b bVar, c0 c0Var, g0 g0Var, int i11) {
        if (i11 == 0) {
            b bVarB0 = B0(bVar, g0Var, true);
            if (bVarB0 == null) {
                this.f52975j.z(c0Var, g0Var, 0);
                return;
            }
            bVarB0.f52981a.B(c0Var, g0Var);
            a1.a aVar = bVarB0.f52983c;
            androidx.media3.common.b bVar2 = this.f52980o.get(bVarB0.f52982b.f53722a);
            bVar2.getClass();
            aVar.z(c0Var, y0(bVarB0, g0Var, bVar2), 0);
        }
    }

    @Override // androidx.media3.exoplayer.drm.q
    public void i0(int i10, @q0 s0.b bVar, n0 n0Var) {
        b bVarB0 = B0(bVar, null, false);
        if (bVarB0 == null) {
            this.f52976k.h(n0Var);
        } else {
            bVarB0.f52984d.h(n0Var);
        }
    }

    @Override // androidx.media3.exoplayer.drm.q
    public void k0(int i10, @q0 s0.b bVar, int i11) {
        b bVarB0 = B0(bVar, null, true);
        if (bVarB0 == null) {
            this.f52976k.k(i11);
        } else {
            bVarB0.f52984d.k(i11);
        }
    }

    @Override // androidx.media3.exoplayer.drm.q
    public void m0(int i10, @q0 s0.b bVar) {
        b bVarB0 = B0(bVar, null, false);
        if (bVarB0 == null) {
            this.f52976k.i();
        } else {
            bVarB0.f52984d.i();
        }
    }

    @Override // androidx.media3.exoplayer.drm.q
    public void n0(int i10, @q0 s0.b bVar, Exception exc) {
        b bVarB0 = B0(bVar, null, false);
        if (bVarB0 == null) {
            this.f52976k.l(exc);
        } else {
            bVarB0.f52984d.l(exc);
        }
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void o0(@q0 androidx.media3.datasource.m1 m1Var) {
        Handler handlerJ = r1.J();
        synchronized (this) {
            this.f52978m = handlerJ;
        }
        this.f52973h.a(handlerJ, this);
        this.f52973h.e(handlerJ, this);
        this.f52973h.I(this, m1Var, f0());
    }

    @Override // androidx.media3.exoplayer.source.a
    protected void q0() {
        C0();
        synchronized (this) {
            this.f52978m = null;
        }
        this.f52973h.s(this);
        this.f52973h.z(this);
        this.f52973h.F(this);
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        b bVar = (b) r0Var;
        bVar.f52981a.H(bVar);
        if (bVar.f52981a.u()) {
            this.f52974i.remove(new Pair(Long.valueOf(bVar.f52982b.f53725d), bVar.f52982b.f53722a), bVar.f52981a);
            if (this.f52974i.isEmpty()) {
                this.f52979n = bVar.f52981a;
            } else {
                bVar.f52981a.G(this.f52973h);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.a1
    public void s0(int i10, @q0 s0.b bVar, c0 c0Var, g0 g0Var) {
        b bVarB0 = B0(bVar, g0Var, true);
        if (bVarB0 == null) {
            this.f52975j.q(c0Var, g0Var);
            return;
        }
        bVarB0.f52981a.A(c0Var);
        a1.a aVar = bVarB0.f52983c;
        androidx.media3.common.b bVar2 = this.f52980o.get(bVarB0.f52982b.f53722a);
        bVar2.getClass();
        aVar.q(c0Var, y0(bVarB0, g0Var, bVar2));
    }

    @Override // androidx.media3.exoplayer.drm.q
    public void t0(int i10, @q0 s0.b bVar) {
        b bVarB0 = B0(bVar, null, false);
        if (bVarB0 == null) {
            this.f52976k.j();
        } else {
            bVarB0.f52984d.j();
        }
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void v() throws IOException {
        this.f52973h.v();
    }
}
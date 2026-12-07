package androidx.media3.exoplayer.source;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import androidx.media3.common.o4;
import androidx.media3.common.z0;
import androidx.media3.exoplayer.source.s0;
import com.google.common.collect.k6;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Objects;

/* JADX INFO: compiled from: ConcatenatingMediaSource2.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class l extends f<Integer> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f53342p = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final k6<d> f53343k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final IdentityHashMap<r0, d> f53344l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    private Handler f53345m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f53346n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private androidx.media3.common.z0 f53347o;

    /* JADX INFO: compiled from: ConcatenatingMediaSource2.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k6.a<d> f53348a = k6.s();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f53349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.common.z0 f53350c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private s0.a f53351d;

        @y5.a
        public b a(androidx.media3.common.z0 z0Var) {
            b(z0Var, -9223372036854775807L);
            return this;
        }

        @y5.a
        public b b(androidx.media3.common.z0 z0Var, long j10) {
            z0Var.getClass();
            if (j10 == -9223372036854775807L) {
                z0.d dVar = z0Var.f49341f;
                if (dVar.f49374c != Long.MIN_VALUE) {
                    j10 = androidx.media3.common.util.r1.Q2(dVar.f49375d - dVar.f49373b);
                }
            }
            com.google.common.base.j0.F(this.f53351d, "Must use useDefaultMediaSourceFactory or setMediaSourceFactory first.");
            d(this.f53351d.h(z0Var), j10);
            return this;
        }

        @y5.a
        public b c(s0 s0Var) {
            d(s0Var, -9223372036854775807L);
            return this;
        }

        @y5.a
        public b d(s0 s0Var, long j10) {
            s0Var.getClass();
            com.google.common.base.j0.h0(((s0Var instanceof k1) && j10 == -9223372036854775807L) ? false : true, "Progressive media source must define an initial placeholder duration.");
            k6.a<d> aVar = this.f53348a;
            int i10 = this.f53349b;
            this.f53349b = i10 + 1;
            aVar.j(new d(s0Var, i10, androidx.media3.common.util.r1.N1(j10)));
            return this;
        }

        public l e() {
            com.google.common.base.j0.e(this.f53349b > 0, "Must add at least one source to the concatenation.");
            if (this.f53350c == null) {
                this.f53350c = androidx.media3.common.z0.d(Uri.EMPTY);
            }
            return new l(this.f53350c, this.f53348a.e());
        }

        @y5.a
        public b f(androidx.media3.common.z0 z0Var) {
            this.f53350c = z0Var;
            return this;
        }

        @y5.a
        public b g(s0.a aVar) {
            aVar.getClass();
            this.f53351d = aVar;
            return this;
        }

        @y5.a
        public b h(Context context) {
            this.f53351d = new o(context);
            return this;
        }
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource2.java */
    private static final class c extends o4 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final androidx.media3.common.z0 f53352e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final k6<o4> f53353f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final k6<Integer> f53354g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final k6<Long> f53355h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final boolean f53356i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final boolean f53357j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f53358k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final long f53359l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @androidx.annotation.q0
        private final Object f53360m;

        public c(androidx.media3.common.z0 z0Var, k6<o4> k6Var, k6<Integer> k6Var2, k6<Long> k6Var3, boolean z10, boolean z11, long j10, long j11, @androidx.annotation.q0 Object obj) {
            this.f53352e = z0Var;
            this.f53353f = k6Var;
            this.f53354g = k6Var2;
            this.f53355h = k6Var3;
            this.f53356i = z10;
            this.f53357j = z11;
            this.f53358k = j10;
            this.f53359l = j11;
            this.f53360m = obj;
        }

        private int D(int i10) {
            return androidx.media3.common.util.r1.l(this.f53354g, Integer.valueOf(i10 + 1), false, false);
        }

        private long E(o4.b bVar, int i10) {
            if (bVar.f48502d == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return (i10 == this.f53355h.size() + (-1) ? this.f53358k : this.f53355h.get(i10 + 1).longValue()) - this.f53355h.get(i10).longValue();
        }

        @Override // androidx.media3.common.o4
        public int i(Object obj) {
            if (obj instanceof Pair) {
                Pair pair = (Pair) obj;
                if (pair.first instanceof Integer) {
                    int iJ0 = l.J0(obj);
                    int i10 = this.f53353f.get(iJ0).i(pair.second);
                    if (i10 == -1) {
                        return -1;
                    }
                    return this.f53354g.get(iJ0).intValue() + i10;
                }
            }
            return -1;
        }

        @Override // androidx.media3.common.o4
        public o4.b n(int i10, o4.b bVar, boolean z10) {
            int iD = D(i10);
            this.f53353f.get(iD).n(i10 - this.f53354g.get(iD).intValue(), bVar, z10);
            bVar.f48501c = 0;
            bVar.f48503e = this.f53355h.get(i10).longValue();
            bVar.f48502d = E(bVar, i10);
            if (z10) {
                Object obj = bVar.f48500b;
                obj.getClass();
                bVar.f48500b = l.P0(iD, obj);
            }
            return bVar;
        }

        @Override // androidx.media3.common.o4
        public o4.b o(Object obj, o4.b bVar) {
            int iJ0 = l.J0(obj);
            Object obj2 = ((Pair) obj).second;
            o4 o4Var = this.f53353f.get(iJ0);
            int i10 = o4Var.i(obj2) + this.f53354g.get(iJ0).intValue();
            o4Var.o(obj2, bVar);
            bVar.f48501c = 0;
            bVar.f48503e = this.f53355h.get(i10).longValue();
            bVar.f48502d = E(bVar, i10);
            bVar.f48500b = obj;
            return bVar;
        }

        @Override // androidx.media3.common.o4
        public int p() {
            return this.f53355h.size();
        }

        @Override // androidx.media3.common.o4
        public Object v(int i10) {
            int iD = D(i10);
            return l.P0(iD, this.f53353f.get(iD).v(i10 - this.f53354g.get(iD).intValue()));
        }

        @Override // androidx.media3.common.o4
        public o4.d x(int i10, o4.d dVar, long j10) {
            dVar.k(o4.d.f48510q, this.f53352e, this.f53360m, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, this.f53356i, this.f53357j, null, this.f53359l, this.f53358k, 0, this.f53355h.size() - 1, -this.f53355h.get(0).longValue());
            return dVar;
        }

        @Override // androidx.media3.common.o4
        public int y() {
            return 1;
        }
    }

    /* JADX INFO: compiled from: ConcatenatingMediaSource2.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f0 f53361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f53362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f53363c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final HashMap<Object, Long> f53364d = new HashMap<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f53365e;

        public d(s0 s0Var, int i10, long j10) {
            this.f53361a = new f0(s0Var, false);
            this.f53362b = i10;
            this.f53363c = j10;
        }
    }

    public static /* synthetic */ boolean E0(l lVar, Message message) {
        lVar.S0(message);
        return true;
    }

    static Object G0(Object obj) {
        return ((Pair) obj).second;
    }

    private void I0() {
        for (int i10 = 0; i10 < this.f53343k.size(); i10++) {
            d dVar = this.f53343k.get(i10);
            if (dVar.f53365e == 0) {
                w0(Integer.valueOf(dVar.f53362b));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int J0(Object obj) {
        return ((Integer) ((Pair) obj).first).intValue();
    }

    private static int K0(long j10, int i10) {
        return (int) (j10 % ((long) i10));
    }

    private static Object L0(Object obj) {
        return ((Pair) obj).second;
    }

    private static long M0(long j10, int i10, int i11) {
        return (j10 * ((long) i10)) + ((long) i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object P0(int i10, Object obj) {
        return Pair.create(Integer.valueOf(i10), obj);
    }

    private static long R0(long j10, int i10) {
        return j10 / ((long) i10);
    }

    private boolean S0(Message message) {
        if (message.what == 1) {
            W0();
        }
        return true;
    }

    @androidx.annotation.q0
    private c T0() {
        long j10;
        long j11;
        o4.b bVar;
        boolean z10;
        l lVar = this;
        o4.d dVar = new o4.d();
        o4.b bVar2 = new o4.b();
        k6.a aVar = new k6.a();
        k6.a aVar2 = new k6.a();
        k6.a aVar3 = new k6.a();
        int size = lVar.f53343k.size();
        boolean z11 = true;
        boolean z12 = true;
        boolean z13 = true;
        int i10 = 0;
        Object obj = null;
        int iP = 0;
        boolean z14 = false;
        boolean z15 = false;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        while (i10 < size) {
            d dVar2 = lVar.f53343k.get(i10);
            o4 o4VarU0 = dVar2.f53361a.U0();
            com.google.common.base.j0.e(o4VarU0.z() ^ z11, "Can't concatenate empty child Timeline.");
            aVar.j(o4VarU0);
            aVar2.j(Integer.valueOf(iP));
            a0 a0Var = (a0) o4VarU0;
            iP += a0Var.f52912e.p();
            int i11 = 0;
            while (i11 < a0Var.f52912e.y()) {
                o4VarU0.w(i11, dVar);
                if (!z14) {
                    obj = dVar.f48523d;
                    z14 = true;
                }
                z12 = z12 && Objects.equals(obj, dVar.f48523d);
                k6.a aVar4 = aVar;
                k6.a aVar5 = aVar2;
                long j15 = dVar.f48532m;
                if (j15 == -9223372036854775807L) {
                    j15 = dVar2.f53363c;
                    if (j15 == -9223372036854775807L) {
                        return null;
                    }
                }
                j12 += j15;
                if (dVar2.f53362b == 0 && i11 == 0) {
                    j10 = j15;
                    j13 = dVar.f48531l;
                    j14 = -dVar.f48535p;
                } else {
                    j10 = j15;
                }
                z13 &= dVar.f48527h || dVar.f48530k;
                z15 |= dVar.f48528i;
                int i12 = dVar.f48533n;
                while (i12 <= dVar.f48534o) {
                    aVar3.j(Long.valueOf(j14));
                    o4VarU0.n(i12, bVar2, true);
                    long j16 = bVar2.f48502d;
                    if (j16 == -9223372036854775807L) {
                        com.google.common.base.j0.e(dVar.f48533n == dVar.f48534o, "Can't apply placeholder duration to multiple periods with unknown duration in a single window.");
                        j16 = j10 + dVar.f48535p;
                    }
                    long j17 = j16;
                    if (i12 != dVar.f48533n || ((dVar2.f53362b == 0 && i11 == 0) || j17 == -9223372036854775807L)) {
                        j11 = 0;
                    } else {
                        j11 = -dVar.f48535p;
                        j17 += j11;
                    }
                    int i13 = i12;
                    Object obj2 = bVar2.f48500b;
                    obj2.getClass();
                    o4.d dVar3 = dVar;
                    if (dVar2.f53365e == 0 || !dVar2.f53364d.containsKey(obj2)) {
                        bVar = bVar2;
                    } else {
                        bVar = bVar2;
                        if (!dVar2.f53364d.get(obj2).equals(Long.valueOf(j11))) {
                            z10 = false;
                        }
                        com.google.common.base.j0.e(z10, "Can't handle windows with changing offset in first period.");
                        dVar2.f53364d.put(obj2, Long.valueOf(j11));
                        j14 += j17;
                        i12 = i13 + 1;
                        dVar = dVar3;
                        bVar2 = bVar;
                    }
                    z10 = true;
                    com.google.common.base.j0.e(z10, "Can't handle windows with changing offset in first period.");
                    dVar2.f53364d.put(obj2, Long.valueOf(j11));
                    j14 += j17;
                    i12 = i13 + 1;
                    dVar = dVar3;
                    bVar2 = bVar;
                }
                i11++;
                aVar = aVar4;
                aVar2 = aVar5;
            }
            i10++;
            lVar = this;
            z11 = true;
        }
        return new c(b(), aVar.e(), aVar2.e(), aVar3.e(), z13, z15, j12, j13, z12 ? obj : null);
    }

    private void V0() {
        if (this.f53346n) {
            return;
        }
        Handler handler = this.f53345m;
        handler.getClass();
        handler.obtainMessage(1).sendToTarget();
        this.f53346n = true;
    }

    private void W0() {
        this.f53346n = false;
        c cVarT0 = T0();
        if (cVarT0 != null) {
            p0(cVarT0);
        }
    }

    @Override // androidx.media3.exoplayer.source.f
    protected /* bridge */ /* synthetic */ int A0(Integer num, int i10) {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.f
    public void B0(Integer num, s0 s0Var, o4 o4Var) {
        V0();
    }

    @Override // androidx.media3.exoplayer.source.s0
    public r0 D(s0.b bVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        long jLongValue;
        d dVar = this.f53343k.get(J0(bVar.f53722a));
        s0.b bVarB = bVar.a(((Pair) bVar.f53722a).second).b(M0(bVar.f53725d, this.f53343k.size(), dVar.f53362b));
        x0(Integer.valueOf(dVar.f53362b));
        dVar.f53365e++;
        if (bVar.c()) {
            jLongValue = 0;
        } else {
            Long l10 = dVar.f53364d.get(bVarB.f53722a);
            l10.getClass();
            jLongValue = l10.longValue();
        }
        a2 a2Var = new a2(dVar.f53361a.D(bVarB, bVar2, j10 - jLongValue), jLongValue);
        this.f53344l.put(a2Var, dVar);
        I0();
        return a2Var;
    }

    @Override // androidx.media3.exoplayer.source.s0
    public synchronized void M(androidx.media3.common.z0 z0Var) {
        this.f53347o = z0Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.f
    @androidx.annotation.q0
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public s0.b y0(Integer num, s0.b bVar) {
        if (num.intValue() != ((int) (bVar.f53725d % ((long) this.f53343k.size())))) {
            return null;
        }
        return bVar.a(Pair.create(num, bVar.f53722a)).b(bVar.f53725d / ((long) this.f53343k.size()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.f
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public long z0(Integer num, long j10, @androidx.annotation.q0 s0.b bVar) {
        Long l10;
        return (j10 == -9223372036854775807L || bVar == null || bVar.c() || (l10 = this.f53343k.get(num.intValue()).f53364d.get(bVar.f53722a)) == null) ? j10 : androidx.media3.common.util.r1.Q2(l10.longValue()) + j10;
    }

    protected int Q0(Integer num, int i10) {
        return 0;
    }

    protected void U0(Integer num, s0 s0Var, o4 o4Var) {
        V0();
    }

    @Override // androidx.media3.exoplayer.source.s0
    public synchronized androidx.media3.common.z0 b() {
        return this.f53347o;
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected void e0() {
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected void o0(@androidx.annotation.q0 androidx.media3.datasource.m1 m1Var) {
        super.o0(m1Var);
        this.f53345m = new Handler(new Handler.Callback() { // from class: androidx.media3.exoplayer.source.k
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                l.E0(this.f53313a, message);
                return true;
            }
        });
        for (int i10 = 0; i10 < this.f53343k.size(); i10++) {
            C0(Integer.valueOf(i10), this.f53343k.get(i10).f53361a);
        }
        V0();
    }

    @Override // androidx.media3.exoplayer.source.f, androidx.media3.exoplayer.source.a
    protected void q0() {
        super.q0();
        Handler handler = this.f53345m;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f53345m = null;
        }
        this.f53346n = false;
    }

    @Override // androidx.media3.exoplayer.source.s0
    public void r(r0 r0Var) {
        d dVarRemove = this.f53344l.remove(r0Var);
        dVarRemove.getClass();
        dVarRemove.f53361a.r(((a2) r0Var).b());
        dVarRemove.f53365e--;
        if (this.f53344l.isEmpty()) {
            return;
        }
        I0();
    }

    @Override // androidx.media3.exoplayer.source.s0
    @androidx.annotation.q0
    public o4 x() {
        return T0();
    }

    private l(androidx.media3.common.z0 z0Var, k6<d> k6Var) {
        this.f53347o = z0Var;
        this.f53343k = k6Var;
        this.f53344l = new IdentityHashMap<>();
    }
}
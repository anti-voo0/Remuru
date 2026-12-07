package androidx.media3.exoplayer;

import android.text.TextUtils;
import androidx.media3.common.o4;
import androidx.media3.common.z0;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.upstream.b;
import androidx.media3.exoplayer.v3;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: DefaultLoadControl.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public class h implements v3 {
    public static final int A = 2000;
    public static final int B = 1000;
    public static final int C = -1;
    public static final boolean D = false;
    public static final boolean E = true;
    public static final int F = 0;
    public static final boolean G = false;
    public static final int H = 131072000;
    public static final int I = 19660800;
    public static final int J = 13107200;
    public static final int K = 131072;
    public static final int L = 131072;
    public static final int M = 131072;
    public static final int N = 26214400;
    public static final int O = 144310272;
    public static final int P = 13107200;
    public static final int Q = 210239488;
    public static final int R = 144179200;
    public static final k6<String> S = k6.T("file", "content", "data", "android.resource", "rawresource", "asset");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f51974u = 50000;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f51975v = 1000;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f51976w = 50000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f51977x = 50000;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f51978y = 1000;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f51979z = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o4.d f51980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o4.b f51981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.i f51982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f51983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f51984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f51985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f51986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f51987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f51988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f51989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f51990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f51991m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f51992n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f51993o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f51994p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f51995q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final m6<String, Integer> f51996r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final ConcurrentHashMap<androidx.media3.exoplayer.analytics.j4, c> f51997s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f51998t;

    /* JADX INFO: compiled from: DefaultLoadControl.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap<String, Integer> f51999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.exoplayer.upstream.i f52000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f52001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f52002d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f52003e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f52004f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f52005g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f52006h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f52007i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f52008j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f52009k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f52010l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f52011m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f52012n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f52013o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f52014p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @androidx.annotation.q0
        private Boolean f52015q;

        public a() {
            HashMap<String, Integer> map = new HashMap<>();
            this.f51999a = map;
            map.put(androidx.media3.exoplayer.analytics.j4.f50579d.f50580a, Integer.valueOf(h.R));
            this.f52001c = 50000;
            this.f52002d = 1000;
            this.f52003e = 50000;
            this.f52004f = 50000;
            this.f52005g = 1000;
            this.f52006h = 1000;
            this.f52007i = 2000;
            this.f52008j = 1000;
            this.f52009k = -1;
            this.f52010l = false;
            this.f52011m = true;
            this.f52012n = 0;
            this.f52013o = false;
        }

        public h a() {
            com.google.common.base.j0.g0(!this.f52014p);
            this.f52014p = true;
            if (this.f52000b == null) {
                this.f52000b = new androidx.media3.exoplayer.upstream.i(true, 65536, 0);
            }
            Boolean bool = this.f52015q;
            if (bool != null && bool.booleanValue()) {
                this.f52002d = this.f52001c;
                this.f52004f = this.f52003e;
                this.f52006h = this.f52005g;
                this.f52008j = this.f52007i;
                this.f52011m = this.f52010l;
            }
            return new h(this.f52000b, this.f52001c, this.f52002d, this.f52003e, this.f52004f, this.f52005g, this.f52006h, this.f52007i, this.f52008j, this.f52009k, this.f52010l, this.f52011m, this.f52012n, this.f52013o, this.f51999a);
        }

        @y5.a
        public a b(androidx.media3.exoplayer.upstream.i iVar) {
            com.google.common.base.j0.g0(!this.f52014p);
            this.f52000b = iVar;
            return this;
        }

        @y5.a
        public a c(int i10, boolean z10) {
            com.google.common.base.j0.g0(!this.f52014p);
            h.z(i10, 0, "backBufferDurationMs", "0");
            this.f52012n = i10;
            this.f52013o = z10;
            return this;
        }

        @y5.a
        public a d(int i10, int i11, int i12, int i13) {
            com.google.common.base.j0.g0(!this.f52014p);
            h.z(i12, 0, "bufferForPlaybackMs", "0");
            h.z(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
            h.z(i10, i12, "minBufferMs", "bufferForPlaybackMs");
            h.z(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            h.z(i11, i10, "maxBufferMs", "minBufferMs");
            this.f52001c = i10;
            this.f52003e = i11;
            this.f52005g = i12;
            this.f52007i = i13;
            this.f52002d = i10;
            this.f52004f = i11;
            this.f52006h = i12;
            this.f52008j = i13;
            if (this.f52015q == null) {
                this.f52015q = Boolean.TRUE;
            }
            return this;
        }

        @y5.a
        public a e(int i10, int i11, int i12, int i13) {
            com.google.common.base.j0.g0(!this.f52014p);
            h.z(i12, 0, "bufferForPlaybackMs", "0");
            h.z(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
            h.z(i10, i12, "minBufferMs", "bufferForPlaybackMs");
            h.z(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            h.z(i11, i10, "maxBufferMs", "minBufferMs");
            this.f52002d = i10;
            this.f52004f = i11;
            this.f52006h = i12;
            this.f52008j = i13;
            this.f52015q = Boolean.FALSE;
            return this;
        }

        @y5.a
        public a f(int i10, int i11, int i12, int i13) {
            com.google.common.base.j0.g0(!this.f52014p);
            h.z(i12, 0, "bufferForPlaybackMs", "0");
            h.z(i13, 0, "bufferForPlaybackAfterRebufferMs", "0");
            h.z(i10, i12, "minBufferMs", "bufferForPlaybackMs");
            h.z(i10, i13, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
            h.z(i11, i10, "maxBufferMs", "minBufferMs");
            this.f52001c = i10;
            this.f52003e = i11;
            this.f52005g = i12;
            this.f52007i = i13;
            this.f52015q = Boolean.FALSE;
            return this;
        }

        @y5.a
        public a g(String str, int i10) {
            com.google.common.base.j0.g0(!this.f52014p);
            this.f51999a.put(str, Integer.valueOf(i10));
            return this;
        }

        @y5.a
        public a h(boolean z10) {
            com.google.common.base.j0.g0(!this.f52014p);
            this.f52010l = z10;
            this.f52011m = z10;
            if (this.f52015q == null) {
                this.f52015q = Boolean.TRUE;
            }
            return this;
        }

        @y5.a
        public a i(boolean z10) {
            com.google.common.base.j0.g0(!this.f52014p);
            this.f52011m = z10;
            this.f52015q = Boolean.FALSE;
            return this;
        }

        @y5.a
        public a j(boolean z10) {
            com.google.common.base.j0.g0(!this.f52014p);
            this.f52010l = z10;
            this.f52015q = Boolean.FALSE;
            return this;
        }

        @y5.a
        public a k(int i10) {
            com.google.common.base.j0.g0(!this.f52014p);
            this.f52009k = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: DefaultLoadControl.java */
    private final class b implements androidx.media3.exoplayer.upstream.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.b0("this")
        private final HashMap<androidx.media3.exoplayer.upstream.a, androidx.media3.exoplayer.analytics.j4> f52016a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.b0("this")
        private androidx.media3.exoplayer.analytics.j4 f52017b;

        public b(androidx.media3.exoplayer.analytics.j4 j4Var) {
            this.f52017b = j4Var;
        }

        @androidx.annotation.b0("this")
        private void g(androidx.media3.exoplayer.upstream.a aVar) {
            androidx.media3.exoplayer.analytics.j4 j4VarRemove = this.f52016a.remove(aVar);
            j4VarRemove.getClass();
            c cVar = (c) h.this.f51997s.get(j4VarRemove);
            if (cVar != null) {
                cVar.a();
            }
        }

        @Override // androidx.media3.exoplayer.upstream.q, androidx.media3.exoplayer.upstream.b
        public synchronized int a() {
            return h.this.K(this.f52017b);
        }

        @Override // androidx.media3.exoplayer.upstream.b
        public synchronized void b(@androidx.annotation.q0 b.a aVar) {
            h.this.f51982d.b(aVar);
            while (aVar != null) {
                g(aVar.a());
                aVar = aVar.next();
            }
        }

        @Override // androidx.media3.exoplayer.upstream.b
        public synchronized androidx.media3.exoplayer.upstream.a c() {
            androidx.media3.exoplayer.upstream.a aVarC;
            aVarC = h.this.f51982d.c();
            this.f52016a.put(aVarC, this.f52017b);
            c cVar = (c) h.this.f51997s.get(this.f52017b);
            if (cVar != null) {
                cVar.c();
            }
            return aVarC;
        }

        @Override // androidx.media3.exoplayer.upstream.b
        public synchronized void d(androidx.media3.exoplayer.upstream.a aVar) {
            h.this.f51982d.d(aVar);
            g(aVar);
        }

        @Override // androidx.media3.exoplayer.upstream.q
        public synchronized void e(androidx.media3.exoplayer.analytics.j4 j4Var) {
            this.f52017b = j4Var;
        }

        @Override // androidx.media3.exoplayer.upstream.b
        public synchronized int f() {
            return h.this.f51982d.f();
        }

        @Override // androidx.media3.exoplayer.upstream.b
        public synchronized void trim() {
            h.this.f51982d.trim();
        }
    }

    /* JADX INFO: compiled from: DefaultLoadControl.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52019a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f52020b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f52021c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.b0("this")
        private int f52022d;

        public synchronized void a() {
            this.f52022d--;
        }

        public synchronized int b() {
            return this.f52022d;
        }

        public synchronized void c() {
            this.f52022d++;
        }
    }

    public h() {
        this(new androidx.media3.exoplayer.upstream.i(true, 65536, 0), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, -1, false, true, 0, false);
    }

    private long D(boolean z10) {
        return z10 ? this.f51990l : this.f51989k;
    }

    private long E(boolean z10) {
        return z10 ? this.f51988j : this.f51987i;
    }

    private static int F(int i10, boolean z10) {
        switch (i10) {
            case -2:
                return 0;
            case -1:
                return 13107200;
            case 0:
                return O;
            case 1:
                return 13107200;
            case 2:
                return z10 ? I : H;
            case 3:
                return 131072;
            case 4:
                return N;
            case 5:
            case 6:
                return 131072;
            default:
                throw new IllegalArgumentException();
        }
    }

    private long G(boolean z10) {
        return z10 ? this.f51986h : this.f51985g;
    }

    private long H(boolean z10) {
        return z10 ? this.f51984f : this.f51983e;
    }

    private int I(androidx.media3.exoplayer.analytics.j4 j4Var) {
        c cVar = this.f51997s.get(j4Var);
        cVar.getClass();
        return cVar.f52021c;
    }

    private int J(androidx.media3.exoplayer.analytics.j4 j4Var) {
        Integer num = this.f51996r.get(j4Var.f50580a);
        return (num == null || num.intValue() == -1) ? this.f51991m : num.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int K(androidx.media3.exoplayer.analytics.j4 j4Var) {
        c cVar = this.f51997s.get(j4Var);
        cVar.getClass();
        return this.f51982d.f() * cVar.b();
    }

    private boolean L(v3.a aVar) {
        z0.h hVar = aVar.f54563b.x(aVar.f54563b.o(aVar.f54564c.f53722a, this.f51981c).f48501c, this.f51980b, 0L).f48522c.f49337b;
        if (hVar == null) {
            return false;
        }
        String scheme = hVar.f49438a.getScheme();
        return TextUtils.isEmpty(scheme) || S.contains(scheme);
    }

    private boolean M(boolean z10) {
        return z10 ? this.f51993o : this.f51992n;
    }

    private void N(androidx.media3.exoplayer.analytics.j4 j4Var) {
        c cVar = this.f51997s.get(j4Var);
        if (cVar != null) {
            int i10 = cVar.f52019a - 1;
            cVar.f52019a = i10;
            if (i10 == 0) {
                this.f51997s.remove(j4Var);
                P();
            }
        }
    }

    private void O(androidx.media3.exoplayer.analytics.j4 j4Var) {
        c cVar = this.f51997s.get(j4Var);
        cVar.getClass();
        int iJ = J(j4Var);
        if (iJ == -1) {
            iJ = 13107200;
        }
        cVar.f52021c = iJ;
        cVar.f52020b = false;
    }

    private void P() {
        if (this.f51997s.isEmpty()) {
            this.f51982d.g();
        } else {
            this.f51982d.h(C());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void z(int i10, int i11, String str, String str2) {
        com.google.common.base.j0.y(i10 >= i11, "%s cannot be less than %s", str, str2);
    }

    protected int A(v3.a aVar, androidx.media3.exoplayer.trackselection.v[] vVarArr) {
        boolean zL = L(aVar);
        int iF = 0;
        for (androidx.media3.exoplayer.trackselection.v vVar : vVarArr) {
            if (vVar != null) {
                iF += F(vVar.i().f48572c, zL);
            }
        }
        return androidx.media3.common.util.r1.x(iF, 13107200, Q);
    }

    @Deprecated
    protected int B(androidx.media3.exoplayer.trackselection.v[] vVarArr) {
        return -1;
    }

    @androidx.annotation.m1
    int C() {
        Iterator<c> it = this.f51997s.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            i10 += it.next().f52021c;
        }
        return i10;
    }

    @Override // androidx.media3.exoplayer.v3
    public void f(androidx.media3.exoplayer.analytics.j4 j4Var) {
        long id2 = Thread.currentThread().getId();
        long j10 = this.f51998t;
        com.google.common.base.j0.h0(j10 == -1 || j10 == id2, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f51998t = id2;
        c cVar = this.f51997s.get(j4Var);
        if (cVar == null) {
            this.f51997s.put(j4Var, new c());
        } else {
            cVar.f52019a++;
        }
        O(j4Var);
    }

    @Override // androidx.media3.exoplayer.v3
    public boolean h(v3.a aVar) {
        androidx.media3.exoplayer.analytics.j4 j4Var = aVar.f54562a;
        c cVar = this.f51997s.get(j4Var);
        cVar.getClass();
        boolean z10 = K(j4Var) >= I(j4Var);
        if (j4Var.equals(androidx.media3.exoplayer.analytics.j4.f50579d)) {
            return !z10;
        }
        boolean zL = L(aVar);
        long jH = H(zL);
        long jG = G(zL);
        float f10 = aVar.f54567f;
        if (f10 > 1.0f) {
            jH = Math.min(androidx.media3.common.util.r1.F0(jH, f10), jG);
        }
        long jMax = Math.max(jH, 500000L);
        long j10 = aVar.f54566e;
        if (j10 < jMax) {
            boolean z11 = M(zL) || !z10;
            cVar.f52020b = z11;
            if (!z11 && aVar.f54566e < 500000) {
                androidx.media3.common.util.c0.n("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j10 >= jG || z10) {
            cVar.f52020b = false;
        }
        return cVar.f52020b;
    }

    @Override // androidx.media3.exoplayer.v3
    public boolean j(androidx.media3.exoplayer.analytics.j4 j4Var, androidx.media3.common.o4 o4Var, s0.b bVar, long j10) {
        Iterator<c> it = this.f51997s.values().iterator();
        while (it.hasNext()) {
            if (it.next().f52020b) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.v3
    public long l(androidx.media3.exoplayer.analytics.j4 j4Var) {
        return this.f51994p;
    }

    @Override // androidx.media3.exoplayer.v3
    public boolean m(v3.a aVar) {
        boolean zL = L(aVar);
        long jM0 = androidx.media3.common.util.r1.M0(aVar.f54566e, aVar.f54567f);
        long jD = aVar.f54569h ? D(zL) : E(zL);
        long j10 = aVar.f54570i;
        if (j10 != -9223372036854775807L) {
            jD = Math.min(j10 / 2, jD);
        }
        if (jD <= 0 || jM0 >= jD) {
            return true;
        }
        return !M(zL) && K(aVar.f54562a) >= I(aVar.f54562a);
    }

    @Override // androidx.media3.exoplayer.v3
    public void p(v3.a aVar, androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.exoplayer.trackselection.v[] vVarArr) {
        int iJ = J(aVar.f54562a);
        c cVar = this.f51997s.get(aVar.f54562a);
        cVar.getClass();
        if (iJ == -1) {
            iJ = A(aVar, vVarArr);
        }
        cVar.f52021c = iJ;
        P();
    }

    @Override // androidx.media3.exoplayer.v3
    public void r(androidx.media3.exoplayer.analytics.j4 j4Var) {
        N(j4Var);
        if (this.f51997s.isEmpty()) {
            this.f51998t = -1L;
        }
    }

    @Override // androidx.media3.exoplayer.v3
    public void s(androidx.media3.exoplayer.analytics.j4 j4Var) {
        N(j4Var);
    }

    @Override // androidx.media3.exoplayer.v3
    public androidx.media3.exoplayer.upstream.b u(androidx.media3.exoplayer.analytics.j4 j4Var) {
        return new b(j4Var);
    }

    @Override // androidx.media3.exoplayer.v3
    public boolean v(androidx.media3.exoplayer.analytics.j4 j4Var) {
        return this.f51995q;
    }

    protected h(androidx.media3.exoplayer.upstream.i iVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z10, boolean z11, int i19, boolean z12, Map<String, Integer> map) {
        z(i14, 0, "bufferForPlaybackMs", "0");
        z(i15, 0, "bufferForPlaybackForLocalPlaybackMs", "0");
        z(i16, 0, "bufferForPlaybackAfterRebufferMs", "0");
        z(i17, 0, "bufferForPlaybackAfterRebufferForLocalPlaybackMs", "0");
        z(i10, i14, "minBufferMs", "bufferForPlaybackMs");
        z(i11, i15, "minBufferForLocalPlaybackMs", "bufferForPlaybackForLocalPlaybackMs");
        z(i10, i16, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        z(i11, i17, "minBufferForLocalPlaybackMs", "bufferForPlaybackAfterRebufferForLocalPlaybackMs");
        z(i12, i10, "maxBufferMs", "minBufferMs");
        z(i13, i11, "maxBufferForLocalPlaybackMs", "minBufferForLocalPlaybackMs");
        z(i19, 0, "backBufferDurationMs", "0");
        this.f51980b = new o4.d();
        this.f51981c = new o4.b();
        this.f51982d = iVar;
        this.f51983e = androidx.media3.common.util.r1.N1(i10);
        this.f51984f = androidx.media3.common.util.r1.N1(i11);
        this.f51985g = androidx.media3.common.util.r1.N1(i12);
        this.f51986h = androidx.media3.common.util.r1.N1(i13);
        this.f51987i = androidx.media3.common.util.r1.N1(i14);
        this.f51988j = androidx.media3.common.util.r1.N1(i15);
        this.f51989k = androidx.media3.common.util.r1.N1(i16);
        this.f51990l = androidx.media3.common.util.r1.N1(i17);
        this.f51991m = i18;
        this.f51992n = z10;
        this.f51993o = z11;
        this.f51994p = androidx.media3.common.util.r1.N1(i19);
        this.f51995q = z12;
        this.f51997s = new ConcurrentHashMap<>();
        this.f51996r = m6.h(map);
        this.f51998t = -1L;
    }

    protected h(androidx.media3.exoplayer.upstream.i iVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z10, boolean z11, int i19, boolean z12) {
        this(iVar, i10, i11, i12, i13, i14, i15, i16, i17, i18, z10, z11, i19, z12, m6.r());
    }
}
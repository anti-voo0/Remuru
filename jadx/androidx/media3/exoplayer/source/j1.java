package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.q4;
import androidx.media3.datasource.v;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.o5;
import androidx.media3.exoplayer.s3;
import androidx.media3.exoplayer.source.a1;
import androidx.media3.exoplayer.source.b0;
import androidx.media3.exoplayer.source.p1;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.m;
import androidx.media3.exoplayer.w3;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.s0;
import com.google.common.collect.m6;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
/* JADX INFO: loaded from: classes3.dex */
final class j1 implements r0, androidx.media3.extractor.u, Loader.b<c>, Loader.f, p1.d {
    private static final androidx.media3.common.m0 A2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private static final long f53255y2 = 10000;
    private boolean A;
    private boolean B;
    private boolean C;
    private g D;
    private androidx.media3.extractor.s0 E;
    private long F;
    private boolean G;
    private int H;
    private long I = Long.MIN_VALUE;
    private boolean L;
    private boolean M;
    private boolean Q;
    private int Q1;
    private int X;
    private boolean Y;
    private long Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f53257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.datasource.o f53258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.exoplayer.drm.r f53259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.m f53260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a1.a f53261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q.a f53262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d f53263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.b f53264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private final String f53265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f53266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f53267k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f53268l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    private final androidx.media3.common.m0 f53269m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f53270n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Loader f53271o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e1 f53272p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private long f53273p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private boolean f53274p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f53275p2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.media3.common.util.p f53276q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Runnable f53277r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Runnable f53278s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Handler f53279t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.q0
    private r0.a f53280u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.extractor.metadata.icy.b f53281v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private b[] f53282w;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private boolean f53283w2;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private p1[] f53284x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private f[] f53285y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f53286z;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final String f53254x2 = "ProgressiveMediaPeriod";

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    private static final Map<String, String> f53256z2 = P();

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    class a extends androidx.media3.extractor.g0 {
        a(androidx.media3.extractor.s0 s0Var) {
            super(s0Var);
        }

        @Override // androidx.media3.extractor.g0, androidx.media3.extractor.s0
        public long k() {
            return j1.this.F;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private static class b extends androidx.media3.extractor.h0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p1 f53288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final androidx.media3.extractor.o f53289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final AtomicReference<a> f53290g;

        /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
        enum a {
            PASS_THROUGH,
            DISCARD_AFTER_NEXT_SAMPLE_METADATA,
            DISCARDING
        }

        b(p1 p1Var) {
            super(p1Var);
            this.f53288e = p1Var;
            this.f53289f = new androidx.media3.extractor.o();
            this.f53290g = new AtomicReference<>(a.PASS_THROUGH);
        }

        private androidx.media3.extractor.a1 h() {
            return this.f53290g.get() == a.DISCARDING ? this.f53289f : this.f53288e;
        }

        @Override // androidx.media3.extractor.h0, androidx.media3.extractor.a1
        public void a(androidx.media3.common.util.s0 s0Var, int i10, int i11) {
            h().a(s0Var, i10, i11);
        }

        @Override // androidx.media3.extractor.h0, androidx.media3.extractor.a1
        public void b(androidx.media3.common.util.s0 s0Var, int i10) {
            h().b(s0Var, i10);
        }

        @Override // androidx.media3.extractor.h0, androidx.media3.extractor.a1
        public int d(androidx.media3.common.b0 b0Var, int i10, boolean z10, int i11) throws IOException {
            return h().d(b0Var, i10, z10, i11);
        }

        @Override // androidx.media3.extractor.h0, androidx.media3.extractor.a1
        public int f(androidx.media3.common.b0 b0Var, int i10, boolean z10) throws IOException {
            return h().f(b0Var, i10, z10);
        }

        @Override // androidx.media3.extractor.h0, androidx.media3.extractor.a1
        public void g(long j10, int i10, int i11, int i12, @androidx.annotation.q0 a1.a aVar) {
            h().g(j10, i10, i11, i12, aVar);
            if (this.f53290g.get() == a.DISCARD_AFTER_NEXT_SAMPLE_METADATA) {
                this.f53288e.b0(false);
                this.f53290g.set(a.DISCARDING);
            }
        }

        boolean i() {
            return this.f53290g.get() == a.PASS_THROUGH;
        }

        void j(boolean z10) {
            this.f53290g.set(z10 ? a.PASS_THROUGH : a.DISCARD_AFTER_NEXT_SAMPLE_METADATA);
            if (z10) {
                return;
            }
            this.f53288e.u();
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    final class c implements Loader.e, b0.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f53292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.datasource.k1 f53293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e1 f53294d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final androidx.media3.extractor.u f53295e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final androidx.media3.common.util.p f53296f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private volatile boolean f53298h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f53300j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @androidx.annotation.q0
        private androidx.media3.extractor.a1 f53302l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f53303m;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final androidx.media3.extractor.q0 f53297g = new androidx.media3.extractor.q0();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f53299i = true;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f53291a = c0.b();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private androidx.media3.datasource.v f53301k = i(0, null);

        public c(Uri uri, androidx.media3.datasource.o oVar, e1 e1Var, androidx.media3.extractor.u uVar, androidx.media3.common.util.p pVar) {
            this.f53292b = uri;
            this.f53293c = new androidx.media3.datasource.k1(oVar);
            this.f53294d = e1Var;
            this.f53295e = uVar;
            this.f53296f = pVar;
        }

        private androidx.media3.datasource.v i(long j10, @androidx.annotation.q0 String str) {
            Map mapC = j1.f53256z2;
            if (str != null && !str.startsWith("W/")) {
                mapC = new m6.b().l(mapC).i("If-Range", str).c();
            }
            v.b bVar = new v.b();
            bVar.j(this.f53292b);
            bVar.i(j10);
            bVar.g(j1.this.f53265i);
            bVar.c(6);
            bVar.f(mapC);
            return bVar.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(long j10, long j11) {
            this.f53297g.f56481a = j10;
            this.f53300j = j11;
            this.f53299i = true;
            this.f53303m = false;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void a() throws IOException {
            int iF = 0;
            String str = null;
            while (iF == 0 && !this.f53298h) {
                try {
                    long j10 = this.f53297g.f56481a;
                    androidx.media3.datasource.v vVarI = i(j10, str);
                    this.f53301k = vVarI;
                    long jA = this.f53293c.a(vVarI);
                    if (this.f53298h) {
                        if (iF != 1 && this.f53294d.c() != -1) {
                            this.f53297g.f56481a = this.f53294d.c();
                        }
                        androidx.media3.datasource.u.a(this.f53293c);
                        return;
                    }
                    List list = (List) this.f53293c.b().get("ETag");
                    str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
                    if (jA != -1) {
                        jA += j10;
                        j1.this.c0();
                    }
                    long j11 = jA;
                    j1.this.f53281v = androidx.media3.extractor.metadata.icy.b.d(this.f53293c.b());
                    androidx.media3.common.b0 b0Var = this.f53293c;
                    if (j1.this.f53281v != null && j1.this.f53281v.f55623f != -1) {
                        b0Var = new b0(this.f53293c, j1.this.f53281v.f55623f, this);
                        androidx.media3.extractor.a1 a1VarU = j1.this.U();
                        this.f53302l = a1VarU;
                        a1VarU.e(j1.A2);
                    }
                    this.f53294d.b(b0Var, this.f53292b, this.f53293c.b(), j10, j11, this.f53295e);
                    if (j1.this.f53281v != null) {
                        this.f53294d.e();
                    }
                    if (this.f53299i) {
                        this.f53294d.a(j10, this.f53300j);
                        this.f53299i = false;
                    }
                    while (iF == 0 && !this.f53298h) {
                        try {
                            this.f53296f.a();
                            iF = this.f53294d.f(this.f53297g);
                            long jC = this.f53294d.c();
                            if (jC > j1.this.f53266j + j10) {
                                this.f53296f.e();
                                j1.this.f53279t.post(j1.this.f53278s);
                                j10 = jC;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (iF == 1) {
                        iF = 0;
                    } else if (this.f53294d.c() != -1) {
                        this.f53297g.f56481a = this.f53294d.c();
                    }
                    androidx.media3.datasource.u.a(this.f53293c);
                } catch (Throwable th) {
                    if (iF != 1 && this.f53294d.c() != -1) {
                        this.f53297g.f56481a = this.f53294d.c();
                    }
                    androidx.media3.datasource.u.a(this.f53293c);
                    throw th;
                }
            }
        }

        @Override // androidx.media3.exoplayer.source.b0.a
        public void b(androidx.media3.common.util.s0 s0Var) {
            long jMax = !this.f53303m ? this.f53300j : Math.max(j1.this.R(true), this.f53300j);
            int iA = s0Var.a();
            androidx.media3.extractor.a1 a1Var = this.f53302l;
            a1Var.getClass();
            a1Var.b(s0Var, iA);
            a1Var.g(jMax, 1, iA, 0, null);
            this.f53303m = true;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.e
        public void c() {
            this.f53298h = true;
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    interface d {
        void J(long j10, androidx.media3.extractor.s0 s0Var, boolean z10);
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private final class e implements q1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f53305a;

        public e(int i10) {
            this.f53305a = i10;
        }

        @Override // androidx.media3.exoplayer.source.q1
        public void b() throws IOException {
            j1.this.b0(this.f53305a);
        }

        @Override // androidx.media3.exoplayer.source.q1
        public boolean isReady() {
            return j1.this.W(this.f53305a);
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int o(s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            return j1.this.i0(this.f53305a, s3Var, decoderInputBuffer, i10);
        }

        @Override // androidx.media3.exoplayer.source.q1
        public int r(long j10) {
            return j1.this.m0(this.f53305a, j10);
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f53307a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f53308b;

        public f(int i10, boolean z10) {
            this.f53307a = i10;
            this.f53308b = z10;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && f.class == obj.getClass()) {
                f fVar = (f) obj;
                if (this.f53307a == fVar.f53307a && this.f53308b == fVar.f53308b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f53307a * 31) + (this.f53308b ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: ProgressiveMediaPeriod.java */
    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f2 f53309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f53310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean[] f53311c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean[] f53312d;

        public g(f2 f2Var, boolean[] zArr) {
            this.f53309a = f2Var;
            this.f53310b = zArr;
            int i10 = f2Var.f53199a;
            this.f53311c = new boolean[i10];
            this.f53312d = new boolean[i10];
        }
    }

    static {
        m0.b bVar = new m0.b();
        bVar.k0("icy");
        bVar.A0("application/x-icy");
        A2 = bVar.Q();
    }

    public j1(Uri uri, androidx.media3.datasource.o oVar, e1 e1Var, androidx.media3.exoplayer.drm.r rVar, q.a aVar, androidx.media3.exoplayer.upstream.m mVar, a1.a aVar2, d dVar, androidx.media3.exoplayer.upstream.b bVar, @androidx.annotation.q0 String str, int i10, boolean z10, int i11, @androidx.annotation.q0 androidx.media3.common.m0 m0Var, long j10, @androidx.annotation.q0 androidx.media3.exoplayer.util.c cVar) {
        this.f53257a = uri;
        this.f53258b = oVar;
        this.f53259c = rVar;
        this.f53262f = aVar;
        this.f53260d = mVar;
        this.f53261e = aVar2;
        this.f53263g = dVar;
        this.f53264h = bVar;
        this.f53265i = str;
        this.f53266j = i10;
        this.f53267k = z10;
        this.f53268l = i11;
        this.f53269m = m0Var;
        this.f53271o = cVar != null ? new Loader(cVar) : new Loader("ProgressiveMediaPeriod");
        this.f53272p = e1Var;
        this.f53270n = j10;
        this.f53276q = new androidx.media3.common.util.p();
        this.f53277r = new Runnable() { // from class: androidx.media3.exoplayer.source.g1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f53213a.X();
            }
        };
        this.f53278s = new Runnable() { // from class: androidx.media3.exoplayer.source.h1
            @Override // java.lang.Runnable
            public final void run() {
                j1.A(this.f53216a);
            }
        };
        this.f53279t = androidx.media3.common.util.r1.J();
        this.f53285y = new f[0];
        this.f53284x = new p1[0];
        this.f53282w = new b[0];
        this.f53273p0 = -9223372036854775807L;
        this.H = 1;
    }

    public static void A(j1 j1Var) {
        if (j1Var.f53283w2) {
            return;
        }
        r0.a aVar = j1Var.f53280u;
        aVar.getClass();
        aVar.m(j1Var);
    }

    @xc.d({"trackState", "seekMap"})
    private void N() {
        com.google.common.base.j0.g0(this.A);
        this.D.getClass();
        this.E.getClass();
    }

    private boolean O(c cVar, int i10) {
        androidx.media3.extractor.s0 s0Var;
        if (this.Y || !((s0Var = this.E) == null || s0Var.k() == -9223372036854775807L)) {
            this.Q1 = i10;
            return true;
        }
        if (this.A && !o0()) {
            this.f53274p1 = true;
            return false;
        }
        this.M = this.A;
        this.Z = 0L;
        this.Q1 = 0;
        for (p1 p1Var : this.f53284x) {
            p1Var.b0(false);
        }
        cVar.j(0L, 0L);
        return true;
    }

    private static Map<String, String> P() {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(map);
    }

    private int Q() {
        int iL = 0;
        for (p1 p1Var : this.f53284x) {
            iL += p1Var.L();
        }
        return iL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long R(boolean z10) {
        long jMax = Long.MIN_VALUE;
        for (int i10 = 0; i10 < this.f53284x.length; i10++) {
            if (!z10) {
                g gVar = this.D;
                gVar.getClass();
                if (gVar.f53311c[i10]) {
                    jMax = Math.max(jMax, this.f53284x[i10].E());
                }
            }
        }
        return jMax;
    }

    private static int S(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 2) {
            return 4;
        }
        if (i10 != 3) {
            return i10 != 4 ? 0 : 2;
        }
        return 1;
    }

    private boolean T() {
        int i10 = 0;
        if (this.I == Long.MIN_VALUE) {
            return false;
        }
        N();
        boolean zN = true;
        while (true) {
            p1[] p1VarArr = this.f53284x;
            if (i10 >= p1VarArr.length) {
                return zN;
            }
            g gVar = this.D;
            if (gVar.f53311c[i10] && (gVar.f53310b[i10] || !this.B)) {
                zN &= p1VarArr[i10].N();
            }
            i10++;
        }
    }

    private boolean V() {
        return this.f53273p0 != -9223372036854775807L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X() throws Throwable {
        if (this.f53283w2 || this.A || !this.f53286z || this.E == null) {
            return;
        }
        for (p1 p1Var : this.f53284x) {
            if (p1Var.K() == null) {
                return;
            }
        }
        this.f53276q.e();
        int length = this.f53284x.length;
        int i10 = 0;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            androidx.media3.common.m0 m0VarK = this.f53284x[i12].K();
            m0VarK.getClass();
            int iN = androidx.media3.common.h1.n(m0VarK.f48328p);
            if (S(iN) > S(i11)) {
                i10 = i12;
                i11 = iN;
            }
        }
        q4[] q4VarArr = new q4[length];
        boolean[] zArr = new boolean[length];
        for (int i13 = 0; i13 < length; i13++) {
            androidx.media3.common.m0 m0VarK2 = this.f53284x[i13].K();
            m0VarK2.getClass();
            String str = m0VarK2.f48328p;
            boolean zR = androidx.media3.common.h1.r(str);
            boolean z10 = zR || androidx.media3.common.h1.w(str);
            zArr[i13] = z10;
            this.B = z10 | this.B;
            this.C = this.f53270n != -9223372036854775807L && length == 1 && androidx.media3.common.h1.t(str);
            androidx.media3.extractor.metadata.icy.b bVar = this.f53281v;
            if (bVar != null) {
                if (zR || this.f53285y[i13].f53308b) {
                    androidx.media3.common.g1 g1Var = m0VarK2.f48324l;
                    androidx.media3.common.g1 g1Var2 = g1Var == null ? new androidx.media3.common.g1(bVar) : g1Var.a(bVar);
                    m0.b bVarB = m0VarK2.b();
                    bVarB.s0(g1Var2);
                    m0VarK2 = bVarB.Q();
                }
                if (zR && m0VarK2.f48320h == -1 && m0VarK2.f48321i == -1 && bVar.f55618a != -1) {
                    m0.b bVarB2 = m0VarK2.b();
                    bVarB2.T(bVar.f55618a);
                    m0VarK2 = bVarB2.Q();
                }
            }
            androidx.media3.common.m0 m0VarC = m0VarK2.c(this.f53259c.a(m0VarK2));
            if (i13 != i10) {
                m0.b bVarB3 = m0VarC.b();
                bVarB3.w0(Integer.toString(i10));
                m0VarC = bVarB3.Q();
            }
            q4VarArr[i13] = new q4(Integer.toString(i13), m0VarC);
            this.Q = m0VarC.f48334v | this.Q;
            this.f53284x[i13].f0(this.I);
        }
        this.D = new g(new f2(q4VarArr), zArr);
        if (this.C && this.F == -9223372036854775807L) {
            this.F = this.f53270n;
            this.E = new a(this.E);
        }
        this.f53263g.J(this.F, this.E, this.G);
        this.A = true;
        r0.a aVar = this.f53280u;
        aVar.getClass();
        aVar.h(this);
    }

    private void Y(int i10) {
        N();
        g gVar = this.D;
        boolean[] zArr = gVar.f53312d;
        if (zArr[i10]) {
            return;
        }
        androidx.media3.common.m0 m0VarC = gVar.f53309a.c(i10).c(0);
        this.f53261e.j(androidx.media3.common.h1.n(m0VarC.f48328p), m0VarC, 0, null, this.Z);
        zArr[i10] = true;
    }

    private void Z(int i10) {
        N();
        if (this.f53274p1) {
            if ((!this.B || this.D.f53310b[i10]) && !this.f53284x[i10].Q(false)) {
                this.f53273p0 = 0L;
                this.f53274p1 = false;
                this.M = true;
                this.Z = 0L;
                this.Q1 = 0;
                for (p1 p1Var : this.f53284x) {
                    p1Var.b0(false);
                }
                r0.a aVar = this.f53280u;
                aVar.getClass();
                aVar.m(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        this.f53279t.post(new Runnable() { // from class: androidx.media3.exoplayer.source.f1
            @Override // java.lang.Runnable
            public final void run() {
                this.f53195a.Y = true;
            }
        });
    }

    private androidx.media3.extractor.a1 h0(f fVar) {
        int length = this.f53284x.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (fVar.equals(this.f53285y[i10])) {
                return this.f53284x[i10];
            }
        }
        if (this.f53286z) {
            androidx.media3.common.util.c0.n("ProgressiveMediaPeriod", "Extractor added new track (id=" + fVar.f53307a + ") after finishing tracks.");
            return new androidx.media3.extractor.o();
        }
        p1 p1VarN = p1.n(this.f53264h, this.f53259c, this.f53262f);
        b bVar = new b(p1VarN);
        p1VarN.j0(this);
        int i11 = length + 1;
        f[] fVarArr = (f[]) Arrays.copyOf(this.f53285y, i11);
        fVarArr[length] = fVar;
        this.f53285y = fVarArr;
        p1[] p1VarArr = (p1[]) Arrays.copyOf(this.f53284x, i11);
        p1VarArr[length] = p1VarN;
        this.f53284x = p1VarArr;
        b[] bVarArr = (b[]) Arrays.copyOf(this.f53282w, i11);
        bVarArr[length] = bVar;
        this.f53282w = bVarArr;
        return bVar;
    }

    private boolean k0(boolean[] zArr, long j10, boolean z10) {
        int length = this.f53284x.length;
        for (int i10 = 0; i10 < length; i10++) {
            p1 p1Var = this.f53284x[i10];
            if (this.f53282w[i10].i() && (p1Var.H() != 0 || !z10)) {
                if (!(this.C ? p1Var.d0(p1Var.C()) : p1Var.e0(j10, this.f53275p2)) && (zArr[i10] || !this.B)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(androidx.media3.extractor.s0 s0Var) throws Throwable {
        this.E = this.f53281v == null ? s0Var : new s0.b(-9223372036854775807L);
        this.F = s0Var.k();
        boolean z10 = !this.Y && s0Var.k() == -9223372036854775807L;
        this.G = z10;
        this.H = z10 ? 7 : 1;
        if (this.A) {
            this.f53263g.J(this.F, s0Var, z10);
        } else {
            X();
        }
    }

    private void n0() {
        c cVar = new c(this.f53257a, this.f53258b, this.f53272p, this, this.f53276q);
        if (this.A) {
            com.google.common.base.j0.g0(V());
            long j10 = this.I;
            if (j10 == Long.MIN_VALUE) {
                j10 = this.F;
            }
            if (j10 != -9223372036854775807L && this.f53273p0 > j10) {
                this.f53275p2 = true;
                this.f53273p0 = -9223372036854775807L;
                return;
            }
            androidx.media3.extractor.s0 s0Var = this.E;
            s0Var.getClass();
            cVar.j(s0Var.b(this.f53273p0).f56486a.f56492b, this.f53273p0);
            for (p1 p1Var : this.f53284x) {
                p1Var.h0(this.f53273p0);
            }
            this.f53273p0 = -9223372036854775807L;
        }
        this.Q1 = Q();
        this.f53271o.n(cVar, this, this.f53260d.d(this.H));
    }

    private boolean o0() {
        return this.M || V();
    }

    androidx.media3.extractor.a1 U() {
        return h0(new f(0, true));
    }

    boolean W(int i10) {
        return !o0() && this.f53284x[i10].Q(this.f53275p2);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean a() {
        return !this.f53275p2 && this.f53271o.k() && this.f53276q.f();
    }

    void a0() throws IOException {
        this.f53271o.a(this.f53260d.d(this.H));
    }

    @Override // androidx.media3.extractor.u
    public androidx.media3.extractor.a1 b(int i10, int i11) {
        return h0(new f(i10, false));
    }

    void b0(int i10) throws IOException {
        this.f53284x[i10].S();
        a0();
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long c(long j10, o5 o5Var) {
        N();
        if (!this.E.d()) {
            return 0L;
        }
        s0.a aVarB = this.E.b(j10);
        return o5Var.a(j10, aVarB.f56486a.f56491a, aVarB.f56487b.f56491a);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long d() {
        long jR;
        N();
        if (this.f53275p2 || this.X == 0) {
            return Long.MIN_VALUE;
        }
        if (V()) {
            return this.f53273p0;
        }
        if (this.B) {
            int length = this.f53284x.length;
            jR = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                g gVar = this.D;
                if (gVar.f53310b[i10] && gVar.f53311c[i10] && !this.f53284x[i10].P()) {
                    jR = Math.min(jR, this.f53284x[i10].E());
                }
            }
        } else {
            jR = Long.MAX_VALUE;
        }
        if (jR == Long.MAX_VALUE) {
            jR = R(false);
        }
        return jR == Long.MIN_VALUE ? this.Z : jR;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public void q(c cVar, long j10, long j11, boolean z10) {
        androidx.media3.datasource.k1 k1Var = cVar.f53293c;
        c0 c0Var = new c0(cVar.f53291a, cVar.f53301k, k1Var.v(), k1Var.w(), j10, j11, k1Var.u());
        androidx.media3.exoplayer.upstream.m mVar = this.f53260d;
        long unused = cVar.f53291a;
        mVar.getClass();
        this.f53261e.m(c0Var, 1, -1, null, 0, null, cVar.f53300j, this.F);
        if (z10) {
            return;
        }
        for (p1 p1Var : this.f53284x) {
            p1Var.b0(false);
        }
        if (this.X > 0) {
            r0.a aVar = this.f53280u;
            aVar.getClass();
            aVar.m(this);
        }
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public void e(long j10) {
        if (this.X <= 0 || V() || !T()) {
            return;
        }
        this.f53275p2 = true;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void w(c cVar, long j10, long j11) {
        if (this.F == -9223372036854775807L && this.E != null) {
            long jR = R(true);
            long j12 = jR == Long.MIN_VALUE ? 0L : jR + 10000;
            this.F = j12;
            this.f53263g.J(j12, this.E, this.G);
        }
        androidx.media3.datasource.k1 k1Var = cVar.f53293c;
        c0 c0Var = new c0(cVar.f53291a, cVar.f53301k, k1Var.v(), k1Var.w(), j10, j11, k1Var.u());
        androidx.media3.exoplayer.upstream.m mVar = this.f53260d;
        long unused = cVar.f53291a;
        mVar.getClass();
        this.f53261e.p(c0Var, 1, -1, null, 0, null, cVar.f53300j, this.F);
        this.f53275p2 = true;
        r0.a aVar = this.f53280u;
        aVar.getClass();
        aVar.m(this);
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public boolean f(w3 w3Var) {
        if (this.f53275p2 || this.f53271o.j() || this.f53274p1) {
            return false;
        }
        if ((this.A || this.f53269m != null) && this.X == 0) {
            return false;
        }
        boolean zG = this.f53276q.g();
        if (this.f53271o.k()) {
            return zG;
        }
        n0();
        return true;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public Loader.c h(c cVar, long j10, long j11, IOException iOException, int i10) {
        c cVar2;
        Loader.c cVarI;
        androidx.media3.datasource.k1 k1Var = cVar.f53293c;
        c0 c0Var = new c0(cVar.f53291a, cVar.f53301k, k1Var.v(), k1Var.w(), j10, j11, k1Var.u());
        long jC = this.f53260d.c(new m.d(c0Var, new g0(1, -1, null, 0, null, androidx.media3.common.util.r1.Q2(cVar.f53300j), androidx.media3.common.util.r1.Q2(this.F)), iOException, i10));
        if (jC == -9223372036854775807L) {
            cVarI = Loader.f54080l;
            cVar2 = cVar;
        } else {
            int iQ = Q();
            cVar2 = cVar;
            cVarI = O(cVar2, iQ) ? Loader.i(iQ > this.Q1, jC) : Loader.f54079k;
        }
        boolean zC = cVarI.c();
        this.f53261e.r(c0Var, 1, -1, null, 0, null, cVar2.f53300j, this.F, iOException, !zC);
        if (!zC) {
            androidx.media3.exoplayer.upstream.m mVar = this.f53260d;
            long unused = cVar2.f53291a;
            mVar.getClass();
        }
        return cVarI;
    }

    @Override // androidx.media3.exoplayer.source.r0, androidx.media3.exoplayer.source.r1
    public long g() {
        return d();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.b
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public void n(c cVar, long j10, long j11, int i10) {
        androidx.media3.datasource.k1 k1Var = cVar.f53293c;
        this.f53261e.x(i10 == 0 ? new c0(cVar.f53291a, cVar.f53301k, j10) : new c0(cVar.f53291a, cVar.f53301k, k1Var.v(), k1Var.w(), j10, j11, k1Var.u()), 1, -1, null, 0, null, cVar.f53300j, this.F, i10);
    }

    int i0(int i10, s3 s3Var, DecoderInputBuffer decoderInputBuffer, int i11) {
        if (o0()) {
            return -3;
        }
        Y(i10);
        int iX = this.f53284x[i10].X(s3Var, decoderInputBuffer, i11, this.f53275p2);
        if (iX == -3) {
            Z(i10);
        }
        return iX;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long j(long j10) {
        N();
        boolean[] zArr = this.D.f53310b;
        if (!this.E.d()) {
            j10 = 0;
        }
        this.M = false;
        boolean z10 = this.Z == j10;
        this.Z = j10;
        if (V()) {
            this.f53273p0 = j10;
            return j10;
        }
        if (this.H == 7 || ((!this.f53275p2 && !this.f53271o.k()) || !k0(zArr, j10, z10))) {
            this.f53274p1 = false;
            this.f53273p0 = j10;
            this.f53275p2 = false;
            this.Q = false;
            if (this.f53271o.k()) {
                for (p1 p1Var : this.f53284x) {
                    p1Var.u();
                }
                this.f53271o.g();
                return j10;
            }
            this.f53271o.h();
            for (p1 p1Var2 : this.f53284x) {
                p1Var2.b0(false);
            }
        }
        return j10;
    }

    public void j0() {
        if (this.A) {
            for (p1 p1Var : this.f53284x) {
                p1Var.W();
            }
        }
        this.f53271o.m(this);
        this.f53279t.removeCallbacksAndMessages(null);
        this.f53280u = null;
        this.f53283w2 = true;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long k() {
        if (this.Q) {
            this.Q = false;
            return this.Z;
        }
        if (!this.M) {
            return -9223372036854775807L;
        }
        if (!this.f53275p2 && Q() <= this.Q1) {
            return -9223372036854775807L;
        }
        this.M = false;
        return this.Z;
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long l(long j10) throws Throwable {
        this.I = j10;
        for (p1 p1Var : this.f53284x) {
            p1Var.f0(j10);
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.f
    public void m() {
        for (p1 p1Var : this.f53284x) {
            p1Var.Y();
        }
        this.f53272p.release();
    }

    int m0(int i10, long j10) throws Throwable {
        if (o0()) {
            return 0;
        }
        Y(i10);
        p1 p1Var = this.f53284x[i10];
        int iJ = p1Var.J(j10, this.f53275p2);
        p1Var.k0(iJ);
        if (iJ == 0) {
            Z(i10);
        }
        return iJ;
    }

    @Override // androidx.media3.extractor.u
    public void o() {
        this.f53286z = true;
        this.f53279t.post(this.f53277r);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public f2 p() {
        N();
        return this.D.f53309a;
    }

    @Override // androidx.media3.exoplayer.source.p1.d
    public void r(androidx.media3.common.m0 m0Var) {
        this.f53279t.post(this.f53277r);
    }

    @Override // androidx.media3.exoplayer.source.r0
    public long s(androidx.media3.exoplayer.trackselection.v[] vVarArr, boolean[] zArr, q1[] q1VarArr, boolean[] zArr2, long j10) {
        androidx.media3.exoplayer.trackselection.v vVar;
        N();
        g gVar = this.D;
        f2 f2Var = gVar.f53309a;
        boolean[] zArr3 = gVar.f53311c;
        int i10 = this.X;
        int i11 = 0;
        for (int i12 = 0; i12 < vVarArr.length; i12++) {
            q1 q1Var = q1VarArr[i12];
            if (q1Var != null && (vVarArr[i12] == null || !zArr[i12])) {
                int i13 = ((e) q1Var).f53305a;
                com.google.common.base.j0.g0(zArr3[i13]);
                this.X--;
                zArr3[i13] = false;
                q1VarArr[i12] = null;
            }
        }
        boolean z10 = !this.L ? j10 == 0 || this.C : i10 != 0;
        for (int i14 = 0; i14 < vVarArr.length; i14++) {
            if (q1VarArr[i14] == null && (vVar = vVarArr[i14]) != null) {
                com.google.common.base.j0.g0(vVar.length() == 1);
                com.google.common.base.j0.g0(vVar.d(0) == 0);
                int iE = f2Var.e(vVar.i());
                com.google.common.base.j0.g0(!zArr3[iE]);
                this.X++;
                zArr3[iE] = true;
                this.Q = vVar.n().f48334v | this.Q;
                q1VarArr[i14] = new e(iE);
                zArr2[i14] = true;
                if (this.f53267k) {
                    z10 |= this.L;
                } else if (!z10) {
                    p1 p1Var = this.f53284x[iE];
                    z10 = (p1Var.H() == 0 || p1Var.e0(j10, true)) ? false : true;
                }
            }
        }
        if (this.f53267k) {
            int i15 = 0;
            while (true) {
                b[] bVarArr = this.f53282w;
                if (i15 >= bVarArr.length) {
                    break;
                }
                bVarArr[i15].j(zArr3[i15]);
                i15++;
            }
        }
        if (this.X == 0) {
            this.f53274p1 = false;
            this.M = false;
            this.Q = false;
            if (this.f53271o.k()) {
                p1[] p1VarArr = this.f53284x;
                int length = p1VarArr.length;
                while (i11 < length) {
                    p1VarArr[i11].u();
                    i11++;
                }
                this.f53271o.g();
            } else {
                this.f53275p2 = false;
                for (p1 p1Var2 : this.f53284x) {
                    p1Var2.b0(false);
                }
            }
        } else if (z10) {
            j10 = j(j10);
            while (i11 < q1VarArr.length) {
                if (q1VarArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.L = true;
        return j10;
    }

    @Override // androidx.media3.extractor.u
    public void t(final androidx.media3.extractor.s0 s0Var) {
        this.f53279t.post(new Runnable() { // from class: androidx.media3.exoplayer.source.i1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f53218a.l0(s0Var);
            }
        });
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void u() throws IOException {
        a0();
        if (this.f53275p2 && !this.A) {
            throw ParserException.a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void v(r0.a aVar, long j10) throws Throwable {
        this.f53280u = aVar;
        if (this.f53269m == null) {
            this.f53276q.g();
            n0();
        } else {
            b(this.f53268l, 3).e(this.f53269m);
            l0(new androidx.media3.extractor.n0(new long[]{0}, new long[]{0}, -9223372036854775807L));
            o();
            this.f53273p0 = j10;
        }
    }

    @Override // androidx.media3.exoplayer.source.r0
    public void x(long j10, boolean z10) {
        if (this.C) {
            return;
        }
        N();
        if (V()) {
            return;
        }
        boolean[] zArr = this.D.f53311c;
        int length = this.f53284x.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f53284x[i10].t(j10, z10, zArr[i10]);
        }
    }
}
package androidx.media3.exoplayer.offline;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseIntArray;
import androidx.annotation.q0;
import androidx.media3.common.m0;
import androidx.media3.common.o4;
import androidx.media3.common.q4;
import androidx.media3.common.r4;
import androidx.media3.common.t4;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.x4;
import androidx.media3.common.z0;
import androidx.media3.datasource.m1;
import androidx.media3.datasource.o;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.i5;
import androidx.media3.exoplayer.j;
import androidx.media3.exoplayer.j5;
import androidx.media3.exoplayer.m5;
import androidx.media3.exoplayer.offline.DownloadRequest;
import androidx.media3.exoplayer.source.f2;
import androidx.media3.exoplayer.source.k1;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.trackselection.f0;
import androidx.media3.exoplayer.trackselection.o;
import androidx.media3.exoplayer.trackselection.v;
import androidx.media3.exoplayer.trackselection.y;
import androidx.media3.exoplayer.upstream.d;
import androidx.media3.exoplayer.w3;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import com.google.common.collect.mb;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class DownloadHelper {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final o.e f52415r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Deprecated
    public static final o.e f52416s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f52417t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f52418u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f52419v = 2;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f52420w = "DownloadHelper";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z0.h f52421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    private final s0 f52422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f52423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.media3.exoplayer.trackselection.o f52424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j5 f52425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f52426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SparseIntArray f52427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Handler f52428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final o4.d f52429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f52430j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f52431k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f52432l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f f52433m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private f2[] f52434n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private y.a[] f52435o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List<androidx.media3.exoplayer.trackselection.v>[][] f52436p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List<androidx.media3.exoplayer.trackselection.v>[][] f52437q;

    public static class LiveContentUnsupportedException extends IOException {
    }

    public interface b {
        void a(DownloadHelper downloadHelper, boolean z10);

        void b(DownloadHelper downloadHelper, IOException iOException);
    }

    private static final class c extends androidx.media3.exoplayer.trackselection.c {

        private static final class a implements v.b {
            private a() {
            }

            @Override // androidx.media3.exoplayer.trackselection.v.b
            public androidx.media3.exoplayer.trackselection.v[] a(v.a[] aVarArr, androidx.media3.exoplayer.upstream.d dVar, s0.b bVar, o4 o4Var) {
                androidx.media3.exoplayer.trackselection.v[] vVarArr = new androidx.media3.exoplayer.trackselection.v[aVarArr.length];
                for (int i10 = 0; i10 < aVarArr.length; i10++) {
                    v.a aVar = aVarArr[i10];
                    vVarArr[i10] = aVar == null ? null : new c(aVar.f54044a, aVar.f54045b, 0);
                }
                return vVarArr;
            }

            a(a aVar) {
            }
        }

        public c(q4 q4Var, int[] iArr) {
            super(q4Var, iArr, 0);
        }

        @Override // androidx.media3.exoplayer.trackselection.v
        public int c() {
            return 0;
        }

        @Override // androidx.media3.exoplayer.trackselection.v
        public void r(long j10, long j11, long j12, List<? extends androidx.media3.exoplayer.source.chunk.n> list, androidx.media3.exoplayer.source.chunk.o[] oVarArr) {
        }

        @Override // androidx.media3.exoplayer.trackselection.v
        @q0
        public Object t() {
            return null;
        }

        @Override // androidx.media3.exoplayer.trackselection.v
        public int v() {
            return 0;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        private o.a f52438a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        private m5 f52439b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        private androidx.media3.exoplayer.drm.r f52441d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f52443f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private t4 f52440c = DownloadHelper.f52415r;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @q0
        private com.google.common.base.s0<androidx.media3.exoplayer.util.c> f52442e = null;

        public DownloadHelper a(z0 z0Var) {
            z0.h hVar = z0Var.f49337b;
            hVar.getClass();
            boolean zQ = DownloadHelper.Q(hVar);
            j0.d(zQ || this.f52438a != null);
            s0 s0VarU = (zQ && this.f52438a == null) ? null : DownloadHelper.u(z0Var, this.f52438a, this.f52441d, this.f52442e);
            t4 t4Var = this.f52440c;
            m5 m5Var = this.f52439b;
            return new DownloadHelper(z0Var, s0VarU, t4Var, m5Var != null ? new j.b(m5Var).a() : new g(new i5[0]), this.f52443f);
        }

        public DownloadHelper b(s0 s0Var) {
            z0 z0VarB = s0Var.b();
            t4 t4Var = this.f52440c;
            m5 m5Var = this.f52439b;
            return new DownloadHelper(z0VarB, s0Var, t4Var, m5Var != null ? new j.b(m5Var).a() : new g(new i5[0]), this.f52443f);
        }

        @y5.a
        public d c(@q0 o.a aVar) {
            this.f52438a = aVar;
            return this;
        }

        @y5.a
        public d d(boolean z10) {
            this.f52443f = z10;
            return this;
        }

        @y5.a
        public d e(@q0 androidx.media3.exoplayer.drm.r rVar) {
            this.f52441d = rVar;
            return this;
        }

        @y5.a
        public d f(com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var) {
            this.f52442e = s0Var;
            return this;
        }

        @y5.a
        public d g(@q0 m5 m5Var) {
            this.f52439b = m5Var;
            return this;
        }

        @y5.a
        public d h(t4 t4Var) {
            this.f52440c = t4Var;
            return this;
        }
    }

    private static final class e implements androidx.media3.exoplayer.upstream.d {
        private e() {
        }

        @Override // androidx.media3.exoplayer.upstream.d
        public void a(d.a aVar) {
        }

        @Override // androidx.media3.exoplayer.upstream.d
        public void c(Handler handler, d.a aVar) {
        }

        @Override // androidx.media3.exoplayer.upstream.d
        public long d() {
            return 0L;
        }

        @Override // androidx.media3.exoplayer.upstream.d
        @q0
        public m1 g() {
            return null;
        }

        e(a aVar) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class f implements s0.c, k1.c, r0.a, Handler.Callback {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final int f52444l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f52445m = 2;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final int f52446n = 3;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final int f52447o = 4;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final int f52448p = 1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final int f52449q = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s0 f52450a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final DownloadHelper f52451b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.exoplayer.upstream.b f52452c = new androidx.media3.exoplayer.upstream.i(true, 65536, 0);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ArrayList<r0> f52453d = new ArrayList<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Handler f52454e = r1.M(new Handler.Callback() { // from class: androidx.media3.exoplayer.offline.j
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f52617a.c(message);
            }
        });

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final HandlerThread f52455f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Handler f52456g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public o4 f52457h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public androidx.media3.extractor.s0 f52458i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public r0[] f52459j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f52460k;

        public f(s0 s0Var, DownloadHelper downloadHelper) {
            this.f52450a = s0Var;
            this.f52451b = downloadHelper;
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DownloadHelper");
            this.f52455f = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(handlerThread.getLooper(), this);
            this.f52456g = handler;
            handler.sendEmptyMessage(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c(Message message) {
            if (this.f52460k) {
                return false;
            }
            int i10 = message.what;
            if (i10 == 1) {
                try {
                    this.f52451b.U();
                } catch (ExoPlaybackException e10) {
                    this.f52454e.obtainMessage(2, new IOException(e10)).sendToTarget();
                }
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            e();
            DownloadHelper downloadHelper = this.f52451b;
            Object obj = message.obj;
            r1.o(obj);
            downloadHelper.T((IOException) obj);
            return true;
        }

        @Override // androidx.media3.exoplayer.source.s0.c
        public void G(s0 s0Var, o4 o4Var) {
            r0[] r0VarArr;
            if (this.f52457h != null) {
                return;
            }
            if (o4Var.x(0, new o4.d(), 0L).j()) {
                this.f52454e.obtainMessage(2, new LiveContentUnsupportedException()).sendToTarget();
                return;
            }
            this.f52457h = o4Var;
            this.f52459j = new r0[o4Var.p()];
            int i10 = 0;
            while (true) {
                r0VarArr = this.f52459j;
                if (i10 >= r0VarArr.length) {
                    break;
                }
                r0 r0VarD = this.f52450a.D(new s0.b(o4Var.v(i10)), this.f52452c, 0L);
                this.f52459j[i10] = r0VarD;
                this.f52453d.add(r0VarD);
                i10++;
            }
            for (r0 r0Var : r0VarArr) {
                r0Var.v(this, 0L);
            }
        }

        @Override // androidx.media3.exoplayer.source.k1.c
        public void a(s0 s0Var, androidx.media3.extractor.s0 s0Var2) {
            this.f52458i = s0Var2;
        }

        @Override // androidx.media3.exoplayer.source.r1.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void m(r0 r0Var) {
            if (this.f52453d.contains(r0Var)) {
                this.f52456g.obtainMessage(3, r0Var).sendToTarget();
            }
        }

        public void e() {
            if (this.f52460k) {
                return;
            }
            this.f52460k = true;
            this.f52456g.sendEmptyMessage(4);
        }

        @Override // androidx.media3.exoplayer.source.r0.a
        public void h(r0 r0Var) {
            this.f52453d.remove(r0Var);
            if (this.f52453d.isEmpty()) {
                this.f52456g.removeMessages(2);
                this.f52454e.sendEmptyMessage(1);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 1) {
                s0 s0Var = this.f52450a;
                if (s0Var instanceof k1) {
                    ((k1) s0Var).y0(this);
                }
                this.f52450a.I(this, null, j4.f50578c);
                this.f52456g.sendEmptyMessage(2);
                return true;
            }
            int i11 = 0;
            if (i10 == 2) {
                try {
                    if (this.f52459j == null) {
                        this.f52450a.v();
                    } else {
                        while (i11 < this.f52453d.size()) {
                            this.f52453d.get(i11).u();
                            i11++;
                        }
                    }
                    this.f52456g.sendEmptyMessageDelayed(2, 100L);
                } catch (IOException e10) {
                    this.f52454e.obtainMessage(2, e10).sendToTarget();
                }
                return true;
            }
            if (i10 == 3) {
                r0 r0Var = (r0) message.obj;
                if (this.f52453d.contains(r0Var)) {
                    w3.b bVar = new w3.b();
                    bVar.f(0L);
                    r0Var.f(bVar.d());
                }
                return true;
            }
            if (i10 != 4) {
                return false;
            }
            r0[] r0VarArr = this.f52459j;
            if (r0VarArr != null) {
                int length = r0VarArr.length;
                while (i11 < length) {
                    this.f52450a.r(r0VarArr[i11]);
                    i11++;
                }
            }
            s0 s0Var2 = this.f52450a;
            if (s0Var2 instanceof k1) {
                ((k1) s0Var2).v0();
            }
            this.f52450a.s(this);
            this.f52456g.removeCallbacksAndMessages(null);
            this.f52455f.quit();
            return true;
        }
    }

    private static final class g implements j5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i5[] f52461a;

        @Override // androidx.media3.exoplayer.j5
        public i5[] a() {
            return this.f52461a;
        }

        @Override // androidx.media3.exoplayer.j5
        public void release() {
        }

        @Override // androidx.media3.exoplayer.j5
        public int size() {
            return this.f52461a.length;
        }

        private g(i5[] i5VarArr) {
            this.f52461a = i5VarArr;
        }
    }

    static {
        o.e.a aVarM = o.e.P0.M();
        aVarM.E1(true);
        aVarM.y1(false);
        o.e eVarK = aVarM.K();
        f52415r = eVarK;
        f52416s = eVarK;
    }

    public DownloadHelper(z0 z0Var, @q0 s0 s0Var, t4 t4Var, j5 j5Var) {
        this(z0Var, s0Var, t4Var, j5Var, false);
    }

    @Deprecated
    public static DownloadHelper A(z0 z0Var, t4 t4Var, @q0 m5 m5Var, @q0 o.a aVar) {
        d dVar = new d();
        dVar.c(aVar);
        dVar.h(t4Var);
        dVar.g(m5Var);
        return dVar.a(z0Var);
    }

    @Deprecated
    public static DownloadHelper B(z0 z0Var, t4 t4Var, @q0 m5 m5Var, @q0 o.a aVar, @q0 androidx.media3.exoplayer.drm.r rVar) {
        d dVar = new d();
        dVar.c(aVar);
        dVar.h(t4Var);
        dVar.g(m5Var);
        dVar.e(rVar);
        return dVar.a(z0Var);
    }

    @Deprecated
    public static DownloadHelper C(z0 z0Var, t4 t4Var, @q0 m5 m5Var, @q0 o.a aVar, @q0 androidx.media3.exoplayer.drm.r rVar, boolean z10) {
        d dVar = new d();
        dVar.c(aVar);
        dVar.h(t4Var);
        dVar.g(m5Var);
        dVar.e(rVar);
        dVar.d(z10);
        return dVar.a(z0Var);
    }

    @Deprecated
    public static DownloadHelper D(z0 z0Var, t4 t4Var, @q0 m5 m5Var, @q0 o.a aVar, boolean z10) {
        d dVar = new d();
        dVar.c(aVar);
        dVar.h(t4Var);
        dVar.g(m5Var);
        dVar.d(z10);
        return dVar.a(z0Var);
    }

    @Deprecated
    public static o.e E(Context context) {
        return f52415r;
    }

    private DownloadRequest.b J(String str, @q0 byte[] bArr) {
        z0.h hVar = this.f52421a;
        DownloadRequest.b bVar = new DownloadRequest.b(str, hVar.f49438a);
        bVar.f(hVar.f49439b);
        z0.f fVar = this.f52421a.f49440c;
        bVar.e(fVar != null ? fVar.d() : null);
        bVar.c(this.f52421a.f49443f);
        bVar.d(bArr);
        if (this.f52423c == 2) {
            p();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int length = this.f52436p.length;
            for (int i10 = 0; i10 < length; i10++) {
                arrayList2.clear();
                int length2 = this.f52436p[i10].length;
                for (int i11 = 0; i11 < length2; i11++) {
                    arrayList2.addAll(this.f52436p[i10][i11]);
                }
                arrayList.addAll(this.f52433m.f52459j[i10].i(arrayList2));
            }
            bVar.g(arrayList);
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean Q(z0.h hVar) {
        return r1.i1(hVar.f49438a, hVar.f49439b) == 4;
    }

    private static /* synthetic */ void R() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void S(int i10, f0 f0Var) {
        androidx.media3.common.util.c0.b("DownloadHelper", "Track selections changed, period index: " + i10 + ", tracks [");
        k6 k6VarC = f0Var.f53932d.c();
        for (int i11 = 0; i11 < k6VarC.size(); i11++) {
            x4.a aVar = (x4.a) k6VarC.get(i11);
            androidx.media3.common.util.c0.b("DownloadHelper", "  group [");
            for (int i12 = 0; i12 < aVar.f49183a; i12++) {
                String str = aVar.l(i12) ? "[X]" : "[ ]";
                String strA0 = r1.A0(aVar.f(i12));
                StringBuilder sbA = androidx.constraintlayout.widget.f.a("    ", str, " Track:", i12, ", ");
                sbA.append(m0.l(aVar.e(i12)));
                sbA.append(", supported=");
                sbA.append(strA0);
                androidx.media3.common.util.c0.b("DownloadHelper", sbA.toString());
            }
            androidx.media3.common.util.c0.b("DownloadHelper", "  ]");
        }
        androidx.media3.common.util.c0.b("DownloadHelper", "]");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(final IOException iOException) {
        Handler handler = this.f52428h;
        handler.getClass();
        handler.post(new Runnable() { // from class: androidx.media3.exoplayer.offline.g
            @Override // java.lang.Runnable
            public final void run() {
                DownloadHelper.b(this.f52613a, iOException);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() throws ExoPlaybackException {
        this.f52433m.getClass();
        this.f52433m.f52459j.getClass();
        this.f52433m.f52457h.getClass();
        int i10 = this.f52423c;
        final boolean z10 = false;
        if (i10 == 2) {
            int length = this.f52433m.f52459j.length;
            int size = this.f52425e.size();
            this.f52436p = (List[][]) Array.newInstance((Class<?>) List.class, length, size);
            this.f52437q = (List[][]) Array.newInstance((Class<?>) List.class, length, size);
            for (int i11 = 0; i11 < length; i11++) {
                for (int i12 = 0; i12 < size; i12++) {
                    this.f52436p[i11][i12] = new ArrayList();
                    this.f52437q[i11][i12] = Collections.unmodifiableList(this.f52436p[i11][i12]);
                }
            }
            this.f52434n = new f2[length];
            this.f52435o = new y.a[length];
            for (int i13 = 0; i13 < length; i13++) {
                this.f52434n[i13] = this.f52433m.f52459j[i13].p();
                this.f52424d.i(b0(i13).f53933e);
                y.a[] aVarArr = this.f52435o;
                y.a aVarO = this.f52424d.o();
                aVarO.getClass();
                aVarArr[i13] = aVarO;
            }
            c0();
            z10 = true;
        } else {
            j0.g0(i10 == 1);
            this.f52433m.f52458i.getClass();
            this.f52430j = true;
        }
        Handler handler = this.f52428h;
        handler.getClass();
        handler.post(new Runnable() { // from class: androidx.media3.exoplayer.offline.f
            @Override // java.lang.Runnable
            public final void run() {
                DownloadHelper.d(this.f52611a, z10);
            }
        });
    }

    private void V(DownloadRequest.b bVar, long j10, long j11) {
        long jN1;
        q();
        o4 o4Var = this.f52433m.f52457h;
        o4.d dVar = new o4.d();
        o4.b bVar2 = new o4.b();
        long jLongValue = ((Long) o4Var.s(dVar, bVar2, 0, r1.N1(j10)).second).longValue();
        if (j11 != -9223372036854775807L) {
            jN1 = r1.N1(j11) + jLongValue;
            long j12 = bVar2.f48502d;
            if (j12 != -9223372036854775807L) {
                jN1 = Math.min(jN1, j12 - 1);
            }
        } else {
            jN1 = -9223372036854775807L;
        }
        androidx.media3.extractor.s0 s0Var = this.f52433m.f52458i;
        if (!s0Var.d()) {
            androidx.media3.common.util.c0.n("DownloadHelper", "Cannot set download byte range for progressive stream that is unseekable");
            return;
        }
        long j13 = s0Var.b(jLongValue).f56486a.f56492b;
        long j14 = -1;
        if (jN1 != -9223372036854775807L) {
            long j15 = s0Var.b(jN1).f56487b.f56492b;
            if (jLongValue == jN1 || j13 != j15) {
                j14 = j15 - j13;
            }
        }
        bVar.b(j13, j14);
    }

    private void W(DownloadRequest.b bVar, long j10, long j11) {
        int i10 = this.f52423c;
        if (i10 == 1) {
            V(bVar, j10, j11);
        } else {
            if (i10 != 2) {
                return;
            }
            X(bVar, j10, j11);
        }
    }

    private void X(DownloadRequest.b bVar, long j10, long j11) {
        p();
        o4.d dVarX = this.f52433m.f52457h.x(0, new o4.d(), 0L);
        long jN1 = j10 == -9223372036854775807L ? dVarX.f48531l : r1.N1(j10);
        long j12 = dVarX.f48532m;
        long jN12 = j11 == -9223372036854775807L ? j12 : r1.N1(j11);
        if (j12 != -9223372036854775807L) {
            jN1 = Math.min(jN1, j12);
            jN12 = Math.min(jN12, j12 - jN1);
        }
        bVar.h(jN1, jN12);
    }

    public static /* synthetic */ void a() {
    }

    public static void b(DownloadHelper downloadHelper, IOException iOException) {
        b bVar = downloadHelper.f52432l;
        bVar.getClass();
        bVar.b(downloadHelper, iOException);
    }

    @xc.m({"trackGroupArrays", "trackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline"})
    private f0 b0(int i10) throws ExoPlaybackException {
        f0 f0VarK = this.f52424d.k(this.f52425e.a(), this.f52434n[i10], new s0.b(this.f52433m.f52457h.v(i10)), this.f52433m.f52457h);
        for (int i11 = 0; i11 < f0VarK.f53929a; i11++) {
            androidx.media3.exoplayer.trackselection.v vVar = f0VarK.f53931c[i11];
            if (vVar != null) {
                List<androidx.media3.exoplayer.trackselection.v> list = this.f52436p[i10][i11];
                int i12 = 0;
                while (true) {
                    if (i12 >= list.size()) {
                        list.add(vVar);
                        break;
                    }
                    androidx.media3.exoplayer.trackselection.v vVar2 = list.get(i12);
                    if (vVar2.i().equals(vVar.i())) {
                        this.f52427g.clear();
                        for (int i13 = 0; i13 < vVar2.length(); i13++) {
                            this.f52427g.put(vVar2.d(i13), 0);
                        }
                        for (int i14 = 0; i14 < vVar.length(); i14++) {
                            this.f52427g.put(vVar.d(i14), 0);
                        }
                        int[] iArr = new int[this.f52427g.size()];
                        for (int i15 = 0; i15 < this.f52427g.size(); i15++) {
                            iArr[i15] = this.f52427g.keyAt(i15);
                        }
                        list.set(i12, new c(vVar2.i(), iArr, 0));
                    } else {
                        i12++;
                    }
                }
            }
        }
        if (this.f52426f) {
            S(i10, f0VarK);
        }
        return f0VarK;
    }

    public static /* synthetic */ androidx.media3.exoplayer.drm.r c(androidx.media3.exoplayer.drm.r rVar, z0 z0Var) {
        return rVar;
    }

    @xc.m({"trackGroupArrays", "mappedTrackInfos", "trackSelectionsByPeriodAndRenderer", "immutableTrackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.mediaPeriods"})
    private void c0() {
        this.f52430j = true;
        this.f52431k = true;
    }

    public static void d(DownloadHelper downloadHelper, boolean z10) {
        b bVar = downloadHelper.f52432l;
        bVar.getClass();
        bVar.a(downloadHelper, z10);
    }

    @xc.m({"mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.seekMap", "mediaPreparer.mediaPeriods"})
    private void d0() {
        this.f52430j = true;
    }

    public static /* synthetic */ void e(DownloadHelper downloadHelper, b bVar) {
        downloadHelper.getClass();
        bVar.a(downloadHelper, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @xc.m({"trackGroupArrays", "trackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline"})
    private void n(int i10, t4 t4Var) throws ExoPlaybackException {
        this.f52424d.m(t4Var);
        b0(i10);
        mb it = t4Var.H.values().iterator();
        while (it.hasNext()) {
            this.f52424d.m(t4Var.M().i0((r4) it.next()).K());
            b0(i10);
        }
    }

    @xc.d({"mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.mediaPeriods"})
    private void o() {
        j0.g0(this.f52423c != 0);
        j0.g0(this.f52430j);
    }

    @xc.d({"trackGroupArrays", "mappedTrackInfos", "trackSelectionsByPeriodAndRenderer", "immutableTrackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.mediaPeriods"})
    private void p() {
        j0.g0(this.f52423c == 2);
        j0.g0(this.f52430j);
        j0.g0(this.f52431k);
    }

    @xc.d({"mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.seekMap", "mediaPreparer.mediaPeriods"})
    private void q() {
        j0.g0(this.f52423c == 1);
        j0.g0(this.f52430j);
    }

    public static s0 s(DownloadRequest downloadRequest, o.a aVar) {
        return t(downloadRequest, aVar, null);
    }

    public static s0 t(DownloadRequest downloadRequest, o.a aVar, @q0 androidx.media3.exoplayer.drm.r rVar) {
        return u(downloadRequest.d(), aVar, rVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static s0 u(z0 z0Var, o.a aVar, @q0 final androidx.media3.exoplayer.drm.r rVar, @q0 com.google.common.base.s0<androidx.media3.exoplayer.util.c> s0Var) {
        z0.h hVar = z0Var.f49337b;
        hVar.getClass();
        s0.a bVar = Q(hVar) ? new k1.b(aVar) : new androidx.media3.exoplayer.source.o(aVar, androidx.media3.extractor.x.f57818a);
        if (s0Var != null) {
            bVar.i(s0Var);
        }
        if (rVar != null) {
            bVar.d(new androidx.media3.exoplayer.drm.t() { // from class: androidx.media3.exoplayer.offline.e
                @Override // androidx.media3.exoplayer.drm.t
                public final androidx.media3.exoplayer.drm.r a(z0 z0Var2) {
                    androidx.media3.exoplayer.drm.r rVar2 = rVar;
                    DownloadHelper.c(rVar2, z0Var2);
                    return rVar2;
                }
            });
        }
        return bVar.h(z0Var);
    }

    @Deprecated
    public static DownloadHelper v(Context context, z0 z0Var) {
        z0.h hVar = z0Var.f49337b;
        hVar.getClass();
        j0.d(Q(hVar));
        return new d().a(z0Var);
    }

    @Deprecated
    public static DownloadHelper w(Context context, z0 z0Var, o.a aVar) {
        d dVar = new d();
        dVar.c(aVar);
        return dVar.a(z0Var);
    }

    @Deprecated
    public static DownloadHelper x(Context context, z0 z0Var, o.a aVar, boolean z10) {
        d dVar = new d();
        dVar.c(aVar);
        dVar.d(z10);
        return dVar.a(z0Var);
    }

    @Deprecated
    public static DownloadHelper y(Context context, z0 z0Var, @q0 m5 m5Var, @q0 o.a aVar) {
        d dVar = new d();
        dVar.c(aVar);
        dVar.g(m5Var);
        return dVar.a(z0Var);
    }

    @Deprecated
    public static DownloadHelper z(Context context, z0 z0Var, @q0 m5 m5Var, @q0 o.a aVar, boolean z10) {
        d dVar = new d();
        dVar.c(aVar);
        dVar.g(m5Var);
        dVar.d(z10);
        return dVar.a(z0Var);
    }

    public DownloadRequest F(String str, @q0 byte[] bArr) {
        return J(str, bArr).a();
    }

    public DownloadRequest G(String str, @q0 byte[] bArr, long j10, long j11) {
        DownloadRequest.b bVarJ = J(str, bArr);
        o();
        W(bVarJ, j10, j11);
        return bVarJ.a();
    }

    public DownloadRequest H(@q0 byte[] bArr) {
        return F(this.f52421a.f49438a.toString(), bArr);
    }

    public DownloadRequest I(@q0 byte[] bArr, long j10, long j11) {
        return G(this.f52421a.f49438a.toString(), bArr, j10, j11);
    }

    @q0
    public Object K() {
        if (this.f52423c == 0) {
            return null;
        }
        o();
        if (this.f52433m.f52457h.y() > 0) {
            return this.f52433m.f52457h.x(0, this.f52429i, 0L).f48523d;
        }
        return null;
    }

    public y.a L(int i10) {
        p();
        return this.f52435o[i10];
    }

    public int M() {
        if (this.f52423c == 0) {
            return 0;
        }
        o();
        return this.f52433m.f52459j.length;
    }

    public f2 N(int i10) {
        p();
        return this.f52434n[i10];
    }

    public List<androidx.media3.exoplayer.trackselection.v> O(int i10, int i11) {
        p();
        return this.f52437q[i10][i11];
    }

    public x4 P(int i10) {
        p();
        return androidx.media3.exoplayer.trackselection.d0.b(this.f52435o[i10], this.f52437q[i10]);
    }

    public void Y(final b bVar) {
        j0.g0(this.f52432l == null);
        this.f52432l = bVar;
        if (this.f52423c == 0) {
            this.f52428h.post(new Runnable() { // from class: androidx.media3.exoplayer.offline.h
                @Override // java.lang.Runnable
                public final void run() {
                    DownloadHelper.e(this.f52615a, bVar);
                }
            });
            return;
        }
        s0 s0Var = this.f52422b;
        s0Var.getClass();
        this.f52433m = new f(s0Var, this);
    }

    public void Z() {
        f fVar = this.f52433m;
        if (fVar != null) {
            fVar.e();
        }
        this.f52424d.j();
        this.f52425e.release();
    }

    public void a0(int i10, t4 t4Var) {
        try {
            p();
            r(i10);
            n(i10, t4Var);
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void j(String... strArr) {
        try {
            p();
            o.e.a aVarM = f52415r.M();
            aVarM.W(true);
            for (i5 i5Var : this.f52425e.a()) {
                int iH = i5Var.h();
                aVarM.E0(iH, iH != 1);
            }
            int iM = M();
            for (String str : strArr) {
                aVarM.k0(str);
                o.e eVarK = aVarM.K();
                for (int i10 = 0; i10 < iM; i10++) {
                    n(i10, eVarK);
                }
            }
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void k(boolean z10, String... strArr) {
        try {
            p();
            o.e.a aVarM = f52415r.M();
            aVarM.D0(z10);
            aVarM.W(true);
            for (i5 i5Var : this.f52425e.a()) {
                int iH = i5Var.h();
                aVarM.E0(iH, iH != 3);
            }
            int iM = M();
            for (String str : strArr) {
                aVarM.q0(str);
                o.e eVarK = aVarM.K();
                for (int i10 = 0; i10 < iM; i10++) {
                    n(i10, eVarK);
                }
            }
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void l(int i10, t4 t4Var) {
        try {
            p();
            n(i10, t4Var);
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void m(int i10, int i11, o.e eVar, List<o.g> list) {
        try {
            p();
            o.e.a aVarM = eVar.M();
            int i12 = 0;
            while (i12 < this.f52435o[i10].d()) {
                aVarM.k2(i12, i12 != i11);
                i12++;
            }
            if (list.isEmpty()) {
                n(i10, aVarM.K());
                return;
            }
            f2 f2VarH = this.f52435o[i10].h(i11);
            for (int i13 = 0; i13 < list.size(); i13++) {
                aVarM.n2(i11, f2VarH, list.get(i13));
                n(i10, aVarM.K());
            }
        } catch (ExoPlaybackException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void r(int i10) {
        p();
        for (int i11 = 0; i11 < this.f52425e.size(); i11++) {
            this.f52436p[i10][i11].clear();
        }
    }

    public DownloadHelper(z0 z0Var, @q0 s0 s0Var, t4 t4Var, j5 j5Var, boolean z10) {
        z0.h hVar = z0Var.f49337b;
        hVar.getClass();
        this.f52421a = hVar;
        this.f52422b = s0Var;
        this.f52423c = s0Var == null ? 0 : s0Var instanceof k1 ? 1 : 2;
        androidx.media3.exoplayer.trackselection.o oVar = new androidx.media3.exoplayer.trackselection.o(t4Var, new c.a());
        this.f52424d = oVar;
        this.f52425e = j5Var;
        this.f52426f = z10;
        this.f52427g = new SparseIntArray();
        oVar.e(new i(), new e());
        this.f52428h = r1.M(null);
        this.f52429i = new o4.d();
    }
}
package androidx.media3.exoplayer.drm;

import android.annotation.SuppressLint;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.n0;
import androidx.media3.exoplayer.drm.p0;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.drm.x;
import androidx.media3.exoplayer.upstream.m;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
class DefaultDrmSession implements DrmSession {
    private static final String G = "DefaultDrmSession";
    private static final int H = 1;
    private static final int I = 2;
    private static final int J = 60;

    @androidx.annotation.q0
    private DrmSession.DrmSessionException A;

    @androidx.annotation.q0
    private byte[] B;
    private byte[] C;

    @androidx.annotation.q0
    private x.b D;

    @androidx.annotation.q0
    @androidx.annotation.b0("keyRequestInfoLock")
    private n0.b E;

    @androidx.annotation.q0
    private x.h F;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    public final List<DrmInitData.SchemeData> f51605f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f51606g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f51607h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f51608i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f51609j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f51610k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f51611l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final HashMap<String, String> f51612m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final androidx.media3.common.util.s<q.a> f51613n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.m f51614o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j4 f51615p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p0 f51616q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final UUID f51617r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Looper f51618s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final e f51619t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f51620u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f51621v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f51622w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.q0
    private HandlerThread f51623x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.q0
    private c f51624y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.annotation.q0
    private androidx.media3.decoder.b f51625z;

    public static final class UnexpectedDrmSessionException extends IOException {
        public UnexpectedDrmSessionException(@androidx.annotation.q0 Throwable th) {
            super(th);
        }
    }

    public interface a {
        void a(Exception exc, boolean z10);

        void b();

        void c(DefaultDrmSession defaultDrmSession);
    }

    public interface b {
        void a(DefaultDrmSession defaultDrmSession, int i10);

        void b(DefaultDrmSession defaultDrmSession, int i10);
    }

    @SuppressLint({"HandlerLeak"})
    private class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.b0("this")
        private boolean f51626a;

        public c(Looper looper) {
            super(looper);
        }

        private boolean a(Message message, MediaDrmCallbackException mediaDrmCallbackException) {
            d dVar = (d) message.obj;
            if (dVar.f51629b) {
                int i10 = dVar.f51632e + 1;
                dVar.f51632e = i10;
                if (i10 <= DefaultDrmSession.this.f51614o.d(3)) {
                    androidx.media3.exoplayer.source.c0 c0Var = new androidx.media3.exoplayer.source.c0(dVar.f51628a, mediaDrmCallbackException.f51683a, mediaDrmCallbackException.f51684b, mediaDrmCallbackException.f51685c, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - dVar.f51630c, mediaDrmCallbackException.f51686d);
                    long jC = DefaultDrmSession.this.f51614o.c(new m.d(c0Var, new androidx.media3.exoplayer.source.g0(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), dVar.f51632e));
                    if (jC == -9223372036854775807L) {
                        return false;
                    }
                    synchronized (DefaultDrmSession.this.f51620u) {
                        try {
                            if (DefaultDrmSession.this.E != null) {
                                DefaultDrmSession.this.E.c(c0Var);
                            }
                        } finally {
                        }
                    }
                    synchronized (this) {
                        try {
                            if (this.f51626a) {
                                return false;
                            }
                            sendMessageDelayed(Message.obtain(message), jC);
                            return true;
                        } finally {
                        }
                    }
                }
            }
            return false;
        }

        void b(int i10, Object obj, boolean z10) {
            obtainMessage(i10, new d(androidx.media3.exoplayer.source.c0.b(), z10, SystemClock.elapsedRealtime(), obj)).sendToTarget();
        }

        public synchronized void c() {
            removeCallbacksAndMessages(null);
            this.f51626a = true;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Object objB;
            d dVar = (d) message.obj;
            try {
                int i10 = message.what;
                if (i10 == 1) {
                    objB = DefaultDrmSession.this.f51616q.b(DefaultDrmSession.this.f51617r, (x.h) dVar.f51631d);
                } else {
                    if (i10 != 2) {
                        throw new RuntimeException();
                    }
                    p0.b bVarA = DefaultDrmSession.this.f51616q.a(DefaultDrmSession.this.f51617r, (x.b) dVar.f51631d);
                    synchronized (DefaultDrmSession.this.f51620u) {
                        try {
                            if (DefaultDrmSession.this.E != null && bVarA.f51744b != null) {
                                DefaultDrmSession.this.E.c(bVarA.f51744b.a(dVar.f51628a, SystemClock.elapsedRealtime() - dVar.f51630c));
                            }
                        } finally {
                        }
                    }
                    objB = bVarA;
                }
            } catch (MediaDrmCallbackException e10) {
                boolean zA = a(message, e10);
                objB = e10;
                if (zA) {
                    return;
                }
            } catch (Exception e11) {
                androidx.media3.common.util.c0.o("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e11);
                objB = e11;
            }
            androidx.media3.exoplayer.upstream.m mVar = DefaultDrmSession.this.f51614o;
            long j10 = dVar.f51628a;
            mVar.getClass();
            synchronized (this) {
                try {
                    if (!this.f51626a) {
                        DefaultDrmSession.this.f51619t.obtainMessage(message.what, Pair.create(dVar.f51631d, objB)).sendToTarget();
                    }
                } finally {
                }
            }
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f51628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f51629b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f51630c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f51631d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51632e;

        public d(long j10, boolean z10, long j11, Object obj) {
            this.f51628a = j10;
            this.f51629b = z10;
            this.f51630c = j11;
            this.f51631d = obj;
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Pair pair = (Pair) message.obj;
            Object obj = pair.first;
            Object obj2 = pair.second;
            int i10 = message.what;
            if (i10 == 1) {
                DefaultDrmSession.this.G(obj, obj2);
            } else {
                if (i10 != 2) {
                    return;
                }
                DefaultDrmSession.this.A(obj, obj2);
            }
        }
    }

    public DefaultDrmSession(UUID uuid, x xVar, a aVar, b bVar, @androidx.annotation.q0 List<DrmInitData.SchemeData> list, int i10, boolean z10, boolean z11, @androidx.annotation.q0 byte[] bArr, HashMap<String, String> map, p0 p0Var, Looper looper, androidx.media3.exoplayer.upstream.m mVar, j4 j4Var) {
        if (i10 == 1 || i10 == 3) {
            bArr.getClass();
        }
        this.f51617r = uuid;
        this.f51607h = aVar;
        this.f51608i = bVar;
        this.f51606g = xVar;
        this.f51609j = i10;
        this.f51610k = z10;
        this.f51611l = z11;
        if (bArr != null) {
            this.C = bArr;
            this.f51605f = null;
        } else {
            list.getClass();
            this.f51605f = Collections.unmodifiableList(list);
        }
        this.f51612m = map;
        this.f51616q = p0Var;
        this.f51613n = new androidx.media3.common.util.s<>();
        this.f51614o = mVar;
        this.f51615p = j4Var;
        this.f51621v = 2;
        this.f51618s = looper;
        this.f51619t = new e(looper);
        this.f51620u = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(Object obj, Object obj2) {
        final n0 n0VarD;
        if (obj == this.D && y()) {
            this.D = null;
            synchronized (this.f51620u) {
                n0.b bVar = this.E;
                bVar.getClass();
                n0VarD = bVar.d();
                this.E = null;
            }
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                B((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = ((p0.b) obj2).f51743a;
                if (this.f51609j == 3) {
                    x xVar = this.f51606g;
                    byte[] bArr2 = this.C;
                    r1.o(bArr2);
                    xVar.k(bArr2, bArr);
                    u(new androidx.media3.exoplayer.drm.c());
                    return;
                }
                byte[] bArrK = this.f51606g.k(this.B, bArr);
                int i10 = this.f51609j;
                if ((i10 == 2 || (i10 == 0 && this.C != null)) && bArrK != null && bArrK.length != 0) {
                    this.C = bArrK;
                }
                this.f51621v = 4;
                u(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.drm.d
                    @Override // androidx.media3.common.util.r
                    public final void accept(Object obj3) {
                        ((q.a) obj3).h(n0VarD);
                    }
                });
            } catch (Exception e10) {
                e = e10;
                B(e, true);
            } catch (NoSuchMethodError e11) {
                e = e11;
                B(e, true);
            }
        }
    }

    private void B(Throwable th, boolean z10) {
        if ((th instanceof NotProvisionedException) || u.d(th)) {
            this.f51607h.c(this);
        } else {
            z(th, z10 ? 1 : 2);
        }
    }

    private void C() {
        if (this.f51609j == 0 && this.f51621v == 4) {
            r1.o(this.B);
            v(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(Object obj, Object obj2) {
        if (obj == this.F) {
            if (this.f51621v == 2 || y()) {
                this.F = null;
                if (obj2 instanceof Exception) {
                    this.f51607h.a((Exception) obj2, false);
                    return;
                }
                try {
                    this.f51606g.n(((p0.b) obj2).f51743a);
                    this.f51607h.b();
                } catch (Exception e10) {
                    this.f51607h.a(e10, true);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
    @xc.e(expression = {"sessionId"}, result = true)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean H() {
        if (y()) {
            return true;
        }
        try {
            byte[] bArrE = this.f51606g.e();
            this.B = bArrE;
            this.f51606g.l(bArrE, this.f51615p);
            this.f51625z = this.f51606g.p(this.B);
            final int i10 = 3;
            this.f51621v = 3;
            u(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.drm.b
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    ((q.a) obj).k(3);
                }
            });
            this.B.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.f51607h.c(this);
            return false;
        } catch (Exception e10) {
            e = e10;
            if (u.d(e)) {
                z(e, 1);
                return false;
            }
            this.f51607h.c(this);
            return false;
        } catch (NoSuchMethodError e11) {
            e = e11;
            if (u.d(e)) {
            }
        }
    }

    private void I(byte[] bArr, int i10, boolean z10) {
        try {
            synchronized (this.f51620u) {
                try {
                    n0.b bVar = new n0.b();
                    this.E = bVar;
                    List<DrmInitData.SchemeData> list = this.f51605f;
                    if (list != null) {
                        bVar.e(list);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.D = this.f51606g.v(bArr, this.f51605f, i10, this.f51612m);
            c cVar = this.f51624y;
            r1.o(cVar);
            x.b bVar2 = this.D;
            bVar2.getClass();
            cVar.b(2, bVar2, z10);
        } catch (Exception | NoSuchMethodError e10) {
            B(e10, true);
        }
    }

    @xc.m({"sessionId", "offlineLicenseKeySetId"})
    private boolean K() {
        try {
            this.f51606g.f(this.B, this.C);
            return true;
        } catch (Exception | NoSuchMethodError e10) {
            z(e10, 1);
            return false;
        }
    }

    private void L() {
        if (Thread.currentThread() != this.f51618s.getThread()) {
            androidx.media3.common.util.c0.o("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f51618s.getThread().getName(), new IllegalStateException());
        }
    }

    private void u(androidx.media3.common.util.r<q.a> rVar) {
        Iterator it = this.f51613n.d().iterator();
        while (it.hasNext()) {
            rVar.accept((q.a) it.next());
        }
    }

    @xc.m({"sessionId"})
    private void v(boolean z10) {
        if (this.f51611l) {
            return;
        }
        byte[] bArr = this.B;
        r1.o(bArr);
        byte[] bArr2 = bArr;
        int i10 = this.f51609j;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2) {
                if (this.C == null || K()) {
                    I(bArr2, 2, z10);
                    return;
                }
                return;
            }
            if (i10 != 3) {
                return;
            }
            this.C.getClass();
            this.B.getClass();
            I(this.C, 3, z10);
            return;
        }
        if (this.C == null) {
            I(bArr2, 1, z10);
            return;
        }
        if (this.f51621v == 4 || K()) {
            long jW = w();
            if (this.f51609j == 0 && jW <= 60) {
                androidx.media3.common.util.c0.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + jW);
                I(bArr2, 2, z10);
                return;
            }
            if (jW <= 0) {
                z(new KeysExpiredException(), 2);
            } else {
                this.f51621v = 4;
                u(new f());
            }
        }
    }

    private long w() {
        if (!androidx.media3.common.z.f49306v2.equals(this.f51617r)) {
            return Long.MAX_VALUE;
        }
        Pair<Long, Long> pairB = w0.b(this);
        pairB.getClass();
        return Math.min(((Long) pairB.first).longValue(), ((Long) pairB.second).longValue());
    }

    @xc.e(expression = {"sessionId"}, result = true)
    private boolean y() {
        int i10 = this.f51621v;
        return i10 == 3 || i10 == 4;
    }

    private void z(final Throwable th, int i10) {
        this.A = new DrmSession.DrmSessionException(th, u.b(th, i10));
        androidx.media3.common.util.c0.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            u(new androidx.media3.common.util.r() { // from class: androidx.media3.exoplayer.drm.e
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    ((q.a) obj).l((Exception) th);
                }
            });
        } else {
            if (!(th instanceof Error)) {
                throw new IllegalStateException("Unexpected Throwable subclass", th);
            }
            if (!u.e(th) && !u.d(th)) {
                throw ((Error) th);
            }
        }
        if (this.f51621v != 4) {
            this.f51621v = 1;
        }
    }

    void D(int i10) {
        if (i10 != 2) {
            return;
        }
        C();
    }

    void E() {
        if (H()) {
            v(true);
        }
    }

    void F(Exception exc, boolean z10) {
        z(exc, z10 ? 1 : 3);
    }

    void J() {
        this.F = this.f51606g.c();
        c cVar = this.f51624y;
        r1.o(cVar);
        x.h hVar = this.F;
        hVar.getClass();
        cVar.b(1, hVar, true);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean a() {
        L();
        return this.f51610k;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    @androidx.annotation.q0
    public final androidx.media3.decoder.b c() {
        L();
        return this.f51625z;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    @androidx.annotation.q0
    public Map<String, String> d() {
        L();
        byte[] bArr = this.B;
        if (bArr == null) {
            return null;
        }
        return this.f51606g.b(bArr);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public void e(@androidx.annotation.q0 q.a aVar) {
        L();
        int i10 = this.f51622w;
        if (i10 <= 0) {
            androidx.media3.common.util.c0.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i11 = i10 - 1;
        this.f51622w = i11;
        if (i11 == 0) {
            this.f51621v = 0;
            e eVar = this.f51619t;
            r1.o(eVar);
            eVar.removeCallbacksAndMessages(null);
            this.f51624y.c();
            this.f51624y = null;
            this.f51623x.quit();
            this.f51623x = null;
            this.f51625z = null;
            this.A = null;
            this.D = null;
            synchronized (this.f51620u) {
                this.E = null;
            }
            this.F = null;
            byte[] bArr = this.B;
            if (bArr != null) {
                this.f51606g.s(bArr);
                this.B = null;
            }
        }
        if (aVar != null) {
            this.f51613n.c(aVar);
            if (this.f51613n.o4(aVar) == 0) {
                aVar.m();
            }
        }
        this.f51608i.b(this, this.f51622w);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final UUID f() {
        L();
        return this.f51617r;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    @androidx.annotation.q0
    public byte[] g() {
        L();
        return this.C;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    @androidx.annotation.q0
    public final DrmSession.DrmSessionException getError() {
        L();
        if (this.f51621v == 1) {
            return this.A;
        }
        return null;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public final int getState() {
        L();
        return this.f51621v;
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public void h(@androidx.annotation.q0 q.a aVar) {
        L();
        if (this.f51622w < 0) {
            androidx.media3.common.util.c0.d("DefaultDrmSession", "Session reference count less than zero: " + this.f51622w);
            this.f51622w = 0;
        }
        if (aVar != null) {
            this.f51613n.b(aVar);
        }
        int i10 = this.f51622w + 1;
        this.f51622w = i10;
        if (i10 == 1) {
            com.google.common.base.j0.g0(this.f51621v == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.f51623x = handlerThread;
            handlerThread.start();
            this.f51624y = new c(this.f51623x.getLooper());
            if (H()) {
                v(true);
            }
        } else if (aVar != null && y() && this.f51613n.o4(aVar) == 1) {
            aVar.k(this.f51621v);
        }
        this.f51608i.a(this, this.f51622w);
    }

    @Override // androidx.media3.exoplayer.drm.DrmSession
    public boolean i(String str) {
        L();
        x xVar = this.f51606g;
        byte[] bArr = this.B;
        bArr.getClass();
        return xVar.r(bArr, str);
    }

    public boolean x(byte[] bArr) {
        L();
        return Arrays.equals(this.B, bArr);
    }
}
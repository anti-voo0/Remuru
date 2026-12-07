package androidx.media3.exoplayer.drm;

import android.annotation.SuppressLint;
import android.media.ResourceBusyException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.drm.r;
import androidx.media3.exoplayer.drm.x;
import com.google.common.collect.k6;
import com.google.common.collect.mb;
import com.google.common.collect.y6;
import com.google.common.collect.y9;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@h1
public class DefaultDrmSessionManager implements r {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 3;
    public static final int E = 3;
    public static final long F = 300000;
    private static final String G = "DefaultDrmSessionMgr";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f51634z = "PRCustomData";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UUID f51635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x.g f51636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p0 f51637d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, String> f51638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f51639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f51640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f51641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final g f51642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final androidx.media3.exoplayer.upstream.m f51643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final h f51644k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f51645l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List<DefaultDrmSession> f51646m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set<f> f51647n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set<DefaultDrmSession> f51648o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f51649p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    private x f51650q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.q0
    private DefaultDrmSession f51651r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.q0
    private DefaultDrmSession f51652s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Looper f51653t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Handler f51654u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f51655v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.q0
    private byte[] f51656w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private j4 f51657x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.q0
    volatile d f51658y;

    public static final class MissingSchemeDataException extends Exception {
        private MissingSchemeDataException(UUID uuid) {
            super("Media does not support uuid: " + uuid);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f51662d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap<String, String> f51659a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UUID f51660b = androidx.media3.common.z.f49306v2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private x.g f51661c = l0.f51716k;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int[] f51663e = new int[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f51664f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private androidx.media3.exoplayer.upstream.m f51665g = new androidx.media3.exoplayer.upstream.l(-1);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f51666h = 300000;

        public DefaultDrmSessionManager a(p0 p0Var) {
            return new DefaultDrmSessionManager(this.f51660b, this.f51661c, p0Var, this.f51659a, this.f51662d, this.f51663e, this.f51664f, this.f51665g, this.f51666h);
        }

        @y5.a
        public b b(@androidx.annotation.q0 Map<String, String> map) {
            this.f51659a.clear();
            if (map != null) {
                this.f51659a.putAll(map);
            }
            return this;
        }

        @y5.a
        public b c(androidx.media3.exoplayer.upstream.m mVar) {
            mVar.getClass();
            this.f51665g = mVar;
            return this;
        }

        @y5.a
        public b d(boolean z10) {
            this.f51662d = z10;
            return this;
        }

        @y5.a
        public b e(boolean z10) {
            this.f51664f = z10;
            return this;
        }

        @y5.a
        public b f(long j10) {
            com.google.common.base.j0.d(j10 > 0 || j10 == -9223372036854775807L);
            this.f51666h = j10;
            return this;
        }

        @y5.a
        public b g(int... iArr) {
            for (int i10 : iArr) {
                boolean z10 = true;
                if (i10 != 2 && i10 != 1) {
                    z10 = false;
                }
                com.google.common.base.j0.d(z10);
            }
            this.f51663e = (int[]) iArr.clone();
            return this;
        }

        @y5.a
        public b h(UUID uuid, x.g gVar) {
            uuid.getClass();
            this.f51660b = uuid;
            gVar.getClass();
            this.f51661c = gVar;
            return this;
        }
    }

    private class c implements x.d {
        private c() {
        }

        @Override // androidx.media3.exoplayer.drm.x.d
        public void a(x xVar, @androidx.annotation.q0 byte[] bArr, int i10, int i11, @androidx.annotation.q0 byte[] bArr2) {
            d dVar = DefaultDrmSessionManager.this.f51658y;
            dVar.getClass();
            dVar.obtainMessage(i10, bArr).sendToTarget();
        }
    }

    @SuppressLint({"HandlerLeak"})
    private class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            byte[] bArr = (byte[]) message.obj;
            if (bArr == null) {
                return;
            }
            for (DefaultDrmSession defaultDrmSession : DefaultDrmSessionManager.this.f51646m) {
                if (defaultDrmSession.x(bArr)) {
                    defaultDrmSession.D(message.what);
                    return;
                }
            }
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    /* JADX INFO: Access modifiers changed from: private */
    class f implements r.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private final q.a f51669b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private DrmSession f51670c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f51671d;

        public f(@androidx.annotation.q0 q.a aVar) {
            this.f51669b = aVar;
        }

        public static void c(f fVar, androidx.media3.common.m0 m0Var) {
            if (DefaultDrmSessionManager.this.f51649p == 0 || fVar.f51671d) {
                return;
            }
            DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
            Looper looper = defaultDrmSessionManager.f51653t;
            looper.getClass();
            fVar.f51670c = defaultDrmSessionManager.s(looper, fVar.f51669b, m0Var, false);
            DefaultDrmSessionManager.this.f51647n.add(fVar);
        }

        public static /* synthetic */ void d(f fVar) {
            if (fVar.f51671d) {
                return;
            }
            DrmSession drmSession = fVar.f51670c;
            if (drmSession != null) {
                drmSession.e(fVar.f51669b);
            }
            DefaultDrmSessionManager.this.f51647n.remove(fVar);
            fVar.f51671d = true;
        }

        public void e(final androidx.media3.common.m0 m0Var) {
            Handler handler = DefaultDrmSessionManager.this.f51654u;
            handler.getClass();
            handler.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.g
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.f.c(this.f51698a, m0Var);
                }
            });
        }

        @Override // androidx.media3.exoplayer.drm.r.b
        public void release() {
            Handler handler = DefaultDrmSessionManager.this.f51654u;
            handler.getClass();
            r1.a2(handler, new Runnable() { // from class: androidx.media3.exoplayer.drm.h
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultDrmSessionManager.f.d(this.f51702a);
                }
            });
        }
    }

    private class g implements DefaultDrmSession.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<DefaultDrmSession> f51673a = new HashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private DefaultDrmSession f51674b;

        public g() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void a(Exception exc, boolean z10) {
            this.f51674b = null;
            k6 k6VarZ = k6.z(this.f51673a);
            this.f51673a.clear();
            mb it = k6VarZ.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).F(exc, z10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void b() {
            this.f51674b = null;
            k6 k6VarZ = k6.z(this.f51673a);
            this.f51673a.clear();
            mb it = k6VarZ.iterator();
            while (it.hasNext()) {
                ((DefaultDrmSession) it.next()).E();
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.a
        public void c(DefaultDrmSession defaultDrmSession) {
            this.f51673a.add(defaultDrmSession);
            if (this.f51674b != null) {
                return;
            }
            this.f51674b = defaultDrmSession;
            defaultDrmSession.J();
        }

        public void d(DefaultDrmSession defaultDrmSession) {
            this.f51673a.remove(defaultDrmSession);
            if (this.f51674b == defaultDrmSession) {
                this.f51674b = null;
                if (this.f51673a.isEmpty()) {
                    return;
                }
                DefaultDrmSession next = this.f51673a.iterator().next();
                this.f51674b = next;
                next.J();
            }
        }
    }

    private class h implements DefaultDrmSession.b {
        private h() {
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.b
        public void a(DefaultDrmSession defaultDrmSession, int i10) {
            if (DefaultDrmSessionManager.this.f51645l != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f51648o.remove(defaultDrmSession);
                Handler handler = DefaultDrmSessionManager.this.f51654u;
                handler.getClass();
                handler.removeCallbacksAndMessages(defaultDrmSession);
            }
        }

        @Override // androidx.media3.exoplayer.drm.DefaultDrmSession.b
        public void b(final DefaultDrmSession defaultDrmSession, int i10) {
            if (i10 == 1 && DefaultDrmSessionManager.this.f51649p > 0 && DefaultDrmSessionManager.this.f51645l != -9223372036854775807L) {
                DefaultDrmSessionManager.this.f51648o.add(defaultDrmSession);
                Handler handler = DefaultDrmSessionManager.this.f51654u;
                handler.getClass();
                handler.postAtTime(new Runnable() { // from class: androidx.media3.exoplayer.drm.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        defaultDrmSession.e(null);
                    }
                }, defaultDrmSession, SystemClock.uptimeMillis() + DefaultDrmSessionManager.this.f51645l);
            } else if (i10 == 0) {
                DefaultDrmSessionManager.this.f51646m.remove(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f51651r == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f51651r = null;
                }
                if (DefaultDrmSessionManager.this.f51652s == defaultDrmSession) {
                    DefaultDrmSessionManager.this.f51652s = null;
                }
                DefaultDrmSessionManager.this.f51642i.d(defaultDrmSession);
                if (DefaultDrmSessionManager.this.f51645l != -9223372036854775807L) {
                    Handler handler2 = DefaultDrmSessionManager.this.f51654u;
                    handler2.getClass();
                    handler2.removeCallbacksAndMessages(defaultDrmSession);
                    DefaultDrmSessionManager.this.f51648o.remove(defaultDrmSession);
                }
            }
            DefaultDrmSessionManager.this.B();
        }
    }

    private void A(Looper looper) {
        if (this.f51658y == null) {
            this.f51658y = new d(looper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        if (this.f51650q != null && this.f51649p == 0 && this.f51646m.isEmpty() && this.f51647n.isEmpty()) {
            x xVar = this.f51650q;
            xVar.getClass();
            xVar.release();
            this.f51650q = null;
        }
    }

    private void C() {
        mb it = y6.B(this.f51648o).iterator();
        while (it.hasNext()) {
            ((DrmSession) it.next()).e(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void D() {
        mb it = y6.B(this.f51647n).iterator();
        while (it.hasNext()) {
            ((f) it.next()).release();
        }
    }

    private void F(DrmSession drmSession, @androidx.annotation.q0 q.a aVar) {
        drmSession.e(aVar);
        if (this.f51645l != -9223372036854775807L) {
            drmSession.e(null);
        }
    }

    private void G(boolean z10) {
        if (z10 && this.f51653t == null) {
            androidx.media3.common.util.c0.o("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = this.f51653t;
        looper.getClass();
        if (threadCurrentThread != looper.getThread()) {
            androidx.media3.common.util.c0.o("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.f51653t.getThread().getName(), new IllegalStateException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @androidx.annotation.q0
    public DrmSession s(Looper looper, @androidx.annotation.q0 q.a aVar, androidx.media3.common.m0 m0Var, boolean z10) {
        List<DrmInitData.SchemeData> listX;
        A(looper);
        DrmInitData drmInitData = m0Var.f48332t;
        if (drmInitData == null) {
            return z(androidx.media3.common.h1.n(m0Var.f48328p), z10);
        }
        DefaultDrmSession defaultDrmSession = null;
        Object[] objArr = 0;
        if (this.f51656w == null) {
            drmInitData.getClass();
            listX = x(drmInitData, this.f51635b, false);
            if (((ArrayList) listX).isEmpty()) {
                MissingSchemeDataException missingSchemeDataException = new MissingSchemeDataException(this.f51635b);
                androidx.media3.common.util.c0.e("DefaultDrmSessionMgr", "DRM error", missingSchemeDataException);
                if (aVar != null) {
                    aVar.l(missingSchemeDataException);
                }
                return new w(new DrmSession.DrmSessionException(missingSchemeDataException, 6003));
            }
        } else {
            listX = null;
        }
        if (this.f51639f) {
            Iterator<DefaultDrmSession> it = this.f51646m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                DefaultDrmSession next = it.next();
                if (Objects.equals(next.f51605f, listX)) {
                    defaultDrmSession = next;
                    break;
                }
            }
        } else {
            defaultDrmSession = this.f51652s;
        }
        if (defaultDrmSession != null) {
            defaultDrmSession.h(aVar);
            return defaultDrmSession;
        }
        DefaultDrmSession defaultDrmSessionW = w(listX, false, aVar, z10);
        if (!this.f51639f) {
            this.f51652s = defaultDrmSessionW;
        }
        this.f51646m.add(defaultDrmSessionW);
        return defaultDrmSessionW;
    }

    private static boolean t(DrmSession drmSession) {
        if (drmSession.getState() != 1) {
            return false;
        }
        DrmSession.DrmSessionException error = drmSession.getError();
        error.getClass();
        Throwable cause = error.getCause();
        return (cause instanceof ResourceBusyException) || u.e(cause);
    }

    private boolean u(DrmInitData drmInitData) {
        if (this.f51656w != null) {
            return true;
        }
        if (((ArrayList) x(drmInitData, this.f51635b, true)).isEmpty()) {
            if (drmInitData.f47514d != 1 || !drmInitData.k(0).d(androidx.media3.common.z.f49296t2)) {
                return false;
            }
            androidx.media3.common.util.c0.n("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + this.f51635b);
        }
        String str = drmInitData.f47513c;
        if (str == null || "cenc".equals(str) || "cbcs".equals(str)) {
            return true;
        }
        return ("cbc1".equals(str) || "cens".equals(str)) ? false : true;
    }

    private DefaultDrmSession v(@androidx.annotation.q0 List<DrmInitData.SchemeData> list, boolean z10, @androidx.annotation.q0 q.a aVar) {
        this.f51650q.getClass();
        boolean z11 = this.f51641h | z10;
        UUID uuid = this.f51635b;
        x xVar = this.f51650q;
        g gVar = this.f51642i;
        h hVar = this.f51644k;
        int i10 = this.f51655v;
        byte[] bArr = this.f51656w;
        HashMap<String, String> map = this.f51638e;
        p0 p0Var = this.f51637d;
        Looper looper = this.f51653t;
        looper.getClass();
        androidx.media3.exoplayer.upstream.m mVar = this.f51643j;
        j4 j4Var = this.f51657x;
        j4Var.getClass();
        DefaultDrmSession defaultDrmSession = new DefaultDrmSession(uuid, xVar, gVar, hVar, list, i10, z11, z10, bArr, map, p0Var, looper, mVar, j4Var);
        defaultDrmSession.h(aVar);
        if (this.f51645l != -9223372036854775807L) {
            defaultDrmSession.h(null);
        }
        return defaultDrmSession;
    }

    private DefaultDrmSession w(@androidx.annotation.q0 List<DrmInitData.SchemeData> list, boolean z10, @androidx.annotation.q0 q.a aVar, boolean z11) {
        DefaultDrmSession defaultDrmSessionV = v(list, z10, aVar);
        if (t(defaultDrmSessionV) && !this.f51648o.isEmpty()) {
            C();
            F(defaultDrmSessionV, aVar);
            defaultDrmSessionV = v(list, z10, aVar);
        }
        if (!t(defaultDrmSessionV) || !z11 || this.f51647n.isEmpty()) {
            return defaultDrmSessionV;
        }
        D();
        if (!this.f51648o.isEmpty()) {
            C();
        }
        F(defaultDrmSessionV, aVar);
        return v(list, z10, aVar);
    }

    private static List<DrmInitData.SchemeData> x(DrmInitData drmInitData, UUID uuid, boolean z10) {
        ArrayList arrayList = new ArrayList(drmInitData.f47514d);
        for (int i10 = 0; i10 < drmInitData.f47514d; i10++) {
            DrmInitData.SchemeData schemeDataK = drmInitData.k(i10);
            if ((schemeDataK.d(uuid) || (androidx.media3.common.z.f49301u2.equals(uuid) && schemeDataK.d(androidx.media3.common.z.f49296t2))) && (schemeDataK.f47519e != null || z10)) {
                arrayList.add(schemeDataK);
            }
        }
        return arrayList;
    }

    @xc.d({"this.playbackLooper", "this.playbackHandler"})
    private synchronized void y(Looper looper) {
        try {
            Looper looper2 = this.f51653t;
            if (looper2 == null) {
                this.f51653t = looper;
                this.f51654u = new Handler(looper);
            } else {
                com.google.common.base.j0.g0(looper2 == looper);
                this.f51654u.getClass();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @androidx.annotation.q0
    private DrmSession z(int i10, boolean z10) {
        x xVar = this.f51650q;
        xVar.getClass();
        if ((xVar.o() == 2 && y.f51804d) || r1.A1(this.f51640g, i10) == -1 || xVar.o() == 1) {
            return null;
        }
        DefaultDrmSession defaultDrmSession = this.f51651r;
        if (defaultDrmSession == null) {
            DefaultDrmSession defaultDrmSessionW = w(k6.I(), true, null, z10);
            this.f51646m.add(defaultDrmSessionW);
            this.f51651r = defaultDrmSessionW;
        } else {
            defaultDrmSession.h(null);
        }
        return this.f51651r;
    }

    public void E(int i10, @androidx.annotation.q0 byte[] bArr) {
        com.google.common.base.j0.g0(this.f51646m.isEmpty());
        if (i10 == 1 || i10 == 3) {
            bArr.getClass();
        }
        this.f51655v = i10;
        this.f51656w = bArr;
    }

    @Override // androidx.media3.exoplayer.drm.r
    public int a(androidx.media3.common.m0 m0Var) {
        G(false);
        x xVar = this.f51650q;
        xVar.getClass();
        int iO = xVar.o();
        DrmInitData drmInitData = m0Var.f48332t;
        if (drmInitData == null) {
            if (r1.A1(this.f51640g, androidx.media3.common.h1.n(m0Var.f48328p)) == -1) {
                return 0;
            }
        } else if (!u(drmInitData)) {
            return 1;
        }
        return iO;
    }

    @Override // androidx.media3.exoplayer.drm.r
    public void b(Looper looper, j4 j4Var) {
        y(looper);
        this.f51657x = j4Var;
    }

    @Override // androidx.media3.exoplayer.drm.r
    @androidx.annotation.q0
    public DrmSession c(@androidx.annotation.q0 q.a aVar, androidx.media3.common.m0 m0Var) {
        G(false);
        com.google.common.base.j0.g0(this.f51649p > 0);
        this.f51653t.getClass();
        return s(this.f51653t, aVar, m0Var, true);
    }

    @Override // androidx.media3.exoplayer.drm.r
    public r.b d(@androidx.annotation.q0 q.a aVar, androidx.media3.common.m0 m0Var) {
        com.google.common.base.j0.g0(this.f51649p > 0);
        this.f51653t.getClass();
        f fVar = new f(aVar);
        fVar.e(m0Var);
        return fVar;
    }

    @Override // androidx.media3.exoplayer.drm.r
    public final void prepare() {
        G(true);
        int i10 = this.f51649p;
        this.f51649p = i10 + 1;
        if (i10 != 0) {
            return;
        }
        if (this.f51650q == null) {
            x xVarA = this.f51636c.a(this.f51635b);
            this.f51650q = xVarA;
            xVarA.u(new c());
        } else if (this.f51645l != -9223372036854775807L) {
            for (int i11 = 0; i11 < this.f51646m.size(); i11++) {
                this.f51646m.get(i11).h(null);
            }
        }
    }

    @Override // androidx.media3.exoplayer.drm.r
    public final void release() {
        G(true);
        int i10 = this.f51649p - 1;
        this.f51649p = i10;
        if (i10 != 0) {
            return;
        }
        if (this.f51645l != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.f51646m);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((DefaultDrmSession) arrayList.get(i11)).e(null);
            }
        }
        D();
        B();
    }

    private DefaultDrmSessionManager(UUID uuid, x.g gVar, p0 p0Var, HashMap<String, String> map, boolean z10, int[] iArr, boolean z11, androidx.media3.exoplayer.upstream.m mVar, long j10) {
        uuid.getClass();
        com.google.common.base.j0.e(!androidx.media3.common.z.f49296t2.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f51635b = uuid;
        this.f51636c = gVar;
        this.f51637d = p0Var;
        this.f51638e = map;
        this.f51639f = z10;
        this.f51640g = iArr;
        this.f51641h = z11;
        this.f51643j = mVar;
        this.f51642i = new g();
        this.f51644k = new h();
        this.f51655v = 0;
        this.f51646m = new ArrayList();
        this.f51647n = y9.z();
        this.f51648o = y9.z();
        this.f51645l = j10;
    }
}
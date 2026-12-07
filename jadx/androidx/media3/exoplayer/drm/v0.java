package androidx.media3.exoplayer.drm;

import android.net.Uri;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.z0;
import androidx.media3.datasource.o;
import androidx.media3.exoplayer.analytics.j4;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.q;
import androidx.media3.exoplayer.source.s0;
import com.google.common.util.concurrent.m2;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: OfflineLicenseHelper.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class v0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final androidx.media3.common.m0 f51774f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConditionVariable f51775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DefaultDrmSessionManager f51776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HandlerThread f51777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f51778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q.a f51779e;

    /* JADX INFO: compiled from: OfflineLicenseHelper.java */
    class a implements q {
        a() {
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void i0(int i10, @androidx.annotation.q0 s0.b bVar, n0 n0Var) {
            v0.this.f51775a.open();
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void m0(int i10, @androidx.annotation.q0 s0.b bVar) {
            v0.this.f51775a.open();
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void n0(int i10, @androidx.annotation.q0 s0.b bVar, Exception exc) {
            v0.this.f51775a.open();
        }

        @Override // androidx.media3.exoplayer.drm.q
        public void t0(int i10, @androidx.annotation.q0 s0.b bVar) {
            v0.this.f51775a.open();
        }
    }

    static {
        m0.b bVar = new m0.b();
        bVar.d0(new DrmInitData(new DrmInitData.SchemeData[0]));
        f51774f = bVar.Q();
    }

    public v0(DefaultDrmSessionManager defaultDrmSessionManager, q.a aVar) {
        this.f51776b = defaultDrmSessionManager;
        this.f51779e = aVar;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:OfflineLicenseHelper");
        this.f51777c = handlerThread;
        handlerThread.start();
        this.f51778d = new Handler(handlerThread.getLooper());
        this.f51775a = new ConditionVariable();
        aVar.g(new Handler(handlerThread.getLooper()), new a());
    }

    public static /* synthetic */ void a(v0 v0Var, DrmSession drmSession, m2 m2Var) {
        v0Var.getClass();
        try {
            DrmSession.DrmSessionException error = drmSession.getError();
            if (drmSession.getState() == 1) {
                drmSession.e(v0Var.f51779e);
                v0Var.f51776b.release();
            }
            m2Var.set(error);
        } catch (Throwable th) {
            m2Var.setException(th);
            drmSession.e(v0Var.f51779e);
            v0Var.f51776b.release();
        }
    }

    public static /* synthetic */ void b(v0 v0Var, m2 m2Var) {
        v0Var.getClass();
        try {
            v0Var.f51776b.release();
            m2Var.set(null);
        } catch (Throwable th) {
            m2Var.setException(th);
        }
    }

    public static /* synthetic */ void c(v0 v0Var, m2 m2Var, DrmSession drmSession) {
        v0Var.getClass();
        try {
            m2Var.set(drmSession.g());
        } catch (Throwable th) {
            try {
                m2Var.setException(th);
            } finally {
                drmSession.e(v0Var.f51779e);
            }
        }
    }

    public static void d(v0 v0Var, int i10, byte[] bArr, m2 m2Var, androidx.media3.common.m0 m0Var) {
        v0Var.getClass();
        try {
            DefaultDrmSessionManager defaultDrmSessionManager = v0Var.f51776b;
            Looper looperMyLooper = Looper.myLooper();
            looperMyLooper.getClass();
            defaultDrmSessionManager.b(looperMyLooper, j4.f50578c);
            v0Var.f51776b.prepare();
            try {
                v0Var.f51776b.E(i10, bArr);
                DrmSession drmSessionC = v0Var.f51776b.c(v0Var.f51779e, m0Var);
                drmSessionC.getClass();
                m2Var.set(drmSessionC);
            } catch (Throwable th) {
                v0Var.f51776b.release();
                throw th;
            }
        } catch (Throwable th2) {
            m2Var.setException(th2);
        }
    }

    public static void e(v0 v0Var, m2 m2Var, DrmSession drmSession) {
        v0Var.getClass();
        try {
            Pair<Long, Long> pairB = w0.b(drmSession);
            pairB.getClass();
            m2Var.set(pairB);
        } catch (Throwable th) {
            try {
                m2Var.setException(th);
            } finally {
                drmSession.e(v0Var.f51779e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private DrmSession g(final int i10, @androidx.annotation.q0 final byte[] bArr, final androidx.media3.common.m0 m0Var) throws DrmSession.DrmSessionException {
        m0Var.f48332t.getClass();
        final m2 m2VarA = m2.a();
        this.f51775a.close();
        this.f51778d.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.r0
            @Override // java.lang.Runnable
            public final void run() {
                v0.d(this.f51757a, i10, bArr, m2VarA, m0Var);
            }
        });
        try {
            final DrmSession drmSession = (DrmSession) m2VarA.get();
            this.f51775a.block();
            final m2 m2VarA2 = m2.a();
            this.f51778d.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.s0
                @Override // java.lang.Runnable
                public final void run() {
                    v0.a(this.f51762a, drmSession, m2VarA2);
                }
            });
            try {
                if (m2VarA2.get() == 0) {
                    return drmSession;
                }
                throw ((DrmSession.DrmSessionException) m2VarA2.get());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IllegalStateException(e10);
            }
        } catch (InterruptedException | ExecutionException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private byte[] h(int i10, @androidx.annotation.q0 byte[] bArr, androidx.media3.common.m0 m0Var) throws DrmSession.DrmSessionException {
        final DrmSession drmSessionG = g(i10, bArr, m0Var);
        final m2 m2VarA = m2.a();
        this.f51778d.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.u0
            @Override // java.lang.Runnable
            public final void run() {
                v0.c(this.f51771a, m2VarA, drmSessionG);
            }
        });
        try {
            try {
                byte[] bArr2 = (byte[]) m2VarA.get();
                bArr2.getClass();
                return bArr2;
            } finally {
                r();
            }
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static v0 k(z0.f fVar, o.a aVar, q.a aVar2) {
        com.google.common.base.j0.d(fVar.f49395a.equals(androidx.media3.common.z.f49306v2));
        Uri uri = fVar.f49397c;
        uri.getClass();
        return o(uri.toString(), fVar.f49402h, fVar.f49399e, aVar, null, aVar2);
    }

    public static v0 l(String str, o.a aVar, q.a aVar2) {
        return o(str, false, null, aVar, null, aVar2);
    }

    public static v0 m(String str, boolean z10, o.a aVar, q.a aVar2) {
        return o(str, z10, null, aVar, null, aVar2);
    }

    public static v0 n(String str, boolean z10, o.a aVar, @androidx.annotation.q0 Map<String, String> map, q.a aVar2) {
        return o(str, z10, null, aVar, map, aVar2);
    }

    private static v0 o(String str, boolean z10, @androidx.annotation.q0 Map<String, String> map, o.a aVar, @androidx.annotation.q0 Map<String, String> map2, q.a aVar2) {
        m0 m0Var = new m0(str, z10, aVar);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                m0Var.e(entry.getKey(), entry.getValue());
            }
        }
        DefaultDrmSessionManager.b bVar = new DefaultDrmSessionManager.b();
        bVar.b(map2);
        return new v0(bVar.a(m0Var), aVar2);
    }

    private void r() {
        final m2 m2VarA = m2.a();
        this.f51778d.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.t0
            @Override // java.lang.Runnable
            public final void run() {
                v0.b(this.f51765a, m2VarA);
            }
        });
        try {
            m2VarA.get();
        } catch (InterruptedException | ExecutionException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public synchronized byte[] i(androidx.media3.common.m0 m0Var) throws DrmSession.DrmSessionException {
        com.google.common.base.j0.d(m0Var.f48332t != null);
        return h(2, null, m0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized Pair<Long, Long> j(byte[] bArr) throws DrmSession.DrmSessionException {
        final m2 m2VarA;
        bArr.getClass();
        try {
            final DrmSession drmSessionG = g(1, bArr, f51774f);
            m2VarA = m2.a();
            this.f51778d.post(new Runnable() { // from class: androidx.media3.exoplayer.drm.q0
                @Override // java.lang.Runnable
                public final void run() {
                    v0.e(this.f51752a, m2VarA, drmSessionG);
                }
            });
            try {
                try {
                } finally {
                    r();
                }
            } catch (InterruptedException | ExecutionException e10) {
                throw new IllegalStateException(e10);
            }
        } catch (DrmSession.DrmSessionException e11) {
            if (e11.getCause() instanceof KeysExpiredException) {
                return Pair.create(0L, 0L);
            }
            throw e11;
        }
        return (Pair) m2VarA.get();
    }

    public void p() {
        this.f51777c.quit();
    }

    public synchronized void q(byte[] bArr) throws DrmSession.DrmSessionException {
        bArr.getClass();
        h(3, bArr, f51774f);
    }

    public synchronized byte[] s(byte[] bArr) throws DrmSession.DrmSessionException {
        bArr.getClass();
        return h(2, bArr, f51774f);
    }
}
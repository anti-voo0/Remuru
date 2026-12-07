package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import androidx.camera.camera2.internal.compat.workaround.h;
import androidx.camera.core.impl.DeferrableSurface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SynchronizedCaptureSessionImpl.java */
/* JADX INFO: loaded from: classes.dex */
class x5 extends t5 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f4023y = "SyncCaptureSessionImpl";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.o0
    private final ScheduledExecutorService f4024p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f4025q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mObjectLock")
    private List<DeferrableSurface> f4026r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mObjectLock")
    com.google.common.util.concurrent.t1<List<Void>> f4027s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.i f4028t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.h f4029u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.s f4030v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.u f4031w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final AtomicBoolean f4032x;

    x5(@androidx.annotation.o0 androidx.camera.core.impl.t2 t2Var, @androidx.annotation.o0 androidx.camera.core.impl.t2 t2Var2, @androidx.annotation.o0 t3 t3Var, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService, @androidx.annotation.o0 Handler handler) {
        super(t3Var, executor, scheduledExecutorService, handler);
        this.f4025q = new Object();
        this.f4032x = new AtomicBoolean(false);
        this.f4028t = new androidx.camera.camera2.internal.compat.workaround.i(t2Var, t2Var2);
        this.f4030v = new androidx.camera.camera2.internal.compat.workaround.s(t2Var.b(CaptureSessionStuckQuirk.class) || t2Var.b(IncorrectCaptureStateQuirk.class));
        this.f4029u = new androidx.camera.camera2.internal.compat.workaround.h(t2Var2);
        this.f4031w = new androidx.camera.camera2.internal.compat.workaround.u(t2Var2);
        this.f4024p = scheduledExecutorService;
    }

    public static /* synthetic */ com.google.common.util.concurrent.t1 N(x5 x5Var, CameraDevice cameraDevice, androidx.camera.camera2.internal.compat.params.q qVar, List list, List list2) {
        if (x5Var.f4031w.a()) {
            x5Var.P();
        }
        x5Var.Q("start openCaptureSession");
        return super.m(cameraDevice, qVar, list);
    }

    public static /* synthetic */ void O(x5 x5Var) {
        x5Var.Q("Session call super.close()");
        super.close();
    }

    private void P() {
        ArrayList arrayList = (ArrayList) this.f3864b.d();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((n5) obj).close();
        }
    }

    void Q(String str) {
        androidx.camera.core.j2.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // androidx.camera.camera2.internal.t5, androidx.camera.camera2.internal.n5
    public void close() {
        if (!this.f4032x.compareAndSet(false, true)) {
            Q("close() has been called. Skip this invocation.");
            return;
        }
        if (this.f4031w.a()) {
            try {
                Q("Call abortCaptures() before closing session.");
                e();
            } catch (Exception e10) {
                Q("Exception when calling abortCaptures()" + e10);
            }
        }
        Q("Session call close()");
        this.f4030v.e().addListener(new Runnable() { // from class: androidx.camera.camera2.internal.v5
            @Override // java.lang.Runnable
            public final void run() {
                x5.O(this.f3932a);
            }
        }, b());
    }

    @Override // androidx.camera.camera2.internal.t5, androidx.camera.camera2.internal.n5
    public void k(int i10) {
        if (i10 == 5) {
            synchronized (this.f4025q) {
                try {
                    if (K() && this.f4026r != null) {
                        Q("Close DeferrableSurfaces for CameraDevice error.");
                        Iterator<DeferrableSurface> it = this.f4026r.iterator();
                        while (it.hasNext()) {
                            it.next().d();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // androidx.camera.camera2.internal.t5, androidx.camera.camera2.internal.n5.a
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> m(@androidx.annotation.o0 final CameraDevice cameraDevice, @androidx.annotation.o0 final androidx.camera.camera2.internal.compat.params.q qVar, @androidx.annotation.o0 final List<DeferrableSurface> list) {
        com.google.common.util.concurrent.t1<Void> t1VarS;
        synchronized (this.f4025q) {
            try {
                List<n5> listD = this.f3864b.d();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = (ArrayList) listD;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    arrayList.add(((n5) obj).q());
                }
                com.google.common.util.concurrent.t1<List<Void>> t1VarW = androidx.camera.core.impl.utils.futures.n.w(arrayList);
                this.f4027s = t1VarW;
                androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(t1VarW);
                androidx.camera.core.impl.utils.futures.a aVar = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.w5
                    @Override // androidx.camera.core.impl.utils.futures.a
                    public final com.google.common.util.concurrent.t1 apply(Object obj2) {
                        return x5.N(this.f3948a, cameraDevice, qVar, list, (List) obj2);
                    }
                };
                Executor executorB = b();
                dVarB.getClass();
                t1VarS = androidx.camera.core.impl.utils.futures.n.s((androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar, executorB));
            } catch (Throwable th) {
                throw th;
            }
        }
        return t1VarS;
    }

    @Override // androidx.camera.camera2.internal.t5, androidx.camera.camera2.internal.n5
    public int o(@androidx.annotation.o0 List<CaptureRequest> list, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.o(list, this.f4030v.d(captureCallback));
    }

    @Override // androidx.camera.camera2.internal.t5, androidx.camera.camera2.internal.n5
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> q() {
        return androidx.camera.core.impl.utils.futures.n.q(1500L, this.f4024p, this.f4030v.e());
    }

    @Override // androidx.camera.camera2.internal.t5, androidx.camera.camera2.internal.n5
    public void r() {
        L();
        this.f4030v.h();
    }

    @Override // androidx.camera.camera2.internal.t5, androidx.camera.camera2.internal.n5.a
    public boolean stop() {
        boolean zStop;
        synchronized (this.f4025q) {
            try {
                if (K()) {
                    this.f4028t.a(this.f4026r);
                } else {
                    com.google.common.util.concurrent.t1<List<Void>> t1Var = this.f4027s;
                    if (t1Var != null) {
                        t1Var.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zStop;
    }

    @Override // androidx.camera.camera2.internal.t5, androidx.camera.camera2.internal.n5
    public int t(@androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return super.t(captureRequest, this.f4030v.d(captureCallback));
    }

    @Override // androidx.camera.camera2.internal.t5, androidx.camera.camera2.internal.n5.a
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<List<Surface>> v(@androidx.annotation.o0 List<DeferrableSurface> list, long j10) {
        com.google.common.util.concurrent.t1<List<Surface>> t1VarV;
        synchronized (this.f4025q) {
            this.f4026r = list;
            t1VarV = super.v(list, j10);
        }
        return t1VarV;
    }

    @Override // androidx.camera.camera2.internal.t5, androidx.camera.camera2.internal.n5.c
    public void x(@androidx.annotation.o0 n5 n5Var) {
        synchronized (this.f4025q) {
            this.f4028t.a(this.f4026r);
        }
        Q("onClosed()");
        super.x(n5Var);
    }

    @Override // androidx.camera.camera2.internal.t5, androidx.camera.camera2.internal.n5.c
    public void z(@androidx.annotation.o0 n5 n5Var) {
        Q("Session onConfigured()");
        this.f4029u.c(n5Var, this.f3864b.f(), this.f3864b.d(), new h.a() { // from class: androidx.camera.camera2.internal.u5
            @Override // androidx.camera.camera2.internal.compat.workaround.h.a
            public final void a(n5 n5Var2) {
                super/*androidx.camera.camera2.internal.t5*/.z(n5Var2);
            }
        });
    }
}
package androidx.camera.camera2.interop;

import androidx.annotation.b0;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.impl.a;
import androidx.camera.camera2.internal.y;
import androidx.camera.camera2.interop.m;
import androidx.camera.core.CameraControl;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.w0;
import androidx.concurrent.futures.d;
import androidx.core.util.t;
import com.google.common.util.concurrent.t1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Camera2CameraControl.java */
/* JADX INFO: loaded from: classes.dex */
@n
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f4089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Executor f4090d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    d.a<Void> f4093g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f4087a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4088b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f4091e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @b0("mLock")
    private a.C0013a f4092f = new a.C0013a();

    @c1({c1.a.LIBRARY})
    public i(@o0 y yVar, @o0 Executor executor) {
        this.f4089c = yVar;
        this.f4090d = executor;
    }

    public static /* synthetic */ Object a(final i iVar, final d.a aVar) {
        iVar.f4090d.execute(new Runnable() { // from class: androidx.camera.camera2.interop.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f4085a.v(aVar);
            }
        });
        return "addCaptureRequestOptions";
    }

    public static /* synthetic */ Object b(final i iVar, final d.a aVar) {
        iVar.f4090d.execute(new Runnable() { // from class: androidx.camera.camera2.interop.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f4075a.v(aVar);
            }
        });
        return "clearCaptureRequestOptions";
    }

    public static /* synthetic */ Object g(final i iVar, final d.a aVar) {
        iVar.f4090d.execute(new Runnable() { // from class: androidx.camera.camera2.interop.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f4079a.v(aVar);
            }
        });
        return "setCaptureRequestOptions";
    }

    private void j(@o0 m mVar) {
        synchronized (this.f4091e) {
            this.f4092f.c(mVar);
        }
    }

    private void m() {
        synchronized (this.f4091e) {
            this.f4092f = new a.C0013a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        d.a<Void> aVar = this.f4093g;
        if (aVar != null) {
            aVar.c(null);
            this.f4093g = null;
        }
    }

    private void o(@q0 Exception exc) {
        d.a<Void> aVar = this.f4093g;
        if (aVar != null) {
            if (exc == null) {
                exc = new Exception("Camera2CameraControl failed with unknown error.");
            }
            aVar.f(exc);
            this.f4093g = null;
        }
    }

    @o0
    public static i p(@o0 CameraControl cameraControl) {
        CameraControlInternal cameraControlInternalF = ((CameraControlInternal) cameraControl).f();
        t.b(cameraControlInternalF instanceof y, "CameraControl doesn't contain Camera2 implementation.");
        return ((y) cameraControlInternalF).K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(boolean z10) {
        if (this.f4087a == z10) {
            return;
        }
        this.f4087a = z10;
        if (!z10) {
            o(new CameraControl.OperationCanceledException("The camera control has became inactive."));
        } else if (this.f4088b) {
            w();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(@o0 d.a<Void> aVar) {
        this.f4088b = true;
        o(new CameraControl.OperationCanceledException("Camera2CameraControl was updated with new options."));
        this.f4093g = aVar;
        if (this.f4087a) {
            w();
        }
    }

    private void w() {
        this.f4089c.r0().addListener(new Runnable() { // from class: androidx.camera.camera2.interop.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f4078a.n();
            }
        }, this.f4090d);
        this.f4088b = false;
    }

    @o0
    public t1<Void> i(@o0 m mVar) {
        j(mVar);
        return androidx.camera.core.impl.utils.futures.n.s(androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.interop.b
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                i.a(this.f4077a, aVar);
                return "addCaptureRequestOptions";
            }
        }));
    }

    @c1({c1.a.LIBRARY})
    public void k(@o0 a.C0013a c0013a) {
        synchronized (this.f4091e) {
            c0013a.f(this.f4092f.j(), w0.c.ALWAYS_OVERRIDE);
        }
    }

    @o0
    public t1<Void> l() {
        m();
        return androidx.camera.core.impl.utils.futures.n.s(androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.interop.g
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                i.b(this.f4084a, aVar);
                return "clearCaptureRequestOptions";
            }
        }));
    }

    @c1({c1.a.LIBRARY})
    @o0
    public androidx.camera.camera2.impl.a q() {
        androidx.camera.camera2.impl.a aVarBuild;
        synchronized (this.f4091e) {
            aVarBuild = this.f4092f.build();
        }
        return aVarBuild;
    }

    @o0
    public m r() {
        m mVarBuild;
        synchronized (this.f4091e) {
            mVarBuild = m.a.l(this.f4092f.build()).build();
        }
        return mVarBuild;
    }

    @c1({c1.a.LIBRARY})
    public void s(final boolean z10) {
        this.f4090d.execute(new Runnable() { // from class: androidx.camera.camera2.interop.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f4081a.t(z10);
            }
        });
    }

    @o0
    public t1<Void> u(@o0 m mVar) {
        m();
        j(mVar);
        return androidx.camera.core.impl.utils.futures.n.s(androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.interop.f
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                i.g(this.f4083a, aVar);
                return "setCaptureRequestOptions";
            }
        }));
    }
}
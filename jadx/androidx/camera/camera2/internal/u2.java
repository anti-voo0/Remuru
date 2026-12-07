package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import androidx.camera.camera2.internal.p3;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.v2;
import androidx.camera.core.impl.z2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Camera2RequestProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public class u2 implements androidx.camera.core.impl.v2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f3886f = "Camera2RequestProcessor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private p3 f3888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private List<androidx.camera.core.impl.c3> f3889c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private volatile androidx.camera.core.impl.z2 f3891e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3887a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private volatile boolean f3890d = false;

    /* JADX INFO: compiled from: Camera2RequestProcessor.java */
    private class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v2.a f3892a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final v2.b f3893b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f3894c;

        a(@androidx.annotation.o0 v2.b bVar, @androidx.annotation.o0 v2.a aVar, boolean z10) {
            this.f3892a = aVar;
            this.f3893b = bVar;
            this.f3894c = z10;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureBufferLost(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 Surface surface, long j10) {
            v2.a aVar = this.f3892a;
            u2.this.h(surface);
            aVar.getClass();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 TotalCaptureResult totalCaptureResult) {
            v2.a aVar = this.f3892a;
            new j(totalCaptureResult);
            aVar.getClass();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 CaptureFailure captureFailure) {
            this.f3892a.getClass();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 CaptureResult captureResult) {
            v2.a aVar = this.f3892a;
            new j(captureResult);
            aVar.getClass();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, int i10) {
            if (this.f3894c) {
                this.f3892a.getClass();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            if (this.f3894c) {
                this.f3892a.getClass();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 CaptureRequest captureRequest, long j10, long j11) {
            this.f3892a.getClass();
        }
    }

    public u2(@androidx.annotation.o0 p3 p3Var, @androidx.annotation.o0 List<androidx.camera.core.impl.c3> list) {
        androidx.core.util.t.b(p3Var.f3760i == p3.c.OPENED, "CaptureSession state must be OPENED. Current state:" + p3Var.f3760i);
        this.f3888b = p3Var;
        this.f3889c = Collections.unmodifiableList(new ArrayList(list));
    }

    private boolean f(@androidx.annotation.o0 List<v2.b> list) {
        Iterator<v2.b> it = list.iterator();
        while (it.hasNext()) {
            if (!j(it.next())) {
                return false;
            }
        }
        return true;
    }

    @androidx.annotation.q0
    private DeferrableSurface i(int i10) {
        synchronized (this.f3887a) {
            try {
                List<androidx.camera.core.impl.c3> list = this.f3889c;
                if (list == null) {
                    return null;
                }
                for (androidx.camera.core.impl.c3 c3Var : list) {
                    if (c3Var.r() == i10) {
                        return c3Var;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean j(@androidx.annotation.o0 v2.b bVar) {
        if (bVar.b().isEmpty()) {
            androidx.camera.core.j2.c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: empty targetOutputConfigIds");
            return false;
        }
        for (Integer num : bVar.b()) {
            if (i(num.intValue()) == null) {
                androidx.camera.core.j2.c("Camera2RequestProcessor", "Unable to submit the RequestProcessor.Request: targetOutputConfigId(" + num + ") is not a valid id");
                return false;
            }
        }
        return true;
    }

    @Override // androidx.camera.core.impl.v2
    public int a(@androidx.annotation.o0 v2.b bVar, @androidx.annotation.o0 v2.a aVar) {
        synchronized (this.f3887a) {
            try {
                if (!this.f3890d && j(bVar) && this.f3888b != null) {
                    z2.b bVar2 = new z2.b();
                    bVar2.C(bVar.a());
                    bVar2.x(bVar.getParameters());
                    bVar2.e(g3.f(new a(bVar, aVar, true)));
                    if (this.f3891e != null) {
                        Iterator<androidx.camera.core.impl.r> it = this.f3891e.k().iterator();
                        while (it.hasNext()) {
                            bVar2.e(it.next());
                        }
                        androidx.camera.core.impl.j3 j3VarJ = this.f3891e.l().j();
                        for (String str : j3VarJ.e()) {
                            bVar2.o(str, j3VarJ.d(str));
                        }
                    }
                    Iterator<Integer> it2 = bVar.b().iterator();
                    while (it2.hasNext()) {
                        bVar2.m(i(it2.next().intValue()));
                    }
                    return this.f3888b.z(bVar2.p());
                }
                return -1;
            } finally {
            }
        }
    }

    @Override // androidx.camera.core.impl.v2
    public int b(@androidx.annotation.o0 List<v2.b> list, @androidx.annotation.o0 v2.a aVar) {
        synchronized (this.f3887a) {
            try {
                if (!this.f3890d && f(list) && this.f3888b != null) {
                    ArrayList arrayList = new ArrayList();
                    boolean z10 = true;
                    for (v2.b bVar : list) {
                        u0.a aVar2 = new u0.a();
                        aVar2.z(bVar.a());
                        aVar2.w(bVar.getParameters());
                        aVar2.c(g3.f(new a(bVar, aVar, z10)));
                        Iterator<Integer> it = bVar.b().iterator();
                        while (it.hasNext()) {
                            aVar2.f(i(it.next().intValue()));
                        }
                        arrayList.add(aVar2.h());
                        z10 = false;
                    }
                    return this.f3888b.x(arrayList);
                }
                return -1;
            } finally {
            }
        }
    }

    @Override // androidx.camera.core.impl.v2
    public int c(@androidx.annotation.o0 v2.b bVar, @androidx.annotation.o0 v2.a aVar) {
        return b(Arrays.asList(bVar), aVar);
    }

    @Override // androidx.camera.core.impl.v2
    public void d() {
        p3 p3Var;
        synchronized (this.f3887a) {
            try {
                if (!this.f3890d && (p3Var = this.f3888b) != null) {
                    p3Var.B();
                }
            } finally {
            }
        }
    }

    @Override // androidx.camera.core.impl.v2
    public void e() {
        p3 p3Var;
        synchronized (this.f3887a) {
            try {
                if (!this.f3890d && (p3Var = this.f3888b) != null) {
                    p3Var.n();
                }
            } finally {
            }
        }
    }

    public void g() {
        synchronized (this.f3887a) {
            this.f3890d = true;
            this.f3888b = null;
            this.f3891e = null;
            this.f3889c = null;
        }
    }

    int h(@androidx.annotation.o0 Surface surface) {
        synchronized (this.f3887a) {
            try {
                List<androidx.camera.core.impl.c3> list = this.f3889c;
                if (list == null) {
                    return -1;
                }
                for (androidx.camera.core.impl.c3 c3Var : list) {
                    try {
                        if (c3Var.j().get() == surface) {
                            return c3Var.r();
                        }
                        continue;
                    } catch (InterruptedException | ExecutionException unused) {
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(@androidx.annotation.q0 androidx.camera.core.impl.z2 z2Var) {
        synchronized (this.f3887a) {
            this.f3891e = z2Var;
        }
    }
}
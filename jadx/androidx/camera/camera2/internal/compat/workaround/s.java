package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.annotation.o0;
import androidx.camera.camera2.internal.compat.workaround.s;
import androidx.camera.camera2.internal.f1;
import androidx.concurrent.futures.d;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: RequestMonitor.java */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f3429c = "RequestMonitor";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<t1<Void>> f3431b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: compiled from: RequestMonitor.java */
    static class a extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        final t1<Void> f3432a = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.compat.workaround.r
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return s.a.a(this.f3428a, aVar);
            }
        });

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d.a<Void> f3433b;

        a() {
        }

        public static /* synthetic */ Object a(a aVar, d.a aVar2) {
            aVar.f3433b = aVar2;
            return "RequestCompleteListener[" + aVar + "]";
        }

        private void b() {
            d.a<Void> aVar = this.f3433b;
            if (aVar != null) {
                aVar.c(null);
                this.f3433b = null;
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(@o0 CameraCaptureSession cameraCaptureSession, @o0 CaptureRequest captureRequest, @o0 TotalCaptureResult totalCaptureResult) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(@o0 CameraCaptureSession cameraCaptureSession, @o0 CaptureRequest captureRequest, @o0 CaptureFailure captureFailure) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(@o0 CameraCaptureSession cameraCaptureSession, int i10) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(@o0 CameraCaptureSession cameraCaptureSession, int i10, long j10) {
            b();
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(@o0 CameraCaptureSession cameraCaptureSession, @o0 CaptureRequest captureRequest, long j10, long j11) {
            b();
        }
    }

    public s(boolean z10) {
        this.f3430a = z10;
    }

    public static /* synthetic */ void a(s sVar, a aVar, t1 t1Var) {
        sVar.getClass();
        Objects.toString(aVar);
        sVar.toString();
        sVar.f3431b.remove(t1Var);
    }

    public static /* synthetic */ Void b(List list) {
        return null;
    }

    private CameraCaptureSession.CaptureCallback c() {
        final a aVar = new a();
        final t1<Void> t1Var = aVar.f3432a;
        this.f3431b.add(t1Var);
        toString();
        t1Var.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.compat.workaround.p
            @Override // java.lang.Runnable
            public final void run() {
                s.a(this.f3425a, aVar, t1Var);
            }
        }, androidx.camera.core.impl.utils.executor.c.b());
        return aVar;
    }

    private static /* synthetic */ Void f(List list) {
        return null;
    }

    @o0
    public CameraCaptureSession.CaptureCallback d(@o0 CameraCaptureSession.CaptureCallback captureCallback) {
        return g() ? f1.b(c(), captureCallback) : captureCallback;
    }

    @o0
    public t1<Void> e() {
        return this.f3431b.isEmpty() ? androidx.camera.core.impl.utils.futures.n.p(null) : androidx.camera.core.impl.utils.futures.n.s(androidx.camera.core.impl.utils.futures.n.x(androidx.camera.core.impl.utils.futures.n.w(new ArrayList(this.f3431b)), new q(), androidx.camera.core.impl.utils.executor.c.b()));
    }

    public boolean g() {
        return this.f3430a;
    }

    public void h() {
        LinkedList linkedList = new LinkedList(this.f3431b);
        while (!linkedList.isEmpty()) {
            t1 t1Var = (t1) linkedList.poll();
            Objects.requireNonNull(t1Var);
            t1Var.cancel(true);
        }
    }
}
package androidx.camera.camera2.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.CamcorderProfile;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.c5;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraOutputConfigNullPointerQuirk;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import androidx.camera.camera2.internal.n5;
import androidx.camera.camera2.internal.x0;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.i0;
import androidx.camera.core.impl.q3;
import androidx.camera.core.impl.r0;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.z2;
import androidx.camera.core.y;
import androidx.concurrent.futures.d;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Camera2CameraImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class x0 implements androidx.camera.core.impl.i0 {
    private static final String Z = "Camera2CameraImpl";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f3954p0 = 0;
    private boolean A;
    private c5 B;

    @androidx.annotation.o0
    private final t3 C;

    @androidx.annotation.o0
    private final n5.b D;
    private final Set<String> E;

    @androidx.annotation.o0
    private androidx.camera.core.impl.x F;
    final Object G;

    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private androidx.camera.core.impl.b3 H;
    boolean I;

    @androidx.annotation.o0
    private final v3 L;

    @androidx.annotation.o0
    private final androidx.camera.camera2.internal.compat.w M;

    @androidx.annotation.o0
    private final androidx.camera.camera2.internal.compat.params.g Q;

    @androidx.annotation.o0
    private final m5 X;
    private final h Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.core.impl.q3 f3955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.k0 f3956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f3957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f3958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile i f3959e = i.INITIALIZED;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.camera.core.impl.e2<i0.a> f3960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d3 f3961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y f3962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j f3963i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.o0
    final e1 f3964j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    CameraDevice f3965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f3966l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    q3 f3967m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final AtomicInteger f3968n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    com.google.common.util.concurrent.t1<Void> f3969o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    d.a<Void> f3970p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Map<q3, com.google.common.util.concurrent.t1<Void>> f3971q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f3972r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.o0
    final e f3973s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.annotation.o0
    final f f3974t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.o0
    final o.a f3975u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.o0
    final androidx.camera.core.impl.r0 f3976v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f3977w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f3978x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3979y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f3980z;

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class a implements androidx.camera.camera2.internal.h {
        a() {
        }

        @Override // androidx.camera.camera2.internal.h
        public CamcorderProfile a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // androidx.camera.camera2.internal.h
        public boolean b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d.a f3982a;

        b(d.a aVar) {
            this.f3982a = aVar;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(@androidx.annotation.o0 CameraDevice cameraDevice) {
            x0.this.e0("openCameraConfigAndClose camera closed");
            this.f3982a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(@androidx.annotation.o0 CameraDevice cameraDevice) {
            x0.this.e0("openCameraConfigAndClose camera disconnected");
            this.f3982a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(@androidx.annotation.o0 CameraDevice cameraDevice, int i10) {
            x0.this.e0(android.support.v4.media.a.a("openCameraConfigAndClose camera error ", i10));
            this.f3982a.c(null);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(@androidx.annotation.o0 final CameraDevice cameraDevice) {
            x0.this.e0("openCameraConfigAndClose camera opened");
            com.google.common.util.concurrent.t1 t1VarB0 = x0.this.b0(cameraDevice);
            Objects.requireNonNull(cameraDevice);
            t1VarB0.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.y0
                @Override // java.lang.Runnable
                public final void run() {
                    cameraDevice.close();
                }
            }, x0.this.f3957c);
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class c implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q3 f3984a;

        c(q3 q3Var) {
            this.f3984a = q3Var;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@androidx.annotation.q0 Void r22) {
            x0.this.f3971q.remove(this.f3984a);
            int iOrdinal = x0.this.f3959e.ordinal();
            if (iOrdinal != 1 && iOrdinal != 4) {
                if (iOrdinal != 5 && (iOrdinal != 6 || x0.this.f3966l == 0)) {
                    return;
                } else {
                    x0.this.e0("Camera reopen required. Checking if the current camera can be closed safely.");
                }
            }
            if (x0.this.f3971q.isEmpty()) {
                x0 x0Var = x0.this;
                if (x0Var.f3965k != null) {
                    x0Var.e0("closing camera");
                    x0.this.f3965k.close();
                    x0.this.f3965k = null;
                }
            }
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class d implements androidx.camera.core.impl.utils.futures.c<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ q3 f3986a;

        d(q3 q3Var) {
            this.f3986a = q3Var;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@androidx.annotation.q0 Void r22) {
            if (x0.this.f3975u.e() == 2 && x0.this.f3959e == i.OPENED) {
                x0.this.G0(i.CONFIGURED);
            }
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            if (th instanceof DeferrableSurface.SurfaceClosedException) {
                androidx.camera.core.impl.z2 z2VarG0 = x0.this.g0(((DeferrableSurface.SurfaceClosedException) th).a());
                if (z2VarG0 != null) {
                    x0.this.A0(z2VarG0);
                    return;
                }
                return;
            }
            if (th instanceof CancellationException) {
                x0.this.e0("Unable to configure camera cancelled");
                return;
            }
            i iVar = x0.this.f3959e;
            i iVar2 = i.OPENED;
            if (iVar == iVar2) {
                x0.this.I0(iVar2, y.b.b(4, th), true);
            }
            androidx.camera.core.j2.d("Camera2CameraImpl", "Unable to configure camera " + x0.this, th);
            x0 x0Var = x0.this;
            if (x0Var.f3967m == this.f3986a) {
                x0Var.E0(false);
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class e extends CameraManager.AvailabilityCallback implements r0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3989b = true;

        e(String str) {
            this.f3988a = str;
        }

        @Override // androidx.camera.core.impl.r0.c
        public void a() {
            if (x0.this.f3959e == i.PENDING_OPEN) {
                x0.this.P0(false);
            }
        }

        boolean b() {
            return this.f3989b;
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(@androidx.annotation.o0 String str) {
            if (this.f3988a.equals(str)) {
                this.f3989b = true;
                if (x0.this.f3959e == i.PENDING_OPEN) {
                    x0.this.P0(false);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(@androidx.annotation.o0 String str) {
            if (this.f3988a.equals(str)) {
                this.f3989b = false;
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class f implements r0.b {
        f() {
        }

        @Override // androidx.camera.core.impl.r0.b
        public void a() {
            if (x0.this.f3959e == i.OPENED) {
                x0.this.y0();
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class g implements CameraControlInternal.c {
        g() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.c
        public void a(@androidx.annotation.o0 List<androidx.camera.core.impl.u0> list) {
            x0 x0Var = x0.this;
            list.getClass();
            x0Var.J0(list);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal.c
        public void b() {
            x0.this.Q0();
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    enum i {
        RELEASED,
        RELEASING,
        INITIALIZED,
        PENDING_OPEN,
        CLOSING,
        REOPENING_QUIRK,
        REOPENING,
        OPENING,
        OPENED,
        CONFIGURED
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    final class j extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f3999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledExecutorService f4000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f4001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ScheduledFuture<?> f4002d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.o0
        private final a f4003e;

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class a {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            static final int f4005d = 700;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            static final int f4006e = 10000;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            static final int f4007f = 1000;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            static final int f4008g = 1800000;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            static final int f4009h = -1;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final long f4010a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f4011b = -1;

            a(long j10) {
                this.f4010a = j10;
            }

            boolean a() {
                if (b() < d()) {
                    return true;
                }
                e();
                return false;
            }

            long b() {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.f4011b == -1) {
                    this.f4011b = jUptimeMillis;
                }
                return jUptimeMillis - this.f4011b;
            }

            int c() {
                if (!j.this.f()) {
                    return 700;
                }
                long jB = b();
                if (jB <= 120000) {
                    return 1000;
                }
                if (jB <= 300000) {
                    return 2000;
                }
                return AMapException.L3;
            }

            int d() {
                if (j.this.f()) {
                    long j10 = this.f4010a;
                    return j10 > 0 ? Math.min((int) j10, f4008g) : f4008g;
                }
                long j11 = this.f4010a;
                if (j11 > 0) {
                    return Math.min((int) j11, 10000);
                }
                return 10000;
            }

            void e() {
                this.f4011b = -1L;
            }
        }

        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Executor f4013a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f4014b = false;

            b(@androidx.annotation.o0 Executor executor) {
                this.f4013a = executor;
            }

            public static void a(b bVar) {
                if (bVar.f4014b) {
                    return;
                }
                androidx.core.util.t.o(x0.this.f3959e == i.REOPENING || x0.this.f3959e == i.REOPENING_QUIRK, null);
                if (j.this.f()) {
                    x0.this.O0(true);
                } else {
                    x0.this.P0(true);
                }
            }

            void b() {
                this.f4014b = true;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f4013a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.b1
                    @Override // java.lang.Runnable
                    public final void run() {
                        x0.j.b.a(this.f3176a);
                    }
                });
            }
        }

        j(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService, long j10) {
            this.f3999a = executor;
            this.f4000b = scheduledExecutorService;
            this.f4003e = new a(j10);
        }

        private void b(@androidx.annotation.o0 CameraDevice cameraDevice, int i10) {
            androidx.core.util.t.o(x0.this.f3959e == i.OPENING || x0.this.f3959e == i.OPENED || x0.this.f3959e == i.CONFIGURED || x0.this.f3959e == i.REOPENING || x0.this.f3959e == i.REOPENING_QUIRK, "Attempt to handle open error from non open state: " + x0.this.f3959e);
            if (i10 == 1 || i10 == 2 || i10 == 4) {
                androidx.camera.core.j2.a("Camera2CameraImpl", String.format("Attempt to reopen camera[%s] after error[%s]", cameraDevice.getId(), x0.l0(i10)));
                c(i10);
                return;
            }
            androidx.camera.core.j2.c("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + x0.l0(i10) + " closing camera.");
            x0.this.I0(i.CLOSING, y.b.a(i10 == 3 ? 5 : 6), true);
            x0.this.Z(false);
        }

        private void c(int i10) {
            androidx.core.util.t.o(x0.this.f3966l != 0, "Can only reopen camera device after error if the camera device is actually in an error state.");
            x0.this.I0(i.REOPENING, y.b.a(i10 != 1 ? i10 != 2 ? 3 : 1 : 2), true);
            x0.this.Z(false);
        }

        boolean a() {
            if (this.f4002d == null) {
                return false;
            }
            x0.this.e0("Cancelling scheduled re-open: " + this.f4001c);
            this.f4001c.b();
            this.f4001c = null;
            this.f4002d.cancel(false);
            this.f4002d = null;
            return true;
        }

        void d() {
            this.f4003e.e();
        }

        void e() {
            androidx.core.util.t.o(this.f4001c == null, null);
            androidx.core.util.t.o(this.f4002d == null, null);
            if (!this.f4003e.a()) {
                androidx.camera.core.j2.c("Camera2CameraImpl", "Camera reopening attempted for " + this.f4003e.d() + "ms without success.");
                x0.this.I0(i.PENDING_OPEN, null, false);
                return;
            }
            this.f4001c = new b(this.f3999a);
            x0.this.e0("Attempting camera re-open in " + this.f4003e.c() + "ms: " + this.f4001c + " activeResuming = " + x0.this.I);
            this.f4002d = this.f4000b.schedule(this.f4001c, (long) this.f4003e.c(), TimeUnit.MILLISECONDS);
        }

        boolean f() {
            x0 x0Var = x0.this;
            if (!x0Var.I) {
                return false;
            }
            int i10 = x0Var.f3966l;
            return i10 == 1 || i10 == 2;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(@androidx.annotation.o0 CameraDevice cameraDevice) {
            x0.this.e0("CameraDevice.onClosed()");
            androidx.core.util.t.o(x0.this.f3965k == null, "Unexpected onClose callback on camera device: " + cameraDevice);
            int iOrdinal = x0.this.f3959e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                androidx.core.util.t.o(x0.this.f3971q.isEmpty(), null);
                x0.this.c0();
                return;
            }
            if (iOrdinal != 5 && iOrdinal != 6) {
                throw new IllegalStateException("Camera closed while in state: " + x0.this.f3959e);
            }
            x0 x0Var = x0.this;
            int i10 = x0Var.f3966l;
            if (i10 == 0) {
                x0Var.P0(false);
            } else {
                x0Var.e0("Camera closed due to error: ".concat(x0.l0(i10)));
                e();
            }
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(@androidx.annotation.o0 CameraDevice cameraDevice) {
            x0.this.e0("CameraDevice.onDisconnected()");
            onError(cameraDevice, 1);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(@androidx.annotation.o0 CameraDevice cameraDevice, int i10) {
            x0 x0Var = x0.this;
            x0Var.f3965k = cameraDevice;
            x0Var.f3966l = i10;
            x0Var.Y.b();
            int iOrdinal = x0.this.f3959e.ordinal();
            if (iOrdinal != 1) {
                switch (iOrdinal) {
                    case 4:
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        androidx.camera.core.j2.a("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will attempt recovering from error.", cameraDevice.getId(), x0.l0(i10), x0.this.f3959e.name()));
                        b(cameraDevice, i10);
                        return;
                    default:
                        throw new IllegalStateException("onError() should not be possible from state: " + x0.this.f3959e);
                }
            }
            androidx.camera.core.j2.c("Camera2CameraImpl", String.format("CameraDevice.onError(): %s failed with %s while in %s state. Will finish closing camera.", cameraDevice.getId(), x0.l0(i10), x0.this.f3959e.name()));
            x0.this.Z(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(@androidx.annotation.o0 CameraDevice cameraDevice) {
            x0.this.e0("CameraDevice.onOpened()");
            x0 x0Var = x0.this;
            x0Var.f3965k = cameraDevice;
            x0Var.f3966l = 0;
            d();
            int iOrdinal = x0.this.f3959e.ordinal();
            if (iOrdinal == 1 || iOrdinal == 4) {
                androidx.core.util.t.o(x0.this.f3971q.isEmpty(), null);
                x0.this.f3965k.close();
                x0.this.f3965k = null;
            } else {
                if (iOrdinal != 5 && iOrdinal != 6 && iOrdinal != 7) {
                    throw new IllegalStateException("onOpened() should not be possible from state: " + x0.this.f3959e);
                }
                x0.this.G0(i.OPENED);
                androidx.camera.core.impl.r0 r0Var = x0.this.f3976v;
                String id2 = cameraDevice.getId();
                x0 x0Var2 = x0.this;
                if (r0Var.k(id2, x0Var2.f3975u.d(x0Var2.f3965k.getId()))) {
                    x0.this.y0();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    @r5.c
    static abstract class k {
        k() {
        }

        @androidx.annotation.o0
        static k a(@androidx.annotation.o0 String str, @androidx.annotation.o0 Class<?> cls, @androidx.annotation.o0 androidx.camera.core.impl.z2 z2Var, @androidx.annotation.o0 androidx.camera.core.impl.s3<?> s3Var, @androidx.annotation.q0 Size size, @androidx.annotation.q0 androidx.camera.core.impl.f3 f3Var, @androidx.annotation.q0 List<t3.b> list) {
            return new androidx.camera.camera2.internal.e(str, cls, z2Var, s3Var, size, f3Var, list);
        }

        @androidx.annotation.o0
        static k b(@androidx.annotation.o0 androidx.camera.core.t3 t3Var, boolean z10) {
            return new androidx.camera.camera2.internal.e(x0.o0(t3Var), t3Var.getClass(), z10 ? t3Var.x() : t3Var.v(), t3Var.j(), t3Var.f(), t3Var.e(), t3Var.g() == null ? null : androidx.camera.core.streamsharing.f.o0(t3Var));
        }

        @androidx.annotation.q0
        abstract List<t3.b> c();

        @androidx.annotation.o0
        abstract androidx.camera.core.impl.z2 d();

        @androidx.annotation.q0
        abstract androidx.camera.core.impl.f3 e();

        @androidx.annotation.q0
        abstract Size f();

        @androidx.annotation.o0
        abstract androidx.camera.core.impl.s3<?> g();

        @androidx.annotation.o0
        abstract String h();

        @androidx.annotation.o0
        abstract Class<?> i();
    }

    x0(@androidx.annotation.o0 Context context, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.k0 k0Var, @androidx.annotation.o0 String str, @androidx.annotation.o0 e1 e1Var, @androidx.annotation.o0 o.a aVar, @androidx.annotation.o0 androidx.camera.core.impl.r0 r0Var, @androidx.annotation.o0 Executor executor, @androidx.annotation.o0 Handler handler, @androidx.annotation.o0 v3 v3Var, long j10) throws CameraUnavailableException {
        androidx.camera.core.impl.e2<i0.a> e2Var = new androidx.camera.core.impl.e2<>();
        this.f3960f = e2Var;
        this.f3966l = 0;
        this.f3968n = new AtomicInteger(0);
        this.f3971q = new LinkedHashMap();
        this.f3972r = 0;
        this.f3979y = false;
        this.f3980z = false;
        this.A = true;
        this.E = new HashSet();
        this.F = androidx.camera.core.impl.a0.a();
        this.G = new Object();
        this.I = false;
        this.Y = new h(this, null);
        this.f3956b = k0Var;
        this.f3975u = aVar;
        this.f3976v = r0Var;
        ScheduledExecutorService scheduledExecutorServiceH = androidx.camera.core.impl.utils.executor.c.h(handler);
        this.f3958d = scheduledExecutorServiceH;
        Executor executorI = androidx.camera.core.impl.utils.executor.c.i(executor);
        this.f3957c = executorI;
        this.f3963i = new j(executorI, scheduledExecutorServiceH, j10);
        this.f3955a = new androidx.camera.core.impl.q3(str);
        e2Var.j(i0.a.CLOSED);
        d3 d3Var = new d3(r0Var);
        this.f3961g = d3Var;
        t3 t3Var = new t3(executorI);
        this.C = t3Var;
        this.L = v3Var;
        try {
            androidx.camera.camera2.internal.compat.w wVarD = k0Var.d(str);
            this.M = wVarD;
            y yVar = new y(wVarD, scheduledExecutorServiceH, executorI, new g(), e1Var.A());
            this.f3962h = yVar;
            this.f3964j = e1Var;
            e1Var.Q(yVar);
            e1Var.T(d3Var.a());
            this.Q = androidx.camera.camera2.internal.compat.params.g.a(wVarD);
            this.f3967m = t0();
            this.D = new n5.b(executorI, scheduledExecutorServiceH, handler, t3Var, e1Var.A(), androidx.camera.camera2.internal.compat.quirk.c.c());
            this.f3977w = e1Var.A().b(LegacyCameraOutputConfigNullPointerQuirk.class);
            this.f3978x = e1Var.A().b(LegacyCameraSurfaceCleanupQuirk.class);
            e eVar = new e(str);
            this.f3973s = eVar;
            f fVar = new f();
            this.f3974t = fVar;
            r0Var.h(this, executorI, fVar, eVar);
            k0Var.h(executorI, eVar);
            this.X = new m5(context, str, k0Var, new a());
        } catch (CameraAccessExceptionCompat e10) {
            throw e3.a(e10);
        }
    }

    public static /* synthetic */ void A(x0 x0Var, boolean z10) {
        x0Var.I = z10;
        if (z10 && x0Var.f3959e == i.PENDING_OPEN) {
            x0Var.O0(false);
        }
    }

    public static void B(x0 x0Var, String str, androidx.camera.core.impl.z2 z2Var, androidx.camera.core.impl.s3 s3Var, androidx.camera.core.impl.f3 f3Var, List list) {
        x0Var.getClass();
        x0Var.f0("Use case " + str + " UPDATED", null);
        x0Var.f3955a.u(str, z2Var, s3Var, f3Var, list);
        x0Var.Q0();
    }

    private com.google.common.util.concurrent.t1<Void> B0() {
        com.google.common.util.concurrent.t1<Void> t1VarN0 = n0();
        switch (this.f3959e.ordinal()) {
            case 1:
            case 4:
            case 5:
            case 6:
            case 7:
                if (!this.f3963i.a() && !this.Y.c()) {
                    z = false;
                }
                this.Y.a();
                G0(i.RELEASING);
                if (z) {
                    androidx.core.util.t.o(this.f3971q.isEmpty(), null);
                    c0();
                }
                break;
            case 2:
            case 3:
                androidx.core.util.t.o(this.f3965k == null, null);
                G0(i.RELEASING);
                androidx.core.util.t.o(this.f3971q.isEmpty(), null);
                c0();
                break;
            case 8:
            case 9:
                G0(i.RELEASING);
                Z(false);
                break;
            default:
                f0("release() ignored due to being in state: " + this.f3959e, null);
                break;
        }
        return t1VarN0;
    }

    public static /* synthetic */ com.google.common.util.concurrent.t1 D(p3 p3Var, DeferrableSurface deferrableSurface, Void r22) {
        p3Var.close();
        deferrableSurface.d();
        return p3Var.d(false);
    }

    private void D0() {
        if (this.B != null) {
            androidx.camera.core.impl.q3 q3Var = this.f3955a;
            StringBuilder sb2 = new StringBuilder("MeteringRepeating");
            this.B.getClass();
            sb2.append(this.B.hashCode());
            q3Var.s(sb2.toString());
            androidx.camera.core.impl.q3 q3Var2 = this.f3955a;
            StringBuilder sb3 = new StringBuilder("MeteringRepeating");
            this.B.getClass();
            sb3.append(this.B.hashCode());
            q3Var2.t(sb3.toString());
            this.B.c();
            this.B = null;
        }
    }

    public static /* synthetic */ void F(x0 x0Var) {
        if (x0Var.p0()) {
            x0Var.F0(m0(x0Var.B), x0Var.B.h(), x0Var.B.i(), null, Collections.singletonList(t3.b.METERING_REPEATING));
        }
    }

    private void F0(@androidx.annotation.o0 final String str, @androidx.annotation.o0 final androidx.camera.core.impl.z2 z2Var, @androidx.annotation.o0 final androidx.camera.core.impl.s3<?> s3Var, @androidx.annotation.q0 final androidx.camera.core.impl.f3 f3Var, @androidx.annotation.q0 final List<t3.b> list) {
        this.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.i0
            @Override // java.lang.Runnable
            public final void run() {
                x0.K(this.f3546a, str, z2Var, s3Var, f3Var, list);
            }
        });
    }

    public static /* synthetic */ void G(x0 x0Var, d.a aVar) {
        c5 c5Var = x0Var.B;
        if (c5Var == null) {
            aVar.c(Boolean.FALSE);
        } else {
            aVar.c(Boolean.valueOf(x0Var.f3955a.o(m0(c5Var))));
        }
    }

    public static void H(x0 x0Var, String str, androidx.camera.core.impl.z2 z2Var, androidx.camera.core.impl.s3 s3Var, androidx.camera.core.impl.f3 f3Var, List list) {
        x0Var.getClass();
        x0Var.f0("Use case " + str + " ACTIVE", null);
        x0Var.f3955a.q(str, z2Var, s3Var, f3Var, list);
        x0Var.f3955a.u(str, z2Var, s3Var, f3Var, list);
        x0Var.Q0();
    }

    public static /* synthetic */ Object I(final x0 x0Var, final String str, final d.a aVar) {
        x0Var.getClass();
        try {
            x0Var.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.b0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.c(Boolean.valueOf(this.f3173a.f3955a.o(str)));
                }
            });
            return "isUseCaseAttached";
        } catch (RejectedExecutionException unused) {
            aVar.f(new RuntimeException("Unable to check if use case is attached. Camera executor shut down."));
            return "isUseCaseAttached";
        }
    }

    public static void K(x0 x0Var, String str, androidx.camera.core.impl.z2 z2Var, androidx.camera.core.impl.s3 s3Var, androidx.camera.core.impl.f3 f3Var, List list) {
        x0Var.getClass();
        x0Var.f0("Use case " + str + " RESET", null);
        x0Var.f3955a.u(str, z2Var, s3Var, f3Var, list);
        x0Var.X();
        x0Var.E0(false);
        x0Var.Q0();
        if (x0Var.f3959e == i.OPENED) {
            x0Var.y0();
        }
    }

    @androidx.annotation.o0
    private Collection<k> K0(@androidx.annotation.o0 Collection<androidx.camera.core.t3> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<androidx.camera.core.t3> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(k.b(it.next(), this.A));
        }
        return arrayList;
    }

    public static /* synthetic */ Object L(final x0 x0Var, final d.a aVar) {
        x0Var.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.k0
            @Override // java.lang.Runnable
            public final void run() {
                androidx.camera.core.impl.utils.futures.n.t(this.f3594a.B0(), aVar);
            }
        });
        return "Release[request=" + x0Var.f3968n.getAndIncrement() + "]";
    }

    private void M0(@androidx.annotation.o0 Collection<k> collection) {
        Size sizeF;
        boolean zIsEmpty = this.f3955a.h().isEmpty();
        ArrayList arrayList = new ArrayList();
        Rational rational = null;
        for (k kVar : collection) {
            if (!this.f3955a.o(kVar.h())) {
                this.f3955a.r(kVar.h(), kVar.d(), kVar.g(), kVar.e(), kVar.c());
                arrayList.add(kVar.h());
                if (kVar.i() == androidx.camera.core.u2.class && (sizeF = kVar.f()) != null) {
                    rational = new Rational(sizeF.getWidth(), sizeF.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        f0("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED", null);
        if (zIsEmpty) {
            this.f3962h.m0(true);
            this.f3962h.c0();
        }
        X();
        R0();
        Q0();
        E0(false);
        if (this.f3959e == i.OPENED) {
            y0();
        } else {
            z0();
        }
        if (rational != null) {
            this.f3962h.n0(rational);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0(@androidx.annotation.o0 Collection<k> collection) {
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        for (k kVar : collection) {
            if (this.f3955a.o(kVar.h())) {
                this.f3955a.p(kVar.h());
                arrayList.add(kVar.h());
                if (kVar.i() == androidx.camera.core.u2.class) {
                    z10 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        f0("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera", null);
        if (z10) {
            this.f3962h.n0(null);
        }
        X();
        if (this.f3955a.i().isEmpty()) {
            this.f3962h.a(false);
        } else {
            R0();
        }
        if (this.f3955a.h().isEmpty()) {
            this.f3962h.I();
            E0(false);
            this.f3962h.m0(false);
            this.f3967m = t0();
            a0();
            return;
        }
        Q0();
        E0(false);
        if (this.f3959e == i.OPENED) {
            y0();
        }
    }

    public static /* synthetic */ void O(x0 x0Var, List list) {
        x0Var.getClass();
        try {
            x0Var.M0(list);
        } finally {
            x0Var.f3962h.I();
        }
    }

    public static /* synthetic */ Object P(x0 x0Var, d.a aVar) {
        androidx.core.util.t.o(x0Var.f3970p == null, "Camera can only be released once, so release completer should be null on creation.");
        x0Var.f3970p = aVar;
        return "Release[camera=" + x0Var + "]";
    }

    private void R0() {
        Iterator<androidx.camera.core.impl.s3<?>> it = this.f3955a.i().iterator();
        boolean zI0 = false;
        while (it.hasNext()) {
            zI0 |= it.next().i0(false);
        }
        this.f3962h.a(zI0);
    }

    private void W() {
        c5 c5Var = this.B;
        if (c5Var != null) {
            String strM0 = m0(c5Var);
            androidx.camera.core.impl.q3 q3Var = this.f3955a;
            androidx.camera.core.impl.z2 z2VarH = this.B.h();
            androidx.camera.core.impl.s3<?> s3VarI = this.B.i();
            t3.b bVar = t3.b.METERING_REPEATING;
            q3Var.r(strM0, z2VarH, s3VarI, null, Collections.singletonList(bVar));
            this.f3955a.q(strM0, this.B.h(), this.B.i(), null, Collections.singletonList(bVar));
        }
    }

    private void X() {
        androidx.camera.core.impl.z2 z2VarD = this.f3955a.g().d();
        androidx.camera.core.impl.u0 u0VarL = z2VarD.l();
        int size = u0VarL.i().size();
        int size2 = z2VarD.p().size();
        if (z2VarD.p().isEmpty()) {
            return;
        }
        if (u0VarL.i().isEmpty()) {
            if (this.B == null) {
                this.B = new c5(this.f3964j.M(), this.L, new c5.c() { // from class: androidx.camera.camera2.internal.e0
                    @Override // androidx.camera.camera2.internal.c5.c
                    public final void a() {
                        x0.F(this.f3484a);
                    }
                });
            }
            if (r0()) {
                W();
                return;
            } else {
                androidx.camera.core.j2.c("Camera2CameraImpl", "Failed to add a repeating surface, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
                return;
            }
        }
        if (size2 == 1 && size == 1) {
            D0();
            return;
        }
        if (size >= 2) {
            D0();
            return;
        }
        if (this.B != null && !r0()) {
            D0();
            return;
        }
        androidx.camera.core.j2.a("Camera2CameraImpl", "No need to remove a previous mMeteringRepeating, SessionConfig Surfaces: " + size2 + ", CaptureConfig Surfaces: " + size);
    }

    private boolean Y(u0.a aVar) {
        if (!aVar.n().isEmpty()) {
            androidx.camera.core.j2.q("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        Iterator<androidx.camera.core.impl.z2> it = this.f3955a.f().iterator();
        while (it.hasNext()) {
            androidx.camera.core.impl.u0 u0VarL = it.next().l();
            List<DeferrableSurface> listI = u0VarL.i();
            if (!listI.isEmpty()) {
                if (u0VarL.h() != 0) {
                    aVar.y(u0VarL.h());
                }
                if (u0VarL.l() != 0) {
                    aVar.B(u0VarL.l());
                }
                Iterator<DeferrableSurface> it2 = listI.iterator();
                while (it2.hasNext()) {
                    aVar.f(it2.next());
                }
            }
        }
        if (!aVar.n().isEmpty()) {
            return true;
        }
        androidx.camera.core.j2.q("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0() {
        f0("Closing camera.", null);
        switch (this.f3959e.ordinal()) {
            case 3:
                androidx.core.util.t.o(this.f3965k == null, null);
                G0(i.INITIALIZED);
                break;
            case 4:
            default:
                f0("close() ignored due to being in state: " + this.f3959e, null);
                break;
            case 5:
            case 6:
            case 7:
                if (!this.f3963i.a() && !this.Y.c()) {
                    z = false;
                }
                this.Y.a();
                G0(i.CLOSING);
                if (z) {
                    androidx.core.util.t.o(this.f3971q.isEmpty(), null);
                    c0();
                }
                break;
            case 8:
            case 9:
                G0(i.CLOSING);
                Z(false);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> b0(@androidx.annotation.o0 CameraDevice cameraDevice) {
        final p3 p3Var = new p3(this.Q, false);
        final SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, g4.b.f96925h);
        final Surface surface = new Surface(surfaceTexture);
        final androidx.camera.core.impl.x1 x1Var = new androidx.camera.core.impl.x1(surface);
        x1Var.k().addListener(new Runnable() { // from class: androidx.camera.camera2.internal.l0
            @Override // java.lang.Runnable
            public final void run() {
                x0.x(surface, surfaceTexture);
            }
        }, androidx.camera.core.impl.utils.executor.c.b());
        z2.b bVar = new z2.b();
        bVar.i(x1Var, androidx.camera.core.m0.f5149n);
        bVar.C(1);
        f0("Start configAndClose.", null);
        androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(androidx.camera.core.impl.utils.futures.n.z(p3Var.c(bVar.p(), cameraDevice, this.D.a())));
        androidx.camera.core.impl.utils.futures.a aVar = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.n0
            @Override // androidx.camera.core.impl.utils.futures.a
            public final com.google.common.util.concurrent.t1 apply(Object obj) {
                return x0.D(p3Var, x1Var, (Void) obj);
            }
        };
        Executor executor = this.f3957c;
        dVarB.getClass();
        return (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0() {
        androidx.core.util.t.o(this.f3959e == i.RELEASING || this.f3959e == i.CLOSING, null);
        androidx.core.util.t.o(this.f3971q.isEmpty(), null);
        if (!this.f3979y) {
            h0();
            return;
        }
        if (this.f3980z) {
            f0("Ignored since configAndClose is processing", null);
            return;
        }
        if (!this.f3973s.b()) {
            this.f3979y = false;
            h0();
            f0("Ignore configAndClose and finish the close flow directly since camera is unavailable.", null);
        } else {
            f0("Open camera to configAndClose", null);
            com.google.common.util.concurrent.t1<Void> t1VarW0 = w0();
            this.f3980z = true;
            t1VarW0.addListener(new Runnable() { // from class: androidx.camera.camera2.internal.q0
                @Override // java.lang.Runnable
                public final void run() {
                    x0.w(this.f3784a);
                }
            }, this.f3957c);
        }
    }

    private CameraDevice.StateCallback d0() {
        ArrayList arrayList = new ArrayList(this.f3955a.g().d().c());
        arrayList.add(this.C.c());
        arrayList.add(this.f3963i);
        return a3.a(arrayList);
    }

    private void f0(@androidx.annotation.o0 String str, @androidx.annotation.q0 Throwable th) {
        androidx.camera.core.j2.b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th);
    }

    private int j0() {
        synchronized (this.G) {
            try {
                return this.f3975u.e() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.q0
    static List<t3.b> k0(@androidx.annotation.o0 androidx.camera.core.t3 t3Var) {
        if (t3Var.g() == null) {
            return null;
        }
        return androidx.camera.core.streamsharing.f.o0(t3Var);
    }

    static String l0(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE" : "ERROR_CAMERA_DEVICE" : "ERROR_CAMERA_DISABLED" : "ERROR_MAX_CAMERAS_IN_USE" : "ERROR_CAMERA_IN_USE" : "ERROR_NONE";
    }

    @androidx.annotation.o0
    static String m0(@androidx.annotation.o0 c5 c5Var) {
        StringBuilder sb2 = new StringBuilder("MeteringRepeating");
        c5Var.getClass();
        sb2.append(c5Var.hashCode());
        return sb2.toString();
    }

    private com.google.common.util.concurrent.t1<Void> n0() {
        if (this.f3969o == null) {
            if (this.f3959e != i.RELEASED) {
                this.f3969o = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.g0
                    @Override // androidx.concurrent.futures.d.c
                    public final Object a(d.a aVar) {
                        return x0.P(this.f3526a, aVar);
                    }
                });
            } else {
                this.f3969o = androidx.camera.core.impl.utils.futures.n.p(null);
            }
        }
        return this.f3969o;
    }

    @androidx.annotation.o0
    static String o0(@androidx.annotation.o0 androidx.camera.core.t3 t3Var) {
        return t3Var.o() + t3Var.hashCode();
    }

    private boolean r0() {
        ArrayList arrayList = new ArrayList();
        int iJ0 = j0();
        for (q3.b bVar : this.f3955a.j()) {
            if (bVar.c() == null || bVar.c().get(0) != t3.b.METERING_REPEATING) {
                if (bVar.e() == null || bVar.c() == null) {
                    androidx.camera.core.j2.q("Camera2CameraImpl", "Invalid stream spec or capture types in " + bVar);
                    return false;
                }
                androidx.camera.core.impl.z2 z2VarD = bVar.d();
                androidx.camera.core.impl.s3<?> s3VarF = bVar.f();
                for (DeferrableSurface deferrableSurface : z2VarD.p()) {
                    arrayList.add(androidx.camera.core.impl.a.a(this.X.P(iJ0, s3VarF.getInputFormat(), deferrableSurface.h()), s3VarF.getInputFormat(), deferrableSurface.h(), bVar.e().b(), bVar.c(), bVar.e().d(), s3VarF.b0(null)));
                }
            }
        }
        this.B.getClass();
        HashMap map = new HashMap();
        map.put(this.B.i(), Collections.singletonList(this.B.e()));
        try {
            this.X.B(iJ0, arrayList, map, false, false);
            f0("Surface combination with metering repeating supported!", null);
            return true;
        } catch (IllegalArgumentException e10) {
            f0("Surface combination with metering repeating  not supported!", e10);
            return false;
        }
    }

    @androidx.annotation.o0
    private q3 t0() {
        synchronized (this.G) {
            try {
                if (this.H == null) {
                    return new p3(this.Q, this.f3964j.A(), false);
                }
                return new i5(this.H, this.f3964j, this.Q, this.f3957c, this.f3958d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ Object u(x0 x0Var, d.a aVar) {
        x0Var.getClass();
        try {
            ArrayList arrayList = new ArrayList(x0Var.f3955a.g().d().c());
            arrayList.add(x0Var.C.c());
            arrayList.add(x0Var.new b(aVar));
            x0Var.f3956b.g(x0Var.f3964j.h(), x0Var.f3957c, a3.a(arrayList));
            return "configAndCloseTask";
        } catch (CameraAccessExceptionCompat | SecurityException e10) {
            x0Var.f0("Unable to open camera for configAndClose: " + e10.getMessage(), e10);
            aVar.f(e10);
            return "configAndCloseTask";
        }
    }

    private void u0(List<androidx.camera.core.t3> list) {
        for (androidx.camera.core.t3 t3Var : list) {
            String strO0 = o0(t3Var);
            if (!this.E.contains(strO0)) {
                this.E.add(strO0);
                t3Var.P();
                t3Var.N();
            }
        }
    }

    public static /* synthetic */ Object v(final x0 x0Var, final d.a aVar) {
        x0Var.getClass();
        try {
            x0Var.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.o0
                @Override // java.lang.Runnable
                public final void run() {
                    x0.G(this.f3726a, aVar);
                }
            });
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            aVar.f(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    private void v0(List<androidx.camera.core.t3> list) {
        for (androidx.camera.core.t3 t3Var : list) {
            String strO0 = o0(t3Var);
            if (this.E.contains(strO0)) {
                t3Var.Q();
                this.E.remove(strO0);
            }
        }
    }

    public static void w(x0 x0Var) {
        x0Var.f3980z = false;
        x0Var.f3979y = false;
        x0Var.f0("OpenCameraConfigAndClose is done, state: " + x0Var.f3959e, null);
        int iOrdinal = x0Var.f3959e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 4) {
            androidx.core.util.t.o(x0Var.f3971q.isEmpty(), null);
            x0Var.h0();
            return;
        }
        if (iOrdinal != 6) {
            x0Var.f0("OpenCameraConfigAndClose finished while in state: " + x0Var.f3959e, null);
        } else {
            int i10 = x0Var.f3966l;
            if (i10 == 0) {
                x0Var.P0(false);
            } else {
                x0Var.f0("OpenCameraConfigAndClose in error: ".concat(l0(i10)), null);
                x0Var.f3963i.e();
            }
        }
    }

    @androidx.annotation.o0
    @SuppressLint({"MissingPermission"})
    private com.google.common.util.concurrent.t1<Void> w0() {
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.p0
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                x0.u(this.f3745a, aVar);
                return "configAndCloseTask";
            }
        });
    }

    public static /* synthetic */ void x(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    @SuppressLint({"MissingPermission"})
    private void x0(boolean z10) {
        if (!z10) {
            this.f3963i.d();
        }
        this.f3963i.a();
        this.Y.a();
        f0("Opening camera.", null);
        G0(i.OPENING);
        try {
            this.f3956b.g(this.f3964j.h(), this.f3957c, d0());
        } catch (CameraAccessExceptionCompat e10) {
            f0("Unable to open camera due to " + e10.getMessage(), null);
            if (e10.d() != 10001) {
                this.Y.d();
            } else {
                I0(i.INITIALIZED, y.b.b(7, e10), true);
            }
        } catch (SecurityException e11) {
            f0("Unable to open camera due to " + e11.getMessage(), null);
            G0(i.REOPENING);
            this.f3963i.e();
        }
    }

    public static void y(x0 x0Var, String str) {
        x0Var.getClass();
        x0Var.f0("Use case " + str + " INACTIVE", null);
        x0Var.f3955a.t(str);
        x0Var.Q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0() {
        int iOrdinal = this.f3959e.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3) {
            O0(false);
            return;
        }
        if (iOrdinal != 4) {
            f0("open() ignored due to being in state: " + this.f3959e, null);
            return;
        }
        G0(i.REOPENING);
        if (this.f3971q.isEmpty() || this.f3980z || this.f3966l != 0) {
            return;
        }
        androidx.core.util.t.o(this.f3965k != null, "Camera Device should be open if session close is not complete");
        G0(i.OPENED);
        y0();
    }

    void A0(@androidx.annotation.o0 final androidx.camera.core.impl.z2 z2Var) {
        ScheduledExecutorService scheduledExecutorServiceF = androidx.camera.core.impl.utils.executor.c.f();
        final z2.d dVarD = z2Var.d();
        if (dVarD != null) {
            f0("Posting surface closed", new Throwable());
            scheduledExecutorServiceF.execute(new Runnable() { // from class: androidx.camera.camera2.internal.d0
                @Override // java.lang.Runnable
                public final void run() {
                    dVarD.a(z2Var, z2.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
                }
            });
        }
    }

    com.google.common.util.concurrent.t1<Void> C0(@androidx.annotation.o0 q3 q3Var, boolean z10) {
        q3Var.close();
        com.google.common.util.concurrent.t1<Void> t1VarD = q3Var.d(z10);
        f0("Releasing session in state " + this.f3959e.name(), null);
        this.f3971q.put(q3Var, t1VarD);
        androidx.camera.core.impl.utils.futures.n.j(t1VarD, new c(q3Var), androidx.camera.core.impl.utils.executor.c.b());
        return t1VarD;
    }

    void E0(boolean z10) {
        androidx.core.util.t.o(this.f3967m != null, null);
        f0("Resetting Capture Session", null);
        q3 q3Var = this.f3967m;
        androidx.camera.core.impl.z2 z2VarB = q3Var.b();
        List<androidx.camera.core.impl.u0> listI = q3Var.i();
        q3 q3VarT0 = t0();
        this.f3967m = q3VarT0;
        q3VarT0.e(z2VarB);
        this.f3967m.f(listI);
        if (this.f3959e.ordinal() != 8) {
            f0("Skipping Capture Session state check due to current camera state: " + this.f3959e + " and previous session status: " + q3Var.g(), null);
        } else if (this.f3977w && q3Var.g()) {
            f0("Close camera before creating new session", null);
            G0(i.REOPENING_QUIRK);
        }
        if (this.f3978x && q3Var.g()) {
            f0("ConfigAndClose is required when close the camera.", null);
            this.f3979y = true;
        }
        C0(q3Var, z10);
    }

    void G0(@androidx.annotation.o0 i iVar) {
        I0(iVar, null, true);
    }

    void H0(@androidx.annotation.o0 i iVar, @androidx.annotation.q0 y.b bVar) {
        I0(iVar, bVar, true);
    }

    void I0(@androidx.annotation.o0 i iVar, @androidx.annotation.q0 y.b bVar, boolean z10) {
        i0.a aVar;
        f0("Transitioning camera internal state: " + this.f3959e + " --> " + iVar, null);
        L0(iVar, bVar);
        this.f3959e = iVar;
        switch (iVar) {
            case RELEASED:
                aVar = i0.a.RELEASED;
                break;
            case RELEASING:
                aVar = i0.a.RELEASING;
                break;
            case INITIALIZED:
                aVar = i0.a.CLOSED;
                break;
            case PENDING_OPEN:
                aVar = i0.a.PENDING_OPEN;
                break;
            case CLOSING:
            case REOPENING_QUIRK:
                aVar = i0.a.CLOSING;
                break;
            case REOPENING:
            case OPENING:
                aVar = i0.a.OPENING;
                break;
            case OPENED:
                aVar = i0.a.OPEN;
                break;
            case CONFIGURED:
                aVar = i0.a.CONFIGURED;
                break;
            default:
                throw new IllegalStateException("Unknown state: " + iVar);
        }
        this.f3976v.f(this, aVar, z10);
        this.f3960f.j(aVar);
        this.f3961g.c(aVar, bVar);
    }

    void J0(@androidx.annotation.o0 List<androidx.camera.core.impl.u0> list) {
        ArrayList arrayList = new ArrayList();
        for (androidx.camera.core.impl.u0 u0Var : list) {
            u0.a aVarK = u0.a.k(u0Var);
            if (u0Var.k() == 5 && u0Var.d() != null) {
                aVarK.t(u0Var.d());
            }
            if (!u0Var.i().isEmpty() || !u0Var.n() || Y(aVarK)) {
                arrayList.add(aVarK.h());
            }
        }
        f0("Issue capture request", null);
        this.f3967m.f(arrayList);
    }

    void L0(@androidx.annotation.o0 i iVar, @androidx.annotation.q0 y.b bVar) {
        if (androidx.tracing.b.i()) {
            androidx.tracing.b.k("CX:C2State[" + this + "]", iVar.ordinal());
            if (bVar != null) {
                this.f3972r++;
            }
            if (this.f3972r > 0) {
                androidx.tracing.b.k("CX:C2StateErrorCode[" + this + "]", bVar != null ? bVar.d() : 0);
            }
        }
    }

    void O0(boolean z10) {
        f0("Attempting to force open the camera.", null);
        if (this.f3976v.j(this)) {
            x0(z10);
        } else {
            f0("No cameras available. Waiting for available camera before opening camera.", null);
            G0(i.PENDING_OPEN);
        }
    }

    void P0(boolean z10) {
        f0("Attempting to open the camera.", null);
        if (this.f3973s.b() && this.f3976v.j(this)) {
            x0(z10);
        } else {
            f0("No cameras available. Waiting for available camera before opening camera.", null);
            G0(i.PENDING_OPEN);
        }
    }

    void Q0() {
        z2.h hVarE = this.f3955a.e();
        if (!hVarE.g()) {
            this.f3962h.l0();
            this.f3967m.e(this.f3962h.b());
            return;
        }
        this.f3962h.o0(hVarE.d().q());
        hVarE.b(this.f3962h.b());
        this.f3967m.e(hVarE.d());
    }

    void Z(boolean z10) {
        androidx.core.util.t.o(this.f3959e == i.CLOSING || this.f3959e == i.RELEASING || (this.f3959e == i.REOPENING && this.f3966l != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.f3959e + " (error: " + l0(this.f3966l) + ")");
        E0(z10);
        this.f3967m.h();
    }

    @Override // androidx.camera.core.impl.i0
    @androidx.annotation.o0
    public androidx.camera.core.impl.k2<i0.a> c() {
        return this.f3960f;
    }

    @Override // androidx.camera.core.impl.i0
    public void close() {
        this.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.r0
            @Override // java.lang.Runnable
            public final void run() {
                this.f3792a.a0();
            }
        });
    }

    @Override // androidx.camera.core.impl.i0, androidx.camera.core.p
    @androidx.annotation.o0
    public androidx.camera.core.impl.x d() {
        return this.F;
    }

    @Override // androidx.camera.core.t3.b
    public void e(@androidx.annotation.o0 androidx.camera.core.t3 t3Var) {
        t3Var.getClass();
        final String strO0 = o0(t3Var);
        final androidx.camera.core.impl.z2 z2VarX = this.A ? t3Var.x() : t3Var.v();
        final androidx.camera.core.impl.s3<?> s3VarJ = t3Var.j();
        final androidx.camera.core.impl.f3 f3VarE = t3Var.e();
        final List<t3.b> listO0 = t3Var.g() == null ? null : androidx.camera.core.streamsharing.f.o0(t3Var);
        this.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.u0
            @Override // java.lang.Runnable
            public final void run() {
                x0.B(this.f3880a, strO0, z2VarX, s3VarJ, f3VarE, listO0);
            }
        });
    }

    void e0(@androidx.annotation.o0 String str) {
        f0(str, null);
    }

    @Override // androidx.camera.core.impl.i0
    @androidx.annotation.o0
    public androidx.camera.core.impl.h0 f() {
        return this.f3964j;
    }

    @androidx.annotation.q0
    androidx.camera.core.impl.z2 g0(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
        for (androidx.camera.core.impl.z2 z2Var : this.f3955a.h()) {
            if (z2Var.p().contains(deferrableSurface)) {
                return z2Var;
            }
        }
        return null;
    }

    void h0() {
        androidx.core.util.t.o(this.f3959e == i.RELEASING || this.f3959e == i.CLOSING, null);
        androidx.core.util.t.o(this.f3971q.isEmpty(), null);
        this.f3965k = null;
        if (this.f3959e == i.CLOSING) {
            G0(i.INITIALIZED);
            return;
        }
        this.f3956b.i(this.f3973s);
        G0(i.RELEASED);
        d.a<Void> aVar = this.f3970p;
        if (aVar != null) {
            aVar.c(null);
            this.f3970p = null;
        }
    }

    @Override // androidx.camera.core.impl.i0
    public void i(@androidx.annotation.q0 androidx.camera.core.impl.x xVar) {
        if (xVar == null) {
            xVar = androidx.camera.core.impl.a0.a();
        }
        androidx.camera.core.impl.b3 b3VarP = xVar.P(null);
        this.F = xVar;
        synchronized (this.G) {
            this.H = b3VarP;
        }
    }

    @androidx.annotation.o0
    @androidx.annotation.m1
    public e i0() {
        return this.f3973s;
    }

    @Override // androidx.camera.core.impl.i0
    public void j(boolean z10) {
        this.A = z10;
    }

    @Override // androidx.camera.core.t3.b
    public void k(@androidx.annotation.o0 androidx.camera.core.t3 t3Var) {
        t3Var.getClass();
        final String strO0 = o0(t3Var);
        final androidx.camera.core.impl.z2 z2VarX = this.A ? t3Var.x() : t3Var.v();
        final androidx.camera.core.impl.s3<?> s3VarJ = t3Var.j();
        final androidx.camera.core.impl.f3 f3VarE = t3Var.e();
        final List<t3.b> listO0 = t3Var.g() == null ? null : androidx.camera.core.streamsharing.f.o0(t3Var);
        this.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.w0
            @Override // java.lang.Runnable
            public final void run() {
                x0.H(this.f3936a, strO0, z2VarX, s3VarJ, f3VarE, listO0);
            }
        });
    }

    @Override // androidx.camera.core.impl.i0
    @androidx.annotation.o0
    public CameraControlInternal m() {
        return this.f3962h;
    }

    @Override // androidx.camera.core.impl.i0
    public void n(final boolean z10) {
        this.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.j0
            @Override // java.lang.Runnable
            public final void run() {
                x0.A(this.f3584a, z10);
            }
        });
    }

    @Override // androidx.camera.core.impl.i0
    public void o(@androidx.annotation.o0 Collection<androidx.camera.core.t3> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f3962h.c0();
        u0(new ArrayList<>(arrayList));
        final ArrayList arrayList2 = new ArrayList(K0(arrayList));
        try {
            this.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.s0
                @Override // java.lang.Runnable
                public final void run() {
                    x0.O(this.f3836a, arrayList2);
                }
            });
        } catch (RejectedExecutionException e10) {
            f0("Unable to attach use cases.", e10);
            this.f3962h.I();
        }
    }

    @Override // androidx.camera.core.impl.i0
    public void open() {
        this.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.f3667a.z0();
            }
        });
    }

    @Override // androidx.camera.core.impl.i0
    public void p(@androidx.annotation.o0 Collection<androidx.camera.core.t3> collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(K0(arrayList));
        v0(new ArrayList<>(arrayList));
        this.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f3536a.N0(arrayList2);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.annotation.m1
    boolean p0() {
        try {
            return ((Boolean) androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.t0
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    x0.v(this.f3851a, aVar);
                    return "isMeteringRepeatingAttached";
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException("Unable to check if MeteringRepeating is attached.", e10);
        }
    }

    @Override // androidx.camera.core.t3.b
    public void q(@androidx.annotation.o0 androidx.camera.core.t3 t3Var) {
        t3Var.getClass();
        F0(o0(t3Var), this.A ? t3Var.x() : t3Var.v(), t3Var.j(), t3Var.e(), t3Var.g() == null ? null : androidx.camera.core.streamsharing.f.o0(t3Var));
    }

    boolean q0() {
        return this.f3971q.isEmpty();
    }

    @Override // androidx.camera.core.impl.i0
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> release() {
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.c0
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return x0.L(this.f3191a, aVar);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.annotation.m1
    boolean s0(@androidx.annotation.o0 androidx.camera.core.t3 t3Var) {
        try {
            final String strO0 = o0(t3Var);
            return ((Boolean) androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.f0
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    x0.I(this.f3511a, strO0, aVar);
                    return "isUseCaseAttached";
                }
            }).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e10) {
            throw new RuntimeException("Unable to check if use case is attached.", e10);
        }
    }

    @Override // androidx.camera.core.t3.b
    public void t(@androidx.annotation.o0 androidx.camera.core.t3 t3Var) {
        t3Var.getClass();
        final String strO0 = o0(t3Var);
        this.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.v0
            @Override // java.lang.Runnable
            public final void run() {
                x0.y(this.f3919a, strO0);
            }
        });
    }

    @androidx.annotation.o0
    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.f3964j.h());
    }

    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    void y0() {
        androidx.core.util.t.o(this.f3959e == i.OPENED, null);
        z2.h hVarG = this.f3955a.g();
        if (!hVarG.g()) {
            f0("Unable to create capture session due to conflicting configurations", null);
            return;
        }
        if (!this.f3976v.k(this.f3965k.getId(), this.f3975u.d(this.f3965k.getId()))) {
            f0("Unable to create capture session in camera operating mode = " + this.f3975u.e(), null);
            return;
        }
        HashMap map = new HashMap();
        k5.m(this.f3955a.h(), this.f3955a.i(), map);
        this.f3967m.j(map);
        q3 q3Var = this.f3967m;
        androidx.camera.core.impl.z2 z2VarD = hVarG.d();
        CameraDevice cameraDevice = this.f3965k;
        cameraDevice.getClass();
        androidx.camera.core.impl.utils.futures.n.j(q3Var.c(z2VarD, cameraDevice, this.D.a()), new d(q3Var), this.f3957c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Camera2CameraImpl.java */
    class h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f3993c = 2000;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private a f3994a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: compiled from: Camera2CameraImpl.java */
        class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ScheduledFuture<?> f3996a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final AtomicBoolean f3997b = new AtomicBoolean(false);

            a() {
                this.f3996a = x0.this.f3958d.schedule(new Runnable() { // from class: androidx.camera.camera2.internal.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4071a.d();
                    }
                }, 2000L, TimeUnit.MILLISECONDS);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d() {
                if (this.f3997b.getAndSet(true)) {
                    return;
                }
                x0.this.f3957c.execute(new Runnable() { // from class: androidx.camera.camera2.internal.a1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f3160a.e();
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void e() {
                if (x0.this.f3959e == i.OPENING) {
                    x0.this.e0("Camera onError timeout, reopen it.");
                    x0.this.G0(i.REOPENING);
                    x0.this.f3963i.e();
                } else {
                    x0.this.e0("Camera skip reopen at state: " + x0.this.f3959e);
                }
            }

            public void c() {
                this.f3997b.set(true);
                this.f3996a.cancel(true);
            }

            public boolean f() {
                return this.f3997b.get();
            }
        }

        private h() {
            this.f3994a = null;
        }

        public void a() {
            a aVar = this.f3994a;
            if (aVar != null) {
                aVar.c();
            }
            this.f3994a = null;
        }

        public void b() {
            x0.this.e0("Camera receive onErrorCallback");
            a();
        }

        public boolean c() {
            a aVar = this.f3994a;
            return (aVar == null || aVar.f()) ? false : true;
        }

        public void d() {
            if (x0.this.f3959e != i.OPENING) {
                x0.this.e0("Don't need the onError timeout handler.");
                return;
            }
            x0.this.e0("Camera waiting for onError.");
            a();
            this.f3994a = new a();
        }

        /* synthetic */ h(x0 x0Var, a aVar) {
            this();
        }
    }
}
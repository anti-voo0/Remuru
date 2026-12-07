package androidx.media3.exoplayer.video;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.exoplayer.video.x;

/* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class x {
    private static final long A = 20000000;
    private static final long B = 80;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f54998u = "VideoFrameReleaseHelper";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final long f54999v = 5000000000L;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final float f55000w = 0.1f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final float f55001x = 1.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f55002y = 30;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @m1
    public static final long f55003z = 500;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f55005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f55006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private c f55007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f55008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private Surface f55009f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f55011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f55012i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f55015l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f55016m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f55017n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f55018o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f55019p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f55020q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f55021r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f55022s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f55023t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f55004a = new j();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f55010g = -1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f55013j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f55014k = 0;

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    @x0(30)
    private static final class b {
        private b() {
        }

        public static void a(Surface surface, float f10) {
            try {
                surface.setFrameRate(f10, f10 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e10) {
                androidx.media3.common.util.c0.e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    static abstract class c implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Choreographer f55024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final DisplayManager f55025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile long f55026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile long f55027d;

        /* JADX INFO: Access modifiers changed from: private */
        @androidx.annotation.q0
        public static c b(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            if (displayManager == null) {
                return null;
            }
            try {
                Choreographer choreographer = Choreographer.getInstance();
                return Build.VERSION.SDK_INT >= 33 ? new e(choreographer, displayManager) : new d(choreographer, displayManager, r0);
            } catch (RuntimeException e10) {
                androidx.media3.common.util.c0.o("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e10);
                return null;
            }
        }

        @androidx.annotation.i
        void c() {
            this.f55025b.registerDisplayListener(this, r1.J());
        }

        @androidx.annotation.i
        void d() {
            this.f55025b.unregisterDisplayListener(this);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i10) {
        }

        private c(Choreographer choreographer, DisplayManager displayManager) {
            this.f55024a = choreographer;
            this.f55025b = displayManager;
            this.f55026c = -9223372036854775807L;
            this.f55027d = -9223372036854775807L;
        }
    }

    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    private static final class d extends c implements Choreographer.FrameCallback {
        private d(Choreographer choreographer, DisplayManager displayManager) {
            super(choreographer, displayManager);
        }

        private static long e(DisplayManager displayManager) {
            Display display = displayManager.getDisplay(0);
            if (display != null) {
                return (long) (1.0E9d / ((double) display.getRefreshRate()));
            }
            androidx.media3.common.util.c0.n("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            return -9223372036854775807L;
        }

        @Override // androidx.media3.exoplayer.video.x.c
        void c() {
            super.c();
            this.f55024a.postFrameCallback(this);
            this.f55027d = e(this.f55025b);
        }

        @Override // androidx.media3.exoplayer.video.x.c
        void d() {
            super.d();
            this.f55024a.removeFrameCallback(this);
            this.f55026c = -9223372036854775807L;
            this.f55027d = -9223372036854775807L;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            this.f55026c = j10;
            this.f55024a.postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            if (i10 == 0) {
                this.f55024a.postFrameCallback(this);
                this.f55027d = e(this.f55025b);
            }
        }

        d(Choreographer choreographer, DisplayManager displayManager, a aVar) {
            super(choreographer, displayManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: VideoFrameReleaseHelper.java */
    @x0(33)
    static final class e extends c implements Choreographer$VsyncCallback {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Handler f55028e;

        @Override // androidx.media3.exoplayer.video.x.c
        void c() {
            super.c();
            this.f55024a.postVsyncCallback(this);
        }

        @Override // androidx.media3.exoplayer.video.x.c
        void d() {
            super.d();
            this.f55028e.removeCallbacksAndMessages(null);
            d0.a(this.f55024a, this);
            this.f55026c = -9223372036854775807L;
            this.f55027d = -9223372036854775807L;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i10) {
            if (i10 == 0) {
                this.f55024a.postVsyncCallback(this);
            }
        }

        public void onVsync(Choreographer.FrameData frameData) {
            this.f55026c = a0.a(frameData);
            Choreographer.FrameTimeline[] frameTimelineArrA = b0.a(frameData);
            if (frameTimelineArrA.length >= 2) {
                long jA = c0.a(frameTimelineArrA[1]) - c0.a(frameTimelineArrA[0]);
                this.f55027d = jA != 0 ? jA : -9223372036854775807L;
            } else {
                this.f55027d = -9223372036854775807L;
            }
            this.f55028e.postDelayed(new Runnable() { // from class: androidx.media3.exoplayer.video.e0
                @Override // java.lang.Runnable
                public final void run() {
                    x.e eVar = this.f54658a;
                    eVar.f55024a.postVsyncCallback(eVar);
                }
            }, 500L);
        }

        private e(Choreographer choreographer, DisplayManager displayManager) {
            super(choreographer, displayManager);
            this.f55028e = r1.J();
        }
    }

    public x(Context context) {
        this.f55005b = context;
    }

    private static boolean b(long j10, long j11) {
        return Math.abs(j10 - j11) <= A;
    }

    private void c() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f55009f) == null || this.f55014k == Integer.MIN_VALUE || this.f55012i == 0.0f || !surface.isValid()) {
            return;
        }
        this.f55012i = 0.0f;
        b.a(this.f55009f, 0.0f);
    }

    private long d(long j10, long j11, long j12) {
        long j13;
        long j14 = (((j10 - j11) / j12) * j12) + j11;
        if (j10 <= j14) {
            j13 = j14 - j12;
        } else {
            j13 = j14;
            j14 += j12;
        }
        long j15 = j14 - j10;
        long j16 = j10 - j13;
        long jAbs = Math.abs(j15 - j16);
        if (jAbs < j12 / 2) {
            long j17 = j12 / 4;
            if (jAbs < j17) {
                long j18 = this.f55015l;
                if (j18 != 0) {
                    this.f55016m = j18;
                } else {
                    if (j15 < j16) {
                        j17 = -j17;
                    }
                    this.f55016m = j17;
                }
            } else {
                this.f55016m = 0L;
            }
        } else {
            this.f55016m = this.f55015l;
        }
        return j15 + this.f55016m < j16 ? j14 : j13;
    }

    private void l() {
        this.f55017n = 0L;
        this.f55021r = -1L;
        this.f55018o = -1L;
        this.f55015l = 0L;
        this.f55016m = 0L;
    }

    private void o() {
        if (Build.VERSION.SDK_INT < 30 || this.f55009f == null) {
            return;
        }
        float fB = this.f55004a.e() ? this.f55004a.b() : this.f55010g;
        float f10 = this.f55011h;
        if (fB == f10) {
            return;
        }
        if (fB != -1.0f && f10 != -1.0f) {
            if (Math.abs(fB - this.f55011h) < ((!this.f55004a.e() || this.f55004a.d() < f54999v) ? 1.0f : 0.1f)) {
                return;
            }
        } else if (fB == -1.0f && this.f55004a.c() < 30) {
            return;
        }
        this.f55011h = fB;
        p(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void p(boolean z10) {
        Surface surface;
        float f10;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f55009f) == null || this.f55014k == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        if (this.f55008e) {
            float f11 = this.f55011h;
            f10 = f11 != -1.0f ? f11 * this.f55013j : 0.0f;
        }
        if (z10 || this.f55012i != f10) {
            this.f55012i = f10;
            b.a(this.f55009f, f10);
        }
    }

    public long a(long j10, long j11) {
        long j12;
        float fA;
        float f10;
        if (this.f55021r == -1) {
            j12 = j10;
        } else {
            if (this.f55004a.e()) {
                fA = (this.f55017n - this.f55021r) * this.f55004a.a();
                f10 = this.f55013j;
            } else {
                fA = (j11 - this.f55023t) * 1000;
                f10 = this.f55013j;
            }
            long j13 = this.f55022s + ((long) (fA / f10));
            if (b(j10, j13)) {
                j12 = j13;
            } else {
                l();
                j12 = j10;
            }
        }
        this.f55018o = this.f55017n;
        this.f55019p = j12;
        this.f55020q = j11;
        c cVar = this.f55007d;
        if (cVar != null) {
            long j14 = cVar.f55026c;
            long j15 = this.f55007d.f55027d;
            if (j14 != -9223372036854775807L && j15 != -9223372036854775807L) {
                return d(j12, j14, j15) - ((j15 * B) / 100);
            }
        }
        return j12;
    }

    public void e(float f10) {
        this.f55010g = f10;
        this.f55004a.g();
        o();
    }

    public void f(long j10) {
        long j11 = this.f55018o;
        if (j11 != -1) {
            this.f55021r = j11;
            this.f55022s = this.f55019p;
            this.f55023t = this.f55020q;
            this.f55015l = this.f55016m;
        }
        this.f55017n++;
        this.f55004a.f(j10 * 1000);
        o();
    }

    public void g(float f10) {
        this.f55013j = f10;
        p(false);
    }

    public void h() {
        l();
    }

    public void i() {
        this.f55008e = true;
        l();
        if (!this.f55006c) {
            this.f55007d = c.b(this.f55005b);
        }
        c cVar = this.f55007d;
        if (cVar != null) {
            cVar.c();
        }
        p(false);
    }

    public void j() {
        this.f55008e = false;
        c cVar = this.f55007d;
        if (cVar != null) {
            cVar.d();
        }
        c();
    }

    public void k(@androidx.annotation.q0 Surface surface) {
        if (this.f55009f == surface) {
            return;
        }
        c();
        this.f55009f = surface;
        p(true);
    }

    public void m(int i10) {
        if (this.f55014k == i10) {
            return;
        }
        this.f55014k = i10;
        p(true);
    }

    @m1
    public void n(long j10, long j11) {
        c cVar = this.f55007d;
        cVar.getClass();
        cVar.f55026c = j10;
        this.f55007d.f55027d = j11;
    }
}
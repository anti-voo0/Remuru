package androidx.camera.core.impl;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.c1;
import androidx.concurrent.futures.d;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class DeferrableSurface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f4428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private int f4429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private boolean f4430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private d.a<Void> f4431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.common.util.concurrent.t1<Void> f4432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("mLock")
    private d.a<Void> f4433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.common.util.concurrent.t1<Void> f4434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.o0
    private final Size f4435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f4436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    Class<?> f4437j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f4424l = "DeferrableSurface";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Size f4423k = new Size(0, 0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final boolean f4425m = androidx.camera.core.j2.h("DeferrableSurface");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final AtomicInteger f4426n = new AtomicInteger(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final AtomicInteger f4427o = new AtomicInteger(0);

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final class SurfaceClosedException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        DeferrableSurface f4438a;

        public SurfaceClosedException(@androidx.annotation.o0 String str, @androidx.annotation.o0 DeferrableSurface deferrableSurface) {
            super(str);
            this.f4438a = deferrableSurface;
        }

        @androidx.annotation.o0
        public DeferrableSurface a() {
            return this.f4438a;
        }
    }

    public static final class SurfaceUnavailableException extends Exception {
        public SurfaceUnavailableException(@androidx.annotation.o0 String str) {
            super(str);
        }
    }

    public DeferrableSurface() {
        this(f4423k, 0);
    }

    public static /* synthetic */ Object a(DeferrableSurface deferrableSurface, d.a aVar) {
        synchronized (deferrableSurface.f4428a) {
            deferrableSurface.f4431d = aVar;
        }
        return "DeferrableSurface-termination(" + deferrableSurface + ")";
    }

    public static /* synthetic */ Object b(DeferrableSurface deferrableSurface, d.a aVar) {
        synchronized (deferrableSurface.f4428a) {
            deferrableSurface.f4433f = aVar;
        }
        return "DeferrableSurface-close(" + deferrableSurface + ")";
    }

    public static /* synthetic */ void c(DeferrableSurface deferrableSurface, String str) {
        deferrableSurface.getClass();
        try {
            deferrableSurface.f4432e.get();
            deferrableSurface.o("Surface terminated", f4427o.decrementAndGet(), f4426n.get());
        } catch (Exception e10) {
            androidx.camera.core.j2.c("DeferrableSurface", "Unexpected surface termination for " + deferrableSurface + "\nStack Trace:\n" + str);
            synchronized (deferrableSurface.f4428a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", deferrableSurface, Boolean.valueOf(deferrableSurface.f4430c), Integer.valueOf(deferrableSurface.f4429b)), e10);
            }
        }
    }

    private void o(@androidx.annotation.o0 String str, int i10, int i11) {
        if (!f4425m && androidx.camera.core.j2.h("DeferrableSurface")) {
            androidx.camera.core.j2.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        androidx.camera.core.j2.a("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    public void d() {
        d.a<Void> aVar;
        synchronized (this.f4428a) {
            try {
                if (this.f4430c) {
                    aVar = null;
                } else {
                    this.f4430c = true;
                    this.f4433f.c(null);
                    if (this.f4429b == 0) {
                        aVar = this.f4431d;
                        this.f4431d = null;
                    } else {
                        aVar = null;
                    }
                    if (androidx.camera.core.j2.h("DeferrableSurface")) {
                        androidx.camera.core.j2.a("DeferrableSurface", "surface closed,  useCount=" + this.f4429b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    public void e() {
        d.a<Void> aVar;
        synchronized (this.f4428a) {
            try {
                int i10 = this.f4429b;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i11 = i10 - 1;
                this.f4429b = i11;
                if (i11 == 0 && this.f4430c) {
                    aVar = this.f4431d;
                    this.f4431d = null;
                } else {
                    aVar = null;
                }
                if (androidx.camera.core.j2.h("DeferrableSurface")) {
                    androidx.camera.core.j2.a("DeferrableSurface", "use count-1,  useCount=" + this.f4429b + " closed=" + this.f4430c + " " + this);
                    if (this.f4429b == 0) {
                        o("Surface no longer in use", f4427o.get(), f4426n.decrementAndGet());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.c(null);
        }
    }

    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> f() {
        return androidx.camera.core.impl.utils.futures.n.s(this.f4434g);
    }

    @androidx.annotation.q0
    public Class<?> g() {
        return this.f4437j;
    }

    @androidx.annotation.o0
    public Size h() {
        return this.f4435h;
    }

    public int i() {
        return this.f4436i;
    }

    @androidx.annotation.o0
    public final com.google.common.util.concurrent.t1<Surface> j() {
        synchronized (this.f4428a) {
            try {
                if (this.f4430c) {
                    return androidx.camera.core.impl.utils.futures.n.n(new SurfaceClosedException("DeferrableSurface already closed.", this));
                }
                return p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> k() {
        return androidx.camera.core.impl.utils.futures.n.s(this.f4432e);
    }

    @androidx.annotation.m1
    public int l() {
        int i10;
        synchronized (this.f4428a) {
            i10 = this.f4429b;
        }
        return i10;
    }

    public void m() throws SurfaceClosedException {
        synchronized (this.f4428a) {
            try {
                int i10 = this.f4429b;
                if (i10 == 0 && this.f4430c) {
                    throw new SurfaceClosedException("Cannot begin use on a closed surface.", this);
                }
                this.f4429b = i10 + 1;
                if (androidx.camera.core.j2.h("DeferrableSurface")) {
                    if (this.f4429b == 1) {
                        o("New surface in use", f4427o.get(), f4426n.incrementAndGet());
                    }
                    androidx.camera.core.j2.a("DeferrableSurface", "use count+1, useCount=" + this.f4429b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean n() {
        boolean z10;
        synchronized (this.f4428a) {
            z10 = this.f4430c;
        }
        return z10;
    }

    @androidx.annotation.o0
    protected abstract com.google.common.util.concurrent.t1<Surface> p();

    public void q(@androidx.annotation.o0 Class<?> cls) {
        this.f4437j = cls;
    }

    public DeferrableSurface(@androidx.annotation.o0 Size size, int i10) {
        this.f4428a = new Object();
        this.f4429b = 0;
        this.f4430c = false;
        this.f4435h = size;
        this.f4436i = i10;
        com.google.common.util.concurrent.t1<Void> t1VarA = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.impl.b1
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return DeferrableSurface.a(this.f4460a, aVar);
            }
        });
        this.f4432e = t1VarA;
        this.f4434g = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.impl.c1
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return DeferrableSurface.b(this.f4465a, aVar);
            }
        });
        if (androidx.camera.core.j2.h("DeferrableSurface")) {
            o("Surface created", f4427o.incrementAndGet(), f4426n.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            t1VarA.addListener(new Runnable() { // from class: androidx.camera.core.impl.d1
                @Override // java.lang.Runnable
                public final void run() {
                    DeferrableSurface.c(this.f4471a, stackTraceString);
                }
            }, androidx.camera.core.impl.utils.executor.c.b());
        }
    }
}
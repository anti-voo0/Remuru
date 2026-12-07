package androidx.camera.core;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.os.Trace;
import android.util.SparseArray;
import androidx.annotation.c1;
import androidx.camera.core.f0;
import androidx.camera.core.impl.CameraValidator;
import androidx.camera.core.impl.MetadataHolderService;
import androidx.camera.core.impl.QuirkSettingsLoader;
import androidx.camera.core.impl.b0;
import androidx.camera.core.impl.c0;
import androidx.camera.core.impl.t3;
import androidx.camera.core.z2;
import androidx.concurrent.futures.d;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraX.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@androidx.annotation.s0(markerClass = {s0.class})
@androidx.annotation.l0
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.camera.core.impl.o0 f4173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0 f4175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f4176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f4177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    private final HandlerThread f4178f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private androidx.camera.core.impl.c0 f4179g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.camera.core.impl.b0 f4180h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.camera.core.impl.t3 f4181i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final z2 f4182j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.common.util.concurrent.t1<Void> f4183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.b0("mInitializeLock")
    private a f4184l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.b0("mInitializeLock")
    private com.google.common.util.concurrent.t1<Void> f4185m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Integer f4186n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f4170p = "retry_token";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f4169o = "CameraX";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Object f4171q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.b0("MIN_LOG_LEVEL_LOCK")
    private static final SparseArray<Integer> f4172r = new SparseArray<>();

    /* JADX INFO: compiled from: CameraX.java */
    private enum a {
        UNINITIALIZED,
        INITIALIZING,
        INITIALIZING_ERROR,
        INITIALIZED,
        SHUTDOWN
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public e0(@androidx.annotation.o0 Context context, @androidx.annotation.q0 f0.b bVar) {
        this(context, bVar, new QuirkSettingsLoader());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0103 A[Catch: all -> 0x015a, TryCatch #4 {all -> 0x015a, blocks: (B:3:0x001b, B:5:0x0023, B:7:0x0045, B:9:0x005f, B:11:0x0069, B:18:0x0078, B:20:0x0087, B:21:0x008a, B:24:0x0094, B:25:0x00a0, B:26:0x00a1, B:27:0x00ad, B:28:0x00ae, B:29:0x00ba, B:30:0x00bb, B:34:0x00d4, B:35:0x0103, B:36:0x0105, B:39:0x010b, B:41:0x0111, B:42:0x0118, B:44:0x011c, B:45:0x0143, B:47:0x0147, B:48:0x014b, B:53:0x0159, B:37:0x0106, B:38:0x010a), top: B:59:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(final e0 e0Var, Context context, final Executor executor, final int i10, final d.a aVar, final long j10) {
        z2.d dVarD;
        e0Var.getClass();
        androidx.tracing.b.c("CX:initAndRetryRecursively");
        final Context contextA = androidx.camera.core.impl.utils.h.a(context);
        try {
            try {
                c0.a aVarR0 = e0Var.f4175c.r0(null);
                if (aVarR0 == null) {
                    throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                }
                androidx.camera.core.impl.s0 s0VarA = androidx.camera.core.impl.s0.a(e0Var.f4176d, e0Var.f4177e);
                x xVarP0 = e0Var.f4175c.p0(null);
                e0Var.f4179g = aVarR0.a(contextA, s0VarA, xVarP0, e0Var.f4175c.s0());
                b0.a aVarU0 = e0Var.f4175c.u0(null);
                if (aVarU0 == null) {
                    throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                }
                e0Var.f4180h = aVarU0.a(contextA, e0Var.f4179g.a(), e0Var.f4179g.c());
                t3.c cVarY0 = e0Var.f4175c.y0(null);
                if (cVarY0 == null) {
                    throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                e0Var.f4181i = cVarY0.a(contextA);
                if (executor instanceof t) {
                    ((t) executor).d(e0Var.f4179g);
                }
                e0Var.f4173a.g(e0Var.f4179g);
                CameraValidator.a(contextA, e0Var.f4173a, xVarP0);
                if (i10 > 1) {
                    e0Var.t(null);
                }
                e0Var.q();
                aVar.c(null);
            } finally {
                Trace.endSection();
            }
        } catch (InitializationException e10) {
            e = e10;
            androidx.camera.core.impl.k0 k0Var = new androidx.camera.core.impl.k0(j10, i10, e);
            dVarD = e0Var.f4182j.d(k0Var);
            e0Var.t(k0Var);
            if (!dVarD.d() || i10 >= Integer.MAX_VALUE) {
                synchronized (e0Var.f4174b) {
                    e0Var.f4184l = a.INITIALIZING_ERROR;
                }
                if (dVarD.c()) {
                    e0Var.q();
                    aVar.c(null);
                } else if (e instanceof CameraValidator.CameraIdListIncorrectException) {
                    String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator.CameraIdListIncorrectException) e).a();
                    j2.d("CameraX", str, e);
                    aVar.f(new InitializationException(new CameraUnavailableException(3, str)));
                } else if (e instanceof InitializationException) {
                    aVar.f(e);
                } else {
                    aVar.f(new InitializationException(e));
                }
            } else {
                j2.r("CameraX", "Retry init. Start time " + j10 + " current time " + SystemClock.elapsedRealtime(), e);
                androidx.core.os.k.d(e0Var.f4177e, new Runnable() { // from class: androidx.camera.core.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f4116a.n(executor, j10, i10 + 1, contextA, aVar);
                    }
                }, "retry_token", dVarD.b());
            }
        } catch (CameraValidator.CameraIdListIncorrectException e11) {
            e = e11;
            androidx.camera.core.impl.k0 k0Var2 = new androidx.camera.core.impl.k0(j10, i10, e);
            dVarD = e0Var.f4182j.d(k0Var2);
            e0Var.t(k0Var2);
            if (dVarD.d()) {
                synchronized (e0Var.f4174b) {
                }
            }
        } catch (RuntimeException e12) {
            e = e12;
            androidx.camera.core.impl.k0 k0Var22 = new androidx.camera.core.impl.k0(j10, i10, e);
            dVarD = e0Var.f4182j.d(k0Var22);
            e0Var.t(k0Var22);
            if (dVarD.d()) {
            }
        }
    }

    public static /* synthetic */ void b(e0 e0Var, d.a aVar) {
        if (e0Var.f4178f != null) {
            Executor executor = e0Var.f4176d;
            if (executor instanceof t) {
                ((t) executor).c();
            }
            e0Var.f4178f.quit();
        }
        aVar.c(null);
    }

    public static /* synthetic */ Object c(e0 e0Var, Context context, d.a aVar) {
        e0Var.n(e0Var.f4176d, SystemClock.elapsedRealtime(), 1, context, aVar);
        return "CameraX initInternal";
    }

    public static /* synthetic */ Object d(final e0 e0Var, final d.a aVar) {
        e0Var.f4173a.c().addListener(new Runnable() { // from class: androidx.camera.core.z
            @Override // java.lang.Runnable
            public final void run() {
                e0.b(this.f5779a, aVar);
            }
        }, e0Var.f4176d);
        return "CameraX shutdownInternal";
    }

    private static void f(@androidx.annotation.q0 Integer num) {
        synchronized (f4171q) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray<Integer> sparseArray = f4172r;
                int iIntValue = sparseArray.get(num.intValue()).intValue() - 1;
                if (iIntValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(iIntValue));
                }
                u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.q0
    private static f0.b j(@androidx.annotation.o0 Context context) {
        ComponentCallbacks2 componentCallbacks2B = androidx.camera.core.impl.utils.h.b(context);
        if (componentCallbacks2B instanceof f0.b) {
            return (f0.b) componentCallbacks2B;
        }
        try {
            Context contextA = androidx.camera.core.impl.utils.h.a(context);
            Bundle bundle = contextA.getPackageManager().getServiceInfo(new ComponentName(contextA, (Class<?>) MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (f0.b) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
            }
            j2.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            e = e10;
            j2.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (ClassNotFoundException e11) {
            e = e11;
            j2.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (IllegalAccessException e12) {
            e = e12;
            j2.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InstantiationException e13) {
            e = e13;
            j2.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NoSuchMethodException e14) {
            e = e14;
            j2.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (NullPointerException e15) {
            e = e15;
            j2.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        } catch (InvocationTargetException e16) {
            e = e16;
            j2.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        }
    }

    private static void m(@androidx.annotation.q0 Integer num) {
        synchronized (f4171q) {
            try {
                if (num == null) {
                    return;
                }
                androidx.core.util.t.g(num.intValue(), 3, 6, "minLogLevel");
                SparseArray<Integer> sparseArray = f4172r;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + sparseArray.get(num.intValue()).intValue() : 1));
                u();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(@androidx.annotation.o0 final Executor executor, final long j10, final int i10, @androidx.annotation.o0 final Context context, @androidx.annotation.o0 final d.a<Void> aVar) {
        executor.execute(new Runnable() { // from class: androidx.camera.core.b0
            @Override // java.lang.Runnable
            public final void run() {
                e0.a(this.f4128a, context, executor, i10, aVar, j10);
            }
        });
    }

    private com.google.common.util.concurrent.t1<Void> o(@androidx.annotation.o0 final Context context) {
        com.google.common.util.concurrent.t1<Void> t1VarA;
        synchronized (this.f4174b) {
            androidx.core.util.t.o(this.f4184l == a.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.f4184l = a.INITIALIZING;
            t1VarA = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.c0
                @Override // androidx.concurrent.futures.d.c
                public final Object a(d.a aVar) {
                    e0.c(this.f4138a, context, aVar);
                    return "CameraX initInternal";
                }
            });
        }
        return t1VarA;
    }

    private void q() {
        synchronized (this.f4174b) {
            this.f4184l = a.INITIALIZED;
        }
    }

    @androidx.annotation.o0
    private com.google.common.util.concurrent.t1<Void> s() {
        synchronized (this.f4174b) {
            try {
                this.f4177e.removeCallbacksAndMessages("retry_token");
                int iOrdinal = this.f4184l.ordinal();
                if (iOrdinal == 0) {
                    this.f4184l = a.SHUTDOWN;
                    return androidx.camera.core.impl.utils.futures.n.p(null);
                }
                if (iOrdinal == 1) {
                    throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                }
                if (iOrdinal == 2 || iOrdinal == 3) {
                    this.f4184l = a.SHUTDOWN;
                    f(this.f4186n);
                    this.f4185m = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.d0
                        @Override // androidx.concurrent.futures.d.c
                        public final Object a(d.a aVar) {
                            e0.d(this.f4152a, aVar);
                            return "CameraX shutdownInternal";
                        }
                    });
                }
                return this.f4185m;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void t(@androidx.annotation.q0 z2.c cVar) {
        if (androidx.tracing.b.i()) {
            androidx.tracing.b.k("CX:CameraProvider-RetryStatus", cVar != null ? cVar.getStatus() : -1);
        }
    }

    @androidx.annotation.b0("MIN_LOG_LEVEL_LOCK")
    private static void u() {
        SparseArray<Integer> sparseArray = f4172r;
        if (sparseArray.size() == 0) {
            j2.n();
            return;
        }
        if (sparseArray.get(3) != null) {
            j2.o(3);
            return;
        }
        if (sparseArray.get(4) != null) {
            j2.o(4);
        } else if (sparseArray.get(5) != null) {
            j2.o(5);
        } else if (sparseArray.get(6) != null) {
            j2.o(6);
        }
    }

    private static void v(@androidx.annotation.o0 Context context, @androidx.annotation.q0 androidx.camera.core.impl.r2 r2Var, @androidx.annotation.o0 i.a<Context, androidx.camera.core.impl.r2> aVar) {
        if (r2Var != null) {
            j2.a("CameraX", "QuirkSettings from CameraXConfig: " + r2Var);
        } else {
            r2Var = aVar.apply(context);
            j2.a("CameraX", "QuirkSettings from app metadata: " + r2Var);
        }
        if (r2Var == null) {
            r2Var = androidx.camera.core.impl.s2.f4652b;
            j2.a("CameraX", "QuirkSettings by default: " + r2Var);
        }
        androidx.camera.core.impl.s2.b().e(r2Var);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.impl.b0 g() {
        androidx.camera.core.impl.b0 b0Var = this.f4180h;
        if (b0Var != null) {
            return b0Var;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.impl.c0 h() {
        androidx.camera.core.impl.c0 c0Var = this.f4179g;
        if (c0Var != null) {
            return c0Var;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.impl.o0 i() {
        return this.f4173a;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.camera.core.impl.t3 k() {
        androidx.camera.core.impl.t3 t3Var = this.f4181i;
        if (t3Var != null) {
            return t3Var;
        }
        throw new IllegalStateException("CameraX not initialized yet.");
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> l() {
        return this.f4183k;
    }

    boolean p() {
        boolean z10;
        synchronized (this.f4174b) {
            z10 = this.f4184l == a.INITIALIZED;
        }
        return z10;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> r() {
        return s();
    }

    @androidx.annotation.m1
    e0(@androidx.annotation.o0 Context context, @androidx.annotation.q0 f0.b bVar, @androidx.annotation.o0 i.a<Context, androidx.camera.core.impl.r2> aVar) {
        this.f4173a = new androidx.camera.core.impl.o0();
        this.f4174b = new Object();
        this.f4184l = a.UNINITIALIZED;
        this.f4185m = androidx.camera.core.impl.utils.futures.n.p(null);
        if (bVar != null) {
            this.f4175c = bVar.getCameraXConfig();
        } else {
            f0.b bVarJ = j(context);
            if (bVarJ != null) {
                this.f4175c = bVarJ.getCameraXConfig();
            } else {
                throw new IllegalStateException("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            }
        }
        v(context, this.f4175c.w0(), aVar);
        Executor executorQ0 = this.f4175c.q0(null);
        Handler handlerX0 = this.f4175c.x0(null);
        this.f4176d = executorQ0 == null ? new t() : executorQ0;
        if (handlerX0 == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f4178f = handlerThread;
            handlerThread.start();
            this.f4177e = androidx.core.os.k.a(handlerThread.getLooper());
        } else {
            this.f4178f = null;
            this.f4177e = handlerX0;
        }
        Integer num = (Integer) this.f4175c.f(f0.S, null);
        this.f4186n = num;
        m(num);
        this.f4182j = new z2.b(this.f4175c.t0()).a();
        this.f4183k = o(context);
    }
}
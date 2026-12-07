package androidx.camera.camera2.internal;

import android.annotation.SuppressLint;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.MultiResolutionStreamInfo;
import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.CaptureNoResponseQuirk;
import androidx.camera.camera2.internal.f1;
import androidx.camera.camera2.internal.n5;
import androidx.camera.camera2.internal.x2;
import androidx.camera.camera2.internal.y5;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.utils.SurfaceUtil;
import androidx.camera.core.impl.z2;
import androidx.concurrent.futures.d;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CaptureSession.java */
/* JADX INFO: loaded from: classes.dex */
final class p3 implements q3 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f3750s = "CaptureSession";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f3751t = 5000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f3752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("mSessionLock")
    private final List<androidx.camera.core.impl.u0> f3753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("mSessionLock")
    private final d f3754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mSessionLock")
    n5.a f3755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mSessionLock")
    n5 f3756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mSessionLock")
    androidx.camera.core.impl.z2 f3757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("mSessionLock")
    private final Map<DeferrableSurface, Surface> f3758g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.b0("mSessionLock")
    List<DeferrableSurface> f3759h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.b0("mSessionLock")
    c f3760i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.b0("mSessionLock")
    com.google.common.util.concurrent.t1<Void> f3761j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.b0("mSessionLock")
    d.a<Void> f3762k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.b0("mSessionLock")
    @androidx.annotation.o0
    private Map<DeferrableSurface, Long> f3763l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.v f3764m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.z f3765n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.s f3766o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.params.g f3767p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.workaround.y f3768q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f3769r;

    /* JADX INFO: compiled from: CaptureSession.java */
    class a implements androidx.camera.core.impl.utils.futures.c<Void> {
        a() {
        }

        public void a(@androidx.annotation.q0 Void r12) {
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            synchronized (p3.this.f3752a) {
                try {
                    p3.this.f3755d.stop();
                    int iOrdinal = p3.this.f3760i.ordinal();
                    if ((iOrdinal == 3 || iOrdinal == 5 || iOrdinal == 6) && !(th instanceof CancellationException)) {
                        androidx.camera.core.j2.r("CaptureSession", "Opening session with fail " + p3.this.f3760i, th);
                        p3.this.s();
                    }
                } finally {
                }
            }
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public /* bridge */ /* synthetic */ void onSuccess(@androidx.annotation.q0 Void r12) {
        }
    }

    /* JADX INFO: compiled from: CaptureSession.java */
    class b extends CameraCaptureSession.CaptureCallback {
        b() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(@androidx.annotation.o0 CameraCaptureSession cameraCaptureSession, @androidx.annotation.o0 CaptureRequest captureRequest, @androidx.annotation.o0 TotalCaptureResult totalCaptureResult) {
            synchronized (p3.this.f3752a) {
                try {
                    androidx.camera.core.impl.z2 z2Var = p3.this.f3757f;
                    if (z2Var == null) {
                        return;
                    }
                    androidx.camera.core.impl.u0 u0VarL = z2Var.l();
                    androidx.camera.core.j2.a("CaptureSession", "Submit FLASH_MODE_OFF request");
                    p3 p3Var = p3.this;
                    p3Var.f(Collections.singletonList(p3Var.f3765n.a(u0VarL)));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: CaptureSession.java */
    enum c {
        UNINITIALIZED,
        INITIALIZED,
        GET_SURFACE,
        OPENING,
        OPENED,
        CLOSED,
        RELEASING,
        RELEASED
    }

    /* JADX INFO: compiled from: CaptureSession.java */
    final class d extends n5.c {
        d() {
        }

        @Override // androidx.camera.camera2.internal.n5.c
        public void A(@androidx.annotation.o0 n5 n5Var) {
            synchronized (p3.this.f3752a) {
                try {
                    if (p3.this.f3760i.ordinal() == 0) {
                        throw new IllegalStateException("onReady() should not be possible in state: " + p3.this.f3760i);
                    }
                    androidx.camera.core.j2.a("CaptureSession", "CameraCaptureSession.onReady() " + p3.this.f3760i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.camera.camera2.internal.n5.c
        public void B(@androidx.annotation.o0 n5 n5Var) {
            synchronized (p3.this.f3752a) {
                try {
                    if (p3.this.f3760i == c.UNINITIALIZED) {
                        throw new IllegalStateException("onSessionFinished() should not be possible in state: " + p3.this.f3760i);
                    }
                    androidx.camera.core.j2.a("CaptureSession", "onSessionFinished()");
                    p3.this.s();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.camera.camera2.internal.n5.c
        public void y(@androidx.annotation.o0 n5 n5Var) {
            synchronized (p3.this.f3752a) {
                try {
                    switch (p3.this.f3760i) {
                        case UNINITIALIZED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                            throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + p3.this.f3760i);
                        case OPENING:
                        case CLOSED:
                        case RELEASING:
                            p3.this.s();
                            break;
                        case RELEASED:
                            androidx.camera.core.j2.a("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                            break;
                    }
                    androidx.camera.core.j2.c("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + p3.this.f3760i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.camera.camera2.internal.n5.c
        public void z(@androidx.annotation.o0 n5 n5Var) {
            synchronized (p3.this.f3752a) {
                try {
                    switch (p3.this.f3760i) {
                        case UNINITIALIZED:
                        case INITIALIZED:
                        case GET_SURFACE:
                        case OPENED:
                        case RELEASED:
                            throw new IllegalStateException("onConfigured() should not be possible in state: " + p3.this.f3760i);
                        case OPENING:
                            p3 p3Var = p3.this;
                            p3Var.f3760i = c.OPENED;
                            p3Var.f3756e = n5Var;
                            androidx.camera.core.j2.a("CaptureSession", "Attempting to send capture request onConfigured");
                            p3 p3Var2 = p3.this;
                            p3Var2.z(p3Var2.f3757f);
                            p3.this.y();
                            break;
                        case CLOSED:
                            p3.this.f3756e = n5Var;
                            break;
                        case RELEASING:
                            n5Var.close();
                            break;
                    }
                    androidx.camera.core.j2.a("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + p3.this.f3760i);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    p3(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.params.g gVar) {
        this(gVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.o0
    @androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
    public com.google.common.util.concurrent.t1<Void> A(@androidx.annotation.o0 List<Surface> list, @androidx.annotation.o0 androidx.camera.core.impl.z2 z2Var, @androidx.annotation.o0 CameraDevice cameraDevice) {
        synchronized (this.f3752a) {
            try {
                int iOrdinal = this.f3760i.ordinal();
                if (iOrdinal != 0 && iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        this.f3758g.clear();
                        for (int i10 = 0; i10 < list.size(); i10++) {
                            this.f3758g.put(this.f3759h.get(i10), list.get(i10));
                        }
                        this.f3760i = c.OPENING;
                        androidx.camera.core.j2.a("CaptureSession", "Opening capture session.");
                        n5.c cVarD = y5.D(this.f3754c, new y5.a(z2Var.m()));
                        androidx.camera.camera2.impl.a aVar = new androidx.camera.camera2.impl.a(z2Var.g());
                        u0.a aVarK = u0.a.k(z2Var.l());
                        Map map = new HashMap();
                        if (this.f3769r && Build.VERSION.SDK_INT >= 35) {
                            map = r(w(z2Var.i()), this.f3758g);
                        }
                        ArrayList arrayList = new ArrayList();
                        String strW0 = aVar.w0(null);
                        for (z2.f fVar : z2Var.i()) {
                            androidx.camera.camera2.internal.compat.params.k kVarT = (!this.f3769r || Build.VERSION.SDK_INT < 35) ? null : (androidx.camera.camera2.internal.compat.params.k) map.get(fVar);
                            if (kVarT == null) {
                                kVarT = t(fVar, this.f3758g, strW0);
                                if (this.f3763l.containsKey(fVar.f())) {
                                    kVarT.o(this.f3763l.get(fVar.f()).longValue());
                                }
                            }
                            arrayList.add(kVarT);
                        }
                        androidx.camera.camera2.internal.compat.params.q qVarU = this.f3755d.u(z2Var.n(), v(arrayList), cVarD);
                        if (z2Var.q() == 5 && z2Var.h() != null) {
                            qVarU.g(androidx.camera.camera2.internal.compat.params.j.f(z2Var.h()));
                        }
                        try {
                            CaptureRequest captureRequestF = p2.f(aVarK.h(), cameraDevice, this.f3768q);
                            if (captureRequestF != null) {
                                qVarU.h(captureRequestF);
                            }
                            return this.f3755d.m(cameraDevice, qVarU, this.f3759h);
                        } catch (CameraAccessException e10) {
                            return androidx.camera.core.impl.utils.futures.n.n(e10);
                        }
                    }
                    if (iOrdinal != 4) {
                        return androidx.camera.core.impl.utils.futures.n.n(new CancellationException("openCaptureSession() not execute in state: " + this.f3760i));
                    }
                }
                return androidx.camera.core.impl.utils.futures.n.n(new IllegalStateException("openCaptureSession() should not be possible in state: " + this.f3760i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void a(p3 p3Var) {
        synchronized (p3Var.f3752a) {
            if (p3Var.f3753b.isEmpty()) {
                return;
            }
            try {
                p3Var.x(p3Var.f3753b);
            } finally {
                p3Var.f3753b.clear();
            }
        }
    }

    public static /* synthetic */ Object k(p3 p3Var, d.a aVar) {
        String str;
        synchronized (p3Var.f3752a) {
            androidx.core.util.t.o(p3Var.f3762k == null, "Release completer expected to be null");
            p3Var.f3762k = aVar;
            str = "Release[session=" + p3Var + "]";
        }
        return str;
    }

    public static /* synthetic */ void m(p3 p3Var, CameraCaptureSession cameraCaptureSession, int i10, boolean z10) {
        synchronized (p3Var.f3752a) {
            try {
                if (p3Var.f3760i == c.OPENED) {
                    p3Var.z(p3Var.f3757f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.b0("mSessionLock")
    private CameraCaptureSession.CaptureCallback p(List<androidx.camera.core.impl.r> list, CameraCaptureSession.CaptureCallback... captureCallbackArr) {
        ArrayList arrayList = new ArrayList(list.size() + captureCallbackArr.length);
        Iterator<androidx.camera.core.impl.r> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(h3.a(it.next()));
        }
        Collections.addAll(arrayList, captureCallbackArr);
        return new f1.a(arrayList);
    }

    @androidx.annotation.q0
    @SuppressLint({"BanUncheckedReflection"})
    @androidx.annotation.x0(35)
    private static List<OutputConfiguration> q(@androidx.annotation.o0 List<MultiResolutionStreamInfo> list, int i10) {
        try {
            return (List) OutputConfiguration.class.getMethod("createInstancesForMultiResolutionOutput", Collection.class, Integer.TYPE).invoke(null, list, Integer.valueOf(i10));
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            androidx.camera.core.j2.c("CaptureSession", "Failed to create instances for multi-resolution output, " + e10.getMessage());
            return null;
        }
    }

    @androidx.annotation.o0
    @androidx.annotation.x0(35)
    private static Map<z2.f, androidx.camera.camera2.internal.compat.params.k> r(@androidx.annotation.o0 Map<Integer, List<z2.f>> map, @androidx.annotation.o0 Map<DeferrableSurface, Surface> map2) {
        HashMap map3 = new HashMap();
        for (Integer num : map.keySet()) {
            num.getClass();
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (z2.f fVar : map.get(num)) {
                SurfaceUtil.a aVarA = SurfaceUtil.a(map2.get(fVar.f()));
                if (i10 == 0) {
                    i10 = aVarA.f4701a;
                }
                j3.a();
                int i11 = aVarA.f4702b;
                int i12 = aVarA.f4703c;
                String strD = fVar.d();
                Objects.requireNonNull(strD);
                arrayList.add(i3.a(i11, i12, strD));
            }
            if (i10 == 0 || arrayList.isEmpty()) {
                StringBuilder sbA = o3.a("Skips to create instances for multi-resolution output. imageFormat: ", i10, ", streamInfos size: ");
                sbA.append(arrayList.size());
                androidx.camera.core.j2.c("CaptureSession", sbA.toString());
            } else {
                List<OutputConfiguration> listQ = q(arrayList, i10);
                if (listQ != null) {
                    for (z2.f fVar2 : map.get(num)) {
                        OutputConfiguration outputConfigurationRemove = listQ.remove(0);
                        outputConfigurationRemove.addSurface(map2.get(fVar2.f()));
                        map3.put(fVar2, new androidx.camera.camera2.internal.compat.params.k(outputConfigurationRemove));
                    }
                }
            }
        }
        return map3;
    }

    @androidx.annotation.o0
    private androidx.camera.camera2.internal.compat.params.k t(@androidx.annotation.o0 z2.f fVar, @androidx.annotation.o0 Map<DeferrableSurface, Surface> map, @androidx.annotation.q0 String str) {
        long jLongValue;
        DynamicRangeProfiles dynamicRangeProfilesE;
        Surface surface = map.get(fVar.f());
        androidx.core.util.t.m(surface, "Surface in OutputConfig not found in configuredSurfaceMap.");
        androidx.camera.camera2.internal.compat.params.k kVar = new androidx.camera.camera2.internal.compat.params.k(fVar.g(), surface);
        if (str != null) {
            kVar.n(str);
        } else {
            kVar.n(fVar.d());
        }
        if (fVar.c() == 0) {
            kVar.m(1);
        } else if (fVar.c() == 1) {
            kVar.m(2);
        }
        if (!fVar.e().isEmpty()) {
            kVar.b();
            Iterator<DeferrableSurface> it = fVar.e().iterator();
            while (it.hasNext()) {
                Surface surface2 = map.get(it.next());
                androidx.core.util.t.m(surface2, "Surface in OutputConfig not found in configuredSurfaceMap.");
                kVar.a(surface2);
            }
        }
        if (Build.VERSION.SDK_INT < 33 || (dynamicRangeProfilesE = this.f3767p.e()) == null) {
            jLongValue = 1;
        } else {
            androidx.camera.core.m0 m0VarB = fVar.b();
            Long lA = androidx.camera.camera2.internal.compat.params.d.a(m0VarB, dynamicRangeProfilesE);
            if (lA == null) {
                androidx.camera.core.j2.c("CaptureSession", "Requested dynamic range is not supported. Defaulting to STANDARD dynamic range profile.\nRequested dynamic range:\n  " + m0VarB);
                jLongValue = 1;
            } else {
                jLongValue = lA.longValue();
            }
        }
        kVar.l(jLongValue);
        return kVar;
    }

    @androidx.annotation.o0
    private List<androidx.camera.camera2.internal.compat.params.k> v(@androidx.annotation.o0 List<androidx.camera.camera2.internal.compat.params.k> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (androidx.camera.camera2.internal.compat.params.k kVar : list) {
            if (!arrayList.contains(kVar.h())) {
                arrayList.add(kVar.h());
                arrayList2.add(kVar);
            }
        }
        return arrayList2;
    }

    @androidx.annotation.o0
    private static Map<Integer, List<z2.f>> w(@androidx.annotation.o0 Collection<z2.f> collection) {
        HashMap map = new HashMap();
        for (z2.f fVar : collection) {
            if (fVar.g() > 0 && fVar.e().isEmpty()) {
                List arrayList = (List) map.get(Integer.valueOf(fVar.g()));
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(Integer.valueOf(fVar.g()), arrayList);
                }
                arrayList.add(fVar);
            }
        }
        HashMap map2 = new HashMap();
        for (Integer num : map.keySet()) {
            num.getClass();
            if (((List) map.get(num)).size() >= 2) {
                map2.put(num, (List) map.get(num));
            }
        }
        return map2;
    }

    void B() {
        synchronized (this.f3752a) {
            if (this.f3760i != c.OPENED) {
                androidx.camera.core.j2.c("CaptureSession", "Unable to stop repeating. Incorrect state:" + this.f3760i);
            } else {
                try {
                    this.f3756e.d();
                } catch (CameraAccessException e10) {
                    androidx.camera.core.j2.d("CaptureSession", "Unable to stop repeating.", e10);
                }
            }
        }
    }

    @Override // androidx.camera.camera2.internal.q3
    @androidx.annotation.q0
    public androidx.camera.core.impl.z2 b() {
        androidx.camera.core.impl.z2 z2Var;
        synchronized (this.f3752a) {
            z2Var = this.f3757f;
        }
        return z2Var;
    }

    @Override // androidx.camera.camera2.internal.q3
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> c(@androidx.annotation.o0 final androidx.camera.core.impl.z2 z2Var, @androidx.annotation.o0 final CameraDevice cameraDevice, @androidx.annotation.o0 n5.a aVar) {
        synchronized (this.f3752a) {
            try {
                if (this.f3760i.ordinal() != 1) {
                    androidx.camera.core.j2.c("CaptureSession", "Open not allowed in state: " + this.f3760i);
                    return androidx.camera.core.impl.utils.futures.n.n(new IllegalStateException("open() should not allow the state: " + this.f3760i));
                }
                this.f3760i = c.GET_SURFACE;
                ArrayList arrayList = new ArrayList(z2Var.p());
                this.f3759h = arrayList;
                this.f3755d = aVar;
                androidx.camera.core.impl.utils.futures.d dVarB = androidx.camera.core.impl.utils.futures.d.b(aVar.v(arrayList, 5000L));
                androidx.camera.core.impl.utils.futures.a aVar2 = new androidx.camera.core.impl.utils.futures.a() { // from class: androidx.camera.camera2.internal.m3
                    @Override // androidx.camera.core.impl.utils.futures.a
                    public final com.google.common.util.concurrent.t1 apply(Object obj) {
                        return this.f3670a.A((List) obj, z2Var, cameraDevice);
                    }
                };
                Executor executorB = this.f3755d.b();
                dVarB.getClass();
                androidx.camera.core.impl.utils.futures.d dVar = (androidx.camera.core.impl.utils.futures.d) androidx.camera.core.impl.utils.futures.n.y(dVarB, aVar2, executorB);
                androidx.camera.core.impl.utils.futures.n.j(dVar, new a(), this.f3755d.b());
                return androidx.camera.core.impl.utils.futures.n.s(dVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.camera2.internal.q3
    public void close() {
        synchronized (this.f3752a) {
            try {
                int iOrdinal = this.f3760i.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalStateException("close() should not be possible in state: " + this.f3760i);
                }
                if (iOrdinal == 1) {
                    this.f3760i = c.RELEASED;
                } else if (iOrdinal == 2) {
                    androidx.core.util.t.m(this.f3755d, "The Opener shouldn't null in state:" + this.f3760i);
                    this.f3755d.stop();
                    this.f3760i = c.RELEASED;
                } else if (iOrdinal == 3 || iOrdinal == 4) {
                    androidx.core.util.t.m(this.f3755d, "The Opener shouldn't null in state:" + this.f3760i);
                    this.f3755d.stop();
                    this.f3760i = c.CLOSED;
                    this.f3766o.h();
                    this.f3757f = null;
                }
            } finally {
            }
        }
    }

    @Override // androidx.camera.camera2.internal.q3
    @androidx.annotation.o0
    public com.google.common.util.concurrent.t1<Void> d(boolean z10) {
        synchronized (this.f3752a) {
            switch (this.f3760i) {
                case UNINITIALIZED:
                    throw new IllegalStateException("release() should not be possible in state: " + this.f3760i);
                case GET_SURFACE:
                    androidx.core.util.t.m(this.f3755d, "The Opener shouldn't null in state:" + this.f3760i);
                    this.f3755d.stop();
                case INITIALIZED:
                    this.f3760i = c.RELEASED;
                    return androidx.camera.core.impl.utils.futures.n.p(null);
                case OPENED:
                case CLOSED:
                    n5 n5Var = this.f3756e;
                    if (n5Var != null) {
                        if (z10) {
                            try {
                                n5Var.e();
                            } catch (CameraAccessException e10) {
                                androidx.camera.core.j2.d("CaptureSession", "Unable to abort captures.", e10);
                            }
                        }
                        this.f3756e.close();
                        break;
                    }
                case OPENING:
                    this.f3760i = c.RELEASING;
                    this.f3766o.h();
                    androidx.core.util.t.m(this.f3755d, "The Opener shouldn't null in state:" + this.f3760i);
                    if (this.f3755d.stop()) {
                        s();
                        return androidx.camera.core.impl.utils.futures.n.p(null);
                    }
                case RELEASING:
                    if (this.f3761j == null) {
                        this.f3761j = androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.camera2.internal.l3
                            @Override // androidx.concurrent.futures.d.c
                            public final Object a(d.a aVar) {
                                return p3.k(this.f3659a, aVar);
                            }
                        });
                    }
                    return this.f3761j;
                default:
                    return androidx.camera.core.impl.utils.futures.n.p(null);
            }
        }
    }

    @Override // androidx.camera.camera2.internal.q3
    public void e(@androidx.annotation.q0 androidx.camera.core.impl.z2 z2Var) {
        synchronized (this.f3752a) {
            try {
                switch (this.f3760i) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("setSessionConfig() should not be possible in state: " + this.f3760i);
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f3757f = z2Var;
                        break;
                    case OPENED:
                        this.f3757f = z2Var;
                        if (z2Var == null) {
                            return;
                        }
                        if (!this.f3758g.keySet().containsAll(z2Var.p())) {
                            androidx.camera.core.j2.c("CaptureSession", "Does not have the proper configured lists");
                            return;
                        } else {
                            androidx.camera.core.j2.a("CaptureSession", "Attempting to submit CaptureRequest after setting");
                            z(this.f3757f);
                        }
                        break;
                    case CLOSED:
                    case RELEASING:
                    case RELEASED:
                        throw new IllegalStateException("Session configuration cannot be set on a closed/released session.");
                }
            } finally {
            }
        }
    }

    @Override // androidx.camera.camera2.internal.q3
    public void f(@androidx.annotation.o0 List<androidx.camera.core.impl.u0> list) {
        synchronized (this.f3752a) {
            try {
                switch (this.f3760i) {
                    case UNINITIALIZED:
                        throw new IllegalStateException("issueCaptureRequests() should not be possible in state: " + this.f3760i);
                    case INITIALIZED:
                    case GET_SURFACE:
                    case OPENING:
                        this.f3753b.addAll(list);
                        break;
                    case OPENED:
                        this.f3753b.addAll(list);
                        y();
                        break;
                    case CLOSED:
                    case RELEASING:
                    case RELEASED:
                        throw new IllegalStateException("Cannot issue capture request on a closed/released session.");
                }
            } finally {
            }
        }
    }

    @Override // androidx.camera.camera2.internal.q3
    public boolean g() {
        boolean z10;
        synchronized (this.f3752a) {
            try {
                c cVar = this.f3760i;
                z10 = cVar == c.OPENED || cVar == c.OPENING;
            } finally {
            }
        }
        return z10;
    }

    @Override // androidx.camera.camera2.internal.q3
    public void h() {
        ArrayList arrayList;
        synchronized (this.f3752a) {
            try {
                if (this.f3753b.isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(this.f3753b);
                    this.f3753b.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                androidx.camera.core.impl.u0 u0Var = (androidx.camera.core.impl.u0) obj;
                Iterator<androidx.camera.core.impl.r> it = u0Var.c().iterator();
                while (it.hasNext()) {
                    it.next().a(u0Var.f());
                }
            }
        }
    }

    @Override // androidx.camera.camera2.internal.q3
    @androidx.annotation.o0
    public List<androidx.camera.core.impl.u0> i() {
        List<androidx.camera.core.impl.u0> listUnmodifiableList;
        synchronized (this.f3752a) {
            listUnmodifiableList = Collections.unmodifiableList(this.f3753b);
        }
        return listUnmodifiableList;
    }

    @Override // androidx.camera.camera2.internal.q3
    public void j(@androidx.annotation.o0 Map<DeferrableSurface, Long> map) {
        synchronized (this.f3752a) {
            this.f3763l = map;
        }
    }

    void n() {
        synchronized (this.f3752a) {
            if (this.f3760i != c.OPENED) {
                androidx.camera.core.j2.c("CaptureSession", "Unable to abort captures. Incorrect state:" + this.f3760i);
            } else {
                try {
                    this.f3756e.e();
                } catch (CameraAccessException e10) {
                    androidx.camera.core.j2.d("CaptureSession", "Unable to abort captures.", e10);
                }
            }
        }
    }

    @androidx.annotation.b0("mSessionLock")
    void s() {
        c cVar = this.f3760i;
        c cVar2 = c.RELEASED;
        if (cVar == cVar2) {
            androidx.camera.core.j2.a("CaptureSession", "Skipping finishClose due to being state RELEASED.");
            return;
        }
        this.f3760i = cVar2;
        this.f3756e = null;
        d.a<Void> aVar = this.f3762k;
        if (aVar != null) {
            aVar.c(null);
            this.f3762k = null;
        }
    }

    c u() {
        c cVar;
        synchronized (this.f3752a) {
            cVar = this.f3760i;
        }
        return cVar;
    }

    int x(List<androidx.camera.core.impl.u0> list) {
        x2 x2Var;
        ArrayList arrayList;
        boolean z10;
        synchronized (this.f3752a) {
            try {
                if (this.f3760i != c.OPENED) {
                    androidx.camera.core.j2.a("CaptureSession", "Skipping issueBurstCaptureRequest due to session closed");
                    return -1;
                }
                if (list.isEmpty()) {
                    return -1;
                }
                try {
                    x2Var = new x2();
                    arrayList = new ArrayList();
                    androidx.camera.core.j2.a("CaptureSession", "Issuing capture request.");
                    z10 = false;
                    for (androidx.camera.core.impl.u0 u0Var : list) {
                        if (u0Var.i().isEmpty()) {
                            androidx.camera.core.j2.a("CaptureSession", "Skipping issuing empty capture request.");
                        } else {
                            Iterator<DeferrableSurface> it = u0Var.i().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    DeferrableSurface next = it.next();
                                    if (!this.f3758g.containsKey(next)) {
                                        androidx.camera.core.j2.a("CaptureSession", "Skipping capture request with invalid surface: " + next);
                                        break;
                                    }
                                } else {
                                    if (u0Var.k() == 2) {
                                        z10 = true;
                                    }
                                    u0.a aVarK = u0.a.k(u0Var);
                                    if (u0Var.k() == 5 && u0Var.d() != null) {
                                        aVarK.t(u0Var.d());
                                    }
                                    androidx.camera.core.impl.z2 z2Var = this.f3757f;
                                    if (z2Var != null) {
                                        aVarK.e(z2Var.l().g());
                                    }
                                    aVarK.e(u0Var.g());
                                    CaptureRequest captureRequestE = p2.e(aVarK.h(), this.f3756e.l(), this.f3758g, false, this.f3768q);
                                    if (captureRequestE == null) {
                                        androidx.camera.core.j2.a("CaptureSession", "Skipping issuing request without surface.");
                                        return -1;
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator<androidx.camera.core.impl.r> it2 = u0Var.c().iterator();
                                    while (it2.hasNext()) {
                                        h3.b(it2.next(), arrayList2);
                                    }
                                    x2Var.a(captureRequestE, arrayList2);
                                    arrayList.add(captureRequestE);
                                }
                            }
                        }
                    }
                } catch (CameraAccessException e10) {
                    androidx.camera.core.j2.c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                    Thread.dumpStack();
                }
                if (arrayList.isEmpty()) {
                    androidx.camera.core.j2.a("CaptureSession", "Skipping issuing burst request due to no valid request elements");
                    return -1;
                }
                if (this.f3764m.a(arrayList, z10)) {
                    this.f3756e.d();
                    x2Var.f4018b = new x2.a() { // from class: androidx.camera.camera2.internal.k3
                        @Override // androidx.camera.camera2.internal.x2.a
                        public final void a(CameraCaptureSession cameraCaptureSession, int i10, boolean z11) {
                            p3.m(this.f3596a, cameraCaptureSession, i10, z11);
                        }
                    };
                }
                if (this.f3765n.b(arrayList, z10)) {
                    x2Var.a((CaptureRequest) arrayList.get(arrayList.size() - 1), Collections.singletonList(new b()));
                }
                return this.f3756e.o(arrayList, x2Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.b0("mSessionLock")
    void y() {
        this.f3766o.e().addListener(new Runnable() { // from class: androidx.camera.camera2.internal.n3
            @Override // java.lang.Runnable
            public final void run() {
                p3.a(this.f3711a);
            }
        }, androidx.camera.core.impl.utils.executor.c.b());
    }

    int z(@androidx.annotation.q0 androidx.camera.core.impl.z2 z2Var) {
        synchronized (this.f3752a) {
            try {
            } catch (Throwable th) {
                throw th;
            }
            if (z2Var == null) {
                androidx.camera.core.j2.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no configuration case.");
                return -1;
            }
            if (this.f3760i != c.OPENED) {
                androidx.camera.core.j2.a("CaptureSession", "Skipping issueRepeatingCaptureRequests due to session closed");
                return -1;
            }
            androidx.camera.core.impl.u0 u0VarL = z2Var.l();
            if (u0VarL.i().isEmpty()) {
                androidx.camera.core.j2.a("CaptureSession", "Skipping issueRepeatingCaptureRequests for no surface.");
                try {
                    this.f3756e.d();
                } catch (CameraAccessException e10) {
                    androidx.camera.core.j2.c("CaptureSession", "Unable to access camera: " + e10.getMessage());
                    Thread.dumpStack();
                }
                return -1;
            }
            try {
                androidx.camera.core.j2.a("CaptureSession", "Issuing request for session.");
                CaptureRequest captureRequestE = p2.e(u0VarL, this.f3756e.l(), this.f3758g, true, this.f3768q);
                if (captureRequestE == null) {
                    androidx.camera.core.j2.a("CaptureSession", "Skipping issuing empty request for session.");
                    return -1;
                }
                return this.f3756e.t(captureRequestE, this.f3766o.d(p(u0VarL.c(), new CameraCaptureSession.CaptureCallback[0])));
            } catch (CameraAccessException e11) {
                androidx.camera.core.j2.c("CaptureSession", "Unable to access camera: " + e11.getMessage());
                Thread.dumpStack();
                return -1;
            }
            throw th;
        }
    }

    p3(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.params.g gVar, boolean z10) {
        this(gVar, new androidx.camera.core.impl.t2(Collections.EMPTY_LIST), z10);
    }

    p3(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.params.g gVar, @androidx.annotation.o0 androidx.camera.core.impl.t2 t2Var) {
        this(gVar, t2Var, false);
    }

    p3(@androidx.annotation.o0 androidx.camera.camera2.internal.compat.params.g gVar, @androidx.annotation.o0 androidx.camera.core.impl.t2 t2Var, boolean z10) {
        this.f3752a = new Object();
        this.f3753b = new ArrayList();
        this.f3758g = new HashMap();
        this.f3759h = Collections.EMPTY_LIST;
        this.f3760i = c.UNINITIALIZED;
        this.f3763l = new HashMap();
        this.f3764m = new androidx.camera.camera2.internal.compat.workaround.v();
        this.f3765n = new androidx.camera.camera2.internal.compat.workaround.z();
        this.f3760i = c.INITIALIZED;
        this.f3767p = gVar;
        this.f3754c = new d();
        this.f3766o = new androidx.camera.camera2.internal.compat.workaround.s(t2Var.b(CaptureNoResponseQuirk.class));
        this.f3768q = new androidx.camera.camera2.internal.compat.workaround.y(t2Var);
        this.f3769r = z10;
    }
}
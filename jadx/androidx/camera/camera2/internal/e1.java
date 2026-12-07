package androidx.camera.camera2.internal;

import android.annotation.SuppressLint;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.camera2.internal.compat.quirk.ZslDisablerQuirk;
import androidx.camera.core.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Camera2CameraInfoImpl.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.s0(markerClass = {androidx.camera.camera2.interop.n.class})
public final class e1 implements androidx.camera.core.impl.h0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f3485s = "Camera2CameraInfo";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f3486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.w f3487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final androidx.camera.camera2.interop.j f3488h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private y f3490j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.o0
    private final a<androidx.camera.core.y> f3493m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.core.impl.t2 f3495o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.core.impl.j1 f3496p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.o0
    private final androidx.camera.camera2.internal.compat.k0 f3497q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.q0
    private Set<androidx.camera.core.v> f3498r;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f3489i = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private a<Integer> f3491k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private a<androidx.camera.core.w3> f3492l = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.annotation.b0("mLock")
    private List<Pair<androidx.camera.core.impl.r, Executor>> f3494n = null;

    /* JADX INFO: compiled from: Camera2CameraInfoImpl.java */
    static class a<T> extends androidx.lifecycle.z0<T> {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private androidx.lifecycle.v0<T> f3499n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final T f3500o;

        a(T t10) {
            this.f3500o = t10;
        }

        @Override // androidx.lifecycle.v0
        public T f() {
            androidx.lifecycle.v0<T> v0Var = this.f3499n;
            return v0Var == null ? this.f3500o : v0Var.f();
        }

        @Override // androidx.lifecycle.z0
        public <S> void s(@androidx.annotation.o0 androidx.lifecycle.v0<S> v0Var, @androidx.annotation.o0 androidx.lifecycle.c1<? super S> c1Var) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        void u(@androidx.annotation.o0 androidx.lifecycle.v0<T> v0Var) {
            androidx.lifecycle.v0<T> v0Var2 = this.f3499n;
            if (v0Var2 != null) {
                super.t(v0Var2);
            }
            this.f3499n = v0Var;
            super.s(v0Var, new androidx.lifecycle.c1() { // from class: androidx.camera.camera2.internal.d1
                @Override // androidx.lifecycle.c1
                public final void onChanged(Object obj) {
                    this.f3459a.r(obj);
                }
            });
        }
    }

    public e1(@androidx.annotation.o0 String str, @androidx.annotation.o0 androidx.camera.camera2.internal.compat.k0 k0Var) throws CameraAccessExceptionCompat {
        str.getClass();
        this.f3486f = str;
        this.f3497q = k0Var;
        androidx.camera.camera2.internal.compat.w wVarD = k0Var.d(str);
        this.f3487g = wVarD;
        this.f3488h = new androidx.camera.camera2.interop.j(this);
        androidx.camera.core.impl.t2 t2VarA = androidx.camera.camera2.internal.compat.quirk.a.a(str, wVarD);
        this.f3495o = t2VarA;
        this.f3496p = new s2(str, t2VarA);
        this.f3493m = new a<>(androidx.camera.core.y.a(y.c.CLOSED));
    }

    private void R() {
        S();
    }

    private void S() {
        int iP = P();
        androidx.camera.core.j2.f("Camera2CameraInfo", "Device Level: " + (iP != 0 ? iP != 1 ? iP != 2 ? iP != 3 ? iP != 4 ? android.support.v4.media.a.a("Unknown value: ", iP) : "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL" : "INFO_SUPPORTED_HARDWARE_LEVEL_3" : "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY" : "INFO_SUPPORTED_HARDWARE_LEVEL_FULL" : "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED"));
    }

    @Override // androidx.camera.core.impl.h0
    @androidx.annotation.o0
    public androidx.camera.core.impl.t2 A() {
        return this.f3495o;
    }

    @Override // androidx.camera.core.impl.h0
    @androidx.annotation.o0
    public List<Size> B(int i10) {
        Size[] sizeArrC = this.f3487g.c().c(i10);
        return sizeArrC != null ? Arrays.asList(sizeArrC) : Collections.EMPTY_LIST;
    }

    @Override // androidx.camera.core.impl.h0
    public boolean C() {
        int[] iArr = (int[]) this.f3487g.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.lifecycle.v0<Integer> D() {
        synchronized (this.f3489i) {
            try {
                y yVar = this.f3490j;
                if (yVar == null) {
                    if (this.f3491k == null) {
                        this.f3491k = new a<>(0);
                    }
                    return this.f3491k;
                }
                a<Integer> aVar = this.f3491k;
                if (aVar != null) {
                    return aVar;
                }
                return yVar.Y().f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.camera.core.v0 E() {
        synchronized (this.f3489i) {
            try {
                y yVar = this.f3490j;
                if (yVar == null) {
                    return a4.e(this.f3487g);
                }
                return yVar.N().f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.impl.h0
    @androidx.annotation.o0
    public androidx.camera.core.impl.k3 G() {
        Integer num = (Integer) this.f3487g.a(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
        num.getClass();
        return num.intValue() != 1 ? androidx.camera.core.impl.k3.UPTIME : androidx.camera.core.impl.k3.REALTIME;
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public String H() {
        return P() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // androidx.camera.core.impl.h0
    @androidx.annotation.q0
    public Object I(@androidx.annotation.o0 String str) {
        try {
            if (this.f3487g.b().contains(str)) {
                return this.f3497q.d(str).f();
            }
            return null;
        } catch (CameraAccessExceptionCompat e10) {
            androidx.camera.core.j2.d("Camera2CameraInfo", "Failed to get CameraCharacteristics for cameraId " + str, e10);
            return null;
        }
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.x(from = 0.0d, fromInclusive = false)
    public float J() {
        if (((Integer) this.f3487g.a(CameraCharacteristics.LENS_FACING)) == null) {
            return 1.0f;
        }
        try {
            return s4.c(this.f3497q, r0.intValue()) / s4.a(s4.b(this.f3487g), s4.d(this.f3487g));
        } catch (Exception e10) {
            androidx.camera.core.j2.c("Camera2CameraInfo", "The camera is unable to provide necessary information to resolve its intrinsic zoom ratio with error: " + e10);
            return 1.0f;
        }
    }

    @Override // androidx.camera.core.impl.h0
    public boolean K() {
        int[] iArr = (int[]) this.f3487g.a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    @androidx.annotation.o0
    public androidx.camera.camera2.interop.j L() {
        return this.f3488h;
    }

    @androidx.annotation.o0
    public androidx.camera.camera2.internal.compat.w M() {
        return this.f3487g;
    }

    @androidx.annotation.o0
    public Map<String, CameraCharacteristics> N() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(this.f3486f, this.f3487g.f());
        for (String str : this.f3487g.b()) {
            if (!Objects.equals(str, this.f3486f)) {
                try {
                    linkedHashMap.put(str, this.f3497q.d(str).f());
                } catch (CameraAccessExceptionCompat e10) {
                    androidx.camera.core.j2.d("Camera2CameraInfo", "Failed to get CameraCharacteristics for cameraId " + str, e10);
                }
            }
        }
        return linkedHashMap;
    }

    int O() {
        Integer num = (Integer) this.f3487g.a(CameraCharacteristics.SENSOR_ORIENTATION);
        num.getClass();
        return num.intValue();
    }

    int P() {
        Integer num = (Integer) this.f3487g.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        num.getClass();
        return num.intValue();
    }

    void Q(@androidx.annotation.o0 y yVar) {
        synchronized (this.f3489i) {
            try {
                this.f3490j = yVar;
                a<androidx.camera.core.w3> aVar = this.f3492l;
                if (aVar != null) {
                    aVar.u(yVar.a0().j());
                }
                a<Integer> aVar2 = this.f3491k;
                if (aVar2 != null) {
                    aVar2.u(this.f3490j.Y().f());
                }
                List<Pair<androidx.camera.core.impl.r, Executor>> list = this.f3494n;
                if (list != null) {
                    for (Pair<androidx.camera.core.impl.r, Executor> pair : list) {
                        this.f3490j.H((Executor) pair.second, (androidx.camera.core.impl.r) pair.first);
                    }
                    this.f3494n = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        S();
    }

    void T(@androidx.annotation.o0 androidx.lifecycle.v0<androidx.camera.core.y> v0Var) {
        this.f3493m.u(v0Var);
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.lifecycle.v0<androidx.camera.core.y> c() {
        return this.f3493m;
    }

    @Override // androidx.camera.core.impl.h0
    @androidx.annotation.o0
    public Set<androidx.camera.core.m0> d() {
        return androidx.camera.camera2.internal.compat.params.g.a(this.f3487g).c();
    }

    @Override // androidx.camera.core.impl.h0
    @androidx.annotation.o0
    public Set<Integer> e() {
        int[] iArrB = this.f3487g.c().b();
        if (iArrB == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (int i10 : iArrB) {
            hashSet.add(Integer.valueOf(i10));
        }
        return hashSet;
    }

    @Override // androidx.camera.core.impl.h0
    @androidx.annotation.o0
    public String h() {
        return this.f3486f;
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public Set<androidx.camera.core.v> i() {
        if (this.f3498r == null) {
            this.f3498r = new HashSet();
            for (String str : this.f3487g.b()) {
                try {
                    this.f3498r.add(new t2(str, this.f3497q));
                } catch (CameraAccessExceptionCompat e10) {
                    androidx.camera.core.j2.d("Camera2CameraInfo", "Failed to get CameraCharacteristics for cameraId " + str, e10);
                    return Collections.EMPTY_SET;
                }
            }
        }
        return this.f3498r;
    }

    @Override // androidx.camera.core.impl.h0
    public void j(@androidx.annotation.o0 Executor executor, @androidx.annotation.o0 androidx.camera.core.impl.r rVar) {
        synchronized (this.f3489i) {
            try {
                y yVar = this.f3490j;
                if (yVar != null) {
                    yVar.H(executor, rVar);
                    return;
                }
                if (this.f3494n == null) {
                    this.f3494n = new ArrayList();
                }
                this.f3494n.add(new Pair<>(rVar, executor));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public Set<androidx.camera.core.m0> k(@androidx.annotation.o0 Set<androidx.camera.core.m0> set) {
        return androidx.camera.core.impl.i1.e(set, d());
    }

    @Override // androidx.camera.core.v
    public int l() {
        Integer num = (Integer) this.f3487g.a(CameraCharacteristics.LENS_FACING);
        androidx.core.util.t.b(num != null, "Unable to get the lens facing of the camera.");
        return z4.a(num.intValue());
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public Set<Range<Integer>> m() {
        Range[] rangeArr = (Range[]) this.f3487g.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        return rangeArr != null ? new HashSet(Arrays.asList(rangeArr)) : Collections.EMPTY_SET;
    }

    @Override // androidx.camera.core.impl.h0
    public void n(@androidx.annotation.o0 androidx.camera.core.impl.r rVar) {
        synchronized (this.f3489i) {
            try {
                y yVar = this.f3490j;
                if (yVar != null) {
                    yVar.k0(rVar);
                    return;
                }
                List<Pair<androidx.camera.core.impl.r, Executor>> list = this.f3494n;
                if (list == null) {
                    return;
                }
                Iterator<Pair<androidx.camera.core.impl.r, Executor>> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().first == rVar) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.v
    public boolean o() {
        return w6.a(this.f3487g, 4);
    }

    @Override // androidx.camera.core.v
    public int p(int i10) {
        return androidx.camera.core.impl.utils.e.b(androidx.camera.core.impl.utils.e.c(i10), O(), 1 == l());
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.s0(markerClass = {androidx.camera.core.u0.class})
    @SuppressLint({"NullAnnotationGroup"})
    public boolean q() {
        return o() && androidx.camera.camera2.internal.compat.quirk.c.b(ZslDisablerQuirk.class) == null;
    }

    @Override // androidx.camera.core.impl.h0
    @androidx.annotation.o0
    public androidx.camera.core.impl.j1 r() {
        return this.f3496p;
    }

    @Override // androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.lifecycle.v0<androidx.camera.core.w3> s() {
        synchronized (this.f3489i) {
            try {
                y yVar = this.f3490j;
                if (yVar == null) {
                    if (this.f3492l == null) {
                        this.f3492l = new a<>(o6.h(this.f3487g));
                    }
                    return this.f3492l;
                }
                a<androidx.camera.core.w3> aVar = this.f3492l;
                if (aVar != null) {
                    return aVar;
                }
                return yVar.a0().j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.v
    public int t() {
        return p(0);
    }

    @Override // androidx.camera.core.v
    public boolean u(@androidx.annotation.o0 androidx.camera.core.x0 x0Var) {
        synchronized (this.f3489i) {
            try {
                y yVar = this.f3490j;
                if (yVar == null) {
                    return false;
                }
                return yVar.O().K(x0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.v
    public boolean v() {
        return w6.a(this.f3487g, 11);
    }

    @Override // androidx.camera.core.impl.h0
    @androidx.annotation.o0
    public List<Size> x(int i10) {
        Size[] sizeArrA = this.f3487g.c().a(i10);
        return sizeArrA != null ? Arrays.asList(sizeArrA) : Collections.EMPTY_LIST;
    }

    @Override // androidx.camera.core.impl.h0
    @androidx.annotation.o0
    public Object y() {
        return this.f3487g.f();
    }

    @Override // androidx.camera.core.v
    public boolean z() {
        androidx.camera.camera2.internal.compat.w wVar = this.f3487g;
        Objects.requireNonNull(wVar);
        return androidx.camera.camera2.internal.compat.workaround.g.b(false, new c1(wVar));
    }
}
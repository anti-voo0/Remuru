package androidx.camera.core.impl;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.m;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.w0;
import androidx.camera.core.impl.z2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import r5.c;

/* JADX INFO: compiled from: SessionConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class z2 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f4963j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final List<Integer> f4964k = Arrays.asList(1, 5, 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<f> f4965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f4966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<CameraDevice.StateCallback> f4967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<CameraCaptureSession.StateCallback> f4968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<r> f4969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d f4970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final u0 f4971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f4972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private InputConfiguration f4973i;

    /* JADX INFO: compiled from: SessionConfig.java */
    static class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        d f4979f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.q0
        InputConfiguration f4980g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @androidx.annotation.q0
        f f4982i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Set<f> f4974a = new LinkedHashSet();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final u0.a f4975b = new u0.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<CameraDevice.StateCallback> f4976c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final List<CameraCaptureSession.StateCallback> f4977d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final List<r> f4978e = new ArrayList();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f4981h = 0;

        a() {
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static class b extends a {
        @androidx.annotation.o0
        public static b r(@androidx.annotation.o0 s3<?> s3Var, @androidx.annotation.o0 Size size) {
            e eVarO0 = s3Var.o0(null);
            if (eVarO0 != null) {
                b bVar = new b();
                eVarO0.a(size, s3Var, bVar);
                return bVar;
            }
            throw new IllegalStateException("Implementation is missing option unpacker for " + s3Var.s(s3Var.toString()));
        }

        @androidx.annotation.o0
        public b A(int i10) {
            if (i10 != 0) {
                this.f4975b.y(i10);
            }
            return this;
        }

        @androidx.annotation.o0
        public b B(int i10) {
            this.f4981h = i10;
            return this;
        }

        @androidx.annotation.o0
        public b C(int i10) {
            this.f4975b.z(i10);
            return this;
        }

        @androidx.annotation.o0
        public b D(int i10) {
            if (i10 != 0) {
                this.f4975b.B(i10);
            }
            return this;
        }

        @androidx.annotation.o0
        public b a(@androidx.annotation.o0 Collection<r> collection) {
            for (r rVar : collection) {
                this.f4975b.c(rVar);
                if (!this.f4978e.contains(rVar)) {
                    this.f4978e.add(rVar);
                }
            }
            return this;
        }

        @androidx.annotation.o0
        public b b(@androidx.annotation.o0 Collection<CameraDevice.StateCallback> collection) {
            Iterator<CameraDevice.StateCallback> it = collection.iterator();
            while (it.hasNext()) {
                f(it.next());
            }
            return this;
        }

        @androidx.annotation.o0
        public b c(@androidx.annotation.o0 Collection<r> collection) {
            this.f4975b.a(collection);
            return this;
        }

        @androidx.annotation.o0
        public b d(@androidx.annotation.o0 List<CameraCaptureSession.StateCallback> list) {
            Iterator<CameraCaptureSession.StateCallback> it = list.iterator();
            while (it.hasNext()) {
                l(it.next());
            }
            return this;
        }

        @androidx.annotation.o0
        public b e(@androidx.annotation.o0 r rVar) {
            this.f4975b.c(rVar);
            if (!this.f4978e.contains(rVar)) {
                this.f4978e.add(rVar);
            }
            return this;
        }

        @androidx.annotation.o0
        public b f(@androidx.annotation.o0 CameraDevice.StateCallback stateCallback) {
            if (this.f4976c.contains(stateCallback)) {
                return this;
            }
            this.f4976c.add(stateCallback);
            return this;
        }

        @androidx.annotation.o0
        public b g(@androidx.annotation.o0 w0 w0Var) {
            this.f4975b.e(w0Var);
            return this;
        }

        @androidx.annotation.o0
        public b h(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
            return i(deferrableSurface, androidx.camera.core.m0.f5149n);
        }

        @androidx.annotation.o0
        public b i(@androidx.annotation.o0 DeferrableSurface deferrableSurface, @androidx.annotation.o0 androidx.camera.core.m0 m0Var) {
            f.a aVarA = f.a(deferrableSurface);
            aVarA.b(m0Var);
            this.f4974a.add(aVarA.a());
            return this;
        }

        @androidx.annotation.o0
        public b j(@androidx.annotation.o0 f fVar) {
            this.f4974a.add(fVar);
            this.f4975b.f(fVar.f());
            Iterator<DeferrableSurface> it = fVar.e().iterator();
            while (it.hasNext()) {
                this.f4975b.f(it.next());
            }
            return this;
        }

        @androidx.annotation.o0
        public b k(@androidx.annotation.o0 r rVar) {
            this.f4975b.c(rVar);
            return this;
        }

        @androidx.annotation.o0
        public b l(@androidx.annotation.o0 CameraCaptureSession.StateCallback stateCallback) {
            if (this.f4977d.contains(stateCallback)) {
                return this;
            }
            this.f4977d.add(stateCallback);
            return this;
        }

        @androidx.annotation.o0
        public b m(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
            return n(deferrableSurface, androidx.camera.core.m0.f5149n, null, -1);
        }

        @androidx.annotation.o0
        public b n(@androidx.annotation.o0 DeferrableSurface deferrableSurface, @androidx.annotation.o0 androidx.camera.core.m0 m0Var, @androidx.annotation.q0 String str, int i10) {
            f.a aVarA = f.a(deferrableSurface);
            aVarA.d(str);
            aVarA.b(m0Var);
            aVarA.c(i10);
            this.f4974a.add(aVarA.a());
            this.f4975b.f(deferrableSurface);
            return this;
        }

        @androidx.annotation.o0
        public b o(@androidx.annotation.o0 String str, @androidx.annotation.o0 Object obj) {
            this.f4975b.g(str, obj);
            return this;
        }

        @androidx.annotation.o0
        public z2 p() {
            return new z2(new ArrayList(this.f4974a), new ArrayList(this.f4976c), new ArrayList(this.f4977d), new ArrayList(this.f4978e), this.f4975b.h(), this.f4979f, this.f4980g, this.f4981h, this.f4982i);
        }

        @androidx.annotation.o0
        public b q() {
            this.f4974a.clear();
            this.f4975b.i();
            return this;
        }

        @androidx.annotation.o0
        public List<r> s() {
            return Collections.unmodifiableList(this.f4978e);
        }

        public boolean t(@androidx.annotation.o0 r rVar) {
            return this.f4975b.r(rVar) || this.f4978e.remove(rVar);
        }

        @androidx.annotation.o0
        public b u(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
            f next;
            Iterator<f> it = this.f4974a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.f().equals(deferrableSurface)) {
                    break;
                }
            }
            if (next != null) {
                this.f4974a.remove(next);
            }
            this.f4975b.s(deferrableSurface);
            return this;
        }

        @androidx.annotation.o0
        public b v(@androidx.annotation.o0 d dVar) {
            this.f4979f = dVar;
            return this;
        }

        @androidx.annotation.o0
        public b w(@androidx.annotation.o0 Range<Integer> range) {
            this.f4975b.u(range);
            return this;
        }

        @androidx.annotation.o0
        public b x(@androidx.annotation.o0 w0 w0Var) {
            this.f4975b.w(w0Var);
            return this;
        }

        @androidx.annotation.o0
        public b y(@androidx.annotation.q0 InputConfiguration inputConfiguration) {
            this.f4980g = inputConfiguration;
            return this;
        }

        @androidx.annotation.o0
        public b z(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
            this.f4982i = f.a(deferrableSurface).a();
            return this;
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static final class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicBoolean f4983a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f4984b;

        public c(@androidx.annotation.o0 d dVar) {
            this.f4984b = dVar;
        }

        @Override // androidx.camera.core.impl.z2.d
        public void a(@androidx.annotation.o0 z2 z2Var, @androidx.annotation.o0 g gVar) {
            if (this.f4983a.get()) {
                return;
            }
            this.f4984b.a(z2Var, gVar);
        }

        public void b() {
            this.f4983a.set(true);
        }
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public interface d {
        void a(@androidx.annotation.o0 z2 z2Var, @androidx.annotation.o0 g gVar);
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public interface e {
        void a(@androidx.annotation.o0 Size size, @androidx.annotation.o0 s3<?> s3Var, @androidx.annotation.o0 b bVar);
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    @r5.c
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f4985a = -1;

        /* JADX INFO: compiled from: SessionConfig.java */
        @c.a
        public static abstract class a {
            @androidx.annotation.o0
            public abstract f a();

            @androidx.annotation.o0
            public abstract a b(@androidx.annotation.o0 androidx.camera.core.m0 m0Var);

            @androidx.annotation.o0
            public abstract a c(int i10);

            @androidx.annotation.o0
            public abstract a d(@androidx.annotation.q0 String str);

            @androidx.annotation.o0
            public abstract a e(@androidx.annotation.o0 List<DeferrableSurface> list);

            @androidx.annotation.o0
            public abstract a f(@androidx.annotation.o0 DeferrableSurface deferrableSurface);

            @androidx.annotation.o0
            public abstract a g(int i10);
        }

        @androidx.annotation.o0
        public static a a(@androidx.annotation.o0 DeferrableSurface deferrableSurface) {
            m.b bVar = new m.b();
            bVar.f(deferrableSurface);
            bVar.e(Collections.EMPTY_LIST);
            bVar.d(null);
            bVar.c(-1);
            bVar.g(-1);
            bVar.b(androidx.camera.core.m0.f5149n);
            return bVar;
        }

        @androidx.annotation.o0
        public abstract androidx.camera.core.m0 b();

        public abstract int c();

        @androidx.annotation.q0
        public abstract String d();

        @androidx.annotation.o0
        public abstract List<DeferrableSurface> e();

        @androidx.annotation.o0
        public abstract DeferrableSurface f();

        public abstract int g();
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public enum g {
        SESSION_ERROR_SURFACE_NEEDS_RESET,
        SESSION_ERROR_UNKNOWN
    }

    /* JADX INFO: compiled from: SessionConfig.java */
    public static final class h extends a {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f4986n = "ValidatingBuilder";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final androidx.camera.core.internal.compat.workaround.f f4987j = new androidx.camera.core.internal.compat.workaround.f();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f4988k = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f4989l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private List<d> f4990m = new ArrayList();

        public static /* synthetic */ void a(h hVar, z2 z2Var, g gVar) {
            Iterator<d> it = hVar.f4990m.iterator();
            while (it.hasNext()) {
                it.next().a(z2Var, gVar);
            }
        }

        private List<DeferrableSurface> f() {
            ArrayList arrayList = new ArrayList();
            for (f fVar : this.f4974a) {
                arrayList.add(fVar.f());
                Iterator<DeferrableSurface> it = fVar.e().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
            return arrayList;
        }

        private void h(@androidx.annotation.o0 Range<Integer> range) {
            Range<Integer> range2 = f3.f4514a;
            if (range.equals(range2)) {
                return;
            }
            if (this.f4975b.l().equals(range2)) {
                this.f4975b.u(range);
            } else {
                if (this.f4975b.l().equals(range)) {
                    return;
                }
                this.f4988k = false;
                androidx.camera.core.j2.a("ValidatingBuilder", "Different ExpectedFrameRateRange values");
            }
        }

        private void i(int i10) {
            if (i10 != 0) {
                this.f4975b.y(i10);
            }
        }

        private void j(int i10) {
            if (i10 != 0) {
                this.f4975b.B(i10);
            }
        }

        public void b(@androidx.annotation.o0 z2 z2Var) {
            u0 u0VarL = z2Var.l();
            int i10 = u0VarL.f4673c;
            if (i10 != -1) {
                this.f4989l = true;
                u0.a aVar = this.f4975b;
                aVar.z(z2.f(i10, aVar.p()));
            }
            h(u0VarL.e());
            i(u0VarL.h());
            j(u0VarL.l());
            this.f4975b.b(z2Var.l().j());
            this.f4976c.addAll(z2Var.c());
            this.f4977d.addAll(z2Var.m());
            this.f4975b.a(z2Var.k());
            this.f4978e.addAll(z2Var.o());
            if (z2Var.d() != null) {
                this.f4990m.add(z2Var.d());
            }
            if (z2Var.h() != null) {
                this.f4980g = z2Var.h();
            }
            this.f4974a.addAll(z2Var.i());
            this.f4975b.n().addAll(Collections.unmodifiableList(u0VarL.f4671a));
            if (!f().containsAll(this.f4975b.n())) {
                androidx.camera.core.j2.a("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
                this.f4988k = false;
            }
            if (z2Var.n() != this.f4981h && z2Var.n() != 0 && this.f4981h != 0) {
                androidx.camera.core.j2.a("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
                this.f4988k = false;
            } else if (z2Var.n() != 0) {
                this.f4981h = z2Var.n();
            }
            if (z2Var.f4966b != null) {
                if (this.f4982i == z2Var.f4966b || this.f4982i == null) {
                    this.f4982i = z2Var.f4966b;
                } else {
                    androidx.camera.core.j2.a("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                    this.f4988k = false;
                }
            }
            this.f4975b.e(u0VarL.f4672b);
        }

        public <T> void c(@androidx.annotation.o0 w0.a<T> aVar, @androidx.annotation.o0 T t10) {
            this.f4975b.d(aVar, t10);
        }

        @androidx.annotation.o0
        public z2 d() {
            if (!this.f4988k) {
                throw new IllegalArgumentException("Unsupported session configuration combination");
            }
            ArrayList arrayList = new ArrayList(this.f4974a);
            this.f4987j.c(arrayList);
            return new z2(arrayList, new ArrayList(this.f4976c), new ArrayList(this.f4977d), new ArrayList(this.f4978e), this.f4975b.h(), !this.f4990m.isEmpty() ? new d() { // from class: androidx.camera.core.impl.a3
                @Override // androidx.camera.core.impl.z2.d
                public final void a(z2 z2Var, z2.g gVar) {
                    z2.h.a(this.f4452a, z2Var, gVar);
                }
            } : null, this.f4980g, this.f4981h, this.f4982i);
        }

        public void e() {
            this.f4974a.clear();
            this.f4975b.i();
        }

        public boolean g() {
            return this.f4989l && this.f4988k;
        }
    }

    z2(List<f> list, List<CameraDevice.StateCallback> list2, List<CameraCaptureSession.StateCallback> list3, List<r> list4, u0 u0Var, @androidx.annotation.q0 d dVar, @androidx.annotation.q0 InputConfiguration inputConfiguration, int i10, @androidx.annotation.q0 f fVar) {
        this.f4965a = list;
        this.f4967c = Collections.unmodifiableList(list2);
        this.f4968d = Collections.unmodifiableList(list3);
        this.f4969e = Collections.unmodifiableList(list4);
        this.f4970f = dVar;
        this.f4971g = u0Var;
        this.f4973i = inputConfiguration;
        this.f4972h = i10;
        this.f4966b = fVar;
    }

    @androidx.annotation.o0
    public static z2 b() {
        return new z2(new ArrayList(), new ArrayList(0), new ArrayList(0), new ArrayList(0), new u0.a().h(), null, null, 0, null);
    }

    public static int f(int i10, int i11) {
        List<Integer> list = f4964k;
        return list.indexOf(Integer.valueOf(i10)) >= list.indexOf(Integer.valueOf(i11)) ? i10 : i11;
    }

    @androidx.annotation.o0
    public List<CameraDevice.StateCallback> c() {
        return this.f4967c;
    }

    @androidx.annotation.q0
    public d d() {
        return this.f4970f;
    }

    @androidx.annotation.o0
    public Range<Integer> e() {
        return this.f4971g.e();
    }

    @androidx.annotation.o0
    public w0 g() {
        return this.f4971g.f4672b;
    }

    @androidx.annotation.q0
    public InputConfiguration h() {
        return this.f4973i;
    }

    @androidx.annotation.o0
    public List<f> i() {
        return this.f4965a;
    }

    @androidx.annotation.q0
    public f j() {
        return this.f4966b;
    }

    @androidx.annotation.o0
    public List<r> k() {
        return this.f4971g.f4675e;
    }

    @androidx.annotation.o0
    public u0 l() {
        return this.f4971g;
    }

    @androidx.annotation.o0
    public List<CameraCaptureSession.StateCallback> m() {
        return this.f4968d;
    }

    public int n() {
        return this.f4972h;
    }

    @androidx.annotation.o0
    public List<r> o() {
        return this.f4969e;
    }

    @androidx.annotation.o0
    public List<DeferrableSurface> p() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : this.f4965a) {
            arrayList.add(fVar.f());
            Iterator<DeferrableSurface> it = fVar.e().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public int q() {
        return this.f4971g.f4673c;
    }
}
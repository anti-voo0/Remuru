package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import androidx.annotation.l0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.k;
import androidx.collection.q3;
import androidx.core.util.i;
import androidx.lifecycle.b1;
import androidx.lifecycle.c1;
import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import androidx.lifecycle.n2;
import androidx.loader.app.a;
import androidx.loader.content.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.Objects;

/* JADX INFO: compiled from: LoaderManagerImpl.java */
/* JADX INFO: loaded from: classes2.dex */
class b extends androidx.loader.app.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f47046c = "LoaderManager";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f47047d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final androidx.lifecycle.o0 f47048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final c f47049b;

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    public static class a<D> extends b1<D> implements c.InterfaceC0421c<D> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final int f47050m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @q0
        private final Bundle f47051n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @o0
        private final androidx.loader.content.c<D> f47052o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private androidx.lifecycle.o0 f47053p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private C0419b<D> f47054q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private androidx.loader.content.c<D> f47055r;

        a(int i10, @q0 Bundle bundle, @o0 androidx.loader.content.c<D> cVar, @q0 androidx.loader.content.c<D> cVar2) {
            this.f47050m = i10;
            this.f47051n = bundle;
            this.f47052o = cVar;
            this.f47055r = cVar2;
            cVar.u(i10, this);
        }

        @Override // androidx.loader.content.c.InterfaceC0421c
        public void a(@o0 androidx.loader.content.c<D> cVar, @q0 D d10) {
            if (b.f47047d) {
                toString();
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                r(d10);
            } else {
                o(d10);
            }
        }

        @Override // androidx.lifecycle.v0
        protected void m() {
            if (b.f47047d) {
                toString();
            }
            this.f47052o.y();
        }

        @Override // androidx.lifecycle.v0
        protected void n() {
            if (b.f47047d) {
                toString();
            }
            this.f47052o.z();
        }

        @Override // androidx.lifecycle.v0
        public void p(@o0 c1<? super D> c1Var) {
            super.p(c1Var);
            this.f47053p = null;
            this.f47054q = null;
        }

        @Override // androidx.lifecycle.b1, androidx.lifecycle.v0
        public void r(D d10) {
            super.r(d10);
            androidx.loader.content.c<D> cVar = this.f47055r;
            if (cVar != null) {
                cVar.w();
                this.f47055r = null;
            }
        }

        @l0
        androidx.loader.content.c<D> s(boolean z10) {
            if (b.f47047d) {
                toString();
            }
            this.f47052o.b();
            this.f47052o.a();
            C0419b<D> c0419b = this.f47054q;
            if (c0419b != null) {
                p(c0419b);
                if (z10) {
                    c0419b.c();
                }
            }
            this.f47052o.B(this);
            if ((c0419b == null || c0419b.b()) && !z10) {
                return this.f47052o;
            }
            this.f47052o.w();
            return this.f47055r;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void t(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f47050m);
            printWriter.print(" mArgs=");
            printWriter.println(this.f47051n);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f47052o);
            this.f47052o.g(k.a(str, "  "), fileDescriptor, printWriter, strArr);
            if (this.f47054q != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f47054q);
                this.f47054q.a(k.a(str, "  "), printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(u().d(f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(h());
        }

        public String toString() {
            StringBuilder sbA = androidx.fragment.app.a.a(64, "LoaderInfo{");
            sbA.append(Integer.toHexString(System.identityHashCode(this)));
            sbA.append(" #");
            sbA.append(this.f47050m);
            sbA.append(" : ");
            i.a(this.f47052o, sbA);
            sbA.append("}}");
            return sbA.toString();
        }

        @o0
        androidx.loader.content.c<D> u() {
            return this.f47052o;
        }

        boolean v() {
            C0419b<D> c0419b;
            return (!h() || (c0419b = this.f47054q) == null || c0419b.b()) ? false : true;
        }

        void w() {
            androidx.lifecycle.o0 o0Var = this.f47053p;
            C0419b<D> c0419b = this.f47054q;
            if (o0Var == null || c0419b == null) {
                return;
            }
            super.p(c0419b);
            k(o0Var, c0419b);
        }

        @o0
        @l0
        androidx.loader.content.c<D> x(@o0 androidx.lifecycle.o0 o0Var, @o0 a.InterfaceC0418a<D> interfaceC0418a) {
            C0419b<D> c0419b = new C0419b<>(this.f47052o, interfaceC0418a);
            k(o0Var, c0419b);
            C0419b<D> c0419b2 = this.f47054q;
            if (c0419b2 != null) {
                p(c0419b2);
            }
            this.f47053p = o0Var;
            this.f47054q = c0419b;
            return this.f47052o;
        }
    }

    /* JADX INFO: renamed from: androidx.loader.app.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    static class C0419b<D> implements c1<D> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        private final androidx.loader.content.c<D> f47056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        private final a.InterfaceC0418a<D> f47057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f47058c = false;

        C0419b(@o0 androidx.loader.content.c<D> cVar, @o0 a.InterfaceC0418a<D> interfaceC0418a) {
            this.f47056a = cVar;
            this.f47057b = interfaceC0418a;
        }

        public void a(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f47058c);
        }

        boolean b() {
            return this.f47058c;
        }

        @l0
        void c() {
            if (this.f47058c) {
                if (b.f47047d) {
                    Objects.toString(this.f47056a);
                }
                this.f47057b.c(this.f47056a);
            }
        }

        @Override // androidx.lifecycle.c1
        public void onChanged(@q0 D d10) {
            if (b.f47047d) {
                Objects.toString(this.f47056a);
                this.f47056a.d(d10);
            }
            this.f47057b.b(this.f47056a, d10);
            this.f47058c = true;
        }

        public String toString() {
            return this.f47057b.toString();
        }
    }

    /* JADX INFO: compiled from: LoaderManagerImpl.java */
    static class c extends g2 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final k2.c f47059c = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private q3<a> f47060a = new q3<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f47061b = false;

        /* JADX INFO: compiled from: LoaderManagerImpl.java */
        static class a implements k2.c {
            a() {
            }

            @Override // androidx.lifecycle.k2.c
            @o0
            public <T extends g2> T create(@o0 Class<T> cls) {
                return new c();
            }
        }

        c() {
        }

        @o0
        static c d(n2 n2Var) {
            return (c) new k2(n2Var, f47059c).c(c.class);
        }

        public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f47060a.x() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f47060a.x(); i10++) {
                    a aVar = (a) this.f47060a.y(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f47060a.m(i10));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.t(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void c() {
            this.f47061b = false;
        }

        <D> a<D> e(int i10) {
            return (a) this.f47060a.g(i10);
        }

        boolean f() {
            int iX = this.f47060a.x();
            for (int i10 = 0; i10 < iX; i10++) {
                if (((a) this.f47060a.y(i10)).v()) {
                    return true;
                }
            }
            return false;
        }

        boolean g() {
            return this.f47061b;
        }

        void h() {
            int iX = this.f47060a.x();
            for (int i10 = 0; i10 < iX; i10++) {
                ((a) this.f47060a.y(i10)).w();
            }
        }

        void i(int i10, @o0 a aVar) {
            this.f47060a.n(i10, aVar);
        }

        void j(int i10) {
            this.f47060a.q(i10);
        }

        void k() {
            this.f47061b = true;
        }

        @Override // androidx.lifecycle.g2
        protected void onCleared() {
            super.onCleared();
            int iX = this.f47060a.x();
            for (int i10 = 0; i10 < iX; i10++) {
                ((a) this.f47060a.y(i10)).s(true);
            }
            this.f47060a.b();
        }
    }

    b(@o0 androidx.lifecycle.o0 o0Var, @o0 n2 n2Var) {
        this.f47048a = o0Var;
        this.f47049b = c.d(n2Var);
    }

    @o0
    @l0
    private <D> androidx.loader.content.c<D> j(int i10, @q0 Bundle bundle, @o0 a.InterfaceC0418a<D> interfaceC0418a, @q0 androidx.loader.content.c<D> cVar) {
        try {
            this.f47049b.k();
            androidx.loader.content.c<D> cVarA = interfaceC0418a.a(i10, bundle);
            if (cVarA == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (cVarA.getClass().isMemberClass() && !Modifier.isStatic(cVarA.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + cVarA);
            }
            a aVar = new a(i10, bundle, cVarA, cVar);
            if (f47047d) {
                aVar.toString();
            }
            this.f47049b.i(i10, aVar);
            this.f47049b.c();
            return aVar.x(this.f47048a, interfaceC0418a);
        } catch (Throwable th) {
            this.f47049b.c();
            throw th;
        }
    }

    @Override // androidx.loader.app.a
    @l0
    public void a(int i10) {
        if (this.f47049b.g()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
        if (f47047d) {
            toString();
        }
        a aVarE = this.f47049b.e(i10);
        if (aVarE != null) {
            aVarE.s(true);
            this.f47049b.j(i10);
        }
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void b(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f47049b.b(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    @q0
    public <D> androidx.loader.content.c<D> e(int i10) {
        if (this.f47049b.g()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        a<D> aVarE = this.f47049b.e(i10);
        if (aVarE != null) {
            return aVarE.u();
        }
        return null;
    }

    @Override // androidx.loader.app.a
    public boolean f() {
        return this.f47049b.f();
    }

    @Override // androidx.loader.app.a
    @o0
    @l0
    public <D> androidx.loader.content.c<D> g(int i10, @q0 Bundle bundle, @o0 a.InterfaceC0418a<D> interfaceC0418a) {
        if (this.f47049b.g()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a<D> aVarE = this.f47049b.e(i10);
        if (f47047d) {
            toString();
            Objects.toString(bundle);
        }
        if (aVarE == null) {
            return j(i10, bundle, interfaceC0418a, null);
        }
        if (f47047d) {
            aVarE.toString();
        }
        return aVarE.x(this.f47048a, interfaceC0418a);
    }

    @Override // androidx.loader.app.a
    public void h() {
        this.f47049b.h();
    }

    @Override // androidx.loader.app.a
    @o0
    @l0
    public <D> androidx.loader.content.c<D> i(int i10, @q0 Bundle bundle, @o0 a.InterfaceC0418a<D> interfaceC0418a) {
        if (this.f47049b.g()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
        if (f47047d) {
            toString();
            Objects.toString(bundle);
        }
        a<D> aVarE = this.f47049b.e(i10);
        return j(i10, bundle, interfaceC0418a, aVarE != null ? aVarE.s(false) : null);
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(128, "LoaderManager{");
        sbA.append(Integer.toHexString(System.identityHashCode(this)));
        sbA.append(" in ");
        i.a(this.f47048a, sbA);
        sbA.append("}}");
        return sbA.toString();
    }
}
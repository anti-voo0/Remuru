package io.reactivex.schedulers;

import io.reactivex.internal.schedulers.p;
import io.reactivex.internal.schedulers.r;
import io.reactivex.internal.schedulers.s;
import io.reactivex.j0;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Schedulers.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @pb.f
    static final j0 f103560a = io.reactivex.plugins.a.J(new h());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @pb.f
    static final j0 f103561b = io.reactivex.plugins.a.G(new CallableC1144b());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @pb.f
    static final j0 f103562c = io.reactivex.plugins.a.H(new c());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @pb.f
    static final j0 f103563d = s.l();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @pb.f
    static final j0 f103564e = io.reactivex.plugins.a.I(new f());

    /* JADX INFO: compiled from: Schedulers.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j0 f103565a = new io.reactivex.internal.schedulers.b();

        a() {
        }
    }

    /* JADX INFO: renamed from: io.reactivex.schedulers.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Schedulers.java */
    static final class CallableC1144b implements Callable<j0> {
        CallableC1144b() {
        }

        public j0 a() throws Exception {
            return a.f103565a;
        }

        @Override // java.util.concurrent.Callable
        public j0 call() throws Exception {
            return a.f103565a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class c implements Callable<j0> {
        c() {
        }

        public j0 a() throws Exception {
            return d.f103566a;
        }

        @Override // java.util.concurrent.Callable
        public j0 call() throws Exception {
            return d.f103566a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j0 f103566a = new io.reactivex.internal.schedulers.g();

        d() {
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j0 f103567a = new io.reactivex.internal.schedulers.h();

        e() {
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class f implements Callable<j0> {
        f() {
        }

        public j0 a() throws Exception {
            return e.f103567a;
        }

        @Override // java.util.concurrent.Callable
        public j0 call() throws Exception {
            return e.f103567a;
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j0 f103568a = new r();

        g() {
        }
    }

    /* JADX INFO: compiled from: Schedulers.java */
    static final class h implements Callable<j0> {
        h() {
        }

        public j0 a() throws Exception {
            return g.f103568a;
        }

        @Override // java.util.concurrent.Callable
        public j0 call() throws Exception {
            return g.f103568a;
        }
    }

    private b() {
        throw new IllegalStateException("No instances!");
    }

    @pb.f
    public static j0 a() {
        return io.reactivex.plugins.a.X(f103561b);
    }

    @pb.f
    public static j0 b(@pb.f Executor executor) {
        return new io.reactivex.internal.schedulers.d(executor, false);
    }

    @pb.e
    @pb.f
    public static j0 c(@pb.f Executor executor, boolean z10) {
        return new io.reactivex.internal.schedulers.d(executor, z10);
    }

    @pb.f
    public static j0 d() {
        return io.reactivex.plugins.a.Z(f103562c);
    }

    @pb.f
    public static j0 e() {
        return io.reactivex.plugins.a.a0(f103564e);
    }

    public static void f() {
        io.reactivex.plugins.a.X(f103561b).i();
        io.reactivex.plugins.a.Z(f103562c).i();
        io.reactivex.plugins.a.a0(f103564e).i();
        io.reactivex.plugins.a.c0(f103560a).i();
        f103563d.i();
        p.d();
    }

    @pb.f
    public static j0 g() {
        return io.reactivex.plugins.a.c0(f103560a);
    }

    public static void h() {
        io.reactivex.plugins.a.X(f103561b).j();
        io.reactivex.plugins.a.Z(f103562c).j();
        io.reactivex.plugins.a.a0(f103564e).j();
        io.reactivex.plugins.a.c0(f103560a).j();
        f103563d.j();
        p.e();
    }

    @pb.f
    public static j0 i() {
        return f103563d;
    }
}
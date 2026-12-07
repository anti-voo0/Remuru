package io.reactivex.plugins;

import io.reactivex.b0;
import io.reactivex.c;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.f;
import io.reactivex.i0;
import io.reactivex.internal.schedulers.h;
import io.reactivex.internal.schedulers.r;
import io.reactivex.internal.util.k;
import io.reactivex.j0;
import io.reactivex.k0;
import io.reactivex.l;
import io.reactivex.n0;
import io.reactivex.parallel.b;
import io.reactivex.s;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;
import org.reactivestreams.v;
import pb.g;
import qb.e;
import qb.o;

/* JADX INFO: compiled from: RxJavaPlugins.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @g
    static volatile qb.g<? super Throwable> f103429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @g
    static volatile o<? super Runnable, ? extends Runnable> f103430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @g
    static volatile o<? super Callable<j0>, ? extends j0> f103431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @g
    static volatile o<? super Callable<j0>, ? extends j0> f103432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @g
    static volatile o<? super Callable<j0>, ? extends j0> f103433e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @g
    static volatile o<? super Callable<j0>, ? extends j0> f103434f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @g
    static volatile o<? super j0, ? extends j0> f103435g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @g
    static volatile o<? super j0, ? extends j0> f103436h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @g
    static volatile o<? super j0, ? extends j0> f103437i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @g
    static volatile o<? super j0, ? extends j0> f103438j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @g
    static volatile o<? super l, ? extends l> f103439k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @g
    static volatile o<? super io.reactivex.flowables.a, ? extends io.reactivex.flowables.a> f103440l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @g
    static volatile o<? super b0, ? extends b0> f103441m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @g
    static volatile o<? super io.reactivex.observables.a, ? extends io.reactivex.observables.a> f103442n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @g
    static volatile o<? super s, ? extends s> f103443o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @g
    static volatile o<? super k0, ? extends k0> f103444p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @g
    static volatile o<? super c, ? extends c> f103445q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @g
    static volatile o<? super b, ? extends b> f103446r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @g
    static volatile qb.c<? super l, ? super v, ? extends v> f103447s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @g
    static volatile qb.c<? super s, ? super io.reactivex.v, ? extends io.reactivex.v> f103448t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @g
    static volatile qb.c<? super b0, ? super i0, ? extends i0> f103449u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @g
    static volatile qb.c<? super k0, ? super n0, ? extends n0> f103450v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @g
    static volatile qb.c<? super c, ? super f, ? extends f> f103451w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @g
    static volatile e f103452x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static volatile boolean f103453y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static volatile boolean f103454z;

    private a() {
        throw new IllegalStateException("No instances!");
    }

    @g
    public static qb.c<? super b0, ? super i0, ? extends i0> A() {
        return f103449u;
    }

    public static void A0(@g qb.c<? super s, io.reactivex.v, ? extends io.reactivex.v> cVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103448t = cVar;
    }

    @g
    public static o<? super b, ? extends b> B() {
        return f103446r;
    }

    public static void B0(@g o<? super b0, ? extends b0> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103441m = oVar;
    }

    @g
    public static o<? super k0, ? extends k0> C() {
        return f103444p;
    }

    public static void C0(@g qb.c<? super b0, ? super i0, ? extends i0> cVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103449u = cVar;
    }

    @g
    public static qb.c<? super k0, ? super n0, ? extends n0> D() {
        return f103450v;
    }

    public static void D0(@g o<? super b, ? extends b> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103446r = oVar;
    }

    @g
    public static o<? super Runnable, ? extends Runnable> E() {
        return f103430b;
    }

    public static void E0(@g o<? super k0, ? extends k0> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103444p = oVar;
    }

    @g
    public static o<? super j0, ? extends j0> F() {
        return f103436h;
    }

    public static void F0(@g qb.c<? super k0, ? super n0, ? extends n0> cVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103450v = cVar;
    }

    @pb.f
    public static j0 G(@pb.f Callable<j0> callable) {
        io.reactivex.internal.functions.b.g(callable, "Scheduler Callable can't be null");
        o<? super Callable<j0>, ? extends j0> oVar = f103431c;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    public static void G0(@g o<? super Runnable, ? extends Runnable> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103430b = oVar;
    }

    @pb.f
    public static j0 H(@pb.f Callable<j0> callable) {
        io.reactivex.internal.functions.b.g(callable, "Scheduler Callable can't be null");
        o<? super Callable<j0>, ? extends j0> oVar = f103433e;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    public static void H0(@g o<? super j0, ? extends j0> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103436h = oVar;
    }

    @pb.f
    public static j0 I(@pb.f Callable<j0> callable) {
        io.reactivex.internal.functions.b.g(callable, "Scheduler Callable can't be null");
        o<? super Callable<j0>, ? extends j0> oVar = f103434f;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    static void I0(@pb.f Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    @pb.f
    public static j0 J(@pb.f Callable<j0> callable) {
        io.reactivex.internal.functions.b.g(callable, "Scheduler Callable can't be null");
        o<? super Callable<j0>, ? extends j0> oVar = f103432d;
        return oVar == null ? d(callable) : c(oVar, callable);
    }

    static void J0() {
        f103453y = false;
    }

    static boolean K(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    public static boolean L() {
        return f103454z;
    }

    public static boolean M() {
        return f103453y;
    }

    public static void N() {
        f103453y = true;
    }

    @pb.f
    public static c O(@pb.f c cVar) {
        o<? super c, ? extends c> oVar = f103445q;
        return oVar != null ? (c) b(oVar, cVar) : cVar;
    }

    @pb.f
    public static <T> l<T> P(@pb.f l<T> lVar) {
        o<? super l, ? extends l> oVar = f103439k;
        return oVar != null ? (l) b(oVar, lVar) : lVar;
    }

    @pb.f
    public static <T> s<T> Q(@pb.f s<T> sVar) {
        o<? super s, ? extends s> oVar = f103443o;
        return oVar != null ? (s) b(oVar, sVar) : sVar;
    }

    @pb.f
    public static <T> b0<T> R(@pb.f b0<T> b0Var) {
        o<? super b0, ? extends b0> oVar = f103441m;
        return oVar != null ? (b0) b(oVar, b0Var) : b0Var;
    }

    @pb.f
    public static <T> k0<T> S(@pb.f k0<T> k0Var) {
        o<? super k0, ? extends k0> oVar = f103444p;
        return oVar != null ? (k0) b(oVar, k0Var) : k0Var;
    }

    @pb.f
    public static <T> io.reactivex.flowables.a<T> T(@pb.f io.reactivex.flowables.a<T> aVar) {
        o<? super io.reactivex.flowables.a, ? extends io.reactivex.flowables.a> oVar = f103440l;
        return oVar != null ? (io.reactivex.flowables.a) b(oVar, aVar) : aVar;
    }

    @pb.f
    public static <T> io.reactivex.observables.a<T> U(@pb.f io.reactivex.observables.a<T> aVar) {
        o<? super io.reactivex.observables.a, ? extends io.reactivex.observables.a> oVar = f103442n;
        return oVar != null ? (io.reactivex.observables.a) b(oVar, aVar) : aVar;
    }

    @pb.f
    public static <T> b<T> V(@pb.f b<T> bVar) {
        o<? super b, ? extends b> oVar = f103446r;
        return oVar != null ? (b) b(oVar, bVar) : bVar;
    }

    public static boolean W() {
        e eVar = f103452x;
        if (eVar == null) {
            return false;
        }
        try {
            return eVar.getAsBoolean();
        } catch (Throwable th) {
            throw k.f(th);
        }
    }

    @pb.f
    public static j0 X(@pb.f j0 j0Var) {
        o<? super j0, ? extends j0> oVar = f103435g;
        return oVar == null ? j0Var : (j0) b(oVar, j0Var);
    }

    public static void Y(@pb.f Throwable th) {
        qb.g<? super Throwable> gVar = f103429a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!K(th)) {
            th = new UndeliverableException(th);
        }
        if (gVar != null) {
            try {
                gVar.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                I0(th2);
            }
        }
        th.printStackTrace();
        I0(th);
    }

    @pb.f
    public static j0 Z(@pb.f j0 j0Var) {
        o<? super j0, ? extends j0> oVar = f103437i;
        return oVar == null ? j0Var : (j0) b(oVar, j0Var);
    }

    @pb.f
    static <T, U, R> R a(@pb.f qb.c<T, U, R> cVar, @pb.f T t10, @pb.f U u10) {
        try {
            return cVar.apply(t10, u10);
        } catch (Throwable th) {
            throw k.f(th);
        }
    }

    @pb.f
    public static j0 a0(@pb.f j0 j0Var) {
        o<? super j0, ? extends j0> oVar = f103438j;
        return oVar == null ? j0Var : (j0) b(oVar, j0Var);
    }

    @pb.f
    static <T, R> R b(@pb.f o<T, R> oVar, @pb.f T t10) {
        try {
            return oVar.apply(t10);
        } catch (Throwable th) {
            throw k.f(th);
        }
    }

    @pb.f
    public static Runnable b0(@pb.f Runnable runnable) {
        io.reactivex.internal.functions.b.g(runnable, "run is null");
        o<? super Runnable, ? extends Runnable> oVar = f103430b;
        return oVar == null ? runnable : (Runnable) b(oVar, runnable);
    }

    @pb.f
    static j0 c(@pb.f o<? super Callable<j0>, ? extends j0> oVar, Callable<j0> callable) {
        Object objB = b(oVar, callable);
        io.reactivex.internal.functions.b.g(objB, "Scheduler Callable result can't be null");
        return (j0) objB;
    }

    @pb.f
    public static j0 c0(@pb.f j0 j0Var) {
        o<? super j0, ? extends j0> oVar = f103436h;
        return oVar == null ? j0Var : (j0) b(oVar, j0Var);
    }

    @pb.f
    static j0 d(@pb.f Callable<j0> callable) {
        try {
            j0 j0VarCall = callable.call();
            io.reactivex.internal.functions.b.g(j0VarCall, "Scheduler Callable result can't be null");
            return j0VarCall;
        } catch (Throwable th) {
            throw k.f(th);
        }
    }

    @pb.f
    public static f d0(@pb.f c cVar, @pb.f f fVar) {
        qb.c<? super c, ? super f, ? extends f> cVar2 = f103451w;
        return cVar2 != null ? (f) a(cVar2, cVar, fVar) : fVar;
    }

    @pb.f
    public static j0 e(@pb.f ThreadFactory threadFactory) {
        io.reactivex.internal.functions.b.g(threadFactory, "threadFactory is null");
        return new io.reactivex.internal.schedulers.b(threadFactory);
    }

    @pb.f
    public static <T> io.reactivex.v<? super T> e0(@pb.f s<T> sVar, @pb.f io.reactivex.v<? super T> vVar) {
        qb.c<? super s, ? super io.reactivex.v, ? extends io.reactivex.v> cVar = f103448t;
        return cVar != null ? (io.reactivex.v) a(cVar, sVar, vVar) : vVar;
    }

    @pb.f
    public static j0 f(@pb.f ThreadFactory threadFactory) {
        io.reactivex.internal.functions.b.g(threadFactory, "threadFactory is null");
        return new io.reactivex.internal.schedulers.g(threadFactory);
    }

    @pb.f
    public static <T> i0<? super T> f0(@pb.f b0<T> b0Var, @pb.f i0<? super T> i0Var) {
        qb.c<? super b0, ? super i0, ? extends i0> cVar = f103449u;
        return cVar != null ? (i0) a(cVar, b0Var, i0Var) : i0Var;
    }

    @pb.f
    public static j0 g(@pb.f ThreadFactory threadFactory) {
        io.reactivex.internal.functions.b.g(threadFactory, "threadFactory is null");
        return new h(threadFactory);
    }

    @pb.f
    public static <T> n0<? super T> g0(@pb.f k0<T> k0Var, @pb.f n0<? super T> n0Var) {
        qb.c<? super k0, ? super n0, ? extends n0> cVar = f103450v;
        return cVar != null ? (n0) a(cVar, k0Var, n0Var) : n0Var;
    }

    @pb.f
    public static j0 h(@pb.f ThreadFactory threadFactory) {
        io.reactivex.internal.functions.b.g(threadFactory, "threadFactory is null");
        return new r(threadFactory);
    }

    @pb.f
    public static <T> v<? super T> h0(@pb.f l<T> lVar, @pb.f v<? super T> vVar) {
        qb.c<? super l, ? super v, ? extends v> cVar = f103447s;
        return cVar != null ? (v) a(cVar, lVar, vVar) : vVar;
    }

    @g
    public static o<? super j0, ? extends j0> i() {
        return f103435g;
    }

    public static void i0() {
        k0(null);
        G0(null);
        j0(null);
        m0(null);
        q0(null);
        n0(null);
        H0(null);
        p0(null);
        r0(null);
        o0(null);
        x0(null);
        y0(null);
        B0(null);
        C0(null);
        E0(null);
        F0(null);
        t0(null);
        u0(null);
        v0(null);
        w0(null);
        z0(null);
        A0(null);
        D0(null);
        l0(false);
        s0(null);
    }

    @g
    public static qb.g<? super Throwable> j() {
        return f103429a;
    }

    public static void j0(@g o<? super j0, ? extends j0> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103435g = oVar;
    }

    @g
    public static o<? super Callable<j0>, ? extends j0> k() {
        return f103431c;
    }

    public static void k0(@g qb.g<? super Throwable> gVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103429a = gVar;
    }

    @g
    public static o<? super Callable<j0>, ? extends j0> l() {
        return f103433e;
    }

    public static void l0(boolean z10) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103454z = z10;
    }

    @g
    public static o<? super Callable<j0>, ? extends j0> m() {
        return f103434f;
    }

    public static void m0(@g o<? super Callable<j0>, ? extends j0> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103431c = oVar;
    }

    @g
    public static o<? super Callable<j0>, ? extends j0> n() {
        return f103432d;
    }

    public static void n0(@g o<? super Callable<j0>, ? extends j0> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103433e = oVar;
    }

    @g
    public static o<? super j0, ? extends j0> o() {
        return f103437i;
    }

    public static void o0(@g o<? super Callable<j0>, ? extends j0> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103434f = oVar;
    }

    @g
    public static o<? super j0, ? extends j0> p() {
        return f103438j;
    }

    public static void p0(@g o<? super Callable<j0>, ? extends j0> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103432d = oVar;
    }

    @g
    public static e q() {
        return f103452x;
    }

    public static void q0(@g o<? super j0, ? extends j0> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103437i = oVar;
    }

    @g
    public static o<? super c, ? extends c> r() {
        return f103445q;
    }

    public static void r0(@g o<? super j0, ? extends j0> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103438j = oVar;
    }

    @g
    public static qb.c<? super c, ? super f, ? extends f> s() {
        return f103451w;
    }

    public static void s0(@g e eVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103452x = eVar;
    }

    @g
    public static o<? super io.reactivex.flowables.a, ? extends io.reactivex.flowables.a> t() {
        return f103440l;
    }

    public static void t0(@g o<? super c, ? extends c> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103445q = oVar;
    }

    @g
    public static o<? super io.reactivex.observables.a, ? extends io.reactivex.observables.a> u() {
        return f103442n;
    }

    public static void u0(@g qb.c<? super c, ? super f, ? extends f> cVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103451w = cVar;
    }

    @g
    public static o<? super l, ? extends l> v() {
        return f103439k;
    }

    public static void v0(@g o<? super io.reactivex.flowables.a, ? extends io.reactivex.flowables.a> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103440l = oVar;
    }

    @g
    public static qb.c<? super l, ? super v, ? extends v> w() {
        return f103447s;
    }

    public static void w0(@g o<? super io.reactivex.observables.a, ? extends io.reactivex.observables.a> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103442n = oVar;
    }

    @g
    public static o<? super s, ? extends s> x() {
        return f103443o;
    }

    public static void x0(@g o<? super l, ? extends l> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103439k = oVar;
    }

    @g
    public static qb.c<? super s, ? super io.reactivex.v, ? extends io.reactivex.v> y() {
        return f103448t;
    }

    public static void y0(@g qb.c<? super l, ? super v, ? extends v> cVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103447s = cVar;
    }

    @g
    public static o<? super b0, ? extends b0> z() {
        return f103441m;
    }

    public static void z0(@g o<? super s, ? extends s> oVar) {
        if (f103453y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f103443o = oVar;
    }
}
package androidx.work;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.c1;
import androidx.concurrent.futures.d;
import com.google.common.util.concurrent.t1;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ListenableWorker.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private Context f64947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.o0
    private WorkerParameters f64948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f64949c = new AtomicInteger(-256);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f64950d;

    /* JADX INFO: compiled from: ListenableWorker.java */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ListenableWorker.java */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public static final class C0642a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final g f64951a;

            public C0642a() {
                this(g.f65003c);
            }

            @Override // androidx.work.c0.a
            @androidx.annotation.o0
            public g c() {
                return this.f64951a;
            }

            public boolean equals(Object o10) {
                if (this == o10) {
                    return true;
                }
                if (o10 == null || C0642a.class != o10.getClass()) {
                    return false;
                }
                return this.f64951a.equals(((C0642a) o10).f64951a);
            }

            public int hashCode() {
                return this.f64951a.hashCode() + (C0642a.class.getName().hashCode() * 31);
            }

            @androidx.annotation.o0
            public String toString() {
                return "Failure {mOutputData=" + this.f64951a + '}';
            }

            public C0642a(@androidx.annotation.o0 g outputData) {
                this.f64951a = outputData;
            }
        }

        /* JADX INFO: compiled from: ListenableWorker.java */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public static final class b extends a {
            @Override // androidx.work.c0.a
            @androidx.annotation.o0
            public g c() {
                return g.f65003c;
            }

            public boolean equals(Object o10) {
                if (this == o10) {
                    return true;
                }
                return o10 != null && b.class == o10.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            @androidx.annotation.o0
            public String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: compiled from: ListenableWorker.java */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final g f64952a;

            public c() {
                this(g.f65003c);
            }

            @Override // androidx.work.c0.a
            @androidx.annotation.o0
            public g c() {
                return this.f64952a;
            }

            public boolean equals(Object o10) {
                if (this == o10) {
                    return true;
                }
                if (o10 == null || c.class != o10.getClass()) {
                    return false;
                }
                return this.f64952a.equals(((c) o10).f64952a);
            }

            public int hashCode() {
                return this.f64952a.hashCode() + (c.class.getName().hashCode() * 31);
            }

            @androidx.annotation.o0
            public String toString() {
                return "Success {mOutputData=" + this.f64952a + '}';
            }

            public c(@androidx.annotation.o0 g outputData) {
                this.f64952a = outputData;
            }
        }

        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        a() {
        }

        @androidx.annotation.o0
        public static a a() {
            return new C0642a();
        }

        @androidx.annotation.o0
        public static a b(@androidx.annotation.o0 g outputData) {
            return new C0642a(outputData);
        }

        @androidx.annotation.o0
        public static a d() {
            return new b();
        }

        @androidx.annotation.o0
        public static a e() {
            return new c();
        }

        @androidx.annotation.o0
        public static a f(@androidx.annotation.o0 g outputData) {
            return new c(outputData);
        }

        @androidx.annotation.o0
        public abstract g c();
    }

    public c0(@androidx.annotation.o0 Context appContext, @androidx.annotation.o0 WorkerParameters workerParams) {
        if (appContext == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParams == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f64947a = appContext;
        this.f64948b = workerParams;
    }

    public static /* synthetic */ Object a(d.a aVar) {
        aVar.f(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for`getForegroundInfoAsync()`"));
        return "default failing getForegroundInfoAsync";
    }

    @androidx.annotation.o0
    public final Context b() {
        return this.f64947a;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public Executor c() {
        return this.f64948b.a();
    }

    @androidx.annotation.o0
    public t1<q> d() {
        return androidx.concurrent.futures.d.a(new b0());
    }

    @androidx.annotation.o0
    public final UUID e() {
        return this.f64948b.d();
    }

    @androidx.annotation.o0
    public final g f() {
        return this.f64948b.e();
    }

    @androidx.annotation.q0
    @androidx.annotation.x0(28)
    public final Network g() {
        return this.f64948b.f();
    }

    @androidx.annotation.g0(from = 0)
    public final int h() {
        return this.f64948b.h();
    }

    @androidx.annotation.x0(31)
    public final int i() {
        return this.f64949c.get();
    }

    @androidx.annotation.o0
    public final Set<String> j() {
        return this.f64948b.j();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.work.impl.utils.taskexecutor.b k() {
        return this.f64948b.k();
    }

    @androidx.annotation.o0
    @androidx.annotation.x0(24)
    public final List<String> l() {
        return this.f64948b.l();
    }

    @androidx.annotation.o0
    @androidx.annotation.x0(24)
    public final List<Uri> m() {
        return this.f64948b.m();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public e1 n() {
        return this.f64948b.o();
    }

    public final boolean o() {
        return this.f64949c.get() != -256;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final boolean p() {
        return this.f64950d;
    }

    public void q() {
    }

    @androidx.annotation.o0
    public final t1<Void> r(@androidx.annotation.o0 q foregroundInfo) {
        return this.f64948b.b().a(this.f64947a, this.f64948b.d(), foregroundInfo);
    }

    @androidx.annotation.o0
    public t1<Void> s(@androidx.annotation.o0 g data) {
        return this.f64948b.g().a(this.f64947a, this.f64948b.d(), data);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void t() {
        this.f64950d = true;
    }

    @androidx.annotation.o0
    @androidx.annotation.l0
    public abstract t1<a> u();

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void v(int reason) {
        this.f64949c.compareAndSet(-256, reason);
    }
}
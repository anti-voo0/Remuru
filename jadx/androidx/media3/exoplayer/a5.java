package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.c1;
import androidx.media3.common.o4;
import androidx.media3.exoplayer.source.r0;
import androidx.media3.exoplayer.source.s0;
import androidx.media3.exoplayer.w3;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MetadataRetrieverInternal.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public final class a5 implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.common.z0 f50314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0.a f50315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.media3.common.util.k f50316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f50317d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private final List<com.google.common.util.concurrent.t1<?>> f50318e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private com.google.common.util.concurrent.m2<d> f50319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private e f50320g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.b0("lock")
    private boolean f50321h;

    /* JADX INFO: compiled from: MetadataRetrieverInternal.java */
    class a implements com.google.common.util.concurrent.e1<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.m2 f50322a;

        a(com.google.common.util.concurrent.m2 m2Var) {
            this.f50322a = m2Var;
        }

        @Override // com.google.common.util.concurrent.e1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(d dVar) {
            this.f50322a.set(dVar.f50328a);
        }

        @Override // com.google.common.util.concurrent.e1
        public void onFailure(Throwable th) {
            this.f50322a.setException(th);
        }
    }

    /* JADX INFO: compiled from: MetadataRetrieverInternal.java */
    class b implements com.google.common.util.concurrent.e1<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.m2 f50324a;

        b(com.google.common.util.concurrent.m2 m2Var) {
            this.f50324a = m2Var;
        }

        @Override // com.google.common.util.concurrent.e1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(d dVar) {
            this.f50324a.set(dVar.f50329b);
        }

        @Override // com.google.common.util.concurrent.e1
        public void onFailure(Throwable th) {
            this.f50324a.setException(th);
        }
    }

    /* JADX INFO: compiled from: MetadataRetrieverInternal.java */
    class c implements com.google.common.util.concurrent.e1<androidx.media3.common.o4> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.common.util.concurrent.m2 f50326a;

        c(com.google.common.util.concurrent.m2 m2Var) {
            this.f50326a = m2Var;
        }

        @Override // com.google.common.util.concurrent.e1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(androidx.media3.common.o4 o4Var) {
            if (o4Var.z()) {
                this.f50326a.set(-9223372036854775807L);
            } else {
                this.f50326a.set(Long.valueOf(o4Var.x(0, new o4.d(), 0L).f48532m));
            }
        }

        @Override // com.google.common.util.concurrent.e1
        public void onFailure(Throwable th) {
            this.f50326a.setException(th);
        }
    }

    /* JADX INFO: compiled from: MetadataRetrieverInternal.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.f2 f50328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.common.o4 f50329b;

        public d(androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.common.o4 o4Var) {
            this.f50328a = f2Var;
            this.f50329b = o4Var;
        }
    }

    /* JADX INFO: compiled from: MetadataRetrieverInternal.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final class e {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f50330g = 1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f50331h = 2;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f50332i = 3;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f50333j = 4;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final f f50334k = new f(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s0.a f50335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.common.z0 f50336b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.common.util.x f50337c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f50338d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f50339e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f50340f;

        /* JADX INFO: compiled from: MetadataRetrieverInternal.java */
        private final class a implements Handler.Callback {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private static final int f50341g = 100;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final C0435a f50342a = new C0435a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private androidx.media3.exoplayer.source.s0 f50343b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private androidx.media3.exoplayer.source.r0 f50344c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private androidx.media3.common.o4 f50345d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f50346e;

            /* JADX INFO: renamed from: androidx.media3.exoplayer.a5$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MetadataRetrieverInternal.java */
            private final class C0435a implements s0.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final C0436a f50348a = new C0436a(this, null);

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final androidx.media3.exoplayer.upstream.b f50349b = new androidx.media3.exoplayer.upstream.i(true, 65536, 0);

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private boolean f50350c;

                /* JADX INFO: renamed from: androidx.media3.exoplayer.a5$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MetadataRetrieverInternal.java */
                private final class C0436a implements r0.a {
                    private C0436a() {
                    }

                    @Override // androidx.media3.exoplayer.source.r1.a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void m(androidx.media3.exoplayer.source.r0 r0Var) {
                        e.this.f50337c.c(3).a();
                    }

                    @Override // androidx.media3.exoplayer.source.r0.a
                    public void h(androidx.media3.exoplayer.source.r0 r0Var) {
                        c cVar = e.this.f50338d;
                        androidx.media3.exoplayer.source.f2 f2VarP = r0Var.p();
                        androidx.media3.common.o4 o4Var = a.this.f50345d;
                        o4Var.getClass();
                        cVar.a(f2VarP, o4Var);
                        e.this.g();
                    }

                    /* synthetic */ C0436a(C0435a c0435a, a aVar) {
                        this();
                    }
                }

                public C0435a() {
                }

                @Override // androidx.media3.exoplayer.source.s0.c
                public void G(androidx.media3.exoplayer.source.s0 s0Var, androidx.media3.common.o4 o4Var) {
                    a.this.f50345d = o4Var;
                    if (this.f50350c) {
                        return;
                    }
                    this.f50350c = true;
                    a.this.f50344c = s0Var.D(new s0.b(o4Var.v(0)), this.f50349b, 0L);
                    a.this.f50344c.v(this.f50348a, 0L);
                }
            }

            public a() {
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                int i10;
                if (this.f50346e) {
                    return true;
                }
                try {
                    i10 = message.what;
                } catch (RuntimeException e10) {
                    e.this.f50339e.onFailure(e10);
                    e.this.g();
                    return true;
                }
                if (i10 == 1) {
                    androidx.media3.exoplayer.source.s0 s0VarH = e.this.f50335a.h((androidx.media3.common.z0) message.obj);
                    this.f50343b = s0VarH;
                    s0VarH.I(this.f50342a, null, androidx.media3.exoplayer.analytics.j4.f50578c);
                    e.this.f50337c.n(2);
                    return true;
                }
                if (i10 == 2) {
                    try {
                        androidx.media3.exoplayer.source.r0 r0Var = this.f50344c;
                        if (r0Var == null) {
                            androidx.media3.exoplayer.source.s0 s0Var = this.f50343b;
                            s0Var.getClass();
                            s0Var.v();
                        } else {
                            r0Var.u();
                        }
                        e.this.f50337c.a(2, 100);
                    } catch (IOException e11) {
                        e.this.f50339e.onFailure(e11);
                        e.this.g();
                    }
                    return true;
                }
                if (i10 == 3) {
                    androidx.media3.exoplayer.source.r0 r0Var2 = this.f50344c;
                    r0Var2.getClass();
                    w3.b bVar = new w3.b();
                    bVar.f(0L);
                    r0Var2.f(bVar.d());
                    return true;
                }
                if (i10 != 4) {
                    return false;
                }
                try {
                    if (this.f50344c != null) {
                        androidx.media3.exoplayer.source.s0 s0Var2 = this.f50343b;
                        s0Var2.getClass();
                        s0Var2.r(this.f50344c);
                    }
                    androidx.media3.exoplayer.source.s0 s0Var3 = this.f50343b;
                    if (s0Var3 != null) {
                        s0Var3.s(this.f50342a);
                    }
                    e.this.f50337c.f(null);
                    e.f50334k.c();
                    this.f50346e = true;
                    return true;
                } catch (Throwable th) {
                    e.this.f50337c.f(null);
                    e.f50334k.c();
                    this.f50346e = true;
                    throw th;
                }
                e.this.f50339e.onFailure(e10);
                e.this.g();
                return true;
            }
        }

        /* JADX INFO: compiled from: MetadataRetrieverInternal.java */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public interface b {
            void onFailure(Exception exc);
        }

        /* JADX INFO: compiled from: MetadataRetrieverInternal.java */
        @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
        public interface c {
            void a(androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.common.o4 o4Var);
        }

        public e(s0.a aVar, androidx.media3.common.z0 z0Var, androidx.media3.common.util.k kVar, c cVar, b bVar) {
            this.f50335a = aVar;
            this.f50336b = z0Var;
            this.f50338d = cVar;
            this.f50339e = bVar;
            this.f50337c = kVar.c(f50334k.a(), new a());
        }

        public void f() {
            f50334k.d(this);
        }

        public synchronized void g() {
            if (!this.f50340f) {
                this.f50340f = true;
                this.f50337c.c(4).a();
            }
        }

        public void h() {
            this.f50337c.e(1, this.f50336b).a();
        }
    }

    /* JADX INFO: compiled from: MetadataRetrieverInternal.java */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final class f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final AtomicInteger f50353d = new AtomicInteger(5);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Deque<e> f50354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private HandlerThread f50355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f50356c;

        /* synthetic */ f(a aVar) {
            this();
        }

        @androidx.annotation.b0("this")
        private void b() {
            if (!this.f50354a.isEmpty() && this.f50356c - this.f50354a.size() < f50353d.get()) {
                this.f50354a.removeFirst().h();
            }
        }

        public synchronized Looper a() {
            HandlerThread handlerThread;
            try {
                if (this.f50355b == null) {
                    com.google.common.base.j0.g0(this.f50356c == 0);
                    HandlerThread handlerThread2 = new HandlerThread("ExoPlayer:MetadataRetriever");
                    this.f50355b = handlerThread2;
                    handlerThread2.start();
                }
                this.f50356c++;
                handlerThread = this.f50355b;
                handlerThread.getClass();
            } catch (Throwable th) {
                throw th;
            }
            return handlerThread.getLooper();
        }

        public synchronized void c() {
            try {
                int i10 = this.f50356c - 1;
                this.f50356c = i10;
                if (i10 == 0) {
                    HandlerThread handlerThread = this.f50355b;
                    handlerThread.getClass();
                    handlerThread.quit();
                    this.f50355b = null;
                    this.f50354a.clear();
                } else {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void d(e eVar) {
            this.f50354a.addLast(eVar);
            b();
        }

        private f() {
            this.f50354a = new ArrayDeque();
        }
    }

    public a5(androidx.media3.common.z0 z0Var, s0.a aVar, androidx.media3.common.util.k kVar) {
        this.f50314a = z0Var;
        this.f50315b = aVar;
        this.f50316c = kVar;
    }

    public static void a(a5 a5Var, androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.common.o4 o4Var) {
        synchronized (a5Var.f50317d) {
            com.google.common.util.concurrent.m2<d> m2Var = a5Var.f50319f;
            m2Var.getClass();
            m2Var.set(new d(f2Var, o4Var));
        }
    }

    public static void b(a5 a5Var, Exception exc) {
        synchronized (a5Var.f50317d) {
            com.google.common.util.concurrent.m2<d> m2Var = a5Var.f50319f;
            m2Var.getClass();
            m2Var.setException(exc);
        }
    }

    public static /* synthetic */ void c(a5 a5Var) {
        synchronized (a5Var.f50317d) {
            try {
                e eVar = a5Var.f50320g;
                if (eVar != null) {
                    eVar.g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.b0("lock")
    private void g() {
        if (this.f50319f == null) {
            this.f50319f = com.google.common.util.concurrent.m2.a();
            e eVar = new e(this.f50315b, this.f50314a, this.f50316c, new e.c() { // from class: androidx.media3.exoplayer.y4
                @Override // androidx.media3.exoplayer.a5.e.c
                public final void a(androidx.media3.exoplayer.source.f2 f2Var, androidx.media3.common.o4 o4Var) {
                    a5.a(this.f55061a, f2Var, o4Var);
                }
            }, new e.b() { // from class: androidx.media3.exoplayer.z4
                @Override // androidx.media3.exoplayer.a5.e.b
                public final void onFailure(Exception exc) {
                    a5.b(this.f55067a, exc);
                }
            });
            this.f50320g = eVar;
            eVar.f();
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.f50317d) {
            try {
                if (this.f50321h) {
                    return;
                }
                this.f50321h = true;
                com.google.common.util.concurrent.h1.B(this.f50318e).c(new Runnable() { // from class: androidx.media3.exoplayer.x4
                    @Override // java.lang.Runnable
                    public final void run() {
                        a5.c(this.f55052a);
                    }
                }, com.google.common.util.concurrent.a2.c());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.google.common.util.concurrent.t1<Long> d() {
        synchronized (this.f50317d) {
            try {
                if (this.f50321h) {
                    return com.google.common.util.concurrent.h1.n(new IllegalStateException("Retriever is released."));
                }
                com.google.common.util.concurrent.t1<androidx.media3.common.o4> t1VarE = e();
                com.google.common.util.concurrent.m2 m2VarA = com.google.common.util.concurrent.m2.a();
                this.f50318e.add(m2VarA);
                com.google.common.util.concurrent.h1.c(t1VarE, new c(m2VarA), com.google.common.util.concurrent.a2.c());
                return m2VarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.google.common.util.concurrent.t1<androidx.media3.common.o4> e() {
        synchronized (this.f50317d) {
            try {
                if (this.f50321h) {
                    return com.google.common.util.concurrent.h1.n(new IllegalStateException("Retriever is released."));
                }
                g();
                com.google.common.util.concurrent.m2 m2VarA = com.google.common.util.concurrent.m2.a();
                this.f50318e.add(m2VarA);
                com.google.common.util.concurrent.m2<d> m2Var = this.f50319f;
                m2Var.getClass();
                com.google.common.util.concurrent.h1.c(m2Var, new b(m2VarA), com.google.common.util.concurrent.a2.c());
                return m2VarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public com.google.common.util.concurrent.t1<androidx.media3.exoplayer.source.f2> f() {
        synchronized (this.f50317d) {
            try {
                if (this.f50321h) {
                    return com.google.common.util.concurrent.h1.n(new IllegalStateException("Retriever is released."));
                }
                g();
                com.google.common.util.concurrent.m2 m2VarA = com.google.common.util.concurrent.m2.a();
                this.f50318e.add(m2VarA);
                com.google.common.util.concurrent.m2<d> m2Var = this.f50319f;
                m2Var.getClass();
                com.google.common.util.concurrent.h1.c(m2Var, new a(m2VarA), com.google.common.util.concurrent.a2.c());
                return m2VarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
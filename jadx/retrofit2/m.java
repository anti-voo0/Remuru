package retrofit2;

import java.io.IOException;
import java.util.Objects;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.f0;
import okhttp3.g0;
import okio.c1;
import okio.m0;

/* JADX INFO: compiled from: OkHttpCall.java */
/* JADX INFO: loaded from: classes8.dex */
final class m<T> implements retrofit2.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f118356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f118357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f118358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f<g0, T> f118359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f118360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @tb.h
    @ub.a("this")
    private okhttp3.e f118361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @tb.h
    @ub.a("this")
    private Throwable f118362g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @ub.a("this")
    private boolean f118363h;

    /* JADX INFO: compiled from: OkHttpCall.java */
    class a implements okhttp3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f118364a;

        a(d dVar) {
            this.f118364a = dVar;
        }

        private void a(Throwable th) {
            try {
                this.f118364a.a(m.this, th);
            } catch (Throwable th2) {
                x.s(th2);
                th2.printStackTrace();
            }
        }

        @Override // okhttp3.f
        public void d(okhttp3.e eVar, IOException iOException) {
            a(iOException);
        }

        @Override // okhttp3.f
        public void e(okhttp3.e eVar, f0 f0Var) {
            try {
                try {
                    this.f118364a.b(m.this, m.this.c(f0Var));
                } catch (Throwable th) {
                    x.s(th);
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                x.s(th2);
                a(th2);
            }
        }
    }

    /* JADX INFO: compiled from: OkHttpCall.java */
    static final class b extends g0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g0 f118366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final okio.n f118367d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @tb.h
        IOException f118368e;

        /* JADX INFO: compiled from: OkHttpCall.java */
        class a extends okio.y {
            a(c1 c1Var) {
                super(c1Var);
            }

            @Override // okio.y, okio.c1
            public long D4(okio.l lVar, long j10) throws IOException {
                try {
                    return super.D4(lVar, j10);
                } catch (IOException e10) {
                    b.this.f118368e = e10;
                    throw e10;
                }
            }
        }

        b(g0 g0Var) {
            this.f118366c = g0Var;
            this.f118367d = m0.e(new a(g0Var.source()));
        }

        @Override // okhttp3.g0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f118366c.close();
        }

        @Override // okhttp3.g0
        public long g() {
            return this.f118366c.g();
        }

        @Override // okhttp3.g0
        public okhttp3.x h() {
            return this.f118366c.h();
        }

        @Override // okhttp3.g0
        public okio.n source() {
            return this.f118367d;
        }

        void y() throws IOException {
            IOException iOException = this.f118368e;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    /* JADX INFO: compiled from: OkHttpCall.java */
    static final class c extends g0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.h
        private final okhttp3.x f118370c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f118371d;

        c(@tb.h okhttp3.x xVar, long j10) {
            this.f118370c = xVar;
            this.f118371d = j10;
        }

        @Override // okhttp3.g0
        public long g() {
            return this.f118371d;
        }

        @Override // okhttp3.g0
        public okhttp3.x h() {
            return this.f118370c;
        }

        @Override // okhttp3.g0
        public okio.n source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    m(r rVar, Object[] objArr, e.a aVar, f<g0, T> fVar) {
        this.f118356a = rVar;
        this.f118357b = objArr;
        this.f118358c = aVar;
        this.f118359d = fVar;
    }

    private okhttp3.e b() throws IOException {
        return this.f118358c.a(this.f118356a.a(this.f118357b));
    }

    @Override // retrofit2.b
    public s<T> F() throws IOException {
        okhttp3.e eVarB;
        synchronized (this) {
            try {
                if (this.f118363h) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f118363h = true;
                Throwable th = this.f118362g;
                if (th != null) {
                    if (th instanceof IOException) {
                        throw ((IOException) th);
                    }
                    if (th instanceof RuntimeException) {
                        throw ((RuntimeException) th);
                    }
                    throw ((Error) th);
                }
                eVarB = this.f118361f;
                if (eVarB == null) {
                    try {
                        eVarB = b();
                        this.f118361f = eVarB;
                    } catch (IOException | Error | RuntimeException e10) {
                        x.s(e10);
                        this.f118362g = e10;
                        throw e10;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (this.f118360e) {
            eVarB.cancel();
        }
        return c(eVarB.F());
    }

    @Override // retrofit2.b
    public void V2(d<T> dVar) {
        okhttp3.e eVar;
        Throwable th;
        Objects.requireNonNull(dVar, "callback == null");
        synchronized (this) {
            try {
                if (this.f118363h) {
                    throw new IllegalStateException("Already executed.");
                }
                this.f118363h = true;
                eVar = this.f118361f;
                th = this.f118362g;
                if (eVar == null && th == null) {
                    try {
                        okhttp3.e eVarB = b();
                        this.f118361f = eVarB;
                        eVar = eVarB;
                    } catch (Throwable th2) {
                        th = th2;
                        x.s(th);
                        this.f118362g = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            dVar.a(this, th);
            return;
        }
        if (this.f118360e) {
            eVar.cancel();
        }
        eVar.j7(new a(dVar));
    }

    @Override // retrofit2.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public m<T> clone() {
        return new m<>(this.f118356a, this.f118357b, this.f118358c, this.f118359d);
    }

    s<T> c(f0 f0Var) throws IOException {
        g0 g0VarT = f0Var.t();
        f0.a aVar = new f0.a(f0Var);
        aVar.b(new c(g0VarT.h(), g0VarT.g()));
        f0 f0VarC = aVar.c();
        int iY = f0VarC.y();
        if (iY < 200 || iY >= 300) {
            try {
                return s.d(x.a(g0VarT), f0VarC);
            } finally {
                g0VarT.close();
            }
        }
        if (iY == 204 || iY == 205) {
            g0VarT.close();
            return s.m(null, f0VarC);
        }
        b bVar = new b(g0VarT);
        try {
            return s.m(this.f118359d.a(bVar), f0VarC);
        } catch (RuntimeException e10) {
            IOException iOException = bVar.f118368e;
            if (iOException == null) {
                throw e10;
            }
            throw iOException;
        }
    }

    @Override // retrofit2.b
    public void cancel() {
        okhttp3.e eVar;
        this.f118360e = true;
        synchronized (this) {
            eVar = this.f118361f;
        }
        if (eVar != null) {
            eVar.cancel();
        }
    }

    @Override // retrofit2.b
    public boolean g1() {
        boolean z10 = true;
        if (this.f118360e) {
            return true;
        }
        synchronized (this) {
            try {
                okhttp3.e eVar = this.f118361f;
                if (eVar == null || !eVar.g1()) {
                    z10 = false;
                }
            } finally {
            }
        }
        return z10;
    }

    @Override // retrofit2.b
    public synchronized boolean y1() {
        return this.f118363h;
    }

    @Override // retrofit2.b
    public synchronized d0 z() {
        okhttp3.e eVar = this.f118361f;
        if (eVar != null) {
            return eVar.z();
        }
        Throwable th = this.f118362g;
        if (th != null) {
            if (th instanceof IOException) {
                throw new RuntimeException("Unable to create request.", this.f118362g);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            okhttp3.e eVarB = b();
            this.f118361f = eVarB;
            return ((okhttp3.internal.connection.e) eVarB).z();
        } catch (IOException e10) {
            this.f118362g = e10;
            throw new RuntimeException("Unable to create request.", e10);
        } catch (Error e11) {
            e = e11;
            x.s(e);
            this.f118362g = e;
            throw e;
        } catch (RuntimeException e12) {
            e = e12;
            x.s(e);
            this.f118362g = e;
            throw e;
        }
    }
}
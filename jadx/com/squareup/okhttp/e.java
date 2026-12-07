package com.squareup.okhttp;

import com.squareup.okhttp.internal.http.RequestException;
import com.squareup.okhttp.internal.http.RouteException;
import com.squareup.okhttp.t;
import com.squareup.okhttp.y;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.logging.Level;

/* JADX INFO: compiled from: Call.java */
/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f94710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f94711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f94712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    y f94713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    com.squareup.okhttp.internal.http.h f94714e;

    /* JADX INFO: compiled from: Call.java */
    class b implements t.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f94715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y f94716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f94717c;

        b(int i10, y yVar, boolean z10) {
            this.f94715a = i10;
            this.f94716b = yVar;
            this.f94717c = z10;
        }

        @Override // com.squareup.okhttp.t.a
        public j A() {
            return null;
        }

        @Override // com.squareup.okhttp.t.a
        public a0 B(y yVar) throws IOException {
            if (this.f94715a >= e.this.f94710a.y().size()) {
                return e.this.h(yVar, this.f94717c);
            }
            e eVar = e.this;
            b bVar = eVar.new b(this.f94715a + 1, yVar, this.f94717c);
            t tVar = eVar.f94710a.y().get(this.f94715a);
            a0 a0VarA = tVar.a(bVar);
            if (a0VarA != null) {
                return a0VarA;
            }
            throw new NullPointerException("application interceptor " + tVar + " returned null");
        }

        @Override // com.squareup.okhttp.t.a
        public y z() {
            return this.f94716b;
        }
    }

    /* JADX INFO: compiled from: Call.java */
    final class c extends com.squareup.okhttp.internal.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f94719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f94720c;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v16, types: [com.squareup.okhttp.n] */
        @Override // com.squareup.okhttp.internal.f
        protected void a() {
            boolean z10;
            IOException e10;
            String str;
            a0 a0VarI;
            ?? L = "Callback failure for ";
            try {
                try {
                    a0VarI = e.this.i(this.f94720c);
                    z10 = true;
                } catch (IOException e11) {
                    z10 = false;
                    e10 = e11;
                    str = L;
                }
                try {
                    if (e.this.f94712c) {
                        this.f94719b.b(e.this.f94713d, new IOException("Canceled"));
                    } else {
                        this.f94719b.a(a0VarI);
                    }
                    L = e.this.f94710a.l();
                    L.d(this);
                } catch (IOException e12) {
                    e10 = e12;
                    str = L;
                    if (z10) {
                        com.squareup.okhttp.internal.d.f94784a.log(Level.INFO, str + e.this.m(), (Throwable) e10);
                    } else {
                        e eVar = e.this;
                        com.squareup.okhttp.internal.http.h hVar = eVar.f94714e;
                        this.f94719b.b(hVar == null ? eVar.f94713d : hVar.m(), e10);
                    }
                    e.this.f94710a.l().d(this);
                }
            } catch (Throwable th) {
                e.this.f94710a.l().d(this);
                throw th;
            }
        }

        void b() {
            e.this.d();
        }

        e c() {
            return e.this;
        }

        String d() {
            return e.this.f94713d.k().u();
        }

        y e() {
            return e.this.f94713d;
        }

        Object f() {
            return e.this.f94713d.o();
        }

        private c(f fVar, boolean z10) {
            super("OkHttp %s", e.this.f94713d.r());
            this.f94719b = fVar;
            this.f94720c = z10;
        }
    }

    protected e(w wVar, y yVar) {
        this.f94710a = wVar.c();
        this.f94713d = yVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a0 i(boolean z10) throws IOException {
        y yVar = this.f94713d;
        return new b(0, yVar, z10).B(yVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String m() {
        return (this.f94712c ? "canceled call" : "call") + " to " + this.f94713d.k().Q("/...");
    }

    public void d() {
        this.f94712c = true;
        com.squareup.okhttp.internal.http.h hVar = this.f94714e;
        if (hVar != null) {
            hVar.e();
        }
    }

    public void e(f fVar) {
        f(fVar, false);
    }

    void f(f fVar, boolean z10) {
        synchronized (this) {
            if (this.f94711b) {
                throw new IllegalStateException("Already Executed");
            }
            this.f94711b = true;
        }
        this.f94710a.l().b(new c(fVar, z10));
    }

    public a0 g() throws IOException {
        synchronized (this) {
            if (this.f94711b) {
                throw new IllegalStateException("Already Executed");
            }
            this.f94711b = true;
        }
        try {
            this.f94710a.l().c(this);
            a0 a0VarI = i(false);
            if (a0VarI != null) {
                return a0VarI;
            }
            throw new IOException("Canceled");
        } finally {
            this.f94710a.l().e(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    a0 h(y yVar, boolean z10) throws Throwable {
        y yVarG;
        a0 a0VarO;
        y yVarJ;
        com.squareup.okhttp.internal.http.q qVar;
        z zVarF = yVar.f();
        if (zVarF != null) {
            y.b bVarN = yVar.n();
            u uVarB = zVarF.b();
            if (uVarB != null) {
                bVarN.m("Content-Type", uVarB.toString());
            }
            long jA = zVarF.a();
            if (jA != -1) {
                bVarN.m("Content-Length", Long.toString(jA));
                bVarN.s("Transfer-Encoding");
            } else {
                bVarN.m("Transfer-Encoding", "chunked");
                bVarN.s("Content-Length");
            }
            yVarG = bVarN.g();
        } else {
            yVarG = yVar;
        }
        this.f94714e = new com.squareup.okhttp.internal.http.h(this.f94710a, yVarG, false, false, z10, null, null, null);
        boolean z11 = false;
        int i10 = 0;
        while (!this.f94712c) {
            try {
                try {
                    try {
                        this.f94714e.C();
                        this.f94714e.v();
                        a0VarO = this.f94714e.o();
                        yVarJ = this.f94714e.j();
                    } catch (IOException e10) {
                        com.squareup.okhttp.internal.http.h hVarZ = this.f94714e.z(e10, null);
                        if (hVarZ == null) {
                            throw e10;
                        }
                        try {
                            this.f94714e = hVarZ;
                        } catch (Throwable th) {
                            th = th;
                            if (z11) {
                            }
                            throw th;
                        }
                    }
                } catch (RequestException e11) {
                    throw e11.a();
                } catch (RouteException e12) {
                    com.squareup.okhttp.internal.http.h hVarX = this.f94714e.x(e12);
                    if (hVarX == null) {
                        throw e12.c();
                    }
                    this.f94714e = hVarX;
                }
                if (yVarJ == null) {
                    if (!z10) {
                        this.f94714e.A();
                    }
                    return a0VarO;
                }
                com.squareup.okhttp.internal.http.q qVarF = this.f94714e.f();
                i10++;
                if (i10 > 20) {
                    qVarF.o();
                    throw new ProtocolException(android.support.v4.media.a.a("Too many follow-up requests: ", i10));
                }
                if (this.f94714e.B(yVarJ.k())) {
                    qVar = qVarF;
                } else {
                    qVarF.o();
                    qVar = null;
                }
                this.f94714e = new com.squareup.okhttp.internal.http.h(this.f94710a, yVarJ, false, false, z10, qVar, null, a0VarO);
            } catch (Throwable th2) {
                th = th2;
                z11 = true;
                if (z11) {
                    this.f94714e.f().o();
                }
                throw th;
            }
        }
        this.f94714e.A();
        throw new IOException("Canceled");
    }

    public boolean j() {
        return this.f94712c;
    }

    public synchronized boolean k() {
        return this.f94711b;
    }

    Object l() {
        return this.f94713d.o();
    }
}
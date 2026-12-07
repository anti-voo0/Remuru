package com.squareup.okhttp.internal.http;

import androidx.camera.camera2.internal.o3;
import androidx.collection.n3;
import com.squareup.okhttp.a0;
import com.squareup.okhttp.b0;
import com.squareup.okhttp.c0;
import com.squareup.okhttp.internal.http.c;
import com.squareup.okhttp.r;
import com.squareup.okhttp.s;
import com.squareup.okhttp.t;
import com.squareup.okhttp.u;
import com.squareup.okhttp.w;
import com.squareup.okhttp.x;
import com.squareup.okhttp.y;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import okio.a1;
import okio.c1;
import okio.f1;
import okio.m0;
import okio.v0;

/* JADX INFO: compiled from: HttpEngine.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f95094r = 20;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final b0 f95095s = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final w f95096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f95097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f95098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j f95099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f95100e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f95101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f95102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y f95103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y f95104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a0 f95105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a0 f95106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private a1 f95107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private okio.m f95108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f95109n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f95110o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.squareup.okhttp.internal.http.b f95111p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.squareup.okhttp.internal.http.c f95112q;

    /* JADX INFO: compiled from: HttpEngine.java */
    static class a extends b0 {
        a() {
        }

        @Override // com.squareup.okhttp.b0
        public long e() {
            return 0L;
        }

        @Override // com.squareup.okhttp.b0
        public u f() {
            return null;
        }

        @Override // com.squareup.okhttp.b0
        public okio.n source() {
            return new okio.l();
        }
    }

    /* JADX INFO: compiled from: HttpEngine.java */
    class b implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f95113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ okio.n f95114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.squareup.okhttp.internal.http.b f95115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ okio.m f95116d;

        b(okio.n nVar, com.squareup.okhttp.internal.http.b bVar, okio.m mVar) {
            this.f95114b = nVar;
            this.f95115c = bVar;
            this.f95116d = mVar;
        }

        @Override // okio.c1
        public long D4(okio.l lVar, long j10) throws IOException {
            try {
                long jD4 = this.f95114b.D4(lVar, j10);
                if (jD4 != -1) {
                    lVar.o(this.f95116d.buffer(), lVar.size() - jD4, jD4);
                    this.f95116d.W2();
                    return jD4;
                }
                if (!this.f95113a) {
                    this.f95113a = true;
                    this.f95116d.close();
                }
                return -1L;
            } catch (IOException e10) {
                if (this.f95113a) {
                    throw e10;
                }
                this.f95113a = true;
                this.f95115c.abort();
                throw e10;
            }
        }

        @Override // okio.c1
        public f1 I() {
            return this.f95114b.I();
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f95113a && !com.squareup.okhttp.internal.j.h(this, 100, TimeUnit.MILLISECONDS)) {
                this.f95113a = true;
                this.f95115c.abort();
            }
            this.f95114b.close();
        }
    }

    /* JADX INFO: compiled from: HttpEngine.java */
    class c implements t.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f95118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y f95119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f95120c;

        c(int i10, y yVar) {
            this.f95118a = i10;
            this.f95119b = yVar;
        }

        @Override // com.squareup.okhttp.t.a
        public com.squareup.okhttp.j A() {
            return h.this.f95097b.c();
        }

        @Override // com.squareup.okhttp.t.a
        public a0 B(y yVar) throws Throwable {
            this.f95120c++;
            if (this.f95118a > 0) {
                t tVar = h.this.f95096a.B().get(this.f95118a - 1);
                com.squareup.okhttp.a aVarA = ((com.squareup.okhttp.internal.io.b) A()).b().a();
                if (!yVar.k().u().equals(aVarA.k()) || yVar.k().H() != aVarA.l()) {
                    throw new IllegalStateException("network interceptor " + tVar + " must retain the same host and port");
                }
                if (this.f95120c > 1) {
                    throw new IllegalStateException("network interceptor " + tVar + " must call proceed() exactly once");
                }
            }
            if (this.f95118a < h.this.f95096a.B().size()) {
                h hVar = h.this;
                c cVar = hVar.new c(this.f95118a + 1, yVar);
                t tVar2 = hVar.f95096a.B().get(this.f95118a);
                a0 a0VarA = tVar2.a(cVar);
                if (cVar.f95120c != 1) {
                    throw new IllegalStateException("network interceptor " + tVar2 + " must call proceed() exactly once");
                }
                if (a0VarA != null) {
                    return a0VarA;
                }
                throw new NullPointerException("network interceptor " + tVar2 + " returned null");
            }
            h.this.f95099d.f(yVar);
            h.this.f95104i = yVar;
            if (h.this.t(yVar) && yVar.f() != null) {
                okio.m mVarD = m0.d(h.this.f95099d.e(yVar, yVar.f().a()));
                yVar.f().h(mVarD);
                ((v0) mVarD).close();
            }
            a0 a0VarU = h.this.u();
            int iO = a0VarU.o();
            if ((iO != 204 && iO != 205) || a0VarU.k().e() <= 0) {
                return a0VarU;
            }
            StringBuilder sbA = o3.a("HTTP ", iO, " had non-zero Content-Length: ");
            sbA.append(a0VarU.k().e());
            throw new ProtocolException(sbA.toString());
        }

        @Override // com.squareup.okhttp.t.a
        public y z() {
            return this.f95119b;
        }
    }

    public h(w wVar, y yVar, boolean z10, boolean z11, boolean z12, q qVar, n nVar, a0 a0Var) {
        this.f95096a = wVar;
        this.f95103h = yVar;
        this.f95102g = z10;
        this.f95109n = z11;
        this.f95110o = z12;
        this.f95097b = qVar == null ? new q(wVar.h(), i(wVar, yVar)) : qVar;
        this.f95107l = nVar;
        this.f95098c = a0Var;
    }

    private static a0 D(a0 a0Var) {
        if (a0Var == null || a0Var.k() == null) {
            return a0Var;
        }
        a0.b bVarY = a0Var.y();
        bVarY.l(null);
        return bVarY.m();
    }

    private a0 E(a0 a0Var) throws IOException {
        if (!this.f95101f || !"gzip".equalsIgnoreCase(this.f95106k.r("Content-Encoding", null)) || a0Var.k() == null) {
            return a0Var;
        }
        okio.b0 b0Var = new okio.b0(a0Var.k().source());
        r.b bVarF = a0Var.s().f();
        bVarF.i("Content-Encoding");
        bVarF.i("Content-Length");
        r rVarF = bVarF.f();
        a0.b bVarY = a0Var.y();
        bVarY.t(rVarF);
        bVarY.l(new l(rVarF, m0.e(b0Var)));
        return bVarY.m();
    }

    private static boolean F(a0 a0Var, a0 a0Var2) {
        Date dateC;
        if (a0Var2.o() == 304) {
            return true;
        }
        Date dateC2 = a0Var.s().c("Last-Modified");
        return (dateC2 == null || (dateC = a0Var2.s().c("Last-Modified")) == null || dateC.getTime() >= dateC2.getTime()) ? false : true;
    }

    private a0 d(com.squareup.okhttp.internal.http.b bVar, a0 a0Var) throws IOException {
        a1 a1VarA;
        if (bVar == null || (a1VarA = bVar.a()) == null) {
            return a0Var;
        }
        b bVar2 = new b(a0Var.k().source(), bVar, m0.d(a1VarA));
        a0.b bVarY = a0Var.y();
        bVarY.l(new l(a0Var.s(), m0.e(bVar2)));
        return bVarY.m();
    }

    private static r g(r rVar, r rVar2) throws IOException {
        r.b bVar = new r.b();
        int i10 = rVar.i();
        for (int i11 = 0; i11 < i10; i11++) {
            String strD = rVar.d(i11);
            String strK = rVar.k(i11);
            if ((!"Warning".equalsIgnoreCase(strD) || !strK.startsWith("1")) && (!k.h(strD) || rVar2.a(strD) == null)) {
                bVar.c(strD, strK);
            }
        }
        int i12 = rVar2.i();
        for (int i13 = 0; i13 < i12; i13++) {
            String strD2 = rVar2.d(i13);
            if (!"Content-Length".equalsIgnoreCase(strD2) && k.h(strD2)) {
                bVar.c(strD2, rVar2.k(i13));
            }
        }
        return bVar.f();
    }

    private j h() throws RouteException, RequestException, IOException {
        return this.f95097b.k(this.f95096a.g(), this.f95096a.t(), this.f95096a.x(), this.f95096a.u(), !this.f95104i.m().equals("GET"));
    }

    private static com.squareup.okhttp.a i(w wVar, y yVar) {
        SSLSocketFactory sSLSocketFactoryW;
        HostnameVerifier hostnameVerifierP;
        com.squareup.okhttp.g gVarF;
        if (yVar.l()) {
            sSLSocketFactoryW = wVar.w();
            hostnameVerifierP = wVar.p();
            gVarF = wVar.f();
        } else {
            sSLSocketFactoryW = null;
            hostnameVerifierP = null;
            gVarF = null;
        }
        return new com.squareup.okhttp.a(yVar.k().u(), yVar.k().H(), wVar.m(), wVar.v(), sSLSocketFactoryW, hostnameVerifierP, gVarF, wVar.d(), wVar.r(), wVar.q(), wVar.i(), wVar.s());
    }

    public static boolean p(a0 a0Var) {
        if (a0Var.B().m().equals("HEAD")) {
            return false;
        }
        int iO = a0Var.o();
        return (((iO >= 100 && iO < 200) || iO == 204 || iO == 304) && k.e(a0Var) == -1 && !"chunked".equalsIgnoreCase(a0Var.r("Transfer-Encoding", null))) ? false : true;
    }

    private void r() throws IOException {
        com.squareup.okhttp.internal.e eVarJ = com.squareup.okhttp.internal.d.f94785b.j(this.f95096a);
        if (eVarJ == null) {
            return;
        }
        if (com.squareup.okhttp.internal.http.c.a(this.f95106k, this.f95104i)) {
            this.f95111p = eVarJ.a(D(this.f95106k));
        } else if (i.a(this.f95104i.m())) {
            try {
                eVarJ.b(this.f95104i);
            } catch (IOException unused) {
            }
        }
    }

    private y s(y yVar) throws IOException {
        y.b bVarN = yVar.n();
        if (yVar.h("Host") == null) {
            bVarN.m("Host", com.squareup.okhttp.internal.j.j(yVar.k()));
        }
        if (yVar.h("Connection") == null) {
            bVarN.m("Connection", "Keep-Alive");
        }
        if (yVar.h("Accept-Encoding") == null) {
            this.f95101f = true;
            bVarN.m("Accept-Encoding", "gzip");
        }
        CookieHandler cookieHandlerJ = this.f95096a.j();
        if (cookieHandlerJ != null) {
            k.a(bVarN, cookieHandlerJ.get(yVar.p(), k.l(bVarN.g().i(), null)));
        }
        if (yVar.h("User-Agent") == null) {
            bVarN.m("User-Agent", "okhttp/2.7.2");
        }
        return bVarN.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public a0 u() throws IOException {
        this.f95099d.a();
        a0 a0VarM = this.f95099d.c().z(this.f95104i).r(this.f95097b.c().a()).s(k.f95125c, Long.toString(this.f95100e)).s(k.f95126d, Long.toString(System.currentTimeMillis())).m();
        if (!this.f95110o) {
            a0.b bVarY = a0VarM.y();
            bVarY.l(this.f95099d.g(a0VarM));
            a0VarM = bVarY.m();
        }
        if (!"close".equalsIgnoreCase(a0VarM.B().h("Connection")) && !"close".equalsIgnoreCase(a0VarM.r("Connection", null))) {
            return a0VarM;
        }
        this.f95097b.l();
        return a0VarM;
    }

    public void A() throws IOException {
        this.f95097b.o();
    }

    public boolean B(s sVar) {
        s sVarK = this.f95103h.k();
        return sVarK.u().equals(sVar.u()) && sVarK.H() == sVar.H() && sVarK.R().equals(sVar.R());
    }

    public void C() throws RouteException, IOException, RequestException {
        if (this.f95112q != null) {
            return;
        }
        if (this.f95099d != null) {
            throw new IllegalStateException();
        }
        y yVarS = s(this.f95103h);
        com.squareup.okhttp.internal.e eVarJ = com.squareup.okhttp.internal.d.f94785b.j(this.f95096a);
        a0 a0VarC = eVarJ != null ? eVarJ.c(yVarS) : null;
        com.squareup.okhttp.internal.http.c cVarC = new c.b(System.currentTimeMillis(), yVarS, a0VarC).c();
        this.f95112q = cVarC;
        this.f95104i = cVarC.f95028a;
        this.f95105j = cVarC.f95029b;
        if (eVarJ != null) {
            eVarJ.f(cVarC);
        }
        if (a0VarC != null && this.f95105j == null) {
            com.squareup.okhttp.internal.j.c(a0VarC.k());
        }
        if (this.f95104i == null) {
            a0 a0Var = this.f95105j;
            if (a0Var != null) {
                a0.b bVarY = a0Var.y();
                bVarY.z(this.f95103h);
                bVarY.w(D(this.f95098c));
                bVarY.n(D(this.f95105j));
                this.f95106k = bVarY.m();
            } else {
                a0.b bVar = new a0.b();
                bVar.z(this.f95103h);
                bVar.w(D(this.f95098c));
                bVar.x(x.HTTP_1_1);
                bVar.q(504);
                bVar.u("Unsatisfiable Request (only-if-cached)");
                bVar.l(f95095s);
                this.f95106k = bVar.m();
            }
            this.f95106k = E(this.f95106k);
            return;
        }
        j jVarH = h();
        this.f95099d = jVarH;
        jVarH.d(this);
        if (this.f95109n && t(this.f95104i) && this.f95107l == null) {
            long jD = k.d(yVarS);
            if (!this.f95102g) {
                this.f95099d.f(this.f95104i);
                this.f95107l = this.f95099d.e(this.f95104i, jD);
            } else {
                if (jD > n3.f6103c) {
                    throw new IllegalStateException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2 GiB.");
                }
                if (jD == -1) {
                    this.f95107l = new n();
                } else {
                    this.f95099d.f(this.f95104i);
                    this.f95107l = new n((int) jD);
                }
            }
        }
    }

    public void G() {
        if (this.f95100e != -1) {
            throw new IllegalStateException();
        }
        this.f95100e = System.currentTimeMillis();
    }

    public void e() {
        this.f95097b.b();
    }

    public q f() {
        okio.m mVar = this.f95108m;
        if (mVar != null) {
            com.squareup.okhttp.internal.j.c(mVar);
        } else {
            a1 a1Var = this.f95107l;
            if (a1Var != null) {
                com.squareup.okhttp.internal.j.c(a1Var);
            }
        }
        a0 a0Var = this.f95106k;
        if (a0Var != null) {
            com.squareup.okhttp.internal.j.c(a0Var.k());
        } else {
            this.f95097b.d();
        }
        return this.f95097b;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y j() throws IOException {
        String strR;
        s sVarQ;
        if (this.f95106k == null) {
            throw new IllegalStateException();
        }
        com.squareup.okhttp.internal.io.b bVarC = this.f95097b.c();
        c0 c0VarB = bVarC != null ? bVarC.b() : null;
        Proxy proxyB = c0VarB != null ? c0VarB.b() : this.f95096a.r();
        int iO = this.f95106k.o();
        String strM = this.f95103h.m();
        if (iO != 307 && iO != 308) {
            if (iO != 401) {
                if (iO != 407) {
                    switch (iO) {
                        case 300:
                        case 301:
                        case 302:
                        case 303:
                        default:
                            return null;
                    }
                } else if (proxyB.type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
            }
            return k.j(this.f95096a.d(), this.f95106k, proxyB);
        }
        if (strM.equals("GET") || strM.equals("HEAD")) {
            if (this.f95096a.n() && (strR = this.f95106k.r("Location", null)) != null && (sVarQ = this.f95103h.k().Q(strR)) != null && (sVarQ.R().equals(this.f95103h.k().R()) || this.f95096a.o())) {
                y.b bVarN = this.f95103h.n();
                if (i.b(strM)) {
                    if (strM.equals("PROPFIND")) {
                        bVarN.o(strM, null);
                    } else {
                        bVarN.o("GET", null);
                    }
                    bVarN.s("Transfer-Encoding");
                    bVarN.s("Content-Length");
                    bVarN.s("Content-Type");
                }
                if (!B(sVarQ)) {
                    bVarN.s("Authorization");
                }
                bVarN.u(sVarQ);
                return bVarN.g();
            }
        }
        return null;
    }

    public okio.m k() {
        okio.m mVar = this.f95108m;
        if (mVar != null) {
            return mVar;
        }
        a1 a1VarN = n();
        if (a1VarN == null) {
            return null;
        }
        okio.m mVarD = m0.d(a1VarN);
        this.f95108m = mVarD;
        return mVarD;
    }

    public com.squareup.okhttp.j l() {
        return this.f95097b.c();
    }

    public y m() {
        return this.f95103h;
    }

    public a1 n() {
        if (this.f95112q != null) {
            return this.f95107l;
        }
        throw new IllegalStateException();
    }

    public a0 o() {
        a0 a0Var = this.f95106k;
        if (a0Var != null) {
            return a0Var;
        }
        throw new IllegalStateException();
    }

    public boolean q() {
        return this.f95106k != null;
    }

    boolean t(y yVar) {
        return i.b(yVar.m());
    }

    public void v() throws Throwable {
        a0 a0VarU;
        if (this.f95106k != null) {
            return;
        }
        y yVar = this.f95104i;
        if (yVar == null && this.f95105j == null) {
            throw new IllegalStateException("call sendRequest() first!");
        }
        if (yVar == null) {
            return;
        }
        if (this.f95110o) {
            this.f95099d.f(yVar);
            a0VarU = u();
        } else if (this.f95109n) {
            okio.m mVar = this.f95108m;
            if (mVar != null && mVar.buffer().size() > 0) {
                this.f95108m.L2();
            }
            if (this.f95100e == -1) {
                if (k.d(this.f95104i) == -1) {
                    a1 a1Var = this.f95107l;
                    if (a1Var instanceof n) {
                        long jA = ((n) a1Var).a();
                        y.b bVarN = this.f95104i.n();
                        bVarN.m("Content-Length", Long.toString(jA));
                        this.f95104i = bVarN.g();
                    }
                }
                this.f95099d.f(this.f95104i);
            }
            a1 a1Var2 = this.f95107l;
            if (a1Var2 != null) {
                okio.m mVar2 = this.f95108m;
                if (mVar2 != null) {
                    mVar2.close();
                } else {
                    a1Var2.close();
                }
                a1 a1Var3 = this.f95107l;
                if (a1Var3 instanceof n) {
                    this.f95099d.b((n) a1Var3);
                }
            }
            a0VarU = u();
        } else {
            a0VarU = new c(0, yVar).B(yVar);
        }
        w(a0VarU.s());
        a0 a0Var = this.f95105j;
        if (a0Var != null) {
            if (F(a0Var, a0VarU)) {
                a0.b bVarY = this.f95105j.y();
                bVarY.z(this.f95103h);
                bVarY.w(D(this.f95098c));
                bVarY.t(g(this.f95105j.s(), a0VarU.s()));
                bVarY.n(D(this.f95105j));
                bVarY.v(D(a0VarU));
                this.f95106k = bVarY.m();
                a0VarU.k().close();
                A();
                com.squareup.okhttp.internal.e eVarJ = com.squareup.okhttp.internal.d.f94785b.j(this.f95096a);
                eVarJ.e();
                eVarJ.d(this.f95105j, D(this.f95106k));
                this.f95106k = E(this.f95106k);
                return;
            }
            com.squareup.okhttp.internal.j.c(this.f95105j.k());
        }
        a0.b bVarY2 = a0VarU.y();
        bVarY2.z(this.f95103h);
        bVarY2.w(D(this.f95098c));
        bVarY2.n(D(this.f95105j));
        bVarY2.v(D(a0VarU));
        a0 a0VarM = bVarY2.m();
        this.f95106k = a0VarM;
        if (p(a0VarM)) {
            r();
            this.f95106k = E(d(this.f95111p, this.f95106k));
        }
    }

    public void w(r rVar) throws IOException {
        CookieHandler cookieHandlerJ = this.f95096a.j();
        if (cookieHandlerJ != null) {
            cookieHandlerJ.put(this.f95103h.p(), k.l(rVar, null));
        }
    }

    public h x(RouteException routeException) {
        if (!this.f95097b.m(routeException) || !this.f95096a.u()) {
            return null;
        }
        return new h(this.f95096a, this.f95103h, this.f95102g, this.f95109n, this.f95110o, f(), (n) this.f95107l, this.f95098c);
    }

    public h y(IOException iOException) {
        return z(iOException, this.f95107l);
    }

    public h z(IOException iOException, a1 a1Var) {
        if (!this.f95097b.n(iOException, a1Var) || !this.f95096a.u()) {
            return null;
        }
        return new h(this.f95096a, this.f95103h, this.f95102g, this.f95109n, this.f95110o, f(), (n) a1Var, this.f95098c);
    }
}
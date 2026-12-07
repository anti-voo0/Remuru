package com.squareup.okhttp.internal.io;

import com.squareup.okhttp.a0;
import com.squareup.okhttp.c0;
import com.squareup.okhttp.g;
import com.squareup.okhttp.internal.framed.d;
import com.squareup.okhttp.internal.h;
import com.squareup.okhttp.internal.http.RouteException;
import com.squareup.okhttp.internal.http.e;
import com.squareup.okhttp.internal.http.k;
import com.squareup.okhttp.j;
import com.squareup.okhttp.l;
import com.squareup.okhttp.q;
import com.squareup.okhttp.s;
import com.squareup.okhttp.x;
import com.squareup.okhttp.y;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import okio.c1;
import okio.m;
import okio.m0;
import okio.n;

/* JADX INFO: compiled from: RealConnection.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0 f95158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Socket f95159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Socket f95160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private q f95161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private x f95162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile d f95163f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f95164g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public n f95165h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f95166i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f95168k;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<Reference<com.squareup.okhttp.internal.http.q>> f95167j = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f95169l = Long.MAX_VALUE;

    public b(c0 c0Var) {
        this.f95158a = c0Var;
    }

    private void g(int i10, int i11, int i12, com.squareup.okhttp.internal.a aVar) throws Throwable {
        this.f95159b.setSoTimeout(i11);
        try {
            h.f().d(this.f95159b, this.f95158a.c(), i10);
            this.f95165h = m0.e(m0.v(this.f95159b));
            this.f95166i = m0.d(m0.q(this.f95159b));
            if (this.f95158a.a().j() != null) {
                h(i11, i12, aVar);
            } else {
                this.f95162e = x.HTTP_1_1;
                this.f95160c = this.f95159b;
            }
            x xVar = this.f95162e;
            if (xVar == x.SPDY_3 || xVar == x.HTTP_2) {
                this.f95160c.setSoTimeout(0);
                d.h hVar = new d.h(true);
                hVar.n(this.f95160c, this.f95158a.a().m().u(), this.f95165h, this.f95166i);
                hVar.k(this.f95162e);
                d dVarI = hVar.i();
                dVarI.l0();
                this.f95163f = dVarI;
            }
        } catch (ConnectException unused) {
            throw new ConnectException("Failed to connect to " + this.f95158a.c());
        }
    }

    private void h(int i10, int i11, com.squareup.okhttp.internal.a aVar) throws Throwable {
        SSLSocket sSLSocket;
        if (this.f95158a.d()) {
            i(i10, i11);
        }
        com.squareup.okhttp.a aVarA = this.f95158a.a();
        SSLSocket sSLSocket2 = null;
        try {
            try {
                sSLSocket = (SSLSocket) aVarA.j().createSocket(this.f95159b, aVarA.k(), aVarA.l(), true);
            } catch (AssertionError e10) {
                e = e10;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            l lVarA = aVar.a(sSLSocket);
            if (lVarA.k()) {
                h.f().c(sSLSocket, aVarA.k(), aVarA.f());
            }
            sSLSocket.startHandshake();
            q qVarC = q.c(sSLSocket.getSession());
            if (aVarA.e().verify(aVarA.k(), sSLSocket.getSession())) {
                aVarA.b().a(aVarA.k(), qVarC.f());
                String strH = lVarA.k() ? h.f().h(sSLSocket) : null;
                this.f95160c = sSLSocket;
                this.f95165h = m0.e(m0.v(sSLSocket));
                this.f95166i = m0.d(m0.q(this.f95160c));
                this.f95161d = qVarC;
                this.f95162e = strH != null ? x.a(strH) : x.HTTP_1_1;
                h.f().a(sSLSocket);
                return;
            }
            X509Certificate x509Certificate = (X509Certificate) qVarC.f().get(0);
            throw new SSLPeerUnverifiedException("Hostname " + aVarA.k() + " not verified:\n    certificate: " + g.d(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + com.squareup.okhttp.internal.tls.b.a(x509Certificate));
        } catch (AssertionError e11) {
            e = e11;
            if (!com.squareup.okhttp.internal.j.p(e)) {
                throw e;
            }
            throw new IOException(e);
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                h.f().a(sSLSocket2);
            }
            com.squareup.okhttp.internal.j.e(sSLSocket2);
            throw th;
        }
    }

    private void i(int i10, int i11) throws IOException {
        y yVarJ = j();
        s sVarK = yVarJ.k();
        String str = "CONNECT " + sVarK.u() + ":" + sVarK.H() + " HTTP/1.1";
        do {
            n nVar = this.f95165h;
            e eVar = new e(null, nVar, this.f95166i);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            nVar.I().k(i10, timeUnit);
            this.f95166i.I().k(i11, timeUnit);
            eVar.x(yVarJ.i(), str);
            eVar.a();
            a0.b bVarW = eVar.w();
            bVarW.z(yVarJ);
            a0 a0VarM = bVarW.m();
            long jE = k.e(a0VarM);
            if (jE == -1) {
                jE = 0;
            }
            c1 c1VarT = eVar.t(jE);
            com.squareup.okhttp.internal.j.t(c1VarT, Integer.MAX_VALUE, timeUnit);
            c1VarT.close();
            int iO = a0VarM.o();
            if (iO == 200) {
                if (!this.f95165h.buffer().c4() || !this.f95166i.buffer().c4()) {
                    throw new IOException("TLS tunnel buffered too many bytes!");
                }
                return;
            } else {
                if (iO != 407) {
                    throw new IOException("Unexpected response code for CONNECT: " + a0VarM.o());
                }
                yVarJ = k.j(this.f95158a.a().a(), a0VarM, this.f95158a.b());
            }
        } while (yVarJ != null);
        throw new IOException("Failed to authenticate with proxy");
    }

    private y j() throws IOException {
        y.b bVar = new y.b();
        bVar.u(this.f95158a.a().m());
        bVar.m("Host", com.squareup.okhttp.internal.j.j(this.f95158a.a().m()));
        bVar.m("Proxy-Connection", "Keep-Alive");
        bVar.m("User-Agent", "okhttp/2.7.2");
        return bVar.g();
    }

    @Override // com.squareup.okhttp.j
    public q a() {
        return this.f95161d;
    }

    @Override // com.squareup.okhttp.j
    public c0 b() {
        return this.f95158a;
    }

    @Override // com.squareup.okhttp.j
    public Socket c() {
        return this.f95160c;
    }

    public int d() {
        d dVar = this.f95163f;
        if (dVar != null) {
            return dVar.R();
        }
        return 1;
    }

    public void e() {
        com.squareup.okhttp.internal.j.e(this.f95159b);
    }

    public void f(int i10, int i11, int i12, List<l> list, boolean z10) throws RouteException {
        if (this.f95162e != null) {
            throw new IllegalStateException("already connected");
        }
        com.squareup.okhttp.internal.a aVar = new com.squareup.okhttp.internal.a(list);
        Proxy proxyB = this.f95158a.b();
        com.squareup.okhttp.a aVarA = this.f95158a.a();
        if (this.f95158a.a().j() == null && !list.contains(l.f95199h)) {
            throw new RouteException(new UnknownServiceException("CLEARTEXT communication not supported: " + list));
        }
        RouteException routeException = null;
        while (this.f95162e == null) {
            try {
                this.f95159b = (proxyB.type() == Proxy.Type.DIRECT || proxyB.type() == Proxy.Type.HTTP) ? aVarA.i().createSocket() : new Socket(proxyB);
                g(i10, i11, i12, aVar);
            } catch (IOException e10) {
                com.squareup.okhttp.internal.j.e(this.f95160c);
                com.squareup.okhttp.internal.j.e(this.f95159b);
                this.f95160c = null;
                this.f95159b = null;
                this.f95165h = null;
                this.f95166i = null;
                this.f95161d = null;
                this.f95162e = null;
                if (routeException == null) {
                    routeException = new RouteException(e10);
                } else {
                    routeException.a(e10);
                }
                if (!z10) {
                    throw routeException;
                }
                if (!aVar.b(e10)) {
                    throw routeException;
                }
            }
        }
    }

    @Override // com.squareup.okhttp.j
    public x getProtocol() {
        x xVar = this.f95162e;
        return xVar != null ? xVar : x.HTTP_1_1;
    }

    boolean k() {
        return this.f95162e != null;
    }

    public boolean l(boolean z10) {
        if (this.f95160c.isClosed() || this.f95160c.isInputShutdown() || this.f95160c.isOutputShutdown()) {
            return false;
        }
        if (this.f95163f == null && z10) {
            try {
                int soTimeout = this.f95160c.getSoTimeout();
                try {
                    this.f95160c.setSoTimeout(1);
                    return !this.f95165h.c4();
                } finally {
                    this.f95160c.setSoTimeout(soTimeout);
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public boolean m() {
        return this.f95163f != null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Connection{");
        sb2.append(this.f95158a.a().m().u());
        sb2.append(":");
        sb2.append(this.f95158a.a().m().H());
        sb2.append(", proxy=");
        sb2.append(this.f95158a.b());
        sb2.append(" hostAddress=");
        sb2.append(this.f95158a.c());
        sb2.append(" cipherSuite=");
        q qVar = this.f95161d;
        sb2.append(qVar != null ? qVar.a() : "none");
        sb2.append(" protocol=");
        sb2.append(this.f95162e);
        sb2.append('}');
        return sb2.toString();
    }
}
package okhttp3.internal.http;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.h0;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.v;
import okhttp3.w;
import qd.l;

/* JADX INFO: compiled from: RetryAndFollowUpInterceptor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u0007\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0007\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010%¨\u0006&"}, d2 = {"Lokhttp3/internal/http/j;", "Lokhttp3/w;", "Lokhttp3/b0;", "client", "<init>", "(Lokhttp3/b0;)V", "Ljava/io/IOException;", "e", "Lokhttp3/internal/connection/e;", "call", "Lokhttp3/d0;", "userRequest", "", "requestSendStarted", "(Ljava/io/IOException;Lokhttp3/internal/connection/e;Lokhttp3/d0;Z)Z", "f", "(Ljava/io/IOException;Lokhttp3/d0;)Z", "d", "(Ljava/io/IOException;Z)Z", "Lokhttp3/f0;", "userResponse", "Lokhttp3/internal/connection/c;", "exchange", "c", "(Lokhttp3/f0;Lokhttp3/internal/connection/c;)Lokhttp3/d0;", "", "method", "b", "(Lokhttp3/f0;Ljava/lang/String;)Lokhttp3/d0;", "", "defaultDelay", "g", "(Lokhttp3/f0;I)I", "Lokhttp3/w$a;", "chain", "a", "(Lokhttp3/w$a;)Lokhttp3/f0;", "Lokhttp3/b0;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class j implements w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final a f115094c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f115095d = 20;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final b0 f115096b;

    /* JADX INFO: compiled from: RetryAndFollowUpInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/http/j$a;", "", "<init>", "()V", "", "MAX_FOLLOW_UPS", "I", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public j(@l b0 client) {
        Intrinsics.p(client, "client");
        this.f115096b = client;
    }

    private final d0 b(f0 f0Var, String str) {
        String strH;
        v vVarW;
        if (!this.f115096b.U() || (strH = f0.H(f0Var, "Location", null, 2, null)) == null || (vVarW = f0Var.a0().q().W(strH)) == null || (!Intrinsics.g(vVarW.X(), f0Var.a0().q().X()) && !this.f115096b.V())) {
            return null;
        }
        d0 d0VarA0 = f0Var.a0();
        d0VarA0.getClass();
        d0.a aVar = new d0.a(d0VarA0);
        if (f.b(str)) {
            int iY = f0Var.y();
            f fVar = f.f115080a;
            boolean z10 = fVar.d(str) || iY == 308 || iY == 307;
            if (!fVar.c(str) || iY == 308 || iY == 307) {
                aVar.p(str, z10 ? f0Var.a0().f() : null);
            } else {
                aVar.p("GET", null);
            }
            if (!z10) {
                aVar.t("Transfer-Encoding");
                aVar.t("Content-Length");
                aVar.t("Content-Type");
            }
        }
        if (!gc.f.l(f0Var.a0().q(), vVarW)) {
            aVar.t("Authorization");
        }
        aVar.D(vVarW);
        return aVar.b();
    }

    private final d0 c(f0 f0Var, okhttp3.internal.connection.c cVar) throws IOException {
        okhttp3.internal.connection.f fVarH;
        h0 h0VarA = (cVar == null || (fVarH = cVar.h()) == null) ? null : fVarH.a();
        int iY = f0Var.y();
        String strM = f0Var.a0().m();
        if (iY != 307 && iY != 308) {
            if (iY == 401) {
                return this.f115096b.H().a(h0VarA, f0Var);
            }
            if (iY == 421) {
                f0Var.a0().f();
                if (cVar != null && cVar.l()) {
                    cVar.h().C();
                    return f0Var.a0();
                }
            } else if (iY == 503) {
                f0 f0VarV = f0Var.V();
                if ((f0VarV == null || f0VarV.y() != 503) && g(f0Var, Integer.MAX_VALUE) == 0) {
                    return f0Var.a0();
                }
            } else {
                if (iY == 407) {
                    Intrinsics.m(h0VarA);
                    if (h0VarA.e().type() == Proxy.Type.HTTP) {
                        return this.f115096b.f0().a(h0VarA, f0Var);
                    }
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                if (iY != 408) {
                    switch (iY) {
                    }
                } else if (this.f115096b.i0()) {
                    f0Var.a0().f();
                    f0 f0VarV2 = f0Var.V();
                    if ((f0VarV2 == null || f0VarV2.y() != 408) && g(f0Var, 0) <= 0) {
                        return f0Var.a0();
                    }
                }
            }
            return null;
        }
        return b(f0Var, strM);
    }

    private final boolean d(IOException iOException, boolean z10) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z10 : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final boolean e(IOException iOException, okhttp3.internal.connection.e eVar, d0 d0Var, boolean z10) {
        if (this.f115096b.i0()) {
            return !(z10 && f(iOException, d0Var)) && d(iOException, z10) && eVar.w();
        }
        return false;
    }

    private final boolean f(IOException iOException, d0 d0Var) {
        d0Var.f();
        return iOException instanceof FileNotFoundException;
    }

    private final int g(f0 f0Var, int i10) {
        String strH = f0.H(f0Var, "Retry-After", null, 2, null);
        if (strH == null) {
            return i10;
        }
        if (!new Regex("\\d+").m(strH)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strH);
        Intrinsics.o(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // okhttp3.w
    @l
    public f0 a(@l w.a chain) throws IOException {
        okhttp3.internal.connection.c cVarO;
        d0 d0VarC;
        Intrinsics.p(chain, "chain");
        g gVar = (g) chain;
        d0 d0VarN = gVar.n();
        okhttp3.internal.connection.e eVarJ = gVar.j();
        List listJ4 = EmptyList.f107855a;
        boolean z10 = true;
        int i10 = 0;
        f0 f0Var = null;
        while (true) {
            eVarJ.h(d0VarN, z10);
            try {
                if (eVarJ.g1()) {
                    throw new IOException("Canceled");
                }
                try {
                    try {
                        f0 f0VarC = gVar.c(d0VarN);
                        if (f0Var != null) {
                            f0.a aVar = new f0.a(f0VarC);
                            f0.a aVar2 = new f0.a(f0Var);
                            aVar2.b(null);
                            aVar.A(aVar2.c());
                            f0VarC = aVar.c();
                        }
                        f0Var = f0VarC;
                        cVarO = eVarJ.o();
                        d0VarC = c(f0Var, cVarO);
                    } catch (IOException e10) {
                        if (!e(e10, eVarJ, d0VarN, !(e10 instanceof ConnectionShutdownException))) {
                            gc.f.o0(e10, listJ4);
                            throw e10;
                        }
                        listJ4 = CollectionsKt.J4(listJ4, e10);
                        eVarJ.i(true);
                        z10 = false;
                    }
                } catch (RouteException e11) {
                    if (!e(e11.c(), eVarJ, d0VarN, false)) {
                        IOException iOExceptionB = e11.b();
                        gc.f.o0(iOExceptionB, listJ4);
                        throw iOExceptionB;
                    }
                    listJ4 = CollectionsKt.J4(listJ4, e11.b());
                    eVarJ.i(true);
                    z10 = false;
                }
                if (d0VarC == null) {
                    if (cVarO != null && cVarO.m()) {
                        eVarJ.A();
                    }
                    eVarJ.i(false);
                    return f0Var;
                }
                g0 g0VarT = f0Var.t();
                if (g0VarT != null) {
                    gc.f.o(g0VarT);
                }
                i10++;
                if (i10 > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + i10);
                }
                eVarJ.i(true);
                d0VarN = d0VarC;
                z10 = true;
            } catch (Throwable th) {
                eVarJ.i(true);
                throw th;
            }
        }
    }
}
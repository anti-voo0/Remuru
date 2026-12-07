package okhttp3.internal.connection;

import java.io.IOException;
import java.net.Socket;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.b0;
import okhttp3.h0;
import okhttp3.internal.connection.i;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.r;
import okhttp3.v;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ExchangeFinder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ?\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u0017\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\u0015\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010$\u001a\u00020\u0011¢\u0006\u0004\b$\u0010(J\u0015\u0010+\u001a\u00020\u00112\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010-R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010.\u001a\u0004\b/\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00102R\u0018\u00105\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00104R\u0018\u00108\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00107R\u0016\u0010:\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u00109R\u0016\u0010;\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00109R\u0016\u0010=\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00109R\u0018\u0010@\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lokhttp3/internal/connection/d;", "", "Lokhttp3/internal/connection/g;", "connectionPool", "Lokhttp3/a;", "address", "Lokhttp3/internal/connection/e;", "call", "Lokhttp3/r;", "eventListener", "<init>", "(Lokhttp3/internal/connection/g;Lokhttp3/a;Lokhttp3/internal/connection/e;Lokhttp3/r;)V", "", "connectTimeout", "readTimeout", "writeTimeout", "pingIntervalMillis", "", "connectionRetryEnabled", "doExtensiveHealthChecks", "Lokhttp3/internal/connection/f;", "c", "(IIIIZZ)Lokhttp3/internal/connection/f;", "b", "(IIIIZ)Lokhttp3/internal/connection/f;", "Lokhttp3/h0;", "f", "()Lokhttp3/h0;", "Lokhttp3/b0;", "client", "Lokhttp3/internal/http/g;", "chain", "Lokhttp3/internal/http/d;", "a", "(Lokhttp3/b0;Lokhttp3/internal/http/g;)Lokhttp3/internal/http/d;", "Ljava/io/IOException;", "e", "", "h", "(Ljava/io/IOException;)V", "()Z", "Lokhttp3/v;", "url", "g", "(Lokhttp3/v;)Z", "Lokhttp3/internal/connection/g;", "Lokhttp3/a;", "d", "()Lokhttp3/a;", "Lokhttp3/internal/connection/e;", "Lokhttp3/r;", "Lokhttp3/internal/connection/i$b;", "Lokhttp3/internal/connection/i$b;", "routeSelection", "Lokhttp3/internal/connection/i;", "Lokhttp3/internal/connection/i;", "routeSelector", "I", "refusedStreamCount", "connectionShutdownCount", "i", "otherFailureCount", "j", "Lokhttp3/h0;", "nextRouteToTry", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final g f114989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final okhttp3.a f114990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final e f114991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final r f114992d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private i.b f114993e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private i f114994f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f114995g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f114996h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f114997i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @m
    private h0 f114998j;

    public d(@l g connectionPool, @l okhttp3.a address, @l e call, @l r eventListener) {
        Intrinsics.p(connectionPool, "connectionPool");
        Intrinsics.p(address, "address");
        Intrinsics.p(call, "call");
        Intrinsics.p(eventListener, "eventListener");
        this.f114989a = connectionPool;
        this.f114990b = address;
        this.f114991c = call;
        this.f114992d = eventListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final f b(int i10, int i11, int i12, int i13, boolean z10) throws IOException {
        List<h0> listA;
        Socket socketV;
        if (this.f114991c.g1()) {
            throw new IOException("Canceled");
        }
        f fVarK = this.f114991c.k();
        if (fVarK != null) {
            synchronized (fVarK) {
                try {
                    socketV = (fVarK.u() || !g(fVarK.a().d().w())) ? this.f114991c.v() : null;
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f114991c.k() != null) {
                if (socketV == null) {
                    return fVarK;
                }
                throw new IllegalStateException("Check failed.");
            }
            if (socketV != null) {
                gc.f.q(socketV);
            }
            this.f114992d.l(this.f114991c, fVarK);
        }
        this.f114995g = 0;
        this.f114996h = 0;
        this.f114997i = 0;
        if (this.f114989a.a(this.f114990b, this.f114991c, null, false)) {
            f fVarK2 = this.f114991c.k();
            Intrinsics.m(fVarK2);
            this.f114992d.k(this.f114991c, fVarK2);
            return fVarK2;
        }
        h0 h0VarC = this.f114998j;
        try {
            if (h0VarC != null) {
                this.f114998j = null;
            } else {
                i.b bVar = this.f114993e;
                if (bVar == null || !bVar.b()) {
                    i iVar = this.f114994f;
                    if (iVar == null) {
                        iVar = new i(this.f114990b, this.f114991c.j().W(), this.f114991c, this.f114992d);
                        this.f114994f = iVar;
                    }
                    i.b bVarC = iVar.c();
                    this.f114993e = bVarC;
                    listA = bVarC.a();
                    if (this.f114991c.g1()) {
                        throw new IOException("Canceled");
                    }
                    if (this.f114989a.a(this.f114990b, this.f114991c, listA, false)) {
                        f fVarK3 = this.f114991c.k();
                        Intrinsics.m(fVarK3);
                        this.f114992d.k(this.f114991c, fVarK3);
                        return fVarK3;
                    }
                    h0VarC = bVarC.c();
                    f fVar = new f(this.f114989a, h0VarC);
                    this.f114991c.x(fVar);
                    fVar.j(i10, i11, i12, i13, z10, this.f114991c, this.f114992d);
                    this.f114991c.x(null);
                    this.f114991c.j().W().a(fVar.a());
                    if (this.f114989a.a(this.f114990b, this.f114991c, listA, true)) {
                        synchronized (fVar) {
                            this.f114989a.h(fVar);
                            this.f114991c.c(fVar);
                            Unit unit2 = Unit.f107790a;
                        }
                        this.f114992d.k(this.f114991c, fVar);
                        return fVar;
                    }
                    f fVarK4 = this.f114991c.k();
                    Intrinsics.m(fVarK4);
                    this.f114998j = h0VarC;
                    gc.f.q(fVar.c());
                    this.f114992d.k(this.f114991c, fVarK4);
                    return fVarK4;
                }
                i.b bVar2 = this.f114993e;
                Intrinsics.m(bVar2);
                h0VarC = bVar2.c();
            }
            fVar.j(i10, i11, i12, i13, z10, this.f114991c, this.f114992d);
            this.f114991c.x(null);
            this.f114991c.j().W().a(fVar.a());
            if (this.f114989a.a(this.f114990b, this.f114991c, listA, true)) {
            }
        } catch (Throwable th2) {
            this.f114991c.x(null);
            throw th2;
        }
        listA = null;
        f fVar2 = new f(this.f114989a, h0VarC);
        this.f114991c.x(fVar2);
    }

    private final f c(int i10, int i11, int i12, int i13, boolean z10, boolean z11) throws IOException {
        while (true) {
            f fVarB = b(i10, i11, i12, i13, z10);
            boolean z12 = z10;
            int i14 = i13;
            int i15 = i12;
            int i16 = i11;
            int i17 = i10;
            if (fVarB.y(z11)) {
                return fVarB;
            }
            fVarB.D();
            if (this.f114998j == null) {
                i.b bVar = this.f114993e;
                if (bVar != null ? bVar.b() : true) {
                    continue;
                } else {
                    i iVar = this.f114994f;
                    if (!(iVar != null ? iVar.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
            i10 = i17;
            i11 = i16;
            i12 = i15;
            i13 = i14;
            z10 = z12;
        }
    }

    private final h0 f() {
        f fVarK;
        if (this.f114995g > 1 || this.f114996h > 1 || this.f114997i > 0 || (fVarK = this.f114991c.k()) == null) {
            return null;
        }
        synchronized (fVarK) {
            if (fVarK.v() != 0) {
                return null;
            }
            if (gc.f.l(fVarK.a().d().w(), this.f114990b.w())) {
                return fVarK.a();
            }
            return null;
        }
    }

    @l
    public final okhttp3.internal.http.d a(@l b0 client, @l okhttp3.internal.http.g chain) {
        Intrinsics.p(client, "client");
        Intrinsics.p(chain, "chain");
        try {
        } catch (IOException e10) {
            e = e10;
        } catch (RouteException e11) {
            e = e11;
        }
        try {
            return c(chain.k(), chain.m(), chain.o(), client.c0(), client.i0(), !Intrinsics.g(chain.n().m(), "GET")).A(client, chain);
        } catch (IOException e12) {
            e = e12;
            IOException iOException = e;
            h(iOException);
            throw new RouteException(iOException);
        } catch (RouteException e13) {
            e = e13;
            RouteException routeException = e;
            h(routeException.c());
            throw routeException;
        }
    }

    @l
    public final okhttp3.a d() {
        return this.f114990b;
    }

    public final boolean e() {
        i iVar;
        if (this.f114995g == 0 && this.f114996h == 0 && this.f114997i == 0) {
            return false;
        }
        if (this.f114998j != null) {
            return true;
        }
        h0 h0VarF = f();
        if (h0VarF != null) {
            this.f114998j = h0VarF;
            return true;
        }
        i.b bVar = this.f114993e;
        if ((bVar == null || !bVar.b()) && (iVar = this.f114994f) != null) {
            return iVar.a();
        }
        return true;
    }

    public final boolean g(@l v url) {
        Intrinsics.p(url, "url");
        v vVarW = this.f114990b.w();
        return url.N() == vVarW.N() && Intrinsics.g(url.F(), vVarW.F());
    }

    public final void h(@l IOException e10) {
        Intrinsics.p(e10, "e");
        this.f114998j = null;
        if ((e10 instanceof StreamResetException) && ((StreamResetException) e10).f115142a == okhttp3.internal.http2.a.REFUSED_STREAM) {
            this.f114995g++;
        } else if (e10 instanceof ConnectionShutdownException) {
            this.f114996h++;
        } else {
            this.f114997i++;
        }
    }
}
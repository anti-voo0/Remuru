package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.u;
import okio.w0;

/* JADX INFO: compiled from: Response.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00011B}\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0007¢\u0006\u0004\b \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060%2\u0006\u0010$\u001a\u00020\u0006¢\u0006\u0004\b&\u0010'J%\u0010)\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020\u00062\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0007¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\f¢\u0006\u0004\b-\u0010,J\u0015\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u0013¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b1\u00102J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105J\u0011\u00106\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b8\u00107J\u0011\u00109\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b9\u00107J\u0013\u0010;\u001a\b\u0012\u0004\u0012\u00020:0%¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0013H\u0007¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0013H\u0007¢\u0006\u0004\bB\u0010AJ\u000f\u0010D\u001a\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0006H\u0016¢\u0006\u0004\bF\u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b1\u0010G\u001a\u0004\bH\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b>\u0010I\u001a\u0004\bJ\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b8\u0010K\u001a\u0004\bL\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\u001e\u0010M\u001a\u0004\bN\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007¢\u0006\f\n\u0004\b\"\u0010O\u001a\u0004\bP\u0010#R\u0017\u0010\r\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b+\u0010Q\u001a\u0004\bR\u0010,R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007¢\u0006\f\n\u0004\b \u0010S\u001a\u0004\bT\u00102R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\b6\u0010U\u001a\u0004\bV\u00107R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\b9\u0010U\u001a\u0004\bW\u00107R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\bX\u0010U\u001a\u0004\bY\u00107R\u0017\u0010\u0014\u001a\u00020\u00138\u0007¢\u0006\f\n\u0004\b\u001c\u0010Z\u001a\u0004\b[\u0010AR\u0017\u0010\u0015\u001a\u00020\u00138\u0007¢\u0006\f\n\u0004\b\\\u0010Z\u001a\u0004\b]\u0010AR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0001X\u0080\u0004¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0018\u0010d\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0011\u0010h\u001a\u00020e8F¢\u0006\u0006\u001a\u0004\bf\u0010gR\u0011\u0010j\u001a\u00020e8F¢\u0006\u0006\u001a\u0004\bi\u0010gR\u0011\u0010l\u001a\u00020=8G¢\u0006\u0006\u001a\u0004\bk\u0010?¨\u0006m"}, d2 = {"Lokhttp3/f0;", "Ljava/io/Closeable;", "Lokhttp3/d0;", "request", "Lokhttp3/c0;", "protocol", "", "message", "", "code", "Lokhttp3/t;", "handshake", "Lokhttp3/u;", "headers", "Lokhttp3/g0;", "body", "networkResponse", "cacheResponse", "priorResponse", "", "sentRequestAtMillis", "receivedResponseAtMillis", "Lokhttp3/internal/connection/c;", "exchange", "<init>", "(Lokhttp3/d0;Lokhttp3/c0;Ljava/lang/String;ILokhttp3/t;Lokhttp3/u;Lokhttp3/g0;Lokhttp3/f0;Lokhttp3/f0;Lokhttp3/f0;JJLokhttp3/internal/connection/c;)V", "p", "()Lokhttp3/d0;", "k", "()Lokhttp3/c0;", "d", "()I", "g", "()Ljava/lang/String;", "e", "()Lokhttp3/t;", "name", "", "K", "(Ljava/lang/String;)Ljava/util/List;", "defaultValue", "D", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "f", "()Lokhttp3/u;", "c0", "byteCount", "T", "(J)Lokhttp3/g0;", "a", "()Lokhttp3/g0;", "Lokhttp3/f0$a;", "R", "()Lokhttp3/f0$a;", "h", "()Lokhttp3/f0;", "c", "i", "Lokhttp3/h;", "x", "()Ljava/util/List;", "Lokhttp3/d;", "b", "()Lokhttp3/d;", "r", "()J", "o", "", "close", "()V", "toString", "Lokhttp3/d0;", "a0", "Lokhttp3/c0;", "W", "Ljava/lang/String;", "P", "I", "y", "Lokhttp3/t;", "A", "Lokhttp3/u;", "L", "Lokhttp3/g0;", "t", "Lokhttp3/f0;", "Q", "v", "j", "V", "J", "b0", "l", "Z", "m", "Lokhttp3/internal/connection/c;", "z", "()Lokhttp3/internal/connection/c;", "n", "Lokhttp3/d;", "lazyCacheControl", "", "z3", "()Z", "isSuccessful", "N", "isRedirect", "u", "cacheControl", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Response.kt\nokhttp3/Response\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,455:1\n1#2:456\n*E\n"})
public final class f0 implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final d0 f114716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c0 f114717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f114718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f114719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final t f114720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final u f114721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final g0 f114722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final f0 f114723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final f0 f114724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final f0 f114725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f114726k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f114727l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private final okhttp3.internal.connection.c f114728m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private d f114729n;

    public f0(@qd.l d0 request, @qd.l c0 protocol, @qd.l String message, int i10, @qd.m t tVar, @qd.l u headers, @qd.m g0 g0Var, @qd.m f0 f0Var, @qd.m f0 f0Var2, @qd.m f0 f0Var3, long j10, long j11, @qd.m okhttp3.internal.connection.c cVar) {
        Intrinsics.p(request, "request");
        Intrinsics.p(protocol, "protocol");
        Intrinsics.p(message, "message");
        Intrinsics.p(headers, "headers");
        this.f114716a = request;
        this.f114717b = protocol;
        this.f114718c = message;
        this.f114719d = i10;
        this.f114720e = tVar;
        this.f114721f = headers;
        this.f114722g = g0Var;
        this.f114723h = f0Var;
        this.f114724i = f0Var2;
        this.f114725j = f0Var3;
        this.f114726k = j10;
        this.f114727l = j11;
        this.f114728m = cVar;
    }

    public static /* synthetic */ String H(f0 f0Var, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return f0Var.D(str, str2);
    }

    @qd.m
    @JvmName(name = "handshake")
    public final t A() {
        return this.f114720e;
    }

    @qd.m
    @JvmOverloads
    public final String C(@qd.l String name) {
        Intrinsics.p(name, "name");
        return D(name, null);
    }

    @qd.m
    @JvmOverloads
    public final String D(@qd.l String name, @qd.m String str) {
        Intrinsics.p(name, "name");
        String strE = this.f114721f.e(name);
        return strE == null ? str : strE;
    }

    @qd.l
    public final List<String> K(@qd.l String name) {
        Intrinsics.p(name, "name");
        return this.f114721f.t(name);
    }

    @qd.l
    @JvmName(name = "headers")
    public final u L() {
        return this.f114721f;
    }

    public final boolean N() {
        int i10 = this.f114719d;
        if (i10 == 307 || i10 == 308) {
            return true;
        }
        switch (i10) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    @qd.l
    @JvmName(name = "message")
    public final String P() {
        return this.f114718c;
    }

    @qd.m
    @JvmName(name = "networkResponse")
    public final f0 Q() {
        return this.f114723h;
    }

    @qd.l
    public final a R() {
        return new a(this);
    }

    @qd.l
    public final g0 T(long j10) throws IOException {
        g0 g0Var = this.f114722g;
        Intrinsics.m(g0Var);
        okio.n nVarPeek = g0Var.source().peek();
        okio.l lVar = new okio.l();
        w0 w0Var = (w0) nVarPeek;
        w0Var.request(j10);
        lVar.m0(nVarPeek, Math.min(j10, w0Var.f115980b.size()));
        return g0.f114754b.f(lVar, this.f114722g.h(), lVar.size());
    }

    @qd.m
    @JvmName(name = "priorResponse")
    public final f0 V() {
        return this.f114725j;
    }

    @qd.l
    @JvmName(name = "protocol")
    public final c0 W() {
        return this.f114717b;
    }

    @JvmName(name = "receivedResponseAtMillis")
    public final long Z() {
        return this.f114727l;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "body", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_body")
    public final g0 a() {
        return this.f114722g;
    }

    @qd.l
    @JvmName(name = "request")
    public final d0 a0() {
        return this.f114716a;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cacheControl", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_cacheControl")
    public final d b() {
        return u();
    }

    @JvmName(name = "sentRequestAtMillis")
    public final long b0() {
        return this.f114726k;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cacheResponse", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_cacheResponse")
    public final f0 c() {
        return this.f114724i;
    }

    @qd.l
    public final u c0() throws IOException {
        okhttp3.internal.connection.c cVar = this.f114728m;
        if (cVar != null) {
            return cVar.v();
        }
        throw new IllegalStateException("trailers not available");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        g0 g0Var = this.f114722g;
        if (g0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        g0Var.close();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "code", imports = {}))
    @JvmName(name = "-deprecated_code")
    public final int d() {
        return this.f114719d;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "handshake", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_handshake")
    public final t e() {
        return this.f114720e;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "headers", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_headers")
    public final u f() {
        return this.f114721f;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "message", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_message")
    public final String g() {
        return this.f114718c;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "networkResponse", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_networkResponse")
    public final f0 h() {
        return this.f114723h;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "priorResponse", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_priorResponse")
    public final f0 i() {
        return this.f114725j;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "protocol", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_protocol")
    public final c0 k() {
        return this.f114717b;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "receivedResponseAtMillis", imports = {}))
    @JvmName(name = "-deprecated_receivedResponseAtMillis")
    public final long o() {
        return this.f114727l;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "request", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_request")
    public final d0 p() {
        return this.f114716a;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sentRequestAtMillis", imports = {}))
    @JvmName(name = "-deprecated_sentRequestAtMillis")
    public final long r() {
        return this.f114726k;
    }

    @qd.m
    @JvmName(name = "body")
    public final g0 t() {
        return this.f114722g;
    }

    @qd.l
    public String toString() {
        return "Response{protocol=" + this.f114717b + ", code=" + this.f114719d + ", message=" + this.f114718c + ", url=" + this.f114716a.q() + '}';
    }

    @qd.l
    @JvmName(name = "cacheControl")
    public final d u() {
        d dVar = this.f114729n;
        if (dVar != null) {
            return dVar;
        }
        d dVarC = d.f114672n.c(this.f114721f);
        this.f114729n = dVarC;
        return dVarC;
    }

    @qd.m
    @JvmName(name = "cacheResponse")
    public final f0 v() {
        return this.f114724i;
    }

    @qd.l
    public final List<h> x() {
        String str;
        u uVar = this.f114721f;
        int i10 = this.f114719d;
        if (i10 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i10 != 407) {
                return EmptyList.f107855a;
            }
            str = "Proxy-Authenticate";
        }
        return okhttp3.internal.http.e.b(uVar, str);
    }

    @JvmName(name = "code")
    public final int y() {
        return this.f114719d;
    }

    @qd.m
    @JvmName(name = "exchange")
    public final okhttp3.internal.connection.c z() {
        return this.f114728m;
    }

    public final boolean z3() {
        int i10 = this.f114719d;
        return 200 <= i10 && i10 < 300;
    }

    /* JADX INFO: compiled from: Response.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0016\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J!\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010\"J\u0017\u0010$\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u001bJ\u0017\u0010'\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00101\u001a\u00020\u00002\b\u00100\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b1\u0010/J\u0019\u00103\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b3\u0010/J\u0017\u00106\u001a\u00020\u00002\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00002\u0006\u00108\u001a\u000204H\u0016¢\u0006\u0004\b9\u00107J\u0017\u0010<\u001a\u00020\t2\u0006\u0010;\u001a\u00020:H\u0000¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0004H\u0016¢\u0006\u0004\b>\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010\u0016\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010J\u001a\u0004\bK\u0010L\"\u0004\bJ\u0010MR$\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\f\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010&\u001a\u00020X8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R$\u0010*\u001a\u0004\u0018\u00010)8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR$\u0010-\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b_\u0010c\u001a\u0004\bd\u0010?\"\u0004\be\u0010\u0006R$\u00100\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bf\u0010c\u001a\u0004\bf\u0010?\"\u0004\bg\u0010\u0006R$\u00102\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bK\u0010c\u001a\u0004\bh\u0010?\"\u0004\bi\u0010\u0006R\"\u00105\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u00108\u001a\u0002048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010k\u001a\u0004\bp\u0010m\"\u0004\bq\u0010oR$\u0010t\u001a\u0004\u0018\u00010:8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010r\u001a\u0004\bj\u0010s\"\u0004\bk\u0010=¨\u0006u"}, d2 = {"Lokhttp3/f0$a;", "", "<init>", "()V", "Lokhttp3/f0;", "response", "(Lokhttp3/f0;)V", "", "name", "", "f", "(Ljava/lang/String;Lokhttp3/f0;)V", "e", "Lokhttp3/d0;", "request", "E", "(Lokhttp3/d0;)Lokhttp3/f0$a;", "Lokhttp3/c0;", "protocol", "B", "(Lokhttp3/c0;)Lokhttp3/f0$a;", "", "code", "g", "(I)Lokhttp3/f0$a;", "message", "y", "(Ljava/lang/String;)Lokhttp3/f0$a;", "Lokhttp3/t;", "handshake", "u", "(Lokhttp3/t;)Lokhttp3/f0$a;", "value", "v", "(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/f0$a;", "a", "D", "Lokhttp3/u;", "headers", "w", "(Lokhttp3/u;)Lokhttp3/f0$a;", "Lokhttp3/g0;", "body", "b", "(Lokhttp3/g0;)Lokhttp3/f0$a;", "networkResponse", "z", "(Lokhttp3/f0;)Lokhttp3/f0$a;", "cacheResponse", "d", "priorResponse", "A", "", "sentRequestAtMillis", "F", "(J)Lokhttp3/f0$a;", "receivedResponseAtMillis", "C", "Lokhttp3/internal/connection/c;", "deferredTrailers", "x", "(Lokhttp3/internal/connection/c;)V", "c", "()Lokhttp3/f0;", "Lokhttp3/d0;", "s", "()Lokhttp3/d0;", "R", "(Lokhttp3/d0;)V", "Lokhttp3/c0;", "q", "()Lokhttp3/c0;", "P", "(Lokhttp3/c0;)V", "I", "j", "()I", "(I)V", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "M", "(Ljava/lang/String;)V", "Lokhttp3/t;", "l", "()Lokhttp3/t;", "K", "(Lokhttp3/t;)V", "Lokhttp3/u$a;", "Lokhttp3/u$a;", "m", "()Lokhttp3/u$a;", "L", "(Lokhttp3/u$a;)V", "Lokhttp3/g0;", "h", "()Lokhttp3/g0;", "G", "(Lokhttp3/g0;)V", "Lokhttp3/f0;", "o", "N", "i", "H", "p", "O", "k", "J", "t", "()J", "S", "(J)V", "r", "Q", "Lokhttp3/internal/connection/c;", "()Lokhttp3/internal/connection/c;", "exchange", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Response.kt\nokhttp3/Response$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,455:1\n1#2:456\n*E\n"})
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private d0 f114730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private c0 f114731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f114732c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private String f114733d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private t f114734e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private u.a f114735f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private g0 f114736g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private f0 f114737h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private f0 f114738i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.m
        private f0 f114739j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f114740k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f114741l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.m
        private okhttp3.internal.connection.c f114742m;

        public a() {
            this.f114732c = -1;
            this.f114735f = new u.a();
        }

        private final void e(f0 f0Var) {
            if (f0Var != null && f0Var.t() != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        private final void f(String str, f0 f0Var) {
            if (f0Var != null) {
                if (f0Var.t() != null) {
                    throw new IllegalArgumentException(androidx.camera.core.k.a(str, ".body != null").toString());
                }
                if (f0Var.Q() != null) {
                    throw new IllegalArgumentException(androidx.camera.core.k.a(str, ".networkResponse != null").toString());
                }
                if (f0Var.v() != null) {
                    throw new IllegalArgumentException(androidx.camera.core.k.a(str, ".cacheResponse != null").toString());
                }
                if (f0Var.V() != null) {
                    throw new IllegalArgumentException(androidx.camera.core.k.a(str, ".priorResponse != null").toString());
                }
            }
        }

        @qd.l
        public a A(@qd.m f0 f0Var) {
            e(f0Var);
            this.f114739j = f0Var;
            return this;
        }

        @qd.l
        public a B(@qd.l c0 protocol) {
            Intrinsics.p(protocol, "protocol");
            this.f114731b = protocol;
            return this;
        }

        @qd.l
        public a C(long j10) {
            this.f114741l = j10;
            return this;
        }

        @qd.l
        public a D(@qd.l String name) {
            Intrinsics.p(name, "name");
            this.f114735f.l(name);
            return this;
        }

        @qd.l
        public a E(@qd.l d0 request) {
            Intrinsics.p(request, "request");
            this.f114730a = request;
            return this;
        }

        @qd.l
        public a F(long j10) {
            this.f114740k = j10;
            return this;
        }

        public final void G(@qd.m g0 g0Var) {
            this.f114736g = g0Var;
        }

        public final void H(@qd.m f0 f0Var) {
            this.f114738i = f0Var;
        }

        public final void I(int i10) {
            this.f114732c = i10;
        }

        public final void J(@qd.m okhttp3.internal.connection.c cVar) {
            this.f114742m = cVar;
        }

        public final void K(@qd.m t tVar) {
            this.f114734e = tVar;
        }

        public final void L(@qd.l u.a aVar) {
            Intrinsics.p(aVar, "<set-?>");
            this.f114735f = aVar;
        }

        public final void M(@qd.m String str) {
            this.f114733d = str;
        }

        public final void N(@qd.m f0 f0Var) {
            this.f114737h = f0Var;
        }

        public final void O(@qd.m f0 f0Var) {
            this.f114739j = f0Var;
        }

        public final void P(@qd.m c0 c0Var) {
            this.f114731b = c0Var;
        }

        public final void Q(long j10) {
            this.f114741l = j10;
        }

        public final void R(@qd.m d0 d0Var) {
            this.f114730a = d0Var;
        }

        public final void S(long j10) {
            this.f114740k = j10;
        }

        @qd.l
        public a a(@qd.l String name, @qd.l String value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            this.f114735f.b(name, value);
            return this;
        }

        @qd.l
        public a b(@qd.m g0 g0Var) {
            this.f114736g = g0Var;
            return this;
        }

        @qd.l
        public f0 c() {
            int i10 = this.f114732c;
            if (i10 < 0) {
                throw new IllegalStateException(("code < 0: " + this.f114732c).toString());
            }
            d0 d0Var = this.f114730a;
            if (d0Var == null) {
                throw new IllegalStateException("request == null");
            }
            c0 c0Var = this.f114731b;
            if (c0Var == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f114733d;
            if (str != null) {
                return new f0(d0Var, c0Var, str, i10, this.f114734e, this.f114735f.i(), this.f114736g, this.f114737h, this.f114738i, this.f114739j, this.f114740k, this.f114741l, this.f114742m);
            }
            throw new IllegalStateException("message == null");
        }

        @qd.l
        public a d(@qd.m f0 f0Var) {
            f("cacheResponse", f0Var);
            this.f114738i = f0Var;
            return this;
        }

        @qd.l
        public a g(int i10) {
            this.f114732c = i10;
            return this;
        }

        @qd.m
        public final g0 h() {
            return this.f114736g;
        }

        @qd.m
        public final f0 i() {
            return this.f114738i;
        }

        public final int j() {
            return this.f114732c;
        }

        @qd.m
        public final okhttp3.internal.connection.c k() {
            return this.f114742m;
        }

        @qd.m
        public final t l() {
            return this.f114734e;
        }

        @qd.l
        public final u.a m() {
            return this.f114735f;
        }

        @qd.m
        public final String n() {
            return this.f114733d;
        }

        @qd.m
        public final f0 o() {
            return this.f114737h;
        }

        @qd.m
        public final f0 p() {
            return this.f114739j;
        }

        @qd.m
        public final c0 q() {
            return this.f114731b;
        }

        public final long r() {
            return this.f114741l;
        }

        @qd.m
        public final d0 s() {
            return this.f114730a;
        }

        public final long t() {
            return this.f114740k;
        }

        @qd.l
        public a u(@qd.m t tVar) {
            this.f114734e = tVar;
            return this;
        }

        @qd.l
        public a v(@qd.l String name, @qd.l String value) {
            Intrinsics.p(name, "name");
            Intrinsics.p(value, "value");
            this.f114735f.m(name, value);
            return this;
        }

        @qd.l
        public a w(@qd.l u headers) {
            Intrinsics.p(headers, "headers");
            this.f114735f = headers.m();
            return this;
        }

        public final void x(@qd.l okhttp3.internal.connection.c deferredTrailers) {
            Intrinsics.p(deferredTrailers, "deferredTrailers");
            this.f114742m = deferredTrailers;
        }

        @qd.l
        public a y(@qd.l String message) {
            Intrinsics.p(message, "message");
            this.f114733d = message;
            return this;
        }

        @qd.l
        public a z(@qd.m f0 f0Var) {
            f("networkResponse", f0Var);
            this.f114737h = f0Var;
            return this;
        }

        public a(@qd.l f0 response) {
            Intrinsics.p(response, "response");
            this.f114732c = -1;
            this.f114730a = response.a0();
            this.f114731b = response.W();
            this.f114732c = response.y();
            this.f114733d = response.P();
            this.f114734e = response.A();
            this.f114735f = response.L().m();
            this.f114736g = response.t();
            this.f114737h = response.Q();
            this.f114738i = response.v();
            this.f114739j = response.V();
            this.f114740k = response.b0();
            this.f114741l = response.Z();
            this.f114742m = response.z();
        }
    }
}
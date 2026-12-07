package okhttp3.internal.http2;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.internal.http2.h;
import okhttp3.u;
import okio.a1;
import okio.c1;
import okio.f1;
import qd.m;

/* JADX INFO: compiled from: Http2ExchangeCodec.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0001\u0018B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0013H\u0016¢\u0006\u0004\b(\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00102R\u0016\u00105\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00104¨\u00066"}, d2 = {"Lokhttp3/internal/http2/f;", "Lokhttp3/internal/http/d;", "Lokhttp3/b0;", "client", "Lokhttp3/internal/connection/f;", "connection", "Lokhttp3/internal/http/g;", "chain", "Lokhttp3/internal/http2/e;", "http2Connection", "<init>", "(Lokhttp3/b0;Lokhttp3/internal/connection/f;Lokhttp3/internal/http/g;Lokhttp3/internal/http2/e;)V", "Lokhttp3/d0;", "request", "", "contentLength", "Lokio/a1;", "d", "(Lokhttp3/d0;J)Lokio/a1;", "", "g", "(Lokhttp3/d0;)V", "e", "()V", "a", "", "expectContinue", "Lokhttp3/f0$a;", "h", "(Z)Lokhttp3/f0$a;", "Lokhttp3/f0;", "response", "f", "(Lokhttp3/f0;)J", "Lokio/c1;", "b", "(Lokhttp3/f0;)Lokio/c1;", "Lokhttp3/u;", "i", "()Lokhttp3/u;", "cancel", "c", "Lokhttp3/internal/connection/f;", "()Lokhttp3/internal/connection/f;", "Lokhttp3/internal/http/g;", "Lokhttp3/internal/http2/e;", "Lokhttp3/internal/http2/h;", "Lokhttp3/internal/http2/h;", "stream", "Lokhttp3/c0;", "Lokhttp3/c0;", "protocol", "Z", "canceled", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f implements okhttp3.internal.http.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final okhttp3.internal.connection.f f115293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final okhttp3.internal.http.g f115294d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final e f115295e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private volatile h f115296f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final c0 f115297g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f115298h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final String f115289p = "encoding";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final String f115290q = "upgrade";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final String f115283j = "connection";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final String f115284k = "host";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final String f115285l = "keep-alive";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final String f115286m = "proxy-connection";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private static final String f115287n = "transfer-encoding";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final String f115288o = "te";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final a f115282i = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final List<String> f115291r = gc.f.C("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private static final List<String> f115292s = gc.f.C("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: compiled from: Http2ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013R\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013R\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013¨\u0006\u001e"}, d2 = {"Lokhttp3/internal/http2/f$a;", "", "<init>", "()V", "Lokhttp3/d0;", "request", "", "Lokhttp3/internal/http2/b;", "a", "(Lokhttp3/d0;)Ljava/util/List;", "Lokhttp3/u;", "headerBlock", "Lokhttp3/c0;", "protocol", "Lokhttp3/f0$a;", "b", "(Lokhttp3/u;Lokhttp3/c0;)Lokhttp3/f0$a;", "", "CONNECTION", "Ljava/lang/String;", "ENCODING", "HOST", "HTTP_2_SKIPPED_REQUEST_HEADERS", "Ljava/util/List;", "HTTP_2_SKIPPED_RESPONSE_HEADERS", "KEEP_ALIVE", "PROXY_CONNECTION", "TE", "TRANSFER_ENCODING", "UPGRADE", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final List<b> a(@qd.l d0 request) {
            Intrinsics.p(request, "request");
            u uVarK = request.k();
            ArrayList arrayList = new ArrayList(uVarK.size() + 4);
            arrayList.add(new b(b.f115151l, request.m()));
            arrayList.add(new b(b.f115152m, okhttp3.internal.http.i.f115093a.c(request.q())));
            String strI = request.i("Host");
            if (strI != null) {
                arrayList.add(new b(b.f115154o, strI));
            }
            arrayList.add(new b(b.f115153n, request.q().X()));
            int size = uVarK.size();
            for (int i10 = 0; i10 < size; i10++) {
                String strL = uVarK.l(i10);
                Locale US = Locale.US;
                Intrinsics.o(US, "US");
                String lowerCase = strL.toLowerCase(US);
                Intrinsics.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (!f.f115291r.contains(lowerCase) || (lowerCase.equals("te") && Intrinsics.g(uVarK.s(i10), "trailers"))) {
                    arrayList.add(new b(lowerCase, uVarK.s(i10)));
                }
            }
            return arrayList;
        }

        @qd.l
        public final f0.a b(@qd.l u headerBlock, @qd.l c0 protocol) throws IOException {
            Intrinsics.p(headerBlock, "headerBlock");
            Intrinsics.p(protocol, "protocol");
            u.a aVar = new u.a();
            int size = headerBlock.size();
            okhttp3.internal.http.k kVarB = null;
            for (int i10 = 0; i10 < size; i10++) {
                String strL = headerBlock.l(i10);
                String strS = headerBlock.s(i10);
                if (Intrinsics.g(strL, ":status")) {
                    kVarB = okhttp3.internal.http.k.f115097d.b("HTTP/1.1 " + strS);
                } else if (!f.f115292s.contains(strL)) {
                    aVar.g(strL, strS);
                }
            }
            if (kVarB == null) {
                throw new ProtocolException("Expected ':status' header not present");
            }
            f0.a aVar2 = new f0.a();
            aVar2.B(protocol);
            aVar2.g(kVarB.f115103b);
            aVar2.y(kVarB.f115104c);
            aVar2.w(aVar.i());
            return aVar2;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public f(@qd.l b0 client, @qd.l okhttp3.internal.connection.f connection, @qd.l okhttp3.internal.http.g chain, @qd.l e http2Connection) {
        Intrinsics.p(client, "client");
        Intrinsics.p(connection, "connection");
        Intrinsics.p(chain, "chain");
        Intrinsics.p(http2Connection, "http2Connection");
        this.f115293c = connection;
        this.f115294d = chain;
        this.f115295e = http2Connection;
        List listD0 = client.d0();
        c0 c0Var = c0.H2_PRIOR_KNOWLEDGE;
        this.f115297g = listD0.contains(c0Var) ? c0Var : c0.HTTP_2;
    }

    @Override // okhttp3.internal.http.d
    public void a() throws IOException {
        h hVar = this.f115296f;
        Intrinsics.m(hVar);
        ((h.b) hVar.o()).close();
    }

    @Override // okhttp3.internal.http.d
    @qd.l
    public c1 b(@qd.l f0 response) {
        Intrinsics.p(response, "response");
        h hVar = this.f115296f;
        Intrinsics.m(hVar);
        return hVar.r();
    }

    @Override // okhttp3.internal.http.d
    @qd.l
    public okhttp3.internal.connection.f c() {
        return this.f115293c;
    }

    @Override // okhttp3.internal.http.d
    public void cancel() {
        this.f115298h = true;
        h hVar = this.f115296f;
        if (hVar != null) {
            hVar.f(okhttp3.internal.http2.a.CANCEL);
        }
    }

    @Override // okhttp3.internal.http.d
    @qd.l
    public a1 d(@qd.l d0 request, long j10) {
        Intrinsics.p(request, "request");
        h hVar = this.f115296f;
        Intrinsics.m(hVar);
        return hVar.o();
    }

    @Override // okhttp3.internal.http.d
    public void e() throws IOException {
        this.f115295e.flush();
    }

    @Override // okhttp3.internal.http.d
    public long f(@qd.l f0 response) {
        Intrinsics.p(response, "response");
        if (okhttp3.internal.http.e.c(response)) {
            return gc.f.A(response);
        }
        return 0L;
    }

    @Override // okhttp3.internal.http.d
    public void g(@qd.l d0 request) throws IOException {
        Intrinsics.p(request, "request");
        if (this.f115296f != null) {
            return;
        }
        this.f115296f = this.f115295e.g0(f115282i.a(request), request.f() != null);
        if (this.f115298h) {
            h hVar = this.f115296f;
            Intrinsics.m(hVar);
            hVar.f(okhttp3.internal.http2.a.CANCEL);
            throw new IOException("Canceled");
        }
        h hVar2 = this.f115296f;
        Intrinsics.m(hVar2);
        f1 f1VarX = hVar2.x();
        long jM = this.f115294d.m();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        f1VarX.k(jM, timeUnit);
        h hVar3 = this.f115296f;
        Intrinsics.m(hVar3);
        hVar3.L().k(this.f115294d.o(), timeUnit);
    }

    @Override // okhttp3.internal.http.d
    @m
    public f0.a h(boolean z10) throws IOException {
        h hVar = this.f115296f;
        if (hVar == null) {
            throw new IOException("stream wasn't created");
        }
        f0.a aVarB = f115282i.b(hVar.H(), this.f115297g);
        if (z10 && aVarB.j() == 100) {
            return null;
        }
        return aVarB;
    }

    @Override // okhttp3.internal.http.d
    @qd.l
    public u i() {
        h hVar = this.f115296f;
        Intrinsics.m(hVar);
        return hVar.I();
    }
}
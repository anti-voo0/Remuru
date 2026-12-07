package okhttp3;

import androidx.compose.foundation.layout.bc;
import androidx.compose.foundation.layout.c5;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.v;

/* JADX INFO: compiled from: Address.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b \u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0007¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0007¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0010H\u0007¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0007¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u0014H\u0007¢\u0006\u0004\b(\u0010'J\u000f\u0010)\u001a\u00020\u0019H\u0007¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b+\u0010,J\u0011\u0010-\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b/\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u0002042\b\u00103\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0004H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0002042\u0006\u00109\u001a\u00020\u0000H\u0000¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0002H\u0016¢\u0006\u0004\b<\u0010=R\u0017\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b1\u0010>\u001a\u0004\b?\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b(\u0010@\u001a\u0004\bA\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007¢\u0006\f\n\u0004\b \u0010B\u001a\u0004\bC\u0010.R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0007¢\u0006\f\n\u0004\b/\u0010D\u001a\u0004\bE\u00100R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007¢\u0006\f\n\u0004\b&\u0010F\u001a\u0004\bG\u00102R\u0017\u0010\u0011\u001a\u00020\u00108\u0007¢\u0006\f\n\u0004\b+\u0010H\u001a\u0004\bI\u0010%R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007¢\u0006\f\n\u0004\b$\u0010J\u001a\u0004\bK\u0010,R\u0017\u0010\u001a\u001a\u00020\u00198\u0007¢\u0006\f\n\u0004\b)\u0010L\u001a\u0004\bM\u0010*R\u0017\u0010P\u001a\u00020\u001d8G¢\u0006\f\n\u0004\b\"\u0010N\u001a\u0004\bO\u0010\u001fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148G¢\u0006\f\n\u0004\b-\u0010Q\u001a\u0004\bR\u0010'R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00148G¢\u0006\f\n\u0004\b\u001e\u0010Q\u001a\u0004\bS\u0010'¨\u0006T"}, d2 = {"Lokhttp3/a;", "", "", "uriHost", "", "uriPort", "Lokhttp3/q;", "dns", "Ljavax/net/SocketFactory;", "socketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "Ljavax/net/ssl/HostnameVerifier;", "hostnameVerifier", "Lokhttp3/g;", "certificatePinner", "Lokhttp3/b;", "proxyAuthenticator", "Ljava/net/Proxy;", "proxy", "", "Lokhttp3/c0;", "protocols", "Lokhttp3/l;", "connectionSpecs", "Ljava/net/ProxySelector;", "proxySelector", "<init>", "(Ljava/lang/String;ILokhttp3/q;Ljavax/net/SocketFactory;Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/HostnameVerifier;Lokhttp3/g;Lokhttp3/b;Ljava/net/Proxy;Ljava/util/List;Ljava/util/List;Ljava/net/ProxySelector;)V", "Lokhttp3/v;", "k", "()Lokhttp3/v;", "c", "()Lokhttp3/q;", "i", "()Ljavax/net/SocketFactory;", "g", "()Lokhttp3/b;", "e", "()Ljava/util/List;", "b", "h", "()Ljava/net/ProxySelector;", "f", "()Ljava/net/Proxy;", "j", "()Ljavax/net/ssl/SSLSocketFactory;", "d", "()Ljavax/net/ssl/HostnameVerifier;", "a", "()Lokhttp3/g;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "that", "o", "(Lokhttp3/a;)Z", "toString", "()Ljava/lang/String;", "Lokhttp3/q;", "n", "Ljavax/net/SocketFactory;", "u", "Ljavax/net/ssl/SSLSocketFactory;", "v", "Ljavax/net/ssl/HostnameVerifier;", "p", "Lokhttp3/g;", "l", "Lokhttp3/b;", "s", "Ljava/net/Proxy;", "r", "Ljava/net/ProxySelector;", "t", "Lokhttp3/v;", "w", "url", "Ljava/util/List;", "q", "m", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final q f114562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final SocketFactory f114563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final SSLSocketFactory f114564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final HostnameVerifier f114565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final g f114566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final b f114567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final Proxy f114568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final ProxySelector f114569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final v f114570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final List<c0> f114571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final List<l> f114572k;

    public a(@qd.l String uriHost, int i10, @qd.l q dns, @qd.l SocketFactory socketFactory, @qd.m SSLSocketFactory sSLSocketFactory, @qd.m HostnameVerifier hostnameVerifier, @qd.m g gVar, @qd.l b proxyAuthenticator, @qd.m Proxy proxy, @qd.l List<? extends c0> protocols, @qd.l List<l> connectionSpecs, @qd.l ProxySelector proxySelector) {
        Intrinsics.p(uriHost, "uriHost");
        Intrinsics.p(dns, "dns");
        Intrinsics.p(socketFactory, "socketFactory");
        Intrinsics.p(proxyAuthenticator, "proxyAuthenticator");
        Intrinsics.p(protocols, "protocols");
        Intrinsics.p(connectionSpecs, "connectionSpecs");
        Intrinsics.p(proxySelector, "proxySelector");
        this.f114562a = dns;
        this.f114563b = socketFactory;
        this.f114564c = sSLSocketFactory;
        this.f114565d = hostnameVerifier;
        this.f114566e = gVar;
        this.f114567f = proxyAuthenticator;
        this.f114568g = proxy;
        this.f114569h = proxySelector;
        v.a aVar = new v.a();
        aVar.M(sSLSocketFactory != null ? "https" : "http");
        aVar.x(uriHost);
        aVar.D(i10);
        this.f114570i = aVar.h();
        this.f114571j = gc.f.h0(protocols);
        this.f114572k = gc.f.h0(connectionSpecs);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "certificatePinner", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_certificatePinner")
    public final g a() {
        return this.f114566e;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "connectionSpecs", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_connectionSpecs")
    public final List<l> b() {
        return this.f114572k;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "dns", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_dns")
    public final q c() {
        return this.f114562a;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "hostnameVerifier", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_hostnameVerifier")
    public final HostnameVerifier d() {
        return this.f114565d;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "protocols", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_protocols")
    public final List<c0> e() {
        return this.f114571j;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f114570i, aVar.f114570i) && o(aVar);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "proxy", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_proxy")
    public final Proxy f() {
        return this.f114568g;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "proxyAuthenticator", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_proxyAuthenticator")
    public final b g() {
        return this.f114567f;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "proxySelector", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_proxySelector")
    public final ProxySelector h() {
        return this.f114569h;
    }

    public int hashCode() {
        return Objects.hashCode(this.f114566e) + ((Objects.hashCode(this.f114565d) + ((Objects.hashCode(this.f114564c) + ((Objects.hashCode(this.f114568g) + ((this.f114569h.hashCode() + c5.a(this.f114572k, c5.a(this.f114571j, (this.f114567f.hashCode() + ((this.f114562a.hashCode() + ((this.f114570i.hashCode() + 527) * 31)) * 31)) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "socketFactory", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_socketFactory")
    public final SocketFactory i() {
        return this.f114563b;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sslSocketFactory", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_sslSocketFactory")
    public final SSLSocketFactory j() {
        return this.f114564c;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "url", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_url")
    public final v k() {
        return this.f114570i;
    }

    @qd.m
    @JvmName(name = "certificatePinner")
    public final g l() {
        return this.f114566e;
    }

    @qd.l
    @JvmName(name = "connectionSpecs")
    public final List<l> m() {
        return this.f114572k;
    }

    @qd.l
    @JvmName(name = "dns")
    public final q n() {
        return this.f114562a;
    }

    public final boolean o(@qd.l a that) {
        Intrinsics.p(that, "that");
        return Intrinsics.g(this.f114562a, that.f114562a) && Intrinsics.g(this.f114567f, that.f114567f) && Intrinsics.g(this.f114571j, that.f114571j) && Intrinsics.g(this.f114572k, that.f114572k) && Intrinsics.g(this.f114569h, that.f114569h) && Intrinsics.g(this.f114568g, that.f114568g) && Intrinsics.g(this.f114564c, that.f114564c) && Intrinsics.g(this.f114565d, that.f114565d) && Intrinsics.g(this.f114566e, that.f114566e) && this.f114570i.N() == that.f114570i.N();
    }

    @qd.m
    @JvmName(name = "hostnameVerifier")
    public final HostnameVerifier p() {
        return this.f114565d;
    }

    @qd.l
    @JvmName(name = "protocols")
    public final List<c0> q() {
        return this.f114571j;
    }

    @qd.m
    @JvmName(name = "proxy")
    public final Proxy r() {
        return this.f114568g;
    }

    @qd.l
    @JvmName(name = "proxyAuthenticator")
    public final b s() {
        return this.f114567f;
    }

    @qd.l
    @JvmName(name = "proxySelector")
    public final ProxySelector t() {
        return this.f114569h;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2;
        Object obj;
        StringBuilder sb3 = new StringBuilder("Address{");
        sb3.append(this.f114570i.F());
        sb3.append(':');
        sb3.append(this.f114570i.N());
        sb3.append(", ");
        if (this.f114568g != null) {
            sb2 = new StringBuilder("proxy=");
            obj = this.f114568g;
        } else {
            sb2 = new StringBuilder("proxySelector=");
            obj = this.f114569h;
        }
        sb2.append(obj);
        return bc.a(sb3, sb2.toString(), '}');
    }

    @qd.l
    @JvmName(name = "socketFactory")
    public final SocketFactory u() {
        return this.f114563b;
    }

    @qd.m
    @JvmName(name = "sslSocketFactory")
    public final SSLSocketFactory v() {
        return this.f114564c;
    }

    @qd.l
    @JvmName(name = "url")
    public final v w() {
        return this.f114570i;
    }
}
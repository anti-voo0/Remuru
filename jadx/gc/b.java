package gc;

import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.u;
import okhttp3.v;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: internal.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001d\u001a%\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\n¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"", "currentTimeMillis", "Lokhttp3/v;", "url", "", "setCookie", "Lokhttp3/m;", "f", "(JLokhttp3/v;Ljava/lang/String;)Lokhttp3/m;", "cookie", "", "forObsoleteRfc2965", "e", "(Lokhttp3/m;Z)Ljava/lang/String;", "Lokhttp3/u$a;", "builder", "line", "a", "(Lokhttp3/u$a;Ljava/lang/String;)Lokhttp3/u$a;", "name", "value", "b", "(Lokhttp3/u$a;Ljava/lang/String;Ljava/lang/String;)Lokhttp3/u$a;", "Lokhttp3/c;", "cache", "Lokhttp3/d0;", "request", "Lokhttp3/f0;", "d", "(Lokhttp3/c;Lokhttp3/d0;)Lokhttp3/f0;", "Lokhttp3/l;", "connectionSpec", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "isFallback", "", "c", "(Lokhttp3/l;Ljavax/net/ssl/SSLSocket;Z)V", "okhttp"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "Internal")
public final class b {
    @l
    public static final u.a a(@l u.a builder, @l String line) {
        Intrinsics.p(builder, "builder");
        Intrinsics.p(line, "line");
        builder.f(line);
        return builder;
    }

    @l
    public static final u.a b(@l u.a builder, @l String name, @l String value) {
        Intrinsics.p(builder, "builder");
        Intrinsics.p(name, "name");
        Intrinsics.p(value, "value");
        builder.g(name, value);
        return builder;
    }

    public static final void c(@l okhttp3.l connectionSpec, @l SSLSocket sslSocket, boolean z10) {
        Intrinsics.p(connectionSpec, "connectionSpec");
        Intrinsics.p(sslSocket, "sslSocket");
        connectionSpec.f(sslSocket, z10);
    }

    @m
    public static final f0 d(@l okhttp3.c cache, @l d0 request) {
        Intrinsics.p(cache, "cache");
        Intrinsics.p(request, "request");
        return cache.f(request);
    }

    @l
    public static final String e(@l okhttp3.m cookie, boolean z10) {
        Intrinsics.p(cookie, "cookie");
        return cookie.y(z10);
    }

    @m
    public static final okhttp3.m f(long j10, @l v url, @l String setCookie) {
        Intrinsics.p(url, "url");
        Intrinsics.p(setCookie, "setCookie");
        return okhttp3.m.f115573j.f(j10, url, setCookie);
    }
}
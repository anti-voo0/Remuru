package okhttp3;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.e;
import okhttp3.j0;
import okhttp3.r;
import okhttp3.w;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: OkHttpClient.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 \u00ad\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u000e\u0013B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0007¢\u0006\u0004\b!\u0010 J\u000f\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020%H\u0007¢\u0006\u0004\b+\u0010'J\u000f\u0010,\u001a\u00020%H\u0007¢\u0006\u0004\b,\u0010'J\u000f\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/J\u0011\u00101\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0007¢\u0006\u0004\b4\u00105J\u0011\u00107\u001a\u0004\u0018\u000106H\u0007¢\u0006\u0004\b7\u00108J\u000f\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020(H\u0007¢\u0006\u0004\b<\u0010*J\u000f\u0010>\u001a\u00020=H\u0007¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H\u0007¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u001dH\u0007¢\u0006\u0004\bD\u0010 J\u0015\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u001dH\u0007¢\u0006\u0004\bF\u0010 J\u000f\u0010H\u001a\u00020GH\u0007¢\u0006\u0004\bH\u0010IJ\u000f\u0010K\u001a\u00020JH\u0007¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020MH\u0007¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020MH\u0007¢\u0006\u0004\bP\u0010OJ\u000f\u0010Q\u001a\u00020MH\u0007¢\u0006\u0004\bQ\u0010OJ\u000f\u0010R\u001a\u00020MH\u0007¢\u0006\u0004\bR\u0010OJ\u000f\u0010S\u001a\u00020MH\u0007¢\u0006\u0004\bS\u0010OR\u0017\u0010V\u001a\u00020\u00178G¢\u0006\f\n\u0004\b\u000e\u0010T\u001a\u0004\bU\u0010\u0019R\u0017\u0010Y\u001a\u00020\u001a8G¢\u0006\f\n\u0004\b\u0013\u0010W\u001a\u0004\bX\u0010\u001cR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8G¢\u0006\f\n\u0004\b)\u0010Z\u001a\u0004\b[\u0010 R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8G¢\u0006\f\n\u0004\b1\u0010Z\u001a\u0004\b]\u0010 R\u0017\u0010a\u001a\u00020\"8G¢\u0006\f\n\u0004\bN\u0010_\u001a\u0004\b`\u0010$R\u0017\u0010d\u001a\u00020%8G¢\u0006\f\n\u0004\bK\u0010b\u001a\u0004\bc\u0010'R\u0017\u0010g\u001a\u00020(8G¢\u0006\f\n\u0004\bP\u0010e\u001a\u0004\bf\u0010*R\u0017\u0010i\u001a\u00020%8G¢\u0006\f\n\u0004\b\u001b\u0010b\u001a\u0004\bh\u0010'R\u0017\u0010k\u001a\u00020%8G¢\u0006\f\n\u0004\bD\u0010b\u001a\u0004\bj\u0010'R\u0017\u0010n\u001a\u00020-8G¢\u0006\f\n\u0004\b.\u0010l\u001a\u0004\bm\u0010/R\u0019\u0010q\u001a\u0004\u0018\u0001008G¢\u0006\f\n\u0004\b\u0018\u0010o\u001a\u0004\bp\u00102R\u0017\u0010t\u001a\u0002038G¢\u0006\f\n\u0004\b4\u0010r\u001a\u0004\bs\u00105R\u0019\u0010w\u001a\u0004\u0018\u0001068G¢\u0006\f\n\u0004\b#\u0010u\u001a\u0004\bv\u00108R\u0017\u0010z\u001a\u0002098G¢\u0006\f\n\u0004\b+\u0010x\u001a\u0004\by\u0010;R\u0017\u0010|\u001a\u00020(8G¢\u0006\f\n\u0004\b,\u0010e\u001a\u0004\b{\u0010*R\u0017\u0010\u007f\u001a\u00020=8G¢\u0006\f\n\u0004\bH\u0010}\u001a\u0004\b~\u0010?R\u0018\u0010\u0081\u0001\u001a\u0004\u0018\u00010@8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u001f\u0010\u0080\u0001R\u001e\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0082\u00018G¢\u0006\u000f\n\u0005\b!\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001f\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020C0\u001d8G¢\u0006\r\n\u0004\bS\u0010Z\u001a\u0005\b\u0087\u0001\u0010 R\u001f\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020E0\u001d8G¢\u0006\r\n\u0004\bF\u0010Z\u001a\u0005\b\u0089\u0001\u0010 R\u001a\u0010\u008d\u0001\u001a\u00020G8G¢\u0006\u000e\n\u0005\b7\u0010\u008b\u0001\u001a\u0005\b\u008c\u0001\u0010IR\u001a\u0010\u0090\u0001\u001a\u00020J8G¢\u0006\u000e\n\u0005\b<\u0010\u008e\u0001\u001a\u0005\b\u008f\u0001\u0010LR\u001e\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0091\u00018G¢\u0006\u000f\n\u0005\b:\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010\u0098\u0001\u001a\u00020M8G¢\u0006\u000e\n\u0005\bQ\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010OR\u001a\u0010\u009a\u0001\u001a\u00020M8G¢\u0006\u000e\n\u0005\b&\u0010\u0096\u0001\u001a\u0005\b\u0099\u0001\u0010OR\u001b\u0010\u009d\u0001\u001a\u00020M8G¢\u0006\u000f\n\u0006\b\u009b\u0001\u0010\u0096\u0001\u001a\u0005\b\u009c\u0001\u0010OR\u001a\u0010\u009f\u0001\u001a\u00020M8G¢\u0006\u000e\n\u0005\b>\u0010\u0096\u0001\u001a\u0005\b\u009e\u0001\u0010OR\u001a\u0010¡\u0001\u001a\u00020M8G¢\u0006\u000e\n\u0005\bA\u0010\u0096\u0001\u001a\u0005\b \u0001\u0010OR\u001a\u0010¤\u0001\u001a\u00030¢\u00018G¢\u0006\r\n\u0004\bR\u0010p\u001a\u0005\bb\u0010£\u0001R\u001d\u0010ª\u0001\u001a\u00030¥\u00018\u0006¢\u0006\u0010\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u0013\u0010¬\u0001\u001a\u00020@8G¢\u0006\u0007\u001a\u0005\b«\u0001\u0010B¨\u0006®\u0001"}, d2 = {"Lokhttp3/b0;", "", "Lokhttp3/e$a;", "Lokhttp3/j0$a;", "Lokhttp3/b0$a;", "builder", "<init>", "(Lokhttp3/b0$a;)V", "()V", "", "l0", "Lokhttp3/d0;", "request", "Lokhttp3/e;", "a", "(Lokhttp3/d0;)Lokhttp3/e;", "Lokhttp3/k0;", "listener", "Lokhttp3/j0;", "b", "(Lokhttp3/d0;Lokhttp3/k0;)Lokhttp3/j0;", "b0", "()Lokhttp3/b0$a;", "Lokhttp3/p;", "k", "()Lokhttp3/p;", "Lokhttp3/k;", "h", "()Lokhttp3/k;", "", "Lokhttp3/w;", "q", "()Ljava/util/List;", "r", "Lokhttp3/r$c;", "m", "()Lokhttp3/r$c;", "", "y", "()Z", "Lokhttp3/b;", "c", "()Lokhttp3/b;", "n", "o", "Lokhttp3/n;", "j", "()Lokhttp3/n;", "Lokhttp3/c;", "d", "()Lokhttp3/c;", "Lokhttp3/q;", "l", "()Lokhttp3/q;", "Ljava/net/Proxy;", "u", "()Ljava/net/Proxy;", "Ljava/net/ProxySelector;", "w", "()Ljava/net/ProxySelector;", "v", "Ljavax/net/SocketFactory;", "A", "()Ljavax/net/SocketFactory;", "Ljavax/net/ssl/SSLSocketFactory;", "B", "()Ljavax/net/ssl/SSLSocketFactory;", "Lokhttp3/l;", "i", "Lokhttp3/c0;", "t", "Ljavax/net/ssl/HostnameVerifier;", "p", "()Ljavax/net/ssl/HostnameVerifier;", "Lokhttp3/g;", "f", "()Lokhttp3/g;", "", "e", "()I", "g", "x", "C", "s", "Lokhttp3/p;", "R", "dispatcher", "Lokhttp3/k;", "O", "connectionPool", "Ljava/util/List;", "Y", "interceptors", "a0", "networkInterceptors", "Lokhttp3/r$c;", "T", "eventListenerFactory", "Z", "i0", "retryOnConnectionFailure", "Lokhttp3/b;", "H", "authenticator", "U", "followRedirects", "V", "followSslRedirects", "Lokhttp3/n;", "Q", "cookieJar", "Lokhttp3/c;", "J", "cache", "Lokhttp3/q;", "S", "dns", "Ljava/net/Proxy;", "e0", "proxy", "Ljava/net/ProxySelector;", "g0", "proxySelector", "f0", "proxyAuthenticator", "Ljavax/net/SocketFactory;", "j0", "socketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactoryOrNull", "Ljavax/net/ssl/X509TrustManager;", "Ljavax/net/ssl/X509TrustManager;", "n0", "()Ljavax/net/ssl/X509TrustManager;", "x509TrustManager", "P", "connectionSpecs", "d0", "protocols", "Ljavax/net/ssl/HostnameVerifier;", "X", "hostnameVerifier", "Lokhttp3/g;", "M", "certificatePinner", "Ljc/c;", "Ljc/c;", "L", "()Ljc/c;", "certificateChainCleaner", "I", "K", "callTimeoutMillis", "N", "connectTimeoutMillis", "z", "h0", "readTimeoutMillis", "m0", "writeTimeoutMillis", "c0", "pingIntervalMillis", "", "()J", "minWebSocketMessageToCompress", "Lokhttp3/internal/connection/h;", "D", "Lokhttp3/internal/connection/h;", "W", "()Lokhttp3/internal/connection/h;", "routeDatabase", "k0", "sslSocketFactory", "E", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOkHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1079:1\n2624#2,3:1080\n2624#2,3:1083\n1#3:1086\n*S KotlinDebug\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient\n*L\n225#1:1080,3\n255#1:1083,3\n*E\n"})
public class b0 implements Cloneable, e.a, j0.a {

    @qd.l
    public static final b E = new b();

    @qd.l
    private static final List<c0> F = gc.f.C(c0.HTTP_2, c0.HTTP_1_1);

    @qd.l
    private static final List<l> G = gc.f.C(l.f115562i, l.f115564k);
    private final int A;
    private final int B;
    private final long C;

    @qd.l
    private final okhttp3.internal.connection.h D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p f114579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final k f114580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<w> f114581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<w> f114582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final r.c f114583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f114584f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final okhttp3.b f114585g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f114586h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f114587i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final n f114588j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final c f114589k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final q f114590l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private final Proxy f114591m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final ProxySelector f114592n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final okhttp3.b f114593o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final SocketFactory f114594p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private final SSLSocketFactory f114595q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private final X509TrustManager f114596r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private final List<l> f114597s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final List<c0> f114598t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final HostnameVerifier f114599u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final g f114600v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private final jc.c f114601w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f114602x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f114603y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f114604z;

    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lokhttp3/b0$b;", "", "<init>", "()V", "", "Lokhttp3/c0;", "DEFAULT_PROTOCOLS", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lokhttp3/l;", "DEFAULT_CONNECTION_SPECS", "a", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @qd.l
        public final List<l> a() {
            return b0.G;
        }

        @qd.l
        public final List<c0> b() {
            return b0.F;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public b0(@qd.l a builder) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelectorR;
        Intrinsics.p(builder, "builder");
        this.f114579a = builder.E();
        this.f114580b = builder.B();
        this.f114581c = gc.f.h0(builder.K());
        this.f114582d = gc.f.h0(builder.M());
        this.f114583e = builder.G();
        this.f114584f = builder.T();
        this.f114585g = builder.v();
        this.f114586h = builder.H();
        this.f114587i = builder.I();
        this.f114588j = builder.D();
        this.f114589k = builder.w();
        this.f114590l = builder.F();
        this.f114591m = builder.P();
        if (builder.P() != null) {
            proxySelectorR = ic.a.f98582a;
        } else {
            proxySelectorR = builder.R();
            proxySelectorR = proxySelectorR == null ? ProxySelector.getDefault() : proxySelectorR;
            if (proxySelectorR == null) {
                proxySelectorR = ic.a.f98582a;
            }
        }
        this.f114592n = proxySelectorR;
        this.f114593o = builder.Q();
        this.f114594p = builder.V();
        List<l> listC = builder.C();
        this.f114597s = listC;
        this.f114598t = builder.O();
        this.f114599u = builder.J();
        this.f114602x = builder.x();
        this.f114603y = builder.A();
        this.f114604z = builder.S();
        this.A = builder.X();
        this.B = builder.N();
        this.C = builder.L();
        okhttp3.internal.connection.h hVarU = builder.U();
        this.D = hVarU == null ? new okhttp3.internal.connection.h() : hVarU;
        List<l> list = listC;
        if ((list instanceof Collection) && list.isEmpty()) {
            this.f114595q = null;
            this.f114601w = null;
            this.f114596r = null;
            this.f114600v = g.f114744d;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).i()) {
                    if (builder.W() != null) {
                        this.f114595q = builder.W();
                        jc.c cVarY = builder.y();
                        Intrinsics.m(cVarY);
                        this.f114601w = cVarY;
                        X509TrustManager x509TrustManagerY = builder.Y();
                        Intrinsics.m(x509TrustManagerY);
                        this.f114596r = x509TrustManagerY;
                        this.f114600v = builder.z().j(cVarY);
                    } else {
                        okhttp3.internal.platform.j.f115432a.getClass();
                        X509TrustManager x509TrustManagerR = okhttp3.internal.platform.j.f115433b.r();
                        this.f114596r = x509TrustManagerR;
                        this.f114595q = okhttp3.internal.platform.j.f115433b.q(x509TrustManagerR);
                        jc.c cVarA = jc.c.f104018a.a(x509TrustManagerR);
                        this.f114601w = cVarA;
                        this.f114600v = builder.z().j(cVarA);
                    }
                }
            }
            this.f114595q = null;
            this.f114601w = null;
            this.f114596r = null;
            this.f114600v = g.f114744d;
        }
        l0();
    }

    private final void l0() {
        List<w> list = this.f114581c;
        Intrinsics.n(list, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.f114581c).toString());
        }
        List<w> list2 = this.f114582d;
        Intrinsics.n(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.f114582d).toString());
        }
        List<l> list3 = this.f114597s;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                if (((l) it.next()).i()) {
                    if (this.f114595q == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.f114601w == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.f114596r == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.f114595q != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f114601w != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f114596r != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!Intrinsics.g(this.f114600v, g.f114744d)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "socketFactory", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_socketFactory")
    public final SocketFactory A() {
        return this.f114594p;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sslSocketFactory", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_sslSocketFactory")
    public final SSLSocketFactory B() {
        return k0();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "writeTimeoutMillis", imports = {}))
    @JvmName(name = "-deprecated_writeTimeoutMillis")
    public final int C() {
        return this.A;
    }

    @qd.l
    @JvmName(name = "authenticator")
    public final okhttp3.b H() {
        return this.f114585g;
    }

    @qd.m
    @JvmName(name = "cache")
    public final c J() {
        return this.f114589k;
    }

    @JvmName(name = "callTimeoutMillis")
    public final int K() {
        return this.f114602x;
    }

    @qd.m
    @JvmName(name = "certificateChainCleaner")
    public final jc.c L() {
        return this.f114601w;
    }

    @qd.l
    @JvmName(name = "certificatePinner")
    public final g M() {
        return this.f114600v;
    }

    @JvmName(name = "connectTimeoutMillis")
    public final int N() {
        return this.f114603y;
    }

    @qd.l
    @JvmName(name = "connectionPool")
    public final k O() {
        return this.f114580b;
    }

    @qd.l
    @JvmName(name = "connectionSpecs")
    public final List<l> P() {
        return this.f114597s;
    }

    @qd.l
    @JvmName(name = "cookieJar")
    public final n Q() {
        return this.f114588j;
    }

    @qd.l
    @JvmName(name = "dispatcher")
    public final p R() {
        return this.f114579a;
    }

    @qd.l
    @JvmName(name = "dns")
    public final q S() {
        return this.f114590l;
    }

    @qd.l
    @JvmName(name = "eventListenerFactory")
    public final r.c T() {
        return this.f114583e;
    }

    @JvmName(name = "followRedirects")
    public final boolean U() {
        return this.f114586h;
    }

    @JvmName(name = "followSslRedirects")
    public final boolean V() {
        return this.f114587i;
    }

    @qd.l
    public final okhttp3.internal.connection.h W() {
        return this.D;
    }

    @qd.l
    @JvmName(name = "hostnameVerifier")
    public final HostnameVerifier X() {
        return this.f114599u;
    }

    @qd.l
    @JvmName(name = "interceptors")
    public final List<w> Y() {
        return this.f114581c;
    }

    @JvmName(name = "minWebSocketMessageToCompress")
    public final long Z() {
        return this.C;
    }

    @Override // okhttp3.e.a
    @qd.l
    public e a(@qd.l d0 request) {
        Intrinsics.p(request, "request");
        return new okhttp3.internal.connection.e(this, request, false);
    }

    @qd.l
    @JvmName(name = "networkInterceptors")
    public final List<w> a0() {
        return this.f114582d;
    }

    @Override // okhttp3.j0.a
    @qd.l
    public j0 b(@qd.l d0 request, @qd.l k0 listener) {
        Intrinsics.p(request, "request");
        Intrinsics.p(listener, "listener");
        okhttp3.internal.ws.e eVar = new okhttp3.internal.ws.e(okhttp3.internal.concurrent.d.f114953i, request, listener, new Random(), this.B, null, this.C);
        eVar.q(this);
        return eVar;
    }

    @qd.l
    public a b0() {
        return new a(this);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "authenticator", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_authenticator")
    public final okhttp3.b c() {
        return this.f114585g;
    }

    @JvmName(name = "pingIntervalMillis")
    public final int c0() {
        return this.B;
    }

    @qd.l
    public Object clone() {
        return super.clone();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cache", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_cache")
    public final c d() {
        return this.f114589k;
    }

    @qd.l
    @JvmName(name = "protocols")
    public final List<c0> d0() {
        return this.f114598t;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "callTimeoutMillis", imports = {}))
    @JvmName(name = "-deprecated_callTimeoutMillis")
    public final int e() {
        return this.f114602x;
    }

    @qd.m
    @JvmName(name = "proxy")
    public final Proxy e0() {
        return this.f114591m;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "certificatePinner", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_certificatePinner")
    public final g f() {
        return this.f114600v;
    }

    @qd.l
    @JvmName(name = "proxyAuthenticator")
    public final okhttp3.b f0() {
        return this.f114593o;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "connectTimeoutMillis", imports = {}))
    @JvmName(name = "-deprecated_connectTimeoutMillis")
    public final int g() {
        return this.f114603y;
    }

    @qd.l
    @JvmName(name = "proxySelector")
    public final ProxySelector g0() {
        return this.f114592n;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "connectionPool", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_connectionPool")
    public final k h() {
        return this.f114580b;
    }

    @JvmName(name = "readTimeoutMillis")
    public final int h0() {
        return this.f114604z;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "connectionSpecs", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_connectionSpecs")
    public final List<l> i() {
        return this.f114597s;
    }

    @JvmName(name = "retryOnConnectionFailure")
    public final boolean i0() {
        return this.f114584f;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "cookieJar", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_cookieJar")
    public final n j() {
        return this.f114588j;
    }

    @qd.l
    @JvmName(name = "socketFactory")
    public final SocketFactory j0() {
        return this.f114594p;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "dispatcher", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_dispatcher")
    public final p k() {
        return this.f114579a;
    }

    @qd.l
    @JvmName(name = "sslSocketFactory")
    public final SSLSocketFactory k0() {
        SSLSocketFactory sSLSocketFactory = this.f114595q;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "dns", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_dns")
    public final q l() {
        return this.f114590l;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "eventListenerFactory", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_eventListenerFactory")
    public final r.c m() {
        return this.f114583e;
    }

    @JvmName(name = "writeTimeoutMillis")
    public final int m0() {
        return this.A;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "followRedirects", imports = {}))
    @JvmName(name = "-deprecated_followRedirects")
    public final boolean n() {
        return this.f114586h;
    }

    @qd.m
    @JvmName(name = "x509TrustManager")
    public final X509TrustManager n0() {
        return this.f114596r;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "followSslRedirects", imports = {}))
    @JvmName(name = "-deprecated_followSslRedirects")
    public final boolean o() {
        return this.f114587i;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "hostnameVerifier", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_hostnameVerifier")
    public final HostnameVerifier p() {
        return this.f114599u;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "interceptors", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_interceptors")
    public final List<w> q() {
        return this.f114581c;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "networkInterceptors", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_networkInterceptors")
    public final List<w> r() {
        return this.f114582d;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "pingIntervalMillis", imports = {}))
    @JvmName(name = "-deprecated_pingIntervalMillis")
    public final int s() {
        return this.B;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "protocols", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_protocols")
    public final List<c0> t() {
        return this.f114598t;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "proxy", imports = {}))
    @qd.m
    @JvmName(name = "-deprecated_proxy")
    public final Proxy u() {
        return this.f114591m;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "proxyAuthenticator", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_proxyAuthenticator")
    public final okhttp3.b v() {
        return this.f114593o;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "proxySelector", imports = {}))
    @qd.l
    @JvmName(name = "-deprecated_proxySelector")
    public final ProxySelector w() {
        return this.f114592n;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "readTimeoutMillis", imports = {}))
    @JvmName(name = "-deprecated_readTimeoutMillis")
    public final int x() {
        return this.f114604z;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "retryOnConnectionFailure", imports = {}))
    @JvmName(name = "-deprecated_retryOnConnectionFailure")
    public final boolean y() {
        return this.f114584f;
    }

    /* JADX INFO: compiled from: OkHttpClient.kt */
    @Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\bn\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J8\u0010\u001d\u001a\u00020\u00002#\b\u0004\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b0\u0016H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u001f\u0010\u0012J\u0015\u0010 \u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b \u0010\u0015J8\u0010!\u001a\u00020\u00002#\b\u0004\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u001b0\u0016H\u0087\bø\u0001\u0000¢\u0006\u0004\b!\u0010\u001eJ\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0015\u00100\u001a\u00020\u00002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u00002\u0006\u00102\u001a\u00020*¢\u0006\u0004\b3\u0010-J\u0015\u00105\u001a\u00020\u00002\u0006\u00104\u001a\u00020*¢\u0006\u0004\b5\u0010-J\u0015\u00108\u001a\u00020\u00002\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u00002\b\u0010;\u001a\u0004\u0018\u00010:¢\u0006\u0004\b<\u0010=J\u0015\u0010@\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020\u00002\b\u0010C\u001a\u0004\u0018\u00010B¢\u0006\u0004\bD\u0010EJ\u0015\u0010H\u001a\u00020\u00002\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bH\u0010IJ\u0015\u0010K\u001a\u00020\u00002\u0006\u0010J\u001a\u00020.¢\u0006\u0004\bK\u00101J\u0015\u0010N\u001a\u00020\u00002\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ\u0017\u0010R\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020PH\u0007¢\u0006\u0004\bR\u0010SJ\u001d\u0010V\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020P2\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bV\u0010WJ\u001b\u0010[\u001a\u00020\u00002\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0X¢\u0006\u0004\b[\u0010\\J\u001b\u0010_\u001a\u00020\u00002\f\u0010^\u001a\b\u0012\u0004\u0012\u00020]0X¢\u0006\u0004\b_\u0010\\J\u0015\u0010b\u001a\u00020\u00002\u0006\u0010a\u001a\u00020`¢\u0006\u0004\bb\u0010cJ\u0015\u0010f\u001a\u00020\u00002\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\u001d\u0010l\u001a\u00020\u00002\u0006\u0010i\u001a\u00020h2\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bl\u0010mJ\u0017\u0010p\u001a\u00020\u00002\u0006\u0010o\u001a\u00020nH\u0007¢\u0006\u0004\bp\u0010qJ\u001d\u0010r\u001a\u00020\u00002\u0006\u0010i\u001a\u00020h2\u0006\u0010k\u001a\u00020j¢\u0006\u0004\br\u0010mJ\u0017\u0010s\u001a\u00020\u00002\u0006\u0010o\u001a\u00020nH\u0007¢\u0006\u0004\bs\u0010qJ\u001d\u0010t\u001a\u00020\u00002\u0006\u0010i\u001a\u00020h2\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bt\u0010mJ\u0017\u0010u\u001a\u00020\u00002\u0006\u0010o\u001a\u00020nH\u0007¢\u0006\u0004\bu\u0010qJ\u001d\u0010v\u001a\u00020\u00002\u0006\u0010i\u001a\u00020h2\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bv\u0010mJ\u0017\u0010w\u001a\u00020\u00002\u0006\u0010o\u001a\u00020nH\u0007¢\u0006\u0004\bw\u0010qJ\u001d\u0010y\u001a\u00020\u00002\u0006\u0010x\u001a\u00020h2\u0006\u0010k\u001a\u00020j¢\u0006\u0004\by\u0010mJ\u0017\u0010z\u001a\u00020\u00002\u0006\u0010o\u001a\u00020nH\u0007¢\u0006\u0004\bz\u0010qJ\u0015\u0010|\u001a\u00020\u00002\u0006\u0010{\u001a\u00020h¢\u0006\u0004\b|\u0010}J\r\u0010~\u001a\u00020\u0004¢\u0006\u0004\b~\u0010\u007fR'\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u001d\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R'\u0010\f\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b!\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R#\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u0014\u0010\u008a\u0001\u001a\u0005\b\u008b\u0001\u0010\u0012R#\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b \u0010\u008a\u0001\u001a\u0005\b\u008d\u0001\u0010\u0012R'\u0010'\u001a\u00020&8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b0\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R&\u0010+\u001a\u00020*8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\b~\u0010b\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R'\u0010/\u001a\u00020.8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b<\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001\"\u0006\b\u009b\u0001\u0010\u009c\u0001R&\u00102\u001a\u00020*8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bl\u0010b\u001a\u0006\b\u009d\u0001\u0010\u0095\u0001\"\u0006\b\u009e\u0001\u0010\u0097\u0001R'\u0010¡\u0001\u001a\u00020*8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bp\u0010b\u001a\u0006\b\u009f\u0001\u0010\u0095\u0001\"\u0006\b \u0001\u0010\u0097\u0001R'\u00107\u001a\u0002068\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bf\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R)\u0010;\u001a\u0004\u0018\u00010:8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\br\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R'\u0010?\u001a\u00020>8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bs\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R)\u0010C\u001a\u0004\u0018\u00010B8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\r\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R)\u0010G\u001a\u0004\u0018\u00010F8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b[\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R'\u0010J\u001a\u00020.8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b8\u0010\u0098\u0001\u001a\u0006\b»\u0001\u0010\u009a\u0001\"\u0006\b¼\u0001\u0010\u009c\u0001R'\u0010M\u001a\u00020L8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\t\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R*\u0010Ç\u0001\u001a\u0004\u0018\u00010P8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b@\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R*\u0010Í\u0001\u001a\u0004\u0018\u00010T8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b$\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001R,\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0X8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b(\u0010\u008a\u0001\u001a\u0005\bÎ\u0001\u0010\u0012\"\u0006\bÏ\u0001\u0010Ð\u0001R,\u0010^\u001a\b\u0012\u0004\u0012\u00020]0X8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b3\u0010\u008a\u0001\u001a\u0005\bÑ\u0001\u0010\u0012\"\u0006\bÒ\u0001\u0010Ð\u0001R'\u0010a\u001a\u00020`8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b5\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R(\u0010e\u001a\u00020d8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010Ø\u0001\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001R,\u0010ã\u0001\u001a\u0005\u0018\u00010Ý\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010Þ\u0001\u001a\u0006\bß\u0001\u0010à\u0001\"\u0006\bá\u0001\u0010â\u0001R*\u0010é\u0001\u001a\u00030ä\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bå\u0001\u0010\u009f\u0001\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R*\u0010ì\u0001\u001a\u00030ä\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010\u009f\u0001\u001a\u0006\bê\u0001\u0010æ\u0001\"\u0006\bë\u0001\u0010è\u0001R*\u0010ï\u0001\u001a\u00030ä\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÙ\u0001\u0010\u009f\u0001\u001a\u0006\bí\u0001\u0010æ\u0001\"\u0006\bî\u0001\u0010è\u0001R*\u0010ò\u0001\u001a\u00030ä\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bê\u0001\u0010\u009f\u0001\u001a\u0006\bð\u0001\u0010æ\u0001\"\u0006\bñ\u0001\u0010è\u0001R*\u0010õ\u0001\u001a\u00030ä\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u009f\u0001\u001a\u0006\bó\u0001\u0010æ\u0001\"\u0006\bô\u0001\u0010è\u0001R)\u0010ú\u0001\u001a\u00020h8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ô\u0001\u001a\u0006\bö\u0001\u0010÷\u0001\"\u0006\bø\u0001\u0010ù\u0001R,\u0010\u0081\u0002\u001a\u0005\u0018\u00010û\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010ü\u0001\u001a\u0006\bý\u0001\u0010þ\u0001\"\u0006\bÿ\u0001\u0010\u0080\u0002\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0082\u0002"}, d2 = {"Lokhttp3/b0$a;", "", "<init>", "()V", "Lokhttp3/b0;", "okHttpClient", "(Lokhttp3/b0;)V", "Lokhttp3/p;", "dispatcher", "p", "(Lokhttp3/p;)Lokhttp3/b0$a;", "Lokhttp3/k;", "connectionPool", "m", "(Lokhttp3/k;)Lokhttp3/b0$a;", "", "Lokhttp3/w;", "a0", "()Ljava/util/List;", "interceptor", "c", "(Lokhttp3/w;)Lokhttp3/b0$a;", "Lkotlin/Function1;", "Lokhttp3/w$a;", "Lkotlin/ParameterName;", "name", "chain", "Lokhttp3/f0;", "block", "a", "(Lkotlin/jvm/functions/Function1;)Lokhttp3/b0$a;", "c0", "d", "b", "Lokhttp3/r;", "eventListener", "r", "(Lokhttp3/r;)Lokhttp3/b0$a;", "Lokhttp3/r$c;", "eventListenerFactory", "s", "(Lokhttp3/r$c;)Lokhttp3/b0$a;", "", "retryOnConnectionFailure", "l0", "(Z)Lokhttp3/b0$a;", "Lokhttp3/b;", "authenticator", "e", "(Lokhttp3/b;)Lokhttp3/b0$a;", "followRedirects", "t", "followProtocolRedirects", "u", "Lokhttp3/n;", "cookieJar", "o", "(Lokhttp3/n;)Lokhttp3/b0$a;", "Lokhttp3/c;", "cache", "g", "(Lokhttp3/c;)Lokhttp3/b0$a;", "Lokhttp3/q;", "dns", "q", "(Lokhttp3/q;)Lokhttp3/b0$a;", "Ljava/net/Proxy;", "proxy", "g0", "(Ljava/net/Proxy;)Lokhttp3/b0$a;", "Ljava/net/ProxySelector;", "proxySelector", "i0", "(Ljava/net/ProxySelector;)Lokhttp3/b0$a;", "proxyAuthenticator", "h0", "Ljavax/net/SocketFactory;", "socketFactory", "O0", "(Ljavax/net/SocketFactory;)Lokhttp3/b0$a;", "Ljavax/net/ssl/SSLSocketFactory;", "sslSocketFactory", "P0", "(Ljavax/net/ssl/SSLSocketFactory;)Lokhttp3/b0$a;", "Ljavax/net/ssl/X509TrustManager;", "trustManager", "Q0", "(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/b0$a;", "", "Lokhttp3/l;", "connectionSpecs", "n", "(Ljava/util/List;)Lokhttp3/b0$a;", "Lokhttp3/c0;", "protocols", "f0", "Ljavax/net/ssl/HostnameVerifier;", "hostnameVerifier", "Z", "(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/b0$a;", "Lokhttp3/g;", "certificatePinner", "j", "(Lokhttp3/g;)Lokhttp3/b0$a;", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "unit", "h", "(JLjava/util/concurrent/TimeUnit;)Lokhttp3/b0$a;", "Ljava/time/Duration;", "duration", "i", "(Ljava/time/Duration;)Lokhttp3/b0$a;", "k", "l", "j0", "k0", "R0", "S0", "interval", "d0", "e0", "bytes", "b0", "(J)Lokhttp3/b0$a;", "f", "()Lokhttp3/b0;", "Lokhttp3/p;", "E", "()Lokhttp3/p;", "v0", "(Lokhttp3/p;)V", "Lokhttp3/k;", "B", "()Lokhttp3/k;", "s0", "(Lokhttp3/k;)V", "Ljava/util/List;", "K", "interceptors", "M", "networkInterceptors", "Lokhttp3/r$c;", "G", "()Lokhttp3/r$c;", "x0", "(Lokhttp3/r$c;)V", "T", "()Z", "I0", "(Z)V", "Lokhttp3/b;", "v", "()Lokhttp3/b;", "m0", "(Lokhttp3/b;)V", "H", "y0", "I", "z0", "followSslRedirects", "Lokhttp3/n;", "D", "()Lokhttp3/n;", "u0", "(Lokhttp3/n;)V", "Lokhttp3/c;", "w", "()Lokhttp3/c;", "n0", "(Lokhttp3/c;)V", "Lokhttp3/q;", "F", "()Lokhttp3/q;", "w0", "(Lokhttp3/q;)V", "Ljava/net/Proxy;", "P", "()Ljava/net/Proxy;", "E0", "(Ljava/net/Proxy;)V", "Ljava/net/ProxySelector;", "R", "()Ljava/net/ProxySelector;", "G0", "(Ljava/net/ProxySelector;)V", "Q", "F0", "Ljavax/net/SocketFactory;", "V", "()Ljavax/net/SocketFactory;", "K0", "(Ljavax/net/SocketFactory;)V", "Ljavax/net/ssl/SSLSocketFactory;", "W", "()Ljavax/net/ssl/SSLSocketFactory;", "L0", "(Ljavax/net/ssl/SSLSocketFactory;)V", "sslSocketFactoryOrNull", "Ljavax/net/ssl/X509TrustManager;", "Y", "()Ljavax/net/ssl/X509TrustManager;", "N0", "(Ljavax/net/ssl/X509TrustManager;)V", "x509TrustManagerOrNull", "C", "t0", "(Ljava/util/List;)V", "O", "D0", "Ljavax/net/ssl/HostnameVerifier;", "J", "()Ljavax/net/ssl/HostnameVerifier;", "A0", "(Ljavax/net/ssl/HostnameVerifier;)V", "Lokhttp3/g;", "z", "()Lokhttp3/g;", "q0", "(Lokhttp3/g;)V", "Ljc/c;", "Ljc/c;", "y", "()Ljc/c;", "p0", "(Ljc/c;)V", "certificateChainCleaner", "", "x", "()I", "o0", "(I)V", "callTimeout", "A", "r0", "connectTimeout", "S", "H0", "readTimeout", "X", "M0", "writeTimeout", "N", "C0", "pingInterval", "L", "()J", "B0", "(J)V", "minWebSocketMessageToCompress", "Lokhttp3/internal/connection/h;", "Lokhttp3/internal/connection/h;", "U", "()Lokhttp3/internal/connection/h;", "J0", "(Lokhttp3/internal/connection/h;)V", "routeDatabase", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOkHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1079:1\n1#2:1080\n*E\n"})
    public static final class a {
        private int A;
        private int B;
        private long C;

        @qd.m
        private okhttp3.internal.connection.h D;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private p f114605a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private k f114606b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final List<w> f114607c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final List<w> f114608d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private r.c f114609e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f114610f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private okhttp3.b f114611g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f114612h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f114613i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private n f114614j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.m
        private c f114615k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.l
        private q f114616l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.m
        private Proxy f114617m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @qd.m
        private ProxySelector f114618n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @qd.l
        private okhttp3.b f114619o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @qd.l
        private SocketFactory f114620p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @qd.m
        private SSLSocketFactory f114621q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @qd.m
        private X509TrustManager f114622r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @qd.l
        private List<l> f114623s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @qd.l
        private List<? extends c0> f114624t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @qd.l
        private HostnameVerifier f114625u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @qd.l
        private g f114626v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @qd.m
        private jc.c f114627w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private int f114628x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private int f114629y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private int f114630z;

        /* JADX INFO: renamed from: okhttp3.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OkHttpClient.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lokhttp3/w$a;", "chain", "Lokhttp3/f0;", "a", "(Lokhttp3/w$a;)Lokhttp3/f0;"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nOkHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder$addInterceptor$2\n*L\n1#1,1079:1\n*E\n"})
        public static final class C1250a implements w {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1<w.a, f0> f114631b;

            /* JADX WARN: Multi-variable type inference failed */
            public C1250a(Function1<? super w.a, f0> function1) {
                this.f114631b = function1;
            }

            @Override // okhttp3.w
            @qd.l
            public final f0 a(@qd.l w.a chain) {
                Intrinsics.p(chain, "chain");
                return this.f114631b.invoke(chain);
            }
        }

        /* JADX INFO: compiled from: OkHttpClient.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lokhttp3/w$a;", "chain", "Lokhttp3/f0;", "a", "(Lokhttp3/w$a;)Lokhttp3/f0;"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nOkHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder$addNetworkInterceptor$2\n*L\n1#1,1079:1\n*E\n"})
        public static final class b implements w {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function1<w.a, f0> f114632b;

            /* JADX WARN: Multi-variable type inference failed */
            public b(Function1<? super w.a, f0> function1) {
                this.f114632b = function1;
            }

            @Override // okhttp3.w
            @qd.l
            public final f0 a(@qd.l w.a chain) {
                Intrinsics.p(chain, "chain");
                return this.f114632b.invoke(chain);
            }
        }

        public a() {
            this.f114605a = new p();
            this.f114606b = new k();
            this.f114607c = new ArrayList();
            this.f114608d = new ArrayList();
            this.f114609e = gc.f.g(r.f115611b);
            this.f114610f = true;
            okhttp3.b bVar = okhttp3.b.f114576b;
            this.f114611g = bVar;
            this.f114612h = true;
            this.f114613i = true;
            this.f114614j = n.f115597b;
            this.f114616l = q.f115608b;
            this.f114619o = bVar;
            SocketFactory socketFactory = SocketFactory.getDefault();
            Intrinsics.o(socketFactory, "getDefault()");
            this.f114620p = socketFactory;
            b bVar2 = b0.E;
            bVar2.getClass();
            this.f114623s = b0.G;
            bVar2.getClass();
            this.f114624t = b0.F;
            this.f114625u = jc.d.f104019a;
            this.f114626v = g.f114744d;
            this.f114629y = 10000;
            this.f114630z = 10000;
            this.A = 10000;
            this.C = 1024L;
        }

        public final int A() {
            return this.f114629y;
        }

        public final void A0(@qd.l HostnameVerifier hostnameVerifier) {
            Intrinsics.p(hostnameVerifier, "<set-?>");
            this.f114625u = hostnameVerifier;
        }

        @qd.l
        public final k B() {
            return this.f114606b;
        }

        public final void B0(long j10) {
            this.C = j10;
        }

        @qd.l
        public final List<l> C() {
            return this.f114623s;
        }

        public final void C0(int i10) {
            this.B = i10;
        }

        @qd.l
        public final n D() {
            return this.f114614j;
        }

        public final void D0(@qd.l List<? extends c0> list) {
            Intrinsics.p(list, "<set-?>");
            this.f114624t = list;
        }

        @qd.l
        public final p E() {
            return this.f114605a;
        }

        public final void E0(@qd.m Proxy proxy) {
            this.f114617m = proxy;
        }

        @qd.l
        public final q F() {
            return this.f114616l;
        }

        public final void F0(@qd.l okhttp3.b bVar) {
            Intrinsics.p(bVar, "<set-?>");
            this.f114619o = bVar;
        }

        @qd.l
        public final r.c G() {
            return this.f114609e;
        }

        public final void G0(@qd.m ProxySelector proxySelector) {
            this.f114618n = proxySelector;
        }

        public final boolean H() {
            return this.f114612h;
        }

        public final void H0(int i10) {
            this.f114630z = i10;
        }

        public final boolean I() {
            return this.f114613i;
        }

        public final void I0(boolean z10) {
            this.f114610f = z10;
        }

        @qd.l
        public final HostnameVerifier J() {
            return this.f114625u;
        }

        public final void J0(@qd.m okhttp3.internal.connection.h hVar) {
            this.D = hVar;
        }

        @qd.l
        public final List<w> K() {
            return this.f114607c;
        }

        public final void K0(@qd.l SocketFactory socketFactory) {
            Intrinsics.p(socketFactory, "<set-?>");
            this.f114620p = socketFactory;
        }

        public final long L() {
            return this.C;
        }

        public final void L0(@qd.m SSLSocketFactory sSLSocketFactory) {
            this.f114621q = sSLSocketFactory;
        }

        @qd.l
        public final List<w> M() {
            return this.f114608d;
        }

        public final void M0(int i10) {
            this.A = i10;
        }

        public final int N() {
            return this.B;
        }

        public final void N0(@qd.m X509TrustManager x509TrustManager) {
            this.f114622r = x509TrustManager;
        }

        @qd.l
        public final List<c0> O() {
            return this.f114624t;
        }

        @qd.l
        public final a O0(@qd.l SocketFactory socketFactory) {
            Intrinsics.p(socketFactory, "socketFactory");
            if (socketFactory instanceof SSLSocketFactory) {
                throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory");
            }
            if (!socketFactory.equals(this.f114620p)) {
                this.D = null;
            }
            this.f114620p = socketFactory;
            return this;
        }

        @qd.m
        public final Proxy P() {
            return this.f114617m;
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "Use the sslSocketFactory overload that accepts a X509TrustManager.")
        @qd.l
        public final a P0(@qd.l SSLSocketFactory sslSocketFactory) {
            Intrinsics.p(sslSocketFactory, "sslSocketFactory");
            if (!sslSocketFactory.equals(this.f114621q)) {
                this.D = null;
            }
            this.f114621q = sslSocketFactory;
            okhttp3.internal.platform.j.f115432a.getClass();
            X509TrustManager x509TrustManagerS = okhttp3.internal.platform.j.f115433b.s(sslSocketFactory);
            if (x509TrustManagerS == null) {
                throw new IllegalStateException("Unable to extract the trust manager on " + okhttp3.internal.platform.j.f115433b + ", sslSocketFactory is " + sslSocketFactory.getClass());
            }
            this.f114622r = x509TrustManagerS;
            okhttp3.internal.platform.j jVar = okhttp3.internal.platform.j.f115433b;
            X509TrustManager x509TrustManager = this.f114622r;
            Intrinsics.m(x509TrustManager);
            this.f114627w = jVar.d(x509TrustManager);
            return this;
        }

        @qd.l
        public final okhttp3.b Q() {
            return this.f114619o;
        }

        @qd.l
        public final a Q0(@qd.l SSLSocketFactory sslSocketFactory, @qd.l X509TrustManager trustManager) {
            Intrinsics.p(sslSocketFactory, "sslSocketFactory");
            Intrinsics.p(trustManager, "trustManager");
            if (!sslSocketFactory.equals(this.f114621q) || !trustManager.equals(this.f114622r)) {
                this.D = null;
            }
            this.f114621q = sslSocketFactory;
            this.f114627w = jc.c.f104018a.a(trustManager);
            this.f114622r = trustManager;
            return this;
        }

        @qd.m
        public final ProxySelector R() {
            return this.f114618n;
        }

        @qd.l
        public final a R0(long j10, @qd.l TimeUnit unit) {
            Intrinsics.p(unit, "unit");
            this.A = gc.f.m("timeout", j10, unit);
            return this;
        }

        public final int S() {
            return this.f114630z;
        }

        @qd.l
        @IgnoreJRERequirement
        public final a S0(@qd.l Duration duration) {
            Intrinsics.p(duration, "duration");
            R0(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public final boolean T() {
            return this.f114610f;
        }

        @qd.m
        public final okhttp3.internal.connection.h U() {
            return this.D;
        }

        @qd.l
        public final SocketFactory V() {
            return this.f114620p;
        }

        @qd.m
        public final SSLSocketFactory W() {
            return this.f114621q;
        }

        public final int X() {
            return this.A;
        }

        @qd.m
        public final X509TrustManager Y() {
            return this.f114622r;
        }

        @qd.l
        public final a Z(@qd.l HostnameVerifier hostnameVerifier) {
            Intrinsics.p(hostnameVerifier, "hostnameVerifier");
            if (!hostnameVerifier.equals(this.f114625u)) {
                this.D = null;
            }
            this.f114625u = hostnameVerifier;
            return this;
        }

        @qd.l
        @JvmName(name = "-addInterceptor")
        public final a a(@qd.l Function1<? super w.a, f0> block) {
            Intrinsics.p(block, "block");
            c(new C1250a(block));
            return this;
        }

        @qd.l
        public final List<w> a0() {
            return this.f114607c;
        }

        @qd.l
        @JvmName(name = "-addNetworkInterceptor")
        public final a b(@qd.l Function1<? super w.a, f0> block) {
            Intrinsics.p(block, "block");
            d(new b(block));
            return this;
        }

        @qd.l
        public final a b0(long j10) {
            if (j10 < 0) {
                throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("minWebSocketMessageToCompress must be positive: ", j10).toString());
            }
            this.C = j10;
            return this;
        }

        @qd.l
        public final a c(@qd.l w interceptor) {
            Intrinsics.p(interceptor, "interceptor");
            this.f114607c.add(interceptor);
            return this;
        }

        @qd.l
        public final List<w> c0() {
            return this.f114608d;
        }

        @qd.l
        public final a d(@qd.l w interceptor) {
            Intrinsics.p(interceptor, "interceptor");
            this.f114608d.add(interceptor);
            return this;
        }

        @qd.l
        public final a d0(long j10, @qd.l TimeUnit unit) {
            Intrinsics.p(unit, "unit");
            this.B = gc.f.m("interval", j10, unit);
            return this;
        }

        @qd.l
        public final a e(@qd.l okhttp3.b authenticator) {
            Intrinsics.p(authenticator, "authenticator");
            this.f114611g = authenticator;
            return this;
        }

        @qd.l
        @IgnoreJRERequirement
        public final a e0(@qd.l Duration duration) {
            Intrinsics.p(duration, "duration");
            d0(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @qd.l
        public final b0 f() {
            return new b0(this);
        }

        @qd.l
        public final a f0(@qd.l List<? extends c0> protocols) {
            Intrinsics.p(protocols, "protocols");
            List listD6 = CollectionsKt.d6(protocols);
            c0 c0Var = c0.H2_PRIOR_KNOWLEDGE;
            ArrayList arrayList = (ArrayList) listD6;
            if (!arrayList.contains(c0Var) && !arrayList.contains(c0.HTTP_1_1)) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + listD6).toString());
            }
            if (arrayList.contains(c0Var) && arrayList.size() > 1) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + listD6).toString());
            }
            if (arrayList.contains(c0.HTTP_1_0)) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + listD6).toString());
            }
            if (arrayList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            arrayList.remove(c0.SPDY_3);
            if (!listD6.equals(this.f114624t)) {
                this.D = null;
            }
            List<? extends c0> listUnmodifiableList = Collections.unmodifiableList(listD6);
            Intrinsics.o(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
            this.f114624t = listUnmodifiableList;
            return this;
        }

        @qd.l
        public final a g(@qd.m c cVar) {
            this.f114615k = cVar;
            return this;
        }

        @qd.l
        public final a g0(@qd.m Proxy proxy) {
            if (!Intrinsics.g(proxy, this.f114617m)) {
                this.D = null;
            }
            this.f114617m = proxy;
            return this;
        }

        @qd.l
        public final a h(long j10, @qd.l TimeUnit unit) {
            Intrinsics.p(unit, "unit");
            this.f114628x = gc.f.m("timeout", j10, unit);
            return this;
        }

        @qd.l
        public final a h0(@qd.l okhttp3.b proxyAuthenticator) {
            Intrinsics.p(proxyAuthenticator, "proxyAuthenticator");
            if (!proxyAuthenticator.equals(this.f114619o)) {
                this.D = null;
            }
            this.f114619o = proxyAuthenticator;
            return this;
        }

        @qd.l
        @IgnoreJRERequirement
        public final a i(@qd.l Duration duration) {
            Intrinsics.p(duration, "duration");
            h(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @qd.l
        public final a i0(@qd.l ProxySelector proxySelector) {
            Intrinsics.p(proxySelector, "proxySelector");
            if (!proxySelector.equals(this.f114618n)) {
                this.D = null;
            }
            this.f114618n = proxySelector;
            return this;
        }

        @qd.l
        public final a j(@qd.l g certificatePinner) {
            Intrinsics.p(certificatePinner, "certificatePinner");
            if (!certificatePinner.equals(this.f114626v)) {
                this.D = null;
            }
            this.f114626v = certificatePinner;
            return this;
        }

        @qd.l
        public final a j0(long j10, @qd.l TimeUnit unit) {
            Intrinsics.p(unit, "unit");
            this.f114630z = gc.f.m("timeout", j10, unit);
            return this;
        }

        @qd.l
        public final a k(long j10, @qd.l TimeUnit unit) {
            Intrinsics.p(unit, "unit");
            this.f114629y = gc.f.m("timeout", j10, unit);
            return this;
        }

        @qd.l
        @IgnoreJRERequirement
        public final a k0(@qd.l Duration duration) {
            Intrinsics.p(duration, "duration");
            j0(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @qd.l
        @IgnoreJRERequirement
        public final a l(@qd.l Duration duration) {
            Intrinsics.p(duration, "duration");
            k(duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        @qd.l
        public final a l0(boolean z10) {
            this.f114610f = z10;
            return this;
        }

        @qd.l
        public final a m(@qd.l k connectionPool) {
            Intrinsics.p(connectionPool, "connectionPool");
            this.f114606b = connectionPool;
            return this;
        }

        public final void m0(@qd.l okhttp3.b bVar) {
            Intrinsics.p(bVar, "<set-?>");
            this.f114611g = bVar;
        }

        @qd.l
        public final a n(@qd.l List<l> connectionSpecs) {
            Intrinsics.p(connectionSpecs, "connectionSpecs");
            if (!connectionSpecs.equals(this.f114623s)) {
                this.D = null;
            }
            this.f114623s = gc.f.h0(connectionSpecs);
            return this;
        }

        public final void n0(@qd.m c cVar) {
            this.f114615k = cVar;
        }

        @qd.l
        public final a o(@qd.l n cookieJar) {
            Intrinsics.p(cookieJar, "cookieJar");
            this.f114614j = cookieJar;
            return this;
        }

        public final void o0(int i10) {
            this.f114628x = i10;
        }

        @qd.l
        public final a p(@qd.l p dispatcher) {
            Intrinsics.p(dispatcher, "dispatcher");
            this.f114605a = dispatcher;
            return this;
        }

        public final void p0(@qd.m jc.c cVar) {
            this.f114627w = cVar;
        }

        @qd.l
        public final a q(@qd.l q dns) {
            Intrinsics.p(dns, "dns");
            if (!dns.equals(this.f114616l)) {
                this.D = null;
            }
            this.f114616l = dns;
            return this;
        }

        public final void q0(@qd.l g gVar) {
            Intrinsics.p(gVar, "<set-?>");
            this.f114626v = gVar;
        }

        @qd.l
        public final a r(@qd.l r eventListener) {
            Intrinsics.p(eventListener, "eventListener");
            this.f114609e = gc.f.g(eventListener);
            return this;
        }

        public final void r0(int i10) {
            this.f114629y = i10;
        }

        @qd.l
        public final a s(@qd.l r.c eventListenerFactory) {
            Intrinsics.p(eventListenerFactory, "eventListenerFactory");
            this.f114609e = eventListenerFactory;
            return this;
        }

        public final void s0(@qd.l k kVar) {
            Intrinsics.p(kVar, "<set-?>");
            this.f114606b = kVar;
        }

        @qd.l
        public final a t(boolean z10) {
            this.f114612h = z10;
            return this;
        }

        public final void t0(@qd.l List<l> list) {
            Intrinsics.p(list, "<set-?>");
            this.f114623s = list;
        }

        @qd.l
        public final a u(boolean z10) {
            this.f114613i = z10;
            return this;
        }

        public final void u0(@qd.l n nVar) {
            Intrinsics.p(nVar, "<set-?>");
            this.f114614j = nVar;
        }

        @qd.l
        public final okhttp3.b v() {
            return this.f114611g;
        }

        public final void v0(@qd.l p pVar) {
            Intrinsics.p(pVar, "<set-?>");
            this.f114605a = pVar;
        }

        @qd.m
        public final c w() {
            return this.f114615k;
        }

        public final void w0(@qd.l q qVar) {
            Intrinsics.p(qVar, "<set-?>");
            this.f114616l = qVar;
        }

        public final int x() {
            return this.f114628x;
        }

        public final void x0(@qd.l r.c cVar) {
            Intrinsics.p(cVar, "<set-?>");
            this.f114609e = cVar;
        }

        @qd.m
        public final jc.c y() {
            return this.f114627w;
        }

        public final void y0(boolean z10) {
            this.f114612h = z10;
        }

        @qd.l
        public final g z() {
            return this.f114626v;
        }

        public final void z0(boolean z10) {
            this.f114613i = z10;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@qd.l b0 okHttpClient) {
            this();
            Intrinsics.p(okHttpClient, "okHttpClient");
            this.f114605a = okHttpClient.R();
            this.f114606b = okHttpClient.O();
            CollectionsKt.s0(this.f114607c, okHttpClient.Y());
            CollectionsKt.s0(this.f114608d, okHttpClient.a0());
            this.f114609e = okHttpClient.T();
            this.f114610f = okHttpClient.i0();
            this.f114611g = okHttpClient.H();
            this.f114612h = okHttpClient.U();
            this.f114613i = okHttpClient.V();
            this.f114614j = okHttpClient.Q();
            this.f114615k = okHttpClient.J();
            this.f114616l = okHttpClient.S();
            this.f114617m = okHttpClient.e0();
            this.f114618n = okHttpClient.g0();
            this.f114619o = okHttpClient.f0();
            this.f114620p = okHttpClient.j0();
            this.f114621q = okHttpClient.f114595q;
            this.f114622r = okHttpClient.n0();
            this.f114623s = okHttpClient.P();
            this.f114624t = okHttpClient.d0();
            this.f114625u = okHttpClient.X();
            this.f114626v = okHttpClient.M();
            this.f114627w = okHttpClient.L();
            this.f114628x = okHttpClient.K();
            this.f114629y = okHttpClient.N();
            this.f114630z = okHttpClient.h0();
            this.A = okHttpClient.m0();
            this.B = okHttpClient.c0();
            this.C = okHttpClient.Z();
            this.D = okHttpClient.W();
        }
    }

    public b0() {
        this(new a());
    }
}
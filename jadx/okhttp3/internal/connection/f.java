package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.h0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.http2.e;
import okhttp3.internal.ws.e;
import okhttp3.j;
import okhttp3.r;
import okhttp3.t;
import okhttp3.v;
import okio.f1;
import okio.m0;
import okio.n;
import org.apache.http.HttpStatus;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RealConnection.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 \u0095\u00012\u00020\u00012\u00020\u0002:\u0001JB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010#\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010*\u001a\u00020)2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050'H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020)2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020)2\u0006\u0010\"\u001a\u00020!2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0011H\u0000¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0011H\u0000¢\u0006\u0004\b4\u00103J\u000f\u00105\u001a\u00020\u0011H\u0000¢\u0006\u0004\b5\u00103JE\u00107\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u00106\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b7\u00108J'\u0010<\u001a\u00020)2\u0006\u0010:\u001a\u0002092\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010'H\u0000¢\u0006\u0004\b<\u0010=J\u001f\u0010C\u001a\u00020B2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@H\u0000¢\u0006\u0004\bC\u0010DJ\u0017\u0010H\u001a\u00020G2\u0006\u0010F\u001a\u00020EH\u0000¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0005H\u0016¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u0011¢\u0006\u0004\bL\u00103J\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u0015\u0010Q\u001a\u00020)2\u0006\u0010P\u001a\u00020)¢\u0006\u0004\bQ\u0010RJ\u0017\u0010U\u001a\u00020\u00112\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u001f\u0010[\u001a\u00020\u00112\u0006\u0010X\u001a\u00020W2\u0006\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\b[\u0010\\J\u0011\u0010]\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b]\u0010^J'\u0010b\u001a\u00020\u00112\u0006\u0010?\u001a\u00020>2\u0006\u0010_\u001a\u00020\u00052\u0006\u0010a\u001a\u00020`H\u0000¢\u0006\u0004\bb\u0010cJ!\u0010e\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020d2\b\u0010U\u001a\u0004\u0018\u00010`H\u0000¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010k\u001a\u00020jH\u0016¢\u0006\u0004\bk\u0010lR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bN\u0010m\u001a\u0004\bn\u0010oR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010qR\u0018\u0010t\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010qR\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010h\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010wR\u0018\u0010y\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010xR\u0018\u0010|\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010{R\u0018\u0010\u007f\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010~R(\u0010\u0085\u0001\u001a\u00020)8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0014\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0086\u0001\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010\u0080\u0001R&\u0010\u008a\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0004\b\u0012\u0010\u001b\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0005\b\u0089\u0001\u0010\u001cR\u0017\u0010\u008b\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001bR\u0017\u0010\u008c\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001bR\u0017\u0010\u008d\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR*\u0010\u0093\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020d0\u008f\u00010\u008e\u00018\u0006¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0090\u0001\u0010\u0092\u0001R(\u0010\u0099\u0001\u001a\u00030\u0094\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bn\u0010,\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0017\u0010\u009b\u0001\u001a\u00020)8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u0082\u0001¨\u0006\u009c\u0001"}, d2 = {"Lokhttp3/internal/connection/f;", "Lokhttp3/internal/http2/e$c;", "Lokhttp3/j;", "Lokhttp3/internal/connection/g;", "connectionPool", "Lokhttp3/h0;", "route", "<init>", "(Lokhttp3/internal/connection/g;Lokhttp3/h0;)V", "", "connectTimeout", "readTimeout", "writeTimeout", "Lokhttp3/e;", "call", "Lokhttp3/r;", "eventListener", "", "n", "(IIILokhttp3/e;Lokhttp3/r;)V", "l", "(IILokhttp3/e;Lokhttp3/r;)V", "Lokhttp3/internal/connection/b;", "connectionSpecSelector", "pingIntervalMillis", "q", "(Lokhttp3/internal/connection/b;ILokhttp3/e;Lokhttp3/r;)V", "I", "(I)V", "m", "(Lokhttp3/internal/connection/b;)V", "Lokhttp3/d0;", "tunnelRequest", "Lokhttp3/v;", "url", "o", "(IILokhttp3/d0;Lokhttp3/v;)Lokhttp3/d0;", "p", "()Lokhttp3/d0;", "", "candidates", "", "E", "(Ljava/util/List;)Z", "J", "(Lokhttp3/v;)Z", "Lokhttp3/t;", "handshake", "i", "(Lokhttp3/v;Lokhttp3/t;)Z", "D", "()V", "C", "w", "connectionRetryEnabled", "j", "(IIIIZLokhttp3/e;Lokhttp3/r;)V", "Lokhttp3/a;", "address", "routes", "x", "(Lokhttp3/a;Ljava/util/List;)Z", "Lokhttp3/b0;", "client", "Lokhttp3/internal/http/g;", "chain", "Lokhttp3/internal/http/d;", "A", "(Lokhttp3/b0;Lokhttp3/internal/http/g;)Lokhttp3/internal/http/d;", "Lokhttp3/internal/connection/c;", "exchange", "Lokhttp3/internal/ws/e$d;", "B", "(Lokhttp3/internal/connection/c;)Lokhttp3/internal/ws/e$d;", "a", "()Lokhttp3/h0;", "h", "Ljava/net/Socket;", "c", "()Ljava/net/Socket;", "doExtensiveChecks", "y", "(Z)Z", "Lokhttp3/internal/http2/h;", "stream", "e", "(Lokhttp3/internal/http2/h;)V", "Lokhttp3/internal/http2/e;", "connection", "Lokhttp3/internal/http2/l;", "settings", "d", "(Lokhttp3/internal/http2/e;Lokhttp3/internal/http2/l;)V", "b", "()Lokhttp3/t;", "failedRoute", "Ljava/io/IOException;", "failure", "k", "(Lokhttp3/b0;Lokhttp3/h0;Ljava/io/IOException;)V", "Lokhttp3/internal/connection/e;", "K", "(Lokhttp3/internal/connection/e;Ljava/io/IOException;)V", "Lokhttp3/c0;", "protocol", "()Lokhttp3/c0;", "", "toString", "()Ljava/lang/String;", "Lokhttp3/internal/connection/g;", "s", "()Lokhttp3/internal/connection/g;", "Lokhttp3/h0;", "Ljava/net/Socket;", "rawSocket", "f", "socket", "g", "Lokhttp3/t;", "Lokhttp3/c0;", "Lokhttp3/internal/http2/e;", "http2Connection", "Lokio/n;", "Lokio/n;", "source", "Lokio/m;", "Lokio/m;", "sink", "Z", "u", "()Z", "G", "(Z)V", "noNewExchanges", "noCoalescedConnections", "v", "()I", "H", "routeFailureCount", "successCount", "refusedStreamCount", "allocationLimit", "", "Ljava/lang/ref/Reference;", "r", "Ljava/util/List;", "()Ljava/util/List;", "calls", "", "t", "()J", "F", "(J)V", "idleAtNs", "z", "isMultiplexed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealConnection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealConnection.kt\nokhttp3/internal/connection/RealConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,765:1\n1#2:766\n608#3,4:767\n608#3,4:774\n615#3,4:778\n1747#4,3:771\n*S KotlinDebug\n*F\n+ 1 RealConnection.kt\nokhttp3/internal/connection/RealConnection\n*L\n529#1:767,4\n582#1:774,4\n648#1:778,4\n574#1:771,3\n*E\n"})
public final class f extends e.c implements j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f115024v = 21;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final long f115025w = 10000000000L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final g f115026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final h0 f115027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private Socket f115028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private Socket f115029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private t f115030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m
    private c0 f115031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m
    private okhttp3.internal.http2.e f115032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @m
    private n f115033j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @m
    private okio.m f115034k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f115035l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f115036m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f115037n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f115038o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f115039p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f115040q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @l
    private final List<Reference<okhttp3.internal.connection.e>> f115041r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f115042s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @l
    private static final String f115023u = "throw with null exception";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @l
    public static final a f115022t = new a();

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lokhttp3/internal/connection/f$a;", "", "<init>", "()V", "Lokhttp3/internal/connection/g;", "connectionPool", "Lokhttp3/h0;", "route", "Ljava/net/Socket;", "socket", "", "idleAtNs", "Lokhttp3/internal/connection/f;", "a", "(Lokhttp3/internal/connection/g;Lokhttp3/h0;Ljava/net/Socket;J)Lokhttp3/internal/connection/f;", "IDLE_CONNECTION_HEALTHY_NS", "J", "", "MAX_TUNNEL_ATTEMPTS", "I", "", "NPE_THROW_WITH_NULL", "Ljava/lang/String;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final f a(@l g connectionPool, @l h0 route, @l Socket socket, long j10) {
            Intrinsics.p(connectionPool, "connectionPool");
            Intrinsics.p(route, "route");
            Intrinsics.p(socket, "socket");
            f fVar = new f(connectionPool, route);
            fVar.f115029f = socket;
            fVar.F(j10);
            return fVar;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f115043a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f115043a = iArr;
        }
    }

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Ljava/security/cert/Certificate;", "d", "()Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function0<List<? extends Certificate>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ okhttp3.g f115044b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t f115045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ okhttp3.a f115046d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(okhttp3.g gVar, t tVar, okhttp3.a aVar) {
            super(0);
            this.f115044b = gVar;
            this.f115045c = tVar;
            this.f115046d = aVar;
        }

        @Override // kotlin.jvm.functions.Function0
        @l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<Certificate> invoke() {
            jc.c cVarE = this.f115044b.e();
            Intrinsics.m(cVarE);
            return cVarE.a(this.f115045c.m(), this.f115046d.w().F());
        }
    }

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"", "Ljava/security/cert/X509Certificate;", "d", "()Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nRealConnection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealConnection.kt\nokhttp3/internal/connection/RealConnection$connectTls$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,765:1\n1549#2:766\n1620#2,3:767\n*S KotlinDebug\n*F\n+ 1 RealConnection.kt\nokhttp3/internal/connection/RealConnection$connectTls$2\n*L\n411#1:766\n411#1:767,3\n*E\n"})
    static final class d extends Lambda implements Function0<List<? extends X509Certificate>> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<X509Certificate> invoke() {
            t tVar = f.this.f115030g;
            Intrinsics.m(tVar);
            List<Certificate> listM = tVar.m();
            ArrayList arrayList = new ArrayList(CollectionsKt.d0(listM, 10));
            for (Certificate certificate : listM) {
                Intrinsics.n(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: RealConnection.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"okhttp3/internal/connection/f$e", "Lokhttp3/internal/ws/e$d;", "", "close", "()V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class e extends e.d {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ okhttp3.internal.connection.c f115048d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(n nVar, okio.m mVar, okhttp3.internal.connection.c cVar) {
            super(true, nVar, mVar);
            this.f115048d = cVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f115048d.a(-1L, true, true, null);
        }
    }

    public f(@l g connectionPool, @l h0 route) {
        Intrinsics.p(connectionPool, "connectionPool");
        Intrinsics.p(route, "route");
        this.f115026c = connectionPool;
        this.f115027d = route;
        this.f115040q = 1;
        this.f115041r = new ArrayList();
        this.f115042s = Long.MAX_VALUE;
    }

    private final boolean E(List<h0> list) {
        List<h0> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (h0 h0Var : list2) {
            Proxy.Type type = h0Var.e().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.f115027d.e().type() == type2 && Intrinsics.g(this.f115027d.g(), h0Var.g())) {
                return true;
            }
        }
        return false;
    }

    private final void I(int i10) throws IOException {
        Socket socket = this.f115029f;
        Intrinsics.m(socket);
        n nVar = this.f115033j;
        Intrinsics.m(nVar);
        okio.m mVar = this.f115034k;
        Intrinsics.m(mVar);
        socket.setSoTimeout(0);
        e.a aVar = new e.a(true, okhttp3.internal.concurrent.d.f114953i);
        aVar.y(socket, this.f115027d.d().w().F(), nVar, mVar);
        aVar.k(this);
        aVar.l(i10);
        okhttp3.internal.http2.e eVar = new okhttp3.internal.http2.e(aVar);
        this.f115032i = eVar;
        okhttp3.internal.http2.e.D.getClass();
        this.f115040q = okhttp3.internal.http2.e.F.f();
        okhttp3.internal.http2.e.U0(eVar, false, null, 3, null);
    }

    private final boolean J(v vVar) {
        t tVar;
        if (gc.f.f98161h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        v vVarW = this.f115027d.d().w();
        if (vVar.N() != vVarW.N()) {
            return false;
        }
        if (Intrinsics.g(vVar.F(), vVarW.F())) {
            return true;
        }
        if (!this.f115036m && (tVar = this.f115030g) != null) {
            Intrinsics.m(tVar);
            if (i(vVar, tVar)) {
                return true;
            }
        }
        return false;
    }

    private final boolean i(v vVar, t tVar) {
        List<Certificate> listM = tVar.m();
        if (!listM.isEmpty()) {
            jc.d dVar = jc.d.f104019a;
            String strF = vVar.F();
            Certificate certificate = listM.get(0);
            Intrinsics.n(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (dVar.e(strF, (X509Certificate) certificate)) {
                return true;
            }
        }
        return false;
    }

    private final void l(int i10, int i11, okhttp3.e eVar, r rVar) throws IOException {
        Socket socketCreateSocket;
        Proxy proxyE = this.f115027d.e();
        okhttp3.a aVarD = this.f115027d.d();
        Proxy.Type type = proxyE.type();
        int i12 = type == null ? -1 : b.f115043a[type.ordinal()];
        if (i12 == 1 || i12 == 2) {
            socketCreateSocket = aVarD.u().createSocket();
            Intrinsics.m(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxyE);
        }
        this.f115028e = socketCreateSocket;
        rVar.j(eVar, this.f115027d.g(), proxyE);
        socketCreateSocket.setSoTimeout(i11);
        try {
            okhttp3.internal.platform.j.f115432a.getClass();
            okhttp3.internal.platform.j.f115433b.g(socketCreateSocket, this.f115027d.g(), i10);
            try {
                this.f115033j = m0.e(m0.v(socketCreateSocket));
                this.f115034k = m0.d(m0.q(socketCreateSocket));
            } catch (NullPointerException e10) {
                if (Intrinsics.g(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f115027d.g());
            connectException.initCause(e11);
            throw connectException;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void m(okhttp3.internal.connection.b bVar) throws Throwable {
        okhttp3.a aVarD = this.f115027d.d();
        SSLSocketFactory sSLSocketFactoryV = aVarD.v();
        SSLSocket sSLSocket = null;
        String strJ = null;
        try {
            Intrinsics.m(sSLSocketFactoryV);
            Socket socketCreateSocket = sSLSocketFactoryV.createSocket(this.f115028e, aVarD.w().F(), aVarD.w().N(), true);
            Intrinsics.n(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                okhttp3.l lVarA = bVar.a(sSLSocket2);
                if (lVarA.k()) {
                    okhttp3.internal.platform.j.f115432a.getClass();
                    okhttp3.internal.platform.j.f115433b.f(sSLSocket2, aVarD.w().F(), aVarD.q());
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                t.a aVar = t.f115619e;
                Intrinsics.o(sslSocketSession, "sslSocketSession");
                t tVarB = aVar.b(sslSocketSession);
                HostnameVerifier hostnameVerifierP = aVarD.p();
                Intrinsics.m(hostnameVerifierP);
                if (hostnameVerifierP.verify(aVarD.w().F(), sslSocketSession)) {
                    okhttp3.g gVarL = aVarD.l();
                    Intrinsics.m(gVarL);
                    this.f115030g = new t(tVarB.o(), tVarB.g(), tVarB.k(), new c(gVarL, tVarB, aVarD));
                    gVarL.c(aVarD.w().F(), new d());
                    if (lVarA.k()) {
                        okhttp3.internal.platform.j.f115432a.getClass();
                        strJ = okhttp3.internal.platform.j.f115433b.j(sSLSocket2);
                    }
                    this.f115029f = sSLSocket2;
                    this.f115033j = m0.e(m0.v(sSLSocket2));
                    this.f115034k = m0.d(m0.q(sSLSocket2));
                    this.f115031h = strJ != null ? c0.Companion.a(strJ) : c0.HTTP_1_1;
                    okhttp3.internal.platform.j.f115432a.getClass();
                    okhttp3.internal.platform.j.f115433b.c(sSLSocket2);
                    return;
                }
                List<Certificate> listM = tVarB.m();
                if (listM.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + aVarD.w().F() + " not verified (no certificates)");
                }
                Certificate certificate = listM.get(0);
                Intrinsics.n(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) certificate;
                throw new SSLPeerUnverifiedException(StringsKt.x("\n              |Hostname " + aVarD.w().F() + " not verified:\n              |    certificate: " + okhttp3.g.f114743c.a(x509Certificate) + "\n              |    DN: " + x509Certificate.getSubjectDN().getName() + "\n              |    subjectAltNames: " + jc.d.f104019a.a(x509Certificate) + "\n              ", null, 1, null));
            } catch (Throwable th) {
                th = th;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    okhttp3.internal.platform.j.f115432a.getClass();
                    okhttp3.internal.platform.j.f115433b.c(sSLSocket);
                }
                if (sSLSocket != null) {
                    gc.f.q(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private final void n(int i10, int i11, int i12, okhttp3.e eVar, r rVar) throws IOException {
        d0 d0VarP = p();
        v vVarQ = d0VarP.q();
        for (int i13 = 0; i13 < 21; i13++) {
            l(i10, i11, eVar, rVar);
            d0VarP = o(i11, i12, d0VarP, vVarQ);
            if (d0VarP == null) {
                return;
            }
            Socket socket = this.f115028e;
            if (socket != null) {
                gc.f.q(socket);
            }
            this.f115028e = null;
            this.f115034k = null;
            this.f115033j = null;
            rVar.h(eVar, this.f115027d.g(), this.f115027d.e(), null);
        }
    }

    private final d0 o(int i10, int i11, d0 d0Var, v vVar) throws IOException {
        String str = "CONNECT " + gc.f.f0(vVar, true) + " HTTP/1.1";
        while (true) {
            n nVar = this.f115033j;
            Intrinsics.m(nVar);
            okio.m mVar = this.f115034k;
            Intrinsics.m(mVar);
            okhttp3.internal.http1.b bVar = new okhttp3.internal.http1.b(null, this, nVar, mVar);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            nVar.I().k(i10, timeUnit);
            mVar.I().k(i11, timeUnit);
            bVar.C(d0Var.k(), str);
            bVar.a();
            f0.a aVarH = bVar.h(false);
            Intrinsics.m(aVarH);
            aVarH.E(d0Var);
            f0 f0VarC = aVarH.c();
            bVar.B(f0VarC);
            int iY = f0VarC.y();
            if (iY == 200) {
                if (nVar.getBuffer().c4() && mVar.getBuffer().c4()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iY != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + f0VarC.y());
            }
            d0 d0VarA = this.f115027d.d().s().a(this.f115027d, f0VarC);
            if (d0VarA == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (StringsKt.c2("close", f0VarC.D("Connection", null), true)) {
                return d0VarA;
            }
            d0Var = d0VarA;
        }
    }

    private final d0 p() throws IOException {
        d0.a aVar = new d0.a();
        aVar.D(this.f115027d.d().w());
        aVar.p("CONNECT", null);
        aVar.n("Host", gc.f.f0(this.f115027d.d().w(), true));
        aVar.n("Proxy-Connection", "Keep-Alive");
        aVar.n("User-Agent", "okhttp/4.12.0");
        d0 d0VarB = aVar.b();
        f0.a aVar2 = new f0.a();
        aVar2.E(d0VarB);
        aVar2.B(c0.HTTP_1_1);
        aVar2.g(HttpStatus.SC_PROXY_AUTHENTICATION_REQUIRED);
        aVar2.y("Preemptive Authenticate");
        aVar2.b(gc.f.f98156c);
        aVar2.F(-1L);
        aVar2.C(-1L);
        aVar2.v("Proxy-Authenticate", "OkHttp-Preemptive");
        d0 d0VarA = this.f115027d.d().s().a(this.f115027d, aVar2.c());
        return d0VarA == null ? d0VarB : d0VarA;
    }

    private final void q(okhttp3.internal.connection.b bVar, int i10, okhttp3.e eVar, r rVar) throws Throwable {
        if (this.f115027d.d().v() != null) {
            rVar.C(eVar);
            m(bVar);
            rVar.B(eVar, this.f115030g);
            if (this.f115031h == c0.HTTP_2) {
                I(i10);
                return;
            }
            return;
        }
        List<c0> listQ = this.f115027d.d().q();
        c0 c0Var = c0.H2_PRIOR_KNOWLEDGE;
        if (!listQ.contains(c0Var)) {
            this.f115029f = this.f115028e;
            this.f115031h = c0.HTTP_1_1;
        } else {
            this.f115029f = this.f115028e;
            this.f115031h = c0Var;
            I(i10);
        }
    }

    @l
    public final okhttp3.internal.http.d A(@l b0 client, @l okhttp3.internal.http.g chain) throws SocketException {
        Intrinsics.p(client, "client");
        Intrinsics.p(chain, "chain");
        Socket socket = this.f115029f;
        Intrinsics.m(socket);
        n nVar = this.f115033j;
        Intrinsics.m(nVar);
        okio.m mVar = this.f115034k;
        Intrinsics.m(mVar);
        okhttp3.internal.http2.e eVar = this.f115032i;
        if (eVar != null) {
            return new okhttp3.internal.http2.f(client, this, chain, eVar);
        }
        socket.setSoTimeout(chain.a());
        f1 f1VarI = nVar.I();
        long jM = chain.m();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        f1VarI.k(jM, timeUnit);
        mVar.I().k(chain.o(), timeUnit);
        return new okhttp3.internal.http1.b(client, this, nVar, mVar);
    }

    @l
    public final e.d B(@l okhttp3.internal.connection.c exchange) throws SocketException {
        Intrinsics.p(exchange, "exchange");
        Socket socket = this.f115029f;
        Intrinsics.m(socket);
        n nVar = this.f115033j;
        Intrinsics.m(nVar);
        okio.m mVar = this.f115034k;
        Intrinsics.m(mVar);
        socket.setSoTimeout(0);
        D();
        return new e(nVar, mVar, exchange);
    }

    public final synchronized void C() {
        this.f115036m = true;
    }

    public final synchronized void D() {
        this.f115035l = true;
    }

    public final void F(long j10) {
        this.f115042s = j10;
    }

    public final void G(boolean z10) {
        this.f115035l = z10;
    }

    public final void H(int i10) {
        this.f115037n = i10;
    }

    public final synchronized void K(@l okhttp3.internal.connection.e call, @m IOException iOException) {
        try {
            Intrinsics.p(call, "call");
            if (iOException instanceof StreamResetException) {
                if (((StreamResetException) iOException).f115142a == okhttp3.internal.http2.a.REFUSED_STREAM) {
                    int i10 = this.f115039p + 1;
                    this.f115039p = i10;
                    if (i10 > 1) {
                        this.f115035l = true;
                        this.f115037n++;
                    }
                } else if (((StreamResetException) iOException).f115142a != okhttp3.internal.http2.a.CANCEL || !call.g1()) {
                    this.f115035l = true;
                    this.f115037n++;
                }
            } else if (!z() || (iOException instanceof ConnectionShutdownException)) {
                this.f115035l = true;
                if (this.f115038o == 0) {
                    if (iOException != null) {
                        k(call.j(), this.f115027d, iOException);
                    }
                    this.f115037n++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // okhttp3.j
    @l
    public h0 a() {
        return this.f115027d;
    }

    @Override // okhttp3.j
    @m
    public t b() {
        return this.f115030g;
    }

    @Override // okhttp3.j
    @l
    public Socket c() {
        Socket socket = this.f115029f;
        Intrinsics.m(socket);
        return socket;
    }

    @Override // okhttp3.internal.http2.e.c
    public synchronized void d(@l okhttp3.internal.http2.e connection, @l okhttp3.internal.http2.l settings) {
        Intrinsics.p(connection, "connection");
        Intrinsics.p(settings, "settings");
        this.f115040q = settings.f();
    }

    @Override // okhttp3.internal.http2.e.c
    public void e(@l okhttp3.internal.http2.h stream) throws IOException {
        Intrinsics.p(stream, "stream");
        stream.d(okhttp3.internal.http2.a.REFUSED_STREAM, null);
    }

    public final void h() {
        Socket socket = this.f115028e;
        if (socket != null) {
            gc.f.q(socket);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cc, code lost:
    
        if (r12.f115027d.f() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d0, code lost:
    
        if (r12.f115028e == null) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00df, code lost:
    
        throw new okhttp3.internal.connection.RouteException(new java.net.ProtocolException("Too many tunnel connections attempted: 21"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e0, code lost:
    
        r12.f115042s = java.lang.System.nanoTime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e6, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0134 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i10, int i11, int i12, int i13, boolean z10, @l okhttp3.e eVar, @l r rVar) throws Throwable {
        Socket socket;
        Socket socket2;
        okhttp3.e call = eVar;
        r eventListener = rVar;
        Intrinsics.p(call, "call");
        Intrinsics.p(eventListener, "eventListener");
        if (this.f115031h != null) {
            throw new IllegalStateException("already connected");
        }
        List<okhttp3.l> listM = this.f115027d.d().m();
        okhttp3.internal.connection.b bVar = new okhttp3.internal.connection.b(listM);
        if (this.f115027d.d().v() == null) {
            if (!listM.contains(okhttp3.l.f115564k)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strF = this.f115027d.d().w().F();
            okhttp3.internal.platform.j.f115432a.getClass();
            if (!okhttp3.internal.platform.j.f115433b.l(strF)) {
                throw new RouteException(new UnknownServiceException(android.support.v4.media.d.a("CLEARTEXT communication to ", strF, " not permitted by network security policy")));
            }
        } else if (this.f115027d.d().q().contains(c0.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                if (this.f115027d.f()) {
                    r rVar2 = eventListener;
                    okhttp3.e eVar2 = call;
                    try {
                        n(i10, i11, i12, eVar2, rVar2);
                        call = eVar2;
                        eventListener = rVar2;
                    } catch (IOException e10) {
                        e = e10;
                        call = eVar2;
                        eventListener = rVar2;
                    }
                    try {
                        if (this.f115028e == null) {
                            break;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        IOException iOException = e;
                        socket = this.f115029f;
                        if (socket != null) {
                        }
                        socket2 = this.f115028e;
                        if (socket2 != null) {
                        }
                        this.f115029f = null;
                        this.f115028e = null;
                        this.f115033j = null;
                        this.f115034k = null;
                        this.f115030g = null;
                        this.f115031h = null;
                        this.f115032i = null;
                        this.f115040q = 1;
                        eventListener.i(call, this.f115027d.g(), this.f115027d.e(), null, iOException);
                        if (routeException != null) {
                        }
                        if (z10) {
                        }
                    }
                } else {
                    l(i10, i11, call, eventListener);
                }
            } catch (IOException e12) {
                e = e12;
            }
            try {
                q(bVar, i13, call, eventListener);
                eventListener.h(call, this.f115027d.g(), this.f115027d.e(), this.f115031h);
                break;
            } catch (IOException e13) {
                e = e13;
                IOException iOException2 = e;
                socket = this.f115029f;
                if (socket != null) {
                    gc.f.q(socket);
                }
                socket2 = this.f115028e;
                if (socket2 != null) {
                    gc.f.q(socket2);
                }
                this.f115029f = null;
                this.f115028e = null;
                this.f115033j = null;
                this.f115034k = null;
                this.f115030g = null;
                this.f115031h = null;
                this.f115032i = null;
                this.f115040q = 1;
                eventListener.i(call, this.f115027d.g(), this.f115027d.e(), null, iOException2);
                if (routeException != null) {
                    routeException = new RouteException(iOException2);
                } else {
                    routeException.a(iOException2);
                }
                if (z10) {
                    throw routeException;
                }
                if (!bVar.b(iOException2)) {
                    throw routeException;
                }
                call = eVar;
                eventListener = rVar;
            }
            call = eVar;
            eventListener = rVar;
        }
    }

    public final void k(@l b0 client, @l h0 failedRoute, @l IOException failure) {
        Intrinsics.p(client, "client");
        Intrinsics.p(failedRoute, "failedRoute");
        Intrinsics.p(failure, "failure");
        if (failedRoute.e().type() != Proxy.Type.DIRECT) {
            okhttp3.a aVarD = failedRoute.d();
            aVarD.t().connectFailed(aVarD.w().Z(), failedRoute.e().address(), failure);
        }
        client.W().b(failedRoute);
    }

    @Override // okhttp3.j
    @l
    public c0 protocol() {
        c0 c0Var = this.f115031h;
        Intrinsics.m(c0Var);
        return c0Var;
    }

    @l
    public final List<Reference<okhttp3.internal.connection.e>> r() {
        return this.f115041r;
    }

    @l
    public final g s() {
        return this.f115026c;
    }

    public final long t() {
        return this.f115042s;
    }

    @l
    public String toString() {
        Object objG;
        StringBuilder sb2 = new StringBuilder("Connection{");
        sb2.append(this.f115027d.d().w().F());
        sb2.append(':');
        sb2.append(this.f115027d.d().w().N());
        sb2.append(", proxy=");
        sb2.append(this.f115027d.e());
        sb2.append(" hostAddress=");
        sb2.append(this.f115027d.g());
        sb2.append(" cipherSuite=");
        t tVar = this.f115030g;
        if (tVar == null || (objG = tVar.g()) == null) {
            objG = "none";
        }
        sb2.append(objG);
        sb2.append(" protocol=");
        sb2.append(this.f115031h);
        sb2.append('}');
        return sb2.toString();
    }

    public final boolean u() {
        return this.f115035l;
    }

    public final int v() {
        return this.f115037n;
    }

    public final synchronized void w() {
        this.f115038o++;
    }

    public final boolean x(@l okhttp3.a address, @m List<h0> list) {
        Intrinsics.p(address, "address");
        if (gc.f.f98161h && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        if (this.f115041r.size() >= this.f115040q || this.f115035l || !this.f115027d.d().o(address)) {
            return false;
        }
        if (Intrinsics.g(address.w().F(), this.f115027d.d().w().F())) {
            return true;
        }
        if (this.f115032i == null || list == null || !E(list) || address.p() != jc.d.f104019a || !J(address.w())) {
            return false;
        }
        try {
            okhttp3.g gVarL = address.l();
            Intrinsics.m(gVarL);
            String strF = address.w().F();
            t tVar = this.f115030g;
            Intrinsics.m(tVar);
            gVarL.a(strF, tVar.m());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public final boolean y(boolean z10) {
        long j10;
        if (gc.f.f98161h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.f115028e;
        Intrinsics.m(socket);
        Socket socket2 = this.f115029f;
        Intrinsics.m(socket2);
        n nVar = this.f115033j;
        Intrinsics.m(nVar);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        okhttp3.internal.http2.e eVar = this.f115032i;
        if (eVar != null) {
            return eVar.e0(jNanoTime);
        }
        synchronized (this) {
            j10 = jNanoTime - this.f115042s;
        }
        if (j10 < f115025w || !z10) {
            return true;
        }
        return gc.f.N(socket2, nVar);
    }

    public final boolean z() {
        return this.f115032i != null;
    }
}
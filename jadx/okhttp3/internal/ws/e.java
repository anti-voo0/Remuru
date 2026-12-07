package okhttp3.internal.ws;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.internal.ws.h;
import okhttp3.j0;
import okhttp3.k0;
import okhttp3.r;
import okio.n;
import okio.o;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RealWebSocket.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0005MRG HBA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u0015\u0010%\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J!\u0010+\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0000¢\u0006\u0004\b+\u0010,J\u001d\u00101\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u001b¢\u0006\u0004\b3\u0010\u001dJ\r\u00104\u001a\u00020\u0012¢\u0006\u0004\b4\u00105J\u001d\u00109\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u000b2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u001b¢\u0006\u0004\b;\u0010\u001dJ\r\u0010<\u001a\u00020\u0017¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0017¢\u0006\u0004\b>\u0010=J\r\u0010?\u001a\u00020\u0017¢\u0006\u0004\b?\u0010=J\u0017\u0010A\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020-H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u0015H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020\u0015H\u0016¢\u0006\u0004\bG\u0010EJ\u0017\u0010H\u001a\u00020\u001b2\u0006\u0010F\u001a\u00020\u0015H\u0016¢\u0006\u0004\bH\u0010EJ\u001f\u0010K\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020\u00172\u0006\u0010J\u001a\u00020-H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00122\u0006\u0010@\u001a\u00020-H\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\u00122\u0006\u0010C\u001a\u00020\u0015H\u0016¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020\u00122\u0006\u0010F\u001a\u00020\u0015¢\u0006\u0004\bQ\u0010PJ!\u0010R\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u00172\b\u0010J\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bR\u0010SJ'\u0010U\u001a\u00020\u00122\u0006\u0010I\u001a\u00020\u00172\b\u0010J\u001a\u0004\u0018\u00010-2\u0006\u0010T\u001a\u00020\u000b¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0012H\u0000¢\u0006\u0004\bW\u00105J\u000f\u0010X\u001a\u00020\u001bH\u0000¢\u0006\u0004\bX\u0010\u001dJ#\u0010[\u001a\u00020\u001b2\n\u0010H\u001a\u00060Yj\u0002`Z2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b[\u0010\\R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010]R\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010^\u001a\u0004\b_\u0010`R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010aR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010cR\u0016\u0010\u000f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010bR\u0014\u0010e\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010dR\u0018\u0010h\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010gR\u0018\u0010k\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010w\u001a\u00020t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010dR\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010yR\u001a\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00150z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010{R\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020}0z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010{R\u0016\u0010\u007f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010bR\u0018\u0010\u0081\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b[\u0010\u0080\u0001R\u0018\u0010\u0083\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b_\u0010\u0082\u0001R\u0019\u0010\u0084\u0001\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010dR\u0018\u0010\u0085\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0013\u0010\u0080\u0001R\u0018\u0010\u0086\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bQ\u0010\u0082\u0001R\u0018\u0010\u0088\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b4\u0010\u0082\u0001R\u0018\u0010\u0089\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b>\u0010\u0080\u0001¨\u0006\u008a\u0001"}, d2 = {"Lokhttp3/internal/ws/e;", "Lokhttp3/j0;", "Lokhttp3/internal/ws/h$a;", "Lokhttp3/internal/concurrent/d;", "taskRunner", "Lokhttp3/d0;", "originalRequest", "Lokhttp3/k0;", "listener", "Ljava/util/Random;", "random", "", "pingIntervalMillis", "Lokhttp3/internal/ws/f;", "extensions", "minimumDeflateSize", "<init>", "(Lokhttp3/internal/concurrent/d;Lokhttp3/d0;Lokhttp3/k0;Ljava/util/Random;JLokhttp3/internal/ws/f;J)V", "", "u", "(Lokhttp3/internal/ws/f;)Z", "Lokio/o;", "data", "", "formatOpcode", "C", "(Lokio/o;I)Z", "", "B", "()V", "z", "()Lokhttp3/d0;", "d", "()J", "cancel", "Lokhttp3/b0;", "client", "q", "(Lokhttp3/b0;)V", "Lokhttp3/f0;", "response", "Lokhttp3/internal/connection/c;", "exchange", "o", "(Lokhttp3/f0;Lokhttp3/internal/connection/c;)V", "", "name", "Lokhttp3/internal/ws/e$d;", "streams", "t", "(Ljava/lang/String;Lokhttp3/internal/ws/e$d;)V", "v", "x", "()Z", "timeout", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "n", "(JLjava/util/concurrent/TimeUnit;)V", "E", "D", "()I", "y", "A", "text", "i", "(Ljava/lang/String;)V", "bytes", "h", "(Lokio/o;)V", "payload", "c", "e", "code", "reason", "f", "(ILjava/lang/String;)V", "a", "(Ljava/lang/String;)Z", "g", "(Lokio/o;)Z", "w", "b", "(ILjava/lang/String;)Z", "cancelAfterCloseMillis", "p", "(ILjava/lang/String;J)Z", "F", "G", "Ljava/lang/Exception;", "Lkotlin/Exception;", "r", "(Ljava/lang/Exception;Lokhttp3/f0;)V", "Lokhttp3/d0;", "Lokhttp3/k0;", "s", "()Lokhttp3/k0;", "Ljava/util/Random;", "J", "Lokhttp3/internal/ws/f;", "Ljava/lang/String;", "key", "Lokhttp3/e;", "Lokhttp3/e;", "call", "Lokhttp3/internal/concurrent/a;", "Lokhttp3/internal/concurrent/a;", "writerTask", "Lokhttp3/internal/ws/h;", "j", "Lokhttp3/internal/ws/h;", "reader", "Lokhttp3/internal/ws/i;", "k", "Lokhttp3/internal/ws/i;", "writer", "Lokhttp3/internal/concurrent/c;", "l", "Lokhttp3/internal/concurrent/c;", "taskQueue", "m", "Lokhttp3/internal/ws/e$d;", "Ljava/util/ArrayDeque;", "Ljava/util/ArrayDeque;", "pongQueue", "", "messageAndCloseQueue", "queueSize", "Z", "enqueuedClose", "I", "receivedCloseCode", "receivedCloseReason", "failed", "sentPingCount", "receivedPingCount", "receivedPongCount", "awaitingPong", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealWebSocket.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealWebSocket.kt\nokhttp3/internal/ws/RealWebSocket\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue\n+ 4 Util.kt\nokhttp3/internal/Util\n*L\n1#1,654:1\n1#2:655\n84#3,4:656\n90#3,13:664\n608#4,4:660\n*S KotlinDebug\n*F\n+ 1 RealWebSocket.kt\nokhttp3/internal/ws/RealWebSocket\n*L\n269#1:656,4\n512#1:664,13\n457#1:660,4\n*E\n"})
public final class e implements j0, h.a {
    private static final long B = 16777216;
    private static final long C = 60000;
    public static final long D = 1024;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final d0 f115459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final k0 f115460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final Random f115461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f115462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private okhttp3.internal.ws.f f115463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f115464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final String f115465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m
    private okhttp3.e f115466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m
    private okhttp3.internal.concurrent.a f115467i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @m
    private okhttp3.internal.ws.h f115468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @m
    private i f115469k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @l
    private okhttp3.internal.concurrent.c f115470l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @m
    private String f115471m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @m
    private d f115472n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @l
    private final ArrayDeque<o> f115473o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @l
    private final ArrayDeque<Object> f115474p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f115475q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f115476r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f115477s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @m
    private String f115478t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f115479u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f115480v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f115481w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f115482x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f115483y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @l
    public static final b f115458z = new b();

    @l
    private static final List<c0> A = CollectionsKt.l(c0.HTTP_1_1);

    /* JADX INFO: compiled from: RealWebSocket.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lokhttp3/internal/ws/e$a;", "", "", "code", "Lokio/o;", "reason", "", "cancelAfterCloseMillis", "<init>", "(ILokio/o;J)V", "a", "I", "b", "()I", "Lokio/o;", "c", "()Lokio/o;", "J", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f115484a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @m
        private final o f115485b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f115486c;

        public a(int i10, @m o oVar, long j10) {
            this.f115484a = i10;
            this.f115485b = oVar;
            this.f115486c = j10;
        }

        public final long a() {
            return this.f115486c;
        }

        public final int b() {
            return this.f115484a;
        }

        @m
        public final o c() {
            return this.f115485b;
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lokhttp3/internal/ws/e$b;", "", "<init>", "()V", "", "CANCEL_AFTER_CLOSE_MILLIS", "J", "DEFAULT_MINIMUM_DEFLATE_SIZE", "MAX_QUEUE_SIZE", "", "Lokhttp3/c0;", "ONLY_HTTP1", "Ljava/util/List;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Lokhttp3/internal/ws/e$c;", "", "", "formatOpcode", "Lokio/o;", "data", "<init>", "(ILokio/o;)V", "a", "I", "b", "()I", "Lokio/o;", "()Lokio/o;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f115487a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final o f115488b;

        public c(int i10, @l o data) {
            Intrinsics.p(data, "data");
            this.f115487a = i10;
            this.f115488b = data;
        }

        @l
        public final o a() {
            return this.f115488b;
        }

        public final int b() {
            return this.f115487a;
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, d2 = {"Lokhttp3/internal/ws/e$d;", "Ljava/io/Closeable;", "", "client", "Lokio/n;", "source", "Lokio/m;", "sink", "<init>", "(ZLokio/n;Lokio/m;)V", "a", "Z", "()Z", "b", "Lokio/n;", "c", "()Lokio/n;", "Lokio/m;", "()Lokio/m;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class d implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f115489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final n f115490b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        private final okio.m f115491c;

        public d(boolean z10, @l n source, @l okio.m sink) {
            Intrinsics.p(source, "source");
            Intrinsics.p(sink, "sink");
            this.f115489a = z10;
            this.f115490b = source;
            this.f115491c = sink;
        }

        public final boolean a() {
            return this.f115489a;
        }

        @l
        public final okio.m b() {
            return this.f115491c;
        }

        @l
        public final n c() {
            return this.f115490b;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.ws.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RealWebSocket.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/ws/e$e;", "Lokhttp3/internal/concurrent/a;", "<init>", "(Lokhttp3/internal/ws/e;)V", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private final class C1270e extends okhttp3.internal.concurrent.a {
        public C1270e() {
            super(e.this.f115471m + " writer", false, 2, null);
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            try {
                return e.this.F() ? 0L : -1L;
            } catch (IOException e10) {
                e.this.r(e10, null);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: RealWebSocket.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"okhttp3/internal/ws/e$f", "Lokhttp3/f;", "Lokhttp3/e;", "call", "Lokhttp3/f0;", "response", "", "e", "(Lokhttp3/e;Lokhttp3/f0;)V", "Ljava/io/IOException;", "d", "(Lokhttp3/e;Ljava/io/IOException;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class f implements okhttp3.f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0 f115494b;

        f(d0 d0Var) {
            this.f115494b = d0Var;
        }

        @Override // okhttp3.f
        public void d(@l okhttp3.e call, @l IOException e10) {
            Intrinsics.p(call, "call");
            Intrinsics.p(e10, "e");
            e.this.r(e10, null);
        }

        @Override // okhttp3.f
        public void e(@l okhttp3.e call, @l f0 response) throws Throwable {
            Intrinsics.p(call, "call");
            Intrinsics.p(response, "response");
            okhttp3.internal.connection.c cVarZ = response.z();
            try {
                e.this.o(response, cVarZ);
                d dVarN = cVarZ.n();
                okhttp3.internal.ws.f fVarA = okhttp3.internal.ws.f.f115498g.a(response.L());
                e.this.f115463e = fVarA;
                if (!e.this.u(fVarA)) {
                    e eVar = e.this;
                    synchronized (eVar) {
                        eVar.f115474p.clear();
                        eVar.b(1010, "unexpected Sec-WebSocket-Extensions in response header");
                    }
                }
                try {
                    e.this.t(gc.f.f98162i + " WebSocket " + this.f115494b.q().V(), dVarN);
                    e.this.s().j(e.this, response);
                    e.this.v();
                } catch (Exception e10) {
                    e.this.r(e10, null);
                }
            } catch (IOException e11) {
                e.this.r(e11, response);
                gc.f.o(response);
                if (cVarZ != null) {
                    cVarZ.w();
                }
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$c", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$schedule$2\n+ 2 RealWebSocket.kt\nokhttp3/internal/ws/RealWebSocket\n*L\n1#1,218:1\n270#2,2:219\n*E\n"})
    public static final class g extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f115495e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f115496f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, e eVar, long j10) {
            super(str, false, 2, null);
            this.f115495e = eVar;
            this.f115496f = j10;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            this.f115495e.G();
            return this.f115496f;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 RealWebSocket.kt\nokhttp3/internal/ws/RealWebSocket\n*L\n1#1,218:1\n513#2,2:219\n*E\n"})
    public static final class h extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f115497e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, e eVar) {
            super(str, z10);
            this.f115497e = eVar;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            this.f115497e.cancel();
            return -1L;
        }
    }

    public e(@l okhttp3.internal.concurrent.d taskRunner, @l d0 originalRequest, @l k0 listener, @l Random random, long j10, @m okhttp3.internal.ws.f fVar, long j11) {
        Intrinsics.p(taskRunner, "taskRunner");
        Intrinsics.p(originalRequest, "originalRequest");
        Intrinsics.p(listener, "listener");
        Intrinsics.p(random, "random");
        this.f115459a = originalRequest;
        this.f115460b = listener;
        this.f115461c = random;
        this.f115462d = j10;
        this.f115463e = fVar;
        this.f115464f = j11;
        this.f115470l = taskRunner.j();
        this.f115473o = new ArrayDeque<>();
        this.f115474p = new ArrayDeque<>();
        this.f115477s = -1;
        if (!"GET".equals(originalRequest.m())) {
            throw new IllegalArgumentException(("Request must be GET: " + originalRequest.m()).toString());
        }
        o.a aVar = o.f115904d;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        Unit unit = Unit.f107790a;
        this.f115465g = o.a.p(aVar, bArr, 0, 0, 3, null).d();
    }

    private final void B() {
        if (!gc.f.f98161h || Thread.holdsLock(this)) {
            okhttp3.internal.concurrent.a aVar = this.f115467i;
            if (aVar != null) {
                okhttp3.internal.concurrent.c.p(this.f115470l, aVar, 0L, 2, null);
                return;
            }
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    private final synchronized boolean C(o oVar, int i10) {
        if (!this.f115479u && !this.f115476r) {
            if (this.f115475q + ((long) oVar.s()) > B) {
                b(1001, null);
                return false;
            }
            this.f115475q += (long) oVar.s();
            this.f115474p.add(new c(i10, oVar));
            B();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u(okhttp3.internal.ws.f fVar) {
        if (!fVar.f115505f && fVar.f115501b == null) {
            return fVar.f115503d == null || new IntRange(8, 15, 1).q(fVar.f115503d.intValue());
        }
        return false;
    }

    public final synchronized int A() {
        return this.f115482x;
    }

    public final synchronized int D() {
        return this.f115480v;
    }

    public final void E() throws InterruptedException {
        this.f115470l.u();
        this.f115470l.l().await(10L, TimeUnit.SECONDS);
    }

    public final boolean F() throws IOException {
        String str;
        okhttp3.internal.ws.h hVar;
        i iVar;
        int i10;
        d dVar;
        synchronized (this) {
            try {
                if (this.f115479u) {
                    return false;
                }
                i iVar2 = this.f115469k;
                o oVarPoll = this.f115473o.poll();
                Object obj = null;
                if (oVarPoll == null) {
                    Object objPoll = this.f115474p.poll();
                    if (objPoll instanceof a) {
                        i10 = this.f115477s;
                        str = this.f115478t;
                        if (i10 != -1) {
                            dVar = this.f115472n;
                            this.f115472n = null;
                            hVar = this.f115468j;
                            this.f115468j = null;
                            iVar = this.f115469k;
                            this.f115469k = null;
                            this.f115470l.u();
                        } else {
                            long jA = ((a) objPoll).a();
                            this.f115470l.n(new h(this.f115471m + " cancel", true, this), TimeUnit.MILLISECONDS.toNanos(jA));
                            dVar = null;
                            hVar = null;
                            iVar = null;
                        }
                    } else {
                        if (objPoll == null) {
                            return false;
                        }
                        str = null;
                        hVar = null;
                        iVar = null;
                        i10 = -1;
                        dVar = null;
                    }
                    obj = objPoll;
                } else {
                    str = null;
                    hVar = null;
                    iVar = null;
                    i10 = -1;
                    dVar = null;
                }
                Unit unit = Unit.f107790a;
                try {
                    if (oVarPoll != null) {
                        Intrinsics.m(iVar2);
                        iVar2.g(oVarPoll);
                    } else if (obj instanceof c) {
                        c cVar = (c) obj;
                        Intrinsics.m(iVar2);
                        iVar2.e(cVar.b(), cVar.a());
                        synchronized (this) {
                            this.f115475q -= (long) cVar.a().s();
                        }
                    } else {
                        if (!(obj instanceof a)) {
                            throw new AssertionError();
                        }
                        a aVar = (a) obj;
                        Intrinsics.m(iVar2);
                        iVar2.c(aVar.b(), aVar.c());
                        if (dVar != null) {
                            k0 k0Var = this.f115460b;
                            Intrinsics.m(str);
                            k0Var.e(this, i10, str);
                        }
                    }
                    return true;
                } finally {
                    if (dVar != null) {
                        gc.f.o(dVar);
                    }
                    if (hVar != null) {
                        gc.f.o(hVar);
                    }
                    if (iVar != null) {
                        gc.f.o(iVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void G() {
        synchronized (this) {
            try {
                if (this.f115479u) {
                    return;
                }
                i iVar = this.f115469k;
                if (iVar == null) {
                    return;
                }
                int i10 = this.f115483y ? this.f115480v : -1;
                this.f115480v++;
                this.f115483y = true;
                Unit unit = Unit.f107790a;
                if (i10 != -1) {
                    StringBuilder sb2 = new StringBuilder("sent ping but didn't receive pong within ");
                    sb2.append(this.f115462d);
                    sb2.append("ms (after ");
                    r(new SocketTimeoutException(android.support.v4.media.b.a(sb2, i10 - 1, " successful ping/pongs)")), null);
                    return;
                }
                try {
                    iVar.f(o.f115906f);
                } catch (IOException e10) {
                    r(e10, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // okhttp3.j0
    public boolean a(@l String text) {
        Intrinsics.p(text, "text");
        return C(o.f115904d.l(text), 1);
    }

    @Override // okhttp3.j0
    public boolean b(int i10, @m String str) {
        return p(i10, str, 60000L);
    }

    @Override // okhttp3.internal.ws.h.a
    public synchronized void c(@l o payload) {
        try {
            Intrinsics.p(payload, "payload");
            if (!this.f115479u && (!this.f115476r || !this.f115474p.isEmpty())) {
                this.f115473o.add(payload);
                B();
                this.f115481w++;
            }
        } finally {
        }
    }

    @Override // okhttp3.j0
    public void cancel() {
        okhttp3.e eVar = this.f115466h;
        Intrinsics.m(eVar);
        eVar.cancel();
    }

    @Override // okhttp3.j0
    public synchronized long d() {
        return this.f115475q;
    }

    @Override // okhttp3.internal.ws.h.a
    public synchronized void e(@l o payload) {
        Intrinsics.p(payload, "payload");
        this.f115482x++;
        this.f115483y = false;
    }

    @Override // okhttp3.internal.ws.h.a
    public void f(int i10, @l String reason) {
        d dVar;
        okhttp3.internal.ws.h hVar;
        i iVar;
        Intrinsics.p(reason, "reason");
        if (i10 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        synchronized (this) {
            try {
                if (this.f115477s != -1) {
                    throw new IllegalStateException("already closed");
                }
                this.f115477s = i10;
                this.f115478t = reason;
                dVar = null;
                if (this.f115476r && this.f115474p.isEmpty()) {
                    d dVar2 = this.f115472n;
                    this.f115472n = null;
                    hVar = this.f115468j;
                    this.f115468j = null;
                    iVar = this.f115469k;
                    this.f115469k = null;
                    this.f115470l.u();
                    dVar = dVar2;
                } else {
                    hVar = null;
                    iVar = null;
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            this.f115460b.f(this, i10, reason);
            if (dVar != null) {
                this.f115460b.e(this, i10, reason);
            }
        } finally {
            if (dVar != null) {
                gc.f.o(dVar);
            }
            if (hVar != null) {
                gc.f.o(hVar);
            }
            if (iVar != null) {
                gc.f.o(iVar);
            }
        }
    }

    @Override // okhttp3.j0
    public boolean g(@l o bytes) {
        Intrinsics.p(bytes, "bytes");
        return C(bytes, 2);
    }

    @Override // okhttp3.internal.ws.h.a
    public void h(@l o bytes) throws IOException {
        Intrinsics.p(bytes, "bytes");
        this.f115460b.i(this, bytes);
    }

    @Override // okhttp3.internal.ws.h.a
    public void i(@l String text) throws IOException {
        Intrinsics.p(text, "text");
        this.f115460b.h(this, text);
    }

    public final void n(long j10, @l TimeUnit timeUnit) throws InterruptedException {
        Intrinsics.p(timeUnit, "timeUnit");
        this.f115470l.l().await(j10, timeUnit);
    }

    public final void o(@l f0 response, @m okhttp3.internal.connection.c cVar) throws IOException {
        Intrinsics.p(response, "response");
        if (response.y() != 101) {
            throw new ProtocolException("Expected HTTP 101 response but was '" + response.y() + ' ' + response.P() + '\'');
        }
        String strD = response.D("Connection", null);
        if (!StringsKt.c2("Upgrade", strD, true)) {
            throw new ProtocolException(a0.c.a("Expected 'Connection' header value 'Upgrade' but was '", strD, '\''));
        }
        String strD2 = response.D("Upgrade", null);
        if (!StringsKt.c2("websocket", strD2, true)) {
            throw new ProtocolException(a0.c.a("Expected 'Upgrade' header value 'websocket' but was '", strD2, '\''));
        }
        String strD3 = response.D("Sec-WebSocket-Accept", null);
        String strD4 = o.f115904d.l(this.f115465g + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").k("SHA-1").d();
        if (Intrinsics.g(strD4, strD3)) {
            if (cVar == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + strD4 + "' but was '" + strD3 + '\'');
    }

    public final synchronized boolean p(int i10, @m String str, long j10) {
        o oVarL;
        try {
            okhttp3.internal.ws.g.f115506a.d(i10);
            if (str != null) {
                oVarL = o.f115904d.l(str);
                if (oVarL.s() > 123) {
                    throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                }
            } else {
                oVarL = null;
            }
            if (!this.f115479u && !this.f115476r) {
                this.f115476r = true;
                this.f115474p.add(new a(i10, oVarL, j10));
                B();
                return true;
            }
            return false;
        } finally {
        }
    }

    public final void q(@l b0 client) {
        Intrinsics.p(client, "client");
        if (this.f115459a.i("Sec-WebSocket-Extensions") != null) {
            r(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
            return;
        }
        b0.a aVarB0 = client.b0();
        aVarB0.r(r.f115611b);
        aVarB0.f0(A);
        b0 b0Var = new b0(aVarB0);
        d0 d0Var = this.f115459a;
        d0Var.getClass();
        d0.a aVar = new d0.a(d0Var);
        aVar.n("Upgrade", "websocket");
        aVar.n("Connection", "Upgrade");
        aVar.n("Sec-WebSocket-Key", this.f115465g);
        aVar.n("Sec-WebSocket-Version", "13");
        aVar.n("Sec-WebSocket-Extensions", "permessage-deflate");
        d0 d0VarB = aVar.b();
        okhttp3.internal.connection.e eVar = new okhttp3.internal.connection.e(b0Var, d0VarB, true);
        this.f115466h = eVar;
        eVar.j7(new f(d0VarB));
    }

    public final void r(@l Exception e10, @m f0 f0Var) {
        Intrinsics.p(e10, "e");
        synchronized (this) {
            if (this.f115479u) {
                return;
            }
            this.f115479u = true;
            d dVar = this.f115472n;
            this.f115472n = null;
            okhttp3.internal.ws.h hVar = this.f115468j;
            this.f115468j = null;
            i iVar = this.f115469k;
            this.f115469k = null;
            this.f115470l.u();
            Unit unit = Unit.f107790a;
            try {
                this.f115460b.g(this, e10, f0Var);
            } finally {
                if (dVar != null) {
                    gc.f.o(dVar);
                }
                if (hVar != null) {
                    gc.f.o(hVar);
                }
                if (iVar != null) {
                    gc.f.o(iVar);
                }
            }
        }
    }

    @l
    public final k0 s() {
        return this.f115460b;
    }

    public final void t(@l String name, @l d streams) throws Throwable {
        Throwable th;
        Intrinsics.p(name, "name");
        Intrinsics.p(streams, "streams");
        okhttp3.internal.ws.f fVar = this.f115463e;
        Intrinsics.m(fVar);
        synchronized (this) {
            try {
                this.f115471m = name;
                this.f115472n = streams;
                this.f115469k = new i(streams.a(), streams.b(), this.f115461c, fVar.f115500a, fVar.i(streams.a()), this.f115464f);
                this.f115467i = new C1270e();
                long j10 = this.f115462d;
                if (j10 != 0) {
                    try {
                        long nanos = TimeUnit.MILLISECONDS.toNanos(j10);
                        this.f115470l.n(new g(name.concat(" ping"), this, nanos), nanos);
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                if (!this.f115474p.isEmpty()) {
                    B();
                }
                Unit unit = Unit.f107790a;
                this.f115468j = new okhttp3.internal.ws.h(streams.a(), streams.c(), this, fVar.f115500a, fVar.i(!streams.a()));
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public final void v() throws IOException {
        while (this.f115477s == -1) {
            okhttp3.internal.ws.h hVar = this.f115468j;
            Intrinsics.m(hVar);
            hVar.b();
        }
    }

    public final synchronized boolean w(@l o payload) {
        try {
            Intrinsics.p(payload, "payload");
            if (!this.f115479u && (!this.f115476r || !this.f115474p.isEmpty())) {
                this.f115473o.add(payload);
                B();
                return true;
            }
            return false;
        } finally {
        }
    }

    public final boolean x() throws IOException {
        try {
            okhttp3.internal.ws.h hVar = this.f115468j;
            Intrinsics.m(hVar);
            hVar.b();
            return this.f115477s == -1;
        } catch (Exception e10) {
            r(e10, null);
            return false;
        }
    }

    public final synchronized int y() {
        return this.f115481w;
    }

    @Override // okhttp3.j0
    @l
    public d0 z() {
        return this.f115459a;
    }
}
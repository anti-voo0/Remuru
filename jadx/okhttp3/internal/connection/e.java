package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.internal.platform.j;
import okhttp3.p;
import okhttp3.r;
import okhttp3.v;
import okio.f1;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RealCall.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013*\u0001[\u0018\u00002\u00020\u0001:\u0002JNB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\nH\u0016¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010$J\u000f\u0010-\u001a\u00020%H\u0000¢\u0006\u0004\b-\u0010'J\u001d\u00100\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0006¢\u0006\u0004\b0\u00101J\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u000202H\u0000¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u00020\n2\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J;\u0010>\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010;\u001a\u0002042\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0000¢\u0006\u0004\b>\u0010?J\u001b\u0010@\u001a\u0004\u0018\u00010\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b@\u0010\u0010J\u0011\u0010B\u001a\u0004\u0018\u00010AH\u0000¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\n¢\u0006\u0004\bD\u0010\fJ\u0017\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u0006H\u0000¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u0006¢\u0006\u0004\bH\u0010$J\u000f\u0010I\u001a\u00020\u0018H\u0000¢\u0006\u0004\bI\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u0010Q\u001a\u0004\bR\u0010$R\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010TR\u001a\u0010Z\u001a\u00020V8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\\R\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010_R\u0018\u0010c\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010eR(\u00108\u001a\u0004\u0018\u0001072\b\u0010g\u001a\u0004\u0018\u0001078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010h\u001a\u0004\bi\u0010jR\u0016\u0010k\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010QR(\u0010p\u001a\u0004\u0018\u0001042\b\u0010g\u001a\u0004\u0018\u0001048\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0016\u0010q\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010QR\u0016\u0010r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010QR\u0016\u0010s\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010QR\u0016\u0010t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010;\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010mR$\u0010v\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010h\u001a\u0004\bl\u0010j\"\u0004\bu\u0010:¨\u0006w"}, d2 = {"Lokhttp3/internal/connection/e;", "Lokhttp3/e;", "Lokhttp3/b0;", "client", "Lokhttp3/d0;", "originalRequest", "", "forWebSocket", "<init>", "(Lokhttp3/b0;Lokhttp3/d0;Z)V", "", "e", "()V", "Ljava/io/IOException;", "E", "d", "(Ljava/io/IOException;)Ljava/io/IOException;", "cause", "B", "Lokhttp3/v;", "url", "Lokhttp3/a;", "g", "(Lokhttp3/v;)Lokhttp3/a;", "", "C", "()Ljava/lang/String;", "Lokio/j;", "y", "()Lokio/j;", "f", "()Lokhttp3/internal/connection/e;", "z", "()Lokhttp3/d0;", "cancel", "g1", "()Z", "Lokhttp3/f0;", "F", "()Lokhttp3/f0;", "Lokhttp3/f;", "responseCallback", "j7", "(Lokhttp3/f;)V", "y1", "q", "request", "newExchangeFinder", "h", "(Lokhttp3/d0;Z)V", "Lokhttp3/internal/http/g;", "chain", "Lokhttp3/internal/connection/c;", "r", "(Lokhttp3/internal/http/g;)Lokhttp3/internal/connection/c;", "Lokhttp3/internal/connection/f;", "connection", "c", "(Lokhttp3/internal/connection/f;)V", "exchange", "requestDone", "responseDone", "s", "(Lokhttp3/internal/connection/c;ZZLjava/io/IOException;)Ljava/io/IOException;", "t", "Ljava/net/Socket;", "v", "()Ljava/net/Socket;", "A", "closeExchange", "i", "(Z)V", "w", "u", "a", "Lokhttp3/b0;", "j", "()Lokhttp3/b0;", "b", "Lokhttp3/d0;", "p", "Z", "n", "Lokhttp3/internal/connection/g;", "Lokhttp3/internal/connection/g;", "connectionPool", "Lokhttp3/r;", "Lokhttp3/r;", "m", "()Lokhttp3/r;", "eventListener", "okhttp3/internal/connection/e$c", "Lokhttp3/internal/connection/e$c;", "timeout", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "executed", "", "Ljava/lang/Object;", "callStackTrace", "Lokhttp3/internal/connection/d;", "Lokhttp3/internal/connection/d;", "exchangeFinder", "<set-?>", "Lokhttp3/internal/connection/f;", "k", "()Lokhttp3/internal/connection/f;", "timeoutEarlyExit", "l", "Lokhttp3/internal/connection/c;", "o", "()Lokhttp3/internal/connection/c;", "interceptorScopedExchange", "requestBodyOpen", "responseBodyOpen", "expectMoreExchanges", "canceled", "x", "connectionToCancel", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealCall.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,551:1\n1#2:552\n608#3,4:553\n615#3,4:557\n615#3,4:561\n608#3,4:565\n350#4,7:569\n*S KotlinDebug\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall\n*L\n269#1:553,4\n344#1:557,4\n348#1:561,4\n375#1:565,4\n378#1:569,7\n*E\n"})
public final class e implements okhttp3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final b0 f114999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final d0 f115000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f115001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final g f115002d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final r f115003e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final c f115004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final AtomicBoolean f115005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m
    private Object f115006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m
    private d f115007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @m
    private f f115008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f115009k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @m
    private okhttp3.internal.connection.c f115010l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f115011m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f115012n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f115013o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile boolean f115014p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @m
    private volatile okhttp3.internal.connection.c f115015q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @m
    private volatile f f115016r;

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0000R\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010 \u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\"\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0014\u0010!¨\u0006#"}, d2 = {"Lokhttp3/internal/connection/e$a;", "Ljava/lang/Runnable;", "Lokhttp3/f;", "responseCallback", "<init>", "(Lokhttp3/internal/connection/e;Lokhttp3/f;)V", "Lokhttp3/internal/connection/e;", "other", "", "f", "(Lokhttp3/internal/connection/e$a;)V", "Ljava/util/concurrent/ExecutorService;", "executorService", "a", "(Ljava/util/concurrent/ExecutorService;)V", "run", "()V", "Lokhttp3/f;", "Ljava/util/concurrent/atomic/AtomicInteger;", "<set-?>", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "c", "()Ljava/util/concurrent/atomic/AtomicInteger;", "callsPerHost", "", "d", "()Ljava/lang/String;", "host", "Lokhttp3/d0;", "e", "()Lokhttp3/d0;", "request", "()Lokhttp3/internal/connection/e;", "call", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRealCall.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall$AsyncCall\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,551:1\n615#2,4:552\n409#2,9:556\n*S KotlinDebug\n*F\n+ 1 RealCall.kt\nokhttp3/internal/connection/RealCall$AsyncCall\n*L\n494#1:552,4\n513#1:556,9\n*E\n"})
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final okhttp3.f f115017a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private volatile AtomicInteger f115018b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f115019c;

        public a(@l e eVar, okhttp3.f responseCallback) {
            Intrinsics.p(responseCallback, "responseCallback");
            this.f115019c = eVar;
            this.f115017a = responseCallback;
            this.f115018b = new AtomicInteger(0);
        }

        public final void a(@l ExecutorService executorService) {
            Intrinsics.p(executorService, "executorService");
            p pVarR = this.f115019c.j().R();
            if (gc.f.f98161h && Thread.holdsLock(pVarR)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + pVarR);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e10) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e10);
                    this.f115019c.t(interruptedIOException);
                    this.f115017a.d(this.f115019c, interruptedIOException);
                    this.f115019c.j().R().h(this);
                }
            } catch (Throwable th) {
                this.f115019c.j().R().h(this);
                throw th;
            }
        }

        @l
        public final e b() {
            return this.f115019c;
        }

        @l
        public final AtomicInteger c() {
            return this.f115018b;
        }

        @l
        public final String d() {
            return this.f115019c.p().q().F();
        }

        @l
        public final d0 e() {
            return this.f115019c.p();
        }

        public final void f(@l a other) {
            Intrinsics.p(other, "other");
            this.f115018b = other.f115018b;
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVarR;
            String str = "OkHttp " + this.f115019c.u();
            e eVar = this.f115019c;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(str);
            try {
                eVar.f115004f.A();
                boolean z10 = false;
                try {
                    try {
                        try {
                            this.f115017a.e(eVar, eVar.q());
                            pVarR = eVar.j().R();
                        } catch (IOException e10) {
                            e = e10;
                            z10 = true;
                            if (z10) {
                                j.f115432a.getClass();
                                j.f115433b.m("Callback failure for " + eVar.C(), 4, e);
                            } else {
                                this.f115017a.d(eVar, e);
                            }
                            pVarR = eVar.j().R();
                        } catch (Throwable th) {
                            th = th;
                            z10 = true;
                            eVar.cancel();
                            if (!z10) {
                                IOException iOException = new IOException("canceled due to " + th);
                                ExceptionsKt.a(iOException, th);
                                this.f115017a.d(eVar, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        eVar.j().R().h(this);
                        throw th2;
                    }
                } catch (IOException e11) {
                    e = e11;
                } catch (Throwable th3) {
                    th = th3;
                }
                pVarR.h(this);
            } finally {
                threadCurrentThread.setName(name);
            }
        }
    }

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lokhttp3/internal/connection/e$b;", "Ljava/lang/ref/WeakReference;", "Lokhttp3/internal/connection/e;", "referent", "", "callStackTrace", "<init>", "(Lokhttp3/internal/connection/e;Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b extends WeakReference<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @m
        private final Object f115020a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@l e referent, @m Object obj) {
            super(referent);
            Intrinsics.p(referent, "referent");
            this.f115020a = obj;
        }

        @m
        public final Object a() {
            return this.f115020a;
        }
    }

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"okhttp3/internal/connection/e$c", "Lokio/j;", "", "G", "()V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c extends okio.j {
        c() {
        }

        @Override // okio.j
        protected void G() {
            e.this.cancel();
        }
    }

    public e(@l b0 client, @l d0 originalRequest, boolean z10) {
        Intrinsics.p(client, "client");
        Intrinsics.p(originalRequest, "originalRequest");
        this.f114999a = client;
        this.f115000b = originalRequest;
        this.f115001c = z10;
        this.f115002d = client.O().c();
        this.f115003e = client.T().a(this);
        c cVar = new c();
        cVar.k(client.K(), TimeUnit.MILLISECONDS);
        this.f115004f = cVar;
        this.f115005g = new AtomicBoolean();
        this.f115013o = true;
    }

    private final <E extends IOException> E B(E e10) {
        if (this.f115009k || !this.f115004f.B()) {
            return e10;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (e10 != null) {
            interruptedIOException.initCause(e10);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String C() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f115014p ? "canceled " : "");
        sb2.append(this.f115001c ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(u());
        return sb2.toString();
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
    private final <E extends IOException> E d(E e10) {
        Socket socketV;
        boolean z10 = gc.f.f98161h;
        if (z10 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        f fVar = this.f115008j;
        if (fVar != null) {
            if (z10 && Thread.holdsLock(fVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + fVar);
            }
            synchronized (fVar) {
                socketV = v();
            }
            if (this.f115008j == null) {
                if (socketV != null) {
                    gc.f.q(socketV);
                }
                this.f115003e.l(this, fVar);
            } else if (socketV != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        E e11 = (E) B(e10);
        if (e10 == null) {
            this.f115003e.d(this);
            return e11;
        }
        r rVar = this.f115003e;
        Intrinsics.m(e11);
        rVar.e(this, e11);
        return e11;
    }

    private final void e() {
        j.f115432a.getClass();
        this.f115006h = j.f115433b.k("response.body().close()");
        this.f115003e.f(this);
    }

    private final okhttp3.a g(v vVar) {
        SSLSocketFactory sSLSocketFactoryK0;
        HostnameVerifier hostnameVerifierX;
        okhttp3.g gVarM;
        if (vVar.G()) {
            sSLSocketFactoryK0 = this.f114999a.k0();
            hostnameVerifierX = this.f114999a.X();
            gVarM = this.f114999a.M();
        } else {
            sSLSocketFactoryK0 = null;
            hostnameVerifierX = null;
            gVarM = null;
        }
        return new okhttp3.a(vVar.F(), vVar.N(), this.f114999a.S(), this.f114999a.j0(), sSLSocketFactoryK0, hostnameVerifierX, gVarM, this.f114999a.f0(), this.f114999a.e0(), this.f114999a.d0(), this.f114999a.P(), this.f114999a.g0());
    }

    public final void A() {
        if (this.f115009k) {
            throw new IllegalStateException("Check failed.");
        }
        this.f115009k = true;
        this.f115004f.B();
    }

    @Override // okhttp3.e
    @l
    public f0 F() {
        if (!this.f115005g.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.f115004f.A();
        e();
        try {
            this.f114999a.R().d(this);
            return q();
        } finally {
            this.f114999a.R().i(this);
        }
    }

    @Override // okhttp3.e
    public f1 I() {
        return this.f115004f;
    }

    public final void c(@l f connection) {
        Intrinsics.p(connection, "connection");
        if (!gc.f.f98161h || Thread.holdsLock(connection)) {
            if (this.f115008j != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.f115008j = connection;
            connection.r().add(new b(this, this.f115006h));
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + connection);
    }

    @Override // okhttp3.e
    public void cancel() {
        if (this.f115014p) {
            return;
        }
        this.f115014p = true;
        okhttp3.internal.connection.c cVar = this.f115015q;
        if (cVar != null) {
            cVar.b();
        }
        f fVar = this.f115016r;
        if (fVar != null) {
            fVar.h();
        }
        this.f115003e.g(this);
    }

    @Override // okhttp3.e
    @l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public e mo20clone() {
        return new e(this.f114999a, this.f115000b, this.f115001c);
    }

    @Override // okhttp3.e
    public boolean g1() {
        return this.f115014p;
    }

    public final void h(@l d0 request, boolean z10) {
        Intrinsics.p(request, "request");
        if (this.f115010l != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.f115012n) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.f115011m) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.f107790a;
        }
        if (z10) {
            this.f115007i = new d(this.f115002d, g(request.q()), this, this.f115003e);
        }
    }

    public final void i(boolean z10) {
        okhttp3.internal.connection.c cVar;
        synchronized (this) {
            if (!this.f115013o) {
                throw new IllegalStateException("released");
            }
            Unit unit = Unit.f107790a;
        }
        if (z10 && (cVar = this.f115015q) != null) {
            cVar.d();
        }
        this.f115010l = null;
    }

    @l
    public final b0 j() {
        return this.f114999a;
    }

    @Override // okhttp3.e
    public void j7(@l okhttp3.f responseCallback) {
        Intrinsics.p(responseCallback, "responseCallback");
        if (!this.f115005g.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        e();
        this.f114999a.R().c(new a(this, responseCallback));
    }

    @m
    public final f k() {
        return this.f115008j;
    }

    @m
    public final f l() {
        return this.f115016r;
    }

    @l
    public final r m() {
        return this.f115003e;
    }

    public final boolean n() {
        return this.f115001c;
    }

    @m
    public final okhttp3.internal.connection.c o() {
        return this.f115010l;
    }

    @l
    public final d0 p() {
        return this.f115000b;
    }

    @l
    public final f0 q() throws IOException {
        ArrayList arrayList = new ArrayList();
        CollectionsKt.s0(arrayList, this.f114999a.Y());
        arrayList.add(new okhttp3.internal.http.j(this.f114999a));
        arrayList.add(new okhttp3.internal.http.a(this.f114999a.Q()));
        arrayList.add(new okhttp3.internal.cache.a(this.f114999a.J()));
        arrayList.add(okhttp3.internal.connection.a.f114966b);
        if (!this.f115001c) {
            CollectionsKt.s0(arrayList, this.f114999a.a0());
        }
        arrayList.add(new okhttp3.internal.http.b(this.f115001c));
        try {
            try {
                f0 f0VarC = new okhttp3.internal.http.g(this, arrayList, 0, null, this.f115000b, this.f114999a.N(), this.f114999a.h0(), this.f114999a.m0()).c(this.f115000b);
                if (this.f115014p) {
                    gc.f.o(f0VarC);
                    throw new IOException("Canceled");
                }
                t(null);
                return f0VarC;
            } catch (IOException e10) {
                IOException iOExceptionT = t(e10);
                Intrinsics.n(iOExceptionT, "null cannot be cast to non-null type kotlin.Throwable");
                throw iOExceptionT;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                t(null);
            }
            throw th;
        }
    }

    @l
    public final okhttp3.internal.connection.c r(@l okhttp3.internal.http.g chain) throws IOException {
        Intrinsics.p(chain, "chain");
        synchronized (this) {
            if (!this.f115013o) {
                throw new IllegalStateException("released");
            }
            if (this.f115012n) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.f115011m) {
                throw new IllegalStateException("Check failed.");
            }
            Unit unit = Unit.f107790a;
        }
        d dVar = this.f115007i;
        Intrinsics.m(dVar);
        okhttp3.internal.connection.c cVar = new okhttp3.internal.connection.c(this, this.f115003e, dVar, dVar.a(this.f114999a, chain));
        this.f115010l = cVar;
        this.f115015q = cVar;
        synchronized (this) {
            this.f115011m = true;
            this.f115012n = true;
        }
        if (this.f115014p) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    public final <E extends IOException> E s(@l okhttp3.internal.connection.c exchange, boolean z10, boolean z11, E e10) {
        boolean z12;
        boolean z13;
        Intrinsics.p(exchange, "exchange");
        if (exchange.equals(this.f115015q)) {
            synchronized (this) {
                z12 = false;
                if (z10) {
                    try {
                        if (!this.f115011m) {
                            if (z11 || !this.f115012n) {
                                z13 = false;
                            }
                            Unit unit = Unit.f107790a;
                        }
                        if (z10) {
                            this.f115011m = false;
                        }
                        if (z11) {
                            this.f115012n = false;
                        }
                        boolean z14 = this.f115011m;
                        boolean z15 = (z14 || this.f115012n) ? false : true;
                        if (!z14 && !this.f115012n && !this.f115013o) {
                            z12 = true;
                        }
                        z13 = z12;
                        z12 = z15;
                        Unit unit2 = Unit.f107790a;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (z11) {
                    }
                    z13 = false;
                    Unit unit22 = Unit.f107790a;
                }
            }
            if (z12) {
                this.f115015q = null;
                f fVar = this.f115008j;
                if (fVar != null) {
                    fVar.w();
                }
            }
            if (z13) {
                return (E) d(e10);
            }
        }
        return e10;
    }

    @m
    public final IOException t(@m IOException iOException) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = false;
                if (this.f115013o) {
                    this.f115013o = false;
                    if (!this.f115011m && !this.f115012n) {
                        z10 = true;
                    }
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10 ? d(iOException) : iOException;
    }

    @l
    public final String u() {
        return this.f115000b.q().V();
    }

    @m
    public final Socket v() {
        f fVar = this.f115008j;
        Intrinsics.m(fVar);
        if (gc.f.f98161h && !Thread.holdsLock(fVar)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + fVar);
        }
        List<Reference<e>> listR = fVar.r();
        Iterator<Reference<e>> it = listR.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (Intrinsics.g(it.next().get(), this)) {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            throw new IllegalStateException("Check failed.");
        }
        listR.remove(i10);
        this.f115008j = null;
        if (listR.isEmpty()) {
            fVar.F(System.nanoTime());
            if (this.f115002d.c(fVar)) {
                return fVar.c();
            }
        }
        return null;
    }

    public final boolean w() {
        d dVar = this.f115007i;
        Intrinsics.m(dVar);
        return dVar.e();
    }

    public final void x(@m f fVar) {
        this.f115016r = fVar;
    }

    @l
    public okio.j y() {
        return this.f115004f;
    }

    @Override // okhttp3.e
    public boolean y1() {
        return this.f115005g.get();
    }

    @Override // okhttp3.e
    @l
    public d0 z() {
        return this.f115000b;
    }
}
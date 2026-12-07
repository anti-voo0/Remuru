package okhttp3.internal.http2;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.u;
import okio.a1;
import okio.c1;
import okio.f1;
import okio.n;
import qd.m;

/* JADX INFO: compiled from: Http2Stream.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 (2\u00020\u0001:\u0004;7=+B3\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0014J+\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020 ¢\u0006\u0004\b#\u0010\"J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\r\u0010(\u001a\u00020'¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b-\u0010.J\u001d\u00102\u001a\u00020\u001a2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u0002¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b4\u00105J\u0015\u00106\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b6\u0010.J\u000f\u00107\u001a\u00020\u001aH\u0000¢\u0006\u0004\b7\u00108J\u0015\u0010;\u001a\u00020\u001a2\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001aH\u0000¢\u0006\u0004\b=\u00108J\u000f\u0010>\u001a\u00020\u001aH\u0000¢\u0006\u0004\b>\u00108R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010\u0015\u001a\u0004\b?\u0010@R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010A\u001a\u0004\bB\u0010CR*\u0010H\u001a\u0002092\u0006\u0010D\u001a\u0002098\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\bE\u0010F\"\u0004\bG\u0010<R*\u0010K\u001a\u0002092\u0006\u0010D\u001a\u0002098\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010>\u001a\u0004\bI\u0010F\"\u0004\bJ\u0010<R*\u0010N\u001a\u0002092\u0006\u0010D\u001a\u0002098\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010>\u001a\u0004\bL\u0010F\"\u0004\bM\u0010<R*\u0010Q\u001a\u0002092\u0006\u0010D\u001a\u0002098\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010>\u001a\u0004\bO\u0010F\"\u0004\bP\u0010<R\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\t0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010SR\u0016\u0010V\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010UR\u001e\u00100\u001a\u00060WR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R\u001e\u0010a\u001a\u00060\\R\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u001e\u0010f\u001a\u00060bR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010c\u001a\u0004\bd\u0010eR\u001e\u0010h\u001a\u00060bR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010c\u001a\u0004\bg\u0010eR$\u0010\u000e\u001a\u0004\u0018\u00010\r8@@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010i\u001a\u0004\bX\u0010j\"\u0004\bk\u0010.R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010l\u001a\u0004\b]\u0010m\"\u0004\bn\u0010oR\u0011\u0010r\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bp\u0010qR\u0011\u0010t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\bs\u0010q¨\u0006u"}, d2 = {"Lokhttp3/internal/http2/h;", "", "", "id", "Lokhttp3/internal/http2/e;", "connection", "", "outFinished", "inFinished", "Lokhttp3/u;", "headers", "<init>", "(ILokhttp3/internal/http2/e;ZZLokhttp3/u;)V", "Lokhttp3/internal/http2/a;", "errorCode", "Ljava/io/IOException;", "errorException", "e", "(Lokhttp3/internal/http2/a;Ljava/io/IOException;)Z", "H", "()Lokhttp3/u;", "I", "", "Lokhttp3/internal/http2/b;", "responseHeaders", "flushHeaders", "", "K", "(Ljava/util/List;ZZ)V", "trailers", "g", "(Lokhttp3/u;)V", "Lokio/f1;", "x", "()Lokio/f1;", "L", "Lokio/c1;", "q", "()Lokio/c1;", "Lokio/a1;", "o", "()Lokio/a1;", "rstStatusCode", "d", "(Lokhttp3/internal/http2/a;Ljava/io/IOException;)V", "f", "(Lokhttp3/internal/http2/a;)V", "Lokio/n;", "source", "length", "y", "(Lokio/n;I)V", "z", "(Lokhttp3/u;Z)V", "A", "b", "()V", "", "delta", "a", "(J)V", "c", "J", "k", "()I", "Lokhttp3/internal/http2/e;", "h", "()Lokhttp3/internal/http2/e;", "<set-?>", "m", "()J", "E", "readBytesTotal", "l", "D", "readBytesAcknowledged", "t", "G", "writeBytesTotal", "s", "F", "writeBytesMaximum", "Ljava/util/ArrayDeque;", "Ljava/util/ArrayDeque;", "headersQueue", "Z", "hasResponseHeaders", "Lokhttp3/internal/http2/h$c;", "i", "Lokhttp3/internal/http2/h$c;", "r", "()Lokhttp3/internal/http2/h$c;", "Lokhttp3/internal/http2/h$b;", "j", "Lokhttp3/internal/http2/h$b;", "p", "()Lokhttp3/internal/http2/h$b;", "sink", "Lokhttp3/internal/http2/h$d;", "Lokhttp3/internal/http2/h$d;", "n", "()Lokhttp3/internal/http2/h$d;", "readTimeout", "u", "writeTimeout", "Lokhttp3/internal/http2/a;", "()Lokhttp3/internal/http2/a;", "B", "Ljava/io/IOException;", "()Ljava/io/IOException;", "C", "(Ljava/io/IOException;)V", "w", "()Z", "isOpen", "v", "isLocallyInitiated", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttp2Stream.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n*L\n1#1,688:1\n1#2:689\n615#3,4:690\n615#3,4:694\n563#3:698\n615#3,4:699\n615#3,4:703\n563#3:707\n563#3:708\n615#3,4:709\n563#3:713\n557#3:714\n*S KotlinDebug\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream\n*L\n176#1:690,4\n255#1:694,4\n263#1:698\n274#1:699,4\n281#1:703,4\n295#1:707\n305#1:708\n491#1:709,4\n637#1:713\n657#1:714\n*E\n"})
public final class h {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    public static final a f115311o = new a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final long f115312p = 16384;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f115313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e f115314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f115315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f115316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f115317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f115318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final ArrayDeque<u> f115319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f115320h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final c f115321i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final b f115322j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final d f115323k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final d f115324l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @m
    private okhttp3.internal.http2.a f115325m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @m
    private IOException f115326n;

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/http2/h$a;", "", "<init>", "()V", "", "EMIT_BUFFER_SIZE", "J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R\u0017\u0010%\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010&\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b!\u0010$R$\u0010-\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,R\"\u0010/\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001a\u0010\u001e\"\u0004\b.\u0010 ¨\u00060"}, d2 = {"Lokhttp3/internal/http2/h$c;", "Lokio/c1;", "", "maxByteCount", "", "finished", "<init>", "(Lokhttp3/internal/http2/h;JZ)V", "read", "", "k", "(J)V", "Lokio/l;", "sink", "byteCount", "D4", "(Lokio/l;J)J", "Lokio/n;", "source", "f", "(Lokio/n;J)V", "Lokio/f1;", "I", "()Lokio/f1;", "close", "()V", "a", "J", "b", "Z", "()Z", "h", "(Z)V", "c", "Lokio/l;", "d", "()Lokio/l;", "receiveBuffer", "readBuffer", "Lokhttp3/u;", "e", "Lokhttp3/u;", "()Lokhttp3/u;", "i", "(Lokhttp3/u;)V", "trailers", "g", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHttp2Stream.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokhttp3/internal/Util\n*L\n1#1,688:1\n1#2:689\n615#3,4:690\n615#3,4:694\n563#3:698\n563#3:699\n*S KotlinDebug\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSource\n*L\n407#1:690,4\n418#1:694,4\n458#1:698\n480#1:699\n*E\n"})
    public final class c implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f115332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f115333b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final okio.l f115334c = new okio.l();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final okio.l f115335d = new okio.l();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @m
        private u f115336e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f115337f;

        public c(long j10, boolean z10) {
            this.f115332a = j10;
            this.f115333b = z10;
        }

        private final void k(long j10) {
            h hVar = h.this;
            if (!gc.f.f98161h || !Thread.holdsLock(hVar)) {
                h.this.h().V0(j10);
                return;
            }
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + hVar);
        }

        @Override // okio.c1
        public long D4(@qd.l okio.l sink, long j10) throws IOException {
            IOException iOExceptionJ;
            boolean z10;
            long jD4;
            Intrinsics.p(sink, "sink");
            long j11 = 0;
            if (j10 < 0) {
                throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
            }
            while (true) {
                h hVar = h.this;
                synchronized (hVar) {
                    hVar.n().A();
                    try {
                        if (hVar.i() == null || this.f115333b) {
                            iOExceptionJ = null;
                        } else {
                            iOExceptionJ = hVar.j();
                            if (iOExceptionJ == null) {
                                okhttp3.internal.http2.a aVarI = hVar.i();
                                Intrinsics.m(aVarI);
                                iOExceptionJ = new StreamResetException(aVarI);
                            }
                        }
                        if (this.f115337f) {
                            throw new IOException("stream closed");
                        }
                        z10 = false;
                        if (this.f115335d.size() > j11) {
                            okio.l lVar = this.f115335d;
                            jD4 = lVar.D4(sink, Math.min(j10, lVar.size()));
                            hVar.E(hVar.m() + jD4);
                            long jM = hVar.m() - hVar.l();
                            if (iOExceptionJ == null && jM >= hVar.h().P().e() / 2) {
                                hVar.h().y1(hVar.k(), jM);
                                hVar.D(hVar.m());
                            }
                        } else {
                            if (!this.f115333b && iOExceptionJ == null) {
                                hVar.J();
                                z10 = true;
                            }
                            jD4 = -1;
                        }
                        hVar.n().I();
                        Unit unit = Unit.f107790a;
                    } finally {
                    }
                }
                if (!z10) {
                    if (jD4 != -1) {
                        return jD4;
                    }
                    if (iOExceptionJ == null) {
                        return -1L;
                    }
                    throw iOExceptionJ;
                }
                j11 = 0;
            }
        }

        @Override // okio.c1
        @qd.l
        public f1 I() {
            return h.this.n();
        }

        public final boolean a() {
            return this.f115337f;
        }

        public final boolean b() {
            return this.f115333b;
        }

        @qd.l
        public final okio.l c() {
            return this.f115335d;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long size;
            h hVar = h.this;
            synchronized (hVar) {
                this.f115337f = true;
                size = this.f115335d.size();
                this.f115335d.c();
                Intrinsics.n(hVar, "null cannot be cast to non-null type java.lang.Object");
                hVar.notifyAll();
                Unit unit = Unit.f107790a;
            }
            if (size > 0) {
                k(size);
            }
            h.this.b();
        }

        @qd.l
        public final okio.l d() {
            return this.f115334c;
        }

        @m
        public final u e() {
            return this.f115336e;
        }

        public final void f(@qd.l n source, long j10) throws IOException {
            boolean z10;
            boolean z11;
            Intrinsics.p(source, "source");
            h hVar = h.this;
            if (gc.f.f98161h && Thread.holdsLock(hVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + hVar);
            }
            long j11 = j10;
            while (j11 > 0) {
                synchronized (h.this) {
                    z10 = this.f115333b;
                    z11 = this.f115335d.size() + j11 > this.f115332a;
                    Unit unit = Unit.f107790a;
                }
                if (z11) {
                    source.skip(j11);
                    h.this.f(okhttp3.internal.http2.a.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z10) {
                    source.skip(j11);
                    return;
                }
                long jD4 = source.D4(this.f115334c, j11);
                if (jD4 == -1) {
                    throw new EOFException();
                }
                j11 -= jD4;
                h hVar2 = h.this;
                synchronized (hVar2) {
                    try {
                        if (this.f115337f) {
                            this.f115334c.c();
                        } else {
                            boolean z12 = this.f115335d.size() == 0;
                            this.f115335d.o3(this.f115334c);
                            if (z12) {
                                Intrinsics.n(hVar2, "null cannot be cast to non-null type java.lang.Object");
                                hVar2.notifyAll();
                            }
                        }
                    } finally {
                    }
                }
            }
            k(j10);
        }

        public final void g(boolean z10) {
            this.f115337f = z10;
        }

        public final void h(boolean z10) {
            this.f115333b = z10;
        }

        public final void i(@m u uVar) {
            this.f115336e = uVar;
        }
    }

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Lokhttp3/internal/http2/h$d;", "Lokio/j;", "<init>", "(Lokhttp3/internal/http2/h;)V", "", "G", "()V", "Ljava/io/IOException;", "cause", "C", "(Ljava/io/IOException;)Ljava/io/IOException;", "I", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class d extends okio.j {
        public d() {
        }

        @Override // okio.j
        @qd.l
        protected IOException C(@m IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // okio.j
        protected void G() {
            h.this.f(okhttp3.internal.http2.a.CANCEL);
            h.this.h().v0();
        }

        public final void I() throws IOException {
            if (B()) {
                throw C(null);
            }
        }
    }

    public h(int i10, @qd.l e connection, boolean z10, boolean z11, @m u uVar) {
        Intrinsics.p(connection, "connection");
        this.f115313a = i10;
        this.f115314b = connection;
        this.f115318f = connection.Q().e();
        ArrayDeque<u> arrayDeque = new ArrayDeque<>();
        this.f115319g = arrayDeque;
        this.f115321i = new c(connection.P().e(), z11);
        this.f115322j = new b(z10);
        this.f115323k = new d();
        this.f115324l = new d();
        if (uVar == null) {
            if (!v()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (v()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(uVar);
        }
    }

    private final boolean e(okhttp3.internal.http2.a aVar, IOException iOException) {
        if (gc.f.f98161h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (this.f115325m != null) {
                return false;
            }
            this.f115325m = aVar;
            this.f115326n = iOException;
            notifyAll();
            if (this.f115321i.b() && this.f115322j.c()) {
                return false;
            }
            Unit unit = Unit.f107790a;
            this.f115314b.t0(this.f115313a);
            return true;
        }
    }

    public final synchronized void A(@qd.l okhttp3.internal.http2.a errorCode) {
        Intrinsics.p(errorCode, "errorCode");
        if (this.f115325m == null) {
            this.f115325m = errorCode;
            notifyAll();
        }
    }

    public final void B(@m okhttp3.internal.http2.a aVar) {
        this.f115325m = aVar;
    }

    public final void C(@m IOException iOException) {
        this.f115326n = iOException;
    }

    public final void D(long j10) {
        this.f115316d = j10;
    }

    public final void E(long j10) {
        this.f115315c = j10;
    }

    public final void F(long j10) {
        this.f115318f = j10;
    }

    public final void G(long j10) {
        this.f115317e = j10;
    }

    @qd.l
    public final synchronized u H() throws IOException {
        u uVarRemoveFirst;
        this.f115323k.A();
        while (this.f115319g.isEmpty() && this.f115325m == null) {
            try {
                J();
            } catch (Throwable th) {
                this.f115323k.I();
                throw th;
            }
        }
        this.f115323k.I();
        if (this.f115319g.isEmpty()) {
            IOException iOException = this.f115326n;
            if (iOException != null) {
                throw iOException;
            }
            okhttp3.internal.http2.a aVar = this.f115325m;
            Intrinsics.m(aVar);
            throw new StreamResetException(aVar);
        }
        uVarRemoveFirst = this.f115319g.removeFirst();
        Intrinsics.o(uVarRemoveFirst, "headersQueue.removeFirst()");
        return uVarRemoveFirst;
    }

    @qd.l
    public final synchronized u I() throws IOException {
        u uVarE;
        if (!this.f115321i.b() || !this.f115321i.d().c4() || !this.f115321i.c().c4()) {
            if (this.f115325m == null) {
                throw new IllegalStateException("too early; can't read the trailers yet");
            }
            IOException iOException = this.f115326n;
            if (iOException != null) {
                throw iOException;
            }
            okhttp3.internal.http2.a aVar = this.f115325m;
            Intrinsics.m(aVar);
            throw new StreamResetException(aVar);
        }
        uVarE = this.f115321i.e();
        if (uVarE == null) {
            uVarE = gc.f.f98155b;
        }
        return uVarE;
    }

    public final void J() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final void K(@qd.l List<okhttp3.internal.http2.b> responseHeaders, boolean z10, boolean z11) throws IOException {
        boolean z12;
        Intrinsics.p(responseHeaders, "responseHeaders");
        if (gc.f.f98161h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                this.f115320h = true;
                if (z10) {
                    this.f115322j.f(true);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z11) {
            synchronized (this.f115314b) {
                z12 = this.f115314b.c0() >= this.f115314b.b0();
            }
            z11 = z12;
        }
        this.f115314b.b1(this.f115313a, z10, responseHeaders);
        if (z11) {
            this.f115314b.flush();
        }
    }

    @qd.l
    public final f1 L() {
        return this.f115324l;
    }

    public final void a(long j10) {
        this.f115318f += j10;
        if (j10 > 0) {
            notifyAll();
        }
    }

    public final void b() throws IOException {
        boolean z10;
        boolean zW;
        if (gc.f.f98161h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                z10 = !this.f115321i.b() && this.f115321i.a() && (this.f115322j.c() || this.f115322j.b());
                zW = w();
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            d(okhttp3.internal.http2.a.CANCEL, null);
        } else {
            if (zW) {
                return;
            }
            this.f115314b.t0(this.f115313a);
        }
    }

    public final void c() throws IOException {
        if (this.f115322j.b()) {
            throw new IOException("stream closed");
        }
        if (this.f115322j.c()) {
            throw new IOException("stream finished");
        }
        if (this.f115325m != null) {
            IOException iOException = this.f115326n;
            if (iOException != null) {
                throw iOException;
            }
            okhttp3.internal.http2.a aVar = this.f115325m;
            Intrinsics.m(aVar);
            throw new StreamResetException(aVar);
        }
    }

    public final void d(@qd.l okhttp3.internal.http2.a rstStatusCode, @m IOException iOException) throws IOException {
        Intrinsics.p(rstStatusCode, "rstStatusCode");
        if (e(rstStatusCode, iOException)) {
            this.f115314b.r1(this.f115313a, rstStatusCode);
        }
    }

    public final void f(@qd.l okhttp3.internal.http2.a errorCode) {
        Intrinsics.p(errorCode, "errorCode");
        if (e(errorCode, null)) {
            this.f115314b.u1(this.f115313a, errorCode);
        }
    }

    public final void g(@qd.l u trailers) {
        Intrinsics.p(trailers, "trailers");
        synchronized (this) {
            if (this.f115322j.c()) {
                throw new IllegalStateException("already finished");
            }
            if (trailers.size() == 0) {
                throw new IllegalArgumentException("trailers.size() == 0");
            }
            this.f115322j.g(trailers);
            Unit unit = Unit.f107790a;
        }
    }

    @qd.l
    public final e h() {
        return this.f115314b;
    }

    @m
    public final synchronized okhttp3.internal.http2.a i() {
        return this.f115325m;
    }

    @m
    public final IOException j() {
        return this.f115326n;
    }

    public final int k() {
        return this.f115313a;
    }

    public final long l() {
        return this.f115316d;
    }

    public final long m() {
        return this.f115315c;
    }

    @qd.l
    public final d n() {
        return this.f115323k;
    }

    @qd.l
    public final a1 o() {
        synchronized (this) {
            try {
                if (!this.f115320h && !v()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f115322j;
    }

    @qd.l
    public final b p() {
        return this.f115322j;
    }

    @qd.l
    public final c1 q() {
        return this.f115321i;
    }

    @qd.l
    public final c r() {
        return this.f115321i;
    }

    public final long s() {
        return this.f115318f;
    }

    public final long t() {
        return this.f115317e;
    }

    @qd.l
    public final d u() {
        return this.f115324l;
    }

    public final boolean v() {
        return this.f115314b.D() == ((this.f115313a & 1) == 1);
    }

    public final synchronized boolean w() {
        try {
            if (this.f115325m != null) {
                return false;
            }
            if (this.f115321i.b() || this.f115321i.a()) {
                if (this.f115322j.c() || this.f115322j.b()) {
                    if (this.f115320h) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @qd.l
    public final f1 x() {
        return this.f115323k;
    }

    public final void y(@qd.l n source, int i10) throws IOException {
        Intrinsics.p(source, "source");
        if (!gc.f.f98161h || !Thread.holdsLock(this)) {
            this.f115321i.f(source, i10);
            return;
        }
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void z(@qd.l u headers, boolean z10) {
        boolean zW;
        Intrinsics.p(headers, "headers");
        if (gc.f.f98161h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.f115320h && z10) {
                    this.f115321i.i(headers);
                } else {
                    this.f115320h = true;
                    this.f115319g.add(headers);
                }
                if (z10) {
                    this.f115321i.h(true);
                }
                zW = w();
                notifyAll();
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zW) {
            return;
        }
        this.f115314b.t0(this.f115313a);
    }

    /* JADX INFO: compiled from: Http2Stream.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\tR\u0014\u0010\u001c\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010#\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010%\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018\"\u0004\b$\u0010\t¨\u0006&"}, d2 = {"Lokhttp3/internal/http2/h$b;", "Lokio/a1;", "", "finished", "<init>", "(Lokhttp3/internal/http2/h;Z)V", "outFinishedOnLastFrame", "", "a", "(Z)V", "Lokio/l;", "source", "", "byteCount", "m3", "(Lokio/l;J)V", "flush", "()V", "Lokio/f1;", "I", "()Lokio/f1;", "close", "Z", "c", "()Z", "f", "b", "Lokio/l;", "sendBuffer", "Lokhttp3/u;", "Lokhttp3/u;", "d", "()Lokhttp3/u;", "g", "(Lokhttp3/u;)V", "trailers", "e", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHttp2Stream.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSink\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,688:1\n615#2,4:689\n615#2,4:693\n615#2,4:697\n*S KotlinDebug\n*F\n+ 1 Http2Stream.kt\nokhttp3/internal/http2/Http2Stream$FramingSink\n*L\n528#1:689,4\n573#1:693,4\n589#1:697,4\n*E\n"})
    public final class b implements a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f115327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final okio.l f115328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @m
        private u f115329c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f115330d;

        public b(boolean z10) {
            this.f115327a = z10;
            this.f115328b = new okio.l();
        }

        /* JADX WARN: Finally extract failed */
        private final void a(boolean z10) throws IOException {
            long jMin;
            boolean z11;
            h hVar = h.this;
            synchronized (hVar) {
                try {
                    hVar.u().A();
                    while (hVar.t() >= hVar.s() && !this.f115327a && !this.f115330d && hVar.i() == null) {
                        try {
                            hVar.J();
                        } catch (Throwable th) {
                            hVar.u().I();
                            throw th;
                        }
                    }
                    hVar.u().I();
                    hVar.c();
                    jMin = Math.min(hVar.s() - hVar.t(), this.f115328b.size());
                    hVar.G(hVar.t() + jMin);
                    z11 = z10 && jMin == this.f115328b.size();
                    Unit unit = Unit.f107790a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            h.this.u().A();
            try {
                h.this.h().W0(h.this.k(), z11, this.f115328b, jMin);
            } finally {
                h.this.u().I();
            }
        }

        @Override // okio.a1
        @qd.l
        public f1 I() {
            return h.this.u();
        }

        public final boolean b() {
            return this.f115330d;
        }

        public final boolean c() {
            return this.f115327a;
        }

        @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            h hVar = h.this;
            if (gc.f.f98161h && Thread.holdsLock(hVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + hVar);
            }
            h hVar2 = h.this;
            synchronized (hVar2) {
                if (this.f115330d) {
                    return;
                }
                boolean z10 = hVar2.i() == null;
                Unit unit = Unit.f107790a;
                if (!h.this.p().f115327a) {
                    boolean z11 = this.f115328b.size() > 0;
                    if (this.f115329c != null) {
                        while (this.f115328b.size() > 0) {
                            a(false);
                        }
                        e eVarH = h.this.h();
                        int iK = h.this.k();
                        u uVar = this.f115329c;
                        Intrinsics.m(uVar);
                        eVarH.b1(iK, z10, gc.f.b0(uVar));
                    } else if (z11) {
                        while (this.f115328b.size() > 0) {
                            a(true);
                        }
                    } else if (z10) {
                        h.this.h().W0(h.this.k(), true, null, 0L);
                    }
                }
                synchronized (h.this) {
                    this.f115330d = true;
                    Unit unit2 = Unit.f107790a;
                }
                h.this.h().flush();
                h.this.b();
            }
        }

        @m
        public final u d() {
            return this.f115329c;
        }

        public final void e(boolean z10) {
            this.f115330d = z10;
        }

        public final void f(boolean z10) {
            this.f115327a = z10;
        }

        @Override // okio.a1, java.io.Flushable
        public void flush() throws IOException {
            h hVar = h.this;
            if (gc.f.f98161h && Thread.holdsLock(hVar)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + hVar);
            }
            h hVar2 = h.this;
            synchronized (hVar2) {
                hVar2.c();
                Unit unit = Unit.f107790a;
            }
            while (this.f115328b.size() > 0) {
                a(false);
                h.this.h().flush();
            }
        }

        public final void g(@m u uVar) {
            this.f115329c = uVar;
        }

        @Override // okio.a1
        public void m3(@qd.l okio.l source, long j10) throws IOException {
            Intrinsics.p(source, "source");
            h hVar = h.this;
            if (!gc.f.f98161h || !Thread.holdsLock(hVar)) {
                this.f115328b.m3(source, j10);
                while (this.f115328b.size() >= 16384) {
                    a(false);
                }
            } else {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + hVar);
            }
        }

        public /* synthetic */ b(h hVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? false : z10);
        }
    }
}
package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.internal.ws.e;
import okhttp3.r;
import okhttp3.u;
import okio.a1;
import okio.c1;
import okio.m0;
import okio.x;
import okio.y;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Exchange.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u000270B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\r\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u0015¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\r\u0010,\u001a\u00020+¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u000e¢\u0006\u0004\b.\u0010\u001bJ\r\u0010/\u001a\u00020\u000e¢\u0006\u0004\b/\u0010\u001bJ\r\u00100\u001a\u00020\u000e¢\u0006\u0004\b0\u0010\u001bJ\r\u00101\u001a\u00020\u000e¢\u0006\u0004\b1\u0010\u001bJ9\u00107\u001a\u00028\u0000\"\n\b\u0000\u00102*\u0004\u0018\u00010\f2\u0006\u00104\u001a\u0002032\u0006\u00105\u001a\u00020\u00152\u0006\u00106\u001a\u00020\u00152\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u000e¢\u0006\u0004\b9\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010CR$\u0010H\u001a\u00020\u00152\u0006\u0010D\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\r\u0010E\u001a\u0004\bF\u0010GR$\u0010J\u001a\u00020\u00152\u0006\u0010D\u001a\u00020\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001a\u0010E\u001a\u0004\bI\u0010GR\u001a\u0010O\u001a\u00020K8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010L\u001a\u0004\bM\u0010NR\u0014\u0010Q\u001a\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bP\u0010G¨\u0006R"}, d2 = {"Lokhttp3/internal/connection/c;", "", "Lokhttp3/internal/connection/e;", "call", "Lokhttp3/r;", "eventListener", "Lokhttp3/internal/connection/d;", "finder", "Lokhttp3/internal/http/d;", "codec", "<init>", "(Lokhttp3/internal/connection/e;Lokhttp3/r;Lokhttp3/internal/connection/d;Lokhttp3/internal/http/d;)V", "Ljava/io/IOException;", "e", "", "u", "(Ljava/io/IOException;)V", "Lokhttp3/d0;", "request", "x", "(Lokhttp3/d0;)V", "", "duplex", "Lokio/a1;", "c", "(Lokhttp3/d0;Z)Lokio/a1;", "f", "()V", "t", "expectContinue", "Lokhttp3/f0$a;", "r", "(Z)Lokhttp3/f0$a;", "Lokhttp3/f0;", "response", "s", "(Lokhttp3/f0;)V", "Lokhttp3/g0;", "q", "(Lokhttp3/f0;)Lokhttp3/g0;", "Lokhttp3/u;", "v", "()Lokhttp3/u;", "Lokhttp3/internal/ws/e$d;", "n", "()Lokhttp3/internal/ws/e$d;", "w", "o", "b", "d", "E", "", "bytesRead", "responseDone", "requestDone", "a", "(JZZLjava/io/IOException;)Ljava/io/IOException;", "p", "Lokhttp3/internal/connection/e;", "g", "()Lokhttp3/internal/connection/e;", "Lokhttp3/r;", "i", "()Lokhttp3/r;", "Lokhttp3/internal/connection/d;", "j", "()Lokhttp3/internal/connection/d;", "Lokhttp3/internal/http/d;", "<set-?>", "Z", "m", "()Z", "isDuplex", "k", "hasFailure", "Lokhttp3/internal/connection/f;", "Lokhttp3/internal/connection/f;", "h", "()Lokhttp3/internal/connection/f;", "connection", "l", "isCoalescedConnection", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final e f114971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final r f114972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final d f114973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final okhttp3.internal.http.d f114974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f114975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f114976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final f f114977g;

    /* JADX INFO: compiled from: Exchange.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00028\u0000\"\n\b\u0000\u0010\t*\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0017R\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001e"}, d2 = {"Lokhttp3/internal/connection/c$a;", "Lokio/x;", "Lokio/a1;", "delegate", "", "contentLength", "<init>", "(Lokhttp3/internal/connection/c;Lokio/a1;J)V", "Ljava/io/IOException;", "E", "e", "c", "(Ljava/io/IOException;)Ljava/io/IOException;", "Lokio/l;", "source", "byteCount", "", "m3", "(Lokio/l;J)V", "flush", "()V", "close", "b", "J", "", "Z", "completed", "d", "bytesReceived", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExchange.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Exchange.kt\nokhttp3/internal/connection/Exchange$RequestBodySink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
    private final class a extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f114978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f114979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f114980d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f114981e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ c f114982f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@l c cVar, a1 delegate, long j10) {
            super(delegate);
            Intrinsics.p(delegate, "delegate");
            this.f114982f = cVar;
            this.f114978b = j10;
        }

        private final <E extends IOException> E c(E e10) {
            if (this.f114979c) {
                return e10;
            }
            this.f114979c = true;
            return (E) this.f114982f.a(this.f114980d, false, true, e10);
        }

        @Override // okio.x, okio.a1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f114981e) {
                return;
            }
            this.f114981e = true;
            long j10 = this.f114978b;
            if (j10 != -1 && this.f114980d != j10) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                c(null);
            } catch (IOException e10) {
                throw c(e10);
            }
        }

        @Override // okio.x, okio.a1, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e10) {
                throw c(e10);
            }
        }

        @Override // okio.x, okio.a1
        public void m3(@l okio.l source, long j10) throws IOException {
            Intrinsics.p(source, "source");
            if (this.f114981e) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f114978b;
            if (j11 == -1 || this.f114980d + j10 <= j11) {
                try {
                    super.m3(source, j10);
                    this.f114980d += j10;
                    return;
                } catch (IOException e10) {
                    throw c(e10);
                }
            }
            throw new ProtocolException("expected " + this.f114978b + " bytes but received " + (this.f114980d + j10));
        }
    }

    /* JADX INFO: compiled from: Exchange.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00028\u0000\"\n\b\u0000\u0010\u0011*\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001a¨\u0006\u001f"}, d2 = {"Lokhttp3/internal/connection/c$b;", "Lokio/y;", "Lokio/c1;", "delegate", "", "contentLength", "<init>", "(Lokhttp3/internal/connection/c;Lokio/c1;J)V", "Lokio/l;", "sink", "byteCount", "D4", "(Lokio/l;J)J", "", "close", "()V", "Ljava/io/IOException;", "E", "e", "c", "(Ljava/io/IOException;)Ljava/io/IOException;", "b", "J", "bytesReceived", "", "d", "Z", "invokeStartEvent", "completed", "f", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExchange.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Exchange.kt\nokhttp3/internal/connection/Exchange$ResponseBodySource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,333:1\n1#2:334\n*E\n"})
    public final class b extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f114983b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f114984c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f114985d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f114986e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f114987f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ c f114988g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@l c cVar, c1 delegate, long j10) {
            super(delegate);
            Intrinsics.p(delegate, "delegate");
            this.f114988g = cVar;
            this.f114983b = j10;
            this.f114985d = true;
            if (j10 == 0) {
                c(null);
            }
        }

        @Override // okio.y, okio.c1
        public long D4(@l okio.l sink, long j10) throws IOException {
            Intrinsics.p(sink, "sink");
            if (this.f114987f) {
                throw new IllegalStateException("closed");
            }
            try {
                long jD4 = b().D4(sink, j10);
                if (this.f114985d) {
                    this.f114985d = false;
                    this.f114988g.i().w(this.f114988g.g());
                }
                if (jD4 == -1) {
                    c(null);
                    return -1L;
                }
                long j11 = this.f114984c + jD4;
                long j12 = this.f114983b;
                if (j12 != -1 && j11 > j12) {
                    throw new ProtocolException("expected " + this.f114983b + " bytes but received " + j11);
                }
                this.f114984c = j11;
                if (j11 == j12) {
                    c(null);
                }
                return jD4;
            } catch (IOException e10) {
                throw c(e10);
            }
        }

        public final <E extends IOException> E c(E e10) {
            if (this.f114986e) {
                return e10;
            }
            this.f114986e = true;
            if (e10 == null && this.f114985d) {
                this.f114985d = false;
                this.f114988g.i().w(this.f114988g.g());
            }
            return (E) this.f114988g.a(this.f114984c, true, false, e10);
        }

        @Override // okio.y, okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f114987f) {
                return;
            }
            this.f114987f = true;
            try {
                super.close();
                c(null);
            } catch (IOException e10) {
                throw c(e10);
            }
        }
    }

    public c(@l e call, @l r eventListener, @l d finder, @l okhttp3.internal.http.d codec) {
        Intrinsics.p(call, "call");
        Intrinsics.p(eventListener, "eventListener");
        Intrinsics.p(finder, "finder");
        Intrinsics.p(codec, "codec");
        this.f114971a = call;
        this.f114972b = eventListener;
        this.f114973c = finder;
        this.f114974d = codec;
        this.f114977g = codec.c();
    }

    private final void u(IOException iOException) {
        this.f114976f = true;
        this.f114973c.h(iOException);
        this.f114974d.c().K(this.f114971a, iOException);
    }

    public final <E extends IOException> E a(long j10, boolean z10, boolean z11, E e10) {
        if (e10 != null) {
            u(e10);
        }
        if (z11) {
            if (e10 != null) {
                this.f114972b.s(this.f114971a, e10);
            } else {
                this.f114972b.q(this.f114971a, j10);
            }
        }
        if (z10) {
            if (e10 != null) {
                this.f114972b.x(this.f114971a, e10);
            } else {
                this.f114972b.v(this.f114971a, j10);
            }
        }
        return (E) this.f114971a.s(this, z11, z10, e10);
    }

    public final void b() {
        this.f114974d.cancel();
    }

    @l
    public final a1 c(@l d0 request, boolean z10) throws IOException {
        Intrinsics.p(request, "request");
        this.f114975e = z10;
        e0 e0VarF = request.f();
        Intrinsics.m(e0VarF);
        long jA = e0VarF.a();
        this.f114972b.r(this.f114971a);
        return new a(this, this.f114974d.d(request, jA), jA);
    }

    public final void d() {
        this.f114974d.cancel();
        this.f114971a.s(this, true, true, null);
    }

    public final void e() throws IOException {
        try {
            this.f114974d.a();
        } catch (IOException e10) {
            this.f114972b.s(this.f114971a, e10);
            u(e10);
            throw e10;
        }
    }

    public final void f() throws IOException {
        try {
            this.f114974d.e();
        } catch (IOException e10) {
            this.f114972b.s(this.f114971a, e10);
            u(e10);
            throw e10;
        }
    }

    @l
    public final e g() {
        return this.f114971a;
    }

    @l
    public final f h() {
        return this.f114977g;
    }

    @l
    public final r i() {
        return this.f114972b;
    }

    @l
    public final d j() {
        return this.f114973c;
    }

    public final boolean k() {
        return this.f114976f;
    }

    public final boolean l() {
        return !Intrinsics.g(this.f114973c.d().w().F(), this.f114977g.a().d().w().F());
    }

    public final boolean m() {
        return this.f114975e;
    }

    @l
    public final e.d n() throws SocketException {
        this.f114971a.A();
        return this.f114974d.c().B(this);
    }

    public final void o() {
        this.f114974d.c().D();
    }

    public final void p() {
        this.f114971a.s(this, true, false, null);
    }

    @l
    public final g0 q(@l f0 response) throws IOException {
        Intrinsics.p(response, "response");
        try {
            String strD = response.D("Content-Type", null);
            long jF = this.f114974d.f(response);
            return new okhttp3.internal.http.h(strD, jF, m0.e(new b(this, this.f114974d.b(response), jF)));
        } catch (IOException e10) {
            this.f114972b.x(this.f114971a, e10);
            u(e10);
            throw e10;
        }
    }

    @m
    public final f0.a r(boolean z10) throws IOException {
        try {
            f0.a aVarH = this.f114974d.h(z10);
            if (aVarH == null) {
                return aVarH;
            }
            aVarH.x(this);
            return aVarH;
        } catch (IOException e10) {
            this.f114972b.x(this.f114971a, e10);
            u(e10);
            throw e10;
        }
    }

    public final void s(@l f0 response) {
        Intrinsics.p(response, "response");
        this.f114972b.y(this.f114971a, response);
    }

    public final void t() {
        this.f114972b.z(this.f114971a);
    }

    @l
    public final u v() throws IOException {
        return this.f114974d.i();
    }

    public final void w() {
        a(-1L, true, true, null);
    }

    public final void x(@l d0 request) throws IOException {
        Intrinsics.p(request, "request");
        try {
            this.f114972b.u(this.f114971a);
            this.f114974d.g(request);
            this.f114972b.t(this.f114971a, request);
        } catch (IOException e10) {
            this.f114972b.s(this.f114971a, e10);
            u(e10);
            throw e10;
        }
    }
}
package okhttp3;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.c1;
import okio.f1;
import okio.m0;
import okio.o;
import okio.q0;

/* JADX INFO: compiled from: MultipartReader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0003\u0015\u0017\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010&R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010&R\u001c\u0010+\u001a\b\u0018\u00010)R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010*¨\u0006-"}, d2 = {"Lokhttp3/z;", "Ljava/io/Closeable;", "Lokio/n;", "source", "", "boundary", "<init>", "(Lokio/n;Ljava/lang/String;)V", "Lokhttp3/g0;", "response", "(Lokhttp3/g0;)V", "", "maxResult", "g", "(J)J", "Lokhttp3/z$b;", "h", "()Lokhttp3/z$b;", "", "close", "()V", "a", "Lokio/n;", "b", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Lokio/o;", "c", "Lokio/o;", "dashDashBoundary", "d", "crlfDashDashBoundary", "", "e", "I", "partCount", "", "Z", "closed", "noMoreParts", "Lokhttp3/z$c;", "Lokhttp3/z$c;", "currentPart", "i", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultipartReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1#2:211\n*E\n"})
public final class z implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final a f115695i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final q0 f115696j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final okio.n f115697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final String f115698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final okio.o f115699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final okio.o f115700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f115701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f115702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f115703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private c f115704h;

    /* JADX INFO: compiled from: MultipartReader.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lokhttp3/z$a;", "", "<init>", "()V", "Lokio/q0;", "afterBoundaryOptions", "Lokio/q0;", "a", "()Lokio/q0;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final q0 a() {
            return z.f115696j;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: MultipartReader.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010¨\u0006\u0011"}, d2 = {"Lokhttp3/z$b;", "Ljava/io/Closeable;", "Lokhttp3/u;", "headers", "Lokio/n;", "body", "<init>", "(Lokhttp3/u;Lokio/n;)V", "", "close", "()V", "a", "Lokhttp3/u;", "b", "()Lokhttp3/u;", "Lokio/n;", "()Lokio/n;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b implements Closeable, AutoCloseable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final u f115705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final okio.n f115706b;

        public b(@qd.l u headers, @qd.l okio.n body) {
            Intrinsics.p(headers, "headers");
            Intrinsics.p(body, "body");
            this.f115705a = headers;
            this.f115706b = body;
        }

        @qd.l
        @JvmName(name = "body")
        public final okio.n a() {
            return this.f115706b;
        }

        @qd.l
        @JvmName(name = "headers")
        public final u b() {
            return this.f115705a;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f115706b.close();
        }
    }

    /* JADX INFO: compiled from: MultipartReader.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lokhttp3/z$c;", "Lokio/c1;", "<init>", "(Lokhttp3/z;)V", "", "close", "()V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "Lokio/f1;", "I", "()Lokio/f1;", "a", "Lokio/f1;", "timeout", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMultipartReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader$PartSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Timeout.kt\nokio/Timeout\n*L\n1#1,210:1\n1#2:211\n268#3,26:212\n*S KotlinDebug\n*F\n+ 1 MultipartReader.kt\nokhttp3/MultipartReader$PartSource\n*L\n159#1:212,26\n*E\n"})
    private final class c implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final f1 f115707a = new f1();

        public c() {
        }

        @Override // okio.c1
        public long D4(@qd.l okio.l sink, long j10) {
            long j11;
            Intrinsics.p(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
            }
            if (!Intrinsics.g(z.this.f115704h, this)) {
                throw new IllegalStateException("closed");
            }
            f1 f1VarI = z.this.f115697a.I();
            f1 f1Var = this.f115707a;
            z zVar = z.this;
            long jL = f1VarI.l();
            long jA = f1.f115746e.a(f1Var.l(), f1VarI.l());
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            f1VarI.k(jA, timeUnit);
            if (!f1VarI.h()) {
                if (f1Var.h()) {
                    f1VarI.g(f1Var.f());
                }
                try {
                    long jG = zVar.g(j10);
                    long jD4 = jG == 0 ? -1L : zVar.f115697a.D4(sink, jG);
                    f1VarI.k(jL, timeUnit);
                    if (f1Var.h()) {
                        f1VarI.c();
                    }
                    return jD4;
                } catch (Throwable th) {
                    f1VarI.k(jL, TimeUnit.NANOSECONDS);
                    if (f1Var.h()) {
                        f1VarI.c();
                    }
                    throw th;
                }
            }
            long jF = f1VarI.f();
            if (f1Var.h()) {
                j11 = 0;
                f1VarI.g(Math.min(f1VarI.f(), f1Var.f()));
            } else {
                j11 = 0;
            }
            try {
                long jG2 = zVar.g(j10);
                long jD42 = jG2 == j11 ? -1L : zVar.f115697a.D4(sink, jG2);
                f1VarI.k(jL, timeUnit);
                if (f1Var.h()) {
                    f1VarI.g(jF);
                }
                return jD42;
            } catch (Throwable th2) {
                f1VarI.k(jL, TimeUnit.NANOSECONDS);
                if (f1Var.h()) {
                    f1VarI.g(jF);
                }
                throw th2;
            }
        }

        @Override // okio.c1
        @qd.l
        public f1 I() {
            return this.f115707a;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (Intrinsics.g(z.this.f115704h, this)) {
                z.this.f115704h = null;
            }
        }
    }

    static {
        q0.a aVar = q0.f115920e;
        o.a aVar2 = okio.o.f115904d;
        f115696j = aVar.d(aVar2.l("\r\n"), aVar2.l("--"), aVar2.l(" "), aVar2.l("\t"));
    }

    public z(@qd.l okio.n source, @qd.l String boundary) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(boundary, "boundary");
        this.f115697a = source;
        this.f115698b = boundary;
        okio.l lVar = new okio.l();
        lVar.h1("--");
        lVar.h1(boundary);
        this.f115699c = lVar.j2();
        okio.l lVar2 = new okio.l();
        lVar2.h1("\r\n--");
        lVar2.h1(boundary);
        this.f115700d = lVar2.j2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long g(long j10) throws IOException {
        this.f115697a.M3(this.f115700d.s());
        long jJ0 = this.f115697a.getBuffer().J0(this.f115700d);
        return jJ0 == -1 ? Math.min(j10, (this.f115697a.getBuffer().size() - ((long) this.f115700d.s())) + 1) : Math.min(j10, jJ0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f115702f) {
            return;
        }
        this.f115702f = true;
        this.f115704h = null;
        this.f115697a.close();
    }

    @qd.l
    @JvmName(name = "boundary")
    public final String f() {
        return this.f115698b;
    }

    @qd.m
    public final b h() throws IOException {
        if (this.f115702f) {
            throw new IllegalStateException("closed");
        }
        if (this.f115703g) {
            return null;
        }
        if (this.f115701e == 0 && this.f115697a.Y0(0L, this.f115699c)) {
            this.f115697a.skip(this.f115699c.s());
        } else {
            while (true) {
                long jG = g(PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                if (jG == 0) {
                    break;
                }
                this.f115697a.skip(jG);
            }
            this.f115697a.skip(this.f115700d.s());
        }
        boolean z10 = false;
        while (true) {
            int iN4 = this.f115697a.N4(f115696j);
            if (iN4 == -1) {
                throw new ProtocolException("unexpected characters after boundary");
            }
            if (iN4 == 0) {
                this.f115701e++;
                u uVarB = new okhttp3.internal.http1.a(this.f115697a).b();
                c cVar = new c();
                this.f115704h = cVar;
                return new b(uVarB, m0.e(cVar));
            }
            if (iN4 == 1) {
                if (z10) {
                    throw new ProtocolException("unexpected characters after boundary");
                }
                if (this.f115701e == 0) {
                    throw new ProtocolException("expected at least 1 part");
                }
                this.f115703g = true;
                return null;
            }
            if (iN4 == 2 || iN4 == 3) {
                z10 = true;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public z(@qd.l g0 response) throws IOException {
        String strI;
        Intrinsics.p(response, "response");
        okio.n nVarSource = response.source();
        x xVarH = response.h();
        if (xVarH != null && (strI = xVarH.i("boundary")) != null) {
            this(nVarSource, strI);
            return;
        }
        throw new ProtocolException("expected the Content-Type to have a boundary parameter");
    }
}
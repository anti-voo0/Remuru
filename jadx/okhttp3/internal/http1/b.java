package okhttp3.internal.http1;

import androidx.camera.camera2.internal.q2;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.internal.http.i;
import okhttp3.internal.http.k;
import okhttp3.u;
import okhttp3.v;
import okio.a1;
import okio.c1;
import okio.f1;
import okio.n;
import okio.z;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Http1ExchangeCodec.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 V2\u00020\u0001:\u00073-@#2+'B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010#\u001a\u00020\f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00102\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u001dH\u0016¢\u0006\u0004\b2\u0010&J\u000f\u00103\u001a\u00020\u001dH\u0016¢\u0006\u0004\b3\u0010&J\u001d\u00107\u001a\u00020\u001d2\u0006\u00104\u001a\u00020/2\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0019\u0010<\u001a\u0004\u0018\u00010;2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b>\u0010?R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010B\u001a\u0004\b@\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010DR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010ER\u0016\u0010H\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010GR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010JR\u0018\u0010M\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010LR\u0018\u0010P\u001a\u000209*\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bN\u0010OR\u0018\u0010P\u001a\u000209*\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010RR\u0011\u0010U\u001a\u0002098F¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006W"}, d2 = {"Lokhttp3/internal/http1/b;", "Lokhttp3/internal/http/d;", "Lokhttp3/b0;", "client", "Lokhttp3/internal/connection/f;", "connection", "Lokio/n;", "source", "Lokio/m;", "sink", "<init>", "(Lokhttp3/b0;Lokhttp3/internal/connection/f;Lokio/n;Lokio/m;)V", "Lokio/a1;", "w", "()Lokio/a1;", "z", "", "length", "Lokio/c1;", "y", "(J)Lokio/c1;", "Lokhttp3/v;", "url", "x", "(Lokhttp3/v;)Lokio/c1;", "A", "()Lokio/c1;", "Lokio/z;", "timeout", "", "s", "(Lokio/z;)V", "Lokhttp3/d0;", "request", "contentLength", "d", "(Lokhttp3/d0;J)Lokio/a1;", "cancel", "()V", "g", "(Lokhttp3/d0;)V", "Lokhttp3/f0;", "response", "f", "(Lokhttp3/f0;)J", "b", "(Lokhttp3/f0;)Lokio/c1;", "Lokhttp3/u;", "i", "()Lokhttp3/u;", "e", "a", "headers", "", "requestLine", "C", "(Lokhttp3/u;Ljava/lang/String;)V", "", "expectContinue", "Lokhttp3/f0$a;", "h", "(Z)Lokhttp3/f0$a;", "B", "(Lokhttp3/f0;)V", "c", "Lokhttp3/b0;", "Lokhttp3/internal/connection/f;", "()Lokhttp3/internal/connection/f;", "Lokio/n;", "Lokio/m;", "", "I", "state", "Lokhttp3/internal/http1/a;", "Lokhttp3/internal/http1/a;", "headersReader", "Lokhttp3/u;", "trailers", "u", "(Lokhttp3/f0;)Z", "isChunked", "t", "(Lokhttp3/d0;)Z", "v", "()Z", "isClosed", "j", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttp1ExchangeCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http1ExchangeCodec.kt\nokhttp3/internal/http1/Http1ExchangeCodec\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,505:1\n1#2:506\n*E\n"})
public final class b implements okhttp3.internal.http.d {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    public static final d f115109j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f115110k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f115111l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f115112m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f115113n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f115114o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f115115p = 4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f115116q = 5;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f115117r = 6;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final b0 f115118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final okhttp3.internal.connection.f f115119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final n f115120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final okio.m f115121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f115122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private final okhttp3.internal.http1.a f115123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m
    private u f115124i;

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b¢\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00108\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lokhttp3/internal/http1/b$a;", "Lokio/c1;", "<init>", "(Lokhttp3/internal/http1/b;)V", "Lokio/f1;", "I", "()Lokio/f1;", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "", "c", "()V", "Lokio/z;", "a", "Lokio/z;", "b", "()Lokio/z;", "timeout", "", "Z", "()Z", "d", "(Z)V", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private abstract class a implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final z f115125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f115126b;

        public a() {
            this.f115125a = new z(b.this.f115120e.I());
        }

        @Override // okio.c1
        public long D4(@l okio.l sink, long j10) throws IOException {
            Intrinsics.p(sink, "sink");
            try {
                return b.this.f115120e.D4(sink, j10);
            } catch (IOException e10) {
                b.this.c().D();
                c();
                throw e10;
            }
        }

        @Override // okio.c1
        @l
        public f1 I() {
            return this.f115125a;
        }

        protected final boolean a() {
            return this.f115126b;
        }

        @l
        protected final z b() {
            return this.f115125a;
        }

        public final void c() {
            if (b.this.f115122g == 6) {
                return;
            }
            if (b.this.f115122g == 5) {
                b.this.s(this.f115125a);
                b.this.f115122g = 6;
            } else {
                throw new IllegalStateException("state: " + b.this.f115122g);
            }
        }

        protected final void d(boolean z10) {
            this.f115126b = z10;
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.http1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/http1/b$b;", "Lokio/a1;", "<init>", "(Lokhttp3/internal/http1/b;)V", "Lokio/f1;", "I", "()Lokio/f1;", "Lokio/l;", "source", "", "byteCount", "", "m3", "(Lokio/l;J)V", "flush", "()V", "close", "Lokio/z;", "a", "Lokio/z;", "timeout", "", "b", "Z", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHttp1ExchangeCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http1ExchangeCodec.kt\nokhttp3/internal/http1/Http1ExchangeCodec$ChunkedSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,505:1\n1#2:506\n*E\n"})
    private final class C1260b implements a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final z f115128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f115129b;

        public C1260b() {
            this.f115128a = new z(b.this.f115121f.I());
        }

        @Override // okio.a1
        @l
        public f1 I() {
            return this.f115128a;
        }

        @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f115129b) {
                return;
            }
            this.f115129b = true;
            b.this.f115121f.i3("0\r\n\r\n");
            b.this.s(this.f115128a);
            b.this.f115122g = 3;
        }

        @Override // okio.a1, java.io.Flushable
        public synchronized void flush() {
            if (this.f115129b) {
                return;
            }
            b.this.f115121f.flush();
        }

        @Override // okio.a1
        public void m3(@l okio.l source, long j10) throws IOException {
            Intrinsics.p(source, "source");
            if (this.f115129b) {
                throw new IllegalStateException("closed");
            }
            if (j10 == 0) {
                return;
            }
            b.this.f115121f.i2(j10);
            b.this.f115121f.i3("\r\n");
            b.this.f115121f.m3(source, j10);
            b.this.f115121f.i3("\r\n");
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/http1/b$c;", "Lokhttp3/internal/http1/b$a;", "Lokhttp3/internal/http1/b;", "Lokhttp3/v;", "url", "<init>", "(Lokhttp3/internal/http1/b;Lokhttp3/v;)V", "", "e", "()V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "close", "d", "Lokhttp3/v;", "J", "bytesRemainingInChunk", "", "f", "Z", "hasMoreChunks", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHttp1ExchangeCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http1ExchangeCodec.kt\nokhttp3/internal/http1/Http1ExchangeCodec$ChunkedSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,505:1\n1#2:506\n*E\n"})
    private final class c extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @l
        private final v f115131d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f115132e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f115133f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ b f115134g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@l b bVar, v url) {
            super();
            Intrinsics.p(url, "url");
            this.f115134g = bVar;
            this.f115131d = url;
            this.f115132e = -1L;
            this.f115133f = true;
        }

        private final void e() throws IOException {
            if (this.f115132e != -1) {
                this.f115134g.f115120e.v3();
            }
            try {
                this.f115132e = this.f115134g.f115120e.D2();
                String string = StringsKt.b6(this.f115134g.f115120e.v3()).toString();
                if (this.f115132e < 0 || (string.length() > 0 && !StringsKt.J2(string, ";", false, 2, null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f115132e + string + '\"');
                }
                if (this.f115132e == 0) {
                    this.f115133f = false;
                    b bVar = this.f115134g;
                    bVar.f115124i = bVar.f115123h.b();
                    b0 b0Var = this.f115134g.f115118c;
                    Intrinsics.m(b0Var);
                    okhttp3.n nVarQ = b0Var.Q();
                    v vVar = this.f115131d;
                    u uVar = this.f115134g.f115124i;
                    Intrinsics.m(uVar);
                    okhttp3.internal.http.e.g(nVarQ, vVar, uVar);
                    c();
                }
            } catch (NumberFormatException e10) {
                throw new ProtocolException(e10.getMessage());
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            if (r7.f115133f == false) goto L15;
         */
        @Override // okhttp3.internal.http1.b.a, okio.c1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public long D4(@l okio.l sink, long j10) throws IOException {
            Intrinsics.p(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            if (this.f115133f) {
                long j11 = this.f115132e;
                if (j11 == 0 || j11 == -1) {
                    e();
                }
                long jD4 = super.D4(sink, Math.min(j10, this.f115132e));
                if (jD4 != -1) {
                    this.f115132e -= jD4;
                    return jD4;
                }
                this.f115134g.c().D();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                c();
                throw protocolException;
            }
            return -1L;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f115133f && !gc.f.w(this, 100, TimeUnit.MILLISECONDS)) {
                this.f115134g.c().D();
                c();
            }
            d(true);
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\tR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\t¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/http1/b$d;", "", "<init>", "()V", "", "NO_CHUNK_YET", "J", "", "STATE_CLOSED", "I", "STATE_IDLE", "STATE_OPEN_REQUEST_BODY", "STATE_OPEN_RESPONSE_BODY", "STATE_READING_RESPONSE_BODY", "STATE_READ_RESPONSE_HEADERS", "STATE_WRITING_REQUEST_BODY", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class d {
        private d() {
        }

        public d(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lokhttp3/internal/http1/b$e;", "Lokhttp3/internal/http1/b$a;", "Lokhttp3/internal/http1/b;", "", "bytesRemaining", "<init>", "(Lokhttp3/internal/http1/b;J)V", "Lokio/l;", "sink", "byteCount", "D4", "(Lokio/l;J)J", "", "close", "()V", "d", "J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHttp1ExchangeCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http1ExchangeCodec.kt\nokhttp3/internal/http1/Http1ExchangeCodec$FixedLengthSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,505:1\n1#2:506\n*E\n"})
    private final class e extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f115135d;

        public e(long j10) {
            super();
            this.f115135d = j10;
            if (j10 == 0) {
                c();
            }
        }

        @Override // okhttp3.internal.http1.b.a, okio.c1
        public long D4(@l okio.l sink, long j10) throws IOException {
            Intrinsics.p(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            long j11 = this.f115135d;
            if (j11 == 0) {
                return -1L;
            }
            long jD4 = super.D4(sink, Math.min(j11, j10));
            if (jD4 == -1) {
                b.this.c().D();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                c();
                throw protocolException;
            }
            long j12 = this.f115135d - jD4;
            this.f115135d = j12;
            if (j12 == 0) {
                c();
            }
            return jD4;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (this.f115135d != 0 && !gc.f.w(this, 100, TimeUnit.MILLISECONDS)) {
                b.this.c().D();
                c();
            }
            d(true);
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/http1/b$f;", "Lokio/a1;", "<init>", "(Lokhttp3/internal/http1/b;)V", "Lokio/f1;", "I", "()Lokio/f1;", "Lokio/l;", "source", "", "byteCount", "", "m3", "(Lokio/l;J)V", "flush", "()V", "close", "Lokio/z;", "a", "Lokio/z;", "timeout", "", "b", "Z", "closed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHttp1ExchangeCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http1ExchangeCodec.kt\nokhttp3/internal/http1/Http1ExchangeCodec$KnownLengthSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,505:1\n1#2:506\n*E\n"})
    private final class f implements a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final z f115137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f115138b;

        public f() {
            this.f115137a = new z(b.this.f115121f.I());
        }

        @Override // okio.a1
        @l
        public f1 I() {
            return this.f115137a;
        }

        @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f115138b) {
                return;
            }
            this.f115138b = true;
            b.this.s(this.f115137a);
            b.this.f115122g = 3;
        }

        @Override // okio.a1, java.io.Flushable
        public void flush() throws IOException {
            if (this.f115138b) {
                return;
            }
            b.this.f115121f.flush();
        }

        @Override // okio.a1
        public void m3(@l okio.l source, long j10) throws IOException {
            Intrinsics.p(source, "source");
            if (this.f115138b) {
                throw new IllegalStateException("closed");
            }
            gc.f.n(source.size(), 0L, j10);
            b.this.f115121f.m3(source, j10);
        }
    }

    /* JADX INFO: compiled from: Http1ExchangeCodec.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/http1/b$g;", "Lokhttp3/internal/http1/b$a;", "Lokhttp3/internal/http1/b;", "<init>", "(Lokhttp3/internal/http1/b;)V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "", "close", "()V", "", "d", "Z", "inputExhausted", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHttp1ExchangeCodec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http1ExchangeCodec.kt\nokhttp3/internal/http1/Http1ExchangeCodec$UnknownLengthSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,505:1\n1#2:506\n*E\n"})
    private final class g extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f115140d;

        public g() {
            super();
        }

        @Override // okhttp3.internal.http1.b.a, okio.c1
        public long D4(@l okio.l sink, long j10) throws IOException {
            Intrinsics.p(sink, "sink");
            if (j10 < 0) {
                throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("byteCount < 0: ", j10).toString());
            }
            if (a()) {
                throw new IllegalStateException("closed");
            }
            if (this.f115140d) {
                return -1L;
            }
            long jD4 = super.D4(sink, j10);
            if (jD4 != -1) {
                return jD4;
            }
            this.f115140d = true;
            c();
            return -1L;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (a()) {
                return;
            }
            if (!this.f115140d) {
                c();
            }
            d(true);
        }
    }

    public b(@m b0 b0Var, @l okhttp3.internal.connection.f connection, @l n source, @l okio.m sink) {
        Intrinsics.p(connection, "connection");
        Intrinsics.p(source, "source");
        Intrinsics.p(sink, "sink");
        this.f115118c = b0Var;
        this.f115119d = connection;
        this.f115120e = source;
        this.f115121f = sink;
        this.f115123h = new okhttp3.internal.http1.a(source);
    }

    private final c1 A() {
        if (this.f115122g == 4) {
            this.f115122g = 5;
            this.f115119d.D();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.f115122g).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(z zVar) {
        f1 f1VarN = zVar.n();
        zVar.o(f1.f115747f);
        f1VarN.c();
        f1VarN.d();
    }

    private final boolean t(d0 d0Var) {
        return StringsKt.c2("chunked", d0Var.i("Transfer-Encoding"), true);
    }

    private final boolean u(f0 f0Var) {
        return StringsKt.c2("chunked", f0.H(f0Var, "Transfer-Encoding", null, 2, null), true);
    }

    private final a1 w() {
        if (this.f115122g == 1) {
            this.f115122g = 2;
            return new C1260b();
        }
        throw new IllegalStateException(("state: " + this.f115122g).toString());
    }

    private final c1 x(v vVar) {
        if (this.f115122g == 4) {
            this.f115122g = 5;
            return new c(this, vVar);
        }
        throw new IllegalStateException(("state: " + this.f115122g).toString());
    }

    private final c1 y(long j10) {
        if (this.f115122g == 4) {
            this.f115122g = 5;
            return new e(j10);
        }
        throw new IllegalStateException(("state: " + this.f115122g).toString());
    }

    private final a1 z() {
        if (this.f115122g == 1) {
            this.f115122g = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f115122g).toString());
    }

    public final void B(@l f0 response) {
        Intrinsics.p(response, "response");
        long jA = gc.f.A(response);
        if (jA == -1) {
            return;
        }
        c1 c1VarY = y(jA);
        gc.f.X(c1VarY, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        ((e) c1VarY).close();
    }

    public final void C(@l u headers, @l String requestLine) {
        Intrinsics.p(headers, "headers");
        Intrinsics.p(requestLine, "requestLine");
        if (this.f115122g != 0) {
            throw new IllegalStateException(("state: " + this.f115122g).toString());
        }
        this.f115121f.i3(requestLine).i3("\r\n");
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f115121f.i3(headers.l(i10)).i3(": ").i3(headers.s(i10)).i3("\r\n");
        }
        this.f115121f.i3("\r\n");
        this.f115122g = 1;
    }

    @Override // okhttp3.internal.http.d
    public void a() {
        this.f115121f.flush();
    }

    @Override // okhttp3.internal.http.d
    @l
    public c1 b(@l f0 response) {
        Intrinsics.p(response, "response");
        if (!okhttp3.internal.http.e.c(response)) {
            return y(0L);
        }
        if (u(response)) {
            return x(response.a0().q());
        }
        long jA = gc.f.A(response);
        return jA != -1 ? y(jA) : A();
    }

    @Override // okhttp3.internal.http.d
    @l
    public okhttp3.internal.connection.f c() {
        return this.f115119d;
    }

    @Override // okhttp3.internal.http.d
    public void cancel() {
        this.f115119d.h();
    }

    @Override // okhttp3.internal.http.d
    @l
    public a1 d(@l d0 request, long j10) {
        Intrinsics.p(request, "request");
        if (request.f() != null) {
            request.f().getClass();
        }
        if (t(request)) {
            return w();
        }
        if (j10 != -1) {
            return z();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // okhttp3.internal.http.d
    public void e() throws IOException {
        this.f115121f.flush();
    }

    @Override // okhttp3.internal.http.d
    public long f(@l f0 response) {
        Intrinsics.p(response, "response");
        if (!okhttp3.internal.http.e.c(response)) {
            return 0L;
        }
        if (u(response)) {
            return -1L;
        }
        return gc.f.A(response);
    }

    @Override // okhttp3.internal.http.d
    public void g(@l d0 request) {
        Intrinsics.p(request, "request");
        i iVar = i.f115093a;
        Proxy.Type type = this.f115119d.a().e().type();
        Intrinsics.o(type, "connection.route().proxy.type()");
        C(request.k(), iVar.a(request, type));
    }

    @Override // okhttp3.internal.http.d
    @m
    public f0.a h(boolean z10) {
        int i10 = this.f115122g;
        if (i10 != 1 && i10 != 2 && i10 != 3) {
            throw new IllegalStateException(("state: " + this.f115122g).toString());
        }
        try {
            k kVarB = k.f115097d.b(this.f115123h.c());
            f0.a aVar = new f0.a();
            aVar.B(kVarB.f115102a);
            aVar.g(kVarB.f115103b);
            aVar.y(kVarB.f115104c);
            aVar.w(this.f115123h.b());
            if (z10 && kVarB.f115103b == 100) {
                return null;
            }
            int i11 = kVarB.f115103b;
            if (i11 == 100) {
                this.f115122g = 3;
                return aVar;
            }
            if (102 > i11 || i11 >= 200) {
                this.f115122g = 4;
                return aVar;
            }
            this.f115122g = 3;
            return aVar;
        } catch (EOFException e10) {
            throw new IOException(q2.a("unexpected end of stream on ", this.f115119d.a().d().w().V()), e10);
        }
    }

    @Override // okhttp3.internal.http.d
    @l
    public u i() {
        if (this.f115122g != 6) {
            throw new IllegalStateException("too early; can't read the trailers yet");
        }
        u uVar = this.f115124i;
        return uVar == null ? gc.f.f98155b : uVar;
    }

    public final boolean v() {
        return this.f115122g == 6;
    }
}
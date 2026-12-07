package okhttp3.internal.cache2;

import gc.f;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.c1;
import okio.f1;
import okio.o;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Relay.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 .2\u00020\u0001:\u0002\u001a\u0015B5\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010 \u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010#R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b)\u0010'R$\u00102\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0017\u00108\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\"\u0010>\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010:\u001a\u0004\b+\u0010;\"\u0004\b<\u0010=R\u0017\u0010?\u001a\u0002038\u0006¢\u0006\f\n\u0004\b6\u00105\u001a\u0004\b$\u00107R\"\u0010E\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010A\u001a\u0004\b4\u0010B\"\u0004\bC\u0010DR\u0011\u0010G\u001a\u0002098F¢\u0006\u0006\u001a\u0004\bF\u0010;¨\u0006H"}, d2 = {"Lokhttp3/internal/cache2/b;", "", "Ljava/io/RandomAccessFile;", "file", "Lokio/c1;", "upstream", "", "upstreamPos", "Lokio/o;", "metadata", "bufferMaxSize", "<init>", "(Ljava/io/RandomAccessFile;Lokio/c1;JLokio/o;J)V", "prefix", "upstreamSize", "metadataSize", "", "u", "(Lokio/o;JJ)V", "v", "(J)V", "b", "m", "()Lokio/o;", "n", "()Lokio/c1;", "a", "Ljava/io/RandomAccessFile;", "f", "()Ljava/io/RandomAccessFile;", "p", "(Ljava/io/RandomAccessFile;)V", "Lokio/c1;", "h", "r", "(Lokio/c1;)V", "c", "J", "j", "()J", "s", "d", "Lokio/o;", "e", "Ljava/lang/Thread;", "Ljava/lang/Thread;", "k", "()Ljava/lang/Thread;", "t", "(Ljava/lang/Thread;)V", "upstreamReader", "Lokio/l;", "g", "Lokio/l;", "i", "()Lokio/l;", "upstreamBuffer", "", "Z", "()Z", "o", "(Z)V", "complete", "buffer", "", "I", "()I", "q", "(I)V", "sourceCount", "l", "isClosed", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @l
    public static final a f114919k = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f114920l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f114921m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @l
    @JvmField
    public static final o f114922n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @l
    @JvmField
    public static final o f114923o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f114924p = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private RandomAccessFile f114925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private c1 f114926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f114927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final o f114928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f114929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private Thread f114930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final okio.l f114931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f114932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    private final okio.l f114933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f114934j;

    /* JADX INFO: compiled from: Relay.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lokhttp3/internal/cache2/b$a;", "", "<init>", "()V", "Ljava/io/File;", "file", "Lokio/c1;", "upstream", "Lokio/o;", "metadata", "", "bufferMaxSize", "Lokhttp3/internal/cache2/b;", "a", "(Ljava/io/File;Lokio/c1;Lokio/o;J)Lokhttp3/internal/cache2/b;", "b", "(Ljava/io/File;)Lokhttp3/internal/cache2/b;", "FILE_HEADER_SIZE", "J", "PREFIX_CLEAN", "Lokio/o;", "PREFIX_DIRTY", "", "SOURCE_FILE", "I", "SOURCE_UPSTREAM", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @l
        public final b a(@l File file, @l c1 upstream, @l o metadata, long j10) throws IOException {
            Intrinsics.p(file, "file");
            Intrinsics.p(upstream, "upstream");
            Intrinsics.p(metadata, "metadata");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            b bVar = new b(randomAccessFile, upstream, 0L, metadata, j10, null);
            randomAccessFile.setLength(0L);
            bVar.u(b.f114923o, -1L, -1L);
            return bVar;
        }

        @l
        public final b b(@l File file) throws IOException {
            Intrinsics.p(file, "file");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            FileChannel channel = randomAccessFile.getChannel();
            Intrinsics.o(channel, "randomAccessFile.channel");
            okhttp3.internal.cache2.a aVar = new okhttp3.internal.cache2.a(channel);
            okio.l lVar = new okio.l();
            aVar.a(0L, lVar, 32L);
            if (!Intrinsics.g(lVar.C1(r11.s()), b.f114922n)) {
                throw new IOException("unreadable cache file");
            }
            long j10 = lVar.readLong();
            long j11 = lVar.readLong();
            okio.l lVar2 = new okio.l();
            aVar.a(32 + j10, lVar2, j11);
            return new b(randomAccessFile, null, j10, lVar2.j2(), 0L, null);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.cache2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Relay.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lokhttp3/internal/cache2/b$b;", "Lokio/c1;", "<init>", "(Lokhttp3/internal/cache2/b;)V", "Lokio/l;", "sink", "", "byteCount", "D4", "(Lokio/l;J)J", "Lokio/f1;", "I", "()Lokio/f1;", "", "close", "()V", "a", "Lokio/f1;", "timeout", "Lokhttp3/internal/cache2/a;", "b", "Lokhttp3/internal/cache2/a;", "fileOperator", "c", "J", "sourcePos", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Relay.kt\nokhttp3/internal/cache2/Relay$RelaySource\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,356:1\n563#2:357\n*S KotlinDebug\n*F\n+ 1 Relay.kt\nokhttp3/internal/cache2/Relay$RelaySource\n*L\n267#1:357\n*E\n"})
    public final class C1256b implements c1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final f1 f114935a = new f1();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @m
        private okhttp3.internal.cache2.a f114936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f114937c;

        public C1256b() {
            RandomAccessFile randomAccessFileF = b.this.f();
            Intrinsics.m(randomAccessFileF);
            FileChannel channel = randomAccessFileF.getChannel();
            Intrinsics.o(channel, "file!!.channel");
            this.f114936b = new okhttp3.internal.cache2.a(channel);
        }

        @Override // okio.c1
        public long D4(@l okio.l sink, long j10) throws IOException {
            char c10;
            Intrinsics.p(sink, "sink");
            if (this.f114936b == null) {
                throw new IllegalStateException("Check failed.");
            }
            b bVar = b.this;
            synchronized (bVar) {
                while (true) {
                    try {
                        if (this.f114937c != bVar.j()) {
                            long j11 = bVar.j() - bVar.c().size();
                            if (this.f114937c >= j11) {
                                long jMin = Math.min(j10, bVar.j() - this.f114937c);
                                bVar.c().o(sink, this.f114937c - j11, jMin);
                                this.f114937c += jMin;
                                return jMin;
                            }
                            c10 = 2;
                        } else if (!bVar.e()) {
                            if (bVar.k() == null) {
                                bVar.t(Thread.currentThread());
                                c10 = 1;
                                break;
                            }
                            this.f114935a.m(bVar);
                        } else {
                            return -1L;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (c10 == 2) {
                    long jMin2 = Math.min(j10, b.this.j() - this.f114937c);
                    okhttp3.internal.cache2.a aVar = this.f114936b;
                    Intrinsics.m(aVar);
                    aVar.a(this.f114937c + 32, sink, jMin2);
                    this.f114937c += jMin2;
                    return jMin2;
                }
                try {
                    c1 c1VarH = b.this.h();
                    Intrinsics.m(c1VarH);
                    long jD4 = c1VarH.D4(b.this.i(), b.this.d());
                    if (jD4 == -1) {
                        b bVar2 = b.this;
                        bVar2.b(bVar2.j());
                        b bVar3 = b.this;
                        synchronized (bVar3) {
                            bVar3.t(null);
                            bVar3.notifyAll();
                            Unit unit = Unit.f107790a;
                        }
                        return -1L;
                    }
                    long jMin3 = Math.min(jD4, j10);
                    b.this.i().o(sink, 0L, jMin3);
                    this.f114937c += jMin3;
                    okhttp3.internal.cache2.a aVar2 = this.f114936b;
                    Intrinsics.m(aVar2);
                    aVar2.b(b.this.j() + 32, b.this.i().f(), jD4);
                    b bVar4 = b.this;
                    synchronized (bVar4) {
                        try {
                            bVar4.c().m3(bVar4.i(), jD4);
                            if (bVar4.c().size() > bVar4.d()) {
                                bVar4.c().skip(bVar4.c().size() - bVar4.d());
                            }
                            bVar4.s(bVar4.j() + jD4);
                            Unit unit2 = Unit.f107790a;
                        } finally {
                        }
                    }
                    b bVar5 = b.this;
                    synchronized (bVar5) {
                        bVar5.t(null);
                        bVar5.notifyAll();
                    }
                    return jMin3;
                } catch (Throwable th2) {
                    b bVar6 = b.this;
                    synchronized (bVar6) {
                        bVar6.t(null);
                        bVar6.notifyAll();
                        Unit unit3 = Unit.f107790a;
                        throw th2;
                    }
                }
            }
        }

        @Override // okio.c1
        @l
        public f1 I() {
            return this.f114935a;
        }

        @Override // okio.c1, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f114936b == null) {
                return;
            }
            RandomAccessFile randomAccessFile = null;
            this.f114936b = null;
            b bVar = b.this;
            synchronized (bVar) {
                try {
                    bVar.q(bVar.g() - 1);
                    if (bVar.g() == 0) {
                        RandomAccessFile randomAccessFileF = bVar.f();
                        bVar.p(null);
                        randomAccessFile = randomAccessFileF;
                    }
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (randomAccessFile != null) {
                f.o(randomAccessFile);
            }
        }
    }

    static {
        o.a aVar = o.f115904d;
        f114922n = aVar.l("OkHttp cache v1\n");
        f114923o = aVar.l("OkHttp DIRTY :(\n");
    }

    public /* synthetic */ b(RandomAccessFile randomAccessFile, c1 c1Var, long j10, o oVar, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(randomAccessFile, c1Var, j10, oVar, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(o oVar, long j10, long j11) throws IOException {
        okio.l lVar = new okio.l();
        lVar.k0(oVar);
        lVar.H0(j10);
        lVar.H0(j11);
        if (lVar.size() != 32) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        RandomAccessFile randomAccessFile = this.f114925a;
        Intrinsics.m(randomAccessFile);
        FileChannel channel = randomAccessFile.getChannel();
        Intrinsics.o(channel, "file!!.channel");
        new okhttp3.internal.cache2.a(channel).b(0L, lVar, 32L);
    }

    private final void v(long j10) throws IOException {
        okio.l lVar = new okio.l();
        lVar.k0(this.f114928d);
        RandomAccessFile randomAccessFile = this.f114925a;
        Intrinsics.m(randomAccessFile);
        FileChannel channel = randomAccessFile.getChannel();
        Intrinsics.o(channel, "file!!.channel");
        new okhttp3.internal.cache2.a(channel).b(32 + j10, lVar, this.f114928d.s());
    }

    public final void b(long j10) throws IOException {
        v(j10);
        RandomAccessFile randomAccessFile = this.f114925a;
        Intrinsics.m(randomAccessFile);
        randomAccessFile.getChannel().force(false);
        u(f114922n, j10, this.f114928d.s());
        RandomAccessFile randomAccessFile2 = this.f114925a;
        Intrinsics.m(randomAccessFile2);
        randomAccessFile2.getChannel().force(false);
        synchronized (this) {
            this.f114932h = true;
            Unit unit = Unit.f107790a;
        }
        c1 c1Var = this.f114926b;
        if (c1Var != null) {
            f.o(c1Var);
        }
        this.f114926b = null;
    }

    @l
    public final okio.l c() {
        return this.f114933i;
    }

    public final long d() {
        return this.f114929e;
    }

    public final boolean e() {
        return this.f114932h;
    }

    @m
    public final RandomAccessFile f() {
        return this.f114925a;
    }

    public final int g() {
        return this.f114934j;
    }

    @m
    public final c1 h() {
        return this.f114926b;
    }

    @l
    public final okio.l i() {
        return this.f114931g;
    }

    public final long j() {
        return this.f114927c;
    }

    @m
    public final Thread k() {
        return this.f114930f;
    }

    public final boolean l() {
        return this.f114925a == null;
    }

    @l
    public final o m() {
        return this.f114928d;
    }

    @m
    public final c1 n() {
        synchronized (this) {
            if (this.f114925a == null) {
                return null;
            }
            this.f114934j++;
            return new C1256b();
        }
    }

    public final void o(boolean z10) {
        this.f114932h = z10;
    }

    public final void p(@m RandomAccessFile randomAccessFile) {
        this.f114925a = randomAccessFile;
    }

    public final void q(int i10) {
        this.f114934j = i10;
    }

    public final void r(@m c1 c1Var) {
        this.f114926b = c1Var;
    }

    public final void s(long j10) {
        this.f114927c = j10;
    }

    public final void t(@m Thread thread) {
        this.f114930f = thread;
    }

    private b(RandomAccessFile randomAccessFile, c1 c1Var, long j10, o oVar, long j11) {
        this.f114925a = randomAccessFile;
        this.f114926b = c1Var;
        this.f114927c = j10;
        this.f114928d = oVar;
        this.f114929e = j11;
        this.f114931g = new okio.l();
        this.f114932h = this.f114926b == null;
        this.f114933i = new okio.l();
    }
}
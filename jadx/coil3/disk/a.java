package coil3.disk;

import coil3.util.o;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m0;
import okio.s0;
import okio.v;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: DiskCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\b\u0018\u0015J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH&¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Lcoil3/disk/a;", "", "", "key", "Lcoil3/disk/a$c;", "d", "(Ljava/lang/String;)Lcoil3/disk/a$c;", "Lcoil3/disk/a$b;", "c", "(Ljava/lang/String;)Lcoil3/disk/a$b;", "", "remove", "(Ljava/lang/String;)Z", "", "clear", "()V", "shutdown", "", "m", "()J", "size", "a", "maxSize", "Lokio/s0;", "b", "()Lokio/s0;", "directory", "Lokio/v;", "X", "()Lokio/v;", "fileSystem", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: coil3.disk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskCache.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001eR\u0016\u0010 \u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010!R\u0016\u0010#\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0016\u0010$\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0016\u0010&\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010%¨\u0006'"}, d2 = {"Lcoil3/disk/a$a;", "", "<init>", "()V", "Lokio/s0;", "directory", "c", "(Lokio/s0;)Lcoil3/disk/a$a;", "Lokio/v;", "fileSystem", "d", "(Lokio/v;)Lcoil3/disk/a$a;", "", "percent", "f", "(D)Lcoil3/disk/a$a;", "", "size", "h", "(J)Lcoil3/disk/a$a;", "g", "e", "Lkotlinx/coroutines/m0;", "dispatcher", "b", "(Lkotlinx/coroutines/m0;)Lcoil3/disk/a$a;", "Lcoil3/disk/a;", "a", "()Lcoil3/disk/a;", "Lokio/s0;", "Lokio/v;", "D", "maxSizePercent", "J", "minimumMaxSizeBytes", "maximumMaxSizeBytes", "maxSizeBytes", "Lkotlinx/coroutines/m0;", "cleanupDispatcher", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiskCache.kt\ncoil3/disk/DiskCache$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
    public static final class C0690a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @m
        private s0 f68951a;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f68956f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private v f68952b = v.f115970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private double f68953c = 0.02d;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f68954d = 10485760;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f68955e = 262144000;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @l
        private m0 f68957g = j1.c();

        @l
        public final a a() {
            long jK;
            s0 s0Var = this.f68951a;
            if (s0Var == null) {
                throw new IllegalStateException("directory == null");
            }
            double d10 = this.f68953c;
            if (d10 > 0.0d) {
                try {
                    jK = RangesKt.K((long) (d10 * o.a(this.f68952b, s0Var)), this.f68954d, this.f68955e);
                } catch (Exception unused) {
                    jK = this.f68954d;
                }
            } else {
                jK = this.f68956f;
            }
            return new f(jK, s0Var, this.f68952b, this.f68957g);
        }

        @l
        public final C0690a b(@l m0 m0Var) {
            this.f68957g = m0Var;
            return this;
        }

        @l
        public final C0690a c(@l s0 s0Var) {
            this.f68951a = s0Var;
            return this;
        }

        @l
        public final C0690a d(@l v vVar) {
            this.f68952b = vVar;
            return this;
        }

        @l
        public final C0690a e(long j10) {
            if (j10 <= 0) {
                throw new IllegalArgumentException("size must be > 0.");
            }
            this.f68953c = 0.0d;
            this.f68956f = j10;
            return this;
        }

        @l
        public final C0690a f(double d10) {
            if (0.0d > d10 || d10 > 1.0d) {
                throw new IllegalArgumentException("percent must be in the range [0.0, 1.0].");
            }
            this.f68956f = 0L;
            this.f68953c = d10;
            return this;
        }

        @l
        public final C0690a g(long j10) {
            if (j10 <= 0) {
                throw new IllegalArgumentException("size must be > 0.");
            }
            this.f68955e = j10;
            return this;
        }

        @l
        public final C0690a h(long j10) {
            if (j10 <= 0) {
                throw new IllegalArgumentException("size must be > 0.");
            }
            this.f68954d = j10;
            return this;
        }
    }

    /* JADX INFO: compiled from: DiskCache.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\u0004R\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcoil3/disk/a$b;", "", "", "commit", "()V", "Lcoil3/disk/a$c;", "a", "()Lcoil3/disk/a$c;", "abort", "Lokio/s0;", "getMetadata", "()Lokio/s0;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        @m
        c a();

        void abort();

        void commit();

        @l
        s0 getData();

        @l
        s0 getMetadata();
    }

    /* JADX INFO: compiled from: DiskCache.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcoil3/disk/a$c;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "close", "()V", "Lcoil3/disk/a$b;", "l4", "()Lcoil3/disk/a$b;", "Lokio/s0;", "getMetadata", "()Lokio/s0;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface c extends AutoCloseable {
        @Override // java.lang.AutoCloseable
        void close();

        @l
        s0 getData();

        @l
        s0 getMetadata();

        @m
        b l4();
    }

    @l
    v X();

    long a();

    @l
    s0 b();

    @m
    b c(@l String str);

    void clear();

    @m
    c d(@l String str);

    long m();

    boolean remove(@l String str);

    void shutdown();
}
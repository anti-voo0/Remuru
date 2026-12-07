package coil3.disk;

import coil3.disk.a;
import coil3.disk.d;
import coil3.util.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m0;
import okio.o;
import okio.s0;
import okio.v;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RealDiskCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0003\u0014 \u001dB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010'R\u0014\u0010*\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001f¨\u0006+"}, d2 = {"Lcoil3/disk/f;", "Lcoil3/disk/a;", "", "maxSize", "Lokio/s0;", "directory", "Lokio/v;", "fileSystem", "Lkotlinx/coroutines/m0;", "cleanupDispatcher", "<init>", "(JLokio/s0;Lokio/v;Lkotlinx/coroutines/m0;)V", "", "e", "(Ljava/lang/String;)Ljava/lang/String;", "key", "Lcoil3/disk/a$c;", "d", "(Ljava/lang/String;)Lcoil3/disk/a$c;", "Lcoil3/disk/a$b;", "c", "(Ljava/lang/String;)Lcoil3/disk/a$b;", "", "remove", "(Ljava/lang/String;)Z", "", "clear", "()V", "shutdown", "a", "J", "()J", "b", "Lokio/s0;", "()Lokio/s0;", "Lokio/v;", "X", "()Lokio/v;", "Lcoil3/disk/d;", "Lcoil3/disk/d;", "cache", "m", "size", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealDiskCache.kt\ncoil3/disk/RealDiskCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
public final class f implements coil3.disk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    public static final a f69006e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f69007f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f69008g = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f69009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final s0 f69010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final v f69011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final d f69012d;

    /* JADX INFO: compiled from: RealDiskCache.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcoil3/disk/f$a;", "", "<init>", "()V", "", "ENTRY_METADATA", "I", "ENTRY_DATA", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: RealDiskCache.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\tR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcoil3/disk/f$b;", "Lcoil3/disk/a$b;", "Lcoil3/disk/d$b;", "Lcoil3/disk/d;", "editor", "<init>", "(Lcoil3/disk/d$b;)V", "", "commit", "()V", "Lcoil3/disk/f$c;", "b", "()Lcoil3/disk/f$c;", "abort", "a", "Lcoil3/disk/d$b;", "Lokio/s0;", "getMetadata", "()Lokio/s0;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRealDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealDiskCache.kt\ncoil3/disk/RealDiskCache$RealEditor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    private static final class b implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final d.b f69013a;

        public b(@l d.b bVar) {
            this.f69013a = bVar;
        }

        @Override // coil3.disk.a.b
        public void abort() {
            this.f69013a.a();
        }

        @Override // coil3.disk.a.b
        @m
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public c a() {
            d.C0691d c0691dC = this.f69013a.c();
            if (c0691dC != null) {
                return new c(c0691dC);
            }
            return null;
        }

        @Override // coil3.disk.a.b
        public void commit() {
            this.f69013a.b();
        }

        @Override // coil3.disk.a.b
        @l
        public s0 getData() {
            return this.f69013a.f(1);
        }

        @Override // coil3.disk.a.b
        @l
        public s0 getMetadata() {
            return this.f69013a.f(0);
        }
    }

    /* JADX INFO: compiled from: RealDiskCache.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcoil3/disk/f$c;", "Lcoil3/disk/a$c;", "Lcoil3/disk/d$d;", "Lcoil3/disk/d;", "snapshot", "<init>", "(Lcoil3/disk/d$d;)V", "", "close", "()V", "Lcoil3/disk/f$b;", "a", "()Lcoil3/disk/f$b;", "Lcoil3/disk/d$d;", "Lokio/s0;", "getMetadata", "()Lokio/s0;", "metadata", "getData", "data", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRealDiskCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealDiskCache.kt\ncoil3/disk/RealDiskCache$RealSnapshot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
    private static final class c implements a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final d.C0691d f69014a;

        public c(@l d.C0691d c0691d) {
            this.f69014a = c0691d;
        }

        @Override // coil3.disk.a.c
        @m
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b l4() {
            d.b bVarA = this.f69014a.a();
            if (bVarA != null) {
                return new b(bVarA);
            }
            return null;
        }

        @Override // coil3.disk.a.c, java.lang.AutoCloseable
        public void close() {
            this.f69014a.close();
        }

        @Override // coil3.disk.a.c
        @l
        public s0 getData() {
            return this.f69014a.b(1);
        }

        @Override // coil3.disk.a.c
        @l
        public s0 getMetadata() {
            return this.f69014a.b(0);
        }
    }

    public f(long j10, @l s0 s0Var, @l v vVar, @l m0 m0Var) {
        this.f69009a = j10;
        this.f69010b = s0Var;
        this.f69011c = vVar;
        this.f69012d = new d(vVar, s0Var, m0Var, j10, 3, 2);
    }

    private final String e(String str) {
        return o.f115904d.l(str).k("SHA-256").u();
    }

    @Override // coil3.disk.a
    @l
    public v X() {
        return this.f69011c;
    }

    @Override // coil3.disk.a
    public long a() {
        return this.f69009a;
    }

    @Override // coil3.disk.a
    @l
    public s0 b() {
        return this.f69010b;
    }

    @Override // coil3.disk.a
    @m
    public a.b c(@l String str) {
        d.b bVarZ = this.f69012d.z(e(str));
        if (bVarZ != null) {
            return new b(bVarZ);
        }
        return null;
    }

    @Override // coil3.disk.a
    public void clear() {
        this.f69012d.A();
    }

    @Override // coil3.disk.a
    @m
    public a.c d(@l String str) {
        d.C0691d c0691dC = this.f69012d.C(e(str));
        if (c0691dC != null) {
            return new c(c0691dC);
        }
        return null;
    }

    @Override // coil3.disk.a
    public long m() {
        return this.f69012d.size();
    }

    @Override // coil3.disk.a
    public boolean remove(@l String str) {
        return this.f69012d.T(e(str));
    }

    @Override // coil3.disk.a
    public void shutdown() {
        j0.i(this.f69012d);
    }
}
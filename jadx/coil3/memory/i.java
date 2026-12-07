package coil3.memory;

import coil3.memory.e;
import coil3.n;
import coil3.util.y;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.m;

/* JADX INFO: compiled from: StrongMemoryCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0004*\u0001 \b\u0000\u0018\u00002\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ;\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0014\u0010\u0013\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010$R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\b0%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcoil3/memory/i;", "Lcoil3/memory/k;", "", "maxSize", "Lcoil3/memory/l;", "weakMemoryCache", "<init>", "(JLcoil3/memory/l;)V", "Lcoil3/memory/e$b;", "key", "Lcoil3/memory/e$c;", "c", "(Lcoil3/memory/e$b;)Lcoil3/memory/e$c;", "Lcoil3/n;", "image", "", "", "", "extras", "size", "", "d", "(Lcoil3/memory/e$b;Lcoil3/n;Ljava/util/Map;J)V", "", "b", "(Lcoil3/memory/e$b;)Z", "clear", "()V", "e", "(J)V", "a", "Lcoil3/memory/l;", "coil3/memory/i$b", "Lcoil3/memory/i$b;", "cache", "m", "()J", "", "f", "()Ljava/util/Set;", "keys", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrongMemoryCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StrongMemoryCache.kt\ncoil3/memory/RealStrongMemoryCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
public final class i implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l f69271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b f69272b;

    /* JADX INFO: compiled from: StrongMemoryCache.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcoil3/memory/i$a;", "", "Lcoil3/n;", "image", "", "", "extras", "", "size", "<init>", "(Lcoil3/n;Ljava/util/Map;J)V", "a", "Lcoil3/n;", "b", "()Lcoil3/n;", "Ljava/util/Map;", "()Ljava/util/Map;", "c", "J", "()J", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final n f69273a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Map<String, Object> f69274b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f69275c;

        public a(@qd.l n nVar, @qd.l Map<String, ? extends Object> map, long j10) {
            this.f69273a = nVar;
            this.f69274b = map;
            this.f69275c = j10;
        }

        @qd.l
        public final Map<String, Object> a() {
            return this.f69274b;
        }

        @qd.l
        public final n b() {
            return this.f69273a;
        }

        public final long c() {
            return this.f69275c;
        }
    }

    /* JADX INFO: compiled from: StrongMemoryCache.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"coil3/memory/i$b", "Lcoil3/util/y;", "Lcoil3/memory/e$b;", "Lcoil3/memory/i$a;", "key", "value", "", "n", "(Lcoil3/memory/e$b;Lcoil3/memory/i$a;)J", "oldValue", "newValue", "", "m", "(Lcoil3/memory/e$b;Lcoil3/memory/i$a;Lcoil3/memory/i$a;)V", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends y<e.b, a> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i f69276d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10, i iVar) {
            super(j10);
            this.f69276d = iVar;
        }

        @Override // coil3.util.y
        public long k(e.b bVar, a aVar) {
            return aVar.c();
        }

        @Override // coil3.util.y
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public void b(e.b bVar, a aVar, a aVar2) {
            this.f69276d.f69271a.d(bVar, aVar.b(), aVar.a(), aVar.c());
        }

        public long n(e.b bVar, a aVar) {
            return aVar.c();
        }
    }

    public i(long j10, @qd.l l lVar) {
        this.f69271a = lVar;
        this.f69272b = new b(j10, this);
    }

    @Override // coil3.memory.k
    public long a() {
        return this.f69272b.e();
    }

    @Override // coil3.memory.k
    public boolean b(@qd.l e.b bVar) {
        return this.f69272b.i(bVar) != null;
    }

    @Override // coil3.memory.k
    @m
    public e.c c(@qd.l e.b bVar) {
        a aVarC = this.f69272b.c(bVar);
        if (aVarC != null) {
            return new e.c(aVarC.b(), aVarC.a());
        }
        return null;
    }

    @Override // coil3.memory.k
    public void clear() {
        this.f69272b.a();
    }

    @Override // coil3.memory.k
    public void d(@qd.l e.b bVar, @qd.l n nVar, @qd.l Map<String, ? extends Object> map, long j10) {
        if (j10 <= this.f69272b.e()) {
            this.f69272b.g(bVar, new a(nVar, map, j10));
        } else {
            this.f69272b.i(bVar);
            this.f69271a.d(bVar, nVar, map, j10);
        }
    }

    @Override // coil3.memory.k
    public void e(long j10) {
        this.f69272b.l(j10);
    }

    @Override // coil3.memory.k
    @qd.l
    public Set<e.b> f() {
        return this.f69272b.d();
    }

    @Override // coil3.memory.k
    public long m() {
        return this.f69272b.f();
    }
}
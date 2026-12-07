package coil3.memory;

import coil3.memory.e;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.m;

/* JADX INFO: compiled from: RealMemoryCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0018\u0010 \u001a\u00060\u001dj\u0002`\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010\u0015\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\"R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcoil3/memory/h;", "Lcoil3/memory/e;", "Lcoil3/memory/k;", "strongMemoryCache", "Lcoil3/memory/l;", "weakMemoryCache", "<init>", "(Lcoil3/memory/k;Lcoil3/memory/l;)V", "Lcoil3/memory/e$b;", "key", "Lcoil3/memory/e$c;", "c", "(Lcoil3/memory/e$b;)Lcoil3/memory/e$c;", "value", "", "g", "(Lcoil3/memory/e$b;Lcoil3/memory/e$c;)V", "", "b", "(Lcoil3/memory/e$b;)Z", "", "size", "e", "(J)V", "clear", "()V", "a", "Lcoil3/memory/k;", "Lcoil3/memory/l;", "", "Lkotlinx/atomicfu/locks/SynchronizedObject;", "Ljava/lang/Object;", "lock", "m", "()J", "maxSize", "", "f", "()Ljava/util/Set;", "keys", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealMemoryCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealMemoryCache.kt\ncoil3/memory/RealMemoryCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
public final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final k f69268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final l f69269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Object f69270c = new Object();

    public h(@qd.l k kVar, @qd.l l lVar) {
        this.f69268a = kVar;
        this.f69269b = lVar;
    }

    @Override // coil3.memory.e
    public long a() {
        long jA;
        synchronized (this.f69270c) {
            jA = this.f69268a.a();
        }
        return jA;
    }

    @Override // coil3.memory.e
    public boolean b(@qd.l e.b bVar) {
        boolean z10;
        synchronized (this.f69270c) {
            z10 = this.f69268a.b(bVar) || this.f69269b.b(bVar);
        }
        return z10;
    }

    @Override // coil3.memory.e
    @m
    public e.c c(@qd.l e.b bVar) {
        e.c cVarC;
        synchronized (this.f69270c) {
            try {
                cVarC = this.f69268a.c(bVar);
                if (cVarC == null) {
                    cVarC = this.f69269b.c(bVar);
                }
                if (cVarC != null && !cVarC.d().a()) {
                    b(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVarC;
    }

    @Override // coil3.memory.e
    public void clear() {
        synchronized (this.f69270c) {
            this.f69268a.clear();
            this.f69269b.clear();
            Unit unit = Unit.f107790a;
        }
    }

    @Override // coil3.memory.e
    public void e(long j10) {
        synchronized (this.f69270c) {
            this.f69268a.e(j10);
            Unit unit = Unit.f107790a;
        }
    }

    @Override // coil3.memory.e
    @qd.l
    public Set<e.b> f() {
        Set<e.b> setC;
        synchronized (this.f69270c) {
            setC = SetsKt.C(this.f69268a.f(), this.f69269b.f());
        }
        return setC;
    }

    @Override // coil3.memory.e
    public void g(@qd.l e.b bVar, @qd.l e.c cVar) {
        synchronized (this.f69270c) {
            long jM = cVar.d().m();
            if (jM < 0) {
                throw new IllegalStateException(("Image size must be non-negative: " + jM).toString());
            }
            this.f69268a.d(bVar, cVar.d(), cVar.c(), jM);
            Unit unit = Unit.f107790a;
        }
    }

    @Override // coil3.memory.e
    public long m() {
        long jM;
        synchronized (this.f69270c) {
            jM = this.f69268a.m();
        }
        return jM;
    }
}
package coil3.memory;

import coil3.memory.e;
import coil3.n;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.EmptySet;
import qd.m;

/* JADX INFO: compiled from: StrongMemoryCache.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ;\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0012\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010 R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcoil3/memory/a;", "Lcoil3/memory/k;", "Lcoil3/memory/l;", "weakMemoryCache", "<init>", "(Lcoil3/memory/l;)V", "Lcoil3/memory/e$b;", "key", "Lcoil3/memory/e$c;", "c", "(Lcoil3/memory/e$b;)Lcoil3/memory/e$c;", "Lcoil3/n;", "image", "", "", "", "extras", "", "size", "", "d", "(Lcoil3/memory/e$b;Lcoil3/n;Ljava/util/Map;J)V", "", "b", "(Lcoil3/memory/e$b;)Z", "e", "(J)V", "clear", "()V", "a", "Lcoil3/memory/l;", "m", "()J", "maxSize", "", "f", "()Ljava/util/Set;", "keys", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l f69248a;

    public a(@qd.l l lVar) {
        this.f69248a = lVar;
    }

    @Override // coil3.memory.k
    public long a() {
        return 0L;
    }

    @Override // coil3.memory.k
    public boolean b(@qd.l e.b bVar) {
        return false;
    }

    @Override // coil3.memory.k
    @m
    public e.c c(@qd.l e.b bVar) {
        return null;
    }

    @Override // coil3.memory.k
    public void clear() {
    }

    @Override // coil3.memory.k
    public void d(@qd.l e.b bVar, @qd.l n nVar, @qd.l Map<String, ? extends Object> map, long j10) {
        this.f69248a.d(bVar, nVar, map, j10);
    }

    @Override // coil3.memory.k
    public void e(long j10) {
    }

    @Override // coil3.memory.k
    @qd.l
    public Set<e.b> f() {
        return EmptySet.f107857a;
    }

    @Override // coil3.memory.k
    public long m() {
        return 0L;
    }
}
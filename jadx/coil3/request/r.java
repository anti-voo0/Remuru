package coil3.request;

import coil3.memory.e;
import kotlin.Metadata;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: RequestService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, d2 = {"Lcoil3/request/r;", "", "Lcoil3/request/f;", "request", "Lkotlinx/coroutines/m2;", "job", "", "findLifecycle", "Lcoil3/request/q;", "c", "(Lcoil3/request/f;Lkotlinx/coroutines/m2;Z)Lcoil3/request/q;", "Lcoil3/size/k;", "d", "(Lcoil3/request/f;)Lcoil3/size/k;", "sizeResolver", "Lcoil3/size/i;", "size", "Lcoil3/request/p;", "b", "(Lcoil3/request/f;Lcoil3/size/k;Lcoil3/size/i;)Lcoil3/request/p;", "options", "a", "(Lcoil3/request/p;)Lcoil3/request/p;", "Lcoil3/memory/e$c;", "cacheValue", "e", "(Lcoil3/request/f;Lcoil3/memory/e$c;)Z", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface r {
    @qd.l
    p a(@qd.l p pVar);

    @qd.l
    p b(@qd.l f fVar, @qd.l coil3.size.k kVar, @qd.l coil3.size.i iVar);

    @qd.l
    q c(@qd.l f fVar, @qd.l m2 m2Var, boolean z10);

    @qd.l
    coil3.size.k d(@qd.l f fVar);

    boolean e(@qd.l f fVar, @qd.l e.c cVar);
}
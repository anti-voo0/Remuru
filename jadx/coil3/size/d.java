package coil3.size;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RealSizeResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lcoil3/size/d;", "Lcoil3/size/k;", "Lcoil3/size/i;", "size", "<init>", "(Lcoil3/size/i;)V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/size/i;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class d implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final i f69554a;

    public d(@qd.l i iVar) {
        this.f69554a = iVar;
    }

    @Override // coil3.size.k
    @qd.m
    public Object a(@qd.l Continuation<? super i> continuation) {
        return this.f69554a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.g(this.f69554a, ((d) obj).f69554a);
    }

    public int hashCode() {
        return this.f69554a.hashCode();
    }

    @qd.l
    public String toString() {
        return "RealSizeResolver(size=" + this.f69554a + ')';
    }
}
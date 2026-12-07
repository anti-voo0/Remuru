package androidx.work;

import androidx.work.j0;
import com.google.common.util.concurrent.t1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Operation.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/work/k0;", "Landroidx/work/j0;", "Landroidx/lifecycle/v0;", "Landroidx/work/j0$b;", "state", "Lcom/google/common/util/concurrent/t1;", "Landroidx/work/j0$b$c;", "future", "<init>", "(Landroidx/lifecycle/v0;Lcom/google/common/util/concurrent/t1;)V", "getState", "()Landroidx/lifecycle/v0;", "a", "()Lcom/google/common/util/concurrent/t1;", "c", "Landroidx/lifecycle/v0;", "d", "Lcom/google/common/util/concurrent/t1;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class k0 implements j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.lifecycle.v0<j0.b> f65918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final t1<j0.b.c> f65919d;

    public k0(@qd.l androidx.lifecycle.v0<j0.b> state, @qd.l t1<j0.b.c> future) {
        Intrinsics.p(state, "state");
        Intrinsics.p(future, "future");
        this.f65918c = state;
        this.f65919d = future;
    }

    @Override // androidx.work.j0
    @qd.l
    public t1<j0.b.c> a() {
        return this.f65919d;
    }

    @Override // androidx.work.j0
    @qd.l
    public androidx.lifecycle.v0<j0.b> getState() {
        return this.f65918c;
    }
}
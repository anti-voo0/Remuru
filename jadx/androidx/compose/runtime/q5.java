package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: CancellationHandle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/q5;", "Landroidx/compose/runtime/m;", "Lkotlin/Function0;", "", "action", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "cancel", "()V", "b", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/runtime/internal/b;", "c", "Landroidx/compose/runtime/internal/c;", "didFireCancellation", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class q5 implements m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f31020d = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f31021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.internal.c f31022c = new androidx.compose.runtime.internal.c(0);

    public q5(@qd.l Function0<Unit> function0) {
        this.f31021b = function0;
    }

    @Override // androidx.compose.runtime.m
    public void cancel() {
        if (this.f31022c.compareAndSet(1, 1)) {
            return;
        }
        this.f31021b.invoke();
    }
}
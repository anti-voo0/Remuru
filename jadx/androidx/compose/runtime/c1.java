package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.PublishedApi;

/* JADX INFO: compiled from: Effects.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/runtime/c1;", "Landroidx/compose/runtime/f7;", "Lkotlinx/coroutines/r0;", "coroutineScope", "<init>", "(Lkotlinx/coroutines/r0;)V", "", "j", "()V", "w", "q", "a", "Lkotlinx/coroutines/r0;", "()Lkotlinx/coroutines/r0;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@PublishedApi
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class c1 implements f7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f29567b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f29568a;

    public c1(@qd.l kotlinx.coroutines.r0 r0Var) {
        this.f29568a = r0Var;
    }

    @qd.l
    public final kotlinx.coroutines.r0 a() {
        return this.f29568a;
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        kotlinx.coroutines.r0 r0Var = this.f29568a;
        if (r0Var instanceof h7) {
            ((h7) r0Var).d();
        } else {
            kotlinx.coroutines.s0.d(r0Var, new m3());
        }
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        kotlinx.coroutines.r0 r0Var = this.f29568a;
        if (r0Var instanceof h7) {
            ((h7) r0Var).d();
        } else {
            kotlinx.coroutines.s0.d(r0Var, new m3());
        }
    }
}
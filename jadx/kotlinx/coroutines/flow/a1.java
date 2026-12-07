package kotlinx.coroutines.flow;

import androidx.compose.animation.core.a2;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\u0007\u001a\u00020\u00062\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\t2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0004J\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0014`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lkotlinx/coroutines/flow/a1;", "Lkotlinx/coroutines/flow/internal/c;", "Lkotlinx/coroutines/flow/y0;", "<init>", "()V", "flow", "", "d", "(Lkotlinx/coroutines/flow/y0;)Z", "", "Lkotlin/coroutines/Continuation;", "", "f", "(Lkotlinx/coroutines/flow/y0;)[Lkotlin/coroutines/Continuation;", "g", "h", "()Z", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Lkotlinx/coroutines/internal/WorkaroundAtomicReference;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "_state", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowSlot\n+ 2 Concurrent.common.kt\nkotlinx/coroutines/internal/Concurrent_commonKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,433:1\n37#2,2:434\n1#3:436\n351#4,11:437\n*S KotlinDebug\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowSlot\n*L\n280#1:434,2\n303#1:437,11\n*E\n"})
final class a1 extends kotlinx.coroutines.flow.internal.c<y0<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final AtomicReference<Object> f109427a = new AtomicReference<>(null);

    @Override // kotlinx.coroutines.flow.internal.c
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@qd.l y0<?> y0Var) {
        if (this.f109427a.get() != null) {
            return false;
        }
        this.f109427a.set(z0.f110372a);
        return true;
    }

    @qd.m
    public final Object e(@qd.l Continuation<? super Unit> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        if (!a2.a(this.f109427a, z0.f110372a, pVar)) {
            Result.Companion companion = Result.f107742b;
            pVar.resumeWith(Unit.f107790a);
        }
        Object objX = pVar.x();
        return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
    }

    @Override // kotlinx.coroutines.flow.internal.c
    @qd.l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Continuation<Unit>[] b(@qd.l y0<?> y0Var) {
        this.f109427a.set(null);
        return kotlinx.coroutines.flow.internal.b.f109819a;
    }

    public final void g() {
        AtomicReference<Object> atomicReference = this.f109427a;
        while (true) {
            Object obj = atomicReference.get();
            if (obj == null || obj == z0.f110373b) {
                return;
            }
            if (obj == z0.f110372a) {
                if (a2.a(this.f109427a, obj, z0.f110373b)) {
                    return;
                }
            } else if (a2.a(this.f109427a, obj, z0.f110372a)) {
                Result.Companion companion = Result.f107742b;
                ((kotlinx.coroutines.p) obj).resumeWith(Unit.f107790a);
                return;
            }
        }
    }

    public final boolean h() {
        Object andSet = this.f109427a.getAndSet(z0.f110372a);
        Intrinsics.m(andSet);
        return andSet == z0.f110373b;
    }
}
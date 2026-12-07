package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u000b\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¨\u0006\u0017"}, d2 = {"Lkotlinx/coroutines/f1;", "T", "Lkotlinx/coroutines/internal/t0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/coroutines/Continuation;", "uCont", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "", "l2", "()Z", "k2", "", "state", "", "C0", "(Ljava/lang/Object;)V", "a2", "f2", "()Ljava/lang/Object;", "Lkotlinx/atomicfu/AtomicInt;", "_decision", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f1<T> extends kotlinx.coroutines.internal.t0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f109421e = AtomicIntegerFieldUpdater.newUpdater(f1.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public f1(@qd.l CoroutineContext coroutineContext, @qd.l Continuation<? super T> continuation) {
        super(coroutineContext, continuation);
    }

    private final /* synthetic */ int g2() {
        return this._decision$volatile;
    }

    private final /* synthetic */ void i2(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, Function1<? super Integer, Unit> function1) {
        while (true) {
            function1.invoke(Integer.valueOf(atomicIntegerFieldUpdater.get(obj)));
        }
    }

    private final /* synthetic */ void j2(int i10) {
        this._decision$volatile = i10;
    }

    private final boolean k2() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f109421e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f109421e.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean l2() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f109421e;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f109421e.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // kotlinx.coroutines.internal.t0, kotlinx.coroutines.s2
    protected void C0(@qd.m Object obj) {
        a2(obj);
    }

    @Override // kotlinx.coroutines.internal.t0, kotlinx.coroutines.a
    protected void a2(@qd.m Object obj) {
        if (k2()) {
            return;
        }
        kotlinx.coroutines.internal.m.d(IntrinsicsKt.e(this.f110491d), e0.a(obj, this.f110491d));
    }

    @qd.m
    public final Object f2() throws Throwable {
        if (l2()) {
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        Object objH = t2.h(g1());
        if (objH instanceof c0) {
            throw ((c0) objH).f108955a;
        }
        return objH;
    }
}
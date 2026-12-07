package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: CompletableDeferred.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lkotlinx/coroutines/y;", "T", "Lkotlinx/coroutines/s2;", "Lkotlinx/coroutines/x;", "Lkotlinx/coroutines/m2;", "parent", "<init>", "(Lkotlinx/coroutines/m2;)V", "r", "()Ljava/lang/Object;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "", "h", "(Ljava/lang/Object;)Z", "", "exception", "g", "(Ljava/lang/Throwable;)Z", "Lkotlinx/coroutines/selects/g;", "n0", "()Lkotlinx/coroutines/selects/g;", "onAwait", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class y<T> extends s2 implements x<T> {
    public y(@qd.m m2 m2Var) {
        super(true);
        n1(m2Var);
    }

    @Override // kotlinx.coroutines.z0
    @qd.m
    public Object f(@qd.l Continuation<? super T> continuation) throws Throwable {
        Object objD0 = D0(continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objD0;
    }

    @Override // kotlinx.coroutines.x
    public boolean g(@qd.l Throwable th) {
        return w1(new c0(th, false, 2, null));
    }

    @Override // kotlinx.coroutines.x
    public boolean h(T t10) {
        return w1(t10);
    }

    @Override // kotlinx.coroutines.z0
    @qd.l
    public kotlinx.coroutines.selects.g<T> n0() {
        return (kotlinx.coroutines.selects.g<T>) a1();
    }

    @Override // kotlinx.coroutines.z0
    public T r() {
        return (T) U0();
    }
}
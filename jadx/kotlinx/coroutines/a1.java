package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lkotlinx/coroutines/a1;", "T", "Lkotlinx/coroutines/a;", "Lkotlinx/coroutines/z0;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "", "active", "<init>", "(Lkotlin/coroutines/CoroutineContext;Z)V", "r", "()Ljava/lang/Object;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/g;", "n0", "()Lkotlinx/coroutines/selects/g;", "onAwait", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
class a1<T> extends a<T> implements z0<T> {
    public a1(@qd.l CoroutineContext coroutineContext, boolean z10) {
        super(coroutineContext, true, z10);
    }

    static <T> Object f2(a1<T> a1Var, Continuation<? super T> continuation) throws Throwable {
        Object objD0 = a1Var.D0(continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objD0;
    }

    @Override // kotlinx.coroutines.z0
    @qd.m
    public Object f(@qd.l Continuation<? super T> continuation) throws Throwable {
        Object objD0 = D0(continuation);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objD0;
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
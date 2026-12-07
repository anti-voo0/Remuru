package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlinx/coroutines/j", "kotlinx/coroutines/k"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class i {
    @qd.l
    public static final <T> z0<T> a(@qd.l r0 r0Var, @qd.l CoroutineContext coroutineContext, @qd.l t0 t0Var, @qd.l Function2<? super r0, ? super Continuation<? super T>, ? extends Object> function2) {
        return k.a(r0Var, coroutineContext, t0Var, function2);
    }

    @qd.m
    public static final <T> Object c(@qd.l m0 m0Var, @qd.l Function2<? super r0, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
        return k.g(m0Var, function2, continuation);
    }

    @qd.l
    public static final m2 d(@qd.l r0 r0Var, @qd.l CoroutineContext coroutineContext, @qd.l t0 t0Var, @qd.l Function2<? super r0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return k.e(r0Var, coroutineContext, t0Var, function2);
    }

    public static final <T> T f(@qd.l CoroutineContext coroutineContext, @qd.l Function2<? super r0, ? super Continuation<? super T>, ? extends Object> function2) throws InterruptedException {
        return (T) j.a(coroutineContext, function2);
    }

    @qd.m
    public static final <T> Object h(@qd.l CoroutineContext coroutineContext, @qd.l Function2<? super r0, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
        return k.g(coroutineContext, function2, continuation);
    }
}
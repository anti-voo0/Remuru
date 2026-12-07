package kotlinx.coroutines.channels;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.b3;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlinx/coroutines/channels/w", "kotlinx/coroutines/channels/x", "kotlinx/coroutines/channels/b0"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f109300a = "Channel was closed";

    @qd.l
    @PublishedApi
    public static final <E, R> l0<R> J(@qd.l l0<? extends E> l0Var, @qd.l CoroutineContext coroutineContext, @qd.l Function2<? super E, ? super Continuation<? super R>, ? extends Object> function2) {
        return b0.M(l0Var, coroutineContext, function2);
    }

    @qd.l
    @PublishedApi
    public static final <E, R> l0<R> L(@qd.l l0<? extends E> l0Var, @qd.l CoroutineContext coroutineContext, @qd.l Function3<? super Integer, ? super E, ? super Continuation<? super R>, ? extends Object> function3) {
        return b0.O(l0Var, coroutineContext, function3);
    }

    @PublishedApi
    public static final void b(@qd.l l0<?> l0Var, @qd.m Throwable th) {
        x.a(l0Var, th);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @b3
    public static final <E, R> R c(@qd.l d<E> dVar, @qd.l Function1<? super l0<? extends E>, ? extends R> function1) {
        return (R) b0.e(dVar, function1);
    }

    public static final <E, R> R d(@qd.l l0<? extends E> l0Var, @qd.l Function1<? super l0<? extends E>, ? extends R> function1) {
        return (R) x.b(l0Var, function1);
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and is no longer supported")
    @qd.m
    public static final <E> Object e(@qd.l d<E> dVar, @qd.l Function1<? super E, Unit> function1, @qd.l Continuation<? super Unit> continuation) {
        return b0.f(dVar, function1, continuation);
    }

    @qd.m
    @PublishedApi
    public static final <E, C extends m0<? super E>> Object e0(@qd.l l0<? extends E> l0Var, @qd.l C c10, @qd.l Continuation<? super C> continuation) {
        return b0.e0(l0Var, c10, continuation);
    }

    @qd.m
    public static final <E> Object f(@qd.l l0<? extends E> l0Var, @qd.l Function1<? super E, Unit> function1, @qd.l Continuation<? super Unit> continuation) {
        return x.c(l0Var, function1, continuation);
    }

    @qd.m
    @PublishedApi
    public static final <E, C extends Collection<? super E>> Object f0(@qd.l l0<? extends E> l0Var, @qd.l C c10, @qd.l Continuation<? super C> continuation) {
        return b0.f0(l0Var, c10, continuation);
    }

    @qd.l
    @PublishedApi
    public static final Function1<Throwable, Unit> g(@qd.l l0<?> l0Var) {
        return new y(l0Var);
    }

    @qd.m
    public static final <E> Object g0(@qd.l l0<? extends E> l0Var, @qd.l Continuation<? super List<? extends E>> continuation) {
        return x.g(l0Var, continuation);
    }

    @qd.l
    @PublishedApi
    public static final Function1<Throwable, Unit> h(@qd.l l0<?>... l0VarArr) {
        return new z(l0VarArr);
    }

    @qd.m
    @PublishedApi
    public static final <K, V, M extends Map<? super K, ? super V>> Object h0(@qd.l l0<? extends Pair<? extends K, ? extends V>> l0Var, @qd.l M m10, @qd.l Continuation<? super M> continuation) {
        return b0.g0(l0Var, m10, continuation);
    }

    @qd.l
    @PublishedApi
    public static final <E, K> l0<E> k(@qd.l l0<? extends E> l0Var, @qd.l CoroutineContext coroutineContext, @qd.l Function2<? super E, ? super Continuation<? super K>, ? extends Object> function2) {
        return b0.n(l0Var, coroutineContext, function2);
    }

    @qd.m
    @PublishedApi
    public static final <E> Object k0(@qd.l l0<? extends E> l0Var, @qd.l Continuation<? super Set<E>> continuation) {
        return b0.j0(l0Var, continuation);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    public static final Object l0(l0 l0Var, Continuation continuation) {
        return b0.j0(l0Var, continuation);
    }

    @qd.l
    public static final <E> Object m0(@qd.l m0<? super E> m0Var, E e10) {
        return w.b(m0Var, e10);
    }

    @qd.l
    @PublishedApi
    public static final <E, R, V> l0<V> q0(@qd.l l0<? extends E> l0Var, @qd.l l0<? extends R> l0Var2, @qd.l CoroutineContext coroutineContext, @qd.l Function2<? super E, ? super R, ? extends V> function2) {
        return b0.o0(l0Var, l0Var2, coroutineContext, function2);
    }

    @qd.l
    @PublishedApi
    public static final <E> l0<E> s(@qd.l l0<? extends E> l0Var, @qd.l CoroutineContext coroutineContext, @qd.l Function2<? super E, ? super Continuation<? super Boolean>, ? extends Object> function2) {
        return b0.v(l0Var, coroutineContext, function2);
    }

    @qd.l
    @PublishedApi
    public static final <E> l0<E> y(@qd.l l0<? extends E> l0Var) {
        return b0.B(l0Var);
    }
}
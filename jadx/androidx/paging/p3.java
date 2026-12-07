package androidx.paging;

import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"androidx/paging/q3", "androidx/paging/r3"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class p3 {
    @qd.l
    @androidx.annotation.j
    @JvmName(name = "filter")
    public static final <T> d3<T> a(@qd.l d3<T> d3Var, @qd.l Executor executor, @qd.l Function1<? super T, Boolean> function1) {
        return r3.a(d3Var, executor, function1);
    }

    @qd.l
    @androidx.annotation.j
    public static final <T, R> d3<R> c(@qd.l d3<T> d3Var, @qd.l Executor executor, @qd.l Function1<? super T, ? extends Iterable<? extends R>> function1) {
        return r3.b(d3Var, executor, function1);
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <T> d3<T> e(@qd.l d3<T> d3Var, @qd.l g5 g5Var, @qd.l T t10) {
        return q3.c(d3Var, g5Var, t10);
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <T> d3<T> f(@qd.l d3<T> d3Var, @qd.l T t10) {
        return q3.d(d3Var, t10);
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <T> d3<T> h(@qd.l d3<T> d3Var, @qd.l g5 g5Var, @qd.l T t10) {
        return q3.f(d3Var, g5Var, t10);
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <T> d3<T> i(@qd.l d3<T> d3Var, @qd.l T t10) {
        return q3.g(d3Var, t10);
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <R, T extends R> d3<R> k(@qd.l d3<T> d3Var, @qd.l g5 g5Var, @qd.l Executor executor, @qd.l Function2<? super T, ? super T, ? extends R> function2) {
        return r3.c(d3Var, g5Var, executor, function2);
    }

    @JvmOverloads
    @qd.l
    @androidx.annotation.j
    public static final <R, T extends R> d3<R> m(@qd.l d3<T> d3Var, @qd.l Executor executor, @qd.l Function2<? super T, ? super T, ? extends R> function2) {
        return r3.d(d3Var, executor, function2);
    }

    @qd.l
    @androidx.annotation.j
    public static final <T, R> d3<R> p(@qd.l d3<T> d3Var, @qd.l Executor executor, @qd.l Function1<? super T, ? extends R> function1) {
        return r3.f(d3Var, executor, function1);
    }

    @qd.l
    public static final <T, R> d3<R> r(@qd.l d3<T> d3Var, @qd.l Function2<? super b2<T>, ? super Continuation<? super b2<R>>, ? extends Object> function2) {
        return q3.l(d3Var, function2);
    }
}
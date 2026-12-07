package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlinx/coroutines/p2", "kotlinx/coroutines/q2"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class o2 {
    @qd.l
    public static final m2 A(@qd.l CoroutineContext coroutineContext) {
        return q2.z(coroutineContext);
    }

    @qd.l
    public static final m1 B(@qd.l m2 m2Var, boolean z10, @qd.l r2 r2Var) {
        return q2.A(m2Var, z10, r2Var);
    }

    public static final boolean D(@qd.l CoroutineContext coroutineContext) {
        return q2.C(coroutineContext);
    }

    @qd.l
    public static final a0 a(@qd.m m2 m2Var) {
        return new n2(m2Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    @JvmName(name = "Job")
    public static final m2 b(m2 m2Var) {
        return new n2(m2Var);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final void e(CoroutineContext coroutineContext) {
        q2.f(coroutineContext, null);
    }

    public static final void f(@qd.l CoroutineContext coroutineContext, @qd.m CancellationException cancellationException) {
        q2.f(coroutineContext, cancellationException);
    }

    public static final void g(@qd.l m2 m2Var, @qd.l String str, @qd.m Throwable th) {
        q2.g(m2Var, str, th);
    }

    @qd.m
    public static final Object l(@qd.l m2 m2Var, @qd.l Continuation<? super Unit> continuation) {
        return q2.l(m2Var, continuation);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final void m(CoroutineContext coroutineContext) {
        q2.o(coroutineContext, null);
    }

    public static final void o(@qd.l CoroutineContext coroutineContext, @qd.m CancellationException cancellationException) {
        q2.o(coroutineContext, cancellationException);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final void p(m2 m2Var) {
        q2.r(m2Var, null);
    }

    public static final void r(@qd.l m2 m2Var, @qd.m CancellationException cancellationException) {
        q2.r(m2Var, cancellationException);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This function does not do what its name implies: it will not cancel the future if just cancel() was called.", replaceWith = @ReplaceWith(expression = "this.invokeOnCancellation { future.cancel(false) }", imports = {}))
    public static final void w(@qd.l n<?> nVar, @qd.l Future<?> future) {
        p2.a(nVar, future);
    }

    @qd.l
    public static final m1 x(@qd.l m2 m2Var, @qd.l m1 m1Var) {
        return q2.w(m2Var, m1Var);
    }

    public static final void y(@qd.l CoroutineContext coroutineContext) {
        q2.x(coroutineContext);
    }

    public static final void z(@qd.l m2 m2Var) {
        q2.y(m2Var);
    }
}
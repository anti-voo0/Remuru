package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: CoroutineScope.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u001c\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\r\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aL\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b¢\u0006\u0002\b\u000bH\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0015\u001a\u00020\u0014*\u00020\u00002\u0010\b\u0002\u0010\u0013\u001a\n\u0018\u00010\u0011j\u0004\u0018\u0001`\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a%\u0010\u001a\u001a\u00020\u0014*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0011\u0010\u001c\u001a\u00020\u0014*\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0010\u0010\u001e\u001a\u00020\u0001H\u0086H¢\u0006\u0004\b\u001e\u0010\u001f\"\u001b\u0010$\u001a\u00020 *\u00020\u00008F¢\u0006\f\u0012\u0004\b#\u0010\u001d\u001a\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlin/coroutines/CoroutineContext;", "context", "m", "(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/r0;", "b", "()Lkotlinx/coroutines/r0;", "R", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "g", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/r0;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "", "d", "(Lkotlinx/coroutines/r0;Ljava/util/concurrent/CancellationException;)V", "", "message", "", "c", "(Lkotlinx/coroutines/r0;Ljava/lang/String;Ljava/lang/Throwable;)V", "j", "(Lkotlinx/coroutines/r0;)V", "h", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "k", "(Lkotlinx/coroutines/r0;)Z", "l", "isActive", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class s0 {
    @qd.l
    public static final r0 a(@qd.l CoroutineContext coroutineContext) {
        if (coroutineContext.e(m2.Z1) == null) {
            coroutineContext = coroutineContext.P(q2.c(null, 1, null));
        }
        return new kotlinx.coroutines.internal.h(coroutineContext);
    }

    @qd.l
    public static final r0 b() {
        return new kotlinx.coroutines.internal.h(CoroutineContext.Element.DefaultImpls.d((s2) m3.c(null, 1, null), j1.e()));
    }

    public static final void c(@qd.l r0 r0Var, @qd.l String str, @qd.m Throwable th) {
        d(r0Var, v1.a(str, th));
    }

    public static final void d(@qd.l r0 r0Var, @qd.m CancellationException cancellationException) {
        m2 m2Var = (m2) r0Var.getCoroutineContext().e(m2.Z1);
        if (m2Var != null) {
            m2Var.d(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + r0Var).toString());
        }
    }

    public static /* synthetic */ void e(r0 r0Var, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        c(r0Var, str, th);
    }

    public static /* synthetic */ void f(r0 r0Var, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        d(r0Var, cancellationException);
    }

    @qd.m
    public static final <R> Object g(@qd.l Function2<? super r0, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        kotlinx.coroutines.internal.t0 t0Var = new kotlinx.coroutines.internal.t0(continuation.getContext(), continuation);
        Object objB = zb.b.b(t0Var, t0Var, function2);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objB;
    }

    @qd.m
    public static final Object h(@qd.l Continuation<? super CoroutineContext> continuation) {
        return continuation.getContext();
    }

    private static final Object i(Continuation<? super CoroutineContext> continuation) {
        throw null;
    }

    public static final void j(@qd.l r0 r0Var) {
        q2.x(r0Var.getCoroutineContext());
    }

    public static final boolean k(@qd.l r0 r0Var) {
        m2 m2Var = (m2) r0Var.getCoroutineContext().e(m2.Z1);
        if (m2Var != null) {
            return m2Var.isActive();
        }
        return true;
    }

    public static /* synthetic */ void l(r0 r0Var) {
    }

    @qd.l
    public static final r0 m(@qd.l r0 r0Var, @qd.l CoroutineContext coroutineContext) {
        return new kotlinx.coroutines.internal.h(r0Var.getCoroutineContext().P(coroutineContext));
    }
}
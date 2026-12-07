package kotlinx.coroutines.selects;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.m0;

/* JADX INFO: compiled from: SelectOld.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a7\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u001f\b\u0004\u0010\u0005\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0081H¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u001f\b\u0004\u0010\u0005\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001¢\u0006\u0002\b\u0004H\u0081H¢\u0006\u0004\b\b\u0010\u0007\u001a'\u0010\f\u001a\u00020\u0003\"\u0004\b\u0000\u0010\t*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"R", "Lkotlin/Function1;", "Lkotlinx/coroutines/selects/c;", "", "Lkotlin/ExtensionFunctionType;", "builder", "e", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "T", "Lkotlinx/coroutines/n;", "result", "c", "(Lkotlinx/coroutines/n;Ljava/lang/Object;)V", "", "exception", "d", "(Lkotlinx/coroutines/n;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class p {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> void c(kotlinx.coroutines.n<? super T> nVar, T t10) {
        m0 m0Var = (m0) nVar.getContext().e(m0.f110534b);
        if (m0Var != null) {
            nVar.h0(m0Var, t10);
        } else {
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(t10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(kotlinx.coroutines.n<?> nVar, Throwable th) {
        m0 m0Var = (m0) nVar.getContext().e(m0.f110534b);
        if (m0Var != null) {
            nVar.w(m0Var, th);
        } else {
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(ResultKt.a(th));
        }
    }

    @qd.m
    @PublishedApi
    public static final <R> Object e(@qd.l Function1<? super c<? super R>, Unit> function1, @qd.l Continuation<? super R> continuation) {
        d dVar = new d(continuation);
        try {
            function1.invoke(dVar);
        } catch (Throwable th) {
            dVar.R(th);
        }
        Object objQ = dVar.Q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ;
    }

    @PublishedApi
    private static final <R> Object f(Function1<? super c<? super R>, Unit> function1, Continuation<? super R> continuation) {
        d dVar = new d(continuation);
        try {
            function1.invoke(dVar);
        } catch (Throwable th) {
            dVar.R(th);
        }
        Object objQ = dVar.Q();
        if (objQ == CoroutineSingletons.COROUTINE_SUSPENDED) {
            DebugProbesKt.c(continuation);
        }
        return objQ;
    }

    @qd.m
    @PublishedApi
    public static final <R> Object g(@qd.l Function1<? super c<? super R>, Unit> function1, @qd.l Continuation<? super R> continuation) {
        s sVar = new s(continuation);
        try {
            function1.invoke(sVar);
        } catch (Throwable th) {
            sVar.S(th);
        }
        Object objT = sVar.T();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objT;
    }

    @PublishedApi
    private static final <R> Object h(Function1<? super c<? super R>, Unit> function1, Continuation<? super R> continuation) {
        s sVar = new s(continuation);
        try {
            function1.invoke(sVar);
        } catch (Throwable th) {
            sVar.S(th);
        }
        Object objT = sVar.T();
        if (objT == CoroutineSingletons.COROUTINE_SUSPENDED) {
            DebugProbesKt.c(continuation);
        }
        return objT;
    }
}
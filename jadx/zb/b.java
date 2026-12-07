package zb;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.c0;
import kotlinx.coroutines.internal.g1;
import kotlinx.coroutines.internal.t0;
import kotlinx.coroutines.t2;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Undispatched.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001aX\u0010\r\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0002\b\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001aX\u0010\u000f\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0002\b\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u000e\u001aF\u0010\u0016\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\n2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014H\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"R", "T", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "receiver", "completion", "", "a", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "Lkotlinx/coroutines/internal/t0;", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Lkotlinx/coroutines/internal/t0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "c", "Lkotlin/Function1;", "", "", "shouldThrow", "Lkotlin/Function0;", "startBlock", "d", "(Lkotlinx/coroutines/internal/t0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUndispatched.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Undispatched.kt\nkotlinx/coroutines/intrinsics/UndispatchedKt\n+ 2 ProbesSupport.kt\nkotlinx/coroutines/internal/ProbesSupportKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,91:1\n61#1,4:99\n78#1,6:103\n84#1,5:111\n61#1,4:116\n78#1,6:120\n84#1,5:128\n8#2:92\n11#2,2:96\n91#3,3:93\n95#3:98\n57#4,2:109\n57#4,2:126\n57#4,2:133\n57#4,2:135\n*S KotlinDebug\n*F\n+ 1 Undispatched.kt\nkotlinx/coroutines/intrinsics/UndispatchedKt\n*L\n41#1:99,4\n41#1:103,6\n41#1:111,5\n52#1:116,4\n52#1:120,6\n52#1:128,5\n14#1:92\n19#1:96,2\n18#1:93,3\n18#1:98\n41#1:109,2\n52#1:126,2\n83#1:133,2\n84#1:135,2\n*E\n"})
public final class b {
    public static final <R, T> void a(@l Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2, R r10, @l Continuation<? super T> completion) {
        Object objInvoke;
        Intrinsics.p(completion, "completion");
        try {
            CoroutineContext context = completion.getContext();
            Object objI = g1.i(context, null);
            try {
                if (function2 instanceof BaseContinuationImpl) {
                    TypeIntrinsics.q(function2, 2);
                    objInvoke = function2.invoke(r10, completion);
                } else {
                    objInvoke = IntrinsicsKt.j(function2, r10, completion);
                }
                g1.f(context, objI);
                if (objInvoke != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    Result.Companion companion = Result.f107742b;
                    completion.resumeWith(objInvoke);
                }
            } catch (Throwable th) {
                g1.f(context, objI);
                throw th;
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.f107742b;
            completion.resumeWith(ResultKt.a(th2));
        }
    }

    @m
    public static final <T, R> Object b(@l t0<? super T> t0Var, R r10, @l Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2) {
        Object c0Var;
        Object objX1;
        try {
            if (function2 instanceof BaseContinuationImpl) {
                TypeIntrinsics.q(function2, 2);
                c0Var = function2.invoke(r10, t0Var);
            } else {
                c0Var = IntrinsicsKt.j(function2, r10, t0Var);
            }
        } catch (Throwable th) {
            c0Var = new c0(th, false, 2, null);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (c0Var == coroutineSingletons || (objX1 = t0Var.x1(c0Var)) == t2.f110791b) {
            return coroutineSingletons;
        }
        if (objX1 instanceof c0) {
            throw ((c0) objX1).f108955a;
        }
        return t2.h(objX1);
    }

    @m
    public static final <T, R> Object c(@l t0<? super T> t0Var, R r10, @l Function2<? super R, ? super Continuation<? super T>, ? extends Object> function2) throws Throwable {
        Object c0Var;
        Object objX1;
        try {
            if (function2 instanceof BaseContinuationImpl) {
                TypeIntrinsics.q(function2, 2);
                c0Var = function2.invoke(r10, t0Var);
            } else {
                c0Var = IntrinsicsKt.j(function2, r10, t0Var);
            }
        } catch (Throwable th) {
            c0Var = new c0(th, false, 2, null);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (c0Var == coroutineSingletons || (objX1 = t0Var.x1(c0Var)) == t2.f110791b) {
            return coroutineSingletons;
        }
        if (objX1 instanceof c0) {
            Throwable th2 = ((c0) objX1).f108955a;
            if (!(th2 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th2).f108930a != t0Var) {
                throw th2;
            }
            if (c0Var instanceof c0) {
                throw ((c0) c0Var).f108955a;
            }
        } else {
            c0Var = t2.h(objX1);
        }
        return c0Var;
    }

    private static final <T> Object d(t0<? super T> t0Var, Function1<? super Throwable, Boolean> function1, Function0<? extends Object> function0) throws Throwable {
        Object c0Var;
        Object objX1;
        try {
            c0Var = function0.invoke();
        } catch (Throwable th) {
            c0Var = new c0(th, false, 2, null);
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (c0Var == coroutineSingletons || (objX1 = t0Var.x1(c0Var)) == t2.f110791b) {
            return coroutineSingletons;
        }
        if (!(objX1 instanceof c0)) {
            return t2.h(objX1);
        }
        c0 c0Var2 = (c0) objX1;
        if (((Boolean) function1.invoke(c0Var2.f108955a)).booleanValue()) {
            throw c0Var2.f108955a;
        }
        if (c0Var instanceof c0) {
            throw ((c0) c0Var).f108955a;
        }
        return c0Var;
    }
}
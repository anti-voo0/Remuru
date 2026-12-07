package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Builders.common.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001aN\u0010\f\u001a\u00020\u000b*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\t¢\u0006\u0004\b\f\u0010\r\u001aZ\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\u0004\b\u0000\u0010\u000e*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\t¢\u0006\u0004\b\u0010\u0010\u0011\u001aT\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tH\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001aE\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u000e*\u00020\u00142)\b\b\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tH\u0086J¢\u0006\u0004\b\u0015\u0010\u0016\"\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u00178\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018¨\u0006\u001d"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/t0;", "start", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlinx/coroutines/m2;", "e", "(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/m2;", "T", "Lkotlinx/coroutines/z0;", "a", "(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/z0;", "g", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/m0;", "c", "(Lkotlinx/coroutines/m0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "I", "UNDECIDED", "b", "SUSPENDED", "RESUMED", "kotlinx-coroutines-core"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "kotlinx/coroutines/BuildersKt")
@SourceDebugExtension({"SMAP\nBuilders.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n+ 2 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,267:1\n91#2,5:268\n*S KotlinDebug\n*F\n+ 1 Builders.common.kt\nkotlinx/coroutines/BuildersKt__Builders_commonKt\n*L\n163#1:268,5\n*E\n"})
public final /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f110523a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f110524b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f110525c = 2;

    @qd.l
    public static final <T> z0<T> a(@qd.l r0 r0Var, @qd.l CoroutineContext coroutineContext, @qd.l t0 t0Var, @qd.l Function2<? super r0, ? super Continuation<? super T>, ? extends Object> function2) {
        CoroutineContext coroutineContextK = k0.k(r0Var, coroutineContext);
        z0<T> u2Var = t0Var.d() ? new u2<>(coroutineContextK, function2) : new a1<>(coroutineContextK, true, true);
        t0Var.c(function2, u2Var, u2Var);
        return u2Var;
    }

    public static z0 b(r0 r0Var, CoroutineContext coroutineContext, t0 t0Var, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        if ((i10 & 2) != 0) {
            t0Var = t0.DEFAULT;
        }
        return a(r0Var, coroutineContext, t0Var, function2);
    }

    @qd.m
    public static final <T> Object c(@qd.l m0 m0Var, @qd.l Function2<? super r0, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
        return g(m0Var, function2, continuation);
    }

    private static final <T> Object d(m0 m0Var, Function2<? super r0, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) {
        return g(m0Var, function2, continuation);
    }

    @qd.l
    public static final m2 e(@qd.l r0 r0Var, @qd.l CoroutineContext coroutineContext, @qd.l t0 t0Var, @qd.l Function2<? super r0, ? super Continuation<? super Unit>, ? extends Object> function2) {
        CoroutineContext coroutineContextK = k0.k(r0Var, coroutineContext);
        m2 v2Var = t0Var.d() ? new v2(coroutineContextK, function2) : new j3(coroutineContextK, true, true);
        t0Var.c(function2, v2Var, v2Var);
        return v2Var;
    }

    public static m2 f(r0 r0Var, CoroutineContext coroutineContext, t0 t0Var, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        if ((i10 & 2) != 0) {
            t0Var = t0.DEFAULT;
        }
        return e(r0Var, coroutineContext, t0Var, function2);
    }

    @qd.m
    public static final <T> Object g(@qd.l CoroutineContext coroutineContext, @qd.l Function2<? super r0, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
        Object objF2;
        CoroutineContext context = continuation.getContext();
        CoroutineContext coroutineContextJ = k0.j(context, coroutineContext);
        q2.x(coroutineContextJ);
        if (coroutineContextJ == context) {
            kotlinx.coroutines.internal.t0 t0Var = new kotlinx.coroutines.internal.t0(coroutineContextJ, continuation);
            objF2 = zb.b.b(t0Var, t0Var, function2);
        } else {
            ContinuationInterceptor.Key key = ContinuationInterceptor.X1;
            if (Intrinsics.g(coroutineContextJ.e(key), context.e(key))) {
                y3 y3Var = new y3(coroutineContextJ, continuation);
                CoroutineContext context2 = y3Var.getContext();
                Object objI = kotlinx.coroutines.internal.g1.i(context2, null);
                try {
                    Object objB = zb.b.b(y3Var, y3Var, function2);
                    kotlinx.coroutines.internal.g1.f(context2, objI);
                    objF2 = objB;
                } catch (Throwable th) {
                    kotlinx.coroutines.internal.g1.f(context2, objI);
                    throw th;
                }
            } else {
                f1 f1Var = new f1(coroutineContextJ, continuation);
                zb.a.e(function2, f1Var, f1Var);
                objF2 = f1Var.f2();
            }
        }
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objF2;
    }
}
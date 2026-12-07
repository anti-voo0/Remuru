package kotlinx.coroutines.future;

import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutionException;
import java.util.function.BiFunction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.k0;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.v1;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;
import kotlinx.coroutines.z0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Future.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aZ\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\f\u0010\r\u001a#\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b*\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0016\u001a\u00020\u0012*\u00020\u00112\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0018¢\u0006\u0004\b\u0019\u0010\u001a\u001a \u0010\u001b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0086@¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/t0;", "start", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "Ljava/util/concurrent/CompletableFuture;", "n", "(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;)Ljava/util/concurrent/CompletableFuture;", "Lkotlinx/coroutines/z0;", "f", "(Lkotlinx/coroutines/z0;)Ljava/util/concurrent/CompletableFuture;", "Lkotlinx/coroutines/m2;", "", "g", "(Lkotlinx/coroutines/m2;)Ljava/util/concurrent/CompletableFuture;", "future", "p", "(Lkotlinx/coroutines/m2;Ljava/util/concurrent/CompletableFuture;)V", "Ljava/util/concurrent/CompletionStage;", "j", "(Ljava/util/concurrent/CompletionStage;)Lkotlinx/coroutines/z0;", "m", "(Ljava/util/concurrent/CompletionStage;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFuture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Future.kt\nkotlinx/coroutines/future/FutureKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,208:1\n1#2:209\n351#3,11:210\n*S KotlinDebug\n*F\n+ 1 Future.kt\nkotlinx/coroutines/future/FutureKt\n*L\n168#1:210,11\n*E\n"})
public final class i {

    /* JADX INFO: compiled from: Future.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CompletableFuture<T> f110382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c<T> f110383b;

        a(CompletableFuture<T> completableFuture, c<T> cVar) {
            this.f110382a = completableFuture;
            this.f110383b = cVar;
        }

        public final void d(Throwable th) {
            this.f110382a.cancel(false);
            this.f110383b.cont = null;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Future.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m2 f110384a;

        b(m2 m2Var) {
            this.f110384a = m2Var;
        }

        public final void d(Object obj, Throwable th) {
            m2 m2Var = this.f110384a;
            if (th != null) {
                cancellationExceptionA = th instanceof CancellationException ? (CancellationException) th : null;
                if (cancellationExceptionA == null) {
                    cancellationExceptionA = v1.a("CompletableFuture was completed exceptionally", th);
                }
            }
            m2Var.d(cancellationExceptionA);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            d(obj, (Throwable) obj2);
            return Unit.f107790a;
        }
    }

    public static Object d(Function2 function2, Object obj, Throwable th) {
        return function2.invoke(obj, th);
    }

    public static Unit e(Function2 function2, Object obj, Throwable th) {
        return (Unit) function2.invoke(obj, th);
    }

    @l
    public static final <T> CompletableFuture<T> f(@l final z0<? extends T> z0Var) {
        final CompletableFuture<T> completableFuture = new CompletableFuture<>();
        p(z0Var, completableFuture);
        z0Var.A(new Function1() { // from class: kotlinx.coroutines.future.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i.h(completableFuture, z0Var, (Throwable) obj);
            }
        });
        return completableFuture;
    }

    @l
    public static final CompletableFuture<Unit> g(@l m2 m2Var) {
        final CompletableFuture<Unit> completableFuture = new CompletableFuture<>();
        p(m2Var, completableFuture);
        m2Var.A(new Function1() { // from class: kotlinx.coroutines.future.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i.i(completableFuture, (Throwable) obj);
            }
        });
        return completableFuture;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(CompletableFuture completableFuture, z0 z0Var, Throwable th) {
        try {
            completableFuture.complete(z0Var.r());
        } catch (Throwable th2) {
            completableFuture.completeExceptionally(th2);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(CompletableFuture completableFuture, Throwable th) {
        if (th == null) {
            completableFuture.complete(Unit.f107790a);
        } else {
            completableFuture.completeExceptionally(th);
        }
        return Unit.f107790a;
    }

    @l
    public static final <T> z0<T> j(@l CompletionStage<T> completionStage) {
        Throwable cause;
        CompletableFuture<T> completableFuture = completionStage.toCompletableFuture();
        if (!completableFuture.isDone()) {
            final x xVarC = z.c(null, 1, null);
            final Function2 function2 = new Function2() { // from class: kotlinx.coroutines.future.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i.k(xVarC, obj, (Throwable) obj2);
                }
            };
            completionStage.handle(new BiFunction() { // from class: kotlinx.coroutines.future.f
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return function2.invoke(obj, (Throwable) obj2);
                }
            });
            q2.B(xVarC, false, new kotlinx.coroutines.future.a(completableFuture), 1, null);
            return xVarC;
        }
        try {
            return z.a(completableFuture.get());
        } catch (Throwable th) {
            th = th;
            ExecutionException executionException = th instanceof ExecutionException ? (ExecutionException) th : null;
            if (executionException != null && (cause = executionException.getCause()) != null) {
                th = cause;
            }
            x xVarC2 = z.c(null, 1, null);
            xVarC2.g(th);
            return xVarC2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(x xVar, Object obj, Throwable th) {
        boolean zG;
        Throwable cause;
        try {
            if (th == null) {
                zG = xVar.h(obj);
            } else {
                CompletionException completionException = th instanceof CompletionException ? (CompletionException) th : null;
                if (completionException != null && (cause = completionException.getCause()) != null) {
                    th = cause;
                }
                zG = xVar.g(th);
            }
            return Boolean.valueOf(zG);
        } catch (Throwable th2) {
            o0.b(EmptyCoroutineContext.f108033a, th2);
            return Unit.f107790a;
        }
    }

    private static final Object l(Function2 function2, Object obj, Throwable th) {
        return function2.invoke(obj, th);
    }

    @m
    public static final <T> Object m(@l CompletionStage<T> completionStage, @l Continuation<? super T> continuation) throws Throwable {
        CompletableFuture<T> completableFuture = completionStage.toCompletableFuture();
        if (completableFuture.isDone()) {
            try {
                return completableFuture.get();
            } catch (ExecutionException e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    throw e10;
                }
                throw cause;
            }
        }
        p pVar = new p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        c cVar = new c(pVar);
        completionStage.handle(cVar);
        pVar.Y(new a(completableFuture, cVar));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    @l
    public static final <T> CompletableFuture<T> n(@l r0 r0Var, @l CoroutineContext coroutineContext, @l t0 t0Var, @l Function2<? super r0, ? super Continuation<? super T>, ? extends Object> function2) {
        if (t0Var.d()) {
            throw new IllegalArgumentException((t0Var + " start is not supported").toString());
        }
        CoroutineContext coroutineContextK = k0.k(r0Var, coroutineContext);
        CompletableFuture<T> completableFuture = new CompletableFuture<>();
        kotlinx.coroutines.future.b bVar = new kotlinx.coroutines.future.b(coroutineContextK, completableFuture);
        completableFuture.handle((BiFunction) bVar);
        t0Var.c(function2, bVar, bVar);
        return completableFuture;
    }

    public static /* synthetic */ CompletableFuture o(r0 r0Var, CoroutineContext coroutineContext, t0 t0Var, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        if ((i10 & 2) != 0) {
            t0Var = t0.DEFAULT;
        }
        return n(r0Var, coroutineContext, t0Var, function2);
    }

    private static final void p(m2 m2Var, CompletableFuture<?> completableFuture) {
        final b bVar = new b(m2Var);
        completableFuture.handle(new BiFunction() { // from class: kotlinx.coroutines.future.h
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return (Unit) bVar.invoke(obj, (Throwable) obj2);
            }
        });
    }

    private static final Unit q(Function2 function2, Object obj, Throwable th) {
        return (Unit) function2.invoke(obj, th);
    }
}
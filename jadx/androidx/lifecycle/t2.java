package androidx.lifecycle;

import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.w2;

/* JADX INFO: compiled from: WithLifecycleState.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a2\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\n\u0010\t\u001a*\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\u000b\u0010\t\u001a2\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\r\u0010\u000e\u001a*\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\f2\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\u000f\u0010\u0010\u001a*\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\f2\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\u0011\u0010\u0010\u001a*\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\f2\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\u0012\u0010\u0010\u001a2\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0081H¢\u0006\u0004\b\u0013\u0010\u0007\u001a@\u0010\u0018\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0081@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"R", "Landroidx/lifecycle/d0;", "Landroidx/lifecycle/d0$b;", "state", "Lkotlin/Function0;", "block", "n", "(Landroidx/lifecycle/d0;Landroidx/lifecycle/d0$b;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Landroidx/lifecycle/d0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "f", "Landroidx/lifecycle/o0;", "o", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$b;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Landroidx/lifecycle/o0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "g", "r", "", "dispatchNeeded", "Lkotlinx/coroutines/m0;", "lifecycleDispatcher", "a", "(Landroidx/lifecycle/d0;Landroidx/lifecycle/d0$b;ZLkotlinx/coroutines/m0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWithLifecycleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,175:1\n127#1,8:176\n127#1,8:184\n127#1,8:192\n127#1,8:200\n43#1,5:208\n127#1,8:213\n43#1,5:221\n127#1,8:226\n127#1,8:234\n127#1,8:242\n127#1,8:250\n318#2,11:258\n*S KotlinDebug\n*F\n+ 1 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n47#1:176,8\n57#1:184,8\n66#1:192,8\n75#1:200,8\n86#1:208,5\n86#1:213,8\n86#1:221,5\n86#1:226,8\n95#1:234,8\n104#1:242,8\n113#1:250,8\n148#1:258,11\n*E\n"})
public final class t2 {

    /* JADX INFO: compiled from: WithLifecycleState.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d0 f46938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f46939b;

        a(d0 d0Var, c cVar) {
            this.f46938a = d0Var;
            this.f46939b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f46938a.c(this.f46939b);
        }
    }

    /* JADX INFO: compiled from: WithLifecycleState.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.m0 f46940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0 f46941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f46942c;

        /* JADX INFO: compiled from: WithLifecycleState.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d0 f46943a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ c f46944b;

            a(d0 d0Var, c cVar) {
                this.f46943a = d0Var;
                this.f46944b = cVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f46943a.g(this.f46944b);
            }
        }

        b(kotlinx.coroutines.m0 m0Var, d0 d0Var, c cVar) {
            this.f46940a = m0Var;
            this.f46941b = d0Var;
            this.f46942c = cVar;
        }

        public final void d(Throwable th) {
            kotlinx.coroutines.m0 m0Var = this.f46940a;
            EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f108033a;
            if (m0Var.H0(emptyCoroutineContext)) {
                this.f46940a.q0(emptyCoroutineContext, new a(this.f46941b, this.f46942c));
            } else {
                this.f46941b.g(this.f46942c);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: WithLifecycleState.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/lifecycle/t2$c", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/o0;", "source", "Landroidx/lifecycle/d0$a;", "event", "", "k", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "lifecycle-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d0.b f46945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0 f46946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<R> f46947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0<R> f46948d;

        /* JADX WARN: Multi-variable type inference failed */
        c(d0.b bVar, d0 d0Var, kotlinx.coroutines.n<? super R> nVar, Function0<? extends R> function0) {
            this.f46945a = bVar;
            this.f46946b = d0Var;
            this.f46947c = nVar;
            this.f46948d = function0;
        }

        @Override // androidx.lifecycle.j0
        public void k(o0 source, d0.a event) {
            Object objA;
            Intrinsics.p(source, "source");
            Intrinsics.p(event, "event");
            if (event != d0.a.Companion.d(this.f46945a)) {
                if (event == d0.a.ON_DESTROY) {
                    this.f46946b.g(this);
                    Continuation continuation = this.f46947c;
                    Result.Companion companion = Result.f107742b;
                    continuation.resumeWith(ResultKt.a(new LifecycleDestroyedException()));
                    return;
                }
                return;
            }
            this.f46946b.g(this);
            Continuation continuation2 = this.f46947c;
            Function0<R> function0 = this.f46948d;
            try {
                Result.Companion companion2 = Result.f107742b;
                objA = function0.invoke();
            } catch (Throwable th) {
                Result.Companion companion3 = Result.f107742b;
                objA = ResultKt.a(th);
            }
            continuation2.resumeWith(objA);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: WithLifecycleState.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class d<R> implements Function0<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<R> f46949a;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function0<? extends R> function0) {
            this.f46949a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final R invoke() {
            return this.f46949a.invoke();
        }
    }

    @qd.m
    @PublishedApi
    public static final <R> Object a(@qd.l d0 d0Var, @qd.l d0.b bVar, boolean z10, @qd.l kotlinx.coroutines.m0 m0Var, @qd.l Function0<? extends R> function0, @qd.l Continuation<? super R> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        c cVar = new c(bVar, d0Var, pVar, function0);
        if (z10) {
            m0Var.q0(EmptyCoroutineContext.f108033a, new a(d0Var, cVar));
        } else {
            d0Var.c(cVar);
        }
        pVar.Y(new b(m0Var, d0Var, cVar));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    @qd.m
    public static final <R> Object b(@qd.l d0 d0Var, @qd.l Function0<? extends R> function0, @qd.l Continuation<? super R> continuation) {
        d0.b bVar = d0.b.CREATED;
        w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
        boolean zH0 = w2VarU0.H0(continuation.getContext());
        if (!zH0) {
            if (d0Var.d() == d0.b.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (d0Var.d().compareTo(bVar) >= 0) {
                return function0.invoke();
            }
        }
        return a(d0Var, bVar, zH0, w2VarU0, new d(function0), continuation);
    }

    @qd.m
    public static final <R> Object c(@qd.l o0 o0Var, @qd.l Function0<? extends R> function0, @qd.l Continuation<? super R> continuation) {
        d0 lifecycle = o0Var.getLifecycle();
        d0.b bVar = d0.b.CREATED;
        w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
        boolean zH0 = w2VarU0.H0(continuation.getContext());
        if (!zH0) {
            if (lifecycle.d() == d0.b.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.d().compareTo(bVar) >= 0) {
                return function0.invoke();
            }
        }
        return a(lifecycle, bVar, zH0, w2VarU0, new d(function0), continuation);
    }

    private static final <R> Object d(d0 d0Var, Function0<? extends R> function0, Continuation<? super R> continuation) {
        d0.b bVar = d0.b.CREATED;
        kotlinx.coroutines.j1.e().getClass();
        throw null;
    }

    private static final <R> Object e(o0 o0Var, Function0<? extends R> function0, Continuation<? super R> continuation) {
        o0Var.getLifecycle();
        d0.b bVar = d0.b.CREATED;
        kotlinx.coroutines.j1.e().getClass();
        throw null;
    }

    @qd.m
    public static final <R> Object f(@qd.l d0 d0Var, @qd.l Function0<? extends R> function0, @qd.l Continuation<? super R> continuation) {
        d0.b bVar = d0.b.RESUMED;
        w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
        boolean zH0 = w2VarU0.H0(continuation.getContext());
        if (!zH0) {
            if (d0Var.d() == d0.b.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (d0Var.d().compareTo(bVar) >= 0) {
                return function0.invoke();
            }
        }
        return a(d0Var, bVar, zH0, w2VarU0, new d(function0), continuation);
    }

    @qd.m
    public static final <R> Object g(@qd.l o0 o0Var, @qd.l Function0<? extends R> function0, @qd.l Continuation<? super R> continuation) {
        d0 lifecycle = o0Var.getLifecycle();
        d0.b bVar = d0.b.RESUMED;
        w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
        boolean zH0 = w2VarU0.H0(continuation.getContext());
        if (!zH0) {
            if (lifecycle.d() == d0.b.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.d().compareTo(bVar) >= 0) {
                return function0.invoke();
            }
        }
        return a(lifecycle, bVar, zH0, w2VarU0, new d(function0), continuation);
    }

    private static final <R> Object h(d0 d0Var, Function0<? extends R> function0, Continuation<? super R> continuation) {
        d0.b bVar = d0.b.RESUMED;
        kotlinx.coroutines.j1.e().getClass();
        throw null;
    }

    private static final <R> Object i(o0 o0Var, Function0<? extends R> function0, Continuation<? super R> continuation) {
        o0Var.getLifecycle();
        d0.b bVar = d0.b.RESUMED;
        kotlinx.coroutines.j1.e().getClass();
        throw null;
    }

    @qd.m
    public static final <R> Object j(@qd.l d0 d0Var, @qd.l Function0<? extends R> function0, @qd.l Continuation<? super R> continuation) {
        d0.b bVar = d0.b.STARTED;
        w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
        boolean zH0 = w2VarU0.H0(continuation.getContext());
        if (!zH0) {
            if (d0Var.d() == d0.b.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (d0Var.d().compareTo(bVar) >= 0) {
                return function0.invoke();
            }
        }
        return a(d0Var, bVar, zH0, w2VarU0, new d(function0), continuation);
    }

    @qd.m
    public static final <R> Object k(@qd.l o0 o0Var, @qd.l Function0<? extends R> function0, @qd.l Continuation<? super R> continuation) {
        d0 lifecycle = o0Var.getLifecycle();
        d0.b bVar = d0.b.STARTED;
        w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
        boolean zH0 = w2VarU0.H0(continuation.getContext());
        if (!zH0) {
            if (lifecycle.d() == d0.b.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.d().compareTo(bVar) >= 0) {
                return function0.invoke();
            }
        }
        return a(lifecycle, bVar, zH0, w2VarU0, new d(function0), continuation);
    }

    private static final <R> Object l(d0 d0Var, Function0<? extends R> function0, Continuation<? super R> continuation) {
        d0.b bVar = d0.b.STARTED;
        kotlinx.coroutines.j1.e().getClass();
        throw null;
    }

    private static final <R> Object m(o0 o0Var, Function0<? extends R> function0, Continuation<? super R> continuation) {
        o0Var.getLifecycle();
        d0.b bVar = d0.b.STARTED;
        kotlinx.coroutines.j1.e().getClass();
        throw null;
    }

    @qd.m
    public static final <R> Object n(@qd.l d0 d0Var, @qd.l d0.b bVar, @qd.l Function0<? extends R> function0, @qd.l Continuation<? super R> continuation) {
        if (bVar.compareTo(d0.b.CREATED) < 0) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + bVar).toString());
        }
        w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
        boolean zH0 = w2VarU0.H0(continuation.getContext());
        if (!zH0) {
            if (d0Var.d() == d0.b.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (d0Var.d().compareTo(bVar) >= 0) {
                return function0.invoke();
            }
        }
        return a(d0Var, bVar, zH0, w2VarU0, new d(function0), continuation);
    }

    @qd.m
    public static final <R> Object o(@qd.l o0 o0Var, @qd.l d0.b bVar, @qd.l Function0<? extends R> function0, @qd.l Continuation<? super R> continuation) {
        d0 lifecycle = o0Var.getLifecycle();
        if (bVar.compareTo(d0.b.CREATED) < 0) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + bVar).toString());
        }
        w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
        boolean zH0 = w2VarU0.H0(continuation.getContext());
        if (!zH0) {
            if (lifecycle.d() == d0.b.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.d().compareTo(bVar) >= 0) {
                return function0.invoke();
            }
        }
        return a(lifecycle, bVar, zH0, w2VarU0, new d(function0), continuation);
    }

    private static final <R> Object p(d0 d0Var, d0.b bVar, Function0<? extends R> function0, Continuation<? super R> continuation) {
        if (bVar.compareTo(d0.b.CREATED) >= 0) {
            kotlinx.coroutines.j1.e().getClass();
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + bVar).toString());
    }

    private static final <R> Object q(o0 o0Var, d0.b bVar, Function0<? extends R> function0, Continuation<? super R> continuation) {
        o0Var.getLifecycle();
        if (bVar.compareTo(d0.b.CREATED) >= 0) {
            kotlinx.coroutines.j1.e().getClass();
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + bVar).toString());
    }

    @qd.m
    @PublishedApi
    public static final <R> Object r(@qd.l d0 d0Var, @qd.l d0.b bVar, @qd.l Function0<? extends R> function0, @qd.l Continuation<? super R> continuation) {
        w2 w2VarU0 = kotlinx.coroutines.j1.e().U0();
        boolean zH0 = w2VarU0.H0(continuation.getContext());
        if (!zH0) {
            if (d0Var.d() == d0.b.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (d0Var.d().compareTo(bVar) >= 0) {
                return function0.invoke();
            }
        }
        return a(d0Var, bVar, zH0, w2VarU0, new d(function0), continuation);
    }

    @PublishedApi
    private static final <R> Object s(d0 d0Var, d0.b bVar, Function0<? extends R> function0, Continuation<? super R> continuation) {
        kotlinx.coroutines.j1.e().getClass();
        throw null;
    }
}
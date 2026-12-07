package androidx.work;

import androidx.concurrent.futures.d;
import com.google.common.util.concurrent.t1;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aX\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032'\u0010\n\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tH\u0000¢\u0006\u0004\b\f\u0010\r\u001a5\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u000e*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"T", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/t0;", "start", "Lkotlin/Function2;", "Lkotlinx/coroutines/r0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "Lcom/google/common/util/concurrent/t1;", "j", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;)Lcom/google/common/util/concurrent/t1;", "V", "Ljava/util/concurrent/Executor;", "", "debugTag", "Lkotlin/Function0;", "f", "(Ljava/util/concurrent/Executor;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/google/common/util/concurrent/t1;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class a0 {

    /* JADX INFO: compiled from: ListenableFuture.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.ListenableFutureKt$launchFuture$1$2", f = "ListenableFuture.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f64892b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<kotlinx.coroutines.r0, Continuation<? super T>, Object> f64893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d.a<T> f64894d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super T>, ? extends Object> function2, d.a<T> aVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f64893c = function2;
            this.f64894d = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f64893c, this.f64894d, continuation);
            aVar.f64892b = obj;
            return aVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.work.a0$a for r3v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r3.f64891a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.n(r4)     // Catch: java.lang.Throwable -> Ld java.util.concurrent.CancellationException -> L35
                goto L29
            Ld:
                r4 = move-exception
                goto L2f
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L17:
                kotlin.ResultKt.n(r4)
                java.lang.Object r4 = r3.f64892b
                kotlinx.coroutines.r0 r4 = (kotlinx.coroutines.r0) r4
                kotlin.jvm.functions.Function2<kotlinx.coroutines.r0, kotlin.coroutines.Continuation<? super T>, java.lang.Object> r1 = r3.f64893c     // Catch: java.lang.Throwable -> Ld java.util.concurrent.CancellationException -> L35
                r3.f64891a = r2     // Catch: java.lang.Throwable -> Ld java.util.concurrent.CancellationException -> L35
                java.lang.Object r4 = r1.invoke(r4, r3)     // Catch: java.lang.Throwable -> Ld java.util.concurrent.CancellationException -> L35
                if (r4 != r0) goto L29
                return r0
            L29:
                androidx.concurrent.futures.d$a<T> r0 = r3.f64894d     // Catch: java.lang.Throwable -> Ld java.util.concurrent.CancellationException -> L35
                r0.c(r4)     // Catch: java.lang.Throwable -> Ld java.util.concurrent.CancellationException -> L35
                goto L3a
            L2f:
                androidx.concurrent.futures.d$a<T> r0 = r3.f64894d
                r0.f(r4)
                goto L3a
            L35:
                androidx.concurrent.futures.d$a<T> r4 = r3.f64894d
                r4.d()
            L3a:
                kotlin.Unit r4 = kotlin.Unit.f107790a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.work.a0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public static void c(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    public static /* synthetic */ Object d(Executor executor, String str, Function0 function0, d.a aVar) {
        g(executor, str, function0, aVar);
        return str;
    }

    @qd.l
    public static final <V> t1<V> f(@qd.l final Executor executor, @qd.l final String debugTag, @qd.l final Function0<? extends V> block) {
        Intrinsics.p(executor, "<this>");
        Intrinsics.p(debugTag, "debugTag");
        Intrinsics.p(block, "block");
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.work.v
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                Executor executor2 = executor;
                String str = debugTag;
                a0.d(executor2, str, block, aVar);
                return str;
            }
        });
    }

    private static final Object g(Executor executor, String str, final Function0 function0, final d.a completer) {
        Intrinsics.p(completer, "completer");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        completer.a(new Runnable() { // from class: androidx.work.x
            @Override // java.lang.Runnable
            public final void run() {
                atomicBoolean.set(true);
            }
        }, m.INSTANCE);
        executor.execute(new Runnable() { // from class: androidx.work.y
            @Override // java.lang.Runnable
            public final void run() {
                a0.i(atomicBoolean, completer, function0);
            }
        });
        return str;
    }

    private static final void h(AtomicBoolean atomicBoolean) {
        atomicBoolean.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(AtomicBoolean atomicBoolean, d.a aVar, Function0 function0) {
        if (atomicBoolean.get()) {
            return;
        }
        try {
            aVar.c(function0.invoke());
        } catch (Throwable th) {
            aVar.f(th);
        }
    }

    @qd.l
    public static final <T> t1<T> j(@qd.l final CoroutineContext context, @qd.l final kotlinx.coroutines.t0 start, @qd.l final Function2<? super kotlinx.coroutines.r0, ? super Continuation<? super T>, ? extends Object> block) {
        Intrinsics.p(context, "context");
        Intrinsics.p(start, "start");
        Intrinsics.p(block, "block");
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.work.w
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return a0.l(context, start, block, aVar);
            }
        });
    }

    public static /* synthetic */ t1 k(CoroutineContext coroutineContext, kotlinx.coroutines.t0 t0Var, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f108033a;
        }
        if ((i10 & 2) != 0) {
            t0Var = kotlinx.coroutines.t0.DEFAULT;
        }
        return j(coroutineContext, t0Var, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object l(CoroutineContext coroutineContext, kotlinx.coroutines.t0 t0Var, Function2 function2, d.a completer) {
        Intrinsics.p(completer, "completer");
        final m2 m2Var = (m2) coroutineContext.e(m2.Z1);
        completer.a(new Runnable() { // from class: androidx.work.z
            @Override // java.lang.Runnable
            public final void run() {
                a0.m(m2Var);
            }
        }, m.INSTANCE);
        return kotlinx.coroutines.k.f(kotlinx.coroutines.s0.a(coroutineContext), null, t0Var, new a(function2, completer, null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(m2 m2Var) {
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
    }
}
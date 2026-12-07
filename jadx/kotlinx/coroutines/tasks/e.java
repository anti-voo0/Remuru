package kotlinx.coroutines.tasks;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.s2;
import kotlinx.coroutines.selects.g;
import kotlinx.coroutines.u;
import kotlinx.coroutines.w;
import kotlinx.coroutines.x;
import kotlinx.coroutines.z;
import kotlinx.coroutines.z0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\n\u001a \u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\f\u0010\r\u001a(\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0087@¢\u0006\u0004\b\u000e\u0010\u000f\u001a*\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"T", "Lkotlinx/coroutines/z0;", "Lcom/google/android/gms/tasks/Task;", "j", "(Lkotlinx/coroutines/z0;)Lcom/google/android/gms/tasks/Task;", "e", "(Lcom/google/android/gms/tasks/Task;)Lkotlinx/coroutines/z0;", "Lcom/google/android/gms/tasks/CancellationTokenSource;", "cancellationTokenSource", "f", "(Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/CancellationTokenSource;)Lkotlinx/coroutines/z0;", "g", "m", "(Lcom/google/android/gms/tasks/Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "(Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/CancellationTokenSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n", "kotlinx-coroutines-play-services"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTasks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tasks.kt\nkotlinx/coroutines/tasks/TasksKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,164:1\n351#2,11:165\n*S KotlinDebug\n*F\n+ 1 Tasks.kt\nkotlinx/coroutines/tasks/TasksKt\n*L\n136#1:165,11\n*E\n"})
public final class e {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Tasks.kt */
    @Metadata(d1 = {"\u0000\u0091\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00028\u0000H\u0097\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0097\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0097\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0010H\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0097\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0097\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0010H\u0096A¢\u0006\u0004\b\u001c\u0010\u0003J5\u0010\"\u001a\u00020!2#\u0010 \u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u001dH\u0096\u0001¢\u0006\u0004\b\"\u0010#JE\u0010&\u001a\u00020!2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2#\u0010 \u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u001dH\u0097\u0001¢\u0006\u0004\b&\u0010'J\u0018\u0010*\u001a\u00020(2\u0006\u0010)\u001a\u00020(H\u0097\u0003¢\u0006\u0004\b*\u0010+J\u0018\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0096\u0003¢\u0006\u0004\b.\u0010/J>\u00106\u001a\u00028\u0001\"\n\b\u0001\u00101*\u0004\u0018\u0001002\u0006\u00102\u001a\u00028\u00012\u0018\u00105\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00028\u000103H\u0096\u0001¢\u0006\u0004\b6\u00107J*\u0010;\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u00108*\u0002042\f\u0010:\u001a\b\u0012\u0004\u0012\u00028\u000109H\u0096\u0003¢\u0006\u0004\b;\u0010<J\u001c\u0010=\u001a\u00020,2\n\u0010:\u001a\u0006\u0012\u0002\b\u000309H\u0096\u0001¢\u0006\u0004\b=\u0010>R\u0011\u0010@\u001a\b\u0012\u0004\u0012\u00020(0?8\u0016X\u0096\u0005R\u000b\u0010A\u001a\u00020\f8\u0016X\u0096\u0005R\u000b\u0010B\u001a\u00020\f8\u0016X\u0096\u0005R\u000b\u0010C\u001a\u00020\f8\u0016X\u0096\u0005R\u000f\u0010:\u001a\u0006\u0012\u0002\b\u0003098\u0016X\u0096\u0005R\u0011\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000D8\u0016X\u0096\u0005R\u000b\u0010G\u001a\u00020F8\u0016X\u0096\u0005R\r\u0010H\u001a\u0004\u0018\u00010(8\u0016X\u0097\u0005¨\u0006I"}, d2 = {"kotlinx/coroutines/tasks/e$a", "Lkotlinx/coroutines/z0;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "r", "()Ljava/lang/Object;", "", "d0", "()Ljava/lang/Throwable;", "Ljava/util/concurrent/CancellationException;", "f0", "()Ljava/util/concurrent/CancellationException;", "", "start", "()Z", "cause", "", "d", "(Ljava/util/concurrent/CancellationException;)V", "cancel", "()V", "i", "(Ljava/lang/Throwable;)Z", "Lkotlinx/coroutines/w;", "child", "Lkotlinx/coroutines/u;", "W", "(Lkotlinx/coroutines/w;)Lkotlinx/coroutines/u;", "o0", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "handler", "Lkotlinx/coroutines/m1;", "A", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;", "onCancelling", "invokeImmediately", "e0", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/m1;", "Lkotlinx/coroutines/m2;", "other", "x", "(Lkotlinx/coroutines/m2;)Lkotlinx/coroutines/m2;", "Lkotlin/coroutines/CoroutineContext;", "context", "P", "(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", "", "R", "initial", "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", "operation", "k", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "E", "Lkotlin/coroutines/CoroutineContext$Key;", "key", "e", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "a", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext;", "Lkotlin/sequences/Sequence;", "children", "isActive", "isCancelled", "isCompleted", "Lkotlinx/coroutines/selects/g;", "onAwait", "Lkotlinx/coroutines/selects/e;", "onJoin", "parent", "kotlinx-coroutines-play-services"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a<T> implements z0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ x<T> f110809a;

        a(x<T> xVar) {
            this.f110809a = xVar;
        }

        @Override // kotlinx.coroutines.m2
        public m1 A(Function1<? super Throwable, Unit> function1) {
            return this.f110809a.A(function1);
        }

        @Override // kotlin.coroutines.CoroutineContext
        public CoroutineContext P(CoroutineContext coroutineContext) {
            return this.f110809a.P(coroutineContext);
        }

        @Override // kotlinx.coroutines.m2
        public kotlinx.coroutines.selects.e R() {
            return this.f110809a.R();
        }

        @Override // kotlinx.coroutines.m2
        @h2
        public u W(w wVar) {
            return this.f110809a.W(wVar);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public CoroutineContext a(CoroutineContext.Key<?> key) {
            return this.f110809a.a(key);
        }

        @Override // kotlinx.coroutines.m2
        public Sequence<m2> b0() {
            return this.f110809a.b0();
        }

        @Override // kotlinx.coroutines.m2, kotlinx.coroutines.channels.l0
        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
        public /* synthetic */ void cancel() {
            this.f110809a.cancel();
        }

        @Override // kotlinx.coroutines.m2, kotlinx.coroutines.channels.d
        public void d(CancellationException cancellationException) {
            this.f110809a.d(cancellationException);
        }

        @Override // kotlinx.coroutines.z0
        @a2
        public Throwable d0() {
            return this.f110809a.d0();
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <E extends CoroutineContext.Element> E e(CoroutineContext.Key<E> key) {
            return (E) this.f110809a.e(key);
        }

        @Override // kotlinx.coroutines.m2
        @h2
        public m1 e0(boolean z10, boolean z11, Function1<? super Throwable, Unit> function1) {
            return this.f110809a.e0(z10, z11, function1);
        }

        @Override // kotlinx.coroutines.z0
        public Object f(Continuation<? super T> continuation) {
            return this.f110809a.f(continuation);
        }

        @Override // kotlinx.coroutines.m2
        @h2
        public CancellationException f0() {
            return this.f110809a.f0();
        }

        @Override // kotlin.coroutines.CoroutineContext.Element
        public CoroutineContext.Key<?> getKey() {
            return this.f110809a.getKey();
        }

        @Override // kotlinx.coroutines.m2
        public m2 getParent() {
            return this.f110809a.getParent();
        }

        @Override // kotlinx.coroutines.m2, kotlinx.coroutines.channels.d
        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
        public /* synthetic */ boolean i(Throwable th) {
            return this.f110809a.i(th);
        }

        @Override // kotlinx.coroutines.m2
        public boolean isActive() {
            return this.f110809a.isActive();
        }

        @Override // kotlinx.coroutines.m2
        public boolean isCancelled() {
            return this.f110809a.isCancelled();
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <R> R k(R r10, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) this.f110809a.k(r10, function2);
        }

        @Override // kotlinx.coroutines.z0
        public g<T> n0() {
            return this.f110809a.n0();
        }

        @Override // kotlinx.coroutines.m2
        public boolean o() {
            return this.f110809a.o();
        }

        @Override // kotlinx.coroutines.m2
        public Object o0(Continuation<? super Unit> continuation) {
            return this.f110809a.o0(continuation);
        }

        @Override // kotlinx.coroutines.z0
        @a2
        public T r() {
            return this.f110809a.r();
        }

        @Override // kotlinx.coroutines.m2
        public boolean start() {
            return this.f110809a.start();
        }

        @Override // kotlinx.coroutines.m2
        @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        public m2 x(m2 m2Var) {
            return this.f110809a.x(m2Var);
        }
    }

    /* JADX INFO: compiled from: Tasks.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b<TResult> implements OnCompleteListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n<T> f110810a;

        /* JADX WARN: Multi-variable type inference failed */
        b(n<? super T> nVar) {
            this.f110810a = nVar;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task<T> task) {
            Exception exception = task.getException();
            if (exception != null) {
                Continuation continuation = this.f110810a;
                Result.Companion companion = Result.f107742b;
                continuation.resumeWith(ResultKt.a(exception));
            } else {
                if (task.isCanceled()) {
                    n.a.a(this.f110810a, null, 1, null);
                    return;
                }
                Continuation continuation2 = this.f110810a;
                Result.Companion companion2 = Result.f107742b;
                continuation2.resumeWith(task.getResult());
            }
        }
    }

    /* JADX INFO: compiled from: Tasks.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CancellationTokenSource f110811a;

        c(CancellationTokenSource cancellationTokenSource) {
            this.f110811a = cancellationTokenSource;
        }

        public final void d(Throwable th) {
            this.f110811a.cancel();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    public static Unit c(CancellationTokenSource cancellationTokenSource, Throwable th) {
        cancellationTokenSource.cancel();
        return Unit.f107790a;
    }

    @l
    public static final <T> z0<T> e(@l Task<T> task) {
        return g(task, null);
    }

    @l
    @a2
    public static final <T> z0<T> f(@l Task<T> task, @l CancellationTokenSource cancellationTokenSource) {
        return g(task, cancellationTokenSource);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> z0<T> g(Task<T> task, final CancellationTokenSource cancellationTokenSource) {
        final x xVarC = z.c(null, 1, null);
        if (task.isComplete()) {
            Exception exception = task.getException();
            if (exception != null) {
                xVarC.g(exception);
            } else if (task.isCanceled()) {
                m2.a.b(xVarC, null, 1, null);
            } else {
                xVarC.h(task.getResult());
            }
        } else {
            task.addOnCompleteListener(kotlinx.coroutines.tasks.a.f110803a, new OnCompleteListener() { // from class: kotlinx.coroutines.tasks.b
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    e.h(xVarC, task2);
                }
            });
        }
        if (cancellationTokenSource != null) {
            ((s2) xVarC).A(new Function1() { // from class: kotlinx.coroutines.tasks.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    cancellationTokenSource.cancel();
                    return Unit.f107790a;
                }
            });
        }
        return new a(xVarC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(x xVar, Task task) {
        Exception exception = task.getException();
        if (exception != null) {
            xVar.g(exception);
        } else if (task.isCanceled()) {
            m2.a.b(xVar, null, 1, null);
        } else {
            xVar.h(task.getResult());
        }
    }

    private static final Unit i(CancellationTokenSource cancellationTokenSource, Throwable th) {
        cancellationTokenSource.cancel();
        return Unit.f107790a;
    }

    @l
    public static final <T> Task<T> j(@l final z0<? extends T> z0Var) {
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        z0Var.A(new Function1() { // from class: kotlinx.coroutines.tasks.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e.k(cancellationTokenSource, z0Var, taskCompletionSource, (Throwable) obj);
            }
        });
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(CancellationTokenSource cancellationTokenSource, z0 z0Var, TaskCompletionSource taskCompletionSource, Throwable th) {
        if (th instanceof CancellationException) {
            cancellationTokenSource.cancel();
            return Unit.f107790a;
        }
        Throwable thD0 = z0Var.d0();
        if (thD0 == null) {
            taskCompletionSource.setResult(z0Var.r());
        } else {
            Exception runtimeExecutionException = thD0 instanceof Exception ? (Exception) thD0 : null;
            if (runtimeExecutionException == null) {
                runtimeExecutionException = new RuntimeExecutionException(thD0);
            }
            taskCompletionSource.setException(runtimeExecutionException);
        }
        return Unit.f107790a;
    }

    @m
    @a2
    public static final <T> Object l(@l Task<T> task, @l CancellationTokenSource cancellationTokenSource, @l Continuation<? super T> continuation) {
        return n(task, cancellationTokenSource, continuation);
    }

    @m
    public static final <T> Object m(@l Task<T> task, @l Continuation<? super T> continuation) {
        return n(task, null, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Object n(Task<T> task, CancellationTokenSource cancellationTokenSource, Continuation<? super T> continuation) throws Exception {
        if (!task.isComplete()) {
            p pVar = new p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            task.addOnCompleteListener(kotlinx.coroutines.tasks.a.f110803a, new b(pVar));
            if (cancellationTokenSource != null) {
                pVar.Y(new c(cancellationTokenSource));
            }
            Object objX = pVar.x();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objX;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }
}
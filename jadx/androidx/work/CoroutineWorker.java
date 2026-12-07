package androidx.work;

import android.content.Context;
import androidx.work.c0;
import com.google.common.util.concurrent.t1;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.q2;

/* JADX INFO: compiled from: CoroutineWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u0001:\u0001$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\tH¦@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u000f\u0010\rJ\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0018\u0010\u000bJ\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010#\u001a\u00020\u001d8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\u001a\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/c0;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lcom/google/common/util/concurrent/t1;", "Landroidx/work/c0$a;", "u", "()Lcom/google/common/util/concurrent/t1;", "w", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/q;", "z", "Landroidx/work/g;", "data", "", "C", "(Landroidx/work/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foregroundInfo", "B", "(Landroidx/work/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "q", "()V", "e", "Landroidx/work/WorkerParameters;", "Lkotlinx/coroutines/m0;", "f", "Lkotlinx/coroutines/m0;", "x", "()Lkotlinx/coroutines/m0;", "y", "coroutineContext", "a", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class CoroutineWorker extends c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final WorkerParameters f64865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.m0 f64866f;

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/work/CoroutineWorker$a;", "Lkotlinx/coroutines/m0;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "", "H0", "(Lkotlin/coroutines/CoroutineContext;)Z", "d", "Lkotlinx/coroutines/m0;", "U0", "()Lkotlinx/coroutines/m0;", "dispatcher", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a extends kotlinx.coroutines.m0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        public static final a f64867c = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final kotlinx.coroutines.m0 f64868d = kotlinx.coroutines.j1.a();

        private a() {
        }

        @Override // kotlinx.coroutines.m0
        public boolean H0(@qd.l CoroutineContext context) {
            Intrinsics.p(context, "context");
            return f64868d.H0(context);
        }

        @qd.l
        public final kotlinx.coroutines.m0 U0() {
            return f64868d;
        }

        @Override // kotlinx.coroutines.m0
        public void q0(@qd.l CoroutineContext context, @qd.l Runnable block) {
            Intrinsics.p(context, "context");
            Intrinsics.p(block, "block");
            f64868d.q0(context, block);
        }
    }

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/work/q;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/work/q;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", i = {}, l = {org.objectweb.asm.w.f117675h2}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super q>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64869a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CoroutineWorker.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f64869a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.f64869a = 1;
            Object objZ = coroutineWorker.z(this);
            return objZ == coroutineSingletons ? coroutineSingletons : objZ;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super q> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: CoroutineWorker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/work/c0$a;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/work/c0$a;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super c0.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f64871a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CoroutineWorker.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f64871a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            CoroutineWorker coroutineWorker = CoroutineWorker.this;
            this.f64871a = 1;
            Object objW = coroutineWorker.w(this);
            return objW == coroutineSingletons ? coroutineSingletons : objW;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super c0.a> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(@qd.l Context appContext, @qd.l WorkerParameters params) {
        super(appContext, params);
        Intrinsics.p(appContext, "appContext");
        Intrinsics.p(params, "params");
        this.f64865e = params;
        this.f64866f = a.f64867c;
    }

    static /* synthetic */ Object A(CoroutineWorker coroutineWorker, Continuation<? super q> continuation) {
        throw new IllegalStateException("Not implemented");
    }

    @Deprecated(message = "use withContext(...) inside doWork() instead.")
    public static /* synthetic */ void y() {
    }

    @qd.m
    public final Object B(@qd.l q qVar, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        Object objB = androidx.concurrent.futures.f.b(r(qVar), continuation);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f107790a;
    }

    @qd.m
    public final Object C(@qd.l g gVar, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        t1<Void> t1VarS = s(gVar);
        Intrinsics.o(t1VarS, "setProgressAsync(data)");
        Object objB = androidx.concurrent.futures.f.b(t1VarS, continuation);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f107790a;
    }

    @Override // androidx.work.c0
    @qd.l
    public final t1<q> d() {
        return a0.k(x().P(q2.c(null, 1, null)), null, new b(null), 2, null);
    }

    @Override // androidx.work.c0
    public final void q() {
    }

    @Override // androidx.work.c0
    @qd.l
    public final t1<c0.a> u() {
        CoroutineContext coroutineContextX = !Intrinsics.g(x(), a.f64867c) ? x() : this.f64865e.n();
        Intrinsics.o(coroutineContextX, "if (coroutineContext != …rkerContext\n            }");
        return a0.k(coroutineContextX.P(q2.c(null, 1, null)), null, new c(null), 2, null);
    }

    @qd.m
    public abstract Object w(@qd.l Continuation<? super c0.a> continuation);

    @qd.l
    public kotlinx.coroutines.m0 x() {
        return this.f64866f;
    }

    @qd.m
    public Object z(@qd.l Continuation<? super q> continuation) {
        A(this, continuation);
        throw null;
    }
}
package androidx.datastore.core;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.p;
import kotlinx.coroutines.channels.s;
import kotlinx.coroutines.channels.t;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: SimpleActor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bh\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\t\u0012\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R3\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Landroidx/datastore/core/k;", "T", "", "Lkotlinx/coroutines/r0;", "scope", "Lkotlin/Function1;", "", "", "onComplete", "Lkotlin/Function2;", "onUndeliveredElement", "Lkotlin/coroutines/Continuation;", "consumeMessage", "<init>", "(Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "msg", "e", "(Ljava/lang/Object;)V", "a", "Lkotlinx/coroutines/r0;", "b", "Lkotlin/jvm/functions/Function2;", "Lkotlinx/coroutines/channels/p;", "c", "Lkotlinx/coroutines/channels/p;", "messageQueue", "Ljava/util/concurrent/atomic/AtomicInteger;", "d", "Ljava/util/concurrent/atomic/AtomicInteger;", "remainingMessages", "datastore-core"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r0 f44588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function2<T, Continuation<? super Unit>, Object> f44589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final p<T> f44590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final AtomicInteger f44591d;

    /* JADX INFO: compiled from: SimpleActor.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n"}, d2 = {"<anonymous>", "", "T", "ex", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
    static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Throwable, Unit> f44592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k<T> f44593c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<T, Throwable, Unit> f44594d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super Throwable, Unit> function1, k<T> kVar, Function2<? super T, ? super Throwable, Unit> function2) {
            super(1);
            this.f44592b = function1;
            this.f44593c = kVar;
            this.f44594d = function2;
        }

        public final void d(@qd.m Throwable th) {
            Unit unit;
            this.f44592b.invoke(th);
            ((k) this.f44593c).f44590c.i0(th);
            do {
                Object objH = t.h(((k) this.f44593c).f44590c.B());
                if (objH == null) {
                    unit = null;
                } else {
                    this.f44594d.invoke((T) objH, th);
                    unit = Unit.f107790a;
                }
            } while (unit != null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SimpleActor.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.datastore.core.SimpleActor$offer$2", f = "SimpleActor.kt", i = {}, l = {122, 122}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f44595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f44596b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k<T> f44597c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k<T> kVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f44597c = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
            return new b(this.f44597c, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
        
            if (r1.invoke(r6, r5) != r0) goto L21;
         */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0054 A[PHI: r1 r6
          0x0054: PHI (r1v1 kotlin.jvm.functions.Function2) = (r1v2 kotlin.jvm.functions.Function2), (r1v4 kotlin.jvm.functions.Function2) binds: [B:16:0x0051, B:9:0x0018] A[DONT_GENERATE, DONT_INLINE]
          0x0054: PHI (r6v8 java.lang.Object) = (r6v15 java.lang.Object), (r6v0 java.lang.Object) binds: [B:16:0x0051, B:9:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005d -> B:21:0x0060). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@qd.l Object obj) {
            Function2 function2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f44596b;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (!(((k) this.f44597c).f44591d.get() > 0)) {
                    throw new IllegalStateException("Check failed.");
                }
                s0.j(((k) this.f44597c).f44588a);
                function2 = ((k) this.f44597c).f44589b;
                p pVar = ((k) this.f44597c).f44590c;
                this.f44595a = function2;
                this.f44596b = 1;
                obj = pVar.X(this);
                if (obj != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                if (((k) this.f44597c).f44591d.decrementAndGet() == 0) {
                    return Unit.f107790a;
                }
                s0.j(((k) this.f44597c).f44588a);
                function2 = ((k) this.f44597c).f44589b;
                p pVar2 = ((k) this.f44597c).f44590c;
                this.f44595a = function2;
                this.f44596b = 1;
                obj = pVar2.X(this);
                if (obj != coroutineSingletons) {
                    this.f44595a = null;
                    this.f44596b = 2;
                }
                return coroutineSingletons;
            }
            function2 = (Function2) this.f44595a;
            ResultKt.n(obj);
            this.f44595a = null;
            this.f44596b = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.l r0 r0Var, @qd.m Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(@qd.l r0 scope, @qd.l Function1<? super Throwable, Unit> onComplete, @qd.l Function2<? super T, ? super Throwable, Unit> onUndeliveredElement, @qd.l Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> consumeMessage) {
        Intrinsics.p(scope, "scope");
        Intrinsics.p(onComplete, "onComplete");
        Intrinsics.p(onUndeliveredElement, "onUndeliveredElement");
        Intrinsics.p(consumeMessage, "consumeMessage");
        this.f44588a = scope;
        this.f44589b = consumeMessage;
        this.f44590c = s.d(Integer.MAX_VALUE, null, null, 6, null);
        this.f44591d = new AtomicInteger(0);
        m2 m2Var = (m2) scope.getCoroutineContext().e(m2.Z1);
        if (m2Var == null) {
            return;
        }
        m2Var.A(new a(onComplete, this, onUndeliveredElement));
    }

    public final void e(T t10) {
        Object objN = this.f44590c.n(t10);
        if (objN instanceof t.a) {
            Throwable thF = t.f(objN);
            if (thF != null) {
                throw thF;
            }
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        if (objN instanceof t.c) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f44591d.getAndIncrement() == 0) {
            kotlinx.coroutines.k.f(this.f44588a, null, null, new b(this, null), 3, null);
        }
    }
}
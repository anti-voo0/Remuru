package androidx.paging;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SimpleChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\f\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00028\u0000H\u0096A¢\u0006\u0004\b\u000f\u0010\u0010J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\u000e\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001d\u001a\u00020\n2#\u0010\u001c\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\n0\u0019H\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00028\u0000H\u0097\u0001¢\u0006\u0004\b\u001f\u0010 R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020\u00168\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b)\u0010*R&\u0010/\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040,8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Landroidx/paging/c5;", "T", "Landroidx/paging/b5;", "Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/channels/m0;", "scope", "channel", "<init>", "(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/channels/m0;)V", "Lkotlin/Function0;", "", "block", "l0", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "element", "r0", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/t;", "n", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "cause", "", "i0", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "handler", "m", "(Lkotlin/jvm/functions/Function1;)V", "offer", "(Ljava/lang/Object;)Z", "b", "Lkotlinx/coroutines/channels/m0;", "c", "()Lkotlinx/coroutines/channels/m0;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "I", "()Z", "isClosedForSend", "Lkotlinx/coroutines/selects/i;", "j", "()Lkotlinx/coroutines/selects/i;", "onSend", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSimpleChannelFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleChannelFlow.kt\nandroidx/paging/SimpleProducerScopeImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,94:1\n1#2:95\n351#3,11:96\n*S KotlinDebug\n*F\n+ 1 SimpleChannelFlow.kt\nandroidx/paging/SimpleProducerScopeImpl\n*L\n86#1:96,11\n*E\n"})
public final class c5<T> implements b5<T>, kotlinx.coroutines.r0, kotlinx.coroutines.channels.m0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ kotlinx.coroutines.r0 f59826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.channels.m0<T> f59827b;

    /* JADX INFO: compiled from: SimpleChannelFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.SimpleProducerScopeImpl", f = "SimpleChannelFlow.kt", i = {0, 0}, l = {96}, m = "awaitClose", n = {"block", "job"}, s = {"L$0", "L$1"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f59829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f59830c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c5<T> f59831d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f59832e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c5<T> c5Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f59831d = c5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f59830c = obj;
            this.f59832e |= Integer.MIN_VALUE;
            return this.f59831d.l0(null, this);
        }
    }

    /* JADX INFO: compiled from: SimpleChannelFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.n<Unit> f59833a;

        /* JADX WARN: Multi-variable type inference failed */
        b(kotlinx.coroutines.n<? super Unit> nVar) {
            this.f59833a = nVar;
        }

        public final void d(Throwable th) {
            kotlinx.coroutines.n<Unit> nVar = this.f59833a;
            Result.Companion companion = Result.f107742b;
            nVar.resumeWith(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c5(@qd.l kotlinx.coroutines.r0 scope, @qd.l kotlinx.coroutines.channels.m0<? super T> channel) {
        Intrinsics.p(scope, "scope");
        Intrinsics.p(channel, "channel");
        this.f59826a = scope;
        this.f59827b = channel;
    }

    @Override // kotlinx.coroutines.channels.m0
    public boolean I() {
        return this.f59827b.I();
    }

    @Override // androidx.paging.b5
    @qd.l
    public kotlinx.coroutines.channels.m0<T> c() {
        return this.f59827b;
    }

    @Override // kotlinx.coroutines.r0
    @qd.l
    public CoroutineContext getCoroutineContext() {
        return this.f59826a.getCoroutineContext();
    }

    @Override // kotlinx.coroutines.channels.m0
    public boolean i0(@qd.m Throwable th) {
        return this.f59827b.i0(th);
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.l
    public kotlinx.coroutines.selects.i<T, kotlinx.coroutines.channels.m0<T>> j() {
        return this.f59827b.j();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.paging.b5
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l0(@qd.l Function0<Unit> function0, @qd.l Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f59832e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f59832e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        }
        Object obj = aVar.f59830c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f59832e;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                CoroutineContext.Element elementE = this.f59826a.getCoroutineContext().e(kotlinx.coroutines.m2.Z1);
                if (elementE == null) {
                    throw new IllegalStateException("Internal error, context should have a job.");
                }
                kotlinx.coroutines.m2 m2Var = (kotlinx.coroutines.m2) elementE;
                aVar.f59828a = function0;
                aVar.f59829b = m2Var;
                aVar.f59832e = 1;
                kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(aVar), 1);
                pVar.j0();
                m2Var.A(new b(pVar));
                if (pVar.x() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function0 = (Function0) aVar.f59828a;
                ResultKt.n(obj);
            }
            function0.invoke();
            return Unit.f107790a;
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.channels.m0
    public void m(@qd.l Function1<? super Throwable, Unit> handler) {
        Intrinsics.p(handler, "handler");
        this.f59827b.m(handler);
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.l
    public Object n(T t10) {
        return this.f59827b.n(t10);
    }

    @Override // kotlinx.coroutines.channels.m0
    @Deprecated(level = DeprecationLevel.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @ReplaceWith(expression = "trySend(element).isSuccess", imports = {}))
    public boolean offer(T t10) {
        return this.f59827b.offer(t10);
    }

    @Override // kotlinx.coroutines.channels.m0
    @qd.m
    public Object r0(T t10, @qd.l Continuation<? super Unit> continuation) {
        return this.f59827b.r0(t10, continuation);
    }
}
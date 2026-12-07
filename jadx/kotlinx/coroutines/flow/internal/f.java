package kotlinx.coroutines.flow.internal;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.channels.h0;
import kotlinx.coroutines.channels.j0;
import kotlinx.coroutines.channels.l0;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BA\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001e\u0010\u0017\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015H\u0094@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lkotlinx/coroutines/flow/internal/f;", "T", "Lkotlinx/coroutines/flow/internal/d;", "Lkotlinx/coroutines/flow/i;", "flow", "", "concurrency", "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Lkotlinx/coroutines/channels/j;", "onBufferOverflow", "<init>", "(Lkotlinx/coroutines/flow/i;ILkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/j;)V", "i", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/j;)Lkotlinx/coroutines/flow/internal/d;", "Lkotlinx/coroutines/r0;", "scope", "Lkotlinx/coroutines/channels/l0;", "m", "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/channels/l0;", "Lkotlinx/coroutines/channels/j0;", "", "g", "(Lkotlinx/coroutines/channels/j0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "()Ljava/lang/String;", "d", "Lkotlinx/coroutines/flow/i;", "e", "I", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class f<T> extends d<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<kotlinx.coroutines.flow.i<T>> f109836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f109837e;

    /* JADX INFO: compiled from: Merge.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a<T> implements kotlinx.coroutines.flow.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m2 f109838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.sync.h f109839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j0<T> f109840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ y<T> f109841d;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Merge.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2$1", f = "Merge.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
        static final class C1174a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f109842a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i<T> f109843b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ y<T> f109844c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.sync.h f109845d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C1174a(kotlinx.coroutines.flow.i<? extends T> iVar, y<T> yVar, kotlinx.coroutines.sync.h hVar, Continuation<? super C1174a> continuation) {
                super(2, continuation);
                this.f109843b = iVar;
                this.f109844c = yVar;
                this.f109845d = hVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1174a(this.f109843b, this.f109844c, this.f109845d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f109842a;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.flow.i<T> iVar = this.f109843b;
                        y<T> yVar = this.f109844c;
                        this.f109842a = 1;
                        if (iVar.collect(yVar, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    this.f109845d.release();
                    return Unit.f107790a;
                } catch (Throwable th) {
                    this.f109845d.release();
                    throw th;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C1174a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: Merge.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowMerge$collectTo$2", f = "Merge.kt", i = {0, 0}, l = {62}, m = "emit", n = {"this", "inner"}, s = {"L$0", "L$1"})
        static final class b extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f109846a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f109847b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f109848c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ a<T> f109849d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f109850e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(a<? super T> aVar, Continuation<? super b> continuation) {
                super(continuation);
                this.f109849d = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f109848c = obj;
                this.f109850e |= Integer.MIN_VALUE;
                return this.f109849d.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(m2 m2Var, kotlinx.coroutines.sync.h hVar, j0<? super T> j0Var, y<T> yVar) {
            this.f109838a = m2Var;
            this.f109839b = hVar;
            this.f109840c = j0Var;
            this.f109841d = yVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.j
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(kotlinx.coroutines.flow.i<? extends T> iVar, Continuation<? super Unit> continuation) throws Throwable {
            b bVar;
            a<T> aVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f109850e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f109850e = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(this, continuation);
                }
            }
            Object obj = bVar.f109848c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = bVar.f109850e;
            if (i11 == 0) {
                ResultKt.n(obj);
                m2 m2Var = this.f109838a;
                if (m2Var != null) {
                    o2.z(m2Var);
                }
                kotlinx.coroutines.sync.h hVar = this.f109839b;
                bVar.f109846a = this;
                bVar.f109847b = iVar;
                bVar.f109850e = 1;
                if (hVar.g(bVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iVar = (kotlinx.coroutines.flow.i) bVar.f109847b;
                aVar = (a) bVar.f109846a;
                ResultKt.n(obj);
            }
            kotlinx.coroutines.k.f(aVar.f109840c, null, null, new C1174a(iVar, aVar.f109841d, aVar.f109839b, null), 3, null);
            return Unit.f107790a;
        }
    }

    public /* synthetic */ f(kotlinx.coroutines.flow.i iVar, int i10, CoroutineContext coroutineContext, int i11, kotlinx.coroutines.channels.j jVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVar, i10, (i12 & 4) != 0 ? EmptyCoroutineContext.f108033a : coroutineContext, (i12 & 8) != 0 ? -2 : i11, (i12 & 16) != 0 ? kotlinx.coroutines.channels.j.SUSPEND : jVar);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    @qd.l
    protected String c() {
        return "concurrency=" + this.f109837e;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    @qd.m
    protected Object g(@qd.l j0<? super T> j0Var, @qd.l Continuation<? super Unit> continuation) {
        Object objCollect = this.f109836d.collect(new a((m2) continuation.getContext().e(m2.Z1), kotlinx.coroutines.sync.l.b(this.f109837e, 0, 2, null), j0Var, new y(j0Var)), continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
    }

    @Override // kotlinx.coroutines.flow.internal.d
    @qd.l
    protected d<T> i(@qd.l CoroutineContext coroutineContext, int i10, @qd.l kotlinx.coroutines.channels.j jVar) {
        return new f(this.f109836d, this.f109837e, coroutineContext, i10, jVar);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    @qd.l
    public l0<T> m(@qd.l r0 r0Var) {
        return h0.e(r0Var, this.f109826a, this.f109827b, k());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@qd.l kotlinx.coroutines.flow.i<? extends kotlinx.coroutines.flow.i<? extends T>> iVar, int i10, @qd.l CoroutineContext coroutineContext, int i11, @qd.l kotlinx.coroutines.channels.j jVar) {
        super(coroutineContext, i11, jVar);
        this.f109836d = iVar;
        this.f109837e = i10;
    }
}
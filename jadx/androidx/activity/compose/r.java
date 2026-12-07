package androidx.activity.compose;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.m0;
import kotlinx.coroutines.flow.w;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: PredictiveBackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014RS\u0010!\u001a3\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u000b0\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u00100\u001a\u00020(2\u0006\u0010,\u001a\u00020(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b)\u0010/¨\u00061"}, d2 = {"Landroidx/activity/compose/r;", "Landroidx/activity/compose/internal/a;", "Lkotlinx/coroutines/r0;", "scope", "Landroidx/activity/compose/b0;", "info", "<init>", "(Lkotlinx/coroutines/r0;Landroidx/activity/compose/b0;)V", "", "m", "()V", "Landroidx/activity/m;", "event", "h", "(Landroidx/activity/m;)V", "g", "f", "e", "Lkotlinx/coroutines/r0;", "l", "()Lkotlinx/coroutines/r0;", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/i;", "Lkotlin/ParameterName;", "name", "progress", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/jvm/functions/Function2;", "k", "()Lkotlin/jvm/functions/Function2;", "n", "(Lkotlin/jvm/functions/Function2;)V", "currentOnBack", "Lkotlinx/coroutines/channels/p;", "Lkotlinx/coroutines/channels/p;", "activeChannel", "Lkotlinx/coroutines/m2;", "Lkotlinx/coroutines/m2;", "activeJob", "", "i", "Z", "isPredictiveBack", "value", "d", "()Z", "(Z)V", "isBackEnabled", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class r extends androidx.activity.compose.internal.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f1330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private Function2<? super kotlinx.coroutines.flow.i<androidx.activity.m>, ? super Continuation<? super Unit>, ? extends Object> f1331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private kotlinx.coroutines.channels.p<androidx.activity.m> f1332g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private m2 f1333h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1334i;

    /* JADX INFO: compiled from: PredictiveBackHandler.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/i;", "Landroidx/activity/m;", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/i;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.activity.compose.ComposePredictiveBackHandler$currentOnBack$1", f = "PredictiveBackHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.flow.i<? extends androidx.activity.m>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1335a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f1335a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.i<androidx.activity.m> iVar, Continuation<? super Unit> continuation) {
            return ((a) create(iVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PredictiveBackHandler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.activity.compose.ComposePredictiveBackHandler$launchNewGesture$1", f = "PredictiveBackHandler.kt", i = {0}, l = {231}, m = "invokeSuspend", n = {"completed"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nPredictiveBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PredictiveBackHandler.kt\nandroidx/activity/compose/ComposePredictiveBackHandler$launchNewGesture$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,281:1\n1#2:282\n*E\n"})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f1336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1337b;

        /* JADX INFO: compiled from: PredictiveBackHandler.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/j;", "Landroidx/activity/m;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.activity.compose.ComposePredictiveBackHandler$launchNewGesture$1$1", f = "PredictiveBackHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function3<kotlinx.coroutines.flow.j<? super androidx.activity.m>, Throwable, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f1339a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Ref.BooleanRef f1340b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Ref.BooleanRef booleanRef, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f1340b = booleanRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f1339a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                this.f1340b.f108329a = true;
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object r(kotlinx.coroutines.flow.j<? super androidx.activity.m> jVar, Throwable th, Continuation<? super Unit> continuation) {
                return new a(this.f1340b, continuation).invokeSuspend(Unit.f107790a);
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.BooleanRef booleanRef;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f1337b;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (r.this.d()) {
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    Function2<kotlinx.coroutines.flow.i<androidx.activity.m>, Continuation<? super Unit>, Object> function2K = r.this.k();
                    kotlinx.coroutines.channels.p pVar = r.this.f1332g;
                    Intrinsics.m(pVar);
                    w.b bVar = new w.b(kotlinx.coroutines.flow.k.X(pVar), new a(booleanRef2, null));
                    this.f1336a = booleanRef2;
                    this.f1337b = 1;
                    if (function2K.invoke(bVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    booleanRef = booleanRef2;
                }
                return Unit.f107790a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) this.f1336a;
            ResultKt.n(obj);
            if (!booleanRef.f108329a) {
                throw new IllegalStateException("You must collect the progress flow");
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public r(@qd.l kotlinx.coroutines.r0 r0Var, @qd.l b0 b0Var) {
        super(b0Var);
        this.f1330e = r0Var;
        this.f1331f = new a(2, null);
    }

    private final void m() {
        this.f1332g = kotlinx.coroutines.channels.s.d(-2, kotlinx.coroutines.channels.j.SUSPEND, null, 4, null);
        this.f1333h = kotlinx.coroutines.k.f(this.f1330e, null, null, new b(null), 3, null);
    }

    @Override // androidx.activity.compose.internal.a
    public boolean d() {
        return super.d();
    }

    @Override // androidx.activity.compose.internal.a
    public void e() {
        kotlinx.coroutines.channels.p<androidx.activity.m> pVar = this.f1332g;
        if (pVar != null) {
            pVar.d(new CancellationException("onBack cancelled"));
        }
        m2 m2Var = this.f1333h;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f1332g = null;
        this.f1333h = null;
        this.f1334i = false;
    }

    @Override // androidx.activity.compose.internal.a
    public void f() {
        if (this.f1332g != null && !this.f1334i) {
            e();
        }
        if (this.f1332g == null) {
            this.f1334i = false;
            m();
        }
        kotlinx.coroutines.channels.p<androidx.activity.m> pVar = this.f1332g;
        if (pVar != null) {
            m0.a.a(pVar, null, 1, null);
        }
        this.f1334i = false;
    }

    @Override // androidx.activity.compose.internal.a
    public void g(@qd.l androidx.activity.m mVar) {
        kotlinx.coroutines.channels.p<androidx.activity.m> pVar = this.f1332g;
        if (pVar != null) {
            pVar.n(mVar);
        }
    }

    @Override // androidx.activity.compose.internal.a
    public void h(@qd.l androidx.activity.m mVar) {
        e();
        if (super.d()) {
            this.f1334i = true;
            m();
        }
    }

    @Override // androidx.activity.compose.internal.a
    public void i(boolean z10) {
        m2 m2Var;
        if (!z10 && super.d() && (m2Var = this.f1333h) != null && !m2Var.isActive()) {
            e();
        }
        super.i(z10);
    }

    @qd.l
    public final Function2<kotlinx.coroutines.flow.i<androidx.activity.m>, Continuation<? super Unit>, Object> k() {
        return this.f1331f;
    }

    @qd.l
    public final kotlinx.coroutines.r0 l() {
        return this.f1330e;
    }

    public final void n(@qd.l Function2<? super kotlinx.coroutines.flow.i<androidx.activity.m>, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f1331f = function2;
    }
}
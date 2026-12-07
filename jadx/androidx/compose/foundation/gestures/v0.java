package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.v0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000b\u001a\u00020\u0003*\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/gestures/v0;", "Landroidx/compose/foundation/gestures/p4;", "Landroidx/compose/animation/core/g0;", "", "flingDecay", "Landroidx/compose/ui/h0;", "motionDurationScale", "<init>", "(Landroidx/compose/animation/core/g0;Landroidx/compose/ui/h0;)V", "Landroidx/compose/foundation/gestures/d4;", "initialVelocity", "a", "(Landroidx/compose/foundation/gestures/d4;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/unit/e;", "density", "", "d", "(Landroidx/compose/ui/unit/e;)V", "Landroidx/compose/animation/core/g0;", "b", "Landroidx/compose/ui/h0;", "", "c", "I", "f", "()I", "g", "(I)V", "lastAnimationCycleCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class v0 implements p4 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9172d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.g0<Float> f9173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.h0 f9174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9175c;

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)F"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.DefaultFlingBehavior$performFling$2", f = "Scrollable.kt", i = {0, 0}, l = {1079}, m = "invokeSuspend", n = {"velocityLeft", "animationState"}, s = {"L$0", "L$1"}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Float>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f9179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ v0 f9180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d4 f9181f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f10, v0 v0Var, d4 d4Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9179d = f10;
            this.f9180e = v0Var;
            this.f9181f = d4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(Ref.FloatRef floatRef, d4 d4Var, Ref.FloatRef floatRef2, v0 v0Var, androidx.compose.animation.core.m mVar) {
            float fFloatValue = ((Number) mVar.g()).floatValue() - floatRef.f108333a;
            float f10 = d4Var.f(fFloatValue);
            floatRef.f108333a = ((Number) mVar.g()).floatValue();
            floatRef2.f108333a = ((Number) mVar.h()).floatValue();
            if (Math.abs(fFloatValue - f10) > 0.5f) {
                mVar.a();
            }
            v0Var.g(v0Var.f() + 1);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f9179d, this.f9180e, this.f9181f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f10;
            androidx.compose.animation.core.p pVar;
            Ref.FloatRef floatRef;
            androidx.compose.animation.core.g0 g0Var;
            Function1 function1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9178c;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (Math.abs(this.f9179d) > 1.0f) {
                    final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                    floatRef2.f108333a = this.f9179d;
                    final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                    androidx.compose.animation.core.p pVarC = androidx.compose.animation.core.q.c(0.0f, this.f9179d, 0L, 0L, false, 28, null);
                    try {
                        g0Var = this.f9180e.f9173a;
                        final d4 d4Var = this.f9181f;
                        final v0 v0Var = this.f9180e;
                        function1 = new Function1() { // from class: androidx.compose.foundation.gestures.u0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return v0.a.n(floatRef3, d4Var, floatRef2, v0Var, (androidx.compose.animation.core.m) obj2);
                            }
                        };
                        this.f9176a = floatRef2;
                        this.f9177b = pVarC;
                        this.f9178c = 1;
                        pVar = pVarC;
                        try {
                        } catch (CancellationException unused) {
                            floatRef = floatRef2;
                            floatRef.f108333a = ((Number) pVar.M()).floatValue();
                        }
                    } catch (CancellationException unused2) {
                        pVar = pVarC;
                    }
                    if (androidx.compose.animation.core.h3.z(pVar, g0Var, false, function1, this, 2, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    floatRef = floatRef2;
                    f10 = floatRef.f108333a;
                } else {
                    f10 = this.f9179d;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pVar = (androidx.compose.animation.core.p) this.f9177b;
                floatRef = (Ref.FloatRef) this.f9176a;
                try {
                    ResultKt.n(obj);
                } catch (CancellationException unused3) {
                    floatRef.f108333a = ((Number) pVar.M()).floatValue();
                }
                f10 = floatRef.f108333a;
            }
            return new Float(f10);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Float> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public v0(@qd.l androidx.compose.animation.core.g0<Float> g0Var, @qd.l androidx.compose.ui.h0 h0Var) {
        this.f9173a = g0Var;
        this.f9174b = h0Var;
    }

    @Override // androidx.compose.foundation.gestures.y2
    @qd.m
    public Object a(@qd.l d4 d4Var, float f10, @qd.l Continuation<? super Float> continuation) {
        this.f9175c = 0;
        return kotlinx.coroutines.i.h(this.f9174b, new a(f10, this, d4Var, null), continuation);
    }

    @Override // androidx.compose.foundation.gestures.p4
    public void d(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f9173a = androidx.compose.animation.t2.c(eVar);
    }

    public final int f() {
        return this.f9175c;
    }

    public final void g(int i10) {
        this.f9175c = i10;
    }

    public /* synthetic */ v0(androidx.compose.animation.core.g0 g0Var, androidx.compose.ui.h0 h0Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(g0Var, (i10 & 2) != 0 ? t4.g() : h0Var);
    }
}
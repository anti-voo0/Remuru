package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.t4;
import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\u001aO\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001ae\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001c\u0010\u0017\u001a\u00020\u0015*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u0017\u0010\u0018\"&\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00050\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0014\u0010'\u001a\u00020$8\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010&\"\u001a\u0010-\u001a\u00020(8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u001a\u00103\u001a\u00020.8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0014\u00106\u001a\u0002048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u00105\"\u0018\u00109\u001a\u00020\u0005*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/gestures/b5;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "enabled", "reverseDirection", "Landroidx/compose/foundation/gestures/y2;", "flingBehavior", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "k", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/f5;", "overscrollEffect", "Landroidx/compose/foundation/gestures/k0;", "bringIntoViewSpec", "j", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/b5;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/f5;ZZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/gestures/k0;)Landroidx/compose/ui/g0;", "Landroidx/compose/foundation/gestures/g5;", "Lo0/g;", "offset", "n", "(Landroidx/compose/foundation/gestures/g5;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/t0;", "a", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "CanDragCalculation", "Landroidx/compose/foundation/gestures/d4;", "b", "Landroidx/compose/foundation/gestures/d4;", "NoOpScrollScope", "", "c", "F", "DefaultScrollMotionDurationScaleFactor", "Landroidx/compose/ui/h0;", "d", "Landroidx/compose/ui/h0;", "g", "()Landroidx/compose/ui/h0;", "DefaultScrollMotionDurationScale", "Landroidx/compose/ui/unit/e;", "e", "Landroidx/compose/ui/unit/e;", "i", "()Landroidx/compose/ui/unit/e;", "UnityDensity", "", "D", "VerticalAxisThresholdAngle", "h", "(Landroidx/compose/foundation/gestures/y2;)Z", "shouldBeTriggeredByMouseWheel", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f9137c = 1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final double f9140f = 0.7853981633974483d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Function1<androidx.compose.ui.input.pointer.t0, Boolean> f9135a = new s4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final d4 f9136b = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.h0 f9138d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.unit.e f9139e = new c();

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/t4$a", "Landroidx/compose/ui/h0;", "", "g0", "()F", "scaleFactor", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements androidx.compose.ui.h0 {
        a() {
        }

        @Override // kotlin.coroutines.CoroutineContext
        public CoroutineContext P(CoroutineContext coroutineContext) {
            return CoroutineContext.Element.DefaultImpls.d(this, coroutineContext);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public CoroutineContext a(CoroutineContext.Key<?> key) {
            return CoroutineContext.Element.DefaultImpls.c(this, key);
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <E extends CoroutineContext.Element> E e(CoroutineContext.Key<E> key) {
            return (E) CoroutineContext.Element.DefaultImpls.b(this, key);
        }

        @Override // androidx.compose.ui.h0
        public float g0() {
            return 1.0f;
        }

        @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
        public <R> R k(R r10, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
            return (R) CoroutineContext.Element.DefaultImpls.a(this, r10, function2);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"androidx/compose/foundation/gestures/t4$b", "Landroidx/compose/foundation/gestures/d4;", "", "pixels", "f", "(F)F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements d4 {
        b() {
        }

        @Override // androidx.compose.foundation.gestures.d4
        public float f(float f10) {
            return f10;
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, d2 = {"androidx/compose/foundation/gestures/t4$c", "Landroidx/compose/ui/unit/e;", "", "a", "()F", "density", "s0", "fontScale", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements androidx.compose.ui.unit.e {
        c() {
        }

        @Override // androidx.compose.ui.unit.e
        public float a() {
            return 1.0f;
        }

        @Override // androidx.compose.ui.unit.o
        public float s0() {
            return 1.0f;
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableKt", f = "Scrollable.kt", i = {0, 0}, l = {1149}, m = "semanticsScrollBy-d-4ec7I", n = {"$this$semanticsScrollBy_u2dd_u2d4ec7I", "previousValue"}, s = {"L$0", "L$1"}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f9143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9144d;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9143c = obj;
            this.f9144d |= Integer.MIN_VALUE;
            return t4.n(null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: Scrollable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/m3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/m3;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2", f = "Scrollable.kt", i = {}, l = {1150}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<m3, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f9145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f9146b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g5 f9147c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f9148d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f9149e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(g5 g5Var, long j10, Ref.FloatRef floatRef, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f9147c = g5Var;
            this.f9148d = j10;
            this.f9149e = floatRef;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(Ref.FloatRef floatRef, g5 g5Var, m3 m3Var, float f10, float f11) {
            long J = g5Var.J(g5Var.z(f10 - floatRef.f108333a));
            androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
            floatRef.f108333a += g5Var.z(g5Var.I(m3Var.b(J, androidx.compose.ui.input.nestedscroll.g.f33760c)));
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f9147c, this.f9148d, this.f9149e, continuation);
            eVar.f9146b = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9145a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final m3 m3Var = (m3) this.f9146b;
                float fI = this.f9147c.I(this.f9148d);
                final Ref.FloatRef floatRef = this.f9149e;
                final g5 g5Var = this.f9147c;
                Function2 function2 = new Function2() { // from class: androidx.compose.foundation.gestures.u4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return t4.e.n(floatRef, g5Var, m3Var, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.f9145a = 1;
                if (androidx.compose.animation.core.h3.o(0.0f, fI, 0.0f, null, function2, this, 12, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(m3 m3Var, Continuation<? super Unit> continuation) {
            return ((e) create(m3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(androidx.compose.ui.input.pointer.t0 t0Var) {
        androidx.compose.ui.input.pointer.t0.f33964b.getClass();
        int i10 = androidx.compose.ui.input.pointer.t0.f33967e;
        boolean z10 = false;
        if (t0Var != null && t0Var.l() == i10) {
            z10 = true;
        }
        return !z10;
    }

    public static final boolean d(y2 y2Var) {
        return !(y2Var instanceof p4);
    }

    @qd.l
    public static final Function1<androidx.compose.ui.input.pointer.t0, Boolean> f() {
        return f9135a;
    }

    @qd.l
    public static final androidx.compose.ui.h0 g() {
        return f9138d;
    }

    private static final boolean h(y2 y2Var) {
        return !(y2Var instanceof p4);
    }

    @qd.l
    public static final androidx.compose.ui.unit.e i() {
        return f9139e;
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, @qd.l b5 b5Var, @qd.l u3 u3Var, @qd.m androidx.compose.foundation.f5 f5Var, boolean z10, boolean z11, @qd.m y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m k0 k0Var) {
        return g0Var.w3(new r4(b5Var, u3Var, f5Var, z10, z11, y2Var, jVar, k0Var));
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 k(@qd.l androidx.compose.ui.g0 g0Var, @qd.l b5 b5Var, @qd.l u3 u3Var, boolean z10, boolean z11, @qd.m y2 y2Var, @qd.m androidx.compose.foundation.interaction.j jVar) {
        return l(g0Var, b5Var, u3Var, null, z10, z11, y2Var, jVar, null, 128, null);
    }

    public static /* synthetic */ androidx.compose.ui.g0 l(androidx.compose.ui.g0 g0Var, b5 b5Var, u3 u3Var, androidx.compose.foundation.f5 f5Var, boolean z10, boolean z11, y2 y2Var, androidx.compose.foundation.interaction.j jVar, k0 k0Var, int i10, Object obj) {
        k0 k0Var2;
        androidx.compose.ui.g0 g0Var2;
        b5 b5Var2;
        u3 u3Var2;
        androidx.compose.foundation.f5 f5Var2;
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        boolean z13 = (i10 & 16) != 0 ? false : z11;
        y2 y2Var2 = (i10 & 32) != 0 ? null : y2Var;
        androidx.compose.foundation.interaction.j jVar2 = (i10 & 64) != 0 ? null : jVar;
        if ((i10 & 128) != 0) {
            k0Var2 = null;
            g0Var2 = g0Var;
            u3Var2 = u3Var;
            f5Var2 = f5Var;
            b5Var2 = b5Var;
        } else {
            k0Var2 = k0Var;
            g0Var2 = g0Var;
            b5Var2 = b5Var;
            u3Var2 = u3Var;
            f5Var2 = f5Var;
        }
        return j(g0Var2, b5Var2, u3Var2, f5Var2, z12, z13, y2Var2, jVar2, k0Var2);
    }

    public static /* synthetic */ androidx.compose.ui.g0 m(androidx.compose.ui.g0 g0Var, b5 b5Var, u3 u3Var, boolean z10, boolean z11, y2 y2Var, androidx.compose.foundation.interaction.j jVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return k(g0Var, b5Var, u3Var, z12, z11, (i10 & 16) != 0 ? null : y2Var, (i10 & 32) != 0 ? null : jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object n(g5 g5Var, long j10, Continuation<? super o0.g> continuation) {
        d dVar;
        Ref.FloatRef floatRef;
        g5 g5Var2;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f9144d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f9144d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object obj = dVar.f9143c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f9144d;
        if (i11 == 0) {
            ResultKt.n(obj);
            floatRef = new Ref.FloatRef();
            androidx.compose.foundation.z4 z4Var = androidx.compose.foundation.z4.Default;
            e eVar = new e(g5Var, j10, floatRef, null);
            dVar.f9141a = g5Var;
            dVar.f9142b = floatRef;
            dVar.f9144d = 1;
            if (g5Var.B(z4Var, eVar, dVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            g5Var2 = g5Var;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ref.FloatRef floatRef2 = (Ref.FloatRef) dVar.f9142b;
            g5 g5Var3 = (g5) dVar.f9141a;
            ResultKt.n(obj);
            floatRef = floatRef2;
            g5Var2 = g5Var3;
        }
        return o0.g.d(g5Var2.J(floatRef.f108333a));
    }
}
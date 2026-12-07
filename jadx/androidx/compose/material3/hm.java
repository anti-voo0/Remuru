package androidx.compose.material3;

import androidx.compose.material3.hm;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WideNavigationRailState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ2\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\f\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u0013\u0010\u0011J\u0018\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR \u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010\u000b\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010#R\u0014\u0010'\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010&R\u0011\u0010*\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Landroidx/compose/material3/hm;", "Landroidx/compose/material3/rb0;", "state", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/animation/core/n;", "", "animationSpec", "<init>", "(Landroidx/compose/material3/rb0;Landroidx/compose/ui/unit/e;Landroidx/compose/animation/core/n;)V", "Landroidx/compose/material3/yb0;", "targetValue", "velocity", "", "o", "(Landroidx/compose/material3/yb0;Landroidx/compose/animation/core/n;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "f", "h", "(Landroidx/compose/material3/yb0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "t", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Landroidx/compose/animation/core/n;", "r", "()Landroidx/compose/animation/core/n;", "Landroidx/compose/material3/internal/a0;", "c", "Landroidx/compose/material3/internal/a0;", "q", "()Landroidx/compose/material3/internal/a0;", "anchoredDraggableState", "d", "()Landroidx/compose/material3/yb0;", "currentValue", "", "()Z", "isAnimating", "s", "()F", "currentOffset", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nWideNavigationRailState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRailState.kt\nandroidx/compose/material3/ModalWideNavigationRailState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,261:1\n1#2:262\n113#3:263\n*S KotlinDebug\n*F\n+ 1 WideNavigationRailState.kt\nandroidx/compose/material3/ModalWideNavigationRailState\n*L\n177#1:263\n*E\n"})
public final class hm implements rb0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f22541d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ rb0 f22542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f22543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.material3.internal.a0<yb0> f22544c;

    /* JADX INFO: compiled from: WideNavigationRailState.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/material3/internal/q;", "Landroidx/compose/material3/internal/z1;", "Landroidx/compose/material3/yb0;", "anchors", "latestTarget", "", "<anonymous>", "(Landroidx/compose/material3/internal/q;Landroidx/compose/material3/internal/z1;Landroidx/compose/material3/yb0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalWideNavigationRailState$animateTo$2", f = "WideNavigationRailState.kt", i = {}, l = {androidx.media3.extractor.ts.c0.A}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function4<androidx.compose.material3.internal.q, androidx.compose.material3.internal.z1<yb0>, yb0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f22546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f22547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f22548d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f22550f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f22551g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super a> continuation) {
            super(4, continuation);
            this.f22550f = f10;
            this.f22551g = nVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(androidx.compose.material3.internal.q qVar, Ref.FloatRef floatRef, float f10, float f11) {
            qVar.a(f10, f11);
            floatRef.f108333a = f10;
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f22545a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final androidx.compose.material3.internal.q qVar = (androidx.compose.material3.internal.q) this.f22546b;
                float fC = ((androidx.compose.material3.internal.z1) this.f22547c).c((yb0) this.f22548d);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fS = Float.isNaN(hm.this.s()) ? 0.0f : hm.this.s();
                    floatRef.f108333a = fS;
                    float f10 = this.f22550f;
                    androidx.compose.animation.core.n<Float> nVar = this.f22551g;
                    Function2 function2 = new Function2() { // from class: androidx.compose.material3.gm
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return hm.a.n(qVar, floatRef, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f22546b = null;
                    this.f22547c = null;
                    this.f22545a = 1;
                    if (androidx.compose.animation.core.h3.l(fS, fC, f10, nVar, function2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function4
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object H(androidx.compose.material3.internal.q qVar, androidx.compose.material3.internal.z1<yb0> z1Var, yb0 yb0Var, Continuation<? super Unit> continuation) {
            a aVar = hm.this.new a(this.f22550f, this.f22551g, continuation);
            aVar.f22546b = qVar;
            aVar.f22547c = z1Var;
            aVar.f22548d = yb0Var;
            return aVar.invokeSuspend(Unit.f107790a);
        }
    }

    public hm(@qd.l rb0 rb0Var, @qd.l final androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.animation.core.n<Float> nVar) {
        this.f22542a = rb0Var;
        this.f22543b = nVar;
        this.f22544c = new androidx.compose.material3.internal.a0<>(rb0Var.c(), new dm(), new Function0() { // from class: androidx.compose.material3.em
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(hm.m(eVar));
            }
        }, new Function0() { // from class: androidx.compose.material3.fm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return hm.i(this.f22016a);
            }
        }, null, 16, null);
    }

    public static float a(float f10) {
        return f10 * 0.5f;
    }

    public static androidx.compose.animation.core.n i(hm hmVar) {
        return hmVar.f22543b;
    }

    private static final float l(float f10) {
        return f10 * 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float m(androidx.compose.ui.unit.e eVar) {
        return eVar.va(400);
    }

    private static final androidx.compose.animation.core.n n(hm hmVar) {
        return hmVar.f22543b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object o(yb0 yb0Var, androidx.compose.animation.core.n<Float> nVar, float f10, Continuation<? super Unit> continuation) {
        Object objP = androidx.compose.material3.internal.a0.p(this.f22544c, yb0Var, null, new a(f10, nVar, null), continuation, 2, null);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object p(hm hmVar, yb0 yb0Var, androidx.compose.animation.core.n nVar, float f10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            nVar = hmVar.f22543b;
        }
        if ((i10 & 4) != 0) {
            f10 = hmVar.f22544c.B();
        }
        return hmVar.o(yb0Var, nVar, f10, continuation);
    }

    @Override // androidx.compose.material3.rb0
    public boolean b() {
        return this.f22544c.H();
    }

    @Override // androidx.compose.material3.rb0
    @qd.l
    public yb0 c() {
        return this.f22544c.F();
    }

    @Override // androidx.compose.material3.rb0
    @qd.l
    public yb0 d() {
        return this.f22544c.y();
    }

    @Override // androidx.compose.material3.rb0
    @qd.m
    public Object e(@qd.l Continuation<? super Unit> continuation) {
        Object objP = p(this, yb0.Expanded, null, 0.0f, continuation, 6, null);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }

    @Override // androidx.compose.material3.rb0
    @qd.m
    public Object f(@qd.l Continuation<? super Unit> continuation) {
        Object objP = p(this, xb0.c(c()), null, 0.0f, continuation, 6, null);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }

    @Override // androidx.compose.material3.rb0
    @qd.m
    public Object g(@qd.l Continuation<? super Unit> continuation) {
        Object objP = p(this, yb0.Collapsed, null, 0.0f, continuation, 6, null);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }

    @Override // androidx.compose.material3.rb0
    @qd.m
    public Object h(@qd.l yb0 yb0Var, @qd.l Continuation<? super Unit> continuation) {
        Object objK = androidx.compose.material3.internal.s.k(this.f22544c, yb0Var, continuation);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f107790a;
    }

    @qd.l
    public final androidx.compose.material3.internal.a0<yb0> q() {
        return this.f22544c;
    }

    @qd.l
    public final androidx.compose.animation.core.n<Float> r() {
        return this.f22543b;
    }

    public final float s() {
        return this.f22544c.C();
    }

    @qd.m
    public final Object t(float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objQ = this.f22544c.Q(f10, continuation);
        return objQ == CoroutineSingletons.COROUTINE_SUSPENDED ? objQ : Unit.f107790a;
    }
}
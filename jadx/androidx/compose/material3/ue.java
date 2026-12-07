package androidx.compose.material3;

import androidx.compose.material3.ue;
import androidx.compose.ui.layout.t2;
import androidx.constraintlayout.core.motion.utils.v;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SearchBar.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u0000 52\u00020\u0001:\u0001\u0016BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R+\u0010-\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00028V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010'\u001a\u0004\b*\u0010+\"\u0004\b\u001e\u0010,R\u001a\u00102\u001a\u00020.8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b\u0016\u00101R$\u00104\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u00028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010+\"\u0004\b&\u0010,¨\u00066"}, d2 = {"Landroidx/compose/material3/ue;", "Landroidx/compose/material3/tv;", "", "initialOffset", "initialOffsetLimit", "Lkotlin/Function0;", "", "canScroll", "reverseLayout", "Landroidx/compose/animation/core/n;", "snapAnimationSpec", "Landroidx/compose/animation/core/g0;", "flingAnimationSpec", "<init>", "(FFLkotlin/jvm/functions/Function0;ZLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;)V", "velocity", "Landroidx/compose/ui/unit/d0;", "v", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/g0;", "d", "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;", "a", "Lkotlin/jvm/functions/Function0;", "n", "()Lkotlin/jvm/functions/Function0;", "b", "Z", "p", "()Z", "c", "Landroidx/compose/animation/core/n;", "q", "()Landroidx/compose/animation/core/n;", "Landroidx/compose/animation/core/g0;", "o", "()Landroidx/compose/animation/core/g0;", "Landroidx/compose/runtime/b5;", "e", "Landroidx/compose/runtime/b5;", "_offset", "<set-?>", "f", "()F", "(F)V", "scrollOffsetLimit", "Landroidx/compose/ui/input/nestedscroll/a;", "g", "Landroidx/compose/ui/input/nestedscroll/a;", "()Landroidx/compose/ui/input/nestedscroll/a;", "nestedScrollConnection", "newOffset", "scrollOffset", "h", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/EnterAlwaysSearchBarScrollBehavior\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,2758:1\n81#2:2759\n114#2,2:2760\n59#3:2762\n90#4:2763\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/EnterAlwaysSearchBarScrollBehavior\n*L\n898#1:2759\n898#1:2760,2\n916#1:2762\n916#1:2763\n*E\n"})
final class ue implements tv {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f27920h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<Boolean> f27921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f27922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f27923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.g0<Float> f27924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.b5 f27925e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f27926f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.input.nestedscroll.a f27927g = new b();

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\r\u0012\u0002\b\u00030\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/material3/ue$a;", "", "<init>", "()V", "Lkotlin/Function0;", "", "canScroll", "Landroidx/compose/animation/core/n;", "", "snapAnimationSpec", "Landroidx/compose/animation/core/g0;", "flingAnimationSpec", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/ue;", "c", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;)Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List d(androidx.compose.runtime.saveable.h0 h0Var, ue ueVar) {
            return CollectionsKt.Q(Float.valueOf(ueVar.b()), Float.valueOf(ueVar.f()), Boolean.valueOf(ueVar.p()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ue e(Function0 function0, androidx.compose.animation.core.n nVar, androidx.compose.animation.core.g0 g0Var, List list) {
            Object obj = list.get(0);
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) obj).floatValue();
            Object obj2 = list.get(1);
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue2 = ((Float) obj2).floatValue();
            Object obj3 = list.get(2);
            Intrinsics.n(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            return new ue(fFloatValue, fFloatValue2, function0, ((Boolean) obj3).booleanValue(), nVar, g0Var);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<ue, ?> c(@qd.l final Function0<Boolean> function0, @qd.l final androidx.compose.animation.core.n<Float> nVar, @qd.l final androidx.compose.animation.core.g0<Float> g0Var) {
            return androidx.compose.runtime.saveable.b.b(new se(), new Function1() { // from class: androidx.compose.material3.te
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ue.a.e(function0, nVar, g0Var, (List) obj);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/compose/material3/ue$b", "Landroidx/compose/ui/input/nestedscroll/a;", "Lo0/g;", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/EnterAlwaysSearchBarScrollBehavior$nestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2758:1\n69#2:2759\n69#2:2762\n69#2:2765\n69#2:2768\n70#3:2760\n70#3:2763\n70#3:2766\n70#3:2769\n22#4:2761\n22#4:2764\n22#4:2767\n22#4:2770\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/EnterAlwaysSearchBarScrollBehavior$nestedScrollConnection$1\n*L\n924#1:2759\n942#1:2762\n945#1:2765\n948#1:2768\n924#1:2760\n942#1:2763\n945#1:2766\n948#1:2769\n924#1:2761\n942#1:2764\n945#1:2767\n948#1:2770\n*E\n"})
    public static final class b implements androidx.compose.ui.input.nestedscroll.a {
        b() {
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long L2(long j10, long j11, int i10) {
            if (!ue.this.n().invoke().booleanValue()) {
                o0.g.f114490b.getClass();
                return o0.g.f114491c;
            }
            if (ue.this.p()) {
                int i11 = (int) (j11 & 4294967295L);
                if (Float.intBitsToFloat(i11) > 0.0f) {
                    ue ueVar = ue.this;
                    ueVar.e(Float.intBitsToFloat(i11) + ueVar.b());
                    return o0.g.i(j11, 0.0f, 0.0f, 2, null);
                }
            }
            if (!ue.this.p()) {
                ue ueVar2 = ue.this;
                ueVar2.e(Float.intBitsToFloat((int) (j10 & 4294967295L)) + ueVar2.b());
            }
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public Object M0(long j10, long j11, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            if (ue.this.n().invoke().booleanValue()) {
                return ue.this.v(androidx.compose.ui.unit.d0.n(j11), continuation);
            }
            androidx.compose.ui.unit.d0.f37227b.getClass();
            return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.f37228c);
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long ja(long j10, int i10) {
            if (!ue.this.n().invoke().booleanValue()) {
                o0.g.f114490b.getClass();
                return o0.g.f114491c;
            }
            float fB = ue.this.b();
            ue ueVar = ue.this;
            ueVar.e(Float.intBitsToFloat((int) (4294967295L & j10)) + ueVar.b());
            if (!ue.this.p() && fB != ue.this.b()) {
                return o0.g.i(j10, 0.0f, 0.0f, 2, null);
            }
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.EnterAlwaysSearchBarScrollBehavior$searchBarScrollBehavior$2", f = "SearchBar.kt", i = {}, l = {v.b.f39387n}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ float f27930b;

        c(Continuation<? super c> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27929a;
            if (i10 == 0) {
                ResultKt.n(obj);
                float f10 = this.f27930b;
                ue ueVar = ue.this;
                this.f27929a = 1;
                if (ueVar.v(f10, this) == coroutineSingletons) {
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

        public final Object j(kotlinx.coroutines.r0 r0Var, float f10, Continuation<? super Unit> continuation) {
            c cVar = ue.this.new c(continuation);
            cVar.f27930b = f10;
            return cVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(kotlinx.coroutines.r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
            return j(r0Var, f10.floatValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: SearchBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.EnterAlwaysSearchBarScrollBehavior", f = "SearchBar.kt", i = {0, 0, 1}, l = {972, 986}, m = "settleSearchBar-OhffZ5M", n = {"remainingVelocity", "scrollFraction", "remainingVelocity"}, s = {"L$0", "F$0", "L$0"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f27932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f27933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f27934c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f27936e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f27934c = obj;
            this.f27936e |= Integer.MIN_VALUE;
            return ue.this.v(0.0f, this);
        }
    }

    public ue(float f10, float f11, @qd.l Function0<Boolean> function0, boolean z10, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l androidx.compose.animation.core.g0<Float> g0Var) {
        this.f27921a = function0;
        this.f27922b = z10;
        this.f27923c = nVar;
        this.f27924d = g0Var;
        this.f27925e = androidx.compose.runtime.a6.b(f10);
        this.f27926f = androidx.compose.runtime.a6.b(f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(ue ueVar, float f10) {
        ueVar.e(ueVar.f27925e.d() + f10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 s(ue ueVar, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        final int iL0 = MathKt.L0(ueVar.f27925e.d());
        int iT1 = t2VarZ0.t1() + iL0;
        if (iT1 < 0) {
            iT1 = 0;
        }
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), iT1, null, new Function1() { // from class: androidx.compose.material3.oe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ue.t(t2VarZ0, iL0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(androidx.compose.ui.layout.t2 t2Var, int i10, t2.a aVar) {
        t2.a.F0(aVar, t2Var, 0, i10, 0.0f, null, 12, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(ue ueVar, androidx.compose.ui.unit.v vVar) {
        ueVar.c(-((int) (vVar.q() & 4294967295L)));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(float f10, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
        d dVar;
        float fD;
        final Ref.FloatRef floatRef;
        float f11;
        Ref.FloatRef floatRef2;
        androidx.compose.animation.core.p pVarC;
        Float f12;
        androidx.compose.animation.core.n<Float> nVar;
        Function1 function1;
        Ref.FloatRef floatRef3;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f27936e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f27936e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        d dVar2 = dVar;
        Object obj = dVar2.f27934c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar2.f27936e;
        if (i11 == 0) {
            ResultKt.n(obj);
            fD = this.f27926f.d() == 0.0f ? 0.0f : this.f27925e.d() / this.f27926f.d();
            if (fD < 0.01f || fD == 1.0f) {
                androidx.compose.ui.unit.d0.f37227b.getClass();
                return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.f37228c);
            }
            floatRef = new Ref.FloatRef();
            floatRef.f108333a = f10;
            if (Math.abs(f10) <= 1.0f) {
                if (this.f27926f.d() < this.f27925e.d() && this.f27925e.d() < 0.0f) {
                    pVarC = androidx.compose.animation.core.q.c(this.f27925e.d(), 0.0f, 0L, 0L, false, 30, null);
                    f12 = new Float(fD >= 0.5f ? 0.0f : this.f27926f.d());
                    nVar = this.f27923c;
                    function1 = new Function1() { // from class: androidx.compose.material3.ne
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ue.x(this.f25165a, (androidx.compose.animation.core.m) obj2);
                        }
                    };
                    dVar2.f27933b = floatRef;
                    dVar2.f27936e = 2;
                    if (androidx.compose.animation.core.h3.D(pVarC, f12, nVar, false, function1, dVar2, 4, null) != coroutineSingletons) {
                        floatRef3 = floatRef;
                        floatRef = floatRef3;
                    }
                }
                return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.e0.a(0.0f, floatRef.f108333a));
            }
            final Ref.FloatRef floatRef4 = new Ref.FloatRef();
            androidx.compose.animation.core.p pVarC2 = androidx.compose.animation.core.q.c(0.0f, f10, 0L, 0L, false, 28, null);
            androidx.compose.animation.core.g0<Float> g0Var = this.f27924d;
            Function1 function12 = new Function1() { // from class: androidx.compose.material3.me
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ue.w(floatRef4, this, floatRef, (androidx.compose.animation.core.m) obj2);
                }
            };
            dVar2.f27933b = floatRef;
            dVar2.f27932a = fD;
            dVar2.f27936e = 1;
            if (androidx.compose.animation.core.h3.z(pVarC2, g0Var, false, function12, dVar2, 2, null) != coroutineSingletons) {
                f11 = fD;
                floatRef2 = floatRef;
            }
            return coroutineSingletons;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            floatRef3 = (Ref.FloatRef) dVar2.f27933b;
            ResultKt.n(obj);
            floatRef = floatRef3;
            return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.e0.a(0.0f, floatRef.f108333a));
        }
        f11 = dVar2.f27932a;
        floatRef2 = (Ref.FloatRef) dVar2.f27933b;
        ResultKt.n(obj);
        fD = f11;
        floatRef = floatRef2;
        if (this.f27926f.d() < this.f27925e.d()) {
            pVarC = androidx.compose.animation.core.q.c(this.f27925e.d(), 0.0f, 0L, 0L, false, 30, null);
            f12 = new Float(fD >= 0.5f ? 0.0f : this.f27926f.d());
            nVar = this.f27923c;
            function1 = new Function1() { // from class: androidx.compose.material3.ne
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ue.x(this.f25165a, (androidx.compose.animation.core.m) obj2);
                }
            };
            dVar2.f27933b = floatRef;
            dVar2.f27936e = 2;
            if (androidx.compose.animation.core.h3.D(pVarC, f12, nVar, false, function1, dVar2, 4, null) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.e0.a(0.0f, floatRef.f108333a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(Ref.FloatRef floatRef, ue ueVar, Ref.FloatRef floatRef2, androidx.compose.animation.core.m mVar) {
        float fFloatValue = ((Number) mVar.g()).floatValue() - floatRef.f108333a;
        float fD = ueVar.f27925e.d();
        ueVar.e(fD + fFloatValue);
        float fAbs = Math.abs(fD - ueVar.f27925e.d());
        floatRef.f108333a = ((Number) mVar.g()).floatValue();
        floatRef2.f108333a = ((Number) mVar.h()).floatValue();
        if (Math.abs(fFloatValue - fAbs) > 0.5f) {
            mVar.a();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(ue ueVar, androidx.compose.animation.core.m mVar) {
        ueVar.e(((Number) mVar.g()).floatValue());
        return Unit.f107790a;
    }

    @Override // androidx.compose.material3.tv
    @qd.l
    public androidx.compose.ui.input.nestedscroll.a a() {
        return this.f27927g;
    }

    @Override // androidx.compose.material3.tv
    public float b() {
        return this.f27925e.d();
    }

    @Override // androidx.compose.material3.tv
    public void c(float f10) {
        this.f27926f.A(f10);
    }

    @Override // androidx.compose.material3.tv
    @qd.l
    public androidx.compose.ui.g0 d(@qd.l androidx.compose.ui.g0 g0Var) {
        return androidx.compose.ui.layout.h2.a(androidx.compose.ui.layout.v0.a(androidx.compose.ui.draw.l.b(androidx.compose.foundation.gestures.u2.g(g0Var, androidx.compose.foundation.gestures.u2.b(new Function1() { // from class: androidx.compose.material3.pe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ue.r(this.f25917a, ((Float) obj).floatValue());
            }
        }), androidx.compose.foundation.gestures.u3.Vertical, this.f27921a.invoke().booleanValue(), null, false, null, new c(null), false, 184, null)), new Function3() { // from class: androidx.compose.material3.qe
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return ue.s(this.f26425a, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
            }
        }), new Function1() { // from class: androidx.compose.material3.re
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ue.u(this.f26757a, (androidx.compose.ui.unit.v) obj);
            }
        });
    }

    @Override // androidx.compose.material3.tv
    public void e(float f10) {
        this.f27925e.A(RangesKt.H(f10, this.f27926f.d(), 0.0f));
    }

    @Override // androidx.compose.material3.tv
    public float f() {
        return this.f27926f.d();
    }

    @qd.l
    public final Function0<Boolean> n() {
        return this.f27921a;
    }

    @qd.l
    public final androidx.compose.animation.core.g0<Float> o() {
        return this.f27924d;
    }

    public final boolean p() {
        return this.f27922b;
    }

    @qd.l
    public final androidx.compose.animation.core.n<Float> q() {
        return this.f27923c;
    }
}
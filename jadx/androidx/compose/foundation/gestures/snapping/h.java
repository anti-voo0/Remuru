package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.g0;
import androidx.compose.animation.core.i0;
import androidx.compose.animation.core.r;
import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.gestures.l5;
import androidx.compose.foundation.gestures.snapping.h;
import androidx.compose.foundation.gestures.t4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.h0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: SnapFlingBehavior.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nJ<\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013JD\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0017*\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u0018\u0010\u0019JS\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052!\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u000e0\rH\u0082@¢\u0006\u0004\b\u001f\u0010\u0019J\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b!\u0010\"J0\u0010$\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e0\rH\u0096@¢\u0006\u0004\b$\u0010\u0013J\u001a\u0010'\u001a\u00020 2\b\u0010&\u001a\u0004\u0018\u00010%H\u0096\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010.R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\"\u00108\u001a\u0002018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/h;", "Landroidx/compose/foundation/gestures/l5;", "Landroidx/compose/foundation/gestures/snapping/n;", "snapLayoutInfoProvider", "Landroidx/compose/animation/core/g0;", "", "decayAnimationSpec", "Landroidx/compose/animation/core/n;", "snapAnimationSpec", "<init>", "(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;)V", "Landroidx/compose/foundation/gestures/d4;", "initialVelocity", "Lkotlin/Function1;", "", "onRemainingScrollOffsetUpdate", "Landroidx/compose/foundation/gestures/snapping/a;", "Landroidx/compose/animation/core/r;", "k", "(Landroidx/compose/foundation/gestures/d4;FLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offset", "velocity", "updateRemainingScrollOffset", "Landroidx/compose/animation/core/p;", "p", "(Landroidx/compose/foundation/gestures/d4;FFLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initialTargetOffset", "Lkotlin/ParameterName;", "name", "delta", "onAnimationStep", "n", "", "m", "(FF)Z", "onRemainingDistanceUpdated", "b", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/compose/foundation/gestures/snapping/n;", "Landroidx/compose/animation/core/g0;", "c", "Landroidx/compose/animation/core/n;", "Landroidx/compose/ui/h0;", "d", "Landroidx/compose/ui/h0;", "l", "()Landroidx/compose/ui/h0;", "o", "(Landroidx/compose/ui/h0;)V", "motionScaleDuration", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSnapFlingBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior\n+ 2 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,476:1\n472#2,4:477\n472#2,4:481\n472#2,4:485\n472#2,4:489\n1#3:493\n*S KotlinDebug\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior\n*L\n102#1:477,4\n186#1:481,4\n189#1:485,4\n199#1:489,4\n*E\n"})
public final class h implements l5 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9066e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n f9067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final g0<Float> f9068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f9069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private h0 f9070d = t4.g();

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {0}, l = {w.f117640a2}, m = "fling", n = {"onRemainingScrollOffsetUpdate"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f9072b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9074d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9072b = obj;
            this.f9074d |= Integer.MIN_VALUE;
            return h.this.k(null, 0.0f, null, this);
        }
    }

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/compose/foundation/gestures/snapping/a;", "", "Landroidx/compose/animation/core/r;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/compose/foundation/gestures/snapping/a;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior$fling$result$1", f = "SnapFlingBehavior.kt", i = {0}, l = {134, 150}, m = "invokeSuspend", n = {"remainingScrollOffset"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nSnapFlingBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior$fling$result$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n*L\n1#1,476:1\n51#2,4:477\n51#2,4:481\n472#3,4:485\n*S KotlinDebug\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehavior$fling$result$1\n*L\n124#1:477,4\n142#1:481,4\n148#1:485,4\n*E\n"})
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super androidx.compose.foundation.gestures.snapping.a<Float, r>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f9075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9076b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f9078d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f9079e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d4 f9080f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(float f10, Function1<? super Float, Unit> function1, d4 d4Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9078d = f10;
            this.f9079e = function1;
            this.f9080f = d4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(Ref.FloatRef floatRef, Function1 function1, float f10) {
            float f11 = floatRef.f108333a - f10;
            floatRef.f108333a = f11;
            function1.invoke(Float.valueOf(f11));
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit z(Ref.FloatRef floatRef, Function1 function1, float f10) {
            float f11 = floatRef.f108333a - f10;
            floatRef.f108333a = f11;
            function1.invoke(Float.valueOf(f11));
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h.this.new b(this.f9078d, this.f9079e, this.f9080f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final Ref.FloatRef floatRef;
            Object objP;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f9076b;
            if (i10 == 0) {
                ResultKt.n(obj);
                float fB = h.this.f9067a.b(this.f9078d, i0.a(h.this.f9068b, 0.0f, this.f9078d));
                if (Float.isNaN(fB)) {
                    androidx.compose.foundation.internal.g.i("calculateApproachOffset returned NaN. Please use a valid value.");
                }
                floatRef = new Ref.FloatRef();
                float fSignum = Math.signum(this.f9078d) * Math.abs(fB);
                floatRef.f108333a = fSignum;
                this.f9079e.invoke(new Float(fSignum));
                h hVar = h.this;
                d4 d4Var = this.f9080f;
                float f10 = floatRef.f108333a;
                float f11 = this.f9078d;
                final Function1<Float, Unit> function1 = this.f9079e;
                Function1 function12 = new Function1() { // from class: androidx.compose.foundation.gestures.snapping.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return h.b.q(floatRef, function1, ((Float) obj2).floatValue());
                    }
                };
                this.f9075a = floatRef;
                this.f9076b = 1;
                objP = hVar.p(d4Var, f10, f11, function12, this);
                if (objP != coroutineSingletons) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            Ref.FloatRef floatRef2 = (Ref.FloatRef) this.f9075a;
            ResultKt.n(obj);
            floatRef = floatRef2;
            objP = obj;
            androidx.compose.animation.core.p pVar = (androidx.compose.animation.core.p) objP;
            float fA = h.this.f9067a.a(((Number) pVar.M()).floatValue());
            if (Float.isNaN(fA)) {
                androidx.compose.foundation.internal.g.i("calculateSnapOffset returned NaN. Please use a valid value.");
            }
            floatRef.f108333a = fA;
            d4 d4Var2 = this.f9080f;
            androidx.compose.animation.core.p pVarG = androidx.compose.animation.core.q.g(pVar, 0.0f, 0.0f, 0L, 0L, false, 30, null);
            androidx.compose.animation.core.n nVar = h.this.f9069c;
            final Function1<Float, Unit> function13 = this.f9079e;
            Function1 function14 = new Function1() { // from class: androidx.compose.foundation.gestures.snapping.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return h.b.z(floatRef, function13, ((Float) obj2).floatValue());
                }
            };
            this.f9075a = null;
            this.f9076b = 2;
            Object objI = m.i(d4Var2, fA, fA, pVarG, nVar, function14, this);
            return objI == coroutineSingletons ? coroutineSingletons : objI;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super androidx.compose.foundation.gestures.snapping.a<Float, r>> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {}, l = {100}, m = "performFling", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f9081a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9083c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9081a = obj;
            this.f9083c |= Integer.MIN_VALUE;
            return h.this.b(null, 0.0f, null, this);
        }
    }

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehavior", f = "SnapFlingBehavior.kt", i = {}, l = {w.f117681i3}, m = "tryApproach", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f9084a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9086c;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9084a = obj;
            this.f9086c |= Integer.MIN_VALUE;
            return h.this.p(null, 0.0f, 0.0f, null, this);
        }
    }

    public h(@qd.l n nVar, @qd.l g0<Float> g0Var, @qd.l androidx.compose.animation.core.n<Float> nVar2) {
        this.f9067a = nVar;
        this.f9068b = g0Var;
        this.f9069c = nVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(d4 d4Var, float f10, Function1<? super Float, Unit> function1, Continuation<? super androidx.compose.foundation.gestures.snapping.a<Float, r>> continuation) {
        a aVar;
        Function1<? super Float, Unit> function12;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f9074d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9074d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objH = aVar.f9072b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f9074d;
        if (i11 == 0) {
            ResultKt.n(objH);
            h0 h0Var = this.f9070d;
            b bVar = new b(f10, function1, d4Var, null);
            aVar.f9071a = function1;
            aVar.f9074d = 1;
            objH = kotlinx.coroutines.i.h(h0Var, bVar, aVar);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
            function12 = function1;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function12 = (Function1) aVar.f9071a;
            ResultKt.n(objH);
        }
        androidx.compose.foundation.gestures.snapping.a aVar2 = (androidx.compose.foundation.gestures.snapping.a) objH;
        function12.invoke(new Float(0.0f));
        return aVar2;
    }

    private final boolean m(float f10, float f11) {
        return Math.abs(i0.a(this.f9068b, 0.0f, f11)) >= Math.abs(f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object n(d4 d4Var, float f10, float f11, Function1<? super Float, Unit> function1, Continuation<? super androidx.compose.foundation.gestures.snapping.a<Float, r>> continuation) {
        return m.k(d4Var, f10, f11, m(f10, f11) ? new androidx.compose.foundation.gestures.snapping.c(this.f9068b) : new q(this.f9069c), function1, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(d4 d4Var, float f10, float f11, Function1<? super Float, Unit> function1, Continuation<? super androidx.compose.animation.core.p<Float, r>> continuation) {
        d dVar;
        h hVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f9086c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f9086c = i10 - Integer.MIN_VALUE;
                hVar = this;
            } else {
                hVar = this;
                dVar = hVar.new d(continuation);
            }
        }
        d dVar2 = dVar;
        Object objN = dVar2.f9084a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar2.f9086c;
        if (i11 == 0) {
            ResultKt.n(objN);
            if (Math.abs(f10) == 0.0f || Math.abs(f11) == 0.0f) {
                return androidx.compose.animation.core.q.c(f10, f11, 0L, 0L, false, 28, null);
            }
            dVar2.f9086c = 1;
            objN = hVar.n(d4Var, f10, f11, function1, dVar2);
            if (objN == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objN);
        }
        return ((androidx.compose.foundation.gestures.snapping.a) objN).c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.l5
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(@qd.l d4 d4Var, float f10, @qd.l Function1<? super Float, Unit> function1, @qd.l Continuation<? super Float> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f9083c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f9083c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objK = cVar.f9081a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f9083c;
        if (i11 == 0) {
            ResultKt.n(objK);
            cVar.f9083c = 1;
            objK = k(d4Var, f10, function1, cVar);
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objK);
        }
        androidx.compose.foundation.gestures.snapping.a aVar = (androidx.compose.foundation.gestures.snapping.a) objK;
        return new Float(((Number) aVar.a()).floatValue() != 0.0f ? ((Number) aVar.b().M()).floatValue() : 0.0f);
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (Intrinsics.g(hVar.f9069c, this.f9069c) && Intrinsics.g(hVar.f9068b, this.f9068b) && Intrinsics.g(hVar.f9067a, this.f9067a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f9067a.hashCode() + ((this.f9068b.hashCode() + (this.f9069c.hashCode() * 31)) * 31);
    }

    @qd.l
    public final h0 l() {
        return this.f9070d;
    }

    public final void o(@qd.l h0 h0Var) {
        this.f9070d = h0Var;
    }
}
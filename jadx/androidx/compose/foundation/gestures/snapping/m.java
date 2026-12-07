package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.g0;
import androidx.compose.animation.core.h3;
import androidx.compose.animation.core.r;
import androidx.compose.animation.v2;
import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.gestures.l5;
import androidx.compose.foundation.gestures.snapping.d;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.ui.platform.o1;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;

/* JADX INFO: compiled from: SnapFlingBehavior.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a1\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001ag\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f2!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@¢\u0006\u0004\b\u0019\u0010\u001a\u001a*\u0010\u001e\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u001c*\b\u0012\u0004\u0012\u00028\u00000\u001b*\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0082\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a*\u0010 \u001a\u00028\u0000\"\u000e\b\u0000\u0010\u001c*\b\u0012\u0004\u0012\u00028\u00000\u001b*\b\u0012\u0004\u0012\u00028\u00000\u001dH\u0082\u0002¢\u0006\u0004\b \u0010\u001f\u001am\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\f2\u0006\u0010!\u001a\u00020\u00032\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\"2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@¢\u0006\u0004\b$\u0010%\u001au\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u0018*\u00020\f2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00032\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\"2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052!\u0010\u0017\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00160\u0012H\u0082@¢\u0006\u0004\b(\u0010)\u001a\u001b\u0010+\u001a\u00020\u0003*\u00020\u00032\u0006\u0010*\u001a\u00020\u0003H\u0002¢\u0006\u0004\b+\u0010,\u001a'\u00101\u001a\u00020\u00032\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0003H\u0000¢\u0006\u0004\b1\u00102\u001a\u001e\u00106\u001a\u00020\u00162\f\u00105\u001a\b\u0012\u0004\u0012\u00020403H\u0082\b¢\u0006\u0004\b6\u00107\"\u001a\u0010=\u001a\u0002088\u0000X\u0080\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0014\u0010?\u001a\u00020\u00038\u0000X\u0080T¢\u0006\u0006\n\u0004\b>\u0010:\"\u0014\u0010A\u001a\u00020\u00038\u0000X\u0080T¢\u0006\u0006\n\u0004\b@\u0010:\"\u0014\u0010E\u001a\u00020B8\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/n;", "snapLayoutInfoProvider", "Landroidx/compose/animation/core/g0;", "", "decayAnimationSpec", "Landroidx/compose/animation/core/n;", "snapAnimationSpec", "Landroidx/compose/foundation/gestures/l5;", "t", "(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;)Landroidx/compose/foundation/gestures/l5;", "s", "(Landroidx/compose/foundation/gestures/snapping/n;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/l5;", "Landroidx/compose/foundation/gestures/d4;", "initialTargetOffset", "initialVelocity", "Landroidx/compose/foundation/gestures/snapping/b;", "Landroidx/compose/animation/core/r;", "animation", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "delta", "", "onAnimationStep", "Landroidx/compose/foundation/gestures/snapping/a;", "k", "(Landroidx/compose/foundation/gestures/d4;FFLandroidx/compose/foundation/gestures/snapping/b;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "T", "Lkotlin/ranges/ClosedFloatingPointRange;", "o", "(Lkotlin/ranges/ClosedFloatingPointRange;)Ljava/lang/Comparable;", "p", "targetOffset", "Landroidx/compose/animation/core/p;", "animationState", "f", "(Landroidx/compose/foundation/gestures/d4;FLandroidx/compose/animation/core/p;Landroidx/compose/animation/core/g0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelOffset", "animationSpec", "i", "(Landroidx/compose/foundation/gestures/d4;FFLandroidx/compose/animation/core/p;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "target", "n", "(FF)F", "Landroidx/compose/foundation/gestures/snapping/d;", "snappingOffset", "lowerBound", "upperBound", "l", "(IFF)F", "Lkotlin/Function0;", "", "generateMsg", "q", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/unit/i;", "a", "F", "r", "()F", "MinFlingVelocityDp", "b", "NoDistance", "c", "NoVelocity", "", "d", "Z", "DEBUG", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapFlingBehavior.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,476:1\n472#1,4:484\n472#1,4:488\n472#1,4:492\n75#2:477\n1047#3,6:478\n118#4:496\n*S KotlinDebug\n*F\n+ 1 SnapFlingBehavior.kt\nandroidx/compose/foundation/gestures/snapping/SnapFlingBehaviorKt\n*L\n325#1:484,4\n370#1:488,4\n446#1:492,4\n232#1:477\n234#1:478,6\n432#1:496\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9099a = 400;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f9100b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f9101c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f9102d = false;

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", i = {0, 0, 0}, l = {308}, m = "animateDecay", n = {"animationState", "previousValue", "targetOffset"}, s = {"L$0", "L$1", "F$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f9103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f9104b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9105c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f9106d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f9107e;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9106d = obj;
            this.f9107e |= Integer.MIN_VALUE;
            return m.f(null, 0.0f, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: SnapFlingBehavior.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", f = "SnapFlingBehavior.kt", i = {0, 0, 0, 0}, l = {349}, m = "animateWithTarget", n = {"animationState", "consumedUpToNow", "targetOffset", "initialVelocity"}, s = {"L$0", "L$1", "F$0", "F$1"}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f9108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f9109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f9110c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f9111d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        /* synthetic */ Object f9112e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f9113f;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9112e = obj;
            this.f9113f |= Integer.MIN_VALUE;
            return m.i(null, 0.0f, 0.0f, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(final d4 d4Var, final float f10, androidx.compose.animation.core.p<Float, r> pVar, g0<Float> g0Var, final Function1<? super Float, Unit> function1, Continuation<? super androidx.compose.foundation.gestures.snapping.a<Float, r>> continuation) {
        a aVar;
        Ref.FloatRef floatRef;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f9107e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9107e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f9106d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f9107e;
        if (i11 == 0) {
            ResultKt.n(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            boolean z10 = ((Number) pVar.M()).floatValue() == 0.0f;
            Function1 function12 = new Function1() { // from class: androidx.compose.foundation.gestures.snapping.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return m.h(f10, floatRef2, d4Var, function1, (androidx.compose.animation.core.m) obj2);
                }
            };
            aVar.f9104b = pVar;
            aVar.f9105c = floatRef2;
            aVar.f9103a = f10;
            aVar.f9107e = 1;
            if (h3.y(pVar, g0Var, !z10, function12, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            floatRef = floatRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = aVar.f9103a;
            floatRef = (Ref.FloatRef) aVar.f9105c;
            pVar = (androidx.compose.animation.core.p) aVar.f9104b;
            ResultKt.n(obj);
        }
        return new androidx.compose.foundation.gestures.snapping.a(new Float(f10 - floatRef.f108333a), pVar);
    }

    private static final void g(androidx.compose.animation.core.m<Float, r> mVar, d4 d4Var, Function1<? super Float, Unit> function1, float f10) {
        float f11;
        try {
            f11 = d4Var.f(f10);
        } catch (CancellationException unused) {
            mVar.a();
            f11 = 0.0f;
        }
        function1.invoke(Float.valueOf(f11));
        if (Math.abs(f10 - f11) > 0.5f) {
            mVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(float f10, Ref.FloatRef floatRef, d4 d4Var, Function1 function1, androidx.compose.animation.core.m mVar) {
        if (Math.abs(((Number) mVar.g()).floatValue()) >= Math.abs(f10)) {
            float fN = n(((Number) mVar.g()).floatValue(), f10);
            g(mVar, d4Var, function1, fN - floatRef.f108333a);
            mVar.a();
            floatRef.f108333a = fN;
        } else {
            g(mVar, d4Var, function1, ((Number) mVar.g()).floatValue() - floatRef.f108333a);
            floatRef.f108333a = ((Number) mVar.g()).floatValue();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object i(final d4 d4Var, float f10, final float f11, androidx.compose.animation.core.p<Float, r> pVar, androidx.compose.animation.core.n<Float> nVar, final Function1<? super Float, Unit> function1, Continuation<? super androidx.compose.foundation.gestures.snapping.a<Float, r>> continuation) {
        b bVar;
        Ref.FloatRef floatRef;
        float f12;
        androidx.compose.animation.core.p<Float, r> pVar2;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f9113f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f9113f = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        b bVar2 = bVar;
        Object obj = bVar2.f9112e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar2.f9113f;
        if (i11 == 0) {
            ResultKt.n(obj);
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            float fFloatValue = ((Number) pVar.M()).floatValue();
            Float f13 = new Float(f10);
            boolean z10 = ((Number) pVar.M()).floatValue() == 0.0f;
            Function1 function12 = new Function1() { // from class: androidx.compose.foundation.gestures.snapping.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return m.j(f11, floatRef2, d4Var, function1, (androidx.compose.animation.core.m) obj2);
                }
            };
            bVar2.f9110c = pVar;
            bVar2.f9111d = floatRef2;
            bVar2.f9108a = f10;
            bVar2.f9109b = fFloatValue;
            bVar2.f9113f = 1;
            if (h3.C(pVar, f13, nVar, !z10, function12, bVar2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            floatRef = floatRef2;
            f12 = fFloatValue;
            pVar2 = pVar;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f12 = bVar2.f9109b;
            f10 = bVar2.f9108a;
            floatRef = (Ref.FloatRef) bVar2.f9111d;
            androidx.compose.animation.core.p<Float, r> pVar3 = (androidx.compose.animation.core.p) bVar2.f9110c;
            ResultKt.n(obj);
            pVar2 = pVar3;
        }
        return new androidx.compose.foundation.gestures.snapping.a(new Float(f10 - floatRef.f108333a), androidx.compose.animation.core.q.g(pVar2, 0.0f, n(((Number) pVar2.M()).floatValue(), f12), 0L, 0L, false, 29, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(float f10, Ref.FloatRef floatRef, d4 d4Var, Function1 function1, androidx.compose.animation.core.m mVar) {
        float f11;
        float fN = n(((Number) mVar.g()).floatValue(), f10);
        float f12 = fN - floatRef.f108333a;
        try {
            f11 = d4Var.f(f12);
        } catch (CancellationException unused) {
            mVar.a();
            f11 = 0.0f;
        }
        function1.invoke(Float.valueOf(f11));
        if (Math.abs(f12 - f11) > 0.5f || fN != ((Number) mVar.g()).floatValue()) {
            mVar.a();
        }
        floatRef.f108333a += f11;
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object k(d4 d4Var, float f10, float f11, androidx.compose.foundation.gestures.snapping.b<Float, r> bVar, Function1<? super Float, Unit> function1, Continuation<? super androidx.compose.foundation.gestures.snapping.a<Float, r>> continuation) {
        return bVar.a(d4Var, new Float(f10), new Float(f11), function1, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final float l(int i10, float f10, float f11) {
        d.a aVar = d.f9054b;
        aVar.getClass();
        if (i10 != d.f9055c) {
            aVar.getClass();
            if (i10 != d.f9056d) {
                aVar.getClass();
                if (i10 != d.f9057e) {
                    f10 = 0.0f;
                }
            }
        } else if (Math.abs(f11) <= Math.abs(f10)) {
            f10 = f11;
        }
        if (m(f10)) {
            return f10;
        }
        return 0.0f;
    }

    private static final boolean m(float f10) {
        return (f10 == Float.POSITIVE_INFINITY || f10 == Float.NEGATIVE_INFINITY) ? false : true;
    }

    private static final float n(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        return (f11 <= 0.0f ? f10 >= f11 : f10 <= f11) ? f10 : f11;
    }

    private static final <T extends Comparable<? super T>> T o(ClosedFloatingPointRange<T> closedFloatingPointRange) {
        return closedFloatingPointRange.B();
    }

    private static final <T extends Comparable<? super T>> T p(ClosedFloatingPointRange<T> closedFloatingPointRange) {
        return closedFloatingPointRange.e();
    }

    private static final void q(Function0<String> function0) {
    }

    public static final float r() {
        return f9099a;
    }

    @k0(endOffset = 10670, key = -1921733134, startOffset = 10109)
    @qd.l
    @androidx.compose.runtime.q
    public static final l5 s(@qd.l n nVar, @qd.m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1921733134, i10, -1, "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (SnapFlingBehavior.kt:230)");
        }
        Object obj = (androidx.compose.ui.unit.e) h0Var.f0(o1.m());
        g0 g0VarB = v2.b(h0Var, 0);
        boolean zM = h0Var.M(g0VarB) | ((((i10 & 14) ^ 6) > 4 && h0Var.M(nVar)) || (i10 & 6) == 4) | h0Var.M(obj);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == h0.f30440a.a()) {
            objR0 = new h(nVar, g0VarB, androidx.compose.animation.core.o.r(0.0f, 400.0f, null, 5, null));
            h0Var.h0(objR0);
        }
        l5 l5Var = (l5) objR0;
        if (j0.G()) {
            j0.P();
        }
        return l5Var;
    }

    @qd.l
    public static final l5 t(@qd.l n nVar, @qd.l g0<Float> g0Var, @qd.l androidx.compose.animation.core.n<Float> nVar2) {
        return new h(nVar, g0Var, nVar2);
    }
}
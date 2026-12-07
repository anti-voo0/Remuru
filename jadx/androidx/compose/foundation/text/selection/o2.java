package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.o2;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SelectionMagnifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aJ\u0010\t\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00000\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"&\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001d\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\" \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006%²\u0006\f\u0010\u0007\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "Lkotlin/Function0;", "Lo0/g;", "magnifierCenter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animatedCenter", "platformMagnifier", "h", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;", "targetCalculation", "Landroidx/compose/runtime/d9;", "o", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "Landroidx/compose/animation/core/s;", "a", "Landroidx/compose/animation/core/s;", "UnspecifiedAnimationVector2D", "Landroidx/compose/animation/core/b4;", "b", "Landroidx/compose/animation/core/b4;", "n", "()Landroidx/compose/animation/core/b4;", "UnspecifiedSafeOffsetVectorConverter", "c", "J", "m", "()J", "OffsetDisplacementThreshold", "Landroidx/compose/animation/core/s2;", "d", "Landroidx/compose/animation/core/s2;", "l", "()Landroidx/compose/animation/core/s2;", "MagnifierSpringSpec", "targetValue", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,104:1\n1047#2,6:105\n1047#2,6:111\n1047#2,6:117\n1047#2,6:134\n273#3:123\n30#3:129\n30#3:141\n65#4:124\n69#4:127\n60#5:125\n70#5:128\n53#5,3:130\n53#5,3:142\n23#6:126\n85#7:133\n85#7:140\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n*L\n75#1:105,6\n76#1:111,6\n80#1:117,6\n66#1:134,6\n43#1:123\n49#1:129\n53#1:141\n44#1:124\n44#1:127\n44#1:125\n44#1:128\n49#1:130,3\n53#1:142,3\n44#1:126\n65#1:133\n75#1:140\n*E\n"})
public final class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s f15558a = new androidx.compose.animation.core.s(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.b4<o0.g, androidx.compose.animation.core.s> f15559b = androidx.compose.animation.core.v4.K(new k2(), new l2());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f15560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.s2<o0.g> f15561d;

    /* JADX INFO: compiled from: SelectionMagnifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1", f = "SelectionMagnifier.kt", i = {}, l = {org.objectweb.asm.w.f117744v1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f15563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d9<o0.g> f15564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<o0.g, androidx.compose.animation.core.s> f15565d;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.o2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SelectionMagnifier.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,104:1\n273#2:105\n273#2:106\n69#3:107\n70#4:108\n23#5:109\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2\n*L\n88#1:105\n89#1:106\n90#1:107\n90#1:108\n90#1:109\n*E\n"})
        static final class C0129a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.compose.animation.core.c<o0.g, androidx.compose.animation.core.s> f15566a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f15567b;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.o2$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SelectionMagnifier.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1", f = "SelectionMagnifier.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0130a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f15568a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ androidx.compose.animation.core.c<o0.g, androidx.compose.animation.core.s> f15569b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ long f15570c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0130a(androidx.compose.animation.core.c<o0.g, androidx.compose.animation.core.s> cVar, long j10, Continuation<? super C0130a> continuation) {
                    super(2, continuation);
                    this.f15569b = cVar;
                    this.f15570c = j10;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0130a(this.f15569b, this.f15570c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f15568a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.animation.core.c<o0.g, androidx.compose.animation.core.s> cVar = this.f15569b;
                        o0.g gVarD = o0.g.d(this.f15570c);
                        androidx.compose.animation.core.s2<o0.g> s2VarL = o2.l();
                        this.f15568a = 1;
                        if (androidx.compose.animation.core.c.i(cVar, gVarD, s2VarL, null, null, this, 12, null) == coroutineSingletons) {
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
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0130a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            C0129a(androidx.compose.animation.core.c<o0.g, androidx.compose.animation.core.s> cVar, kotlinx.coroutines.r0 r0Var) {
                this.f15566a = cVar;
                this.f15567b = r0Var;
            }

            public final Object a(long j10, Continuation<? super Unit> continuation) {
                if ((((o0.g) this.f15566a.v()).B() & 9223372034707292159L) == o0.d.f114479d || (j10 & 9223372034707292159L) == o0.d.f114479d || Float.intBitsToFloat((int) (((o0.g) this.f15566a.v()).B() & 4294967295L)) == Float.intBitsToFloat((int) (j10 & 4294967295L))) {
                    Object objC = this.f15566a.C(o0.g.d(j10), continuation);
                    return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
                }
                kotlinx.coroutines.k.f(this.f15567b, null, null, new C0130a(this.f15566a, j10, null), 3, null);
                return Unit.f107790a;
            }

            @Override // kotlinx.coroutines.flow.j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((o0.g) obj).B(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d9<o0.g> d9Var, androidx.compose.animation.core.c<o0.g, androidx.compose.animation.core.s> cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15564c = d9Var;
            this.f15565d = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final o0.g n(d9 d9Var) {
            return o0.g.d(o2.p(d9Var));
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f15564c, this.f15565d, continuation);
            aVar.f15563b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f15562a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f15563b;
                final d9<o0.g> d9Var = this.f15564c;
                kotlinx.coroutines.flow.i iVarZ = t8.z(new Function0() { // from class: androidx.compose.foundation.text.selection.n2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return o2.a.n(d9Var);
                    }
                });
                C0129a c0129a = new C0129a(this.f15565d, r0Var);
                this.f15562a = 1;
                if (((kotlinx.coroutines.flow.a) iVarZ).collect(c0129a, this) == coroutineSingletons) {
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
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    static {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        f15560c = jFloatToRawIntBits;
        f15561d = new androidx.compose.animation.core.s2<>(0.0f, 0.0f, o0.g.d(jFloatToRawIntBits), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.core.s e(o0.g gVar) {
        return (gVar.B() & 9223372034707292159L) != o0.d.f114479d ? new androidx.compose.animation.core.s(Float.intBitsToFloat((int) (gVar.B() >> 32)), Float.intBitsToFloat((int) (gVar.B() & 4294967295L))) : f15558a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g f(androidx.compose.animation.core.s sVar) {
        float f10 = sVar.f();
        float fG = sVar.g();
        return o0.g.d((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L));
    }

    @qd.l
    public static final androidx.compose.ui.g0 h(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final Function0<o0.g> function0, @qd.l final Function1<? super Function0<o0.g>, ? extends androidx.compose.ui.g0> function1) {
        return androidx.compose.ui.n.k(g0Var, null, new Function3() { // from class: androidx.compose.foundation.text.selection.m2
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return o2.i(function0, function1, (androidx.compose.ui.g0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 2667, key = 759876635, startOffset = 2510)
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.g0 i(Function0 function0, Function1 function1, androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        h0Var.N(759876635);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(759876635, i10, -1, "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:64)");
        }
        final d9<o0.g> d9VarO = o(function0, h0Var, 0);
        boolean zM = h0Var.M(d9VarO);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.foundation.text.selection.j2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return o2.k(d9VarO);
                }
            };
            h0Var.h0(objR0);
        }
        androidx.compose.ui.g0 g0Var2 = (androidx.compose.ui.g0) function1.invoke((Function0) objR0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        return g0Var2;
    }

    private static final long j(d9<o0.g> d9Var) {
        return d9Var.getValue().B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g k(d9 d9Var) {
        return o0.g.d(j(d9Var));
    }

    @qd.l
    public static final androidx.compose.animation.core.s2<o0.g> l() {
        return f15561d;
    }

    public static final long m() {
        return f15560c;
    }

    @qd.l
    public static final androidx.compose.animation.core.b4<o0.g, androidx.compose.animation.core.s> n() {
        return f15559b;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4467, key = -1589795249, startOffset = 2891)
    @androidx.compose.runtime.q
    private static final d9<o0.g> o(Function0<o0.g> function0, androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1589795249, i10, -1, "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:73)");
        }
        Object objR0 = h0Var.r0();
        h0.a aVar = androidx.compose.runtime.h0.f30440a;
        if (objR0 == aVar.a()) {
            objR0 = t8.e(function0);
            h0Var.h0(objR0);
        }
        d9 d9Var = (d9) objR0;
        Object objR02 = h0Var.r0();
        if (objR02 == aVar.a()) {
            Object cVar = new androidx.compose.animation.core.c(o0.g.d(p(d9Var)), f15559b, o0.g.d(f15560c), null, 8, null);
            h0Var.h0(cVar);
            objR02 = cVar;
        }
        androidx.compose.animation.core.c cVar2 = (androidx.compose.animation.core.c) objR02;
        Unit unit = Unit.f107790a;
        boolean zT0 = h0Var.t0(cVar2);
        Object objR03 = h0Var.r0();
        if (zT0 || objR03 == aVar.a()) {
            objR03 = new a(d9Var, cVar2, null);
            h0Var.h0(objR03);
        }
        androidx.compose.runtime.y1.i(unit, (Function2) objR03, h0Var, 6);
        d9<o0.g> d9VarJ = cVar2.j();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long p(d9<o0.g> d9Var) {
        return d9Var.getValue().B();
    }
}
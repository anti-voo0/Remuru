package androidx.compose.material;

import androidx.compose.foundation.interaction.a;
import androidx.compose.foundation.interaction.l;
import androidx.compose.material.rm;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0010\u001aW\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aA\u0010\u0013\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\t\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u001a\u001a\u00020\u0003*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\"\u001a\u0010!\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u001a\u0010#\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b\u001e\u0010 \"\u001a\u0010&\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0014\u0010(\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001e\"\u0014\u0010*\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u001e\"\u0014\u0010,\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u001e\"\u0014\u0010.\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001e\"\u0014\u00100\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u001e\"\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0010018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00102\"\u0014\u00105\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010\u001e\"\u0014\u00107\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010\u001e\"\u0014\u00109\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u0010\u001e\"\u0014\u0010;\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010\u001e¨\u0006A²\u0006\u000e\u0010<\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u001a\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010?\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010@\u001a\u00020\u00168\nX\u008a\u0084\u0002"}, d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/g0;", "modifier", "enabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/material/gm;", "colors", "i", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/material/gm;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/h0;", "Lkotlin/Function0;", "", "thumbValue", "Landroidx/compose/foundation/interaction/h;", "s", "(Landroidx/compose/foundation/layout/h0;ZZLandroidx/compose/material/gm;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/graphics/drawscope/f;", "Landroidx/compose/ui/graphics/h2;", "trackColor", "trackWidth", "strokeWidth", "D", "(Landroidx/compose/ui/graphics/drawscope/f;JFF)V", "Landroidx/compose/ui/unit/i;", "a", "F", "G", "()F", "TrackWidth", "b", "TrackStrokeWidth", "c", "E", "ThumbDiameter", "d", "ThumbRippleRadius", "e", "DefaultSwitchPadding", "f", "SwitchWidth", "g", "SwitchHeight", "h", "ThumbPathLength", "Landroidx/compose/animation/core/a4;", "Landroidx/compose/animation/core/a4;", "AnimationSpec", "j", "ThumbDefaultElevation", "k", "ThumbPressedElevation", "l", "SwitchPositionalThreshold", "m", "SwitchVelocityThreshold", "forceAnimationCheck", "currentOnCheckedChange", "currentChecked", "thumbColor", "resolvedThumbColor", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material/SwitchKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 16 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,422:1\n1047#2,6:423\n1047#2,6:431\n1047#2,6:438\n1047#2,6:444\n1047#2,6:450\n1047#2,6:494\n1047#2,6:504\n1047#2,6:510\n1047#2,6:516\n1047#2,6:525\n75#3:429\n75#3:437\n75#3:456\n75#3:522\n75#3:523\n1#4:430\n70#5:457\n67#5,9:458\n77#5:503\n79#6,6:467\n86#6,3:482\n89#6,2:491\n93#6:502\n347#7,9:473\n356#7:493\n357#7,2:500\n4206#8,6:485\n49#9:524\n52#9:560\n69#10:531\n69#10:538\n70#11:532\n53#11,3:535\n70#11:539\n53#11,3:542\n80#11:551\n22#12:533\n22#12:540\n30#13:534\n30#13:541\n85#14:545\n117#14,2:546\n85#14:548\n85#14:549\n85#14:552\n85#14:553\n85#14:554\n32#15:550\n113#16:555\n113#16:556\n113#16:557\n113#16:558\n113#16:559\n113#16:561\n113#16:562\n113#16:563\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material/SwitchKt\n*L\n102#1:423,6\n109#1:431,6\n112#1:438,6\n127#1:444,6\n136#1:450,6\n182#1:494,6\n221#1:504,6\n223#1:510,6\n244#1:516,6\n260#1:525,6\n104#1:429\n110#1:437\n141#1:456\n248#1:522\n249#1:523\n156#1:457\n156#1:458,9\n156#1:503\n156#1:467,6\n156#1:482,3\n156#1:491,2\n156#1:502\n156#1:473,9\n156#1:493\n156#1:500,2\n156#1:485,6\n249#1:524\n291#1:560\n275#1:531\n276#1:538\n275#1:532\n275#1:535,3\n276#1:539\n276#1:542,3\n260#1:551\n275#1:533\n276#1:540\n275#1:534\n276#1:541\n109#1:545\n109#1:546,2\n125#1:548\n126#1:549\n243#1:552\n247#1:553\n251#1:554\n260#1:550\n282#1:555\n283#1:556\n284#1:557\n286#1:558\n288#1:559\n295#1:561\n296#1:562\n421#1:563\n*E\n"})
public final class rm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19212a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f19214c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f19217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f19218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f19219h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f19223l = 0.7f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19213b = 14;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f19215d = 24;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f19216e = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.a4<Float> f19220i = new androidx.compose.animation.core.a4<>(100, 0, null, 6, null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f19221j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f19222k = 6;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f19224m = 125;

    /* JADX INFO: compiled from: Switch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SwitchKt$Switch$1$1", f = "Switch.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z<Boolean> f19226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Boolean> f19227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Function1<Boolean, Unit>> f19228d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<Boolean> f19229e;

        /* JADX INFO: renamed from: androidx.compose.material.rm$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Switch.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "newValue", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.SwitchKt$Switch$1$1$2", f = "Switch.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0147a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f19230a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ boolean f19231b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<Boolean> f19232c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<Function1<Boolean, Unit>> f19233d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.e5<Boolean> f19234e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0147a(androidx.compose.runtime.d9<Boolean> d9Var, androidx.compose.runtime.d9<? extends Function1<? super Boolean, Unit>> d9Var2, androidx.compose.runtime.e5<Boolean> e5Var, Continuation<? super C0147a> continuation) {
                super(2, continuation);
                this.f19232c = d9Var;
                this.f19233d = d9Var2;
                this.f19234e = e5Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0147a c0147a = new C0147a(this.f19232c, this.f19233d, this.f19234e, continuation);
                c0147a.f19231b = ((Boolean) obj).booleanValue();
                return c0147a;
            }

            @Override // kotlin.jvm.functions.Function2
            public Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((C0147a) create(bool2, continuation)).invokeSuspend(Unit.f107790a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f19230a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                boolean z10 = this.f19231b;
                if (rm.r(this.f19232c) != z10) {
                    Function1<Boolean, Unit> value = this.f19233d.getValue();
                    if (value != null) {
                        value.invoke(Boolean.valueOf(z10));
                    }
                    rm.m(this.f19234e, !rm.l(r2));
                }
                return Unit.f107790a;
            }

            public final Object j(boolean z10, Continuation<? super Unit> continuation) {
                return ((C0147a) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(z<Boolean> zVar, androidx.compose.runtime.d9<Boolean> d9Var, androidx.compose.runtime.d9<? extends Function1<? super Boolean, Unit>> d9Var2, androidx.compose.runtime.e5<Boolean> e5Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f19226b = zVar;
            this.f19227c = d9Var;
            this.f19228d = d9Var2;
            this.f19229e = e5Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean n(z zVar) {
            return ((Boolean) zVar.y()).booleanValue();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f19226b, this.f19227c, this.f19228d, this.f19229e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f19225a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final z<Boolean> zVar = this.f19226b;
                kotlinx.coroutines.flow.i iVarZ = androidx.compose.runtime.t8.z(new Function0() { // from class: androidx.compose.material.qm
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(rm.a.n(zVar));
                    }
                });
                C0147a c0147a = new C0147a(this.f19227c, this.f19228d, this.f19229e, null);
                this.f19225a = 1;
                if (kotlinx.coroutines.flow.k.A(iVarZ, c0147a, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Switch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SwitchKt$Switch$2$1", f = "Switch.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f19236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z<Boolean> f19237c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z10, z<Boolean> zVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f19236b = z10;
            this.f19237c = zVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f19236b, this.f19237c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f19235a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (this.f19236b != this.f19237c.y().booleanValue()) {
                    z<Boolean> zVar = this.f19237c;
                    Boolean boolValueOf = Boolean.valueOf(this.f19236b);
                    this.f19235a = 1;
                    if (r.g(zVar, boolValueOf, 0.0f, this, 2, null) == coroutineSingletons) {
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

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Switch.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.SwitchKt$SwitchImpl$1$1", f = "Switch.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f19238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.h f19239b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f19240c;

        /* JADX INFO: compiled from: Switch.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<androidx.compose.foundation.interaction.g> f19241a;

            a(SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList) {
                this.f19241a = snapshotStateList;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.g gVar, Continuation<? super Unit> continuation) {
                if (gVar instanceof l.b) {
                    this.f19241a.add(gVar);
                } else if (gVar instanceof l.c) {
                    this.f19241a.remove(((l.c) gVar).a());
                } else if (gVar instanceof l.a) {
                    this.f19241a.remove(((l.a) gVar).a());
                } else if (gVar instanceof a.b) {
                    this.f19241a.add(gVar);
                } else if (gVar instanceof a.c) {
                    this.f19241a.remove(((a.c) gVar).a());
                } else if (gVar instanceof a.C0069a) {
                    this.f19241a.remove(((a.C0069a) gVar).a());
                }
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.foundation.interaction.h hVar, SnapshotStateList<androidx.compose.foundation.interaction.g> snapshotStateList, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f19239b = hVar;
            this.f19240c = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f19239b, this.f19240c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f19238a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarC = this.f19239b.c();
                a aVar = new a(this.f19240c);
                this.f19238a = 1;
                if (iVarC.collect(aVar, this) == coroutineSingletons) {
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
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    static {
        float f10 = 34;
        f19212a = f10;
        float f11 = 20;
        f19214c = f11;
        f19217f = f10;
        f19218g = f11;
        f19219h = f10 - f11;
    }

    public static final Function1 B(androidx.compose.runtime.d9 d9Var) {
        return (Function1) d9Var.getValue();
    }

    private static final void D(androidx.compose.ui.graphics.drawscope.f fVar, long j10, float f10, float f11) {
        float f12 = f11 / 2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.d0() & 4294967295L)))) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f10 - f12)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.d0() & 4294967295L)))) & 4294967295L);
        androidx.compose.ui.graphics.n5.f32807b.getClass();
        androidx.compose.ui.graphics.drawscope.f.Y2(fVar, j10, jFloatToRawIntBits, jFloatToRawIntBits2, f11, androidx.compose.ui.graphics.n5.f32809d, null, 0.0f, null, 0, g4.b.f96925h, null);
    }

    public static final float E() {
        return f19214c;
    }

    public static final float F() {
        return f19213b;
    }

    public static final float G() {
        return f19212a;
    }

    public static float b(float f10) {
        return f10;
    }

    public static float e(z zVar) {
        return zVar.K();
    }

    public static float f(float f10) {
        return f10 * 0.7f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0168  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v15 */
    @androidx.compose.runtime.internal.k0(endOffset = 8004, key = 25866825, startOffset = 4286)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final boolean z10, @qd.m final Function1<? super Boolean, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m gm gmVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z12;
        int i14;
        androidx.compose.foundation.interaction.j jVar2;
        gm gmVar2;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z13;
        final androidx.compose.foundation.interaction.j jVar3;
        final gm gmVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.interaction.j jVar4;
        androidx.compose.runtime.r8 r8Var;
        gm gmVar4;
        int i16;
        androidx.compose.foundation.interaction.j jVar5;
        final float fVa;
        Object objR0;
        h0.a aVar;
        androidx.compose.runtime.e5 e5Var;
        final float fVa2;
        boolean zR;
        Object objR02;
        z zVar;
        androidx.compose.runtime.d9 d9VarW;
        androidx.compose.runtime.d9 d9VarW2;
        boolean zM;
        Object objR03;
        z zVar2;
        boolean zM2;
        Object objR04;
        Throwable th;
        z zVar3;
        androidx.compose.foundation.interaction.j jVar6;
        Throwable th2;
        int i17;
        ?? r13;
        int i18;
        androidx.compose.ui.g0 g0VarC;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(25866825);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        int i19 = i11 & 4;
        if (i19 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z12 = z11;
                    i12 |= h0VarA0.P(z12) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 == 0) {
                    if ((i10 & 24576) == 0) {
                        jVar2 = jVar;
                        i12 |= h0VarA0.M(jVar2) ? 16384 : 8192;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            gmVar2 = gmVar;
                            int i20 = h0VarA0.M(gmVar2) ? 131072 : 65536;
                            i12 |= i20;
                        } else {
                            gmVar2 = gmVar;
                        }
                        i12 |= i20;
                    } else {
                        gmVar2 = gmVar;
                    }
                    i15 = i12;
                    if (h0VarA0.r((74899 & i12) == 74898, i15 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        z13 = z12;
                        jVar3 = jVar2;
                        gmVar3 = gmVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var4 = i19 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            boolean z14 = i13 != 0 ? true : z12;
                            jVar4 = i14 != 0 ? null : jVar2;
                            if ((i11 & 32) != 0) {
                                r8Var = null;
                                gm gmVarA = hm.f17488a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, h0VarA0, 0, 6, 1023);
                                h0VarA0 = h0VarA0;
                                i16 = i15 & (-458753);
                                z12 = z14;
                                gmVar4 = gmVarA;
                                g0Var2 = g0Var4;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(25866825, i16, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                                }
                                if (jVar4 != null) {
                                    h0VarA0.N(1799771122);
                                    Object objR05 = h0VarA0.r0();
                                    if (objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR05 = androidx.compose.foundation.interaction.i.a();
                                        h0VarA0.h0(objR05);
                                    }
                                    h0VarA0.J();
                                    jVar5 = (androidx.compose.foundation.interaction.j) objR05;
                                } else {
                                    h0VarA0.N(-911774843);
                                    h0VarA0.J();
                                    jVar5 = jVar4;
                                }
                                fVa = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f19219h);
                                objR0 = h0VarA0.r0();
                                aVar = androidx.compose.runtime.h0.f30440a;
                                if (objR0 == aVar.a()) {
                                    objR0 = androidx.compose.runtime.y8.g(Boolean.FALSE, r8Var, 2, r8Var);
                                    h0VarA0.h0(objR0);
                                }
                                e5Var = (androidx.compose.runtime.e5) objR0;
                                fVa2 = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f19224m);
                                zR = h0VarA0.R(fVa) | h0VarA0.R(fVa2);
                                objR02 = h0VarA0.r0();
                                if (!zR || objR02 == aVar.a()) {
                                    final float f10 = 0.0f;
                                    objR02 = new z(Boolean.valueOf(z10), r.a(new Function1() { // from class: androidx.compose.material.im
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return rm.n(0.0f, fVa, (e8) obj);
                                        }
                                    }), new jm(), new Function0() { // from class: androidx.compose.material.km
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            float f11 = fVa2;
                                            rm.b(f11);
                                            return Float.valueOf(f11);
                                        }
                                    }, f19220i, null, 32, null);
                                    h0VarA0.h0(objR02);
                                }
                                zVar = (z) objR02;
                                int i21 = i16 >> 3;
                                d9VarW = androidx.compose.runtime.t8.w(function1, h0VarA0, i21 & 14);
                                int i22 = i16 & 14;
                                d9VarW2 = androidx.compose.runtime.t8.w(Boolean.valueOf(z10), h0VarA0, i22);
                                zM = h0VarA0.M(zVar) | h0VarA0.M(d9VarW2) | h0VarA0.M(d9VarW);
                                objR03 = h0VarA0.r0();
                                if (!zM || objR03 == aVar.a()) {
                                    a aVar2 = new a(zVar, d9VarW2, d9VarW, e5Var, null);
                                    zVar2 = zVar;
                                    h0VarA0.h0(aVar2);
                                    objR03 = aVar2;
                                } else {
                                    zVar2 = zVar;
                                }
                                androidx.compose.runtime.y1.i(zVar2, (Function2) objR03, h0VarA0, 0);
                                Boolean boolValueOf = Boolean.valueOf(z10);
                                Boolean boolValueOf2 = Boolean.valueOf(l(e5Var));
                                zM2 = (i22 != 4) | h0VarA0.M(zVar2);
                                objR04 = h0VarA0.r0();
                                if (!zM2 || objR04 == aVar.a()) {
                                    th = null;
                                    objR04 = new b(z10, zVar2, null);
                                    h0VarA0.h0(objR04);
                                } else {
                                    th = null;
                                }
                                androidx.compose.runtime.y1.h(boolValueOf, boolValueOf2, (Function2) objR04, h0VarA0, i22);
                                boolean z15 = h0VarA0.f0(androidx.compose.ui.platform.o1.u()) != androidx.compose.ui.unit.x.Rtl;
                                if (function1 == null) {
                                    zVar3 = zVar2;
                                    g0.a aVar3 = androidx.compose.ui.g0.O;
                                    androidx.compose.ui.semantics.n.f35988b.getClass();
                                    z13 = z12;
                                    jVar6 = jVar5;
                                    th2 = th;
                                    i17 = 2;
                                    r13 = 0;
                                    i18 = i21;
                                    g0VarC = androidx.compose.foundation.selection.j.c(aVar3, z10, jVar6, null, z13, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35991e), function1);
                                } else {
                                    zVar3 = zVar2;
                                    z13 = z12;
                                    jVar6 = jVar5;
                                    th2 = th;
                                    i17 = 2;
                                    r13 = 0;
                                    i18 = i21;
                                    g0VarC = androidx.compose.ui.g0.O;
                                }
                                int i23 = i18;
                                Throwable th3 = th2;
                                androidx.compose.ui.g0 g0VarD = r.d(g0Var2.w3(function1 == null ? ec.h(androidx.compose.ui.g0.O) : androidx.compose.ui.g0.O).w3(g0VarC), zVar3, androidx.compose.foundation.gestures.u3.Horizontal, (z13 || function1 == null) ? r13 : 1, z15, jVar6, false);
                                final z zVar4 = zVar3;
                                e.a aVar4 = androidx.compose.ui.e.f31990a;
                                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.u9.q(androidx.compose.foundation.layout.d8.s(androidx.compose.foundation.layout.u9.H(g0VarD, aVar4.i(), r13, i17, th3), f19216e), f19217f, f19218g);
                                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar4.C(), r13);
                                int iJ = androidx.compose.runtime.a0.j(h0VarA0, r13);
                                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarQ);
                                g.a aVar5 = androidx.compose.ui.node.g.S;
                                Function0<androidx.compose.ui.node.g> function0B = aVar5.b();
                                if (h0VarA0.b0() != null) {
                                    androidx.compose.runtime.a0.r();
                                    throw th3;
                                }
                                h0VarA0.A();
                                if (h0VarA0.Y()) {
                                    h0VarA0.z0(function0B);
                                } else {
                                    h0VarA0.v();
                                }
                                Function2 function2A = n.a(aVar5, h0VarA0, f1VarK, h0VarA0, z0VarU);
                                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                                    o.a(iJ, h0VarA0, iJ, function2A);
                                }
                                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar5.g());
                                androidx.compose.ui.g0 g0Var5 = g0Var2;
                                androidx.compose.foundation.layout.i0 i0Var = androidx.compose.foundation.layout.i0.f10045a;
                                boolean zBooleanValue = ((Boolean) zVar4.F()).booleanValue();
                                boolean zM3 = h0VarA0.M(zVar4);
                                Object objR06 = h0VarA0.r0();
                                if (zM3 || objR06 == aVar.a()) {
                                    objR06 = new Function0() { // from class: androidx.compose.material.lm
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Float.valueOf(rm.e(zVar4));
                                        }
                                    };
                                    h0VarA0.h0(objR06);
                                }
                                s(i0Var, zBooleanValue, z13, gmVar4, (Function0) objR06, jVar6, h0VarA0, (i23 & 896) | 6 | ((i16 >> 6) & 7168));
                                h0Var2 = h0VarA0;
                                h0Var2.y();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var5;
                                gmVar3 = gmVar4;
                                jVar3 = jVar4;
                            } else {
                                r8Var = null;
                                g0Var2 = g0Var4;
                                z12 = z14;
                                gmVar4 = gmVar2;
                                i16 = i15;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                if (jVar4 != null) {
                                }
                                fVa = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f19219h);
                                objR0 = h0VarA0.r0();
                                aVar = androidx.compose.runtime.h0.f30440a;
                                if (objR0 == aVar.a()) {
                                }
                                e5Var = (androidx.compose.runtime.e5) objR0;
                                fVa2 = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f19224m);
                                zR = h0VarA0.R(fVa) | h0VarA0.R(fVa2);
                                objR02 = h0VarA0.r0();
                                if (!zR) {
                                    final float f102 = 0.0f;
                                    objR02 = new z(Boolean.valueOf(z10), r.a(new Function1() { // from class: androidx.compose.material.im
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return rm.n(0.0f, fVa, (e8) obj);
                                        }
                                    }), new jm(), new Function0() { // from class: androidx.compose.material.km
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            float f11 = fVa2;
                                            rm.b(f11);
                                            return Float.valueOf(f11);
                                        }
                                    }, f19220i, null, 32, null);
                                    h0VarA0.h0(objR02);
                                    zVar = (z) objR02;
                                    int i212 = i16 >> 3;
                                    d9VarW = androidx.compose.runtime.t8.w(function1, h0VarA0, i212 & 14);
                                    int i222 = i16 & 14;
                                    d9VarW2 = androidx.compose.runtime.t8.w(Boolean.valueOf(z10), h0VarA0, i222);
                                    zM = h0VarA0.M(zVar) | h0VarA0.M(d9VarW2) | h0VarA0.M(d9VarW);
                                    objR03 = h0VarA0.r0();
                                    if (zM) {
                                        a aVar22 = new a(zVar, d9VarW2, d9VarW, e5Var, null);
                                        zVar2 = zVar;
                                        h0VarA0.h0(aVar22);
                                        objR03 = aVar22;
                                        androidx.compose.runtime.y1.i(zVar2, (Function2) objR03, h0VarA0, 0);
                                        Boolean boolValueOf3 = Boolean.valueOf(z10);
                                        Boolean boolValueOf22 = Boolean.valueOf(l(e5Var));
                                        zM2 = (i222 != 4) | h0VarA0.M(zVar2);
                                        objR04 = h0VarA0.r0();
                                        if (zM2) {
                                            th = null;
                                            objR04 = new b(z10, zVar2, null);
                                            h0VarA0.h0(objR04);
                                            androidx.compose.runtime.y1.h(boolValueOf3, boolValueOf22, (Function2) objR04, h0VarA0, i222);
                                            if (h0VarA0.f0(androidx.compose.ui.platform.o1.u()) != androidx.compose.ui.unit.x.Rtl) {
                                            }
                                            if (function1 == null) {
                                            }
                                            if (z13) {
                                                int i232 = i18;
                                                Throwable th32 = th2;
                                                androidx.compose.ui.g0 g0VarD2 = r.d(g0Var2.w3(function1 == null ? ec.h(androidx.compose.ui.g0.O) : androidx.compose.ui.g0.O).w3(g0VarC), zVar3, androidx.compose.foundation.gestures.u3.Horizontal, (z13 || function1 == null) ? r13 : 1, z15, jVar6, false);
                                                final z zVar42 = zVar3;
                                                e.a aVar42 = androidx.compose.ui.e.f31990a;
                                                androidx.compose.ui.g0 g0VarQ2 = androidx.compose.foundation.layout.u9.q(androidx.compose.foundation.layout.d8.s(androidx.compose.foundation.layout.u9.H(g0VarD2, aVar42.i(), r13, i17, th32), f19216e), f19217f, f19218g);
                                                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar42.C(), r13);
                                                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, r13);
                                                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                                                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarQ2);
                                                g.a aVar52 = androidx.compose.ui.node.g.S;
                                                Function0<androidx.compose.ui.node.g> function0B2 = aVar52.b();
                                                if (h0VarA0.b0() != null) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 32) != 0) {
                                i16 = i15 & (-458753);
                                jVar4 = jVar2;
                                gmVar4 = gmVar2;
                                r8Var = null;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                if (jVar4 != null) {
                                }
                                fVa = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f19219h);
                                objR0 = h0VarA0.r0();
                                aVar = androidx.compose.runtime.h0.f30440a;
                                if (objR0 == aVar.a()) {
                                }
                                e5Var = (androidx.compose.runtime.e5) objR0;
                                fVa2 = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f19224m);
                                zR = h0VarA0.R(fVa) | h0VarA0.R(fVa2);
                                objR02 = h0VarA0.r0();
                                if (!zR) {
                                }
                            } else {
                                jVar4 = jVar2;
                                gmVar4 = gmVar2;
                                r8Var = null;
                                i16 = i15;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                if (jVar4 != null) {
                                }
                                fVa = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f19219h);
                                objR0 = h0VarA0.r0();
                                aVar = androidx.compose.runtime.h0.f30440a;
                                if (objR0 == aVar.a()) {
                                }
                                e5Var = (androidx.compose.runtime.e5) objR0;
                                fVa2 = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f19224m);
                                zR = h0VarA0.R(fVa) | h0VarA0.R(fVa2);
                                objR02 = h0VarA0.r0();
                                if (!zR) {
                                }
                            }
                        }
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.mm
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return rm.k(z10, function1, g0Var3, z13, jVar3, gmVar3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 24576;
                jVar2 = jVar;
                if ((196608 & i10) != 0) {
                }
                i15 = i12;
                if (h0VarA0.r((74899 & i12) == 74898, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z12 = z11;
            i14 = i11 & 16;
            if (i14 == 0) {
            }
            jVar2 = jVar;
            if ((196608 & i10) != 0) {
            }
            i15 = i12;
            if (h0VarA0.r((74899 & i12) == 74898, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z12 = z11;
        i14 = i11 & 16;
        if (i14 == 0) {
        }
        jVar2 = jVar;
        if ((196608 & i10) != 0) {
        }
        i15 = i12;
        if (h0VarA0.r((74899 & i12) == 74898, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final float j(z zVar) {
        return zVar.K();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(boolean z10, Function1 function1, androidx.compose.ui.g0 g0Var, boolean z11, androidx.compose.foundation.interaction.j jVar, gm gmVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        i(z10, function1, g0Var, z11, jVar, gmVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(androidx.compose.runtime.e5<Boolean> e5Var) {
        return e5Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(androidx.compose.runtime.e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(float f10, float f11, e8 e8Var) {
        e8Var.a(Boolean.FALSE, f10);
        e8Var.a(Boolean.TRUE, f11);
        return Unit.f107790a;
    }

    private static final float o(float f10) {
        return f10 * 0.7f;
    }

    private static final float p(float f10) {
        return f10;
    }

    private static final Function1<Boolean, Unit> q(androidx.compose.runtime.d9<? extends Function1<? super Boolean, Unit>> d9Var) {
        return (Function1) d9Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    @androidx.compose.runtime.internal.k0(endOffset = 11109, key = 70908914, startOffset = 8881)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void s(final androidx.compose.foundation.layout.h0 h0Var, final boolean z10, final boolean z11, final gm gmVar, final Function0<Float> function0, final androidx.compose.foundation.interaction.h hVar, androidx.compose.runtime.h0 h0Var2, final int i10) {
        int i11;
        g0.a aVar;
        int i12;
        int i13;
        long jM;
        androidx.compose.runtime.h0 h0VarA0 = h0Var2.a0(70908914);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(h0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.M(gmVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.t0(function0) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.M(hVar) ? 131072 : 65536;
        }
        int i14 = i11;
        if (h0VarA0.r((74899 & i14) != 74898, i14 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(70908914, i14, -1, "androidx.compose.material.SwitchImpl (Switch.kt:219)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar2.a()) {
                objR0 = new SnapshotStateList();
                h0VarA0.h0(objR0);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objR0;
            boolean z12 = (458752 & i14) == 131072;
            Object objR02 = h0VarA0.r0();
            if (z12 || objR02 == aVar2.a()) {
                objR02 = new c(hVar, snapshotStateList, null);
                h0VarA0.h0(objR02);
            }
            androidx.compose.runtime.y1.i(hVar, (Function2) objR02, h0VarA0, (i14 >> 15) & 14);
            float f10 = !snapshotStateList.isEmpty() ? f19222k : f19221j;
            int i15 = ((i14 >> 6) & 14) | (i14 & org.objectweb.asm.w.Y1) | ((i14 >> 3) & 896);
            final androidx.compose.runtime.d9 d9VarA = gmVar.a(z11, z10, h0VarA0, i15);
            g0.a aVar3 = androidx.compose.ui.g0.O;
            e.a aVar4 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.g0 g0VarF = androidx.compose.foundation.layout.u9.f(h0Var.c(aVar3, aVar4.i()), 0.0f, 1, null);
            boolean zM = h0VarA0.M(d9VarA);
            Object objR03 = h0VarA0.r0();
            if (zM || objR03 == aVar2.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material.nm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return rm.u(d9VarA, (androidx.compose.ui.graphics.drawscope.f) obj);
                    }
                };
                h0VarA0.h0(objR03);
            }
            androidx.compose.foundation.q1.e(g0VarF, (Function1) objR03, h0VarA0, 0);
            androidx.compose.runtime.d9 d9VarB = gmVar.b(z11, z10, h0VarA0, i15);
            ca caVar = (ca) h0VarA0.f0(fa.h());
            float fU = ((androidx.compose.ui.unit.i) h0VarA0.f0(fa.g())).u() + f10;
            if (!ULong.o(((androidx.compose.ui.graphics.h2) d9VarB.getValue()).M(), sc.f19294a.a(h0VarA0, 6).n()) || caVar == null) {
                aVar = aVar3;
                i12 = 0;
                i13 = 1;
                h0VarA0.N(-674751066);
                h0VarA0.J();
                jM = ((androidx.compose.ui.graphics.h2) d9VarB.getValue()).M();
            } else {
                h0VarA0.N(-674840005);
                long jM2 = ((androidx.compose.ui.graphics.h2) d9VarB.getValue()).M();
                aVar = aVar3;
                i12 = 0;
                i13 = 1;
                jM = caVar.a(jM2, fU, h0VarA0, 0);
                h0VarA0.J();
            }
            androidx.compose.runtime.d9 d9VarC = androidx.compose.animation.i2.c(jM, null, null, null, h0VarA0, 0, 14);
            h0VarA0 = h0VarA0;
            androidx.compose.ui.g0 g0VarC = h0Var.c(aVar, aVar4.o());
            int i16 = (i14 & 57344) == 16384 ? i13 : i12;
            Object objR04 = h0VarA0.r0();
            if (i16 != 0 || objR04 == aVar2.a()) {
                objR04 = new Function1() { // from class: androidx.compose.material.om
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return rm.x(function0, (androidx.compose.ui.unit.e) obj);
                    }
                };
                h0VarA0.h0(objR04);
            }
            androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.y.c(androidx.compose.ui.draw.f0.h(androidx.compose.foundation.layout.u9.o(androidx.compose.foundation.a4.e(androidx.compose.foundation.layout.q7.j(g0VarC, (Function1) objR04), hVar, jh.h(false, f19215d, 0L, 4, null)), f19214c), f10, androidx.compose.foundation.shape.o.k(), false, 0L, 0L, 24, null), w(d9VarC), androidx.compose.foundation.shape.o.k()), h0VarA0, i12);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.pm
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return rm.y(h0Var, z10, z11, gmVar, function0, hVar, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long t(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(androidx.compose.runtime.d9 d9Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        D(fVar, t(d9Var), fVar.va(f19212a), fVar.va(f19213b));
        return Unit.f107790a;
    }

    private static final long v(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    private static final long w(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
        return d9Var.getValue().M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.r x(Function0 function0, androidx.compose.ui.unit.e eVar) {
        return androidx.compose.ui.unit.r.c((((long) MathKt.L0(((Number) function0.invoke()).floatValue())) << 32) | (((long) 0) & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(androidx.compose.foundation.layout.h0 h0Var, boolean z10, boolean z11, gm gmVar, Function0 function0, androidx.compose.foundation.interaction.h hVar, int i10, androidx.compose.runtime.h0 h0Var2, int i11) {
        s(h0Var, z10, z11, gmVar, function0, hVar, h0Var2, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }
}
package androidx.compose.material;

import androidx.compose.runtime.h0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.node.g;
import androidx.constraintlayout.core.motion.utils.v;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: ModalBottomSheet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001aG\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0090\u0001\u0010\u001f\u001a\u00020\r2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0005¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u00192\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\r0\u001d¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u001b\u0010!\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\"\u001a-\u0010&\u001a\u00020\r2\u0006\u0010#\u001a\u00020\u00192\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\u001d2\u0006\u0010%\u001a\u00020\u0006H\u0003¢\u0006\u0004\b&\u0010'\u001a#\u0010-\u001a\u00020,2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030(2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.\"\u0014\u00101\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\"\u0014\u00103\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100\"\u0014\u00105\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00100¨\u00067²\u0006\f\u00106\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/me;", "initialValue", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "skipHalfExpanded", "Landroidx/compose/material/le;", "J", "(Landroidx/compose/material/me;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/h0;II)Landroidx/compose/material/le;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "sheetContent", "Landroidx/compose/ui/g0;", "modifier", "sheetState", "sheetGesturesEnabled", "Landroidx/compose/ui/graphics/j5;", "sheetShape", "Landroidx/compose/ui/unit/i;", "sheetElevation", "Landroidx/compose/ui/graphics/h2;", "sheetBackgroundColor", "sheetContentColor", "scrimColor", "Lkotlin/Function0;", "content", "q", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material/le;ZLandroidx/compose/ui/graphics/j5;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "G", "(Landroidx/compose/ui/g0;Landroidx/compose/material/le;)Landroidx/compose/ui/g0;", "color", "onDismiss", "visible", "y", "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/h0;I)V", "Landroidx/compose/material/z;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/ui/input/nestedscroll/a;", "p", "(Landroidx/compose/material/z;Landroidx/compose/foundation/gestures/u3;)Landroidx/compose/ui/input/nestedscroll/a;", "a", "F", "ModalBottomSheetPositionalThreshold", "b", "ModalBottomSheetVelocityThreshold", "c", "MaxModalBottomSheetWidth", "alpha", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 13 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,590:1\n1047#2,6:591\n1047#2,6:598\n1047#2,3:611\n1050#2,3:615\n1047#2,6:692\n1047#2,6:702\n1047#2,6:708\n1047#2,6:719\n1047#2,6:725\n1047#2,6:731\n75#3:597\n615#4:604\n612#4,6:605\n613#5:614\n70#6:618\n67#6,9:619\n70#6:655\n67#6,9:656\n77#6:701\n77#6:717\n79#7,6:628\n86#7,3:643\n89#7,2:652\n79#7,6:665\n86#7,3:680\n89#7,2:689\n93#7:700\n93#7:716\n79#7,6:748\n86#7,3:763\n89#7,2:772\n93#7:777\n347#8,9:634\n356#8:654\n347#8,9:671\n356#8:691\n357#8,2:698\n357#8,2:714\n347#8,9:754\n356#8,3:774\n4206#9,6:646\n4206#9,6:683\n4206#9,6:766\n635#10:718\n87#11:737\n83#11,10:738\n94#11:778\n59#12:779\n59#12:781\n59#12:783\n90#13:780\n90#13:782\n90#13:784\n85#14:785\n113#15:786\n113#15:787\n113#15:788\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetKt\n*L\n276#1:591,6\n297#1:598,6\n354#1:611,3\n354#1:615,3\n361#1:692,6\n376#1:702,6\n395#1:708,6\n497#1:719,6\n498#1:725,6\n509#1:731,6\n279#1:597\n354#1:604\n354#1:605,6\n354#1:614\n356#1:618\n356#1:619,9\n357#1:655\n357#1:656,9\n357#1:701\n356#1:717\n356#1:628,6\n356#1:643,3\n356#1:652,2\n357#1:665,6\n357#1:680,3\n357#1:689,2\n357#1:700\n356#1:716\n439#1:748,6\n439#1:763,3\n439#1:772,2\n439#1:777\n356#1:634,9\n356#1:654\n357#1:671,9\n357#1:691\n357#1:698,2\n356#1:714,2\n439#1:754,9\n439#1:774,3\n356#1:646,6\n357#1:683,6\n439#1:766,6\n491#1:718\n439#1:737\n439#1:738,10\n439#1:778\n454#1:779\n457#1:781\n458#1:783\n454#1:780\n457#1:782\n458#1:784\n493#1:785\n587#1:786\n588#1:787\n589#1:788\n*E\n"})
public final class ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f16851a = 56;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16852b = 125;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f16853c = 640;

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"androidx/compose/material/ee$a", "Landroidx/compose/ui/input/nestedscroll/a;", "", "Lo0/g;", "b", "(F)J", "Landroidx/compose/ui/unit/d0;", "c", "(J)F", "a", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,590:1\n30#2:591\n53#3,3:592\n60#3:596\n70#3:599\n65#4:595\n69#4:598\n22#5:597\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n*L\n575#1:591\n575#1:592,3\n584#1:596\n584#1:599\n584#1:595\n584#1:598\n584#1:597\n*E\n"})
    public static final class a implements androidx.compose.ui.input.nestedscroll.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z<?> f16854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.gestures.u3 f16855b;

        /* JADX INFO: renamed from: androidx.compose.material.ee$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ModalBottomSheet.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", f = "ModalBottomSheet.kt", i = {0}, l = {570}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"}, v = 1)
        static final class C0135a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f16856a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f16857b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f16859d;

            C0135a(Continuation<? super C0135a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f16857b = obj;
                this.f16859d |= Integer.MIN_VALUE;
                return a.this.M0(0L, 0L, this);
            }
        }

        /* JADX INFO: compiled from: ModalBottomSheet.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", f = "ModalBottomSheet.kt", i = {0}, l = {561}, m = "onPreFling-QWom1Mo", n = {"available"}, s = {"J$0"}, v = 1)
        static final class b extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f16860a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f16861b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f16863d;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f16861b = obj;
                this.f16863d |= Integer.MIN_VALUE;
                return a.this.k5(0L, this);
            }
        }

        a(z<?> zVar, androidx.compose.foundation.gestures.u3 u3Var) {
            this.f16854a = zVar;
            this.f16855b = u3Var;
        }

        @JvmName(name = "offsetToFloat")
        private final float a(long j10) {
            return Float.intBitsToFloat((int) (this.f16855b == androidx.compose.foundation.gestures.u3.Horizontal ? j10 >> 32 : j10 & 4294967295L));
        }

        private final long b(float f10) {
            androidx.compose.foundation.gestures.u3 u3Var = this.f16855b;
            float f11 = u3Var == androidx.compose.foundation.gestures.u3.Horizontal ? f10 : 0.0f;
            if (u3Var != androidx.compose.foundation.gestures.u3.Vertical) {
                f10 = 0.0f;
            }
            return (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        }

        @JvmName(name = "velocityToFloat")
        private final float c(long j10) {
            return this.f16855b == androidx.compose.foundation.gestures.u3.Horizontal ? androidx.compose.ui.unit.d0.l(j10) : androidx.compose.ui.unit.d0.n(j10);
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long L2(long j10, long j11, int i10) {
            androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
            if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
                return b(this.f16854a.t(a(j11)));
            }
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.compose.ui.input.nestedscroll.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object M0(long j10, long j11, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            C0135a c0135a;
            if (continuation instanceof C0135a) {
                c0135a = (C0135a) continuation;
                int i10 = c0135a.f16859d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0135a.f16859d = i10 - Integer.MIN_VALUE;
                } else {
                    c0135a = new C0135a(continuation);
                }
            }
            Object obj = c0135a.f16857b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0135a.f16859d;
            if (i11 == 0) {
                ResultKt.n(obj);
                z<?> zVar = this.f16854a;
                float fC = c(j11);
                c0135a.f16856a = j11;
                c0135a.f16859d = 1;
                if (zVar.Q(fC, c0135a) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = c0135a.f16856a;
                ResultKt.n(obj);
            }
            return androidx.compose.ui.unit.d0.b(j11);
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long ja(long j10, int i10) {
            float fA = a(j10);
            if (fA < 0.0f) {
                androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
                if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
                    return b(this.f16854a.t(fA));
                }
            }
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.compose.ui.input.nestedscroll.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object k5(long j10, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
            b bVar;
            if (continuation instanceof b) {
                bVar = (b) continuation;
                int i10 = bVar.f16863d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f16863d = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            }
            Object obj = bVar.f16861b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = bVar.f16863d;
            if (i11 == 0) {
                ResultKt.n(obj);
                float fC = c(j10);
                float fK = this.f16854a.K();
                if (fC >= 0.0f || fK <= this.f16854a.u().e()) {
                    androidx.compose.ui.unit.d0.f37227b.getClass();
                    j10 = androidx.compose.ui.unit.d0.f37228c;
                } else {
                    z<?> zVar = this.f16854a;
                    bVar.f16860a = j10;
                    bVar.f16863d = 1;
                    if (zVar.Q(fC, bVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = bVar.f16860a;
                ResultKt.n(obj);
            }
            return androidx.compose.ui.unit.d0.b(j10);
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$1$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {363}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ le f16865b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(le leVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f16865b = leVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f16865b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16864a;
            if (i10 == 0) {
                ResultKt.n(obj);
                le leVar = this.f16865b;
                this.f16864a = 1;
                if (leVar.r(this) == coroutineSingletons) {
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
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {401}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ le f16867b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(le leVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f16867b = leVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f16867b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16866a;
            if (i10 == 0) {
                ResultKt.n(obj);
                le leVar = this.f16867b;
                this.f16866a = 1;
                if (leVar.r(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$2$1", f = "ModalBottomSheet.kt", i = {}, l = {HttpStatus.SC_REQUEST_URI_TOO_LONG}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ le f16869b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(le leVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f16869b = leVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f16869b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16868a;
            if (i10 == 0) {
                ResultKt.n(obj);
                le leVar = this.f16869b;
                this.f16868a = 1;
                if (leVar.i(this) == coroutineSingletons) {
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
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.ModalBottomSheetKt$ModalBottomSheetLayout$1$3$1$3$1", f = "ModalBottomSheet.kt", i = {}, l = {v.c.f39412w}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ le f16871b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(le leVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f16871b = leVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f16871b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16870a;
            if (i10 == 0) {
                ResultKt.n(obj);
                le leVar = this.f16871b;
                this.f16870a = 1;
                if (leVar.q(this) == coroutineSingletons) {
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
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class f implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f16872a;

        f(Function0<Unit> function0) {
            this.f16872a = function0;
        }

        public static Unit a(Function0 function0, o0.g gVar) {
            function0.invoke();
            return Unit.f107790a;
        }

        private static final Unit b(Function0 function0, o0.g gVar) {
            function0.invoke();
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            final Function0<Unit> function0 = this.f16872a;
            Object objO = androidx.compose.foundation.gestures.j5.o(n0Var, null, null, null, new Function1() { // from class: androidx.compose.material.fe
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    function0.invoke();
                    return Unit.f107790a;
                }
            }, continuation, 7, null);
            return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16873a;

        static {
            int[] iArr = new int[me.values().length];
            try {
                iArr[me.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[me.HalfExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[me.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16873a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(String str, final Function0 function0, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        androidx.compose.ui.semantics.h0.W0(k0Var, null, new Function0() { // from class: androidx.compose.material.xd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ee.o(function0);
                return Boolean.TRUE;
            }
        }, 1, null);
        return Unit.f107790a;
    }

    private static final boolean B(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(long j10, androidx.compose.runtime.d9 d9Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.drawscope.f.e5(fVar, j10, 0L, 0L, RangesKt.H(z(d9Var), 0.0f, 1.0f), null, null, 0, org.objectweb.asm.w.f117660e2, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(long j10, Function0 function0, boolean z10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        y(j10, function0, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 G(androidx.compose.ui.g0 g0Var, final le leVar) {
        return r.h(g0Var, leVar.j(), androidx.compose.foundation.gestures.u3.Vertical, new Function2() { // from class: androidx.compose.material.rd
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ee.H(leVar, (androidx.compose.ui.unit.v) obj, (androidx.compose.ui.unit.c) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair H(final le leVar, final androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.c cVar) {
        final float fO = androidx.compose.ui.unit.c.o(cVar.x());
        d8 d8VarA = r.a(new Function1() { // from class: androidx.compose.material.ae
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ee.I(fO, leVar, vVar, (e8) obj);
            }
        });
        boolean z10 = leVar.j().u().m() > 0;
        me meVarL = leVar.l();
        if (z10 || !((qc) d8VarA).d(meVarL)) {
            int i10 = g.f16873a[leVar.p().ordinal()];
            if (i10 == 1) {
                meVarL = me.Hidden;
            } else {
                if (i10 != 2 && i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                me meVar = me.HalfExpanded;
                qc qcVar = (qc) d8VarA;
                if (!qcVar.d(meVar)) {
                    meVar = me.Expanded;
                    if (!qcVar.d(meVar)) {
                        meVar = me.Hidden;
                    }
                }
                meVarL = meVar;
            }
        }
        return new Pair(d8VarA, meVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(float f10, le leVar, androidx.compose.ui.unit.v vVar, e8 e8Var) {
        e8Var.a(me.Hidden, f10);
        float f11 = f10 / 2.0f;
        if (!leVar.s() && ((int) (vVar.q() & 4294967295L)) > f11) {
            e8Var.a(me.HalfExpanded, f11);
        }
        if (((int) (vVar.q() & 4294967295L)) != 0) {
            e8Var.a(me.Expanded, Math.max(0.0f, f10 - ((int) (vVar.q() & 4294967295L))));
        }
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 12567, key = -126412120, startOffset = 11239)
    @qd.l
    @androidx.compose.runtime.q
    public static final le J(@qd.l final me meVar, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m Function1<? super me, Boolean> function1, boolean z10, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = od.f18408a.a();
        }
        final androidx.compose.animation.core.n<Float> nVar2 = nVar;
        if ((i11 & 4) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new yd();
                h0Var.h0(objR0);
            }
            function1 = (Function1) objR0;
        }
        final Function1<? super me, Boolean> function12 = function1;
        final boolean z11 = (i11 & 8) != 0 ? false : z10;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-126412120, i10, -1, "androidx.compose.material.rememberModalBottomSheetState (ModalBottomSheet.kt:277)");
        }
        final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        h0Var.v0(-1222944377, meVar);
        Object[] objArr = {meVar, nVar2, Boolean.valueOf(z11), function12, eVar};
        androidx.compose.runtime.saveable.d0<le, ?> d0VarC = le.f18054d.c(nVar2, function12, z11, eVar);
        boolean z12 = true;
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var.T(meVar.ordinal())) || (i10 & 6) == 4) | h0Var.M(eVar) | ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(function12)) || (i10 & androidx.media3.exoplayer.i5.R0) == 256) | h0Var.t0(nVar2);
        if ((((i10 & 7168) ^ 3072) <= 2048 || !h0Var.P(z11)) && (i10 & 3072) != 2048) {
            z12 = false;
        }
        boolean z13 = zM | z12;
        Object objR02 = h0Var.r0();
        if (z13 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            Object obj = new Function0() { // from class: androidx.compose.material.zd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ee.e(meVar, eVar, function12, nVar2, z11);
                }
            };
            h0Var.h0(obj);
            objR02 = obj;
        }
        le leVar = (le) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR02, h0Var, 0);
        h0Var.E0();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return leVar;
    }

    private static final boolean K(me meVar) {
        return true;
    }

    private static final le L(me meVar, androidx.compose.ui.unit.e eVar, Function1 function1, androidx.compose.animation.core.n nVar, boolean z10) {
        return new le(meVar, eVar, function1, nVar, z10);
    }

    public static /* synthetic */ boolean c(le leVar, kotlinx.coroutines.r0 r0Var) {
        u(leVar, r0Var);
        return true;
    }

    public static le e(me meVar, androidx.compose.ui.unit.e eVar, Function1 function1, androidx.compose.animation.core.n nVar, boolean z10) {
        return new le(meVar, eVar, function1, nVar, z10);
    }

    public static /* synthetic */ boolean g(le leVar, kotlinx.coroutines.r0 r0Var) {
        v(leVar, r0Var);
        return true;
    }

    public static /* synthetic */ boolean i(le leVar, kotlinx.coroutines.r0 r0Var) {
        t(leVar, r0Var);
        return true;
    }

    public static /* synthetic */ boolean n(me meVar) {
        return true;
    }

    public static boolean o(Function0 function0) {
        function0.invoke();
        return true;
    }

    private static final androidx.compose.ui.input.nestedscroll.a p(z<?> zVar, androidx.compose.foundation.gestures.u3 u3Var) {
        return new a(zVar, u3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:235:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0106  */
    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.internal.k0(endOffset = 19035, key = -336264970, startOffset = 14431)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(@qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, @qd.m le leVar, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, long j12, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        le leVar2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5Var2;
        float f11;
        int i14;
        long j13;
        int i15;
        final androidx.compose.ui.g0 g0Var2;
        final le leVar3;
        androidx.compose.runtime.h0 h0Var2;
        final long j14;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final float f12;
        final long j15;
        final long j16;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        int i16;
        int i17;
        boolean z13;
        final le leVarJ;
        androidx.compose.ui.graphics.j5 j5VarC;
        float fB;
        long jN;
        long jD;
        androidx.compose.ui.graphics.j5 j5Var4;
        float f13;
        long j17;
        long jC;
        int i18;
        androidx.compose.ui.g0 g0Var4;
        ?? r02;
        androidx.compose.ui.g0 g0VarB;
        int i19;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-336264970);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    leVar2 = leVar;
                    int i21 = h0VarA0.t0(leVar2) ? 256 : 128;
                    i12 |= i21;
                } else {
                    leVar2 = leVar;
                }
                i12 |= i21;
            } else {
                leVar2 = leVar;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
                z11 = z10;
            } else {
                z11 = z10;
                if ((i10 & 3072) == 0) {
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
            }
            if ((i10 & 24576) != 0) {
                j5Var2 = j5Var;
                i12 |= ((i11 & 16) == 0 && h0VarA0.M(j5Var2)) ? 16384 : 8192;
            } else {
                j5Var2 = j5Var;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    f11 = f10;
                    int i22 = h0VarA0.R(f11) ? 131072 : 65536;
                    i12 |= i22;
                } else {
                    f11 = f10;
                }
                i12 |= i22;
            } else {
                f11 = f10;
            }
            if ((i10 & 1572864) != 0) {
                i14 = i13;
                j13 = j10;
                i12 |= ((i11 & 64) == 0 && h0VarA0.U(j13)) ? 1048576 : 524288;
            } else {
                i14 = i13;
                j13 = j10;
            }
            if ((12582912 & i10) == 0) {
                i12 |= ((i11 & 128) == 0 && h0VarA0.U(j11)) ? 8388608 : 4194304;
            }
            if ((100663296 & i10) != 0) {
                if ((i11 & 256) == 0) {
                    i15 = i20;
                    if (h0VarA0.U(j12)) {
                        i19 = 67108864;
                    }
                    i12 |= i19;
                } else {
                    i15 = i20;
                }
                i19 = androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                i12 |= i19;
            } else {
                i15 = i20;
            }
            if ((i10 & 805306368) == 0) {
                i12 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
            }
            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                h0VarA0.E();
                g0Var2 = g0Var;
                leVar3 = leVar2;
                h0Var2 = h0VarA0;
                j14 = j13;
                z12 = z11;
                j5Var3 = j5Var2;
                f12 = f10;
                j15 = j11;
                j16 = j12;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var;
                    if ((i11 & 4) != 0) {
                        int i23 = i12;
                        g0Var3 = g0Var5;
                        i16 = -234881025;
                        z13 = false;
                        leVarJ = J(me.Hidden, null, null, false, h0VarA0, 6, 14);
                        i17 = i23 & (-897);
                    } else {
                        g0Var3 = g0Var5;
                        i16 = -234881025;
                        i17 = i12;
                        z13 = false;
                        leVarJ = leVar2;
                    }
                    if (i14 != 0) {
                        z11 = true;
                    }
                    if ((i11 & 16) != 0) {
                        j5VarC = sc.f19294a.b(h0VarA0, 6).c();
                        i17 &= -57345;
                    } else {
                        j5VarC = j5Var2;
                    }
                    if ((i11 & 32) != 0) {
                        fB = od.f18408a.b();
                        i17 &= -458753;
                    } else {
                        fB = f10;
                    }
                    if ((i11 & 64) != 0) {
                        jN = sc.f19294a.a(h0VarA0, 6).n();
                        i17 &= -3670017;
                    } else {
                        jN = j13;
                    }
                    if ((i11 & 128) != 0) {
                        jD = c6.d(jN, h0VarA0, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 256) != 0) {
                        j5Var4 = j5VarC;
                        f13 = fB;
                        jC = od.f18408a.c(h0VarA0, z13 ? 1 : 0);
                        i18 = i17 & i16;
                        j17 = jD;
                    } else {
                        j5Var4 = j5VarC;
                        f13 = fB;
                        j17 = jD;
                        jC = j12;
                        i18 = i17;
                    }
                    g0Var4 = g0Var3;
                    r02 = z13;
                } else {
                    h0VarA0.E();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 16) != 0) {
                        i12 &= -57345;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                    }
                    if ((i11 & 64) != 0) {
                        i12 &= -3670017;
                    }
                    if ((i11 & 128) != 0) {
                        i12 &= -29360129;
                    }
                    if ((i11 & 256) != 0) {
                        i12 &= -234881025;
                    }
                    le leVar4 = leVar2;
                    i18 = i12;
                    leVarJ = leVar4;
                    g0Var4 = g0Var;
                    j17 = j11;
                    r02 = 0;
                    f13 = f11;
                    jN = j13;
                    j5Var4 = j5Var2;
                    jC = j12;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-336264970, i18, -1, "androidx.compose.material.ModalBottomSheetLayout (ModalBottomSheet.kt:352)");
                }
                Object objR0 = h0VarA0.r0();
                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                if (objR0 == aVar.a()) {
                    objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                    h0VarA0.h0(objR0);
                }
                final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
                androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Vertical;
                e.a aVar2 = androidx.compose.ui.e.f31990a;
                long j18 = jC;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), r02);
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, r02);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                int i24 = i18;
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var4);
                androidx.compose.ui.g0 g0Var6 = g0Var4;
                g.a aVar3 = androidx.compose.ui.node.g.S;
                long j19 = jN;
                Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A = n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
                androidx.compose.foundation.layout.i0 i0Var = androidx.compose.foundation.layout.i0.f10045a;
                androidx.compose.ui.g0 g0VarF = androidx.compose.ui.g0.O;
                androidx.compose.ui.g0 g0VarF2 = androidx.compose.foundation.layout.u9.f(g0VarF, 0.0f, 1, null);
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarF2);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B2);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A2 = n.a(aVar3, h0VarA0, f1VarK2, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar3.g());
                function2.invoke(h0VarA0, Integer.valueOf((i24 >> 27) & 14));
                boolean zT0 = h0VarA0.t0(leVarJ) | h0VarA0.t0(r0Var);
                Object objR02 = h0VarA0.r0();
                if (zT0 || objR02 == aVar.a()) {
                    objR02 = new Function0() { // from class: androidx.compose.material.be
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ee.r(leVarJ, r0Var);
                        }
                    };
                    h0VarA0.h0(objR02);
                }
                Function0 function0 = (Function0) objR02;
                me meVarF = leVarJ.j().F();
                me meVar = me.Hidden;
                y(j18, function0, meVarF != meVar, h0VarA0, (i24 >> 24) & 14);
                h0VarA0.y();
                androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.layout.u9.D(i0Var.c(g0VarF, aVar2.y()), 0.0f, f16853c, 1, null), 0.0f, 1, null);
                if (z11) {
                    h0VarA0.N(351375666);
                    boolean zM = h0VarA0.M(leVarJ.j());
                    Object objR03 = h0VarA0.r0();
                    if (zM || objR03 == aVar.a()) {
                        objR03 = new a(leVarJ.j(), u3Var);
                        h0VarA0.h0(objR03);
                    }
                    g0VarB = androidx.compose.ui.input.nestedscroll.d.b(g0VarF, (androidx.compose.ui.input.nestedscroll.a) objR03, null, 2, null);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(1258275768);
                    h0VarA0.J();
                    g0VarB = g0VarF;
                }
                androidx.compose.ui.g0 g0VarE = r.e(G(g0VarH.w3(g0VarB), leVarJ), leVarJ.j(), u3Var, z11 && leVarJ.j().y() != meVar, false, null, false, 56, null);
                if (z11) {
                    h0VarA0.N(352377090);
                    boolean zT02 = h0VarA0.t0(leVarJ) | h0VarA0.t0(r0Var);
                    Object objR04 = h0VarA0.r0();
                    if (zT02 || objR04 == aVar.a()) {
                        objR04 = new Function1() { // from class: androidx.compose.material.ce
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ee.s(leVarJ, r0Var, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0VarA0.h0(objR04);
                    }
                    g0VarF = androidx.compose.ui.semantics.y.f(g0VarF, false, (Function1) objR04, 1, null);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(1258354200);
                    h0VarA0.J();
                }
                int i25 = i24 >> 12;
                il.j(g0VarE.w3(g0VarF), j5Var4, j19, j17, null, f13, androidx.compose.runtime.internal.a0.e(-1557535116, true, new Function2() { // from class: androidx.compose.material.de
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ee.w(function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                }, h0VarA0, 54), h0VarA0, ((i24 >> 9) & org.objectweb.asm.w.Y1) | 1572864 | (i25 & 896) | (i25 & 7168) | (i24 & org.objectweb.asm.w.f117652d), 16);
                h0VarA0.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                leVar3 = leVarJ;
                h0Var2 = h0VarA0;
                z12 = z11;
                j5Var3 = j5Var4;
                j14 = j19;
                j15 = j17;
                f12 = f13;
                j16 = j18;
                g0Var2 = g0Var6;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.qd
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ee.x(function3, g0Var2, leVar3, z12, j5Var3, f12, j14, j15, j16, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        if ((i10 & 1572864) != 0) {
        }
        if ((12582912 & i10) == 0) {
        }
        if ((100663296 & i10) != 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(le leVar, kotlinx.coroutines.r0 r0Var) {
        if (leVar.j().x().invoke(me.Hidden).booleanValue()) {
            kotlinx.coroutines.k.f(r0Var, null, null, new b(leVar, null), 3, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(final le leVar, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.semantics.k0 k0Var) {
        if (leVar.t()) {
            androidx.compose.ui.semantics.h0.p(k0Var, null, new Function0() { // from class: androidx.compose.material.sd
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ee.i(leVar, r0Var);
                    return Boolean.TRUE;
                }
            }, 1, null);
            if (leVar.j().y() == me.HalfExpanded) {
                androidx.compose.ui.semantics.h0.s(k0Var, null, new Function0() { // from class: androidx.compose.material.td
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        ee.c(leVar, r0Var);
                        return Boolean.TRUE;
                    }
                }, 1, null);
            } else if (leVar.m()) {
                androidx.compose.ui.semantics.h0.h(k0Var, null, new Function0() { // from class: androidx.compose.material.ud
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        ee.g(leVar, r0Var);
                        return Boolean.TRUE;
                    }
                }, 1, null);
            }
        }
        return Unit.f107790a;
    }

    private static final boolean t(le leVar, kotlinx.coroutines.r0 r0Var) {
        if (!leVar.j().x().invoke(me.Hidden).booleanValue()) {
            return true;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new c(leVar, null), 3, null);
        return true;
    }

    private static final boolean u(le leVar, kotlinx.coroutines.r0 r0Var) {
        if (!leVar.j().x().invoke(me.Expanded).booleanValue()) {
            return true;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new d(leVar, null), 3, null);
        return true;
    }

    private static final boolean v(le leVar, kotlinx.coroutines.r0 r0Var) {
        if (!leVar.j().x().invoke(me.HalfExpanded).booleanValue()) {
            return true;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new e(leVar, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 19027, key = -1557535116, startOffset = 18973)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit w(Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1557535116, i10, -1, "androidx.compose.material.ModalBottomSheetLayout.<anonymous>.<anonymous> (ModalBottomSheet.kt:438)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = n.a(aVar2, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, androidx.compose.foundation.layout.u0.f10483a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(Function3 function3, androidx.compose.ui.g0 g0Var, le leVar, boolean z10, androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, long j12, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        q(function3, g0Var, leVar, z10, j5Var, f10, j10, j11, j12, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 21848, key = -526532668, startOffset = 20954)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void y(final long j10, final Function0<Unit> function0, final boolean z10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.g0 g0VarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-526532668);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-526532668, i11, -1, "androidx.compose.material.Scrim (ModalBottomSheet.kt:489)");
            }
            if (j10 != 16) {
                h0VarA0.N(-714029408);
                int i12 = i11;
                final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, new androidx.compose.animation.core.a4(0, 0, null, 7, null), 0.0f, null, null, h0VarA0, 48, 28);
                xk.f19830b.getClass();
                final String strA = yk.a(xk.f19833e, h0VarA0, 6);
                if (z10) {
                    h0VarA0.N(-713811509);
                    g0.a aVar = androidx.compose.ui.g0.O;
                    int i13 = i12 & org.objectweb.asm.w.Y1;
                    boolean z11 = i13 == 32;
                    Object objR0 = h0VarA0.r0();
                    if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new f(function0);
                        h0VarA0.h0(objR0);
                    }
                    androidx.compose.ui.g0 g0VarE2 = androidx.compose.ui.input.pointer.a1.e(aVar, function0, (PointerInputEventHandler) objR0);
                    boolean zM = (i13 == 32) | h0VarA0.M(strA);
                    Object objR02 = h0VarA0.r0();
                    if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR02 = new Function1() { // from class: androidx.compose.material.pd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ee.A(strA, function0, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0VarA0.h0(objR02);
                    }
                    g0VarE = androidx.compose.ui.semantics.y.e(g0VarE2, true, (Function1) objR02);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(-713447786);
                    h0VarA0.J();
                    g0VarE = androidx.compose.ui.g0.O;
                }
                androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.u9.f(androidx.compose.ui.g0.O, 0.0f, 1, null).w3(g0VarE);
                boolean zM2 = h0VarA0.M(d9VarF) | ((i12 & 14) == 4);
                Object objR03 = h0VarA0.r0();
                if (zM2 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR03 = new Function1() { // from class: androidx.compose.material.vd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ee.C(j10, d9VarF, (androidx.compose.ui.graphics.drawscope.f) obj);
                        }
                    };
                    h0VarA0.h0(objR03);
                }
                androidx.compose.foundation.q1.e(g0VarW3, (Function1) objR03, h0VarA0, 0);
                h0VarA0.J();
            } else {
                h0VarA0.N(-713262530);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.wd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ee.D(j10, function0, z10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float z(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }
}
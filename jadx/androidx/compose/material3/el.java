package androidx.compose.material3;

import androidx.compose.material3.el;
import androidx.compose.material3.qs;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.i0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: ModalBottomSheet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aË\u0001\u0010\u001c\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\r2\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00122\u0013\b\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00140\u0000¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u0018¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001aÁ\u0001\u0010\u001e\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\r2\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00122\u0013\b\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00140\u0000¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u0018¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u001aH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001aú\u0001\u0010,\u001a\u00020\u0001*\u00020 2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0!2\u0006\u0010&\u001a\u00020%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002!\u0010+\u001a\u001d\u0012\u0013\u0012\u00110\"¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u00010\u00182\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00072\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00122\u0013\b\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00140\u0000¢\u0006\u0002\b\u00122\u001c\u0010\u001b\u001a\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u0018¢\u0006\u0002\b\u0012¢\u0006\u0002\b\u001aH\u0001¢\u0006\u0004\b,\u0010-\u001a\u001b\u00100\u001a\u00020\"*\u00020.2\u0006\u0010/\u001a\u00020\"H\u0002¢\u0006\u0004\b0\u00101\u001a\u001b\u00102\u001a\u00020\"*\u00020.2\u0006\u0010/\u001a\u00020\"H\u0002¢\u0006\u0004\b2\u00101\u001a/\u00106\u001a\u00020\u00052\b\b\u0002\u00103\u001a\u00020\t2\u0014\b\u0002\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\t0\u0018H\u0007¢\u0006\u0004\b6\u00107\u001a5\u0010;\u001a\u00020\u00012\u0006\u00108\u001a\u00020\r2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tH\u0003¢\u0006\u0004\b;\u0010<\"\u0014\u0010?\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>\"\u0014\u0010A\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>\"\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006G²\u0006\f\u0010F\u001a\u00020\"8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/sx;", "sheetState", "Landroidx/compose/ui/unit/i;", "sheetMaxWidth", "", "sheetGesturesEnabled", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "tonalElevation", "scrimColor", "Landroidx/compose/runtime/q;", "dragHandle", "Landroidx/compose/foundation/layout/qa;", "contentWindowInsets", "Landroidx/compose/material3/nl;", "properties", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "Lkotlin/ExtensionFunctionType;", "content", "t", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "u", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FLandroidx/compose/ui/graphics/j5;JJFJLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/nl;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/foundation/layout/h0;", "Landroidx/compose/animation/core/c;", "", "Landroidx/compose/animation/core/r;", "predictiveBackProgress", "Lkotlinx/coroutines/r0;", "scope", "animateToDismiss", "Lkotlin/ParameterName;", "name", "velocity", "settleToDismiss", "v", "(Landroidx/compose/foundation/layout/h0;Landroidx/compose/animation/core/c;Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/material3/sx;FZLandroidx/compose/ui/graphics/j5;JJFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "Landroidx/compose/ui/graphics/j3;", "progress", "U", "(Landroidx/compose/ui/graphics/j3;F)F", "V", "skipPartiallyExpanded", "Landroidx/compose/material3/ux;", "confirmValueChange", "W", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/sx;", "color", "visible", "dismissEnabled", "K", "(JLkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/h0;I)V", "a", "F", "PredictiveBackMaxScaleXDistance", "b", "PredictiveBackMaxScaleYDistance", "Landroidx/compose/ui/graphics/s5;", "c", "J", "PredictiveBackChildTransformOrigin", "alpha", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,557:1\n113#2:558\n113#2:609\n113#2:683\n113#2:684\n1282#3,6:559\n1282#3,3:572\n1285#3,3:576\n1282#3,6:579\n1282#3,6:585\n1282#3,6:591\n1282#3,6:597\n1282#3,6:603\n1282#3,6:611\n1282#3,6:617\n1282#3,6:623\n1282#3,6:629\n1282#3,6:635\n1282#3,6:647\n1282#3,6:655\n1282#3,6:661\n1282#3,6:667\n607#4:565\n604#4,6:566\n605#5:575\n186#6:610\n264#6:654\n57#7:641\n61#7:644\n61#7:679\n60#8:642\n70#8:645\n90#8:674\n90#8:676\n90#8:678\n70#8:680\n22#9:643\n22#9:646\n22#9:681\n635#10:653\n59#11:673\n59#11:675\n59#11:677\n85#12:682\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt\n*L\n132#1:558\n231#1:609\n554#1:683\n555#1:684\n145#1:559,6\n150#1:572,3\n150#1:576,3\n151#1:579,6\n162#1:585,6\n168#1:591,6\n173#1:597,6\n213#1:603,6\n285#1:611,6\n295#1:617,6\n332#1:623,6\n334#1:629,6\n339#1:635,6\n501#1:647,6\n526#1:655,6\n527#1:661,6\n538#1:667,6\n150#1:565\n150#1:566,6\n150#1:575\n274#1:610\n523#1:654\n439#1:641\n448#1:644\n341#1:679\n439#1:642\n448#1:645\n302#1:674\n306#1:676\n307#1:678\n341#1:680\n439#1:643\n448#1:646\n341#1:681\n517#1:653\n302#1:673\n306#1:675\n307#1:677\n519#1:682\n*E\n"})
public final class el {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f21709a = 48;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f21710b = 24;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f21711c = androidx.compose.ui.graphics.t5.a(0.5f, 0.0f);

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, androidx.compose.foundation.layout.qa> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f21712a = new a();

        a() {
        }

        @androidx.compose.runtime.q
        public final androidx.compose.foundation.layout.qa d(androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-511854661);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-511854661, i10, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:134)");
            }
            androidx.compose.foundation.layout.qa qaVarO = y2.f29020a.o(h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return qaVarO;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.qa invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$1", f = "ModalBottomSheet.kt", i = {}, l = {org.objectweb.asm.w.f117701m3}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21713a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f21714b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f21714b = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f21714b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21713a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f21714b;
                Float f10 = new Float(0.0f);
                this.f21713a = 1;
                if (androidx.compose.animation.core.c.i(cVar, f10, null, null, null, this, 14, null) == coroutineSingletons) {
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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$2", f = "ModalBottomSheet.kt", i = {}, l = {org.objectweb.asm.w.f117706n3}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ sx f21716b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(sx sxVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f21716b = sxVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f21716b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21715a;
            if (i10 == 0) {
                ResultKt.n(obj);
                sx sxVar = this.f21716b;
                this.f21715a = 1;
                if (sxVar.E(this) == coroutineSingletons) {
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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$3", f = "ModalBottomSheet.kt", i = {}, l = {org.objectweb.asm.w.f117716p3}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ sx f21718b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(sx sxVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f21718b = sxVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f21718b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21717a;
            if (i10 == 0) {
                ResultKt.n(obj);
                sx sxVar = this.f21718b;
                this.f21717a = 1;
                if (sxVar.B(this) == coroutineSingletons) {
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
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheet$4\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,557:1\n1282#2,6:558\n70#3:564\n67#3,9:565\n77#3:604\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:603\n347#5,9:580\n356#5,3:600\n4206#6,6:592\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheet$4\n*L\n186#1:558,6\n186#1:564\n186#1:565,9\n186#1:604\n186#1:574,6\n186#1:589,3\n186#1:598,2\n186#1:603\n186#1:580,9\n186#1:600,3\n186#1:592,6\n*E\n"})
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f21719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f21720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ sx f21721c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ nl f21722d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f21723e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f21724f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f21725g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f21726h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f21727i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f21728j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f21729k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f21730l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f21731m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ float f21732n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21733o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, androidx.compose.foundation.layout.qa> f21734p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f21735q;

        /* JADX WARN: Multi-variable type inference failed */
        e(long j10, Function0<Unit> function0, sx sxVar, nl nlVar, androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, kotlinx.coroutines.r0 r0Var, Function1<? super Float, Unit> function1, androidx.compose.ui.g0 g0Var, float f10, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j11, long j12, float f11, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function22, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f21719a = j10;
            this.f21720b = function0;
            this.f21721c = sxVar;
            this.f21722d = nlVar;
            this.f21723e = cVar;
            this.f21724f = r0Var;
            this.f21725g = function1;
            this.f21726h = g0Var;
            this.f21727i = f10;
            this.f21728j = z10;
            this.f21729k = j5Var;
            this.f21730l = j11;
            this.f21731m = j12;
            this.f21732n = f11;
            this.f21733o = function2;
            this.f21734p = function22;
            this.f21735q = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(androidx.compose.ui.semantics.k0 k0Var) {
            androidx.compose.ui.semantics.h0.m2(k0Var, true);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1010026864, i10, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:185)");
            }
            androidx.compose.ui.g0 g0VarR = androidx.compose.foundation.layout.ac.r(androidx.compose.foundation.layout.u9.f(androidx.compose.ui.g0.O, 0.0f, 1, null));
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new fl();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarR, false, (Function1) objR0, 1, null);
            long j10 = this.f21719a;
            Function0<Unit> function0 = this.f21720b;
            sx sxVar = this.f21721c;
            nl nlVar = this.f21722d;
            androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f21723e;
            kotlinx.coroutines.r0 r0Var = this.f21724f;
            Function1<Float, Unit> function1 = this.f21725g;
            androidx.compose.ui.g0 g0Var = this.f21726h;
            float f10 = this.f21727i;
            boolean z10 = this.f21728j;
            androidx.compose.ui.graphics.j5 j5Var = this.f21729k;
            long j11 = this.f21730l;
            long j12 = this.f21731m;
            float f11 = this.f21732n;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21733o;
            Function2<androidx.compose.runtime.h0, Integer, androidx.compose.foundation.layout.qa> function22 = this.f21734p;
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f21735q;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarF);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            androidx.compose.foundation.layout.i0 i0Var = androidx.compose.foundation.layout.i0.f10045a;
            el.K(j10, function0, sxVar.A() != ux.Hidden, nlVar.e(), h0Var, 0);
            el.v(i0Var, cVar, r0Var, function0, function1, g0Var, sxVar, f10, z10, j5Var, j11, j12, f11, function2, function22, function3, h0Var, (androidx.compose.animation.core.c.f6461o << 3) | 6, 0, 0);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$5$1", f = "ModalBottomSheet.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ sx f21737b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(sx sxVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f21737b = sxVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f21737b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21736a;
            if (i10 == 0) {
                ResultKt.n(obj);
                sx sxVar = this.f21737b;
                this.f21736a = 1;
                if (sxVar.L(this) == coroutineSingletons) {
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
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g implements Function2<androidx.compose.runtime.h0, Integer, androidx.compose.foundation.layout.qa> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f21738a = new g();

        g() {
        }

        @androidx.compose.runtime.q
        public final androidx.compose.foundation.layout.qa d(androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(69134487);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(69134487, i10, -1, "androidx.compose.material3.ModalBottomSheet.<anonymous> (ModalBottomSheet.kt:233)");
            }
            androidx.compose.foundation.layout.qa qaVarO = y2.f29020a.o(h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return qaVarO;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.qa invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$animateToDismiss$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {org.objectweb.asm.w.O2}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ sx f21740b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(sx sxVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f21740b = sxVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f21740b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21739a;
            if (i10 == 0) {
                ResultKt.n(obj);
                sx sxVar = this.f21740b;
                this.f21739a = 1;
                if (sxVar.B(this) == coroutineSingletons) {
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
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {org.objectweb.asm.w.Y2}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ sx f21742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f21743c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(sx sxVar, float f10, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f21742b = sxVar;
            this.f21743c = f10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f21742b, this.f21743c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f21741a;
            if (i10 == 0) {
                ResultKt.n(obj);
                sx sxVar = this.f21742b;
                float f10 = this.f21743c;
                this.f21741a = 1;
                if (sxVar.K(f10, this) == coroutineSingletons) {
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
            return ((i) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j implements Function2<androidx.compose.runtime.h0, Integer, androidx.compose.foundation.layout.qa> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f21744a = new j();

        j() {
        }

        @androidx.compose.runtime.q
        public final androidx.compose.foundation.layout.qa d(androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(1023699493);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1023699493, i10, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:270)");
            }
            androidx.compose.foundation.layout.qa qaVarO = y2.f29020a.o(h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return qaVarO;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.qa invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$4$1", f = "ModalBottomSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class k extends SuspendLambda implements Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f21745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ float f21746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1<Float, Unit> f21747c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(Function1<? super Float, Unit> function1, Continuation<? super k> continuation) {
            super(3, continuation);
            this.f21747c = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f21745a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            this.f21747c.invoke(new Float(this.f21746b));
            return Unit.f107790a;
        }

        public final Object j(kotlinx.coroutines.r0 r0Var, float f10, Continuation<? super Unit> continuation) {
            k kVar = new k(this.f21747c, continuation);
            kVar.f21746b = f10;
            return kVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(kotlinx.coroutines.r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
            return j(r0Var, f10.floatValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n*L\n1#1,557:1\n1282#2,6:558\n87#3:564\n84#3,9:565\n94#3:607\n79#4,6:574\n86#4,3:589\n89#4,2:598\n93#4:606\n347#5,9:580\n356#5:600\n357#5,2:604\n4206#6,6:592\n192#7:601\n195#7:602\n198#7:603\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7\n*L\n363#1:558,6\n360#1:564\n360#1:565,9\n360#1:607\n360#1:574,6\n360#1:589,3\n360#1:598,2\n360#1:606\n360#1:580,9\n360#1:600\n360#1:604,2\n360#1:592,6\n380#1:601\n381#1:602\n382#1:603\n*E\n"})
    static final class l implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, androidx.compose.foundation.layout.qa> f21748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f21749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ sx f21750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21751d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f21752e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f21753f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f21754g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f21755h;

        /* JADX INFO: compiled from: ModalBottomSheet.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7$2$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,557:1\n1282#2,6:558\n1282#2,6:564\n70#3:570\n67#3,9:571\n77#3:610\n79#4,6:580\n86#4,3:595\n89#4,2:604\n93#4:609\n347#5,9:586\n356#5,3:606\n4206#6,6:598\n*S KotlinDebug\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material3/ModalBottomSheetKt$ModalBottomSheetContent$7$2$1\n*L\n386#1:558,6\n393#1:564,6\n384#1:570\n384#1:571,9\n384#1:610\n384#1:580,6\n384#1:595,3\n384#1:604,2\n384#1:609\n384#1:586,9\n384#1:606,3\n384#1:598,6\n*E\n"})
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ sx f21756a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f21757b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f21758c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f21759d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ String f21760e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ String f21761f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ String f21762g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f21763h;

            /* JADX INFO: renamed from: androidx.compose.material3.el$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ModalBottomSheet.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$1", f = "ModalBottomSheet.kt", i = {}, l = {389}, m = "invokeSuspend", n = {}, s = {})
            static final class C0161a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f21764a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ sx f21765b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0161a(sx sxVar, Continuation<? super C0161a> continuation) {
                    super(2, continuation);
                    this.f21765b = sxVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0161a(this.f21765b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f21764a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        sx sxVar = this.f21765b;
                        this.f21764a = 1;
                        if (sxVar.o(this) == coroutineSingletons) {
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
                    return ((C0161a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: ModalBottomSheet.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$1$1$2", f = "ModalBottomSheet.kt", i = {}, l = {390}, m = "invokeSuspend", n = {}, s = {})
            static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f21766a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ sx f21767b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(sx sxVar, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f21767b = sxVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f21767b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f21766a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        sx sxVar = this.f21767b;
                        this.f21766a = 1;
                        if (sxVar.L(this) == coroutineSingletons) {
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
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$2$1$1$2$1", f = "ModalBottomSheet.kt", i = {}, l = {HttpStatus.SC_CONFLICT}, m = "invokeSuspend", n = {}, s = {})
            static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f21768a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ sx f21769b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(sx sxVar, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f21769b = sxVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f21769b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f21768a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        sx sxVar = this.f21769b;
                        this.f21768a = 1;
                        if (sxVar.o(this) == coroutineSingletons) {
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
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheetContent$7$2$1$2$1$1$3$1", f = "ModalBottomSheet.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {})
            static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f21770a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ sx f21771b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(sx sxVar, Continuation<? super d> continuation) {
                    super(2, continuation);
                    this.f21771b = sxVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new d(this.f21771b, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f21770a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        sx sxVar = this.f21771b;
                        this.f21770a = 1;
                        if (sxVar.E(this) == coroutineSingletons) {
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
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            public /* synthetic */ class e {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f21772a;

                static {
                    int[] iArr = new int[ux.values().length];
                    try {
                        iArr[ux.Expanded.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ux.PartiallyExpanded.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f21772a = iArr;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(sx sxVar, Function0<Unit> function0, kotlinx.coroutines.r0 r0Var, boolean z10, String str, String str2, String str3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
                this.f21756a = sxVar;
                this.f21757b = function0;
                this.f21758c = r0Var;
                this.f21759d = z10;
                this.f21760e = str;
                this.f21761f = str2;
                this.f21762g = str3;
                this.f21763h = function2;
            }

            public static boolean e(Function0 function0) {
                function0.invoke();
                return true;
            }

            public static /* synthetic */ boolean h(sx sxVar, kotlinx.coroutines.r0 r0Var) {
                z(sxVar, r0Var);
                return true;
            }

            public static /* synthetic */ boolean j(sx sxVar, kotlinx.coroutines.r0 r0Var, sx sxVar2) {
                w(sxVar, r0Var, sxVar2);
                return true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit n(sx sxVar, Function0 function0, kotlinx.coroutines.r0 r0Var) {
                int i10 = e.f21772a[sxVar.s().ordinal()];
                if (i10 == 1) {
                    function0.invoke();
                    Unit unit = Unit.f107790a;
                } else if (i10 != 2) {
                    kotlinx.coroutines.k.f(r0Var, null, null, new b(sxVar, null), 3, null);
                } else {
                    kotlinx.coroutines.k.f(r0Var, null, null, new C0161a(sxVar, null), 3, null);
                }
                return Unit.f107790a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit o(boolean z10, final sx sxVar, String str, String str2, String str3, final Function0 function0, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.semantics.k0 k0Var) {
                if (z10) {
                    androidx.compose.ui.semantics.h0.o(k0Var, str, new Function0() { // from class: androidx.compose.material3.jl
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            function0.invoke();
                            return Boolean.TRUE;
                        }
                    });
                    if (sxVar.s() == ux.PartiallyExpanded) {
                        androidx.compose.ui.semantics.h0.r(k0Var, str2, new Function0() { // from class: androidx.compose.material3.kl
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                el.l.a.j(sxVar, r0Var, sxVar);
                                return Boolean.TRUE;
                            }
                        });
                    } else if (sxVar.u()) {
                        androidx.compose.ui.semantics.h0.g(k0Var, str3, new Function0() { // from class: androidx.compose.material3.ll
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                el.l.a.h(sxVar, r0Var);
                                return Boolean.TRUE;
                            }
                        });
                    }
                }
                return Unit.f107790a;
            }

            private static final boolean q(Function0 function0) {
                function0.invoke();
                return true;
            }

            private static final boolean w(sx sxVar, kotlinx.coroutines.r0 r0Var, sx sxVar2) {
                if (!sxVar.q().x().invoke(ux.Expanded).booleanValue()) {
                    return true;
                }
                kotlinx.coroutines.k.f(r0Var, null, null, new c(sxVar2, null), 3, null);
                return true;
            }

            private static final boolean z(sx sxVar, kotlinx.coroutines.r0 r0Var) {
                if (!sxVar.q().x().invoke(ux.PartiallyExpanded).booleanValue()) {
                    return true;
                }
                kotlinx.coroutines.k.f(r0Var, null, null, new d(sxVar, null), 3, null);
                return true;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                l(h0Var, num.intValue());
                return Unit.f107790a;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void l(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(2000500644, i10, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous>.<anonymous>.<anonymous> (ModalBottomSheet.kt:383)");
                }
                g0.a aVar = androidx.compose.ui.g0.O;
                boolean zM = h0Var.M(this.f21756a) | h0Var.M(this.f21757b) | h0Var.t0(this.f21758c);
                final sx sxVar = this.f21756a;
                final Function0<Unit> function0 = this.f21757b;
                final kotlinx.coroutines.r0 r0Var = this.f21758c;
                Object objR0 = h0Var.r0();
                if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new Function0() { // from class: androidx.compose.material3.hl
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return el.l.a.n(sxVar, function0, r0Var);
                        }
                    };
                    h0Var.h0(objR0);
                }
                androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.a2.q(aVar, false, null, null, (Function0) objR0, 7, null);
                boolean zP = h0Var.P(this.f21759d) | h0Var.M(this.f21756a) | h0Var.M(this.f21760e) | h0Var.M(this.f21757b) | h0Var.M(this.f21761f) | h0Var.t0(this.f21758c) | h0Var.M(this.f21762g);
                final boolean z10 = this.f21759d;
                final sx sxVar2 = this.f21756a;
                final String str = this.f21760e;
                final String str2 = this.f21761f;
                final String str3 = this.f21762g;
                final Function0<Unit> function02 = this.f21757b;
                final kotlinx.coroutines.r0 r0Var2 = this.f21758c;
                Object objR02 = h0Var.r0();
                if (zP || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    Function1 function1 = new Function1() { // from class: androidx.compose.material3.il
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return el.l.a.o(z10, sxVar2, str, str2, str3, function02, r0Var2, (androidx.compose.ui.semantics.k0) obj);
                        }
                    };
                    h0Var.h0(function1);
                    objR02 = function1;
                }
                androidx.compose.ui.g0 g0VarE = androidx.compose.ui.semantics.y.e(g0VarQ, true, (Function1) objR02);
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21763h;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU = h0Var.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarE);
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
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
                }
                if (androidx.compose.material.sb.a(function2, h0Var, androidx.compose.material.j.a(aVar2, h0Var, g0VarN, 0))) {
                    androidx.compose.runtime.j0.P();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        l(Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function2, androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, sx sxVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function0<Unit> function0, kotlinx.coroutines.r0 r0Var, boolean z10) {
            this.f21748a = function2;
            this.f21749b = cVar;
            this.f21750c = sxVar;
            this.f21751d = function22;
            this.f21752e = function3;
            this.f21753f = function0;
            this.f21754g = r0Var;
            this.f21755h = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(androidx.compose.animation.core.c cVar, androidx.compose.ui.graphics.j3 j3Var) {
            float fFloatValue = ((Number) cVar.v()).floatValue();
            float fU = el.U(j3Var, fFloatValue);
            float fV = el.V(j3Var, fFloatValue);
            j3Var.D(fV == 0.0f ? 1.0f : fU / fV);
            j3Var.D2(el.f21711c);
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(728743275, i10, -1, "androidx.compose.material3.ModalBottomSheetContent.<anonymous> (ModalBottomSheet.kt:359)");
            }
            androidx.compose.ui.g0 g0VarE = androidx.compose.foundation.layout.nb.e(androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), this.f21748a.invoke(h0Var, 0));
            boolean zT0 = h0Var.t0(this.f21749b);
            final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f21749b;
            Object objR0 = h0Var.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.gl
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return el.l.h(cVar, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarZ = k3.z(androidx.compose.ui.graphics.i3.c(g0VarE, (Function1) objR0), this.f21750c);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f21751d;
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f21752e;
            sx sxVar = this.f21750c;
            Function0<Unit> function0 = this.f21753f;
            kotlinx.coroutines.r0 r0Var = this.f21754g;
            boolean z10 = this.f21755h;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarZ);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            androidx.compose.foundation.layout.u0 u0Var = androidx.compose.foundation.layout.u0.f10483a;
            if (function2 != null) {
                h0Var.N(1352934765);
                jx.g(u0Var, androidx.compose.runtime.internal.a0.e(2000500644, true, new a(sxVar, function0, r0Var, z10, androidx.compose.material3.internal.m3.b(qs.b.f26517b, h0Var, 0), androidx.compose.material3.internal.m3.b(qs.b.f26521d, h0Var, 0), androidx.compose.material3.internal.m3.b(qs.b.f26515a, h0Var, 0), function2), h0Var, 54), h0Var, 54);
                h0Var.J();
            } else {
                h0Var.N(1356009965);
                h0Var.J();
            }
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, u0Var, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class m implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f21773a;

        m(Function0<Unit> function0) {
            this.f21773a = function0;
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
            final Function0<Unit> function0 = this.f21773a;
            Object objO = androidx.compose.foundation.gestures.j5.o(n0Var, null, null, null, new Function1() { // from class: androidx.compose.material3.ml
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
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21774a;

        static {
            int[] iArr = new int[ux.values().length];
            try {
                iArr[ux.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ux.PartiallyExpanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ux.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21774a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(androidx.compose.foundation.layout.h0 h0Var, androidx.compose.animation.core.c cVar, kotlinx.coroutines.r0 r0Var, Function0 function0, Function1 function1, androidx.compose.ui.g0 g0Var, sx sxVar, float f10, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f11, Function2 function2, Function2 function22, Function3 function3, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var2, int i13) {
        v(h0Var, cVar, r0Var, function0, function1, g0Var, sxVar, f10, z10, j5Var, j10, j11, f11, function2, function22, function3, h0Var2, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(sx sxVar, androidx.compose.animation.core.z0 z0Var, androidx.compose.animation.core.z0 z0Var2, androidx.compose.animation.core.z0 z0Var3) {
        sxVar.J(z0Var);
        sxVar.I(z0Var2);
        sxVar.G(z0Var3);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(sx sxVar, kotlinx.coroutines.r0 r0Var, androidx.compose.animation.core.c cVar, final Function0 function0) {
        if (sxVar.s() == ux.Expanded && sxVar.u()) {
            kotlinx.coroutines.k.f(r0Var, null, null, new b(cVar, null), 3, null);
            kotlinx.coroutines.k.f(r0Var, null, null, new c(sxVar, null), 3, null);
        } else {
            kotlinx.coroutines.k.f(r0Var, null, null, new d(sxVar, null), 3, null).A(new Function1() { // from class: androidx.compose.material3.pk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return el.o(function0, (Throwable) obj);
                }
            });
        }
        return Unit.f107790a;
    }

    private static final Unit D(Function0 function0, Throwable th) {
        function0.invoke();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(Function0 function0, androidx.compose.ui.g0 g0Var, sx sxVar, float f10, boolean z10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f11, long j12, Function2 function2, Function2 function22, nl nlVar, Function3 function3, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        t(function0, g0Var, sxVar, f10, z10, j5Var, j10, j11, f11, j12, function2, function22, nlVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(final sx sxVar, kotlinx.coroutines.r0 r0Var, final Function0 function0) {
        if (sxVar.q().x().invoke(ux.Hidden).booleanValue()) {
            kotlinx.coroutines.k.f(r0Var, null, null, new h(sxVar, null), 3, null).A(new Function1() { // from class: androidx.compose.material3.lk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return el.G(sxVar, function0, (Throwable) obj);
                }
            });
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(sx sxVar, Function0 function0, Throwable th) {
        if (!sxVar.D()) {
            function0.invoke();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(kotlinx.coroutines.r0 r0Var, final sx sxVar, final Function0 function0, float f10) {
        kotlinx.coroutines.k.f(r0Var, null, null, new i(sxVar, f10, null), 3, null).A(new Function1() { // from class: androidx.compose.material3.qk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return el.I(sxVar, function0, (Throwable) obj);
            }
        });
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(sx sxVar, Function0 function0, Throwable th) {
        if (!sxVar.D()) {
            function0.invoke();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(Function0 function0, androidx.compose.ui.g0 g0Var, sx sxVar, float f10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f11, long j12, Function2 function2, Function2 function22, nl nlVar, Function3 function3, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        u(function0, g0Var, sxVar, f10, j5Var, j10, j11, f11, j12, function2, function22, nlVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void K(final long j10, final Function0<Unit> function0, final boolean z10, final boolean z11, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        int i12;
        androidx.compose.ui.g0 g0VarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-391613911);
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
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.P(z11) ? 2048 : 1024;
        }
        if (h0VarA0.r((i11 & 1171) != 1170, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-391613911, i11, -1, "androidx.compose.material3.Scrim (ModalBottomSheet.kt:514)");
            }
            if (j10 != 16) {
                h0VarA0.N(-1438582326);
                int i13 = i11;
                final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, jm.b(c0.h1.DefaultEffects, h0VarA0, 6), 0.0f, null, null, h0VarA0, 0, 28);
                final String strB = androidx.compose.material3.internal.m3.b(i0.c.f33539c, h0VarA0, 0);
                if (z11) {
                    h0VarA0.N(-1438283579);
                    g0.a aVar = androidx.compose.ui.g0.O;
                    int i14 = i13 & org.objectweb.asm.w.Y1;
                    boolean z12 = i14 == 32;
                    Object objR0 = h0VarA0.r0();
                    if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new m(function0);
                        h0VarA0.h0(objR0);
                    }
                    androidx.compose.ui.g0 g0VarE2 = androidx.compose.ui.input.pointer.a1.e(aVar, function0, (PointerInputEventHandler) objR0);
                    boolean zM = h0VarA0.M(strB) | (i14 == 32);
                    Object objR02 = h0VarA0.r0();
                    if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR02 = new Function1() { // from class: androidx.compose.material3.zk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return el.M(strB, function0, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0VarA0.h0(objR02);
                    }
                    i12 = 1;
                    g0VarE = androidx.compose.ui.semantics.y.e(g0VarE2, true, (Function1) objR02);
                    h0VarA0.J();
                } else {
                    i12 = 1;
                    h0VarA0.N(-1437857391);
                    h0VarA0.J();
                    g0VarE = androidx.compose.ui.g0.O;
                }
                androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.u9.f(androidx.compose.ui.g0.O, 0.0f, i12, null).w3(g0VarE);
                int i15 = (h0VarA0.M(d9VarF) ? 1 : 0) | ((i13 & 14) == 4 ? i12 : 0);
                Object objR03 = h0VarA0.r0();
                if (i15 != 0 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR03 = new Function1() { // from class: androidx.compose.material3.al
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return el.O(j10, d9VarF, (androidx.compose.ui.graphics.drawscope.f) obj);
                        }
                    };
                    h0VarA0.h0(objR03);
                }
                androidx.compose.foundation.q1.e(g0VarW3, (Function1) objR03, h0VarA0, 0);
                h0VarA0.J();
            } else {
                h0VarA0.N(-1437676103);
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.bl
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return el.P(j10, function0, z10, z11, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float L(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(String str, final Function0 function0, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.n2(k0Var, 1.0f);
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        androidx.compose.ui.semantics.h0.W0(k0Var, null, new Function0() { // from class: androidx.compose.material3.yk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                el.s(function0);
                return Boolean.TRUE;
            }
        }, 1, null);
        return Unit.f107790a;
    }

    private static final boolean N(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(long j10, androidx.compose.runtime.d9 d9Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.drawscope.f.e5(fVar, j10, 0L, 0L, RangesKt.H(L(d9Var), 0.0f, 1.0f), null, null, 0, org.objectweb.asm.w.f117660e2, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(long j10, Function0 function0, boolean z10, boolean z11, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        K(j10, function0, z10, z11, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float U(androidx.compose.ui.graphics.j3 j3Var, float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3Var.e() >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (androidx.compose.ui.util.f.r(0.0f, Math.min(j3Var.va(f21709a), fIntBitsToFloat), f10) / fIntBitsToFloat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float V(androidx.compose.ui.graphics.j3 j3Var, float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3Var.e() & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (androidx.compose.ui.util.f.r(0.0f, Math.min(j3Var.va(f21710b), fIntBitsToFloat), f10) / fIntBitsToFloat);
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public static final sx W(boolean z10, @qd.m Function1<? super ux, Boolean> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new xk();
                h0Var.h0(objR0);
            }
            function1 = (Function1) objR0;
        }
        Function1<? super ux, Boolean> function12 = function1;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-778250030, i10, -1, "androidx.compose.material3.rememberModalBottomSheetState (ModalBottomSheet.kt:502)");
        }
        sx sxVarK = jx.k(z11, function12, ux.Hidden, false, 0.0f, 0.0f, h0Var, (i10 & 14) | androidx.media3.exoplayer.i5.R0 | (i10 & org.objectweb.asm.w.Y1), 56);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return sxVarK;
    }

    private static final boolean X(ux uxVar) {
        return true;
    }

    public static /* synthetic */ boolean g(ux uxVar) {
        return true;
    }

    public static Unit o(Function0 function0, Throwable th) {
        function0.invoke();
        return Unit.f107790a;
    }

    public static boolean s(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0114  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(@qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m sx sxVar, float f10, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f11, long j12, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function22, @qd.m nl nlVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        final sx sxVarW;
        int i14;
        float f12;
        int i15;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5VarH;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        androidx.compose.runtime.h0 h0Var2;
        final long j13;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final nl nlVar2;
        final float f13;
        final boolean z12;
        final androidx.compose.ui.g0 g0Var3;
        final sx sxVar2;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j14;
        final float f14;
        final long j15;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function24;
        androidx.compose.runtime.o7 o7VarC0;
        long jF;
        long jG;
        long jK;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function25;
        float f15;
        nl nlVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function26;
        float f16;
        long j16;
        boolean z13;
        androidx.compose.ui.g0 g0Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        androidx.compose.ui.graphics.j5 j5Var3;
        long j17;
        long j18;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1904798512);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i23 = i12 & 2;
        if (i23 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    sxVarW = sxVar;
                    int i24 = h0VarA0.M(sxVarW) ? 256 : 128;
                    i13 |= i24;
                } else {
                    sxVarW = sxVar;
                }
                i13 |= i24;
            } else {
                sxVarW = sxVar;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    f12 = f10;
                    i13 |= h0VarA0.R(f12) ? 2048 : 1024;
                }
                i15 = i12 & 16;
                if (i15 != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        z11 = z10;
                        i13 |= h0VarA0.P(z11) ? 16384 : 8192;
                    }
                    if ((i10 & n.c.f61245m) != 0) {
                        j5VarH = j5Var;
                        i13 |= ((i12 & 32) == 0 && h0VarA0.M(j5VarH)) ? 131072 : 65536;
                    } else {
                        j5VarH = j5Var;
                    }
                    if ((i10 & 1572864) == 0) {
                        i13 |= ((i12 & 64) == 0 && h0VarA0.U(j10)) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) != 0) {
                        i16 = i13 | (((i12 & 128) == 0 && h0VarA0.U(j11)) ? 8388608 : 4194304);
                    } else {
                        i16 = i13;
                    }
                    i17 = i12 & 256;
                    if (i17 == 0) {
                        i16 |= 100663296;
                    } else if ((i10 & 100663296) == 0) {
                        i16 |= h0VarA0.R(f11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((i10 & 805306368) == 0) {
                        i16 |= ((i12 & 512) == 0 && h0VarA0.U(j12)) ? 536870912 : 268435456;
                    }
                    i18 = i12 & 1024;
                    if (i18 == 0) {
                        i20 = i11 | 6;
                        i19 = i18;
                    } else if ((i11 & 6) == 0) {
                        i19 = i18;
                        i20 = i11 | (h0VarA0.t0(function2) ? 4 : 2);
                    } else {
                        i19 = i18;
                        i20 = i11;
                    }
                    if ((i11 & 48) == 0) {
                        i20 |= ((i12 & 2048) == 0 && h0VarA0.t0(function22)) ? 32 : 16;
                    }
                    int i25 = i20;
                    i21 = i12 & 4096;
                    if (i21 == 0) {
                        i22 = i25 | androidx.media3.exoplayer.i5.R0;
                    } else {
                        int i26 = i25;
                        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                            i26 |= h0VarA0.M(nlVar) ? 256 : 128;
                        }
                        i22 = i26;
                    }
                    if ((i12 & 8192) != 0) {
                        if ((i11 & 3072) == 0) {
                            i22 |= h0VarA0.t0(function3) ? 2048 : 1024;
                        }
                        boolean z14 = false;
                        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i22 & 1171) == 1170) ? false : true, i16 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i23 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if ((i12 & 4) != 0) {
                                    i16 &= -897;
                                    sxVarW = W(false, null, h0VarA0, 0, 3);
                                }
                                float fL = i14 != 0 ? y2.f29020a.l() : f12;
                                if (i15 != 0) {
                                    z11 = true;
                                }
                                if ((i12 & 32) != 0) {
                                    i16 &= -458753;
                                    j5VarH = y2.f29020a.h(h0VarA0, 6);
                                }
                                if ((i12 & 64) != 0) {
                                    jF = y2.f29020a.f(h0VarA0, 6);
                                    i16 &= -3670017;
                                } else {
                                    jF = j10;
                                }
                                if ((i12 & 128) != 0) {
                                    jG = r6.g(jF, h0VarA0, (i16 >> 18) & 14);
                                    i16 &= -29360129;
                                } else {
                                    jG = j11;
                                }
                                float f17 = i17 != 0 ? 0 : f11;
                                if ((i12 & 512) != 0) {
                                    jK = y2.f29020a.k(h0VarA0, 6);
                                    i16 &= -1879048193;
                                } else {
                                    jK = j12;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2B = i19 != 0 ? v6.f28141a.b() : function2;
                                if ((i12 & 2048) != 0) {
                                    function25 = a.f21712a;
                                    i22 &= -113;
                                } else {
                                    function25 = function22;
                                }
                                int i27 = i22;
                                if (i21 != 0) {
                                    f15 = fL;
                                    nlVar3 = new nl(z14, z14, 3, (DefaultConstructorMarker) null);
                                    function26 = function25;
                                    f16 = f17;
                                    j16 = jF;
                                    z13 = z11;
                                    g0Var4 = g0Var2;
                                    function27 = function2B;
                                    j5Var3 = j5VarH;
                                    j17 = jG;
                                    i22 = i27;
                                } else {
                                    f15 = fL;
                                    nlVar3 = nlVar;
                                    function26 = function25;
                                    f16 = f17;
                                    j16 = jF;
                                    z13 = z11;
                                    g0Var4 = g0Var2;
                                    function27 = function2B;
                                    j5Var3 = j5VarH;
                                    j17 = jG;
                                }
                                j18 = jK;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i16 &= -897;
                                }
                                if ((i12 & 32) != 0) {
                                    i16 &= -458753;
                                }
                                if ((i12 & 64) != 0) {
                                    i16 &= -3670017;
                                }
                                if ((i12 & 128) != 0) {
                                    i16 &= -29360129;
                                }
                                if ((i12 & 512) != 0) {
                                    i16 &= -1879048193;
                                }
                                if ((i12 & 2048) != 0) {
                                    i22 &= -113;
                                }
                                j16 = j10;
                                j17 = j11;
                                f16 = f11;
                                j18 = j12;
                                function27 = function2;
                                function26 = function22;
                                nlVar3 = nlVar;
                                f15 = f12;
                                z13 = z11;
                                g0Var4 = g0Var2;
                                j5Var3 = j5VarH;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1904798512, i16, i22, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:137)");
                            }
                            c0.h1 h1Var = c0.h1.DefaultSpatial;
                            final androidx.compose.animation.core.z0 z0VarB = jm.b(h1Var, h0VarA0, 6);
                            final androidx.compose.animation.core.z0 z0VarB2 = jm.b(h1Var, h0VarA0, 6);
                            final androidx.compose.animation.core.z0 z0VarB3 = jm.b(c0.h1.FastEffects, h0VarA0, 6);
                            int i28 = (i16 & 896) ^ androidx.media3.exoplayer.i5.R0;
                            boolean zT0 = ((i28 > 256 && h0VarA0.M(sxVarW)) || (i16 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.t0(z0VarB2) | h0VarA0.t0(z0VarB3) | h0VarA0.t0(z0VarB);
                            Object objR0 = h0VarA0.r0();
                            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new Function0() { // from class: androidx.compose.material3.cl
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return el.B(sxVarW, z0VarB2, z0VarB3, z0VarB);
                                    }
                                };
                                h0VarA0.h0(objR0);
                            }
                            androidx.compose.runtime.y1.m((Function0) objR0, h0VarA0, 0);
                            Object objR02 = h0VarA0.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR02 == aVar.a()) {
                                objR02 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                                h0VarA0.h0(objR02);
                            }
                            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR02;
                            int i29 = i16 & 14;
                            boolean zT02 = ((i28 > 256 && h0VarA0.M(sxVarW)) || (i16 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.t0(r0Var) | (i29 == 4);
                            Object objR03 = h0VarA0.r0();
                            if (zT02 || objR03 == aVar.a()) {
                                objR03 = new Function0() { // from class: androidx.compose.material3.dl
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return el.F(sxVarW, r0Var, function0);
                                    }
                                };
                                h0VarA0.h0(objR03);
                            }
                            Function0 function02 = (Function0) objR03;
                            boolean zT03 = h0VarA0.t0(r0Var) | ((i28 > 256 && h0VarA0.M(sxVarW)) || (i16 & androidx.media3.exoplayer.i5.R0) == 256) | (i29 == 4);
                            Object objR04 = h0VarA0.r0();
                            if (zT03 || objR04 == aVar.a()) {
                                objR04 = new Function1() { // from class: androidx.compose.material3.mk
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return el.H(r0Var, sxVarW, function0, ((Float) obj).floatValue());
                                    }
                                };
                                h0VarA0.h0(objR04);
                            }
                            Function1 function1 = (Function1) objR04;
                            Object objR05 = h0VarA0.r0();
                            if (objR05 == aVar.a()) {
                                objR05 = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);
                                h0VarA0.h0(objR05);
                            }
                            final androidx.compose.animation.core.c cVar = (androidx.compose.animation.core.c) objR05;
                            boolean zT04 = (i29 == 4) | ((i28 > 256 && h0VarA0.M(sxVarW)) || (i16 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.t0(r0Var) | h0VarA0.t0(cVar);
                            Object objR06 = h0VarA0.r0();
                            if (zT04 || objR06 == aVar.a()) {
                                objR06 = new Function0() { // from class: androidx.compose.material3.nk
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return el.C(sxVarW, r0Var, cVar, function0);
                                    }
                                };
                                h0VarA0.h0(objR06);
                            }
                            boolean z15 = true;
                            tl.g((Function0) objR06, j17, nlVar3, cVar, androidx.compose.runtime.internal.a0.e(1010026864, true, new e(j18, function02, sxVarW, nlVar3, cVar, r0Var, function1, g0Var4, f15, z13, j5Var3, j16, j17, f16, function27, function26, function3), h0VarA0, 54), h0VarA0, (i22 & 896) | ((i16 >> 18) & org.objectweb.asm.w.Y1) | 24576 | (androidx.compose.animation.core.c.f6461o << 9));
                            h0Var2 = h0VarA0;
                            if (sxVarW.t()) {
                                h0Var2.N(748459762);
                                if ((i28 <= 256 || !h0Var2.M(sxVarW)) && (i16 & androidx.media3.exoplayer.i5.R0) != 256) {
                                    z15 = false;
                                }
                                Object objR07 = h0Var2.r0();
                                if (z15 || objR07 == aVar.a()) {
                                    objR07 = new f(sxVarW, null);
                                    h0Var2.h0(objR07);
                                }
                                androidx.compose.runtime.y1.i(sxVarW, (Function2) objR07, h0Var2, (i16 >> 6) & 14);
                                h0Var2.J();
                            } else {
                                h0Var2.N(748521266);
                                h0Var2.J();
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            sxVar2 = sxVarW;
                            j15 = j18;
                            nlVar2 = nlVar3;
                            g0Var3 = g0Var4;
                            f13 = f15;
                            z12 = z13;
                            j5Var2 = j5Var3;
                            j13 = j16;
                            j14 = j17;
                            f14 = f16;
                            function23 = function27;
                            function24 = function26;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            j13 = j10;
                            function23 = function2;
                            nlVar2 = nlVar;
                            f13 = f12;
                            z12 = z11;
                            g0Var3 = g0Var2;
                            sxVar2 = sxVarW;
                            j5Var2 = j5VarH;
                            j14 = j11;
                            f14 = f11;
                            j15 = j12;
                            function24 = function22;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ok
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return el.E(function0, g0Var3, sxVar2, f13, z12, j5Var2, j13, j14, f14, j15, function23, function24, nlVar2, function3, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i22 |= 3072;
                    boolean z142 = false;
                    if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i22 & 1171) == 1170) ? false : true, i16 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z11 = z10;
                if ((i10 & n.c.f61245m) != 0) {
                }
                if ((i10 & 1572864) == 0) {
                }
                if ((i10 & 12582912) != 0) {
                }
                i17 = i12 & 256;
                if (i17 == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                i18 = i12 & 1024;
                if (i18 == 0) {
                }
                if ((i11 & 48) == 0) {
                }
                int i252 = i20;
                i21 = i12 & 4096;
                if (i21 == 0) {
                }
                if ((i12 & 8192) != 0) {
                }
                boolean z1422 = false;
                if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i22 & 1171) == 1170) ? false : true, i16 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            f12 = f10;
            i15 = i12 & 16;
            if (i15 != 0) {
            }
            z11 = z10;
            if ((i10 & n.c.f61245m) != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) != 0) {
            }
            i17 = i12 & 256;
            if (i17 == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            i18 = i12 & 1024;
            if (i18 == 0) {
            }
            if ((i11 & 48) == 0) {
            }
            int i2522 = i20;
            i21 = i12 & 4096;
            if (i21 == 0) {
            }
            if ((i12 & 8192) != 0) {
            }
            boolean z14222 = false;
            if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i22 & 1171) == 1170) ? false : true, i16 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        f12 = f10;
        i15 = i12 & 16;
        if (i15 != 0) {
        }
        z11 = z10;
        if ((i10 & n.c.f61245m) != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        i17 = i12 & 256;
        if (i17 == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        i18 = i12 & 1024;
        if (i18 == 0) {
        }
        if ((i11 & 48) == 0) {
        }
        int i25222 = i20;
        i21 = i12 & 4096;
        if (i21 == 0) {
        }
        if ((i12 & 8192) != 0) {
        }
        boolean z142222 = false;
        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i22 & 1171) == 1170) ? false : true, i16 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0113  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @af
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for Binary compatibility. Use overload with sheetGesturesEnabled param.")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void u(final Function0 function0, androidx.compose.ui.g0 g0Var, sx sxVar, float f10, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f11, long j12, Function2 function2, Function2 function22, nl nlVar, final Function3 function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        sx sxVarW;
        int i14;
        androidx.compose.ui.graphics.j5 j5VarH;
        long j13;
        long jG;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        androidx.compose.runtime.h0 h0Var2;
        final float f12;
        nl nlVarA;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j14;
        final sx sxVar2;
        final long j15;
        final float f13;
        long j16;
        final Function2 function23;
        final Function2 function24;
        androidx.compose.runtime.o7 o7VarC0;
        long jF;
        long jK;
        Function2 function25;
        androidx.compose.ui.graphics.j5 j5Var3;
        float f14;
        char c10;
        Function2 function26;
        Function2 function27;
        sx sxVar3;
        float f15;
        androidx.compose.ui.g0 g0Var3;
        long j17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(953901324);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function0) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i22 = i12 & 2;
        if (i22 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i12 & 4) == 0) {
                    sxVarW = sxVar;
                    int i23 = h0VarA0.M(sxVarW) ? 256 : 128;
                    i13 |= i23;
                } else {
                    sxVarW = sxVar;
                }
                i13 |= i23;
            } else {
                sxVarW = sxVar;
            }
            i14 = i12 & 8;
            if (i14 == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.R(f10) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i12 & 16) == 0) {
                        j5VarH = j5Var;
                        int i24 = h0VarA0.M(j5VarH) ? 16384 : 8192;
                        i13 |= i24;
                    } else {
                        j5VarH = j5Var;
                    }
                    i13 |= i24;
                } else {
                    j5VarH = j5Var;
                }
                if ((i10 & n.c.f61245m) == 0) {
                    j13 = j10;
                    i13 |= ((i12 & 32) == 0 && h0VarA0.U(j13)) ? 131072 : 65536;
                } else {
                    j13 = j10;
                }
                if ((i10 & 1572864) == 0) {
                    jG = j11;
                    i13 |= ((i12 & 64) == 0 && h0VarA0.U(jG)) ? 1048576 : 524288;
                } else {
                    jG = j11;
                }
                i15 = i12 & 128;
                if (i15 != 0) {
                    i13 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    i13 |= h0VarA0.R(f11) ? 8388608 : 4194304;
                }
                if ((i10 & 100663296) == 0) {
                    i13 |= ((i12 & 256) == 0 && h0VarA0.U(j12)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                i16 = i12 & 512;
                if (i16 != 0) {
                    i13 |= 805306368;
                } else {
                    if ((i10 & 805306368) == 0) {
                        i17 = i16;
                        i13 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
                    }
                    if ((i11 & 6) != 0) {
                        i18 = i11 | (((i12 & 1024) == 0 && h0VarA0.t0(function22)) ? 4 : 2);
                    } else {
                        i18 = i11;
                    }
                    i19 = i12 & 2048;
                    if (i19 == 0) {
                        i18 |= 48;
                        i20 = i19;
                    } else if ((i11 & 48) == 0) {
                        i20 = i19;
                        i18 |= h0VarA0.M(nlVar) ? 32 : 16;
                    } else {
                        i20 = i19;
                    }
                    i21 = i18;
                    if ((i12 & 4096) != 0) {
                        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                            i21 |= h0VarA0.t0(function3) ? 256 : 128;
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i22 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                    sxVarW = W(false, null, h0VarA0, 0, 3);
                                }
                                float fL = i14 != 0 ? y2.f29020a.l() : f10;
                                if ((i12 & 16) != 0) {
                                    j5VarH = y2.f29020a.h(h0VarA0, 6);
                                    i13 &= -57345;
                                }
                                if ((i12 & 32) != 0) {
                                    jF = y2.f29020a.f(h0VarA0, 6);
                                    i13 &= -458753;
                                } else {
                                    jF = j13;
                                }
                                if ((i12 & 64) != 0) {
                                    jG = r6.g(jF, h0VarA0, (i13 >> 15) & 14);
                                    i13 &= -3670017;
                                }
                                float f16 = i15 != 0 ? 0 : f11;
                                if ((i12 & 256) != 0) {
                                    jK = y2.f29020a.k(h0VarA0, 6);
                                    i13 &= -234881025;
                                } else {
                                    jK = j12;
                                }
                                Function2 function2A = i17 != 0 ? v6.f28141a.a() : function2;
                                if ((i12 & 1024) != 0) {
                                    function25 = g.f21738a;
                                    i21 &= -15;
                                } else {
                                    function25 = function22;
                                }
                                nlVarA = i20 != 0 ? gk.f22241a.a() : nlVar;
                                j13 = jF;
                                j5Var3 = j5VarH;
                                f14 = fL;
                                c10 = 3;
                                long j18 = jK;
                                function26 = function2A;
                                function27 = function25;
                                sxVar3 = sxVarW;
                                long j19 = jG;
                                f15 = f16;
                                g0Var3 = g0Var2;
                                j17 = j19;
                                j16 = j18;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 4) != 0) {
                                    i13 &= -897;
                                }
                                if ((i12 & 16) != 0) {
                                    i13 &= -57345;
                                }
                                if ((i12 & 32) != 0) {
                                    i13 &= -458753;
                                }
                                if ((i12 & 64) != 0) {
                                    i13 &= -3670017;
                                }
                                if ((i12 & 256) != 0) {
                                    i13 &= -234881025;
                                }
                                if ((i12 & 1024) != 0) {
                                    i21 &= -15;
                                }
                                function26 = function2;
                                function27 = function22;
                                nlVarA = nlVar;
                                c10 = 3;
                                j5Var3 = j5VarH;
                                g0Var3 = g0Var2;
                                sxVar3 = sxVarW;
                                j17 = jG;
                                f14 = f10;
                                f15 = f11;
                                j16 = j12;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(953901324, i13, i21, "androidx.compose.material3.ModalBottomSheet (ModalBottomSheet.kt:237)");
                            }
                            int i25 = i13 << 3;
                            int i26 = i21 << 3;
                            h0Var2 = h0VarA0;
                            t(function0, g0Var3, sxVar3, f14, true, j5Var3, j13, j17, f15, j16, function26, function27, nlVarA, function3, h0Var2, (i13 & 14) | 24576 | (i13 & org.objectweb.asm.w.Y1) | (i13 & 896) | (i13 & 7168) | (i25 & org.objectweb.asm.w.f117652d) | (i25 & 3670016) | (i25 & 29360128) | (i25 & 234881024) | (i25 & androidx.media3.common.z.J), ((i13 >> 27) & 14) | (i26 & org.objectweb.asm.w.Y1) | (i26 & 896) | (i26 & 7168), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            long j20 = j17;
                            g0Var2 = g0Var3;
                            j5Var2 = j5Var3;
                            j15 = j20;
                            sxVar2 = sxVar3;
                            f12 = f14;
                            j14 = j13;
                            f13 = f15;
                            function23 = function26;
                            function24 = function27;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            f12 = f10;
                            nlVarA = nlVar;
                            j5Var2 = j5VarH;
                            j14 = j13;
                            sxVar2 = sxVarW;
                            j15 = jG;
                            f13 = f11;
                            j16 = j12;
                            function23 = function2;
                            function24 = function22;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            final nl nlVar2 = nlVarA;
                            final androidx.compose.ui.g0 g0Var4 = g0Var2;
                            final long j21 = j16;
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.wk
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return el.J(function0, g0Var4, sxVar2, f12, j5Var2, j14, j15, f13, j21, function23, function24, nlVar2, function3, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i21 |= androidx.media3.exoplayer.i5.R0;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i17 = i16;
                if ((i11 & 6) != 0) {
                }
                i19 = i12 & 2048;
                if (i19 == 0) {
                }
                i21 = i18;
                if ((i12 & 4096) != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            if ((i10 & 24576) == 0) {
            }
            if ((i10 & n.c.f61245m) == 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            i15 = i12 & 128;
            if (i15 != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i16 = i12 & 512;
            if (i16 != 0) {
            }
            i17 = i16;
            if ((i11 & 6) != 0) {
            }
            i19 = i12 & 2048;
            if (i19 == 0) {
            }
            i21 = i18;
            if ((i12 & 4096) != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i14 = i12 & 8;
        if (i14 == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if ((i10 & n.c.f61245m) == 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        i15 = i12 & 128;
        if (i15 != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i16 = i12 & 512;
        if (i16 != 0) {
        }
        i17 = i16;
        if ((i11 & 6) != 0) {
        }
        i19 = i12 & 2048;
        if (i19 == 0) {
        }
        i21 = i18;
        if ((i12 & 4096) != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & org.objectweb.asm.w.H2) == 146) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0109  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v(@qd.l final androidx.compose.foundation.layout.h0 h0Var, @qd.l final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, @qd.l final kotlinx.coroutines.r0 r0Var, @qd.l final Function0<Unit> function0, @qd.l final Function1<? super Float, Unit> function1, @qd.m androidx.compose.ui.g0 g0Var, @qd.m sx sxVar, float f10, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function22, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var2, final int i10, final int i11, final int i12) {
        int i13;
        kotlinx.coroutines.r0 r0Var2;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        final sx sxVarW;
        int i15;
        float fL;
        int i16;
        int i17;
        int i18;
        long j12;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        final boolean z11;
        final long j13;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final float f12;
        final sx sxVar2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.h0 h0Var3;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j14;
        final float f13;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function24;
        androidx.compose.runtime.o7 o7VarC0;
        int i24;
        boolean z12;
        int i25;
        androidx.compose.ui.graphics.j5 j5VarH;
        long jF;
        long jG;
        int i26;
        float f14;
        androidx.compose.ui.g0 g0Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function25;
        long j15;
        androidx.compose.ui.graphics.j5 j5Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        int i27;
        long j16;
        float f15;
        androidx.compose.ui.g0 g0VarB;
        int i28;
        boolean z13;
        Object objR0;
        boolean z14;
        Object objR02;
        boolean zM;
        Object objR03;
        boolean z15;
        int iW;
        boolean z16;
        Object objR04;
        androidx.compose.runtime.h0 h0VarA0 = h0Var2.a0(-37400432);
        if ((Integer.MIN_VALUE & i12) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.M(h0Var) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i12 & 1) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= (i10 & 64) == 0 ? h0VarA0.M(cVar) : h0VarA0.t0(cVar) ? 32 : 16;
        }
        if ((i12 & 2) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                r0Var2 = r0Var;
                i13 |= h0VarA0.t0(r0Var2) ? 256 : 128;
            }
            if ((i12 & 4) == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    i13 |= h0VarA0.t0(function0) ? 2048 : 1024;
                }
                int i29 = 8192;
                if ((i12 & 8) != 0) {
                    i13 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    i13 |= h0VarA0.t0(function1) ? 16384 : 8192;
                }
                i14 = i12 & 16;
                if (i14 != 0) {
                    i13 |= n.c.f61245m;
                    g0Var2 = g0Var;
                } else {
                    g0Var2 = g0Var;
                    if ((i10 & n.c.f61245m) == 0) {
                        i13 |= h0VarA0.M(g0Var2) ? 131072 : 65536;
                    }
                }
                if ((i10 & 1572864) == 0) {
                    sxVarW = sxVar;
                    i13 |= ((i12 & 32) == 0 && h0VarA0.M(sxVarW)) ? 1048576 : 524288;
                } else {
                    sxVarW = sxVar;
                }
                i15 = i12 & 64;
                if (i15 != 0) {
                    i13 |= 12582912;
                    fL = f10;
                } else {
                    fL = f10;
                    if ((i10 & 12582912) == 0) {
                        i13 |= h0VarA0.R(fL) ? 8388608 : 4194304;
                    }
                }
                i16 = i12 & 128;
                if (i16 != 0) {
                    i13 |= 100663296;
                } else if ((i10 & 100663296) == 0) {
                    i13 |= h0VarA0.P(z10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                }
                if ((i10 & 805306368) == 0) {
                    i13 |= ((i12 & 256) == 0 && h0VarA0.M(j5Var)) ? 536870912 : 268435456;
                }
                if ((i11 & 6) == 0) {
                    if ((i12 & 512) == 0) {
                        i17 = i13;
                        int i30 = h0VarA0.U(j10) ? 4 : 2;
                        i18 = i11 | i30;
                    } else {
                        i17 = i13;
                    }
                    i18 = i11 | i30;
                } else {
                    i17 = i13;
                    i18 = i11;
                }
                if ((i11 & 48) == 0) {
                    i19 = i17;
                    j12 = j11;
                    i18 |= ((i12 & 1024) == 0 && h0VarA0.U(j12)) ? 32 : 16;
                } else {
                    j12 = j11;
                    i19 = i17;
                }
                int i31 = i18;
                i20 = i12 & 2048;
                if (i20 != 0) {
                    i21 = i31 | androidx.media3.exoplayer.i5.R0;
                } else if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i21 = i31 | (h0VarA0.R(f11) ? 256 : 128);
                } else {
                    i21 = i31;
                }
                i22 = i12 & 4096;
                if (i22 != 0) {
                    i23 = i21 | 3072;
                } else {
                    int i32 = i21;
                    if ((i11 & 3072) == 0) {
                        i23 = i32 | (h0VarA0.t0(function2) ? 2048 : 1024);
                    } else {
                        i23 = i32;
                    }
                }
                if ((i11 & 24576) == 0) {
                    if ((i12 & 8192) == 0 && h0VarA0.t0(function22)) {
                        i29 = 16384;
                    }
                    i23 |= i29;
                }
                if ((i12 & 16384) == 0) {
                    if ((i11 & n.c.f61245m) == 0) {
                        i23 |= h0VarA0.t0(function3) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((i19 & 306783379) == 306783378 || (i23 & 74899) != 74898, i19 & 1)) {
                        h0VarA0.E();
                        z11 = z10;
                        j13 = j11;
                        function23 = function2;
                        f12 = fL;
                        sxVar2 = sxVarW;
                        g0Var3 = g0Var2;
                        h0Var3 = h0VarA0;
                        j5Var2 = j5Var;
                        j14 = j10;
                        f13 = f11;
                        function24 = function22;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i14 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if ((i12 & 32) != 0) {
                                sxVarW = W(false, null, h0VarA0, 0, 3);
                                i24 = i19 & (-3670017);
                            } else {
                                i24 = i19;
                            }
                            if (i15 != 0) {
                                fL = y2.f29020a.l();
                            }
                            z12 = i16 != 0 ? true : z10;
                            if ((i12 & 256) != 0) {
                                i25 = 6;
                                j5VarH = y2.f29020a.h(h0VarA0, 6);
                                i24 &= -1879048193;
                            } else {
                                i25 = 6;
                                j5VarH = j5Var;
                            }
                            if ((i12 & 512) != 0) {
                                i23 &= -15;
                                jF = y2.f29020a.f(h0VarA0, i25);
                            } else {
                                jF = j10;
                            }
                            if ((i12 & 1024) != 0) {
                                jG = r6.g(jF, h0VarA0, i23 & 14);
                                i23 &= -113;
                            } else {
                                jG = j11;
                            }
                            float fG = i20 != 0 ? y2.f29020a.g() : f11;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2C = i22 != 0 ? v6.f28141a.c() : function2;
                            int i33 = i24;
                            if ((i12 & 8192) != 0) {
                                i23 &= -57345;
                                androidx.compose.ui.g0 g0Var5 = g0Var2;
                                function25 = j.f21744a;
                                g0Var4 = g0Var5;
                                i26 = i33;
                                f11 = fG;
                                f14 = fL;
                            } else {
                                i26 = i33;
                                f11 = fG;
                                f14 = fL;
                                g0Var4 = g0Var2;
                                function25 = function22;
                            }
                            j15 = jF;
                            j5Var3 = j5VarH;
                            function26 = function2C;
                            i27 = i23;
                        } else {
                            h0VarA0.E();
                            int i34 = (i12 & 32) != 0 ? i19 & (-3670017) : i19;
                            if ((i12 & 256) != 0) {
                                i34 &= -1879048193;
                            }
                            if ((i12 & 512) != 0) {
                                i23 &= -15;
                            }
                            if ((i12 & 1024) != 0) {
                                i23 &= -113;
                            }
                            if ((i12 & 8192) != 0) {
                                i23 &= -57345;
                            }
                            z12 = z10;
                            function26 = function2;
                            i26 = i34;
                            jG = j12;
                            f14 = fL;
                            g0Var4 = g0Var2;
                            i27 = i23;
                            j5Var3 = j5Var;
                            j15 = j10;
                            function25 = function22;
                        }
                        h0VarA0.i0();
                        androidx.compose.ui.graphics.j5 j5Var4 = j5Var3;
                        if (androidx.compose.runtime.j0.G()) {
                            j16 = j15;
                            androidx.compose.runtime.j0.Q(-37400432, i26, i27, "androidx.compose.material3.ModalBottomSheetContent (ModalBottomSheet.kt:272)");
                        } else {
                            j16 = j15;
                        }
                        final String strB = androidx.compose.material3.internal.m3.b(qs.b.f26523e, h0VarA0, 0);
                        androidx.compose.ui.g0 g0Var6 = g0Var4;
                        androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.layout.u9.D(h0Var.c(g0Var4, androidx.compose.ui.e.f31990a.y()), 0.0f, f14, 1, null), 0.0f, 1, null);
                        if (z12) {
                            h0VarA0.N(-1582035383);
                            g0.a aVar = androidx.compose.ui.g0.O;
                            boolean z17 = (((3670016 & i26) ^ 1572864) > 1048576 && h0VarA0.M(sxVarW)) || (i26 & 1572864) == 1048576;
                            Object objR05 = h0VarA0.r0();
                            if (z17 || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR05 = jx.f(sxVarW, androidx.compose.foundation.gestures.u3.Vertical, function1);
                                h0VarA0.h0(objR05);
                            }
                            f15 = f14;
                            g0VarB = androidx.compose.ui.input.nestedscroll.d.b(aVar, (androidx.compose.ui.input.nestedscroll.a) objR05, null, 2, null);
                            h0VarA0.J();
                        } else {
                            f15 = f14;
                            h0VarA0.N(-1582020872);
                            h0VarA0.J();
                            g0VarB = androidx.compose.ui.g0.O;
                        }
                        androidx.compose.ui.g0 g0VarW3 = g0VarH.w3(g0VarB);
                        androidx.compose.material3.internal.a0<ux> a0VarQ = sxVarW.q();
                        androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Vertical;
                        int i35 = (3670016 & i26) ^ 1572864;
                        if (i35 <= 1048576 || !h0VarA0.M(sxVarW)) {
                            i28 = i26;
                            if ((i28 & 1572864) != 1048576) {
                                z13 = false;
                            }
                            objR0 = h0VarA0.r0();
                            if (!z13 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new Function2() { // from class: androidx.compose.material3.rk
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return el.w(sxVarW, (androidx.compose.ui.unit.v) obj, (androidx.compose.ui.unit.c) obj2);
                                    }
                                };
                                h0VarA0.h0(objR0);
                            }
                            androidx.compose.ui.g0 g0VarH2 = androidx.compose.material3.internal.s.h(g0VarW3, a0VarQ, u3Var, (Function2) objR0);
                            androidx.compose.foundation.gestures.x2 x2VarA = sxVarW.q().A();
                            boolean z18 = !z12 && sxVarW.D();
                            boolean zH = sxVarW.q().H();
                            z14 = (i28 & 57344) != 16384;
                            objR02 = h0VarA0.r0();
                            if (!z14 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR02 = new k(function1, null);
                                h0VarA0.h0(objR02);
                            }
                            androidx.compose.ui.g0 g0VarG = androidx.compose.foundation.gestures.u2.g(g0VarH2, x2VarA, u3Var, z18, null, zH, null, (Function3) objR02, false, 168, null);
                            zM = h0VarA0.M(strB);
                            objR03 = h0VarA0.r0();
                            if (!zM || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR03 = new Function1() { // from class: androidx.compose.material3.sk
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return el.y(strB, (androidx.compose.ui.semantics.k0) obj);
                                    }
                                };
                                h0VarA0.h0(objR03);
                            }
                            z15 = false;
                            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarG, false, (Function1) objR03, 1, null);
                            iW = (int) sxVarW.w();
                            if (iW < 0) {
                                iW = 0;
                            }
                            androidx.compose.ui.g0 g0VarB2 = androidx.compose.foundation.layout.nb.b(g0VarF, androidx.compose.foundation.layout.ya.c(0, iW, 0, 0, 13, null));
                            boolean z19 = (i35 <= 1048576 && h0VarA0.M(sxVarW)) || (i28 & 1572864) == 1048576;
                            if ((i28 & org.objectweb.asm.w.Y1) == 32 || ((i28 & 64) != 0 && h0VarA0.t0(cVar))) {
                                z15 = true;
                            }
                            z16 = z15 | z19;
                            objR04 = h0VarA0.r0();
                            if (!z16 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR04 = new Function1() { // from class: androidx.compose.material3.tk
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return el.z(sxVarW, cVar, (androidx.compose.ui.graphics.j3) obj);
                                    }
                                };
                                h0VarA0.h0(objR04);
                            }
                            sx sxVar3 = sxVarW;
                            boolean z20 = z12;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27 = function26;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function28 = function25;
                            int i36 = i27 << 6;
                            float f16 = f11;
                            long j17 = j16;
                            long j18 = jG;
                            t10.c(k3.B(androidx.compose.ui.graphics.i3.c(g0VarB2, (Function1) objR04), sxVarW), j5Var4, j17, j18, f16, 0.0f, null, androidx.compose.runtime.internal.a0.e(728743275, true, new l(function28, cVar, sxVar3, function27, function3, function0, r0Var2, z20), h0VarA0, 54), h0VarA0, ((i28 >> 24) & org.objectweb.asm.w.Y1) | 12582912 | (i36 & 896) | (i36 & 7168) | (i36 & 57344), 96);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            sxVar2 = sxVar3;
                            function23 = function27;
                            f13 = f16;
                            h0Var3 = h0VarA0;
                            g0Var3 = g0Var6;
                            function24 = function28;
                            j13 = j18;
                            j14 = j17;
                            z11 = z20;
                            j5Var2 = j5Var4;
                            f12 = f15;
                        } else {
                            i28 = i26;
                        }
                        z13 = true;
                        objR0 = h0VarA0.r0();
                        if (!z13) {
                            objR0 = new Function2() { // from class: androidx.compose.material3.rk
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return el.w(sxVarW, (androidx.compose.ui.unit.v) obj, (androidx.compose.ui.unit.c) obj2);
                                }
                            };
                            h0VarA0.h0(objR0);
                            androidx.compose.ui.g0 g0VarH22 = androidx.compose.material3.internal.s.h(g0VarW3, a0VarQ, u3Var, (Function2) objR0);
                            androidx.compose.foundation.gestures.x2 x2VarA2 = sxVarW.q().A();
                            if (z12) {
                                boolean zH2 = sxVarW.q().H();
                                if ((i28 & 57344) != 16384) {
                                }
                                objR02 = h0VarA0.r0();
                                if (!z14) {
                                    objR02 = new k(function1, null);
                                    h0VarA0.h0(objR02);
                                    androidx.compose.ui.g0 g0VarG2 = androidx.compose.foundation.gestures.u2.g(g0VarH22, x2VarA2, u3Var, z18, null, zH2, null, (Function3) objR02, false, 168, null);
                                    zM = h0VarA0.M(strB);
                                    objR03 = h0VarA0.r0();
                                    if (!zM) {
                                        objR03 = new Function1() { // from class: androidx.compose.material3.sk
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return el.y(strB, (androidx.compose.ui.semantics.k0) obj);
                                            }
                                        };
                                        h0VarA0.h0(objR03);
                                        z15 = false;
                                        androidx.compose.ui.g0 g0VarF2 = androidx.compose.ui.semantics.y.f(g0VarG2, false, (Function1) objR03, 1, null);
                                        iW = (int) sxVarW.w();
                                        if (iW < 0) {
                                        }
                                        androidx.compose.ui.g0 g0VarB22 = androidx.compose.foundation.layout.nb.b(g0VarF2, androidx.compose.foundation.layout.ya.c(0, iW, 0, 0, 13, null));
                                        if (i35 <= 1048576) {
                                            if ((i28 & org.objectweb.asm.w.Y1) == 32) {
                                                z15 = true;
                                                z16 = z15 | z19;
                                                objR04 = h0VarA0.r0();
                                                if (!z16) {
                                                    objR04 = new Function1() { // from class: androidx.compose.material3.tk
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return el.z(sxVarW, cVar, (androidx.compose.ui.graphics.j3) obj);
                                                        }
                                                    };
                                                    h0VarA0.h0(objR04);
                                                    sx sxVar32 = sxVarW;
                                                    boolean z202 = z12;
                                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function272 = function26;
                                                    Function2<? super androidx.compose.runtime.h0, ? super Integer, ? extends androidx.compose.foundation.layout.qa> function282 = function25;
                                                    int i362 = i27 << 6;
                                                    float f162 = f11;
                                                    long j172 = j16;
                                                    long j182 = jG;
                                                    t10.c(k3.B(androidx.compose.ui.graphics.i3.c(g0VarB22, (Function1) objR04), sxVarW), j5Var4, j172, j182, f162, 0.0f, null, androidx.compose.runtime.internal.a0.e(728743275, true, new l(function282, cVar, sxVar32, function272, function3, function0, r0Var2, z202), h0VarA0, 54), h0VarA0, ((i28 >> 24) & org.objectweb.asm.w.Y1) | 12582912 | (i362 & 896) | (i362 & 7168) | (i362 & 57344), 96);
                                                    if (androidx.compose.runtime.j0.G()) {
                                                    }
                                                    sxVar2 = sxVar32;
                                                    function23 = function272;
                                                    f13 = f162;
                                                    h0Var3 = h0VarA0;
                                                    g0Var3 = g0Var6;
                                                    function24 = function282;
                                                    j13 = j182;
                                                    j14 = j172;
                                                    z11 = z202;
                                                    j5Var2 = j5Var4;
                                                    f12 = f15;
                                                }
                                            }
                                        } else {
                                            if ((i28 & org.objectweb.asm.w.Y1) == 32) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    o7VarC0 = h0Var3.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.uk
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return el.A(h0Var, cVar, r0Var, function0, function1, g0Var3, sxVar2, f12, z11, j5Var2, j14, j13, f13, function23, function24, function3, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i23 |= n.c.f61245m;
                if (h0VarA0.r((i19 & 306783379) == 306783378 || (i23 & 74899) != 74898, i19 & 1)) {
                }
                o7VarC0 = h0Var3.c0();
                if (o7VarC0 == null) {
                }
            }
            int i292 = 8192;
            if ((i12 & 8) != 0) {
            }
            i14 = i12 & 16;
            if (i14 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            i15 = i12 & 64;
            if (i15 != 0) {
            }
            i16 = i12 & 128;
            if (i16 != 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            if ((i11 & 6) == 0) {
            }
            if ((i11 & 48) == 0) {
            }
            int i312 = i18;
            i20 = i12 & 2048;
            if (i20 != 0) {
            }
            i22 = i12 & 4096;
            if (i22 != 0) {
            }
            if ((i11 & 24576) == 0) {
            }
            if ((i12 & 16384) == 0) {
            }
            if (h0VarA0.r((i19 & 306783379) == 306783378 || (i23 & 74899) != 74898, i19 & 1)) {
            }
            o7VarC0 = h0Var3.c0();
            if (o7VarC0 == null) {
            }
        }
        r0Var2 = r0Var;
        if ((i12 & 4) == 0) {
        }
        int i2922 = 8192;
        if ((i12 & 8) != 0) {
        }
        i14 = i12 & 16;
        if (i14 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        i15 = i12 & 64;
        if (i15 != 0) {
        }
        i16 = i12 & 128;
        if (i16 != 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        if ((i11 & 6) == 0) {
        }
        if ((i11 & 48) == 0) {
        }
        int i3122 = i18;
        i20 = i12 & 2048;
        if (i20 != 0) {
        }
        i22 = i12 & 4096;
        if (i22 != 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        if ((i12 & 16384) == 0) {
        }
        if (h0VarA0.r((i19 & 306783379) == 306783378 || (i23 & 74899) != 74898, i19 & 1)) {
        }
        o7VarC0 = h0Var3.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair w(final sx sxVar, final androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.c cVar) {
        ux uxVar;
        final float fO = androidx.compose.ui.unit.c.o(cVar.x());
        androidx.compose.material3.internal.z1 z1VarA = androidx.compose.material3.internal.s.a(new Function1() { // from class: androidx.compose.material3.vk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return el.x(fO, vVar, sxVar, (androidx.compose.material3.internal.a2) obj);
            }
        });
        int i10 = n.f21774a[sxVar.q().F().ordinal()];
        if (i10 == 1) {
            uxVar = ux.Hidden;
        } else if (i10 == 2) {
            uxVar = ux.PartiallyExpanded;
            if (!z1VarA.d(uxVar)) {
                uxVar = ux.Expanded;
                if (!z1VarA.d(uxVar)) {
                    uxVar = ux.Hidden;
                }
            }
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            uxVar = ux.Expanded;
            if (!z1VarA.d(uxVar)) {
                uxVar = ux.Hidden;
            }
        }
        return new Pair(z1VarA, uxVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(float f10, androidx.compose.ui.unit.v vVar, sx sxVar, androidx.compose.material3.internal.a2 a2Var) {
        a2Var.a(ux.Hidden, f10);
        if (((int) (vVar.q() & 4294967295L)) > f10 / 2 && !sxVar.z()) {
            a2Var.a(ux.PartiallyExpanded, f10 / 2.0f);
        }
        if (((int) (vVar.q() & 4294967295L)) != 0) {
            a2Var.a(ux.Expanded, Math.max(0.0f, f10 - ((int) (vVar.q() & 4294967295L))));
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.Q1(k0Var, str);
        androidx.compose.ui.semantics.h0.n2(k0Var, 0.0f);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(sx sxVar, androidx.compose.animation.core.c cVar, androidx.compose.ui.graphics.j3 j3Var) {
        float fC = sxVar.q().C();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3Var.e() & 4294967295L));
        if (!Float.isNaN(fC) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
            float fFloatValue = ((Number) cVar.v()).floatValue();
            j3Var.A(U(j3Var, fFloatValue));
            j3Var.D(V(j3Var, fFloatValue));
            j3Var.D2(androidx.compose.ui.graphics.t5.a(0.5f, (fC + fIntBitsToFloat) / fIntBitsToFloat));
        }
        return Unit.f107790a;
    }
}
package androidx.compose.material;

import androidx.compose.material.eb;
import androidx.compose.material.i4;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.math.MathKt;

/* JADX INFO: compiled from: BottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a=\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aý\u0001\u0010,\u001a\u00020\u00122\u001c\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u000e2\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0019¢\u0006\u0002\b\u00132\u0019\b\u0002\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0019¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020 2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020\"2\b\b\u0002\u0010(\u001a\u00020$2\b\b\u0002\u0010)\u001a\u00020$2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b,\u0010-\u001ao\u0010/\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\u0006\u0010'\u001a\u00020\"2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010+\u001a\u0018\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u0014H\u0003¢\u0006\u0004\b/\u00100\u001a\u0098\u0001\u00105\u001a\u00020\u00122\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0019¢\u0006\u0002\b\u00132\u0011\u00101\u001a\r\u0012\u0004\u0012\u00020\u00120\u0019¢\u0006\u0002\b\u00132\u0011\u00102\u001a\r\u0012\u0004\u0012\u00020\u00120\u0019¢\u0006\u0002\b\u00132\u0013\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0019¢\u0006\u0002\b\u00132\u0011\u0010\u001b\u001a\r\u0012\u0004\u0012\u00020\u00120\u0019¢\u0006\u0002\b\u00132\u0006\u0010'\u001a\u00020\"2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\u00192\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u00104\u001a\u00020\bH\u0003¢\u0006\u0004\b5\u00106\u001a#\u0010;\u001a\u00020:2\n\u0010.\u001a\u0006\u0012\u0002\b\u0003072\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010<\"\u0014\u0010?\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>\"\u0014\u0010A\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010>\"\u0014\u0010C\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010>¨\u0006D"}, d2 = {"Landroidx/compose/material/r4;", "initialValue", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/material/q4;", "M", "(Landroidx/compose/material/r4;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/q4;", "bottomSheetState", "Landroidx/compose/material/gk;", "snackbarHostState", "Landroidx/compose/material/k4;", "L", "(Landroidx/compose/material/q4;Landroidx/compose/material/gk;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/k4;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "sheetContent", "Landroidx/compose/ui/g0;", "modifier", "scaffoldState", "Lkotlin/Function0;", "topBar", "snackbarHost", "floatingActionButton", "Landroidx/compose/material/eb;", "floatingActionButtonPosition", "sheetGesturesEnabled", "Landroidx/compose/ui/graphics/j5;", "sheetShape", "Landroidx/compose/ui/unit/i;", "sheetElevation", "Landroidx/compose/ui/graphics/h2;", "sheetBackgroundColor", "sheetContentColor", "sheetPeekHeight", "backgroundColor", "contentColor", "Landroidx/compose/foundation/layout/g8;", "content", "r", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material/k4;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLandroidx/compose/ui/graphics/j5;FJJFJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V", "state", "q", "(Landroidx/compose/material/q4;ZLandroidx/compose/ui/graphics/j5;FJJFLandroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "body", "bottomSheet", "sheetOffset", "sheetState", "s", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLkotlin/jvm/functions/Function0;ILandroidx/compose/material/q4;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/material/z;", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/ui/input/nestedscroll/a;", "H", "(Landroidx/compose/material/z;Landroidx/compose/foundation/gestures/u3;)Landroidx/compose/ui/input/nestedscroll/a;", "a", "F", "FabSpacing", "b", "BottomSheetScaffoldPositionalThreshold", "c", "BottomSheetScaffoldVelocityThreshold", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material/BottomSheetScaffoldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,601:1\n1047#2,6:602\n1047#2,6:609\n1047#2,6:615\n1047#2,6:621\n1047#2,3:634\n1050#2,3:638\n1047#2,6:643\n1047#2,6:649\n1047#2,6:655\n1247#2,6:669\n1047#2,6:706\n1047#2,6:712\n75#3:608\n75#3:641\n615#4:627\n612#4,6:628\n613#5:637\n1#6:642\n165#7:661\n163#7,7:662\n79#7,6:675\n86#7,3:690\n89#7,2:699\n93#7:704\n171#7:705\n79#7,6:731\n86#7,3:746\n89#7,2:755\n93#7:760\n347#8,9:681\n356#8,3:701\n347#8,9:737\n356#8,3:757\n4206#9,6:693\n4206#9,6:749\n59#10:718\n90#11:719\n87#12:720\n83#12,10:721\n94#12:761\n113#13:762\n113#13:763\n113#13:764\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material/BottomSheetScaffoldKt\n*L\n224#1:602,6\n235#1:609,6\n266#1:615,6\n268#1:621,6\n389#1:634,3\n389#1:638,3\n393#1:643,6\n416#1:649,6\n480#1:655,6\n471#1:669,6\n346#1:706,6\n370#1:712,6\n226#1:608\n390#1:641\n389#1:627\n389#1:628,6\n389#1:637\n471#1:661\n471#1:662,7\n471#1:675,6\n471#1:690,3\n471#1:699,2\n471#1:704\n471#1:705\n441#1:731,6\n441#1:746,3\n441#1:755,2\n441#1:760\n471#1:681,9\n471#1:701,3\n441#1:737,9\n441#1:757,3\n471#1:693,6\n441#1:749,6\n397#1:718\n397#1:719\n441#1:720\n441#1:721,10\n441#1:761\n598#1:762\n599#1:763\n600#1:764\n*E\n"})
public final class i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f17550a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f17551b = 56;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f17552c = 125;

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$1$1", f = "BottomSheetScaffold.kt", i = {}, l = {423}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q4 f17554b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(q4 q4Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f17554b = q4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f17554b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f17553a;
            if (i10 == 0) {
                ResultKt.n(obj);
                q4 q4Var = this.f17554b;
                this.f17553a = 1;
                if (q4Var.j(this) == coroutineSingletons) {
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
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.BottomSheetScaffoldKt$BottomSheet$2$1$2$1", f = "BottomSheetScaffold.kt", i = {}, l = {430}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ q4 f17556b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(q4 q4Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f17556b = q4Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f17556b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f17555a;
            if (i10 == 0) {
                ResultKt.n(obj);
                q4 q4Var = this.f17556b;
                this.f17555a = 1;
                if (q4Var.i(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material/BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,601:1\n150#2,3:602\n34#2,6:605\n153#2:611\n150#2,3:612\n34#2,6:615\n153#2:621\n168#2,13:622\n150#2,3:635\n34#2,6:638\n153#2:644\n150#2,3:645\n34#2,6:648\n153#2:654\n168#2,13:655\n168#2,13:668\n150#2,3:681\n34#2,6:684\n153#2:690\n168#2,13:691\n168#2,13:704\n34#2,6:717\n34#2,6:723\n34#2,6:729\n34#2,6:735\n34#2,6:741\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material/BottomSheetScaffoldKt$BottomSheetScaffoldLayout$1$1\n*L\n492#1:602,3\n492#1:605,6\n492#1:611\n494#1:612,3\n494#1:615,6\n494#1:621\n495#1:622,13\n498#1:635,3\n498#1:638,6\n498#1:644\n500#1:645,3\n500#1:648,6\n500#1:654\n501#1:655,13\n502#1:668,13\n504#1:681,3\n504#1:684,6\n504#1:690\n505#1:691,13\n506#1:704,13\n532#1:717,6\n533#1:723,6\n534#1:729,6\n535#1:735,6\n536#1:741,6\n*E\n"})
    static final class c implements androidx.compose.ui.layout.m1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f17557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f17558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f17559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ q4 f17560d;

        /* JADX INFO: compiled from: BottomSheetScaffold.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f17561a;

            static {
                int[] iArr = new int[r4.values().length];
                try {
                    iArr[r4.Collapsed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[r4.Expanded.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f17561a = iArr;
            }
        }

        c(Function0<Float> function0, int i10, float f10, q4 q4Var) {
            this.f17557a = function0;
            this.f17558b = i10;
            this.f17559c = f10;
            this.f17560d = q4Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(Function0 function0, int i10, androidx.compose.ui.layout.h1 h1Var, int i11, int i12, float f10, int i13, int i14, q4 q4Var, int i15, int i16, List list, List list2, List list3, List list4, List list5, int i17, t2.a aVar) {
            int iF8;
            int i18;
            int iL0 = MathKt.L0(((Number) function0.invoke()).floatValue());
            eb.a aVar2 = eb.f16843b;
            aVar2.getClass();
            if (i10 == eb.c()) {
                iF8 = h1Var.f8(i4.f17550a);
            } else {
                aVar2.getClass();
                iF8 = i10 == eb.a() ? (i11 - i12) / 2 : (i11 - i12) - h1Var.f8(i4.f17550a);
            }
            int i19 = i13 / 2;
            int iF82 = h1Var.va(f10) < ((float) i19) ? (iL0 - i13) - h1Var.f8(i4.f17550a) : iL0 - i19;
            int i20 = (i11 - i14) / 2;
            int i21 = a.f17561a[q4Var.l().ordinal()];
            if (i21 == 1) {
                i18 = iF82 - i15;
            } else {
                if (i21 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i18 = i16 - i15;
            }
            int size = list.size();
            for (int i22 = 0; i22 < size; i22++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list.get(i22), 0, i17, 0.0f, 4, null);
            }
            int size2 = list2.size();
            for (int i23 = 0; i23 < size2; i23++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list2.get(i23), 0, 0, 0.0f, 4, null);
            }
            int size3 = list3.size();
            for (int i24 = 0; i24 < size3; i24++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list3.get(i24), 0, 0, 0.0f, 4, null);
            }
            int size4 = list4.size();
            for (int i25 = 0; i25 < size4; i25++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list4.get(i25), iF8, iF82, 0.0f, 4, null);
            }
            int size5 = list5.size();
            for (int i26 = 0; i26 < size5; i26++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list5.get(i26), i20, i18, 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.m1
        public final androidx.compose.ui.layout.g1 a(final androidx.compose.ui.layout.h1 h1Var, List<? extends List<? extends androidx.compose.ui.layout.e1>> list, long j10) {
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            Object obj5;
            List<? extends androidx.compose.ui.layout.e1> list2 = list.get(0);
            int i10 = 1;
            List<? extends androidx.compose.ui.layout.e1> list3 = list.get(1);
            List<? extends androidx.compose.ui.layout.e1> list4 = list.get(2);
            List<? extends androidx.compose.ui.layout.e1> list5 = list.get(3);
            List<? extends androidx.compose.ui.layout.e1> list6 = list.get(4);
            final int iP = androidx.compose.ui.unit.c.p(j10);
            final int iO = androidx.compose.ui.unit.c.o(j10);
            long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
            final ArrayList arrayList = new ArrayList(list4.size());
            int size = list4.size();
            for (int iA = 0; iA < size; iA = androidx.compose.foundation.lazy.layout.h1.a(list4.get(iA), jD, arrayList, iA, 1)) {
            }
            final ArrayList arrayList2 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int iA2 = 0; iA2 < size2; iA2 = androidx.compose.foundation.lazy.layout.h1.a(list2.get(iA2), jD, arrayList2, iA2, 1)) {
            }
            if (arrayList2.isEmpty()) {
                obj = null;
            } else {
                obj = arrayList2.get(0);
                int iT1 = ((androidx.compose.ui.layout.t2) obj).t1();
                int iL = CollectionsKt.L(arrayList2);
                if (1 <= iL) {
                    int i11 = 1;
                    while (true) {
                        Object obj6 = arrayList2.get(i11);
                        int iT12 = ((androidx.compose.ui.layout.t2) obj6).t1();
                        if (iT1 < iT12) {
                            iT1 = iT12;
                            obj = obj6;
                        }
                        if (i11 == iL) {
                            break;
                        }
                        i11++;
                    }
                }
            }
            androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) obj;
            final int iT13 = t2Var != null ? t2Var.t1() : 0;
            long jD2 = androidx.compose.ui.unit.c.d(jD, 0, 0, 0, iO - iT13, 7, null);
            final ArrayList arrayList3 = new ArrayList(list3.size());
            int size3 = list3.size();
            for (int iA3 = 0; iA3 < size3; iA3 = androidx.compose.foundation.lazy.layout.h1.a(list3.get(iA3), jD2, arrayList3, iA3, 1)) {
            }
            final ArrayList arrayList4 = new ArrayList(list5.size());
            int size4 = list5.size();
            for (int iA4 = 0; iA4 < size4; iA4 = androidx.compose.foundation.lazy.layout.h1.a(list5.get(iA4), jD, arrayList4, iA4, 1)) {
            }
            if (arrayList4.isEmpty()) {
                obj2 = null;
            } else {
                obj2 = arrayList4.get(0);
                int iW1 = ((androidx.compose.ui.layout.t2) obj2).w1();
                int iL2 = CollectionsKt.L(arrayList4);
                if (1 <= iL2) {
                    int i12 = 1;
                    while (true) {
                        Object obj7 = arrayList4.get(i12);
                        int iW12 = ((androidx.compose.ui.layout.t2) obj7).w1();
                        if (iW1 < iW12) {
                            obj2 = obj7;
                            iW1 = iW12;
                        }
                        if (i12 == iL2) {
                            break;
                        }
                        i12++;
                    }
                }
            }
            androidx.compose.ui.layout.t2 t2Var2 = (androidx.compose.ui.layout.t2) obj2;
            int iW13 = t2Var2 != null ? t2Var2.w1() : 0;
            if (arrayList4.isEmpty()) {
                obj3 = null;
            } else {
                obj3 = arrayList4.get(0);
                int iT14 = ((androidx.compose.ui.layout.t2) obj3).t1();
                int iL3 = CollectionsKt.L(arrayList4);
                if (1 <= iL3) {
                    int i13 = 1;
                    while (true) {
                        Object obj8 = arrayList4.get(i13);
                        int iT15 = ((androidx.compose.ui.layout.t2) obj8).t1();
                        if (iT14 < iT15) {
                            obj3 = obj8;
                            iT14 = iT15;
                        }
                        if (i13 == iL3) {
                            break;
                        }
                        i13++;
                    }
                }
            }
            androidx.compose.ui.layout.t2 t2Var3 = (androidx.compose.ui.layout.t2) obj3;
            int iT16 = t2Var3 != null ? t2Var3.t1() : 0;
            final ArrayList arrayList5 = new ArrayList(list6.size());
            int size5 = list6.size();
            for (int iA5 = 0; iA5 < size5; iA5 = androidx.compose.foundation.lazy.layout.h1.a(list6.get(iA5), jD, arrayList5, iA5, 1)) {
            }
            if (arrayList5.isEmpty()) {
                obj4 = null;
            } else {
                obj4 = arrayList5.get(0);
                int iW14 = ((androidx.compose.ui.layout.t2) obj4).w1();
                int iL4 = CollectionsKt.L(arrayList5);
                if (1 <= iL4) {
                    int i14 = 1;
                    while (true) {
                        Object obj9 = arrayList5.get(i14);
                        int iW15 = ((androidx.compose.ui.layout.t2) obj9).w1();
                        if (iW14 < iW15) {
                            obj4 = obj9;
                            iW14 = iW15;
                        }
                        if (i14 == iL4) {
                            break;
                        }
                        i14++;
                    }
                }
            }
            androidx.compose.ui.layout.t2 t2Var4 = (androidx.compose.ui.layout.t2) obj4;
            final int iW16 = t2Var4 != null ? t2Var4.w1() : 0;
            if (arrayList5.isEmpty()) {
                obj5 = null;
            } else {
                obj5 = arrayList5.get(0);
                int iT17 = ((androidx.compose.ui.layout.t2) obj5).t1();
                int iL5 = CollectionsKt.L(arrayList5);
                if (1 <= iL5) {
                    while (true) {
                        Object obj10 = arrayList5.get(i10);
                        int iT18 = ((androidx.compose.ui.layout.t2) obj10).t1();
                        if (iT17 < iT18) {
                            obj5 = obj10;
                            iT17 = iT18;
                        }
                        if (i10 == iL5) {
                            break;
                        }
                        i10++;
                    }
                }
            }
            androidx.compose.ui.layout.t2 t2Var5 = (androidx.compose.ui.layout.t2) obj5;
            final int iT19 = t2Var5 != null ? t2Var5.t1() : 0;
            final Function0<Float> function0 = this.f17557a;
            final int i15 = this.f17558b;
            final float f10 = this.f17559c;
            final q4 q4Var = this.f17560d;
            final int i16 = iW13;
            final int i17 = iT16;
            return androidx.compose.ui.layout.h1.h8(h1Var, iP, iO, null, new Function1() { // from class: androidx.compose.material.j4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj11) {
                    return i4.c.g(function0, i15, h1Var, iP, i16, f10, i17, iW16, q4Var, iT19, iO, arrayList3, arrayList2, arrayList, arrayList4, arrayList5, iT13, (t2.a) obj11);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"androidx/compose/material/i4$d", "Landroidx/compose/ui/input/nestedscroll/a;", "", "Lo0/g;", "b", "(F)J", "Landroidx/compose/ui/unit/d0;", "c", "(J)F", "a", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBottomSheetScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material/BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,601:1\n30#2:602\n53#3,3:603\n60#3:607\n70#3:610\n65#4:606\n69#4:609\n22#5:608\n*S KotlinDebug\n*F\n+ 1 BottomSheetScaffold.kt\nandroidx/compose/material/BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n*L\n586#1:602\n586#1:603,3\n595#1:607\n595#1:610\n595#1:606\n595#1:609\n595#1:608\n*E\n"})
    public static final class d implements androidx.compose.ui.input.nestedscroll.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z<?> f17562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.gestures.u3 f17563b;

        /* JADX INFO: compiled from: BottomSheetScaffold.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", f = "BottomSheetScaffold.kt", i = {0}, l = {581}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"}, v = 1)
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f17564a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f17565b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f17567d;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f17565b = obj;
                this.f17567d |= Integer.MIN_VALUE;
                return d.this.M0(0L, 0L, this);
            }
        }

        /* JADX INFO: compiled from: BottomSheetScaffold.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.BottomSheetScaffoldKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", f = "BottomSheetScaffold.kt", i = {0}, l = {572}, m = "onPreFling-QWom1Mo", n = {"available"}, s = {"J$0"}, v = 1)
        static final class b extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f17568a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f17569b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f17571d;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f17569b = obj;
                this.f17571d |= Integer.MIN_VALUE;
                return d.this.k5(0L, this);
            }
        }

        d(z<?> zVar, androidx.compose.foundation.gestures.u3 u3Var) {
            this.f17562a = zVar;
            this.f17563b = u3Var;
        }

        @JvmName(name = "offsetToFloat")
        private final float a(long j10) {
            return Float.intBitsToFloat((int) (this.f17563b == androidx.compose.foundation.gestures.u3.Horizontal ? j10 >> 32 : j10 & 4294967295L));
        }

        private final long b(float f10) {
            androidx.compose.foundation.gestures.u3 u3Var = this.f17563b;
            float f11 = u3Var == androidx.compose.foundation.gestures.u3.Horizontal ? f10 : 0.0f;
            if (u3Var != androidx.compose.foundation.gestures.u3.Vertical) {
                f10 = 0.0f;
            }
            return (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        }

        @JvmName(name = "velocityToFloat")
        private final float c(long j10) {
            return this.f17563b == androidx.compose.foundation.gestures.u3.Horizontal ? androidx.compose.ui.unit.d0.l(j10) : androidx.compose.ui.unit.d0.n(j10);
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long L2(long j10, long j11, int i10) {
            androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
            if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
                return b(this.f17562a.t(a(j11)));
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
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i10 = aVar.f17567d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f17567d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f17565b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f17567d;
            if (i11 == 0) {
                ResultKt.n(obj);
                z<?> zVar = this.f17562a;
                float fC = c(j11);
                aVar.f17564a = j11;
                aVar.f17567d = 1;
                if (zVar.Q(fC, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = aVar.f17564a;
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
                    return b(this.f17562a.t(fA));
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
                int i10 = bVar.f17571d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f17571d = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            }
            Object obj = bVar.f17569b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = bVar.f17571d;
            if (i11 == 0) {
                ResultKt.n(obj);
                float fC = c(j10);
                float fK = this.f17562a.K();
                if (fC >= 0.0f || fK <= this.f17562a.u().e()) {
                    androidx.compose.ui.unit.d0.f37227b.getClass();
                    j10 = androidx.compose.ui.unit.d0.f37228c;
                } else {
                    z<?> zVar = this.f17562a;
                    bVar.f17568a = j10;
                    bVar.f17571d = 1;
                    if (zVar.Q(fC, bVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = bVar.f17568a;
                ResultKt.n(obj);
            }
            return androidx.compose.ui.unit.d0.b(j10);
        }
    }

    /* JADX INFO: compiled from: BottomSheetScaffold.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17572a;

        static {
            int[] iArr = new int[r4.values().length];
            try {
                iArr[r4.Collapsed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r4.Expanded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17572a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair A(q4 q4Var, final float f10, androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.c cVar) {
        r4 r4Var;
        final int iO = androidx.compose.ui.unit.c.o(cVar.x());
        final float fQ = (int) (vVar.q() & 4294967295L);
        d8 d8VarA = r.a(new Function1() { // from class: androidx.compose.material.y3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return i4.B(iO, f10, fQ, (e8) obj);
            }
        });
        int i10 = e.f17572a[q4Var.k().F().ordinal()];
        if (i10 == 1) {
            r4Var = r4.Collapsed;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            r4Var = r4.Expanded;
            if (!((qc) d8VarA).d(r4Var)) {
                r4Var = r4.Collapsed;
            }
        }
        return new Pair(d8VarA, r4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(int i10, float f10, float f11, e8 e8Var) {
        float f12 = i10;
        e8Var.a(r4.Collapsed, f12 - f10);
        if (f11 > 0.0f && f11 != f10) {
            e8Var.a(r4.Expanded, f12 - f11);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(final q4 q4Var, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.semantics.k0 k0Var) {
        if (q4Var.k().u().m() > 1) {
            if (q4Var.p()) {
                androidx.compose.ui.semantics.h0.s(k0Var, null, new Function0() { // from class: androidx.compose.material.a4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        i4.k(q4Var, r0Var);
                        return Boolean.TRUE;
                    }
                }, 1, null);
            } else {
                androidx.compose.ui.semantics.h0.h(k0Var, null, new Function0() { // from class: androidx.compose.material.b4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        i4.f(q4Var, r0Var);
                        return Boolean.TRUE;
                    }
                }, 1, null);
            }
        }
        return Unit.f107790a;
    }

    private static final boolean D(q4 q4Var, kotlinx.coroutines.r0 r0Var) {
        if (!q4Var.k().x().invoke(r4.Expanded).booleanValue()) {
            return true;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new a(q4Var, null), 3, null);
        return true;
    }

    private static final boolean E(q4 q4Var, kotlinx.coroutines.r0 r0Var) {
        if (!q4Var.k().x().invoke(r4.Collapsed).booleanValue()) {
            return true;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new b(q4Var, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 18831, key = 1065607095, startOffset = 18802)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit F(Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1065607095, i10, -1, "androidx.compose.material.BottomSheet.<anonymous> (BottomSheetScaffold.kt:440)");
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
    public static final Unit G(q4 q4Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, float f11, androidx.compose.ui.g0 g0Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        q(q4Var, z10, j5Var, f10, j10, j11, f11, g0Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.input.nestedscroll.a H(z<?> zVar, androidx.compose.foundation.gestures.u3 u3Var) {
        return new d(zVar, u3Var);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 10385, key = -1022285988, startOffset = 9952)
    @qd.l
    @androidx.compose.runtime.q
    public static final k4 L(@qd.m q4 q4Var, @qd.m gk gkVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        androidx.compose.runtime.h0 h0Var2;
        if ((i11 & 1) != 0) {
            h0Var2 = h0Var;
            q4Var = M(r4.Collapsed, null, null, h0Var2, 6, 6);
        } else {
            h0Var2 = h0Var;
        }
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var2.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new gk();
                h0Var2.h0(objR0);
            }
            gkVar = (gk) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1022285988, i10, -1, "androidx.compose.material.rememberBottomSheetScaffoldState (BottomSheetScaffold.kt:266)");
        }
        boolean z10 = true;
        boolean z11 = (((i10 & 14) ^ 6) > 4 && h0Var2.M(q4Var)) || (i10 & 6) == 4;
        if ((((i10 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var2.M(gkVar)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR02 = h0Var2.r0();
        if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new k4(q4Var, gkVar);
            h0Var2.h0(objR02);
        }
        k4 k4Var = (k4) objR02;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return k4Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 9348, key = 1808153344, startOffset = 8593)
    @qd.l
    @androidx.compose.runtime.q
    public static final q4 M(@qd.l final r4 r4Var, @qd.m final androidx.compose.animation.core.n<Float> nVar, @qd.m final Function1<? super r4, Boolean> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = r3.f18989a.a();
        }
        if ((i11 & 4) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new s3();
                h0Var.h0(objR0);
            }
            function1 = (Function1) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1808153344, i10, -1, "androidx.compose.material.rememberBottomSheetState (BottomSheetScaffold.kt:224)");
        }
        final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        Object[] objArr = {nVar};
        androidx.compose.runtime.saveable.d0<q4, ?> d0VarC = q4.f18817b.c(nVar, function1, eVar);
        boolean z10 = true;
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var.T(r4Var.ordinal())) || (i10 & 6) == 4) | h0Var.M(eVar) | h0Var.t0(nVar);
        if ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0Var.M(function1)) && (i10 & androidx.media3.exoplayer.i5.R0) != 256) {
            z10 = false;
        }
        boolean z11 = zM | z10;
        Object objR02 = h0Var.r0();
        if (z11 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function0() { // from class: androidx.compose.material.z3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return i4.p(r4Var, eVar, nVar, function1);
                }
            };
            h0Var.h0(objR02);
        }
        q4 q4Var = (q4) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return q4Var;
    }

    private static final boolean N(r4 r4Var) {
        return true;
    }

    private static final q4 O(r4 r4Var, androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.n nVar, Function1 function1) {
        return new q4(r4Var, eVar, nVar, function1);
    }

    public static /* synthetic */ boolean b(r4 r4Var) {
        return true;
    }

    public static /* synthetic */ boolean f(q4 q4Var, kotlinx.coroutines.r0 r0Var) {
        E(q4Var, r0Var);
        return true;
    }

    public static /* synthetic */ boolean k(q4 q4Var, kotlinx.coroutines.r0 r0Var) {
        D(q4Var, r0Var);
        return true;
    }

    public static q4 p(r4 r4Var, androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.n nVar, Function1 function1) {
        return new q4(r4Var, eVar, nVar, function1);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 18840, key = -426833549, startOffset = 16171)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void q(final q4 q4Var, final boolean z10, final androidx.compose.ui.graphics.j5 j5Var, final float f10, final long j10, final long j11, final float f11, androidx.compose.ui.g0 g0Var, final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-426833549);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(q4Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.M(j5Var) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.R(f10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.U(j10) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= h0VarA0.U(j11) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= h0VarA0.R(f11) ? 1048576 : 524288;
        }
        int i14 = i11 & 128;
        if (i14 != 0) {
            i12 |= 12582912;
            i13 = 1572864;
            g0Var2 = g0Var;
        } else {
            i13 = 1572864;
            g0Var2 = g0Var;
            if ((i10 & 12582912) == 0) {
                i12 |= h0VarA0.M(g0Var2) ? 8388608 : 4194304;
            }
        }
        if ((i10 & 100663296) == 0) {
            i12 |= h0VarA0.t0(function3) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            if (i14 != 0) {
                g0Var2 = androidx.compose.ui.g0.O;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-426833549, i12, -1, "androidx.compose.material.BottomSheet (BottomSheetScaffold.kt:387)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                h0VarA0.h0(objR0);
            }
            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
            final float fVa = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f11);
            z<r4> zVarK = q4Var.k();
            int i15 = i12;
            androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Vertical;
            int i16 = i15 & 14;
            boolean zR = h0VarA0.R(fVa) | (i16 == 4);
            Object objR02 = h0VarA0.r0();
            if (zR || objR02 == aVar.a()) {
                objR02 = new Function2() { // from class: androidx.compose.material.h4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return i4.A(q4Var, fVa, (androidx.compose.ui.unit.v) obj, (androidx.compose.ui.unit.c) obj2);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarE = r.e(r.h(g0Var2, zVarK, u3Var, (Function2) objR02), q4Var.k(), u3Var, z10, false, null, false, 56, null);
            boolean zT0 = (i16 == 4) | h0VarA0.t0(r0Var);
            Object objR03 = h0VarA0.r0();
            if (zT0 || objR03 == aVar.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material.t3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return i4.C(q4Var, r0Var, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR03);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarE, false, (Function1) objR03, 1, null);
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(1065607095, true, new Function2() { // from class: androidx.compose.material.u3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i4.F(function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0VarA0, 54);
            int i17 = i15 >> 6;
            int i18 = ((i15 >> 3) & org.objectweb.asm.w.Y1) | i13 | (i17 & 896) | (i17 & 7168) | (458752 & (i15 << 6));
            h0Var2 = h0VarA0;
            il.j(g0VarF, j5Var, j10, j11, null, f10, gVarE, h0Var2, i18, 16);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            final androidx.compose.ui.g0 g0Var3 = g0Var2;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.v3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i4.G(q4Var, z10, j5Var, f10, j10, j11, f11, g0Var3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    @androidx.compose.runtime.internal.k0(endOffset = 16110, key = 194495313, startOffset = 13233)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][_][androidx.compose.ui.UiComposable][_][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(@qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, @qd.m k4 k4Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, int i10, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, float f11, long j12, long j13, @qd.l final Function3<? super androidx.compose.foundation.layout.g8, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        k4 k4VarL;
        int i15;
        int i16;
        Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3F;
        int i17;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i18;
        int i19;
        int i20;
        boolean z11;
        int i21;
        int i22;
        long jC;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j14;
        final long j15;
        final Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        final int i23;
        final androidx.compose.ui.g0 g0Var3;
        final k4 k4Var2;
        final boolean z12;
        final float f12;
        final long j16;
        final long j17;
        final float f13;
        androidx.compose.runtime.o7 o7VarC0;
        int iB;
        androidx.compose.ui.graphics.j5 j5VarC;
        float fB;
        boolean z13;
        long jN;
        long jD;
        float fC;
        int i24;
        float f14;
        long j18;
        long j19;
        long j20;
        int i25;
        final float f15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(194495313);
        if ((i11 & 6) == 0) {
            i14 = (h0VarA0.t0(function3) ? 4 : 2) | i11;
        } else {
            i14 = i11;
        }
        int i26 = i13 & 2;
        if (i26 != 0) {
            i14 |= 48;
        } else {
            if ((i11 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i13 & 4) == 0) {
                    k4VarL = k4Var;
                    int i27 = h0VarA0.M(k4VarL) ? 256 : 128;
                    i14 |= i27;
                } else {
                    k4VarL = k4Var;
                }
                i14 |= i27;
            } else {
                k4VarL = k4Var;
            }
            i15 = i13 & 8;
            if (i15 == 0) {
                i14 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    i14 |= h0VarA0.t0(function2) ? 2048 : 1024;
                }
                i16 = i13 & 16;
                if (i16 == 0) {
                    if ((i11 & 24576) == 0) {
                        function3F = function32;
                        i14 |= h0VarA0.t0(function3F) ? 16384 : 8192;
                    }
                    i17 = i13 & 32;
                    if (i17 == 0) {
                        i14 |= n.c.f61245m;
                        function23 = function22;
                    } else {
                        function23 = function22;
                        if ((i11 & n.c.f61245m) == 0) {
                            i14 |= h0VarA0.t0(function23) ? 131072 : 65536;
                        }
                    }
                    i18 = i13 & 64;
                    if (i18 == 0) {
                        i14 |= 1572864;
                        i19 = i10;
                    } else {
                        i19 = i10;
                        if ((i11 & 1572864) == 0) {
                            i14 |= h0VarA0.T(i19) ? 1048576 : 524288;
                        }
                    }
                    i20 = i13 & 128;
                    if (i20 == 0) {
                        i14 |= 12582912;
                        z11 = z10;
                    } else {
                        z11 = z10;
                        if ((i11 & 12582912) == 0) {
                            i14 |= h0VarA0.P(z11) ? 8388608 : 4194304;
                        }
                    }
                    if ((i11 & 100663296) == 0) {
                        i14 |= ((i13 & 256) == 0 && h0VarA0.M(j5Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((i11 & 805306368) == 0) {
                        i14 |= ((i13 & 512) == 0 && h0VarA0.R(f10)) ? 536870912 : 268435456;
                    }
                    if ((i12 & 6) != 0) {
                        i21 = i12 | (((i13 & 1024) == 0 && h0VarA0.U(j10)) ? 4 : 2);
                    } else {
                        i21 = i12;
                    }
                    if ((i12 & 48) != 0) {
                        i21 |= ((i13 & 2048) == 0 && h0VarA0.U(j11)) ? 32 : 16;
                    }
                    int i28 = i21;
                    if ((i12 & androidx.media3.exoplayer.i5.R0) != 0) {
                        i22 = i28 | (((i13 & 4096) == 0 && h0VarA0.R(f11)) ? 256 : 128);
                    } else {
                        i22 = i28;
                    }
                    if ((i12 & 3072) != 0) {
                        jC = j12;
                        i22 |= ((i13 & 8192) == 0 && h0VarA0.U(jC)) ? 2048 : 1024;
                    } else {
                        jC = j12;
                    }
                    if ((i12 & 24576) == 0) {
                        i22 |= ((i13 & 16384) == 0 && h0VarA0.U(j13)) ? 16384 : 8192;
                    }
                    if ((i12 & n.c.f61245m) == 0) {
                        i22 |= h0VarA0.t0(function33) ? 131072 : 65536;
                    }
                    if (h0VarA0.r((306783379 & i14) == 306783378 || (i22 & 74899) != 74898, i14 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        function24 = function2;
                        j5Var2 = j5Var;
                        j14 = j13;
                        j15 = jC;
                        function34 = function3F;
                        function25 = function23;
                        i23 = i19;
                        g0Var3 = g0Var2;
                        k4Var2 = k4VarL;
                        z12 = z11;
                        f12 = f10;
                        j16 = j10;
                        j17 = j11;
                        f13 = f11;
                    } else {
                        h0VarA0.u0();
                        if ((i11 & 1) == 0 || h0VarA0.H()) {
                            if (i26 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if ((i13 & 4) != 0) {
                                i14 &= -897;
                                k4VarL = L(null, null, h0VarA0, 0, 3);
                            }
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26 = i15 != 0 ? null : function2;
                            if (i16 != 0) {
                                function3F = l6.f18031a.f();
                            }
                            if (i17 != 0) {
                                function23 = null;
                            }
                            if (i18 != 0) {
                                eb.f16843b.getClass();
                                iB = eb.b();
                            } else {
                                iB = i19;
                            }
                            if (i20 != 0) {
                                z11 = true;
                            }
                            if ((i13 & 256) != 0) {
                                j5VarC = sc.f19294a.b(h0VarA0, 6).c();
                                i14 &= -234881025;
                            } else {
                                j5VarC = j5Var;
                            }
                            if ((i13 & 512) != 0) {
                                fB = r3.f18989a.b();
                                i14 &= -1879048193;
                            } else {
                                fB = f10;
                            }
                            if ((i13 & 1024) != 0) {
                                i22 &= -15;
                                z13 = z11;
                                jN = sc.f19294a.a(h0VarA0, 6).n();
                            } else {
                                z13 = z11;
                                jN = j10;
                            }
                            if ((i13 & 2048) != 0) {
                                jD = c6.d(jN, h0VarA0, i22 & 14);
                                i22 &= -113;
                            } else {
                                jD = j11;
                            }
                            int i29 = i22;
                            function2 = function26;
                            if ((i13 & 4096) != 0) {
                                fC = r3.f18989a.c();
                                i29 &= -897;
                            } else {
                                fC = f11;
                            }
                            float f16 = fC;
                            if ((i13 & 8192) != 0) {
                                jC = sc.f19294a.a(h0VarA0, 6).c();
                                i24 = i29 & (-7169);
                            } else {
                                i24 = i29;
                            }
                            if ((i13 & 16384) != 0) {
                                long jD2 = c6.d(jC, h0VarA0, (i24 >> 9) & 14);
                                i24 &= -57345;
                                f14 = f16;
                                j18 = jD2;
                            } else {
                                f14 = f16;
                                j18 = j13;
                            }
                            j19 = jC;
                            j20 = jN;
                            z11 = z13;
                            i25 = i14;
                        } else {
                            h0VarA0.E();
                            if ((i13 & 4) != 0) {
                                i14 &= -897;
                            }
                            if ((i13 & 256) != 0) {
                                i14 &= -234881025;
                            }
                            if ((i13 & 512) != 0) {
                                i14 &= -1879048193;
                            }
                            if ((i13 & 1024) != 0) {
                                i22 &= -15;
                            }
                            if ((i13 & 2048) != 0) {
                                i22 &= -113;
                            }
                            i24 = i22;
                            if ((i13 & 4096) != 0) {
                                i24 &= -897;
                            }
                            if ((i13 & 8192) != 0) {
                                i24 &= -7169;
                            }
                            if ((i13 & 16384) != 0) {
                                i24 &= -57345;
                            }
                            fB = f10;
                            jD = j11;
                            f14 = f11;
                            j18 = j13;
                            j19 = jC;
                            i25 = i14;
                            iB = i19;
                            j5VarC = j5Var;
                            j20 = j10;
                        }
                        int i30 = i24;
                        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27 = function2;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            f15 = fB;
                            androidx.compose.runtime.j0.Q(194495313, i25, i30, "androidx.compose.material.BottomSheetScaffold (BottomSheetScaffold.kt:336)");
                        } else {
                            f15 = fB;
                        }
                        final float f17 = f14;
                        final long j21 = j20;
                        final Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35 = function3F;
                        final int i31 = iB;
                        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28 = function23;
                        final androidx.compose.ui.graphics.j5 j5Var3 = j5VarC;
                        final k4 k4Var3 = k4VarL;
                        final boolean z14 = z11;
                        final long j22 = jD;
                        float f18 = f15;
                        int i32 = i30 >> 3;
                        long j23 = j19;
                        long j24 = j18;
                        il.j(androidx.compose.foundation.layout.u9.f(g0Var2, 0.0f, 1, null), null, j23, j24, null, 0.0f, androidx.compose.runtime.internal.a0.e(-747577963, true, new Function2() { // from class: androidx.compose.material.w3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return i4.u(k4Var3, function27, function28, f17, i31, function33, z14, j5Var3, f15, j21, j22, function3, function35, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54), h0VarA0, (i32 & 7168) | (i32 & 896) | 1572864, 50);
                        h0Var2 = h0VarA0;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        function24 = function27;
                        k4Var2 = k4VarL;
                        z12 = z11;
                        j14 = j24;
                        j17 = j22;
                        f13 = f17;
                        function25 = function23;
                        f12 = f18;
                        function34 = function3F;
                        i23 = iB;
                        j5Var2 = j5VarC;
                        g0Var3 = g0Var2;
                        j16 = j21;
                        j15 = j23;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.x3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return i4.z(function3, g0Var3, k4Var2, function24, function34, function25, i23, z12, j5Var2, f12, j16, j17, f13, j15, j14, function33, i11, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i14 |= 24576;
                function3F = function32;
                i17 = i13 & 32;
                if (i17 == 0) {
                }
                i18 = i13 & 64;
                if (i18 == 0) {
                }
                i20 = i13 & 128;
                if (i20 == 0) {
                }
                if ((i11 & 100663296) == 0) {
                }
                if ((i11 & 805306368) == 0) {
                }
                if ((i12 & 6) != 0) {
                }
                if ((i12 & 48) != 0) {
                }
                int i282 = i21;
                if ((i12 & androidx.media3.exoplayer.i5.R0) != 0) {
                }
                if ((i12 & 3072) != 0) {
                }
                if ((i12 & 24576) == 0) {
                }
                if ((i12 & n.c.f61245m) == 0) {
                }
                if (h0VarA0.r((306783379 & i14) == 306783378 || (i22 & 74899) != 74898, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            i16 = i13 & 16;
            if (i16 == 0) {
            }
            function3F = function32;
            i17 = i13 & 32;
            if (i17 == 0) {
            }
            i18 = i13 & 64;
            if (i18 == 0) {
            }
            i20 = i13 & 128;
            if (i20 == 0) {
            }
            if ((i11 & 100663296) == 0) {
            }
            if ((i11 & 805306368) == 0) {
            }
            if ((i12 & 6) != 0) {
            }
            if ((i12 & 48) != 0) {
            }
            int i2822 = i21;
            if ((i12 & androidx.media3.exoplayer.i5.R0) != 0) {
            }
            if ((i12 & 3072) != 0) {
            }
            if ((i12 & 24576) == 0) {
            }
            if ((i12 & n.c.f61245m) == 0) {
            }
            if (h0VarA0.r((306783379 & i14) == 306783378 || (i22 & 74899) != 74898, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i15 = i13 & 8;
        if (i15 == 0) {
        }
        i16 = i13 & 16;
        if (i16 == 0) {
        }
        function3F = function32;
        i17 = i13 & 32;
        if (i17 == 0) {
        }
        i18 = i13 & 64;
        if (i18 == 0) {
        }
        i20 = i13 & 128;
        if (i20 == 0) {
        }
        if ((i11 & 100663296) == 0) {
        }
        if ((i11 & 805306368) == 0) {
        }
        if ((i12 & 6) != 0) {
        }
        if ((i12 & 48) != 0) {
        }
        int i28222 = i21;
        if ((i12 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i12 & 3072) != 0) {
        }
        if ((i12 & 24576) == 0) {
        }
        if ((i12 & n.c.f61245m) == 0) {
        }
        if (h0VarA0.r((306783379 & i14) == 306783378 || (i22 & 74899) != 74898, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 22795, key = 757616750, startOffset = 19380)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_][_][_][_]]")
    @androidx.compose.runtime.q
    private static final void s(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, final float f10, final Function0<Float> function0, final int i10, final q4 q4Var, androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(757616750);
        if ((i11 & 6) == 0) {
            i12 = i11 | (h0VarA0.t0(function2) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= h0VarA0.t0(function23) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= h0VarA0.t0(function24) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= h0VarA0.t0(function25) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= h0VarA0.R(f10) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            i12 |= h0VarA0.t0(function0) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i12 |= h0VarA0.T(i10) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i12 |= h0VarA0.M(q4Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        int i13 = i12;
        if (h0VarA0.r((i13 & 38347923) != 38347922, i13 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(757616750, i13, -1, "androidx.compose.material.BottomSheetScaffoldLayout (BottomSheetScaffold.kt:469)");
            }
            List listQ = CollectionsKt.Q(function2 == null ? l6.f18031a.d() : function2, function22, function23, function24 == null ? l6.f18031a.e() : function24, function25);
            boolean z10 = ((3670016 & i13) == 1048576) | ((29360128 & i13) == 8388608) | ((458752 & i13) == 131072) | ((i13 & 234881024) == 67108864);
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new c(function0, i10, f10, q4Var);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.m1 m1Var = (androidx.compose.ui.layout.m1) objR0;
            g0.a aVar = androidx.compose.ui.g0.O;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2E = androidx.compose.ui.layout.s0.e(listQ);
            boolean zM = h0VarA0.M(m1Var);
            Object objR02 = h0VarA0.r0();
            if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new androidx.compose.ui.layout.n1(m1Var);
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR02;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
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
            Function2 function2A = n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0VarA0, iJ, function2A);
            }
            ((androidx.compose.runtime.internal.z) function2E).invoke(h0VarA0, j.a(aVar2, h0VarA0, g0VarN, 0));
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.c4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i4.t(function2, function22, function23, function24, function25, f10, function0, i10, q4Var, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, float f10, Function0 function0, int i10, q4 q4Var, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        s(function2, function22, function23, function24, function25, f10, function0, i10, q4Var, h0Var, androidx.compose.runtime.n6.a(i11 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 16108, key = -747577963, startOffset = 14316)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit u(final k4 k4Var, Function2 function2, Function2 function22, final float f10, int i10, final Function3 function3, final boolean z10, final androidx.compose.ui.graphics.j5 j5Var, final float f11, final long j10, final long j11, final Function3 function32, final Function3 function33, androidx.compose.runtime.h0 h0Var, int i11) {
        if (h0Var.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-747577963, i11, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous> (BottomSheetScaffold.kt:338)");
            }
            q4 q4VarA = k4Var.a();
            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(601061661, true, new Function2() { // from class: androidx.compose.material.d4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i4.v(function3, f10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54);
            androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(1835125948, true, new Function2() { // from class: androidx.compose.material.e4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i4.w(z10, k4Var, f10, j5Var, f11, j10, j11, function32, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54);
            androidx.compose.runtime.internal.g gVarE3 = androidx.compose.runtime.internal.a0.e(8287226, true, new Function2() { // from class: androidx.compose.material.f4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i4.x(function33, k4Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54);
            boolean zM = h0Var.M(k4Var);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material.g4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(i4.y(k4Var));
                    }
                };
                h0Var.h0(objR0);
            }
            s(function2, gVarE, gVarE2, function22, gVarE3, f10, (Function0) objR0, i10, q4VarA, h0Var, 25008);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 14453, key = 601061661, startOffset = 14401)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit v(Function3 function3, float f10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(601061661, i10, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:340)");
            }
            function3.r(androidx.compose.foundation.layout.d8.j(0.0f, 0.0f, 0.0f, f10, 7, null), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 15701, key = 1835125948, startOffset = 14481)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit w(boolean z10, k4 k4Var, float f10, androidx.compose.ui.graphics.j5 j5Var, float f11, long j10, long j11, Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.ui.g0 g0VarB;
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1835125948, i10, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:342)");
            }
            if (z10) {
                h0Var.N(-401495582);
                g0.a aVar = androidx.compose.ui.g0.O;
                boolean zM = h0Var.M(k4Var.a().k());
                Object objR0 = h0Var.r0();
                if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    d dVar = new d(k4Var.a().k(), androidx.compose.foundation.gestures.u3.Vertical);
                    h0Var.h0(dVar);
                    objR0 = dVar;
                }
                g0VarB = androidx.compose.ui.input.nestedscroll.d.b(aVar, (androidx.compose.ui.input.nestedscroll.a) objR0, null, 2, null);
                h0Var.J();
            } else {
                h0Var.N(-1675503260);
                h0Var.J();
                g0VarB = androidx.compose.ui.g0.O;
            }
            q(k4Var.a(), z10, j5Var, f11, j10, j11, f10, androidx.compose.foundation.layout.u9.n(androidx.compose.foundation.layout.u9.h(g0VarB, 0.0f, 1, null), f10, 0.0f, 2, null), function3, h0Var, 0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 15836, key = 8287226, startOffset = 15787)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit x(Function3 function3, k4 k4Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(8287226, i10, -1, "androidx.compose.material.BottomSheetScaffold.<anonymous>.<anonymous> (BottomSheetScaffold.kt:366)");
            }
            function3.r(k4Var.b(), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float y(k4 k4Var) {
        return k4Var.a().s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(Function3 function3, androidx.compose.ui.g0 g0Var, k4 k4Var, Function2 function2, Function3 function32, Function2 function22, int i10, boolean z10, androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, float f11, long j12, long j13, Function3 function33, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        r(function3, g0Var, k4Var, function2, function32, function22, i10, z10, j5Var, f10, j10, j11, f11, j12, j13, function33, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12), i13);
        return Unit.f107790a;
    }
}
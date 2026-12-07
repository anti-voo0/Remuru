package androidx.compose.material;

import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: BackdropScaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001aO\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aG\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aï\u0001\u0010+\u001a\u00020\u00132\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\f2\u0019\b\u0002\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00130\u0007¢\u0006\u0002\b\u00142\b\b\u0002\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\b2\b\b\u0002\u0010!\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020\u001d2\b\b\u0002\u0010(\u001a\u00020\"2\b\b\u0002\u0010)\u001a\u00020\"2\b\b\u0002\u0010*\u001a\u00020\"H\u0007¢\u0006\u0004\b+\u0010,\u001a-\u00100\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\"2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010/\u001a\u00020\bH\u0003¢\u0006\u0004\b0\u00101\u001a=\u00104\u001a\u00020\u00132\u0006\u00102\u001a\u00020\u00002\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\u0011\u00103\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u0014H\u0003¢\u0006\u0004\b4\u00105\u001a]\u0010;\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00182\u0011\u00106\u001a\r\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0002\b\u00142\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002070\u00072\u001d\u0010:\u001a\u0019\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001309¢\u0006\u0002\b\u0014H\u0003¢\u0006\u0004\b;\u0010<\u001a#\u0010B\u001a\u00020A2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030=2\u0006\u0010@\u001a\u00020?H\u0000¢\u0006\u0004\bB\u0010C\"\u0014\u0010F\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010E\"\u0014\u0010H\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010E\"\u0014\u0010J\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010E¨\u0006M²\u0006\f\u0010K\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010L\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/m2;", "initialValue", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "", "confirmValueChange", "Landroidx/compose/material/gk;", "snackbarHostState", "Landroidx/compose/material/l2;", "N", "(Landroidx/compose/material/m2;Landroidx/compose/ui/unit/e;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/gk;)Landroidx/compose/material/l2;", "confirmStateChange", "p0", "(Landroidx/compose/material/m2;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;Landroidx/compose/material/gk;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/l2;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "appBar", "backLayerContent", "frontLayerContent", "Landroidx/compose/ui/g0;", "modifier", "scaffoldState", "snackbarHost", "gesturesEnabled", "Landroidx/compose/ui/unit/i;", "peekHeight", "headerHeight", "persistentAppBar", "stickyFrontLayer", "Landroidx/compose/ui/graphics/h2;", "backLayerBackgroundColor", "backLayerContentColor", "Landroidx/compose/ui/graphics/j5;", "frontLayerShape", "frontLayerElevation", "frontLayerBackgroundColor", "frontLayerContentColor", "frontLayerScrimColor", "M", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/material/l2;Lkotlin/jvm/functions/Function3;ZFFZZJJLandroidx/compose/ui/graphics/j5;FJJJLandroidx/compose/runtime/h0;III)V", "color", "onDismiss", "visible", "j0", "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/h0;I)V", "target", "content", "D", "(Landroidx/compose/material/m2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "backLayer", "Landroidx/compose/ui/unit/c;", "calculateBackLayerConstraints", "Lkotlin/Function2;", "frontLayer", "d0", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/material/z;", "state", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/ui/input/nestedscroll/a;", "i0", "(Landroidx/compose/material/z;Landroidx/compose/foundation/gestures/u3;)Landroidx/compose/ui/input/nestedscroll/a;", "a", "F", "AnimationSlideOffset", "b", "VelocityThreshold", "c", "PositionalThreshold", "alpha", "animationProgress", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBackdropScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackdropScaffold.kt\nandroidx/compose/material/BackdropScaffoldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 13 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 14 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 15 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 17 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 18 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,696:1\n1047#2,6:697\n1047#2,6:703\n1047#2,6:710\n1047#2,6:717\n1047#2,6:726\n1047#2,6:733\n1047#2,6:739\n1047#2,6:784\n1047#2,6:790\n1047#2,6:837\n1047#2,6:843\n1047#2,6:894\n1047#2,6:941\n1047#2,6:951\n1047#2,3:1047\n1050#2,3:1051\n75#3:709\n75#3:716\n75#3:723\n75#3:725\n75#3:745\n1#4:724\n635#5:732\n70#6:746\n66#6,10:747\n70#6:796\n67#6,9:797\n77#6:836\n70#6:849\n67#6,9:850\n77#6:889\n77#6:893\n70#6:904\n67#6,9:905\n77#6:950\n70#6:958\n68#6,8:959\n77#6:997\n79#7,6:757\n86#7,3:772\n89#7,2:781\n79#7,6:806\n86#7,3:821\n89#7,2:830\n93#7:835\n79#7,6:859\n86#7,3:874\n89#7,2:883\n93#7:888\n93#7:892\n79#7,6:914\n86#7,3:929\n89#7,2:938\n93#7:949\n79#7,6:967\n86#7,3:982\n89#7,2:991\n93#7:996\n79#7,6:1009\n86#7,3:1024\n89#7,2:1033\n93#7:1038\n347#8,9:763\n356#8:783\n347#8,9:812\n356#8,3:832\n347#8,9:865\n356#8,3:885\n357#8,2:890\n347#8,9:920\n356#8:940\n357#8,2:947\n347#8,9:973\n356#8,3:993\n347#8,9:1015\n356#8,3:1035\n4206#9,6:775\n4206#9,6:824\n4206#9,6:877\n4206#9,6:932\n4206#9,6:985\n4206#9,6:1027\n59#10:900\n59#10:902\n90#11:901\n90#11:903\n113#12:957\n113#12:1118\n113#12:1119\n113#12:1120\n87#13:998\n83#13,10:999\n94#13:1039\n615#14:1040\n612#14,6:1041\n613#15:1050\n85#16:1054\n85#16:1095\n65#17,10:1055\n65#17,10:1065\n65#17,10:1075\n65#17,10:1085\n34#18,6:1096\n150#18,3:1102\n34#18,6:1105\n153#18:1111\n34#18,6:1112\n*S KotlinDebug\n*F\n+ 1 BackdropScaffold.kt\nandroidx/compose/material/BackdropScaffoldKt\n*L\n256#1:697,6\n257#1:703,6\n271#1:710,6\n367#1:717,6\n387#1:726,6\n500#1:733,6\n504#1:739,6\n532#1:784,6\n539#1:790,6\n549#1:837,6\n556#1:843,6\n575#1:894,6\n464#1:941,6\n438#1:951,6\n395#1:1047,3\n395#1:1051,3\n259#1:709\n366#1:716\n369#1:723\n370#1:725\n528#1:745\n495#1:732\n530#1:746\n530#1:747,10\n531#1:796\n531#1:797,9\n531#1:836\n547#1:849\n547#1:850,9\n547#1:889\n530#1:893\n460#1:904\n460#1:905,9\n460#1:950\n475#1:958\n475#1:959,8\n475#1:997\n530#1:757,6\n530#1:772,3\n530#1:781,2\n531#1:806,6\n531#1:821,3\n531#1:830,2\n531#1:835\n547#1:859,6\n547#1:874,3\n547#1:883,2\n547#1:888\n530#1:892\n460#1:914,6\n460#1:929,3\n460#1:938,2\n460#1:949\n475#1:967,6\n475#1:982,3\n475#1:991,2\n475#1:996\n375#1:1009,6\n375#1:1024,3\n375#1:1033,2\n375#1:1038\n530#1:763,9\n530#1:783\n531#1:812,9\n531#1:832,3\n547#1:865,9\n547#1:885,3\n530#1:890,2\n460#1:920,9\n460#1:940\n460#1:947,2\n475#1:973,9\n475#1:993,3\n375#1:1015,9\n375#1:1035,3\n530#1:775,6\n531#1:824,6\n547#1:877,6\n460#1:932,6\n475#1:985,6\n375#1:1027,6\n415#1:900\n416#1:902\n415#1:901\n416#1:903\n483#1:957\n636#1:1118\n637#1:1119\n638#1:1120\n375#1:998\n375#1:999,10\n375#1:1039\n395#1:1040\n395#1:1041,6\n395#1:1050\n497#1:1054\n524#1:1095\n533#1:1055,10\n540#1:1065,10\n550#1:1075,10\n557#1:1085,10\n596#1:1096,6\n585#1:1102,3\n585#1:1105,6\n585#1:1111\n589#1:1112,6\n*E\n"})
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f16795a = 20;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f16796b = 125;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f16797c = 56;

    /* JADX INFO: compiled from: BackdropScaffold.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$1$1", f = "BackdropScaffold.kt", i = {}, l = {442}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l2 f16799b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l2 l2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f16799b = l2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f16799b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16798a;
            if (i10 == 0) {
                ResultKt.n(obj);
                l2 l2Var = this.f16799b;
                this.f16798a = 1;
                if (l2Var.t(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: BackdropScaffold.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$2$1$2$1", f = "BackdropScaffold.kt", i = {}, l = {449}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16800a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l2 f16801b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l2 l2Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f16801b = l2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f16801b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16800a;
            if (i10 == 0) {
                ResultKt.n(obj);
                l2 l2Var = this.f16801b;
                this.f16800a = 1;
                if (l2Var.g(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: BackdropScaffold.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.BackdropScaffoldKt$BackdropScaffold$2$1$3$1$1$1$1", f = "BackdropScaffold.kt", i = {}, l = {466}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16802a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l2 f16803b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(l2 l2Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f16803b = l2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f16803b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f16802a;
            if (i10 == 0) {
                ResultKt.n(obj);
                l2 l2Var = this.f16803b;
                this.f16802a = 1;
                if (l2Var.g(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: BackdropScaffold.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"androidx/compose/material/e2$d", "Landroidx/compose/ui/input/nestedscroll/a;", "", "Lo0/g;", "b", "(F)J", "Landroidx/compose/ui/unit/d0;", "c", "(J)F", "a", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBackdropScaffold.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackdropScaffold.kt\nandroidx/compose/material/BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,696:1\n30#2:697\n53#3,3:698\n60#3:702\n70#3:705\n65#4:701\n69#4:704\n22#5:703\n*S KotlinDebug\n*F\n+ 1 BackdropScaffold.kt\nandroidx/compose/material/BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1\n*L\n685#1:697\n685#1:698,3\n694#1:702\n694#1:705\n694#1:701\n694#1:704\n694#1:703\n*E\n"})
    public static final class d implements androidx.compose.ui.input.nestedscroll.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ z<?> f16804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.gestures.u3 f16805b;

        /* JADX INFO: compiled from: BackdropScaffold.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1", f = "BackdropScaffold.kt", i = {0}, l = {680}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"}, v = 1)
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f16806a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f16807b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f16809d;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f16807b = obj;
                this.f16809d |= Integer.MIN_VALUE;
                return d.this.M0(0L, 0L, this);
            }
        }

        /* JADX INFO: compiled from: BackdropScaffold.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.BackdropScaffoldKt$ConsumeSwipeNestedScrollConnection$1", f = "BackdropScaffold.kt", i = {0}, l = {671}, m = "onPreFling-QWom1Mo", n = {"available"}, s = {"J$0"}, v = 1)
        static final class b extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f16810a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f16811b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f16813d;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f16811b = obj;
                this.f16813d |= Integer.MIN_VALUE;
                return d.this.k5(0L, this);
            }
        }

        d(z<?> zVar, androidx.compose.foundation.gestures.u3 u3Var) {
            this.f16804a = zVar;
            this.f16805b = u3Var;
        }

        @JvmName(name = "offsetToFloat")
        private final float a(long j10) {
            return Float.intBitsToFloat((int) (this.f16805b == androidx.compose.foundation.gestures.u3.Horizontal ? j10 >> 32 : j10 & 4294967295L));
        }

        private final long b(float f10) {
            androidx.compose.foundation.gestures.u3 u3Var = this.f16805b;
            float f11 = u3Var == androidx.compose.foundation.gestures.u3.Horizontal ? f10 : 0.0f;
            if (u3Var != androidx.compose.foundation.gestures.u3.Vertical) {
                f10 = 0.0f;
            }
            return (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        }

        @JvmName(name = "velocityToFloat")
        private final float c(long j10) {
            return this.f16805b == androidx.compose.foundation.gestures.u3.Horizontal ? androidx.compose.ui.unit.d0.l(j10) : androidx.compose.ui.unit.d0.n(j10);
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long L2(long j10, long j11, int i10) {
            androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
            if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
                return b(this.f16804a.t(a(j11)));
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
                int i10 = aVar.f16809d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f16809d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f16807b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f16809d;
            if (i11 == 0) {
                ResultKt.n(obj);
                z<?> zVar = this.f16804a;
                float fC = c(j11);
                aVar.f16806a = j11;
                aVar.f16809d = 1;
                if (zVar.Q(fC, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = aVar.f16806a;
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
                    return b(this.f16804a.t(fA));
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
                int i10 = bVar.f16813d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f16813d = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            }
            Object obj = bVar.f16811b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = bVar.f16813d;
            if (i11 == 0) {
                ResultKt.n(obj);
                float fC = c(j10);
                float fK = this.f16804a.K();
                if (fC >= 0.0f || fK <= this.f16804a.u().e()) {
                    androidx.compose.ui.unit.d0.f37227b.getClass();
                    j10 = androidx.compose.ui.unit.d0.f37228c;
                } else {
                    z<?> zVar = this.f16804a;
                    bVar.f16810a = j10;
                    bVar.f16813d = 1;
                    if (zVar.Q(fC, bVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = bVar.f16810a;
                ResultKt.n(obj);
            }
            return androidx.compose.ui.unit.d0.b(j10);
        }
    }

    /* JADX INFO: compiled from: BackdropScaffold.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class e implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f16814a;

        e(Function0<Unit> function0) {
            this.f16814a = function0;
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
            final Function0<Unit> function0 = this.f16814a;
            Object objO = androidx.compose.foundation.gestures.j5.o(n0Var, null, null, null, new Function1() { // from class: androidx.compose.material.f2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    function0.invoke();
                    return Unit.f107790a;
                }
            }, continuation, 7, null);
            return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BackdropScaffold.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16815a;

        static {
            int[] iArr = new int[m2.values().length];
            try {
                iArr[m2.Concealed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m2.Revealed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16815a = iArr;
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 24821, key = 2129748230, startOffset = 22812)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void D(final m2 m2Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2129748230);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.T(m2Var.ordinal()) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function22) ? 256 : 128;
        }
        int i12 = i11;
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2129748230, i12, -1, "androidx.compose.material.BackLayerTransition (BackdropScaffold.kt:519)");
            }
            final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(m2Var == m2.Revealed ? 0.0f : 2.0f, new androidx.compose.animation.core.a4(0, 0, null, 7, null), 0.0f, null, null, h0VarA0, 48, 28);
            final float fVa = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f16795a);
            g0.a aVar = androidx.compose.ui.g0.O;
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, aVar);
            g.a aVar3 = androidx.compose.ui.node.g.S;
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
            boolean zM = h0VarA0.M(d9VarF);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function3() { // from class: androidx.compose.material.w1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object r(Object obj, Object obj2, Object obj3) {
                        return e2.F(d9VarF, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.v0.a(aVar, (Function3) objR0);
            boolean zM2 = h0VarA0.M(d9VarF) | h0VarA0.R(fVa);
            Object objR02 = h0VarA0.r0();
            if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material.x1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return e2.H(fVa, d9VarF, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.graphics.i3.c(g0VarA, (Function1) objR02);
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarC);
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
            function2.invoke(h0VarA0, Integer.valueOf((i12 >> 3) & 14));
            h0VarA0.y();
            boolean zM3 = h0VarA0.M(d9VarF);
            Object objR03 = h0VarA0.r0();
            if (zM3 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function3() { // from class: androidx.compose.material.y1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object r(Object obj, Object obj2, Object obj3) {
                        return e2.I(d9VarF, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
                    }
                };
                h0VarA0.h0(objR03);
            }
            androidx.compose.ui.g0 g0VarA2 = androidx.compose.ui.layout.v0.a(aVar, (Function3) objR03);
            boolean zM4 = h0VarA0.M(d9VarF) | h0VarA0.R(fVa);
            Object objR04 = h0VarA0.r0();
            if (zM4 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                objR04 = new Function1() { // from class: androidx.compose.material.z1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return e2.K(fVa, d9VarF, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0VarA0.h0(objR04);
            }
            androidx.compose.ui.g0 g0VarC2 = androidx.compose.ui.graphics.i3.c(g0VarA2, (Function1) objR04);
            androidx.compose.ui.layout.f1 f1VarK3 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarC2);
            Function0<androidx.compose.ui.node.g> function0B3 = aVar3.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B3);
            } else {
                h0VarA0.v();
            }
            Function2 function2A3 = n.a(aVar3, h0VarA0, f1VarK3, h0VarA0, z0VarU3);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                o.a(iJ3, h0VarA0, iJ3, function2A3);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar3.g());
            function22.invoke(h0VarA0, Integer.valueOf((i12 >> 6) & 14));
            h0VarA0.y();
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.a2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e2.L(m2Var, function2, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float E(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 F(androidx.compose.runtime.d9 d9Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final float fE = E(d9Var) - 1;
        if (fE < 0.0f) {
            fE = 0.0f;
        }
        if (fE > 1.0f) {
            fE = 1.0f;
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material.v1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e2.G(t2VarZ0, fE, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(androidx.compose.ui.layout.t2 t2Var, float f10, t2.a aVar) {
        aVar.O(t2Var, 0, 0, f10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(float f10, androidx.compose.runtime.d9 d9Var, androidx.compose.ui.graphics.j3 j3Var) {
        float f11 = 1;
        float fE = E(d9Var) - f11;
        if (fE < 0.0f) {
            fE = 0.0f;
        }
        if (fE > 1.0f) {
            fE = 1.0f;
        }
        j3Var.setAlpha(fE);
        j3Var.n((f11 - fE) * f10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 I(androidx.compose.runtime.d9 d9Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final float fE = 1 - E(d9Var);
        if (fE < 0.0f) {
            fE = 0.0f;
        }
        if (fE > 1.0f) {
            fE = 1.0f;
        }
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material.b2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e2.J(t2VarZ0, fE, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(androidx.compose.ui.layout.t2 t2Var, float f10, t2.a aVar) {
        aVar.O(t2Var, 0, 0, f10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(float f10, androidx.compose.runtime.d9 d9Var, androidx.compose.ui.graphics.j3 j3Var) {
        float f11 = 1;
        float fE = f11 - E(d9Var);
        if (fE < 0.0f) {
            fE = 0.0f;
        }
        if (fE > 1.0f) {
            fE = 1.0f;
        }
        j3Var.setAlpha(fE);
        j3Var.n((f11 - fE) * f10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(m2 m2Var, Function2 function2, Function2 function22, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        D(m2Var, function2, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:309:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0114  */
    @androidx.compose.runtime.internal.k0(endOffset = 21948, key = -1364899063, startOffset = 15659)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void M(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.ui.g0 g0Var, @qd.m l2 l2Var, @qd.m Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, boolean z10, float f10, float f11, boolean z11, boolean z12, long j10, long j11, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f12, long j12, long j13, long j14, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        int i14;
        Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i15;
        boolean z13;
        float f13;
        float f14;
        int i16;
        int i17;
        int i18;
        int i19;
        final androidx.compose.ui.g0 g0Var2;
        final l2 l2Var2;
        final float f15;
        final float f16;
        final boolean z14;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final float f17;
        final long j15;
        final long j16;
        final long j17;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z15;
        final Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final boolean z16;
        final long j18;
        final long j19;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        int i20;
        final l2 l2VarP0;
        float f18;
        float fE;
        final boolean z17;
        long j20;
        long jD;
        androidx.compose.ui.graphics.j5 j5VarD;
        float fB;
        float f19;
        long jN;
        long jD2;
        int i21;
        final Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        int i22;
        final boolean z18;
        long j21;
        final androidx.compose.ui.g0 g0Var4;
        int i23;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final float f20;
        final long jC;
        final long j22;
        final boolean z19;
        long j23;
        final long j24;
        int i24;
        int i25;
        final androidx.compose.ui.unit.e eVar;
        boolean zM;
        Object objR0;
        final float fVa;
        boolean zR;
        Object objR02;
        int i26;
        int i27;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1364899063);
        if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.t0(function23) ? 256 : 128;
        }
        int i28 = i12 & 8;
        int i29 = 1024;
        if (i28 == 0) {
            if ((i10 & 3072) == 0) {
                i13 |= h0VarA0.M(g0Var) ? 2048 : 1024;
            }
            int i30 = 8192;
            if ((i10 & 24576) == 0) {
                i13 |= ((i12 & 16) == 0 && h0VarA0.M(l2Var)) ? 16384 : 8192;
            }
            i14 = i12 & 32;
            if (i14 == 0) {
                i13 |= n.c.f61245m;
                function32 = function3;
            } else {
                function32 = function3;
                if ((i10 & n.c.f61245m) == 0) {
                    i13 |= h0VarA0.t0(function32) ? 131072 : 65536;
                }
            }
            i15 = i12 & 64;
            int i31 = 524288;
            if (i15 == 0) {
                i13 |= 1572864;
                z13 = z10;
            } else {
                z13 = z10;
                if ((i10 & 1572864) == 0) {
                    i13 |= h0VarA0.P(z13) ? 1048576 : 524288;
                }
            }
            int i32 = 4194304;
            if ((i10 & 12582912) != 0) {
                if ((i12 & 128) == 0) {
                    f13 = f10;
                    if (h0VarA0.R(f13)) {
                        i27 = 8388608;
                    }
                    i13 |= i27;
                } else {
                    f13 = f10;
                }
                i27 = 4194304;
                i13 |= i27;
            } else {
                f13 = f10;
            }
            if ((i10 & 100663296) != 0) {
                if ((i12 & 256) == 0) {
                    f14 = f11;
                    if (h0VarA0.R(f14)) {
                        i26 = 67108864;
                    }
                    i13 |= i26;
                } else {
                    f14 = f11;
                }
                i26 = androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                i13 |= i26;
            } else {
                f14 = f11;
            }
            i16 = i12 & 512;
            if (i16 == 0) {
                i13 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                i13 |= h0VarA0.P(z11) ? 536870912 : 268435456;
            }
            i17 = i13;
            i18 = i12 & 1024;
            if (i18 == 0) {
                i19 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                i19 = i11 | (h0VarA0.P(z12) ? 4 : 2);
            } else {
                i19 = i11;
            }
            if ((i11 & 48) == 0) {
                i19 |= ((i12 & 2048) == 0 && h0VarA0.U(j10)) ? 32 : 16;
            }
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                i19 |= ((i12 & 4096) == 0 && h0VarA0.U(j11)) ? 256 : 128;
            }
            if ((i11 & 3072) == 0) {
                if ((i12 & 8192) == 0 && h0VarA0.M(j5Var)) {
                    i29 = 2048;
                }
                i19 |= i29;
            }
            if ((i11 & 24576) == 0) {
                if ((i12 & 16384) == 0 && h0VarA0.R(f12)) {
                    i30 = 16384;
                }
                i19 |= i30;
            }
            if ((i11 & n.c.f61245m) == 0) {
                i19 |= ((i12 & 32768) == 0 && h0VarA0.U(j12)) ? 131072 : 65536;
            }
            if ((i11 & 1572864) == 0) {
                if ((i12 & 65536) == 0 && h0VarA0.U(j13)) {
                    i31 = 1048576;
                }
                i19 |= i31;
            }
            if ((i11 & 12582912) == 0) {
                if ((i12 & 131072) == 0 && h0VarA0.U(j14)) {
                    i32 = 8388608;
                }
                i19 |= i32;
            }
            if (h0VarA0.r((i17 & 306783379) == 306783378 || (i19 & 4793491) != 4793490, i17 & 1)) {
                h0VarA0.E();
                g0Var2 = g0Var;
                l2Var2 = l2Var;
                f15 = f10;
                f16 = f11;
                z14 = z12;
                j5Var2 = j5Var;
                f17 = f12;
                j15 = j12;
                j16 = j13;
                j17 = j14;
                h0Var2 = h0VarA0;
                z15 = z13;
                function33 = function32;
                z16 = z11;
                j18 = j10;
                j19 = j11;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i28 != 0 ? androidx.compose.ui.g0.O : g0Var;
                    if ((i12 & 16) != 0) {
                        i20 = i18;
                        g0Var3 = g0Var5;
                        l2VarP0 = p0(m2.Concealed, null, null, null, h0VarA0, 6, 14);
                        i17 &= -57345;
                    } else {
                        g0Var3 = g0Var5;
                        i20 = i18;
                        l2VarP0 = l2Var;
                    }
                    Function3<? super gk, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3B = i14 != 0 ? h6.f17407a.b() : function32;
                    if (i15 != 0) {
                        z13 = true;
                    }
                    if ((i12 & 128) != 0) {
                        f18 = a1.f16220a.f();
                        i17 &= -29360129;
                    } else {
                        f18 = f10;
                    }
                    if ((i12 & 256) != 0) {
                        fE = a1.f16220a.e();
                        i17 &= -234881025;
                    } else {
                        fE = f11;
                    }
                    z17 = i16 != 0 ? true : z11;
                    boolean z20 = i20 != 0 ? true : z12;
                    if ((i12 & 2048) != 0) {
                        i19 &= -113;
                        j20 = sc.f19294a.a(h0VarA0, 6).j();
                    } else {
                        j20 = j10;
                    }
                    int i33 = i19;
                    if ((i12 & 4096) != 0) {
                        jD = c6.d(j20, h0VarA0, (i33 >> 3) & 14);
                        i33 &= -897;
                    } else {
                        jD = j11;
                    }
                    if ((i12 & 8192) != 0) {
                        j5VarD = a1.f16220a.d(h0VarA0, 0);
                        i33 &= -7169;
                    } else {
                        j5VarD = j5Var;
                    }
                    if ((i12 & 16384) != 0) {
                        fB = a1.f16220a.b();
                        i33 &= -57345;
                    } else {
                        fB = f12;
                    }
                    androidx.compose.ui.graphics.j5 j5Var4 = j5VarD;
                    if ((i12 & 32768) != 0) {
                        f19 = fB;
                        i33 &= -458753;
                        jN = sc.f19294a.a(h0VarA0, 6).n();
                    } else {
                        f19 = fB;
                        jN = j12;
                    }
                    if ((i12 & 65536) != 0) {
                        jD2 = c6.d(jN, h0VarA0, (i33 >> 15) & 14);
                        i21 = (-3670017) & i33;
                    } else {
                        jD2 = j13;
                        i21 = i33;
                    }
                    if ((i12 & 131072) != 0) {
                        i23 = i21 & (-29360129);
                        int i34 = i17;
                        function34 = function3B;
                        i22 = i34;
                        long j25 = jD;
                        z18 = z20;
                        j21 = j25;
                        g0Var4 = g0Var3;
                        f20 = f19;
                        j22 = jN;
                        z19 = z13;
                        j23 = j20;
                        j24 = jD2;
                        jC = a1.f16220a.c(h0VarA0, 0);
                        i24 = -1364899063;
                        i25 = 16384;
                        j5Var3 = j5Var4;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(i24, i22, i23, "androidx.compose.material.BackdropScaffold (BackdropScaffold.kt:363)");
                        }
                        eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                        zM = ((((57344 & i22) ^ 24576) <= i25 && h0VarA0.M(l2VarP0)) || (i22 & 24576) == i25) | h0VarA0.M(eVar);
                        objR0 = h0VarA0.r0();
                        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = new Function0() { // from class: androidx.compose.material.c2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return e2.x(l2VarP0, eVar);
                                }
                            };
                            h0VarA0.h0(objR0);
                        }
                        androidx.compose.runtime.y1.m((Function0) objR0, h0VarA0, 0);
                        final float fVa2 = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f18);
                        fVa = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(fE);
                        int i35 = i23;
                        final androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(998762775, true, new Function2() { // from class: androidx.compose.material.d2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return e2.R(z17, l2VarP0, function2, function22, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54);
                        zR = h0VarA0.R(fVa);
                        objR02 = h0VarA0.r0();
                        if (!zR || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR02 = new Function1() { // from class: androidx.compose.material.c1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return e2.S(fVa, (androidx.compose.ui.unit.c) obj);
                                }
                            };
                            h0VarA0.h0(objR02);
                        }
                        final Function1 function1 = (Function1) objR02;
                        final z<m2> zVarH = l2VarP0.h();
                        final l2 l2Var3 = l2VarP0;
                        final float f21 = f18;
                        final float f22 = fE;
                        int i36 = i35 << 3;
                        long j26 = j23;
                        long j27 = j21;
                        il.j(null, null, j26, j27, null, 0.0f, androidx.compose.runtime.internal.a0.e(-1243386547, true, new Function2() { // from class: androidx.compose.material.d1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return e2.T(g0Var4, gVarE, function1, fVa, z18, z19, l2Var3, zVarH, j5Var3, j22, j24, f20, f22, fVa2, f21, function23, jC, function34, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54), h0VarA0, (i36 & 7168) | (i36 & 896) | 1572864, 51);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0Var2 = h0VarA0;
                        j18 = j26;
                        z14 = z18;
                        z15 = z19;
                        j15 = j22;
                        j16 = j24;
                        f17 = f20;
                        f16 = f22;
                        f15 = f21;
                        function33 = function34;
                        j19 = j27;
                        z16 = z17;
                        g0Var2 = g0Var4;
                        l2Var2 = l2Var3;
                        j5Var2 = j5Var3;
                        j17 = jC;
                    } else {
                        int i37 = i21;
                        int i38 = i17;
                        function34 = function3B;
                        i22 = i38;
                        long j28 = jD;
                        z18 = z20;
                        j21 = j28;
                        g0Var4 = g0Var3;
                        i23 = i37;
                        j5Var3 = j5Var4;
                        f20 = f19;
                        jC = j14;
                        j22 = jN;
                        z19 = z13;
                        j23 = j20;
                        j24 = jD2;
                        i24 = -1364899063;
                    }
                } else {
                    h0VarA0.E();
                    if ((i12 & 16) != 0) {
                        i17 &= -57345;
                    }
                    if ((i12 & 128) != 0) {
                        i17 &= -29360129;
                    }
                    if ((i12 & 256) != 0) {
                        i17 &= -234881025;
                    }
                    if ((i12 & 2048) != 0) {
                        i19 &= -113;
                    }
                    i23 = i19;
                    if ((i12 & 4096) != 0) {
                        i23 &= -897;
                    }
                    if ((i12 & 8192) != 0) {
                        i23 &= -7169;
                    }
                    if ((i12 & 16384) != 0) {
                        i23 &= -57345;
                    }
                    if ((i12 & 32768) != 0) {
                        i23 &= -458753;
                    }
                    if ((i12 & 65536) != 0) {
                        i23 &= -3670017;
                    }
                    if ((i12 & 131072) != 0) {
                        i23 &= -29360129;
                    }
                    g0Var4 = g0Var;
                    l2VarP0 = l2Var;
                    z17 = z11;
                    z18 = z12;
                    j23 = j10;
                    j5Var3 = j5Var;
                    f20 = f12;
                    j22 = j12;
                    j24 = j13;
                    jC = j14;
                    f18 = f13;
                    fE = f14;
                    z19 = z13;
                    i22 = i17;
                    i24 = -1364899063;
                    j21 = j11;
                    function34 = function32;
                }
                i25 = 16384;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                }
                eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                if (((57344 & i22) ^ 24576) <= i25) {
                    zM = ((((57344 & i22) ^ 24576) <= i25 && h0VarA0.M(l2VarP0)) || (i22 & 24576) == i25) | h0VarA0.M(eVar);
                    objR0 = h0VarA0.r0();
                    if (zM) {
                        objR0 = new Function0() { // from class: androidx.compose.material.c2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return e2.x(l2VarP0, eVar);
                            }
                        };
                        h0VarA0.h0(objR0);
                        androidx.compose.runtime.y1.m((Function0) objR0, h0VarA0, 0);
                        final float fVa22 = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f18);
                        fVa = ((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(fE);
                        int i352 = i23;
                        final Function2 gVarE2 = androidx.compose.runtime.internal.a0.e(998762775, true, new Function2() { // from class: androidx.compose.material.d2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return e2.R(z17, l2VarP0, function2, function22, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        }, h0VarA0, 54);
                        zR = h0VarA0.R(fVa);
                        objR02 = h0VarA0.r0();
                        if (!zR) {
                            objR02 = new Function1() { // from class: androidx.compose.material.c1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return e2.S(fVa, (androidx.compose.ui.unit.c) obj);
                                }
                            };
                            h0VarA0.h0(objR02);
                            final Function1 function12 = (Function1) objR02;
                            final z zVarH2 = l2VarP0.h();
                            final l2 l2Var32 = l2VarP0;
                            final float f212 = f18;
                            final float f222 = fE;
                            int i362 = i352 << 3;
                            long j262 = j23;
                            long j272 = j21;
                            il.j(null, null, j262, j272, null, 0.0f, androidx.compose.runtime.internal.a0.e(-1243386547, true, new Function2() { // from class: androidx.compose.material.d1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return e2.T(g0Var4, gVarE2, function12, fVa, z18, z19, l2Var32, zVarH2, j5Var3, j22, j24, f20, f222, fVa22, f212, function23, jC, function34, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            }, h0VarA0, 54), h0VarA0, (i362 & 7168) | (i362 & 896) | 1572864, 51);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            h0Var2 = h0VarA0;
                            j18 = j262;
                            z14 = z18;
                            z15 = z19;
                            j15 = j22;
                            j16 = j24;
                            f17 = f20;
                            f16 = f222;
                            f15 = f212;
                            function33 = function34;
                            j19 = j272;
                            z16 = z17;
                            g0Var2 = g0Var4;
                            l2Var2 = l2Var32;
                            j5Var2 = j5Var3;
                            j17 = jC;
                        }
                    }
                } else {
                    zM = ((((57344 & i22) ^ 24576) <= i25 && h0VarA0.M(l2VarP0)) || (i22 & 24576) == i25) | h0VarA0.M(eVar);
                    objR0 = h0VarA0.r0();
                    if (zM) {
                    }
                }
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.e1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return e2.c0(function2, function22, function23, g0Var2, l2Var2, function33, z15, f15, f16, z16, z14, j18, j19, j5Var2, f17, j15, j16, j17, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i13 |= 3072;
        int i302 = 8192;
        if ((i10 & 24576) == 0) {
        }
        i14 = i12 & 32;
        if (i14 == 0) {
        }
        i15 = i12 & 64;
        int i312 = 524288;
        if (i15 == 0) {
        }
        int i322 = 4194304;
        if ((i10 & 12582912) != 0) {
        }
        if ((i10 & 100663296) != 0) {
        }
        i16 = i12 & 512;
        if (i16 == 0) {
        }
        i17 = i13;
        i18 = i12 & 1024;
        if (i18 == 0) {
        }
        if ((i11 & 48) == 0) {
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        if ((i11 & 3072) == 0) {
        }
        if ((i11 & 24576) == 0) {
        }
        if ((i11 & n.c.f61245m) == 0) {
        }
        if ((i11 & 1572864) == 0) {
        }
        if ((i11 & 12582912) == 0) {
        }
        if (h0VarA0.r((i17 & 306783379) == 306783378 || (i19 & 4793491) != 4793490, i17 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final l2 N(@qd.l m2 m2Var, @qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Function1<? super m2, Boolean> function1, @qd.l gk gkVar) {
        l2 l2Var = new l2(m2Var, nVar, function1, gkVar);
        l2Var.u(eVar);
        return l2Var;
    }

    public static /* synthetic */ l2 O(m2 m2Var, androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.n nVar, Function1 function1, gk gkVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            nVar = a1.f16220a.a();
        }
        if ((i10 & 8) != 0) {
            function1 = new q1();
        }
        if ((i10 & 16) != 0) {
            gkVar = new gk();
        }
        return N(m2Var, eVar, nVar, function1, gkVar);
    }

    private static final boolean P(m2 m2Var) {
        return true;
    }

    private static final Unit Q(l2 l2Var, androidx.compose.ui.unit.e eVar) {
        l2Var.u(eVar);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 17519, key = 998762775, startOffset = 17135)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit R(boolean z10, l2 l2Var, Function2 function2, Function2 function22, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(998762775, i10, -1, "androidx.compose.material.BackdropScaffold.<anonymous> (BackdropScaffold.kt:373)");
            }
            if (z10) {
                h0Var.N(-1391557043);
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
                function2.invoke(h0Var, 0);
                function22.invoke(h0Var, 0);
                h0Var.y();
                h0Var.J();
            } else {
                h0Var.N(-1391423619);
                D(l2Var.h().F(), function2, function22, h0Var, 0);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.c S(float f10, androidx.compose.ui.unit.c cVar) {
        return androidx.compose.ui.unit.c.a(androidx.compose.ui.unit.d.r(androidx.compose.ui.unit.c.d(cVar.x(), 0, 0, 0, 0, 10, null), 0, -MathKt.L0(f10), 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 21946, key = -1243386547, startOffset = 17848)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit T(androidx.compose.ui.g0 g0Var, Function2 function2, Function1 function1, final float f10, final boolean z10, final boolean z11, final l2 l2Var, final z zVar, final androidx.compose.ui.graphics.j5 j5Var, final long j10, final long j11, final float f11, final float f12, final float f13, final float f14, final Function2 function22, final long j12, final Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1243386547, i10, -1, "androidx.compose.material.BackdropScaffold.<anonymous> (BackdropScaffold.kt:394)");
            }
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0Var);
                h0Var.h0(objR0);
            }
            final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
            d0(androidx.compose.foundation.layout.u9.f(g0Var, 0.0f, 1, null), function2, function1, androidx.compose.runtime.internal.a0.e(-323178911, true, new Function4() { // from class: androidx.compose.material.b1
                @Override // kotlin.jvm.functions.Function4
                public final Object H(Object obj, Object obj2, Object obj3, Object obj4) {
                    return e2.U(f10, z10, z11, l2Var, zVar, r0Var, j5Var, j10, j11, f11, f12, f13, f14, function22, j12, function3, (androidx.compose.ui.unit.c) obj, ((Float) obj2).floatValue(), (androidx.compose.runtime.h0) obj3, ((Integer) obj4).intValue());
                }
            }, h0Var, 54), h0Var, 3120);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 21940, key = -323178911, startOffset = 17983)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit U(float f10, boolean z10, final boolean z11, final l2 l2Var, z zVar, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f11, float f12, final float f13, final float f14, final Function2 function2, final long j12, Function3 function3, androidx.compose.ui.unit.c cVar, float f15, androidx.compose.runtime.h0 h0Var, int i10) {
        int i11;
        if ((i10 & 6) == 0) {
            i11 = i10 | (h0Var.U(cVar.x()) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0Var.R(f15) ? 32 : 16;
        }
        if (h0Var.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-323178911, i11, -1, "androidx.compose.material.BackdropScaffold.<anonymous>.<anonymous> (BackdropScaffold.kt:398)");
            }
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            float fO = androidx.compose.ui.unit.c.o(cVar.x()) - f10;
            floatRef.f108333a = fO;
            if (z10) {
                floatRef.f108333a = Math.min(fO, f15);
            }
            androidx.compose.ui.g0 g0VarB = z11 ? androidx.compose.ui.input.nestedscroll.d.b(androidx.compose.ui.g0.O, l2Var.l(), null, 2, null) : androidx.compose.ui.g0.O;
            androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Vertical;
            androidx.compose.ui.g0 g0VarE = r.e(r.h(g0VarB, zVar, u3Var, new Function2() { // from class: androidx.compose.material.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e2.V(f13, l2Var, floatRef, (androidx.compose.ui.unit.v) obj, (androidx.compose.ui.unit.c) obj2);
                }
            }), zVar, u3Var, z11, false, null, false, 56, null);
            boolean zM = h0Var.M(l2Var) | h0Var.t0(r0Var);
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material.o1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return e2.X(l2Var, r0Var, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            il.j(androidx.compose.ui.semantics.y.f(g0VarE, false, (Function1) objR0, 1, null), j5Var, j10, j11, null, f11, androidx.compose.runtime.internal.a0.e(356452509, true, new Function2() { // from class: androidx.compose.material.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e2.a0(f14, function2, j12, z11, l2Var, r0Var, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 1572864, 16);
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.g0.O, 0.0f, 0.0f, 0.0f, (l2Var.p() && floatRef.f108333a == ((float) androidx.compose.ui.unit.c.o(cVar.x())) - f10) ? f12 : 0, 7, null);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.c(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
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
            Function2 function2A = n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            function3.r(l2Var.m(), h0Var, 0);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair V(final float f10, l2 l2Var, final Ref.FloatRef floatRef, androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.c cVar) {
        m2 m2Var;
        final float fQ = (int) (vVar.q() & 4294967295L);
        final float fQ2 = ((int) (vVar.q() & 4294967295L)) - f10;
        d8 d8VarA = r.a(new Function1() { // from class: androidx.compose.material.m1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e2.W(fQ, f10, fQ2, floatRef, (e8) obj);
            }
        });
        int i10 = f.f16815a[l2Var.n().ordinal()];
        if (i10 == 1) {
            m2Var = m2.Concealed;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m2Var = m2.Revealed;
            if (!((qc) d8VarA).d(m2Var)) {
                m2Var = m2.Concealed;
            }
        }
        return new Pair(d8VarA, m2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(float f10, float f11, float f12, Ref.FloatRef floatRef, e8 e8Var) {
        if (f10 == 0.0f || f10 == f11) {
            e8Var.a(m2.Concealed, f12);
        } else {
            e8Var.a(m2.Concealed, f11);
            e8Var.a(m2.Revealed, floatRef.f108333a);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(final l2 l2Var, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.semantics.k0 k0Var) {
        if (l2Var.o()) {
            androidx.compose.ui.semantics.h0.h(k0Var, null, new Function0() { // from class: androidx.compose.material.t1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    e2.r(l2Var, r0Var);
                    return Boolean.TRUE;
                }
            }, 1, null);
        } else {
            androidx.compose.ui.semantics.h0.s(k0Var, null, new Function0() { // from class: androidx.compose.material.u1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    e2.o(l2Var, r0Var);
                    return Boolean.TRUE;
                }
            }, 1, null);
        }
        return Unit.f107790a;
    }

    private static final boolean Y(l2 l2Var, kotlinx.coroutines.r0 r0Var) {
        if (!l2Var.i().invoke(m2.Revealed).booleanValue()) {
            return true;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new a(l2Var, null), 3, null);
        return true;
    }

    private static final boolean Z(l2 l2Var, kotlinx.coroutines.r0 r0Var) {
        if (!l2Var.i().invoke(m2.Concealed).booleanValue()) {
            return true;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new b(l2Var, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 21375, key = 356452509, startOffset = 20799)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit a0(float f10, Function2 function2, long j10, final boolean z10, final l2 l2Var, final kotlinx.coroutines.r0 r0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(356452509, i10, -1, "androidx.compose.material.BackdropScaffold.<anonymous>.<anonymous>.<anonymous> (BackdropScaffold.kt:459)");
            }
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.g0.O, 0.0f, 0.0f, 0.0f, f10, 7, null);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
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
            Function2 function2A = n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            function2.invoke(h0Var, j.a(aVar, h0Var, g0VarN, 0));
            boolean zP = h0Var.P(z10) | h0Var.M(l2Var) | h0Var.t0(r0Var);
            Object objR0 = h0Var.r0();
            if (zP || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material.h1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return e2.b0(z10, l2Var, r0Var);
                    }
                };
                h0Var.h0(objR0);
            }
            j0(j10, (Function0) objR0, l2Var.n() == m2.Revealed, h0Var, 0);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(boolean z10, l2 l2Var, kotlinx.coroutines.r0 r0Var) {
        if (z10 && l2Var.i().invoke(m2.Concealed).booleanValue()) {
            kotlinx.coroutines.k.f(r0Var, null, null, new c(l2Var, null), 3, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(Function2 function2, Function2 function22, Function2 function23, androidx.compose.ui.g0 g0Var, l2 l2Var, Function3 function3, boolean z10, float f10, float f11, boolean z11, boolean z12, long j10, long j11, androidx.compose.ui.graphics.j5 j5Var, float f12, long j12, long j13, long j14, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        M(function2, function22, function23, g0Var, l2Var, function3, z10, f10, f11, z11, z12, j10, j11, j5Var, f12, j12, j13, j14, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    public static /* synthetic */ boolean d(m2 m2Var) {
        return true;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 26026, key = 1490100844, startOffset = 24888)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_]]")
    @androidx.compose.runtime.q
    private static final void d0(final androidx.compose.ui.g0 g0Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function1<? super androidx.compose.ui.unit.c, androidx.compose.ui.unit.c> function1, final Function4<? super androidx.compose.ui.unit.c, ? super Float, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1490100844);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function4) ? 2048 : 1024;
        }
        if (h0VarA0.r((i11 & 1171) != 1170, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1490100844, i11, -1, "androidx.compose.material.BackdropStack (BackdropScaffold.kt:573)");
            }
            boolean z10 = ((i11 & org.objectweb.asm.w.Y1) == 32) | ((i11 & 896) == 256) | ((i11 & 7168) == 2048);
            Object objR0 = h0VarA0.r0();
            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function2() { // from class: androidx.compose.material.r1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return e2.e0(function2, function1, function4, (androidx.compose.ui.layout.n3) obj, (androidx.compose.ui.unit.c) obj2);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.k3.a(g0Var, (Function2) objR0, h0VarA0, i11 & 14, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.s1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e2.h0(g0Var, function2, function1, function4, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 e0(Function2 function2, Function1 function1, final Function4 function4, androidx.compose.ui.layout.n3 n3Var, final androidx.compose.ui.unit.c cVar) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = ((androidx.compose.ui.layout.e1) CollectionsKt.G2(n3Var.w6(z0.Back, function2))).Z0(((androidx.compose.ui.unit.c) function1.invoke(cVar)).x());
        final float fT1 = t2VarZ0.t1();
        List<androidx.compose.ui.layout.e1> listW6 = n3Var.w6(z0.Front, new androidx.compose.runtime.internal.z(-344317043, true, new Function2() { // from class: androidx.compose.material.f1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return e2.f0(function4, cVar, fT1, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
            }
        }));
        final ArrayList arrayList = new ArrayList(listW6.size());
        int size = listW6.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(listW6.get(i10).Z0(cVar.x()));
        }
        int iMax = Math.max(androidx.compose.ui.unit.c.r(cVar.x()), t2VarZ0.w1());
        int iMax2 = Math.max(androidx.compose.ui.unit.c.q(cVar.x()), t2VarZ0.t1());
        int size2 = arrayList.size();
        int iMax3 = iMax;
        int iMax4 = iMax2;
        for (int i11 = 0; i11 < size2; i11++) {
            androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) arrayList.get(i11);
            iMax3 = Math.max(iMax3, t2Var.w1());
            iMax4 = Math.max(iMax4, t2Var.t1());
        }
        return androidx.compose.ui.layout.h1.h8(n3Var, iMax3, iMax4, null, new Function1() { // from class: androidx.compose.material.g1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e2.g0(t2VarZ0, arrayList, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 25509, key = -344317043, startOffset = 25465)
    @androidx.compose.runtime.q
    public static final Unit f0(Function4 function4, androidx.compose.ui.unit.c cVar, float f10, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-344317043, i10, -1, "androidx.compose.material.BackdropStack.<anonymous>.<anonymous>.<anonymous> (BackdropScaffold.kt:583)");
            }
            function4.H(cVar, Float.valueOf(f10), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(androidx.compose.ui.layout.t2 t2Var, List list, t2.a aVar) {
        t2.a.e0(aVar, t2Var, 0, 0, 0.0f, 4, null);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list.get(i10), 0, 0, 0.0f, 4, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(androidx.compose.ui.g0 g0Var, Function2 function2, Function1 function1, Function4 function4, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        d0(g0Var, function2, function1, function4, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.ui.input.nestedscroll.a i0(@qd.l z<?> zVar, @qd.l androidx.compose.foundation.gestures.u3 u3Var) {
        return new d(zVar, u3Var);
    }

    public static /* synthetic */ boolean j(m2 m2Var) {
        return true;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 22517, key = -92141505, startOffset = 21970)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void j0(final long j10, final Function0<Unit> function0, final boolean z10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.g0 g0VarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-92141505);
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
                androidx.compose.runtime.j0.Q(-92141505, i11, -1, "androidx.compose.material.Scrim (BackdropScaffold.kt:493)");
            }
            if (j10 != 16) {
                h0VarA0.N(-503366080);
                int i12 = i11;
                final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, new androidx.compose.animation.core.a4(0, 0, null, 7, null), 0.0f, null, null, h0VarA0, 48, 28);
                if (z10) {
                    h0VarA0.N(-503200478);
                    g0.a aVar = androidx.compose.ui.g0.O;
                    Unit unit = Unit.f107790a;
                    boolean z11 = (i12 & org.objectweb.asm.w.Y1) == 32;
                    Object objR0 = h0VarA0.r0();
                    if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new e(function0);
                        h0VarA0.h0(objR0);
                    }
                    g0VarE = androidx.compose.ui.input.pointer.a1.e(aVar, unit, (PointerInputEventHandler) objR0);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(-503100069);
                    h0VarA0.J();
                    g0VarE = androidx.compose.ui.g0.O;
                }
                androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.u9.f(androidx.compose.ui.g0.O, 0.0f, 1, null).w3(g0VarE);
                boolean zM = h0VarA0.M(d9VarF) | ((i12 & 14) == 4);
                Object objR02 = h0VarA0.r0();
                if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new Function1() { // from class: androidx.compose.material.i1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return e2.l0(j10, d9VarF, (androidx.compose.ui.graphics.drawscope.f) obj);
                        }
                    };
                    h0VarA0.h0(objR02);
                }
                androidx.compose.foundation.q1.e(g0VarW3, (Function1) objR02, h0VarA0, 0);
                h0VarA0.J();
            } else {
                h0VarA0.N(-502932669);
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return e2.m0(j10, function0, z10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float k0(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    public static l2 l(m2 m2Var, androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.n nVar, Function1 function1, gk gkVar) {
        return N(m2Var, eVar, nVar, function1, gkVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(long j10, androidx.compose.runtime.d9 d9Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.drawscope.f.e5(fVar, j10, 0L, 0L, k0(d9Var), null, null, 0, org.objectweb.asm.w.f117660e2, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(long j10, Function0 function0, boolean z10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        j0(j10, function0, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static /* synthetic */ boolean o(l2 l2Var, kotlinx.coroutines.r0 r0Var) {
        Z(l2Var, r0Var);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.internal.k0(endOffset = 11191, key = -862178912, startOffset = 10187)
    @qd.l
    @androidx.compose.runtime.q
    public static final l2 p0(@qd.l final m2 m2Var, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m Function1<? super m2, Boolean> function1, @qd.m gk gkVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            nVar = a1.f16220a.a();
        }
        final androidx.compose.animation.core.n<Float> nVar2 = nVar;
        if ((i11 & 4) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new k1();
                h0Var.h0(objR0);
            }
            function1 = (Function1) objR0;
        }
        final Function1<? super m2, Boolean> function12 = function1;
        if ((i11 & 8) != 0) {
            Object objR02 = h0Var.r0();
            if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new gk();
                h0Var.h0(objR02);
            }
            gkVar = (gk) objR02;
        }
        final gk gkVar2 = gkVar;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-862178912, i10, -1, "androidx.compose.material.rememberBackdropScaffoldState (BackdropScaffold.kt:257)");
        }
        final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        Object[] objArr = {nVar2, function12, gkVar2};
        androidx.compose.runtime.saveable.d0<l2, ?> d0VarC = l2.f18015f.c(nVar2, function12, gkVar2, eVar);
        boolean z10 = true;
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var.T(m2Var.ordinal())) || (i10 & 6) == 4) | h0Var.M(eVar) | h0Var.t0(nVar2) | ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(function12)) || (i10 & androidx.media3.exoplayer.i5.R0) == 256);
        if ((((i10 & 7168) ^ 3072) <= 2048 || !h0Var.M(gkVar2)) && (i10 & 3072) != 2048) {
            z10 = false;
        }
        boolean z11 = zM | z10;
        Object objR03 = h0Var.r0();
        if (z11 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
            Object obj = new Function0() { // from class: androidx.compose.material.l1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return e2.l(m2Var, eVar, nVar2, function12, gkVar2);
                }
            };
            h0Var.h0(obj);
            objR03 = obj;
        }
        l2 l2Var = (l2) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR03, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return l2Var;
    }

    private static final boolean q0(m2 m2Var) {
        return true;
    }

    public static /* synthetic */ boolean r(l2 l2Var, kotlinx.coroutines.r0 r0Var) {
        Y(l2Var, r0Var);
        return true;
    }

    private static final l2 r0(m2 m2Var, androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.n nVar, Function1 function1, gk gkVar) {
        return N(m2Var, eVar, nVar, function1, gkVar);
    }

    public static Unit x(l2 l2Var, androidx.compose.ui.unit.e eVar) {
        l2Var.u(eVar);
        return Unit.f107790a;
    }
}
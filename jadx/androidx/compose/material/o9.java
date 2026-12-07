package androidx.compose.material;

import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Drawer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a-\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a=\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\b2\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0090\u0001\u0010\"\u001a\u00020\u00102\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u0002¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00100 ¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\"\u0010#\u001a\u0090\u0001\u0010$\u001a\u00020\u00102\u001c\u0010\u0013\u001a\u0018\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u0002¢\u0006\u0002\b\u0011¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00100 ¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b$\u0010%\u001a'\u0010)\u001a\u00020\n2\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010*\u001a-\u0010.\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u001c2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100 2\u0006\u0010-\u001a\u00020\u0003H\u0003¢\u0006\u0004\b.\u0010/\u001a;\u00103\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00032\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00100 2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\n0 2\u0006\u0010+\u001a\u00020\u001cH\u0003¢\u0006\u0004\b3\u00104\u001a\u001b\u00108\u001a\u0002072\n\u00106\u001a\u0006\u0012\u0002\b\u000305H\u0002¢\u0006\u0004\b8\u00109\"\u0014\u0010:\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$\"\u0014\u0010;\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010$\"\u0014\u0010=\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010$\"\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\n0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@\"\u0014\u0010C\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\bB\u0010$¨\u0006E²\u0006\f\u0010D\u001a\u00020\n8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/x9;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/material/w9;", "u0", "(Landroidx/compose/material/x9;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/w9;", "Landroidx/compose/material/b3;", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Landroidx/compose/material/a3;", "r0", "(Landroidx/compose/material/b3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/compose/material/a3;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "drawerContent", "Landroidx/compose/ui/g0;", "modifier", "drawerState", "gesturesEnabled", "Landroidx/compose/ui/graphics/j5;", "drawerShape", "Landroidx/compose/ui/unit/i;", "drawerElevation", "Landroidx/compose/ui/graphics/h2;", "drawerBackgroundColor", "drawerContentColor", "scrimColor", "Lkotlin/Function0;", "content", "W", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material/w9;ZLandroidx/compose/ui/graphics/j5;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "F", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Landroidx/compose/material/a3;ZLandroidx/compose/ui/graphics/j5;FJJJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "a", "b", "pos", "q0", "(FFF)F", "color", "onDismiss", "visible", "G", "(JLkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/h0;I)V", "open", "onClose", "fraction", "h0", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/h0;I)V", "Landroidx/compose/material/z;", "state", "Landroidx/compose/ui/input/nestedscroll/a;", "V", "(Landroidx/compose/material/z;)Landroidx/compose/ui/input/nestedscroll/a;", "EndDrawerPadding", "DrawerPositionalThreshold", "c", "DrawerVelocityThreshold", "Landroidx/compose/animation/core/a4;", "d", "Landroidx/compose/animation/core/a4;", "AnimationSpec", "e", "BottomDrawerOpenFraction", "alpha", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 7 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 8 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 11 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 12 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 13 Composer.kt\nandroidx/compose/runtime/Updater\n+ 14 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 15 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 17 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,838:1\n1047#2,6:839\n1047#2,6:845\n1047#2,6:851\n1047#2,6:858\n1047#2,3:871\n1050#2,3:875\n1047#2,3:885\n1050#2,3:889\n1047#2,6:903\n1047#2,6:909\n1047#2,6:915\n1047#2,6:921\n1047#2,6:927\n1047#2,6:933\n1047#2,6:983\n1047#2,6:1069\n1047#2,6:1075\n1047#2,6:1082\n1047#2,6:1088\n1047#2,6:1183\n1047#2,6:1189\n1047#2,6:1195\n1047#2,6:1201\n75#3:857\n75#3:982\n75#3:989\n75#3:1081\n75#3:1144\n75#3:1145\n615#4:864\n612#4,6:865\n615#4:878\n612#4,6:879\n613#5:874\n613#5:888\n65#6,10:892\n635#7:902\n32#8:939\n32#8:1100\n80#9:940\n90#9:1099\n80#9:1101\n87#10:941\n84#10,9:942\n94#10:981\n87#10:1102\n83#10,10:1103\n94#10:1143\n79#11,6:951\n86#11,3:966\n89#11,2:975\n93#11:980\n79#11,6:1000\n86#11,3:1015\n89#11,2:1024\n79#11,6:1038\n86#11,3:1053\n89#11,2:1062\n93#11:1067\n93#11:1096\n79#11,6:1113\n86#11,3:1128\n89#11,2:1137\n93#11:1142\n79#11,6:1156\n86#11,3:1171\n89#11,2:1180\n93#11:1209\n347#12,9:957\n356#12,3:977\n347#12,9:1006\n356#12:1026\n347#12,9:1044\n356#12,3:1064\n357#12,2:1094\n347#12,9:1119\n356#12,3:1139\n347#12,9:1162\n356#12:1182\n357#12,2:1207\n4206#13,6:969\n4206#13,6:1018\n4206#13,6:1056\n4206#13,6:1131\n4206#13,6:1174\n70#14:990\n67#14,9:991\n70#14:1027\n66#14,10:1028\n77#14:1068\n77#14:1097\n70#14:1146\n67#14,9:1147\n77#14:1210\n59#15:1098\n85#16:1211\n113#17:1212\n113#17:1213\n113#17:1214\n*S KotlinDebug\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt\n*L\n390#1:839,6\n392#1:845,6\n408#1:851,6\n415#1:858,6\n463#1:871,3\n463#1:875,3\n590#1:885,3\n590#1:889,3\n733#1:903,6\n734#1:909,6\n745#1:915,6\n756#1:921,6\n757#1:927,6\n768#1:933,6\n474#1:983,6\n495#1:1069,6\n505#1:1075,6\n519#1:1082,6\n521#1:1088,6\n622#1:1183,6\n632#1:1189,6\n669#1:1195,6\n670#1:1201,6\n411#1:857\n473#1:982\n483#1:989\n511#1:1081\n595#1:1144\n607#1:1145\n463#1:864\n463#1:865,6\n590#1:878\n590#1:879,6\n463#1:874\n590#1:888\n723#1:892,10\n727#1:902\n519#1:939\n669#1:1100\n519#1:940\n633#1:1099\n669#1:1101\n541#1:941\n541#1:942,9\n541#1:981\n688#1:1102\n688#1:1103,10\n688#1:1143\n541#1:951,6\n541#1:966,3\n541#1:975,2\n541#1:980\n484#1:1000,6\n484#1:1015,3\n484#1:1024,2\n492#1:1038,6\n492#1:1053,3\n492#1:1062,2\n492#1:1067\n484#1:1096\n688#1:1113,6\n688#1:1128,3\n688#1:1137,2\n688#1:1142\n618#1:1156,6\n618#1:1171,3\n618#1:1180,2\n618#1:1209\n541#1:957,9\n541#1:977,3\n484#1:1006,9\n484#1:1026\n492#1:1044,9\n492#1:1064,3\n484#1:1094,2\n688#1:1119,9\n688#1:1139,3\n618#1:1162,9\n618#1:1182\n618#1:1207,2\n541#1:969,6\n484#1:1018,6\n492#1:1056,6\n688#1:1131,6\n618#1:1174,6\n484#1:990\n484#1:991,9\n492#1:1027\n492#1:1028,10\n492#1:1068\n484#1:1097\n618#1:1146\n618#1:1147,9\n618#1:1210\n633#1:1098\n729#1:1211\n771#1:1212\n772#1:1213\n773#1:1214\n*E\n"})
public final class o9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f18365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f18367c = 400;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.a4<Float> f18368d = new androidx.compose.animation.core.a4<>(256, 0, null, 6, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f18369e = 0.5f;

    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$1$1$1", f = "Drawer.kt", i = {}, l = {624}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a3 f18371b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(a3 a3Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f18371b = a3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f18371b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f18370a;
            if (i10 == 0) {
                ResultKt.n(obj);
                a3 a3Var = this.f18371b;
                this.f18370a = 1;
                if (a3Var.i(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.DrawerKt$BottomDrawer$1$1$4$1$1$1", f = "Drawer.kt", i = {}, l = {677}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a3 f18373b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a3 a3Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f18373b = a3Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f18373b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f18372a;
            if (i10 == 0) {
                ResultKt.n(obj);
                a3 a3Var = this.f18373b;
                this.f18372a = 1;
                if (a3Var.i(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f18374a;

        c(Function0<Unit> function0) {
            this.f18374a = function0;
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
            final Function0<Unit> function0 = this.f18374a;
            Object objO = androidx.compose.foundation.gestures.j5.o(n0Var, null, null, null, new Function1() { // from class: androidx.compose.material.p9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    function0.invoke();
                    return Unit.f107790a;
                }
            }, continuation, 7, null);
            return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0002*\u00020\u0003H\u0003¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001b"}, d2 = {"androidx/compose/material/o9$d", "Landroidx/compose/ui/input/nestedscroll/a;", "", "Lo0/g;", "c", "(F)J", "Landroidx/compose/ui/unit/d0;", "d", "(J)F", "b", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/u3;", "a", "Landroidx/compose/foundation/gestures/u3;", "()Landroidx/compose/foundation/gestures/u3;", "orientation", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,838:1\n30#2:839\n53#3,3:840\n60#3:844\n70#3:847\n65#4:843\n69#4:846\n22#5:845\n*S KotlinDebug\n*F\n+ 1 Drawer.kt\nandroidx/compose/material/DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1\n*L\n827#1:839\n827#1:840,3\n836#1:844\n836#1:847\n836#1:843\n836#1:846\n836#1:845\n*E\n"})
    public static final class d implements androidx.compose.ui.input.nestedscroll.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.compose.foundation.gestures.u3 f18375a = androidx.compose.foundation.gestures.u3.Vertical;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ z<?> f18376b;

        /* JADX INFO: compiled from: Drawer.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", f = "Drawer.kt", i = {0}, l = {822}, m = "onPostFling-RZ2iAVY", n = {"available"}, s = {"J$0"}, v = 1)
        static final class a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f18377a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f18378b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f18380d;

            a(Continuation<? super a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f18378b = obj;
                this.f18380d |= Integer.MIN_VALUE;
                return d.this.M0(0L, 0L, this);
            }
        }

        /* JADX INFO: compiled from: Drawer.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", f = "Drawer.kt", i = {0}, l = {813}, m = "onPreFling-QWom1Mo", n = {"available"}, s = {"J$0"}, v = 1)
        static final class b extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            long f18381a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f18382b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f18384d;

            b(Continuation<? super b> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.f18382b = obj;
                this.f18384d |= Integer.MIN_VALUE;
                return d.this.k5(0L, this);
            }
        }

        d(z<?> zVar) {
            this.f18376b = zVar;
        }

        @JvmName(name = "offsetToFloat")
        private final float b(long j10) {
            return Float.intBitsToFloat((int) (this.f18375a == androidx.compose.foundation.gestures.u3.Horizontal ? j10 >> 32 : j10 & 4294967295L));
        }

        private final long c(float f10) {
            androidx.compose.foundation.gestures.u3 u3Var = this.f18375a;
            float f11 = u3Var == androidx.compose.foundation.gestures.u3.Horizontal ? f10 : 0.0f;
            if (u3Var != androidx.compose.foundation.gestures.u3.Vertical) {
                f10 = 0.0f;
            }
            return (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        }

        @JvmName(name = "velocityToFloat")
        private final float d(long j10) {
            return this.f18375a == androidx.compose.foundation.gestures.u3.Horizontal ? androidx.compose.ui.unit.d0.l(j10) : androidx.compose.ui.unit.d0.n(j10);
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long L2(long j10, long j11, int i10) {
            androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
            if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
                return c(this.f18376b.t(b(j11)));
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
                int i10 = aVar.f18380d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f18380d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            }
            Object obj = aVar.f18378b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = aVar.f18380d;
            if (i11 == 0) {
                ResultKt.n(obj);
                z<?> zVar = this.f18376b;
                float fD = d(j11);
                aVar.f18377a = j11;
                aVar.f18380d = 1;
                if (zVar.Q(fD, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j11 = aVar.f18377a;
                ResultKt.n(obj);
            }
            return androidx.compose.ui.unit.d0.b(j11);
        }

        public final androidx.compose.foundation.gestures.u3 a() {
            return this.f18375a;
        }

        @Override // androidx.compose.ui.input.nestedscroll.a
        public long ja(long j10, int i10) {
            float fB = b(j10);
            if (fB < 0.0f) {
                androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
                if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c) {
                    return c(this.f18376b.t(fB));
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
                int i10 = bVar.f18384d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f18384d = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(continuation);
                }
            }
            Object obj = bVar.f18382b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = bVar.f18384d;
            if (i11 == 0) {
                ResultKt.n(obj);
                float fD = d(j10);
                float fK = this.f18376b.K();
                if (fD >= 0.0f || fK <= this.f18376b.u().e()) {
                    androidx.compose.ui.unit.d0.f37227b.getClass();
                    j10 = androidx.compose.ui.unit.d0.f37228c;
                } else {
                    z<?> zVar = this.f18376b;
                    bVar.f18381a = j10;
                    bVar.f18384d = 1;
                    if (zVar.Q(fD, bVar) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = bVar.f18381a;
                ResultKt.n(obj);
            }
            return androidx.compose.ui.unit.d0.b(j10);
        }
    }

    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$2$1$1", f = "Drawer.kt", i = {}, l = {502}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w9 f18386b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(w9 w9Var, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f18386b = w9Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f18386b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f18385a;
            if (i10 == 0) {
                ResultKt.n(obj);
                w9 w9Var = this.f18386b;
                this.f18385a = 1;
                if (w9Var.h(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.material.DrawerKt$ModalDrawer$1$2$6$1$1$1", f = "Drawer.kt", i = {}, l = {530}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f18387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w9 f18388b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(w9 w9Var, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f18388b = w9Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f18388b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f18387a;
            if (i10 == 0) {
                ResultKt.n(obj);
                w9 w9Var = this.f18388b;
                this.f18387a = 1;
                if (w9Var.h(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class g implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f18389a;

        g(Function0<Unit> function0) {
            this.f18389a = function0;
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
            final Function0<Unit> function0 = this.f18389a;
            Object objO = androidx.compose.foundation.gestures.j5.o(n0Var, null, null, null, new Function1() { // from class: androidx.compose.material.q9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    function0.invoke();
                    return Unit.f107790a;
                }
            }, continuation, 7, null);
            return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Drawer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18390a;

        static {
            int[] iArr = new int[b3.values().length];
            try {
                iArr[b3.Closed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b3.Open.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b3.Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f18390a = iArr;
        }
    }

    static {
        float f10 = 56;
        f18365a = f10;
        f18366b = f10;
    }

    public static boolean C(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010c  */
    /* JADX WARN: Type inference failed for: r0v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v32 */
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
    @androidx.compose.runtime.internal.k0(endOffset = 28489, key = -1403479060, startOffset = 23190)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void F(@qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, @qd.m a3 a3Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, long j12, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        a3 a3Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i14;
        float f11;
        int i15;
        int i16;
        int i17;
        final androidx.compose.ui.g0 g0Var2;
        final long j13;
        androidx.compose.runtime.h0 h0Var2;
        final a3 a3Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final float f12;
        final long j14;
        final long j15;
        androidx.compose.runtime.o7 o7VarC0;
        boolean z13;
        a3 a3VarR0;
        androidx.compose.ui.graphics.j5 j5VarE;
        long jB;
        long jD;
        final long jD2;
        final a3 a3Var4;
        final androidx.compose.ui.graphics.j5 j5Var4;
        final float f13;
        final boolean z14;
        final long j16;
        final long j17;
        ?? r02;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1403479060);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 == 0) {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    a3Var2 = a3Var;
                    int i19 = h0VarA0.t0(a3Var2) ? 256 : 128;
                    i12 |= i19;
                } else {
                    a3Var2 = a3Var;
                }
                i12 |= i19;
            } else {
                a3Var2 = a3Var;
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
            i14 = i11 & 32;
            if (i14 == 0) {
                i12 |= n.c.f61245m;
                f11 = f10;
            } else {
                f11 = f10;
                if ((196608 & i10) == 0) {
                    i12 |= h0VarA0.R(f11) ? 131072 : 65536;
                }
            }
            if ((1572864 & i10) != 0) {
                i15 = i12 | (((i11 & 64) == 0 && h0VarA0.U(j10)) ? 1048576 : 524288);
            } else {
                i15 = i12;
            }
            if ((i10 & 12582912) != 0) {
                if ((i11 & 128) == 0) {
                    i16 = i18;
                    int i20 = h0VarA0.U(j11) ? 8388608 : 4194304;
                    i15 |= i20;
                } else {
                    i16 = i18;
                }
                i15 |= i20;
            } else {
                i16 = i18;
            }
            if ((i10 & 100663296) == 0) {
                i15 |= ((i11 & 256) == 0 && h0VarA0.U(j12)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
            }
            if ((i10 & 805306368) == 0) {
                i15 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
            }
            i17 = i15;
            if (h0VarA0.r((306783379 & i17) == 306783378, i17 & 1)) {
                h0VarA0.E();
                g0Var2 = g0Var;
                j13 = j10;
                h0Var2 = h0VarA0;
                a3Var3 = a3Var2;
                z12 = z11 ? 1 : 0;
                j5Var3 = j5Var2;
                f12 = f11;
                j14 = j11;
                j15 = j12;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var3 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var;
                    if ((i11 & 4) != 0) {
                        g0Var = g0Var3;
                        z13 = true;
                        a3VarR0 = r0(b3.Closed, null, null, h0VarA0, 6, 6);
                        i17 &= -897;
                    } else {
                        g0Var = g0Var3;
                        z13 = true;
                        a3VarR0 = a3Var2;
                    }
                    if (i13 != 0) {
                        z11 = z13 ? 1 : 0;
                    }
                    if ((i11 & 16) != 0) {
                        j5VarE = i8.f17579a.e(h0VarA0, 6);
                        i17 &= -57345;
                    } else {
                        j5VarE = j5Var2;
                    }
                    float fC = i14 != 0 ? i8.f17579a.c() : f11;
                    if ((i11 & 64) != 0) {
                        jB = i8.f17579a.b(h0VarA0, 6);
                        i17 &= -3670017;
                    } else {
                        jB = j10;
                    }
                    if ((i11 & 128) != 0) {
                        jD = c6.d(jB, h0VarA0, (i17 >> 18) & 14);
                        i17 &= -29360129;
                    } else {
                        jD = j11;
                    }
                    if ((i11 & 256) != 0) {
                        i17 &= -234881025;
                        j5Var4 = j5VarE;
                        f13 = fC;
                        j16 = jB;
                        j17 = jD;
                        jD2 = i8.f17579a.d(h0VarA0, 6);
                        a3Var4 = a3VarR0;
                        z14 = z11;
                        r02 = z13;
                    } else {
                        jD2 = j12;
                        a3Var4 = a3VarR0;
                        j5Var4 = j5VarE;
                        f13 = fC;
                        z14 = z11;
                        j16 = jB;
                        j17 = jD;
                        r02 = z13;
                    }
                } else {
                    h0VarA0.E();
                    if ((i11 & 4) != 0) {
                        i17 &= -897;
                    }
                    if ((i11 & 16) != 0) {
                        i17 &= -57345;
                    }
                    if ((i11 & 64) != 0) {
                        i17 &= -3670017;
                    }
                    if ((i11 & 128) != 0) {
                        i17 &= -29360129;
                    }
                    if ((i11 & 256) != 0) {
                        i17 &= -234881025;
                    }
                    j16 = j10;
                    j17 = j11;
                    jD2 = j12;
                    r02 = 1;
                    a3Var4 = a3Var2;
                    z14 = z11 ? 1 : 0;
                    j5Var4 = j5Var2;
                    f13 = f11;
                }
                androidx.compose.ui.g0 g0Var4 = g0Var;
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-1403479060, i17, -1, "androidx.compose.material.BottomDrawer (Drawer.kt:588)");
                }
                Object objR0 = h0VarA0.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                    h0VarA0.h0(objR0);
                }
                final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
                androidx.compose.foundation.layout.m0.d(androidx.compose.foundation.layout.u9.f(g0Var4, 0.0f, r02, null), null, false, androidx.compose.runtime.internal.a0.e(468886998, r02, new Function3() { // from class: androidx.compose.material.n8
                    @Override // kotlin.jvm.functions.Function3
                    public final Object r(Object obj, Object obj2, Object obj3) {
                        return o9.M(z14, a3Var4, function2, jD2, r0Var, j5Var4, j16, j17, f13, function3, (androidx.compose.foundation.layout.n0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                    }
                }, h0VarA0, 54), h0VarA0, 3072, 6);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                g0Var2 = g0Var4;
                h0Var2 = h0VarA0;
                z12 = z14;
                a3Var3 = a3Var4;
                j15 = jD2;
                j5Var3 = j5Var4;
                j13 = j16;
                j14 = j17;
                f12 = f13;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.o8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return o9.U(function3, g0Var2, a3Var3, z12, j5Var3, f12, j13, j14, j15, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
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
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((i10 & 12582912) != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        i17 = i15;
        if (h0VarA0.r((306783379 & i17) == 306783378, i17 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @androidx.compose.runtime.internal.k0(endOffset = 30484, key = -513067266, startOffset = 29592)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void G(final long j10, final Function0<Unit> function0, final boolean z10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.g0 g0VarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-513067266);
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
                androidx.compose.runtime.j0.Q(-513067266, i11, -1, "androidx.compose.material.BottomDrawerScrim (Drawer.kt:725)");
            }
            if (j10 != 16) {
                h0VarA0.N(1001814516);
                int i12 = i11;
                final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, new androidx.compose.animation.core.a4(0, 0, null, 7, null), 0.0f, null, null, h0VarA0, 48, 28);
                xk.f19830b.getClass();
                final String strA = yk.a(xk.f19832d, h0VarA0, 6);
                if (z10) {
                    h0VarA0.N(1002034864);
                    g0.a aVar = androidx.compose.ui.g0.O;
                    int i13 = i12 & org.objectweb.asm.w.Y1;
                    boolean z11 = i13 == 32;
                    Object objR0 = h0VarA0.r0();
                    if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new c(function0);
                        h0VarA0.h0(objR0);
                    }
                    androidx.compose.ui.g0 g0VarE2 = androidx.compose.ui.input.pointer.a1.e(aVar, function0, (PointerInputEventHandler) objR0);
                    boolean zM = (i13 == 32) | h0VarA0.M(strA);
                    Object objR02 = h0VarA0.r0();
                    if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR02 = new Function1() { // from class: androidx.compose.material.t8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return o9.I(strA, function0, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0VarA0.h0(objR02);
                    }
                    g0VarE = androidx.compose.ui.semantics.y.e(g0VarE2, true, (Function1) objR02);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(1002399548);
                    h0VarA0.J();
                    g0VarE = androidx.compose.ui.g0.O;
                }
                androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.u9.f(androidx.compose.ui.g0.O, 0.0f, 1, null).w3(g0VarE);
                boolean zM2 = h0VarA0.M(d9VarF) | ((i12 & 14) == 4);
                Object objR03 = h0VarA0.r0();
                if (zM2 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR03 = new Function1() { // from class: androidx.compose.material.v8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return o9.K(j10, d9VarF, (androidx.compose.ui.graphics.drawscope.f) obj);
                        }
                    };
                    h0VarA0.h0(objR03);
                }
                androidx.compose.foundation.q1.e(g0VarW3, (Function1) objR03, h0VarA0, 0);
                h0VarA0.J();
            } else {
                h0VarA0.N(1002567940);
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.w8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return o9.L(j10, function0, z10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float H(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(String str, final Function0 function0, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        androidx.compose.ui.semantics.h0.W0(k0Var, null, new Function0() { // from class: androidx.compose.material.j8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                o9.C(function0);
                return Boolean.TRUE;
            }
        }, 1, null);
        return Unit.f107790a;
    }

    private static final boolean J(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(long j10, androidx.compose.runtime.d9 d9Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.drawscope.f.e5(fVar, j10, 0L, 0L, H(d9Var), null, null, 0, org.objectweb.asm.w.f117660e2, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(long j10, Function0 function0, boolean z10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        G(j10, function0, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 28487, key = 468886998, startOffset = 23825)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit M(final boolean z10, final a3 a3Var, Function2 function2, long j10, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.graphics.j5 j5Var, long j11, long j12, float f10, final Function3 function3, androidx.compose.foundation.layout.n0 n0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.foundation.layout.n0 n0Var2;
        int i11;
        if ((i10 & 6) == 0) {
            n0Var2 = n0Var;
            i11 = i10 | (h0Var.M(n0Var2) ? 4 : 2);
        } else {
            n0Var2 = n0Var;
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(468886998, i11, -1, "androidx.compose.material.BottomDrawer.<anonymous> (Drawer.kt:591)");
            }
            final float fO = androidx.compose.ui.unit.c.o(n0Var2.j());
            final boolean z11 = androidx.compose.ui.unit.c.p(n0Var2.j()) > androidx.compose.ui.unit.c.o(n0Var2.j());
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarA = androidx.compose.foundation.layout.u9.A(aVar, 0.0f, 0.0f, eVar.I4(androidx.compose.ui.unit.c.p(n0Var2.j())), eVar.I4(androidx.compose.ui.unit.c.o(n0Var2.j())), 3, null);
            androidx.compose.ui.g0 g0VarB = z10 ? androidx.compose.ui.input.nestedscroll.d.b(aVar, a3Var.o(), null, 2, null) : aVar;
            boolean z12 = h0Var.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl;
            aVar.getClass();
            androidx.compose.ui.g0 g0VarE = r.e(g0VarB, a3Var.l(), androidx.compose.foundation.gestures.u3.Vertical, z10, z12, null, false, 48, null);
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
            Function2 function2A = n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            function2.invoke(h0Var, j.a(aVar2, h0Var, g0VarN, 0));
            boolean zP = h0Var.P(z10) | h0Var.t0(a3Var) | h0Var.t0(r0Var);
            Object objR0 = h0Var.r0();
            if (zP || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material.z8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return o9.N(z10, a3Var, r0Var);
                    }
                };
                h0Var.h0(objR0);
            }
            G(j10, (Function0) objR0, a3Var.s() != b3.Closed, h0Var, 0);
            xk.f19830b.getClass();
            final String strA = yk.a(xk.f19831c, h0Var, 6);
            boolean zR = h0Var.R(fO) | h0Var.P(z11) | h0Var.t0(a3Var);
            Object objR02 = h0Var.r0();
            if (zR || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material.a9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return o9.O(a3Var, fO, z11, (androidx.compose.ui.unit.v) obj);
                    }
                };
                h0Var.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarA2 = androidx.compose.ui.layout.h2.a(g0VarA, (Function1) objR02);
            boolean zT0 = h0Var.t0(a3Var);
            Object objR03 = h0Var.r0();
            if (zT0 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material.b9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return o9.Q(a3Var, (androidx.compose.ui.unit.e) obj);
                    }
                };
                h0Var.h0(objR03);
            }
            androidx.compose.ui.g0 g0VarJ = androidx.compose.foundation.layout.q7.j(g0VarA2, (Function1) objR03);
            boolean zM = h0Var.M(strA) | h0Var.t0(a3Var) | h0Var.t0(r0Var);
            Object objR04 = h0Var.r0();
            if (zM || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                objR04 = new Function1() { // from class: androidx.compose.material.c9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return o9.R(strA, a3Var, r0Var, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0Var.h0(objR04);
            }
            il.j(androidx.compose.ui.semantics.y.f(g0VarJ, false, (Function1) objR04, 1, null), j5Var, j11, j12, null, f10, androidx.compose.runtime.internal.a0.e(1691510868, true, new Function2() { // from class: androidx.compose.material.d9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return o9.T(function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 1572864, 16);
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
    public static final Unit N(boolean z10, a3 a3Var, kotlinx.coroutines.r0 r0Var) {
        if (z10 && a3Var.j(b3.Closed)) {
            kotlinx.coroutines.k.f(r0Var, null, null, new a(a3Var, null), 3, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit O(a3 a3Var, final float f10, final boolean z10, androidx.compose.ui.unit.v vVar) {
        b3 b3VarM;
        final float fQ = (int) (vVar.q() & 4294967295L);
        d8<b3> d8VarA = r.a(new Function1() { // from class: androidx.compose.material.e9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o9.P(f10, fQ, z10, (e8) obj);
            }
        });
        if (a3Var.l().u().m() > 0) {
            int i10 = h.f18390a[a3Var.s().ordinal()];
            if (i10 == 1) {
                b3VarM = b3.Closed;
            } else {
                if (i10 != 2 && i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                b3VarM = b3.Open;
                qc qcVar = (qc) d8VarA;
                if (!qcVar.d(b3VarM)) {
                    b3VarM = b3.Expanded;
                    if (!qcVar.d(b3VarM)) {
                        b3VarM = b3.Closed;
                    }
                }
            }
        } else {
            if (((qc) d8VarA).d(a3Var.m())) {
                b3VarM = a3Var.m();
            }
        }
        a3Var.l().U(d8VarA, b3VarM);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(float f10, float f11, boolean z10, e8 e8Var) {
        e8Var.a(b3.Closed, f10);
        float f12 = 0.5f * f10;
        if (f11 > f12 || z10) {
            e8Var.a(b3.Open, f12);
        }
        if (f11 > 0.0f) {
            e8Var.a(b3.Expanded, Math.max(0.0f, f10 - f11));
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.r Q(a3 a3Var, androidx.compose.ui.unit.e eVar) {
        return androidx.compose.ui.unit.r.c((((long) MathKt.L0(a3Var.z())) & 4294967295L) | (((long) 0) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(String str, final a3 a3Var, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.Q1(k0Var, str);
        if (a3Var.v()) {
            androidx.compose.ui.semantics.h0.p(k0Var, null, new Function0() { // from class: androidx.compose.material.p8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    o9.x(a3Var, r0Var);
                    return Boolean.TRUE;
                }
            }, 1, null);
        }
        return Unit.f107790a;
    }

    private static final boolean S(a3 a3Var, kotlinx.coroutines.r0 r0Var) {
        if (!a3Var.j(b3.Closed)) {
            return true;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new b(a3Var, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 28471, key = 1691510868, startOffset = 28408)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit T(Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1691510868, i10, -1, "androidx.compose.material.BottomDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:687)");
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
    public static final Unit U(Function3 function3, androidx.compose.ui.g0 g0Var, a3 a3Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, long j12, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        F(function3, g0Var, a3Var, z10, j5Var, f10, j10, j11, j12, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.input.nestedscroll.a V(z<?> zVar) {
        return new d(zVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0102  */
    @androidx.compose.runtime.internal.k0(endOffset = 21479, key = 1979404999, startOffset = 17422)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void W(@qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, @qd.m w9 w9Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, long j12, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        w9 w9Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i14;
        float f11;
        int i15;
        final androidx.compose.ui.g0 g0Var3;
        final w9 w9Var3;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final float f12;
        final long j13;
        final long j14;
        final long j15;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        w9 w9VarU0;
        androidx.compose.ui.graphics.j5 j5VarE;
        long jB;
        long jD;
        final long jD2;
        final w9 w9Var4;
        final androidx.compose.ui.graphics.j5 j5Var4;
        final float f13;
        final long j16;
        final long j17;
        final boolean z13;
        int i16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1979404999);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    w9Var2 = w9Var;
                    int i18 = h0VarA0.M(w9Var2) ? 256 : 128;
                    i12 |= i18;
                } else {
                    w9Var2 = w9Var;
                }
                i12 |= i18;
            } else {
                w9Var2 = w9Var;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        j5Var2 = j5Var;
                        int i19 = h0VarA0.M(j5Var2) ? 16384 : 8192;
                        i12 |= i19;
                    } else {
                        j5Var2 = j5Var;
                    }
                    i12 |= i19;
                } else {
                    j5Var2 = j5Var;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        f11 = f10;
                        i12 |= h0VarA0.R(f11) ? 131072 : 65536;
                    }
                    if ((1572864 & i10) != 0) {
                        if ((i11 & 64) == 0) {
                            i16 = i12;
                            int i20 = h0VarA0.U(j10) ? 1048576 : 524288;
                            i15 = i16 | i20;
                        } else {
                            i16 = i12;
                        }
                        i15 = i16 | i20;
                    } else {
                        i15 = i12;
                    }
                    if ((i10 & 12582912) == 0) {
                        i15 |= ((i11 & 128) == 0 && h0VarA0.U(j11)) ? 8388608 : 4194304;
                    }
                    if ((100663296 & i10) == 0) {
                        i15 |= ((i11 & 256) == 0 && h0VarA0.U(j12)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    if ((805306368 & i10) == 0) {
                        i15 |= h0VarA0.t0(function2) ? 536870912 : 268435456;
                    }
                    if (h0VarA0.r((306783379 & i15) == 306783378, i15 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        w9Var3 = w9Var2;
                        z12 = z11;
                        j5Var3 = j5Var2;
                        f12 = f11;
                        j13 = j10;
                        j14 = j11;
                        j15 = j12;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if ((i11 & 4) != 0) {
                                w9VarU0 = u0(x9.Closed, null, h0VarA0, 6, 2);
                                i15 &= -897;
                            } else {
                                w9VarU0 = w9Var2;
                            }
                            if (i13 != 0) {
                                z11 = true;
                            }
                            if ((i11 & 16) != 0) {
                                j5VarE = i8.f17579a.e(h0VarA0, 6);
                                i15 &= -57345;
                            } else {
                                j5VarE = j5Var2;
                            }
                            float fC = i14 != 0 ? i8.f17579a.c() : f11;
                            if ((i11 & 64) != 0) {
                                jB = i8.f17579a.b(h0VarA0, 6);
                                i15 &= -3670017;
                            } else {
                                jB = j10;
                            }
                            if ((i11 & 128) != 0) {
                                jD = c6.d(jB, h0VarA0, (i15 >> 18) & 14);
                                i15 &= -29360129;
                            } else {
                                jD = j11;
                            }
                            if ((i11 & 256) != 0) {
                                jD2 = i8.f17579a.d(h0VarA0, 6);
                                i15 &= -234881025;
                            } else {
                                jD2 = j12;
                            }
                            w9Var4 = w9VarU0;
                            j5Var4 = j5VarE;
                            f13 = fC;
                            j16 = jB;
                            j17 = jD;
                            z13 = z11;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i15 &= -897;
                            }
                            if ((i11 & 16) != 0) {
                                i15 &= -57345;
                            }
                            if ((i11 & 64) != 0) {
                                i15 &= -3670017;
                            }
                            if ((i11 & 128) != 0) {
                                i15 &= -29360129;
                            }
                            if ((i11 & 256) != 0) {
                                i15 &= -234881025;
                            }
                            j16 = j10;
                            j17 = j11;
                            jD2 = j12;
                            g0Var4 = g0Var2;
                            w9Var4 = w9Var2;
                            z13 = z11;
                            j5Var4 = j5Var2;
                            f13 = f11;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1979404999, i15, -1, "androidx.compose.material.ModalDrawer (Drawer.kt:461)");
                        }
                        Object objR0 = h0VarA0.r0();
                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                            h0VarA0.h0(objR0);
                        }
                        final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
                        androidx.compose.foundation.layout.m0.d(androidx.compose.foundation.layout.u9.f(g0Var4, 0.0f, 1, null), null, false, androidx.compose.runtime.internal.a0.e(-1549911011, true, new Function3() { // from class: androidx.compose.material.f9
                            @Override // kotlin.jvm.functions.Function3
                            public final Object r(Object obj, Object obj2, Object obj3) {
                                return o9.X(w9Var4, z13, r0Var, jD2, j5Var4, j16, j17, f13, function2, function3, (androidx.compose.foundation.layout.n0) obj, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                            }
                        }, h0VarA0, 54), h0VarA0, 3072, 6);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        w9Var3 = w9Var4;
                        z12 = z13;
                        j15 = jD2;
                        j5Var3 = j5Var4;
                        j13 = j16;
                        j14 = j17;
                        f12 = f13;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.h9
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return o9.g0(function3, g0Var3, w9Var3, z12, j5Var3, f12, j13, j14, j15, function2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                f11 = f10;
                if ((1572864 & i10) != 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((100663296 & i10) == 0) {
                }
                if ((805306368 & i10) == 0) {
                }
                if (h0VarA0.r((306783379 & i15) == 306783378, i15 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            z11 = z10;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            f11 = f10;
            if ((1572864 & i10) != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((100663296 & i10) == 0) {
            }
            if ((805306368 & i10) == 0) {
            }
            if (h0VarA0.r((306783379 & i15) == 306783378, i15 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        z11 = z10;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        f11 = f10;
        if ((1572864 & i10) != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((100663296 & i10) == 0) {
        }
        if ((805306368 & i10) == 0) {
        }
        if (h0VarA0.r((306783379 & i15) == 306783378, i15 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 21477, key = -1549911011, startOffset = 18056)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit X(final w9 w9Var, final boolean z10, final kotlinx.coroutines.r0 r0Var, long j10, androidx.compose.ui.graphics.j5 j5Var, long j11, long j12, float f10, Function2 function2, final Function3 function3, androidx.compose.foundation.layout.n0 n0Var, androidx.compose.runtime.h0 h0Var, int i10) {
        androidx.compose.foundation.layout.n0 n0Var2;
        int i11;
        boolean z11;
        boolean z12;
        if ((i10 & 6) == 0) {
            n0Var2 = n0Var;
            i11 = i10 | (h0Var.M(n0Var2) ? 4 : 2);
        } else {
            n0Var2 = n0Var;
            i11 = i10;
        }
        if (h0Var.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1549911011, i11, -1, "androidx.compose.material.ModalDrawer.<anonymous> (Drawer.kt:464)");
            }
            long j13 = n0Var2.j();
            if (!androidx.compose.ui.unit.c.j(j13)) {
                throw new IllegalStateException("Drawer shouldn't have infinite width");
            }
            final float f11 = -androidx.compose.ui.unit.c.p(j13);
            final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
            boolean zM = h0Var.M(w9Var) | h0Var.M(eVar) | h0Var.R(f11);
            Object objR0 = h0Var.r0();
            final float f12 = 0.0f;
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function0() { // from class: androidx.compose.material.k9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return o9.Y(w9Var, eVar, f11, 0.0f);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.runtime.y1.m((Function0) objR0, h0Var, 0);
            if (h0Var.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl) {
                z11 = false;
                z12 = true;
            } else {
                z11 = false;
                z12 = false;
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarE = r.e(aVar, w9Var.i(), androidx.compose.foundation.gestures.u3.Horizontal, z10, z12, null, false, 48, null);
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarE);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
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
            Function2 function2A = n.a(aVar3, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
            androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, aVar);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B2);
            } else {
                h0Var.v();
            }
            Function2 function2A2 = n.a(aVar3, h0Var, f1VarK2, h0Var, z0VarU2);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                o.a(iJ2, h0Var, iJ2, function2A2);
            }
            function2.invoke(h0Var, j.a(aVar3, h0Var, g0VarN2, 0));
            h0Var.y();
            boolean zR = w9Var.r();
            boolean zP = h0Var.P(z10) | h0Var.M(w9Var) | h0Var.t0(r0Var);
            Object objR02 = h0Var.r0();
            if (zP || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function0() { // from class: androidx.compose.material.l9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return o9.a0(z10, w9Var, r0Var);
                    }
                };
                h0Var.h0(objR02);
            }
            Function0 function0 = (Function0) objR02;
            boolean zR2 = h0Var.R(f11) | h0Var.M(w9Var);
            Object objR03 = h0Var.r0();
            if (zR2 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                final float f13 = 0.0f;
                objR03 = new Function0() { // from class: androidx.compose.material.m9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(o9.b0(f11, 0.0f, w9Var));
                    }
                };
                h0Var.h0(objR03);
            }
            h0(zR, function0, (Function0) objR03, j10, h0Var, 0);
            xk.f19830b.getClass();
            final String strA = yk.a(xk.f19831c, h0Var, 6);
            androidx.compose.ui.unit.e eVar2 = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
            androidx.compose.ui.g0 g0VarZ = androidx.compose.foundation.layout.u9.z(aVar, eVar2.I4(androidx.compose.ui.unit.c.r(j13)), eVar2.I4(androidx.compose.ui.unit.c.q(j13)), eVar2.I4(androidx.compose.ui.unit.c.p(j13)), eVar2.I4(androidx.compose.ui.unit.c.o(j13)));
            boolean zM2 = h0Var.M(w9Var);
            Object objR04 = h0Var.r0();
            if (zM2 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                objR04 = new Function1() { // from class: androidx.compose.material.n9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return o9.c0(w9Var, (androidx.compose.ui.unit.e) obj);
                    }
                };
                h0Var.h0(objR04);
            }
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.q7.j(g0VarZ, (Function1) objR04), 0.0f, 0.0f, f18365a, 0.0f, 11, null);
            boolean zM3 = h0Var.M(strA) | h0Var.M(w9Var) | h0Var.t0(r0Var);
            Object objR05 = h0Var.r0();
            if (zM3 || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                objR05 = new Function1() { // from class: androidx.compose.material.k8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return o9.d0(strA, w9Var, r0Var, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0Var.h0(objR05);
            }
            il.j(androidx.compose.ui.semantics.y.f(g0VarW, false, (Function1) objR05, 1, null), j5Var, j11, j12, null, f10, androidx.compose.runtime.internal.a0.e(1265707871, true, new Function2() { // from class: androidx.compose.material.l8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return o9.f0(function3, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            }, h0Var, 54), h0Var, 1572864, 16);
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
    public static final Unit Y(w9 w9Var, androidx.compose.ui.unit.e eVar, final float f10, final float f11) {
        w9Var.v(eVar);
        z.V(w9Var.i(), r.a(new Function1() { // from class: androidx.compose.material.g9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o9.Z(f10, f11, (e8) obj);
            }
        }), null, 2, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(float f10, float f11, e8 e8Var) {
        e8Var.a(x9.Closed, f10);
        e8Var.a(x9.Open, f11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(boolean z10, w9 w9Var, kotlinx.coroutines.r0 r0Var) {
        if (z10 && w9Var.i().x().invoke(x9.Closed).booleanValue()) {
            kotlinx.coroutines.k.f(r0Var, null, null, new e(w9Var, null), 3, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float b0(float f10, float f11, w9 w9Var) {
        return q0(f10, f11, w9Var.u());
    }

    public static /* synthetic */ boolean c(x9 x9Var) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.r c0(w9 w9Var, androidx.compose.ui.unit.e eVar) {
        return androidx.compose.ui.unit.r.c((((long) MathKt.L0(w9Var.u())) << 32) | (((long) 0) & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(String str, final w9 w9Var, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.Q1(k0Var, str);
        if (w9Var.r()) {
            androidx.compose.ui.semantics.h0.p(k0Var, null, new Function0() { // from class: androidx.compose.material.m8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    o9.q(w9Var, r0Var);
                    return Boolean.TRUE;
                }
            }, 1, null);
        }
        return Unit.f107790a;
    }

    private static final boolean e0(w9 w9Var, kotlinx.coroutines.r0 r0Var) {
        if (!w9Var.i().x().invoke(x9.Closed).booleanValue()) {
            return true;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new f(w9Var, null), 3, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 21461, key = 1265707871, startOffset = 21374)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit f0(Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1265707871, i10, -1, "androidx.compose.material.ModalDrawer.<anonymous>.<anonymous>.<anonymous> (Drawer.kt:540)");
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.foundation.layout.u9.f(androidx.compose.ui.g0.O, 0.0f, 1, null);
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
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
            Function2 function2A = n.a(aVar, h0Var, f1VarB, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, androidx.compose.foundation.layout.u0.f10483a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(Function3 function3, androidx.compose.ui.g0 g0Var, w9 w9Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, float f10, long j10, long j11, long j12, Function2 function2, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        W(function3, g0Var, w9Var, z10, j5Var, f10, j10, j11, j12, function2, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 31152, key = 1983403750, startOffset = 30506)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void h0(final boolean z10, final Function0<Unit> function0, final Function0<Float> function02, final long j10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.g0 g0VarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1983403750);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function0) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function02) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.U(j10) ? 2048 : 1024;
        }
        if (h0VarA0.r((i11 & 1171) != 1170, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1983403750, i11, -1, "androidx.compose.material.Scrim (Drawer.kt:751)");
            }
            xk.f19830b.getClass();
            final String strA = yk.a(xk.f19832d, h0VarA0, 6);
            if (z10) {
                h0VarA0.N(1716213970);
                g0.a aVar = androidx.compose.ui.g0.O;
                int i12 = i11 & org.objectweb.asm.w.Y1;
                boolean z11 = i12 == 32;
                Object objR0 = h0VarA0.r0();
                if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new g(function0);
                    h0VarA0.h0(objR0);
                }
                androidx.compose.ui.g0 g0VarE2 = androidx.compose.ui.input.pointer.a1.e(aVar, function0, (PointerInputEventHandler) objR0);
                boolean zM = (i12 == 32) | h0VarA0.M(strA);
                Object objR02 = h0VarA0.r0();
                if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new Function1() { // from class: androidx.compose.material.q8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return o9.i0(strA, function0, (androidx.compose.ui.semantics.k0) obj);
                        }
                    };
                    h0VarA0.h0(objR02);
                }
                g0VarE = androidx.compose.ui.semantics.y.e(g0VarE2, true, (Function1) objR02);
                h0VarA0.J();
            } else {
                h0VarA0.N(1716538044);
                h0VarA0.J();
                g0VarE = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.u9.f(androidx.compose.ui.g0.O, 0.0f, 1, null).w3(g0VarE);
            boolean z12 = ((i11 & 7168) == 2048) | ((i11 & 896) == 256);
            Object objR03 = h0VarA0.r0();
            if (z12 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material.r8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return o9.k0(j10, function02, (androidx.compose.ui.graphics.drawscope.f) obj);
                    }
                };
                h0VarA0.h0(objR03);
            }
            androidx.compose.foundation.q1.e(g0VarW3, (Function1) objR03, h0VarA0, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material.s8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return o9.l0(z10, function0, function02, j10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(String str, final Function0 function0, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        androidx.compose.ui.semantics.h0.W0(k0Var, null, new Function0() { // from class: androidx.compose.material.u8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                o9.l(function0);
                return Boolean.TRUE;
            }
        }, 1, null);
        return Unit.f107790a;
    }

    public static /* synthetic */ boolean j(b3 b3Var) {
        return true;
    }

    private static final boolean j0(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(long j10, Function0 function0, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.drawscope.f.e5(fVar, j10, 0L, 0L, ((Number) function0.invoke()).floatValue(), null, null, 0, org.objectweb.asm.w.f117660e2, null);
        return Unit.f107790a;
    }

    public static boolean l(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(boolean z10, Function0 function0, Function0 function02, long j10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        h0(z10, function0, function02, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    public static w9 m(x9 x9Var, Function1 function1) {
        return new w9(x9Var, function1);
    }

    public static final androidx.compose.ui.input.nestedscroll.a m0(z zVar) {
        return new d(zVar);
    }

    public static /* synthetic */ boolean q(w9 w9Var, kotlinx.coroutines.r0 r0Var) {
        e0(w9Var, r0Var);
        return true;
    }

    private static final float q0(float f10, float f11, float f12) {
        float f13 = (f12 - f10) / (f11 - f10);
        if (f13 < 0.0f) {
            f13 = 0.0f;
        }
        if (f13 > 1.0f) {
            return 1.0f;
        }
        return f13;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 15791, key = 1477366969, startOffset = 15292)
    @qd.l
    @androidx.compose.runtime.q
    public static final a3 r0(@qd.l final b3 b3Var, @qd.m final Function1<? super b3, Boolean> function1, @qd.m final androidx.compose.animation.core.n<Float> nVar, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new x8();
                h0Var.h0(objR0);
            }
            function1 = (Function1) objR0;
        }
        if ((i11 & 4) != 0) {
            nVar = i8.f17579a.a();
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1477366969, i10, -1, "androidx.compose.material.rememberBottomDrawerState (Drawer.kt:409)");
        }
        final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        Object[] objArr = {eVar};
        androidx.compose.runtime.saveable.d0<a3, b3> d0VarC = a3.f16230d.c(eVar, function1, nVar);
        boolean z10 = true;
        boolean zM = ((((i10 & 14) ^ 6) > 4 && h0Var.T(b3Var.ordinal())) || (i10 & 6) == 4) | h0Var.M(eVar);
        if ((((i10 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.M(function1)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean zT0 = zM | z10 | h0Var.t0(nVar);
        Object objR02 = h0Var.r0();
        if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function0() { // from class: androidx.compose.material.y8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return o9.t(b3Var, eVar, function1, nVar);
                }
            };
            h0Var.h0(objR02);
        }
        a3 a3Var = (a3) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return a3Var;
    }

    private static final boolean s0(b3 b3Var) {
        return true;
    }

    public static a3 t(b3 b3Var, androidx.compose.ui.unit.e eVar, Function1 function1, androidx.compose.animation.core.n nVar) {
        return new a3(b3Var, eVar, function1, nVar);
    }

    private static final a3 t0(b3 b3Var, androidx.compose.ui.unit.e eVar, Function1 function1, androidx.compose.animation.core.n nVar) {
        return new a3(b3Var, eVar, function1, nVar);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 14939, key = -1435874229, startOffset = 14667)
    @qd.l
    @androidx.compose.runtime.q
    public static final w9 u0(@qd.l final x9 x9Var, @qd.m final Function1<? super x9, Boolean> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new i9();
                h0Var.h0(objR0);
            }
            function1 = (Function1) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1435874229, i10, -1, "androidx.compose.material.rememberDrawerState (Drawer.kt:390)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<w9, x9> d0VarC = w9.f19685c.c(function1);
        boolean z10 = true;
        boolean z11 = (((i10 & 14) ^ 6) > 4 && h0Var.T(x9Var.ordinal())) || (i10 & 6) == 4;
        if ((((i10 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.M(function1)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR02 = h0Var.r0();
        if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function0() { // from class: androidx.compose.material.j9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return o9.m(x9Var, function1);
                }
            };
            h0Var.h0(objR02);
        }
        w9 w9Var = (w9) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return w9Var;
    }

    private static final boolean v0(x9 x9Var) {
        return true;
    }

    private static final w9 w0(x9 x9Var, Function1 function1) {
        return new w9(x9Var, function1);
    }

    public static /* synthetic */ boolean x(a3 a3Var, kotlinx.coroutines.r0 r0Var) {
        S(a3Var, r0Var);
        return true;
    }
}
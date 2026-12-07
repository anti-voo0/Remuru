package androidx.constraintlayout.compose;

import android.annotation.SuppressLint;
import androidx.compose.runtime.b8;
import androidx.compose.runtime.c5;
import androidx.compose.runtime.d5;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.e8;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.t8;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.t5;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.constraintlayout.compose.m0;
import androidx.media3.exoplayer.i5;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ah\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\n\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u001e\b\u0004\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0087\b¢\u0006\u0004\b\u000f\u0010\u0010\u001ap\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\n\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u001e\b\u0004\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0087\b¢\u0006\u0004\b\u0014\u0010\u0015\u001ae\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\n\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0013\b\u0004\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\fH\u0087\b¢\u0006\u0004\b\u0018\u0010\u0019\u001am\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0010\b\n\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0013\b\u0004\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\fH\u0087\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001c\u0010#\u001a\u00020\"*\u00020\u001f2\u0006\u0010!\u001a\u00020 ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u001c\u0010&\u001a\u00020%*\u00020\u001f2\u0006\u0010!\u001a\u00020 ø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a\u001e\u0010)\u001a\u00020(*\u00020%2\u0006\u0010!\u001a\u00020 H\u0007ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001a\u001c\u0010+\u001a\u00020(*\u00020%2\u0006\u0010!\u001a\u00020 ø\u0001\u0000¢\u0006\u0004\b+\u0010*\u001a\u001c\u0010,\u001a\u00020(*\u00020\"2\u0006\u0010!\u001a\u00020 ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a%\u00100\u001a\u00020\u00162\b\b\u0001\u0010\u000e\u001a\u00020.2\n\b\u0003\u0010/\u001a\u0004\u0018\u00010.H\u0007¢\u0006\u0004\b0\u00101\u001a\u0017\u00103\u001a\u00020\u00162\b\b\u0001\u00102\u001a\u00020.¢\u0006\u0004\b3\u00104\u001a\u001f\u00106\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u00162\b\b\u0001\u00102\u001a\u00020.¢\u0006\u0004\b6\u00107\u001a&\u0010:\u001a\u00020\u00162\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\b\r¢\u0006\u0004\b:\u0010;\u001a.\u0010<\u001a\u00020\u00162\u0006\u00105\u001a\u00020\u00162\u0017\u00109\u001a\u0013\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\b\r¢\u0006\u0004\b<\u0010=\u001a0\u0010E\u001a\u00020\b*\u00020>2\u0006\u0010@\u001a\u00020?2\u0006\u0010B\u001a\u00020A2\b\b\u0002\u0010D\u001a\u00020CH\u0000ø\u0001\u0000¢\u0006\u0004\bE\u0010F\u001a%\u0010L\u001a\u00020\b2\u0006\u0010H\u001a\u00020G2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020J0IH\u0000¢\u0006\u0004\bL\u0010M\u001a\u0013\u0010O\u001a\u00020.*\u00020NH\u0000¢\u0006\u0004\bO\u0010P\"\u0014\u0010R\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010Q\"\u0015\u0010U\u001a\u00020\"*\u00020\u001f8F¢\u0006\u0006\u001a\u0004\bS\u0010T\"\u0015\u0010X\u001a\u00020%*\u00020\u001f8F¢\u0006\u0006\u001a\u0004\bV\u0010W\"\u0015\u0010U\u001a\u00020(*\u00020%8F¢\u0006\u0006\u001a\u0004\bY\u0010Z\"\u0015\u0010X\u001a\u00020(*\u00020\"8F¢\u0006\u0006\u001a\u0004\b[\u0010\\*\f\b\u0000\u0010^\"\u00020]2\u00020]*\f\b\u0000\u0010`\"\u00020_2\u00020_\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006c²\u0006\u000e\u0010a\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010b\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "", "optimizationLevel", "Landroidx/compose/animation/core/n;", "", "animateChangesSpec", "Lkotlin/Function0;", "", "finishedAnimationListener", "Lkotlin/Function1;", "Landroidx/constraintlayout/compose/w;", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "a", "(Landroidx/compose/ui/g0;ILandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "", "animateChanges", "animationSpec", "b", "(Landroidx/compose/ui/g0;IZLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/constraintlayout/compose/a0;", "constraintSet", "c", "(Landroidx/constraintlayout/compose/a0;Landroidx/compose/ui/g0;ILandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "d", "(Landroidx/constraintlayout/compose/a0;Landroidx/compose/ui/g0;IZLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "", "x", "()Ljava/lang/Object;", "Landroidx/constraintlayout/compose/m0$a;", "Landroidx/compose/ui/unit/i;", "dp", "Landroidx/constraintlayout/compose/m0$c;", "r", "(Landroidx/constraintlayout/compose/m0$a;F)Landroidx/constraintlayout/compose/m0$c;", "Landroidx/constraintlayout/compose/m0$d;", "u", "(Landroidx/constraintlayout/compose/m0$a;F)Landroidx/constraintlayout/compose/m0$d;", "Landroidx/constraintlayout/compose/m0;", "t", "(Landroidx/constraintlayout/compose/m0$d;F)Landroidx/constraintlayout/compose/m0;", "s", "v", "(Landroidx/constraintlayout/compose/m0$c;F)Landroidx/constraintlayout/compose/m0;", "", "overrideVariables", "l", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/h0;II)Landroidx/constraintlayout/compose/a0;", "jsonContent", "k", "(Ljava/lang/String;)Landroidx/constraintlayout/compose/a0;", "extendConstraintSet", "i", "(Landroidx/constraintlayout/compose/a0;Ljava/lang/String;)Landroidx/constraintlayout/compose/a0;", "Landroidx/constraintlayout/compose/e0;", "description", "m", "(Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/a0;", "j", "(Landroidx/constraintlayout/compose/a0;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/compose/a0;", "Landroidx/compose/ui/layout/t2$a;", "Landroidx/compose/ui/layout/t2;", "placeable", "Landroidx/constraintlayout/core/state/v;", "frame", "Landroidx/compose/ui/unit/r;", "offset", "C", "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;Landroidx/constraintlayout/core/state/v;J)V", "Landroidx/constraintlayout/compose/x2;", "state", "", "Landroidx/compose/ui/layout/e1;", "measurables", "w", "(Landroidx/constraintlayout/compose/x2;Ljava/util/List;)V", "Landroidx/constraintlayout/core/widgets/e;", "E", "(Landroidx/constraintlayout/core/widgets/e;)Ljava/lang/String;", "Z", "DEBUG", "y", "(Landroidx/constraintlayout/compose/m0$a;)Landroidx/constraintlayout/compose/m0$c;", "atLeastWrapContent", "A", "(Landroidx/constraintlayout/compose/m0$a;)Landroidx/constraintlayout/compose/m0$d;", "atMostWrapContent", "z", "(Landroidx/constraintlayout/compose/m0$d;)Landroidx/constraintlayout/compose/m0;", "B", "(Landroidx/constraintlayout/compose/m0$c;)Landroidx/constraintlayout/compose/m0;", "Landroidx/constraintlayout/core/state/e;", "SolverDimension", "Landroidx/constraintlayout/core/state/k;", "SolverState", "startConstraint", "endConstraint", "constraintlayout-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 11 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,2303:1\n359#1,2:2390\n361#1,2:2398\n363#1,7:2401\n401#1,10:2408\n400#1:2418\n412#1,4:2419\n416#1,7:2424\n446#1,12:2431\n472#1:2443\n768#1,3:2604\n771#1,8:2613\n796#1,3:2621\n795#1:2624\n802#1,5:2659\n807#1,2:2665\n829#1,9:2667\n838#1,7:2713\n845#1,16:2724\n1225#2,6:2304\n1225#2,6:2310\n1225#2,3:2316\n1228#2,3:2320\n1225#2,6:2323\n1225#2,6:2329\n1225#2,6:2335\n1225#2,6:2342\n1225#2,6:2348\n1225#2,6:2354\n1225#2,6:2360\n1225#2,6:2366\n1225#2,6:2372\n1225#2,6:2378\n1225#2,6:2384\n1225#2,6:2392\n1225#2,6:2444\n1225#2,6:2450\n1225#2,6:2456\n1225#2,6:2462\n1225#2,6:2468\n1225#2,6:2474\n1225#2,6:2480\n1225#2,6:2500\n1225#2,6:2526\n1225#2,6:2532\n1225#2,6:2539\n1225#2,6:2545\n1225#2,6:2588\n1225#2,6:2598\n1225#2,6:2607\n1225#2,6:2740\n1#3:2319\n1#3:2400\n1#3:2508\n1#3:2641\n77#4:2341\n77#4:2423\n77#4:2538\n77#4:2664\n139#5:2486\n134#5,13:2487\n147#5,2:2506\n152#5:2509\n168#5,14:2510\n167#5:2524\n183#5:2525\n139#5:2625\n134#5,15:2626\n152#5:2642\n168#5,14:2643\n167#5:2657\n183#5:2658\n71#6:2551\n67#6,7:2552\n74#6:2587\n78#6:2597\n71#6:2676\n67#6,7:2677\n74#6:2712\n78#6:2723\n79#7,6:2559\n86#7,4:2574\n90#7,2:2584\n94#7:2596\n79#7,6:2684\n86#7,4:2699\n90#7,2:2709\n94#7:2722\n368#8,9:2565\n377#8:2586\n378#8,2:2594\n368#8,9:2690\n377#8:2711\n378#8,2:2720\n4034#9,6:2578\n4034#9,6:2703\n33#10,6:2746\n81#11:2752\n107#11,2:2753\n81#11:2755\n107#11,2:2756\n*S KotlinDebug\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n*L\n496#1:2390,2\n496#1:2398,2\n496#1:2401,7\n496#1:2408,10\n496#1:2418\n496#1:2419,4\n496#1:2424,7\n496#1:2431,12\n496#1:2443\n886#1:2604,3\n886#1:2613,8\n886#1:2621,3\n886#1:2624\n886#1:2659,5\n886#1:2665,2\n886#1:2667,9\n886#1:2713,7\n886#1:2724,16\n360#1:2304,6\n361#1:2310,6\n362#1:2316,3\n362#1:2320,3\n363#1:2323,6\n364#1:2329,6\n367#1:2335,6\n416#1:2342,6\n417#1:2348,6\n418#1:2354,6\n419#1:2360,6\n420#1:2366,6\n422#1:2372,6\n446#1:2378,6\n455#1:2384,6\n496#1:2392,6\n770#1:2444,6\n771#1:2450,6\n772#1:2456,6\n773#1:2462,6\n774#1:2468,6\n776#1:2474,6\n778#1:2480,6\n795#1:2500,6\n803#1:2526,6\n805#1:2532,6\n807#1:2539,6\n808#1:2545,6\n840#1:2588,6\n848#1:2598,6\n886#1:2607,6\n1350#1:2740,6\n496#1:2400\n795#1:2508\n886#1:2641\n415#1:2341\n496#1:2423\n806#1:2538\n886#1:2664\n795#1:2486\n795#1:2487,13\n795#1:2506,2\n795#1:2509\n795#1:2510,14\n795#1:2524\n795#1:2525\n886#1:2625\n886#1:2626,15\n886#1:2642\n886#1:2643,14\n886#1:2657\n886#1:2658\n837#1:2551\n837#1:2552,7\n837#1:2587\n837#1:2597\n886#1:2676\n886#1:2677,7\n886#1:2712\n886#1:2723\n837#1:2559,6\n837#1:2574,4\n837#1:2584,2\n837#1:2596\n886#1:2684,6\n886#1:2699,4\n886#1:2709,2\n886#1:2722\n837#1:2565,9\n837#1:2586\n837#1:2594,2\n886#1:2690,9\n886#1:2711\n886#1:2720,2\n837#1:2578,6\n886#1:2703,6\n2274#1:2746,6\n770#1:2752\n770#1:2753,2\n771#1:2755\n771#1:2756,2\n*E\n"})
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f38354a = false;

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/constraintlayout/compose/e2;", "", "d", "(Landroidx/constraintlayout/compose/e2;Landroidx/compose/runtime/h0;I)V", "androidx/constraintlayout/compose/d2$a"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nMotionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MotionLayout.kt\nandroidx/constraintlayout/compose/MotionLayoutKt$MotionLayout$contentDelegate$1\n+ 2 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt\n*L\n1#1,166:1\n800#2:167\n*E\n"})
    public static final class a extends Lambda implements Function3<e2, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5 f38355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c1 f38356c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2 f38357d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2 f38358e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f38359f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e5 e5Var, c1 c1Var, androidx.compose.ui.node.h2 h2Var, Function2 function2, int i10) {
            super(3);
            this.f38355b = e5Var;
            this.f38356c = c1Var;
            this.f38357d = h2Var;
            this.f38358e = function2;
            this.f38359f = i10;
        }

        @androidx.compose.runtime.q
        public final void d(e2 e2Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(284503157, i10, -1, "androidx.constraintlayout.compose.MotionLayout.<anonymous> (MotionLayout.kt:154)");
            }
            this.f38355b.setValue(Unit.f107790a);
            if (this.f38356c.d() == null && this.f38357d.a() == androidx.constraintlayout.compose.o.Unknown) {
                this.f38357d.b(androidx.constraintlayout.compose.o.Content);
            }
            h0Var.N(-2075780874);
            this.f38358e.invoke(h0Var, Integer.valueOf((this.f38359f >> 15) & 14));
            h0Var.J();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(e2 e2Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(e2Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/k0;", "", "d", "(Landroidx/compose/ui/semantics/k0;)V"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<androidx.compose.ui.semantics.k0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f38360b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(s1 s1Var) {
            super(1);
            this.f38360b = s1Var;
        }

        public final void d(androidx.compose.ui.semantics.k0 k0Var) {
            c3.m(k0Var, this.f38360b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.semantics.k0 k0Var) {
            d(k0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    public static final class c extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f38361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ w f38362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function3<w, androidx.compose.runtime.h0, Integer, Unit> f38363d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f38364e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(e5<Unit> e5Var, w wVar, Function3<? super w, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function0<Unit> function0) {
            super(2);
            this.f38361b = e5Var;
            this.f38362c = wVar;
            this.f38363d = function3;
            this.f38364e = function0;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 3) == 2 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1200550679, i10, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:459)");
            }
            this.f38361b.setValue(Unit.f107790a);
            int iX = this.f38362c.X();
            this.f38362c.b0();
            this.f38363d.r(this.f38362c, h0Var, 0);
            if (this.f38362c.X() != iX) {
                androidx.compose.runtime.y1.m(this.f38364e, h0Var, 6);
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<a0> f38365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a0 f38366c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(kotlinx.coroutines.channels.p<a0> pVar, a0 a0Var) {
            super(0);
            this.f38365b = pVar;
            this.f38366c = a0Var;
        }

        public final void d() {
            this.f38365b.n(this.f38366c);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.constraintlayout.compose.ConstraintLayoutKt$ConstraintLayout$4$1", f = "ConstraintLayout.kt", i = {}, l = {779, 789}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f38367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f38368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<a0> f38369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c5 f38370d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f38371e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f38372f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f38373g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e5<a0> f38374h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ e5<a0> f38375i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(kotlinx.coroutines.channels.p<a0> pVar, c5 c5Var, androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, androidx.compose.animation.core.n<Float> nVar, Function0<Unit> function0, e5<a0> e5Var, e5<a0> e5Var2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f38369c = pVar;
            this.f38370d = c5Var;
            this.f38371e = cVar;
            this.f38372f = nVar;
            this.f38373g = function0;
            this.f38374h = e5Var;
            this.f38375i = e5Var2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f38369c, this.f38370d, this.f38371e, this.f38372f, this.f38373g, this.f38374h, this.f38375i, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x00ae, code lost:
        
            if (androidx.compose.animation.core.c.i(r5, r6, r7, null, null, r10, 12, null) == r0) goto L34;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00ae -> B:7:0x0014). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c8 -> B:12:0x0030). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.channels.r<a0> it;
            kotlinx.coroutines.channels.r<a0> rVar;
            Object objC;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f38368b;
            if (i10 == 0) {
                ResultKt.n(obj);
                it = this.f38369c.iterator();
                this.f38367a = it;
                this.f38368b = 1;
                objC = it.c(this);
                if (objC == coroutineSingletons) {
                }
            } else if (i10 == 1) {
                rVar = (kotlinx.coroutines.channels.r) this.f38367a;
                ResultKt.n(obj);
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rVar = (kotlinx.coroutines.channels.r) this.f38367a;
                ResultKt.n(obj);
                e eVar = this;
                it = rVar;
                c5 c5Var = eVar.f38370d;
                c5Var.o(c5Var.h() == 1 ? 0 : 1);
                Function0<Unit> function0 = eVar.f38373g;
                if (function0 != null) {
                    function0.invoke();
                }
                this.f38367a = it;
                this.f38368b = 1;
                objC = it.c(this);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                rVar = it;
                obj = objC;
                if (((Boolean) obj).booleanValue()) {
                    return Unit.f107790a;
                }
                a0 next = rVar.next();
                a0 a0Var = (a0) kotlinx.coroutines.channels.t.h(this.f38369c.B());
                if (a0Var != null) {
                    next = a0Var;
                }
                if (Intrinsics.g(next, this.f38370d.h() == 1 ? (a0) this.f38374h.getValue() : (a0) this.f38375i.getValue())) {
                    it = rVar;
                    this.f38367a = it;
                    this.f38368b = 1;
                    objC = it.c(this);
                    if (objC == coroutineSingletons) {
                    }
                } else {
                    if (this.f38370d.h() == 1) {
                        this.f38375i.setValue(next);
                    } else {
                        this.f38374h.setValue(next);
                    }
                    androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f38371e;
                    Float f10 = new Float(this.f38370d.h());
                    androidx.compose.animation.core.n<Float> nVar = this.f38372f;
                    this.f38367a = rVar;
                    this.f38368b = 2;
                    eVar = this;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/k0;", "", "d", "(Landroidx/compose/ui/semantics/k0;)V"}, k = 3, mv = {1, 8, 0})
    static final class f extends Lambda implements Function1<androidx.compose.ui.semantics.k0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f38376b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(s1 s1Var) {
            super(1);
            this.f38376b = s1Var;
        }

        public final void d(androidx.compose.ui.semantics.k0 k0Var) {
            c3.m(k0Var, this.f38376b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.semantics.k0 k0Var) {
            d(k0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    static final class g extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f38377b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            super(2);
            this.f38377b = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        @SuppressLint({"UnnecessaryLambdaCreation"})
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 3) == 2 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1131308473, i10, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous>.<anonymous> (ConstraintLayout.kt:841)");
            }
            if (androidx.compose.foundation.s0.a(0, this.f38377b, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/k0;", "", "d", "(Landroidx/compose/ui/semantics/k0;)V"}, k = 3, mv = {1, 8, 0})
    static final class h extends Lambda implements Function1<androidx.compose.ui.semantics.k0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f38378b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(s1 s1Var) {
            super(1);
            this.f38378b = s1Var;
        }

        public final void d(androidx.compose.ui.semantics.k0 k0Var) {
            c3.m(k0Var, this.f38378b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.semantics.k0 k0Var) {
            d(k0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    public static final class i extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f38379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f38380c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(e5<Unit> e5Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            super(2);
            this.f38379b = e5Var;
            this.f38380c = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 3) == 2 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-207512644, i10, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:853)");
            }
            this.f38379b.setValue(Unit.f107790a);
            if (androidx.compose.foundation.s0.a(0, this.f38380c, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {1, 8, 0})
    @SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$contentDelegate$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2303:1\n1225#2,6:2304\n*S KotlinDebug\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$contentDelegate$1\n*L\n384#1:2304,6\n*E\n"})
    public static final class j extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f38381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> f38382c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ w f38383d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<w, androidx.compose.runtime.h0, Integer, Unit> f38384e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.channels.p<a0> f38385f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ e5<a0> f38386g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ e5<a0> f38387h;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
        public static final class a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ w f38388b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ e5<a0> f38389c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e5<a0> f38390d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.channels.p<a0> f38391e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(w wVar, e5<a0> e5Var, e5<a0> e5Var2, kotlinx.coroutines.channels.p<a0> pVar) {
                super(0);
                this.f38388b = wVar;
                this.f38389c = e5Var;
                this.f38390d = e5Var2;
                this.f38391e = pVar;
            }

            public final void d() {
                q2 q2Var = new q2(this.f38388b.V().T());
                if (this.f38389c.getValue() != null && this.f38390d.getValue() != null) {
                    this.f38391e.n(q2Var);
                } else {
                    this.f38389c.setValue(q2Var);
                    this.f38390d.setValue(this.f38389c.getValue());
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(e5<Unit> e5Var, androidx.compose.ui.node.h2<androidx.constraintlayout.compose.o> h2Var, w wVar, Function3<? super w, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, kotlinx.coroutines.channels.p<a0> pVar, e5<a0> e5Var2, e5<a0> e5Var3) {
            super(2);
            this.f38381b = e5Var;
            this.f38382c = h2Var;
            this.f38383d = wVar;
            this.f38384e = function3;
            this.f38385f = pVar;
            this.f38386g = e5Var2;
            this.f38387h = e5Var3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 3) == 2 && h0Var.n()) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-74958949, i10, -1, "androidx.constraintlayout.compose.ConstraintLayout.<anonymous> (ConstraintLayout.kt:371)");
            }
            this.f38381b.setValue(Unit.f107790a);
            if (this.f38382c.a() == androidx.constraintlayout.compose.o.Unknown) {
                this.f38382c.b(androidx.constraintlayout.compose.o.Content);
            }
            this.f38383d.b0();
            this.f38384e.r(this.f38383d, h0Var, 0);
            boolean zT0 = h0Var.t0(this.f38383d) | h0Var.t0(this.f38385f);
            w wVar = this.f38383d;
            e5<a0> e5Var = this.f38386g;
            e5<a0> e5Var2 = this.f38387h;
            kotlinx.coroutines.channels.p<a0> pVar = this.f38385f;
            Object objR0 = h0Var.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new a(wVar, e5Var, e5Var2, pVar);
                h0Var.h0(objR0);
            }
            androidx.compose.runtime.y1.m((Function0) objR0, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {1, 8, 0})
    public static final class k implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f38392a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f38393b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b0 f38394c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f38395d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e5<Boolean> f38396e;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {1, 8, 0})
        @SourceDebugExtension({"SMAP\nConstraintLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintLayout.kt\nandroidx/constraintlayout/compose/ConstraintLayoutKt$ConstraintLayout$measurePolicy$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2303:1\n1#2:2304\n*E\n"})
        static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s1 f38397b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List<androidx.compose.ui.layout.e1> f38398c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> f38399d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(s1 s1Var, List<? extends androidx.compose.ui.layout.e1> list, Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> map) {
                super(1);
                this.f38397b = s1Var;
                this.f38398c = list;
                this.f38399d = map;
            }

            public final void d(t2.a aVar) {
                this.f38397b.r(aVar, this.f38398c, this.f38399d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        public k(e5<Unit> e5Var, s1 s1Var, b0 b0Var, int i10, e5<Boolean> e5Var2) {
            this.f38392a = e5Var;
            this.f38393b = s1Var;
            this.f38394c = b0Var;
            this.f38395d = i10;
            this.f38396e = e5Var2;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f38392a.getValue();
            long jS = this.f38393b.s(j10, h1Var.getLayoutDirection(), this.f38394c, list, linkedHashMap, this.f38395d);
            this.f38396e.getValue();
            return androidx.compose.ui.layout.h1.h8(h1Var, (int) (jS >> 32), (int) (jS & 4294967295L), null, new a(this.f38393b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;"}, k = 3, mv = {1, 8, 0})
    public static final class l implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e5<Unit> f38400a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f38401b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ a0 f38402c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f38403d;

        /* JADX INFO: compiled from: ConstraintLayout.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {1, 8, 0})
        static final class a extends Lambda implements Function1<t2.a, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s1 f38404b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ List<androidx.compose.ui.layout.e1> f38405c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> f38406d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(s1 s1Var, List<? extends androidx.compose.ui.layout.e1> list, Map<androidx.compose.ui.layout.e1, androidx.compose.ui.layout.t2> map) {
                super(1);
                this.f38404b = s1Var;
                this.f38405c = list;
                this.f38406d = map;
            }

            public final void d(t2.a aVar) {
                this.f38404b.r(aVar, this.f38405c, this.f38406d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
                d(aVar);
                return Unit.f107790a;
            }
        }

        public l(e5<Unit> e5Var, s1 s1Var, a0 a0Var, int i10) {
            this.f38400a = e5Var;
            this.f38401b = s1Var;
            this.f38402c = a0Var;
            this.f38403d = i10;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.f38400a.getValue();
            long jS = this.f38401b.s(j10, h1Var.getLayoutDirection(), this.f38402c, list, linkedHashMap, this.f38403d);
            return androidx.compose.ui.layout.h1.h8(h1Var, (int) (jS >> 32), (int) (jS & 4294967295L), null, new a(this.f38401b, list, linkedHashMap), 4, null);
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
    static final class m extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e5<Boolean> f38407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b0 f38408c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(e5<Boolean> e5Var, b0 b0Var) {
            super(0);
            this.f38407b = e5Var;
            this.f38408c = b0Var;
        }

        public final void d() {
            this.f38407b.setValue(Boolean.valueOf(!((Boolean) r0.getValue()).booleanValue()));
            this.f38408c.i(true);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/constraintlayout/compose/u$n", "", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class n {
        n() {
        }
    }

    /* JADX INFO: compiled from: ConstraintLayout.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/j3;", "", "d", "(Landroidx/compose/ui/graphics/j3;)V"}, k = 3, mv = {1, 8, 0})
    static final class o extends Lambda implements Function1<androidx.compose.ui.graphics.j3, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.constraintlayout.core.state.v f38409b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(androidx.constraintlayout.core.state.v vVar) {
            super(1);
            this.f38409b = vVar;
        }

        public final void d(androidx.compose.ui.graphics.j3 j3Var) {
            if (!Float.isNaN(this.f38409b.f39781f) || !Float.isNaN(this.f38409b.f39782g)) {
                j3Var.D2(t5.a(Float.isNaN(this.f38409b.f39781f) ? 0.5f : this.f38409b.f39781f, Float.isNaN(this.f38409b.f39782g) ? 0.5f : this.f38409b.f39782g));
            }
            if (!Float.isNaN(this.f38409b.f39783h)) {
                j3Var.r(this.f38409b.f39783h);
            }
            if (!Float.isNaN(this.f38409b.f39784i)) {
                j3Var.s(this.f38409b.f39784i);
            }
            if (!Float.isNaN(this.f38409b.f39785j)) {
                j3Var.t(this.f38409b.f39785j);
            }
            if (!Float.isNaN(this.f38409b.f39786k)) {
                j3Var.F(this.f38409b.f39786k);
            }
            if (!Float.isNaN(this.f38409b.f39787l)) {
                j3Var.n(this.f38409b.f39787l);
            }
            if (!Float.isNaN(this.f38409b.f39788m)) {
                j3Var.U(this.f38409b.f39788m);
            }
            if (!Float.isNaN(this.f38409b.f39789n) || !Float.isNaN(this.f38409b.f39790o)) {
                j3Var.A(Float.isNaN(this.f38409b.f39789n) ? 1.0f : this.f38409b.f39789n);
                j3Var.D(Float.isNaN(this.f38409b.f39790o) ? 1.0f : this.f38409b.f39790o);
            }
            if (Float.isNaN(this.f38409b.f39791p)) {
                return;
            }
            j3Var.setAlpha(this.f38409b.f39791p);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.j3 j3Var) {
            d(j3Var);
            return Unit.f107790a;
        }
    }

    @qd.l
    public static final m0.d A(@qd.l m0.a aVar) {
        Intrinsics.n(aVar, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
        n0 n0Var = (n0) aVar;
        n0Var.b().c("wrap");
        return n0Var;
    }

    @qd.l
    public static final m0 B(@qd.l m0.c cVar) {
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
        n0 n0Var = (n0) cVar;
        n0Var.b().c("wrap");
        return n0Var;
    }

    public static final void C(@qd.l t2.a aVar, @qd.l androidx.compose.ui.layout.t2 t2Var, @qd.l androidx.constraintlayout.core.state.v vVar, long j10) {
        if (vVar.f39793r == 8) {
            return;
        }
        if (vVar.q()) {
            t2.a.T(aVar, t2Var, androidx.compose.ui.unit.s.a(vVar.f39777b - ((int) (j10 >> 32)), vVar.f39778c - ((int) (j10 & 4294967295L))), 0.0f, 2, null);
        } else {
            aVar.C0(t2Var, vVar.f39777b - ((int) (j10 >> 32)), vVar.f39778c - ((int) (j10 & 4294967295L)), Float.isNaN(vVar.f39788m) ? 0.0f : vVar.f39788m, new o(vVar));
        }
    }

    public static void D(t2.a aVar, androidx.compose.ui.layout.t2 t2Var, androidx.constraintlayout.core.state.v vVar, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            j10 = androidx.compose.ui.unit.r.b();
        }
        C(aVar, t2Var, vVar, j10);
    }

    @qd.l
    public static final String E(@qd.l androidx.constraintlayout.core.widgets.e eVar) {
        return eVar.y() + " width " + eVar.m0() + " minWidth " + eVar.Q() + " maxWidth " + eVar.O() + " height " + eVar.D() + " minHeight " + eVar.P() + " maxHeight " + eVar.N() + " HDB " + eVar.H() + " VDB " + eVar.j0() + " MCW " + eVar.f40039w + " MCH " + eVar.f40041x + " percentW " + eVar.B + " percentH " + eVar.E;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void a(@qd.m androidx.compose.ui.g0 g0Var, int i10, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m Function0<Unit> function0, @qd.l Function3<? super w, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        h0Var.N(-1003410150);
        androidx.compose.ui.g0 g0Var2 = (i12 & 1) != 0 ? androidx.compose.ui.g0.O : g0Var;
        int i13 = (i12 & 2) != 0 ? 257 : i10;
        androidx.compose.animation.core.n<Float> nVar2 = (i12 & 4) != 0 ? null : nVar;
        Function0<Unit> function02 = (i12 & 8) != 0 ? null : function0;
        h0Var.N(212064437);
        if (nVar2 != null) {
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = t8.l(null, null, 2, null);
                h0Var.h0(objR0);
            }
            e5 e5Var = (e5) objR0;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = t8.l(null, null, 2, null);
                h0Var.h0(objR02);
            }
            e5 e5Var2 = (e5) objR02;
            Object objR03 = h0Var.r0();
            Object obj = objR03;
            if (objR03 == aVar.a()) {
                w wVar = new w();
                wVar.p0(true);
                h0Var.h0(wVar);
                obj = wVar;
            }
            w wVar2 = (w) obj;
            Object objR04 = h0Var.r0();
            if (objR04 == aVar.a()) {
                objR04 = t8.k(Unit.f107790a, t8.o());
                h0Var.h0(objR04);
            }
            e5 e5Var3 = (e5) objR04;
            Object objR05 = h0Var.r0();
            Object obj2 = objR05;
            if (objR05 == aVar.a()) {
                androidx.compose.ui.node.h2 h2Var = new androidx.compose.ui.node.h2();
                h2Var.b(androidx.constraintlayout.compose.o.Unknown);
                h0Var.h0(h2Var);
                obj2 = h2Var;
            }
            androidx.compose.ui.node.h2 h2Var2 = (androidx.compose.ui.node.h2) obj2;
            Object objR06 = h0Var.r0();
            if (objR06 == aVar.a()) {
                objR06 = kotlinx.coroutines.channels.s.d(-1, null, null, 6, null);
                h0Var.h0(objR06);
            }
            kotlinx.coroutines.channels.p pVar = (kotlinx.coroutines.channels.p) objR06;
            m1.a(e5Var, e5Var2, nVar2, pVar, e5Var3, h2Var2, i13, function02, g0Var2, androidx.compose.runtime.internal.a0.e(-74958949, true, new j(e5Var3, h2Var2, wVar2, function3, pVar, e5Var, e5Var2), h0Var, 54), h0Var, (i11 & 896) | 805330998 | (androidx.compose.ui.node.h2.f34609b << 15) | ((i11 << 15) & 3670016) | ((i11 << 12) & 29360128) | ((i11 << 24) & 234881024));
            h0Var.J();
            h0Var.J();
            return;
        }
        h0Var.J();
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        Object objR07 = h0Var.r0();
        h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
        if (objR07 == aVar2.a()) {
            objR07 = new s1(eVar);
            h0Var.h0(objR07);
        }
        s1 s1Var = (s1) objR07;
        Object objR08 = h0Var.r0();
        if (objR08 == aVar2.a()) {
            objR08 = new w();
            h0Var.h0(objR08);
        }
        w wVar3 = (w) objR08;
        Object objR09 = h0Var.r0();
        if (objR09 == aVar2.a()) {
            objR09 = t8.l(Boolean.FALSE, null, 2, null);
            h0Var.h0(objR09);
        }
        e5 e5Var4 = (e5) objR09;
        Object objR010 = h0Var.r0();
        if (objR010 == aVar2.a()) {
            objR010 = new b0(wVar3);
            h0Var.h0(objR010);
        }
        b0 b0Var = (b0) objR010;
        Object objR011 = h0Var.r0();
        if (objR011 == aVar2.a()) {
            objR011 = t8.k(Unit.f107790a, t8.o());
            h0Var.h0(objR011);
        }
        e5 e5Var5 = (e5) objR011;
        boolean zT0 = ((((i11 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.T(i13)) || (i11 & 48) == 32) | h0Var.t0(s1Var);
        Object objR012 = h0Var.r0();
        if (zT0 || objR012 == aVar2.a()) {
            Object kVar = new k(e5Var5, s1Var, b0Var, i13, e5Var4);
            h0Var.h0(kVar);
            objR012 = kVar;
        }
        androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR012;
        Object objR013 = h0Var.r0();
        if (objR013 == aVar2.a()) {
            objR013 = new m(e5Var4, b0Var);
            h0Var.h0(objR013);
        }
        Function0 function03 = (Function0) objR013;
        boolean zT02 = h0Var.t0(s1Var);
        Object objR014 = h0Var.r0();
        if (zT02 || objR014 == aVar2.a()) {
            objR014 = new b(s1Var);
            h0Var.h0(objR014);
        }
        androidx.compose.ui.layout.s0.d(androidx.compose.ui.semantics.y.f(g0Var2, false, (Function1) objR014, 1, null), androidx.compose.runtime.internal.a0.e(1200550679, true, new c(e5Var5, wVar3, function3, function03), h0Var, 54), f1Var, h0Var, 48, 0);
        h0Var.J();
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Prefer version that takes a nullable AnimationSpec to animate changes.", replaceWith = @ReplaceWith(expression = "ConstraintLayout(modifier = modifier, optimizationLevel = optimizationLevel, animateChangesSpec = animationSpec, finishedAnimationListener = finishedAnimationListener) { content() }", imports = {}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void b(@qd.m androidx.compose.ui.g0 g0Var, int i10, boolean z10, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m Function0<Unit> function0, @qd.l Function3<? super w, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        s1 s1Var;
        e5 e5Var;
        Object kVar;
        androidx.compose.ui.g0 g0Var2 = (i12 & 1) != 0 ? androidx.compose.ui.g0.O : g0Var;
        int i13 = (i12 & 2) != 0 ? 257 : i10;
        boolean z11 = (i12 & 4) != 0 ? false : z10;
        androidx.compose.animation.core.n<Float> nVarT = (i12 & 8) != 0 ? androidx.compose.animation.core.o.t(0, 0, null, 7, null) : nVar;
        Function0<Unit> function02 = (i12 & 16) != 0 ? null : function0;
        if (!z11) {
            nVarT = null;
        }
        int i14 = i11 >> 3;
        int i15 = (i11 & 126) | (i14 & 7168) | (i14 & 57344);
        h0Var.N(-1003410150);
        h0Var.N(212064437);
        if (nVarT != null) {
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = t8.l(null, null, 2, null);
                h0Var.h0(objR0);
            }
            e5 e5Var2 = (e5) objR0;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = t8.l(null, null, 2, null);
                h0Var.h0(objR02);
            }
            e5 e5Var3 = (e5) objR02;
            Object objR03 = h0Var.r0();
            Object obj = objR03;
            if (objR03 == aVar.a()) {
                w wVar = new w();
                wVar.p0(true);
                h0Var.h0(wVar);
                obj = wVar;
            }
            w wVar2 = (w) obj;
            Object objR04 = h0Var.r0();
            if (objR04 == aVar.a()) {
                objR04 = t8.k(Unit.f107790a, t8.o());
                h0Var.h0(objR04);
            }
            e5 e5Var4 = (e5) objR04;
            Object objR05 = h0Var.r0();
            Object obj2 = objR05;
            if (objR05 == aVar.a()) {
                androidx.compose.ui.node.h2 h2Var = new androidx.compose.ui.node.h2();
                h2Var.b(androidx.constraintlayout.compose.o.Unknown);
                h0Var.h0(h2Var);
                obj2 = h2Var;
            }
            androidx.compose.ui.node.h2 h2Var2 = (androidx.compose.ui.node.h2) obj2;
            Object objR06 = h0Var.r0();
            if (objR06 == aVar.a()) {
                objR06 = kotlinx.coroutines.channels.s.d(-1, null, null, 6, null);
                h0Var.h0(objR06);
            }
            kotlinx.coroutines.channels.p pVar = (kotlinx.coroutines.channels.p) objR06;
            m1.a(e5Var2, e5Var3, nVarT, pVar, e5Var4, h2Var2, i13, function02, g0Var2, androidx.compose.runtime.internal.a0.e(-74958949, true, new j(e5Var4, h2Var2, wVar2, function3, pVar, e5Var2, e5Var3), h0Var, 54), h0Var, (androidx.compose.ui.node.h2.f34609b << 15) | 805330998 | ((i15 << 15) & 3670016) | ((i15 << 12) & 29360128) | ((i15 << 24) & 234881024));
            h0Var.J();
            h0Var.J();
            return;
        }
        h0Var.J();
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        Object objR07 = h0Var.r0();
        h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
        if (objR07 == aVar2.a()) {
            objR07 = new s1(eVar);
            h0Var.h0(objR07);
        }
        s1 s1Var2 = (s1) objR07;
        Object objR08 = h0Var.r0();
        if (objR08 == aVar2.a()) {
            objR08 = new w();
            h0Var.h0(objR08);
        }
        w wVar3 = (w) objR08;
        Object objR09 = h0Var.r0();
        if (objR09 == aVar2.a()) {
            objR09 = t8.l(Boolean.FALSE, null, 2, null);
            h0Var.h0(objR09);
        }
        e5 e5Var5 = (e5) objR09;
        Object objR010 = h0Var.r0();
        if (objR010 == aVar2.a()) {
            objR010 = new b0(wVar3);
            h0Var.h0(objR010);
        }
        b0 b0Var = (b0) objR010;
        Object objR011 = h0Var.r0();
        if (objR011 == aVar2.a()) {
            objR011 = t8.k(Unit.f107790a, t8.o());
            h0Var.h0(objR011);
        }
        e5 e5Var6 = (e5) objR011;
        boolean zT0 = ((((i15 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.T(i13)) || (i15 & 48) == 32) | h0Var.t0(s1Var2);
        Object objR012 = h0Var.r0();
        if (zT0 || objR012 == aVar2.a()) {
            s1Var = s1Var2;
            e5Var = e5Var6;
            kVar = new k(e5Var, s1Var, b0Var, i13, e5Var5);
            h0Var.h0(kVar);
        } else {
            e5Var = e5Var6;
            kVar = objR012;
            s1Var = s1Var2;
        }
        androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) kVar;
        Object objR013 = h0Var.r0();
        if (objR013 == aVar2.a()) {
            objR013 = new m(e5Var5, b0Var);
            h0Var.h0(objR013);
        }
        Function0 function03 = (Function0) objR013;
        boolean zT02 = h0Var.t0(s1Var);
        Object objR014 = h0Var.r0();
        if (zT02 || objR014 == aVar2.a()) {
            objR014 = new b(s1Var);
            h0Var.h0(objR014);
        }
        androidx.compose.ui.layout.s0.d(androidx.compose.ui.semantics.y.f(g0Var2, false, (Function1) objR014, 1, null), androidx.compose.runtime.internal.a0.e(1200550679, true, new c(e5Var, wVar3, function3, function03), h0Var, 54), f1Var, h0Var, 48, 0);
        h0Var.J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void c(@qd.l a0 a0Var, @qd.m androidx.compose.ui.g0 g0Var, int i10, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m Function0<Unit> function0, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        androidx.compose.animation.core.c cVar;
        androidx.compose.ui.g0 g0Var2 = (i12 & 2) != 0 ? androidx.compose.ui.g0.O : g0Var;
        int i13 = (i12 & 4) != 0 ? 257 : i10;
        androidx.compose.animation.core.n<Float> nVar2 = (i12 & 8) != 0 ? null : nVar;
        Function0<Unit> function02 = (i12 & 16) != 0 ? null : function0;
        if (nVar2 != null) {
            h0Var.N(-2000135165);
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = t8.l(a0Var, null, 2, null);
                h0Var.h0(objR0);
            }
            e5 e5Var = (e5) objR0;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = t8.l(a0Var, null, 2, null);
                h0Var.h0(objR02);
            }
            e5 e5Var2 = (e5) objR02;
            Object objR03 = h0Var.r0();
            if (objR03 == aVar.a()) {
                objR03 = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);
                h0Var.h0(objR03);
            }
            androidx.compose.animation.core.c cVar2 = (androidx.compose.animation.core.c) objR03;
            Object objR04 = h0Var.r0();
            if (objR04 == aVar.a()) {
                objR04 = kotlinx.coroutines.channels.s.d(-1, null, null, 6, null);
                h0Var.h0(objR04);
            }
            kotlinx.coroutines.channels.p pVar = (kotlinx.coroutines.channels.p) objR04;
            Object objR05 = h0Var.r0();
            if (objR05 == aVar.a()) {
                objR05 = b8.b(1);
                h0Var.h0(objR05);
            }
            c5 c5Var = (c5) objR05;
            boolean zT0 = h0Var.t0(pVar) | (((6 ^ (i11 & 14)) > 4 && h0Var.M(a0Var)) || (i11 & 6) == 4);
            Object objR06 = h0Var.r0();
            if (zT0 || objR06 == aVar.a()) {
                objR06 = new d(pVar, a0Var);
                h0Var.h0(objR06);
            }
            androidx.compose.runtime.y1.m((Function0) objR06, h0Var, 0);
            boolean zT02 = h0Var.t0(pVar) | h0Var.t0(cVar2) | h0Var.t0(nVar2) | ((((57344 & i11) ^ 24576) > 16384 && h0Var.M(function02)) || (i11 & 24576) == 16384);
            Object objR07 = h0Var.r0();
            if (zT02 || objR07 == aVar.a()) {
                cVar = cVar2;
                Object eVar = new e(pVar, c5Var, cVar, nVar2, function02, e5Var, e5Var2, null);
                h0Var.h0(eVar);
                objR07 = eVar;
            } else {
                cVar = cVar2;
            }
            androidx.compose.runtime.y1.i(pVar, (Function2) objR07, h0Var, 0);
            a0 a0Var2 = (a0) e5Var.getValue();
            a0 a0Var3 = (a0) e5Var2.getValue();
            float fFloatValue = ((Number) cVar.v()).floatValue();
            int i14 = (i11 << 6) & 7168;
            h0.f38025b.getClass();
            int i15 = h0.f38029f;
            c1.f37661e.getClass();
            c1 c1VarA = c1.a();
            Object objR08 = h0Var.r0();
            if (objR08 == aVar.a()) {
                objR08 = t8.k(Unit.f107790a, t8.o());
                h0Var.h0(objR08);
            }
            e5 e5Var3 = (e5) objR08;
            Object objR09 = h0Var.r0();
            Object obj = objR09;
            if (objR09 == aVar.a()) {
                androidx.compose.ui.node.h2 h2Var = new androidx.compose.ui.node.h2();
                h2Var.b(androidx.constraintlayout.compose.o.Unknown);
                h0Var.h0(h2Var);
                obj = h2Var;
            }
            androidx.compose.ui.node.h2 h2Var2 = (androidx.compose.ui.node.h2) obj;
            d2.d(a0Var2, a0Var3, null, fFloatValue, null, 257, h0.i(i15), h0.k(i15), h0.j(i15), g0Var2, e5Var3, h2Var2, c1VarA, androidx.compose.runtime.internal.a0.e(284503157, true, new a(e5Var3, c1VarA, h2Var2, function2, i11), h0Var, 54), h0Var, 24576 | ((i14 << 18) & androidx.media3.common.z.J), (androidx.compose.ui.node.h2.f34609b << 3) | 3078);
            h0Var.J();
            return;
        }
        h0Var.N(-1998673515);
        Object objR010 = h0Var.r0();
        h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
        if (objR010 == aVar2.a()) {
            objR010 = e8.b(0L);
            h0Var.h0(objR010);
        }
        d5 d5Var = (d5) objR010;
        Object objR011 = h0Var.r0();
        if (objR011 == aVar2.a()) {
            objR011 = t8.k(Unit.f107790a, t8.o());
            h0Var.h0(objR011);
        }
        e5 e5Var4 = (e5) objR011;
        androidx.compose.ui.unit.e eVar2 = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        Object objR012 = h0Var.r0();
        if (objR012 == aVar2.a()) {
            objR012 = new s1(eVar2);
            h0Var.h0(objR012);
        }
        s1 s1Var = (s1) objR012;
        boolean zT03 = ((((i11 & 896) ^ i5.R0) > 256 && h0Var.T(i13)) || (i11 & i5.R0) == 256) | ((((i11 & 14) ^ 6) > 4 && h0Var.M(a0Var)) || (i11 & 6) == 4) | h0Var.t0(s1Var);
        Object objR013 = h0Var.r0();
        if (zT03 || objR013 == aVar2.a()) {
            objR013 = new l(e5Var4, s1Var, a0Var, i13);
            h0Var.h0(objR013);
        }
        androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR013;
        if (a0Var instanceof r0) {
            ((r0) a0Var).D(d5Var);
        }
        s1Var.d(a0Var instanceof o1 ? (o1) a0Var : null);
        if (Float.isNaN(s1Var.h())) {
            h0Var.N(-1996827620);
            boolean zT04 = h0Var.t0(s1Var);
            Object objR014 = h0Var.r0();
            if (zT04 || objR014 == aVar2.a()) {
                objR014 = new h(s1Var);
                h0Var.h0(objR014);
            }
            androidx.compose.ui.layout.s0.d(androidx.compose.ui.semantics.y.f(g0Var2, false, (Function1) objR014, 1, null), androidx.compose.runtime.internal.a0.e(-207512644, true, new i(e5Var4, function2), h0Var, 54), f1Var, h0Var, 48, 0);
            h0Var.J();
        } else {
            h0Var.N(-1997256040);
            float fH = s1Var.h();
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.draw.c0.b(g0Var2, fH, fH);
            g0.a aVar3 = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar3);
            g.a aVar4 = androidx.compose.ui.node.g.S;
            Function0 function0B = aVar4.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar4, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            q9.o(h0Var, g0VarN, aVar4.g());
            boolean zT05 = h0Var.t0(s1Var);
            Object objR015 = h0Var.r0();
            if (zT05 || objR015 == aVar2.a()) {
                objR015 = new f(s1Var);
                h0Var.h0(objR015);
            }
            androidx.compose.ui.layout.s0.d(androidx.compose.ui.semantics.y.f(g0VarB, false, (Function1) objR015, 1, null), androidx.compose.runtime.internal.a0.e(1131308473, true, new g(function2), h0Var, 54), f1Var, h0Var, 48, 0);
            h0Var.y();
            h0Var.J();
        }
        h0Var.J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Prefer version that takes a nullable AnimationSpec to animate changes.", replaceWith = @ReplaceWith(expression = "ConstraintLayout(constraintSet = constraintSet, modifier = modifier, optimizationLevel = optimizationLevel, animateChangesSpec = animationSpec, finishedAnimationListener = finishedAnimationListener) { content() }", imports = {}))
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void d(@qd.l a0 a0Var, @qd.m androidx.compose.ui.g0 g0Var, int i10, boolean z10, @qd.m androidx.compose.animation.core.n<Float> nVar, @qd.m Function0<Unit> function0, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        androidx.compose.animation.core.c cVar;
        androidx.compose.ui.g0 g0Var2 = (i12 & 2) != 0 ? androidx.compose.ui.g0.O : g0Var;
        int i13 = (i12 & 4) != 0 ? 257 : i10;
        boolean z11 = (i12 & 8) != 0 ? false : z10;
        androidx.compose.animation.core.n<Float> nVarT = (i12 & 16) != 0 ? androidx.compose.animation.core.o.t(0, 0, null, 7, null) : nVar;
        Function0<Unit> function02 = (i12 & 32) != 0 ? null : function0;
        if (!z11) {
            nVarT = null;
        }
        int i14 = i11 >> 3;
        int i15 = (i14 & org.objectweb.asm.w.f117652d) | (i11 & androidx.media3.exoplayer.analytics.b.f50371b0) | (i14 & 57344);
        if (nVarT != null) {
            h0Var.N(-2000135165);
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = t8.l(a0Var, null, 2, null);
                h0Var.h0(objR0);
            }
            e5 e5Var = (e5) objR0;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = t8.l(a0Var, null, 2, null);
                h0Var.h0(objR02);
            }
            e5 e5Var2 = (e5) objR02;
            Object objR03 = h0Var.r0();
            if (objR03 == aVar.a()) {
                objR03 = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);
                h0Var.h0(objR03);
            }
            androidx.compose.animation.core.c cVar2 = (androidx.compose.animation.core.c) objR03;
            Object objR04 = h0Var.r0();
            if (objR04 == aVar.a()) {
                objR04 = kotlinx.coroutines.channels.s.d(-1, null, null, 6, null);
                h0Var.h0(objR04);
            }
            kotlinx.coroutines.channels.p pVar = (kotlinx.coroutines.channels.p) objR04;
            Object objR05 = h0Var.r0();
            if (objR05 == aVar.a()) {
                objR05 = b8.b(1);
                h0Var.h0(objR05);
            }
            c5 c5Var = (c5) objR05;
            boolean zT0 = (((6 ^ (i15 & 14)) > 4 && h0Var.M(a0Var)) || (i15 & 6) == 4) | h0Var.t0(pVar);
            Object objR06 = h0Var.r0();
            if (zT0 || objR06 == aVar.a()) {
                objR06 = new d(pVar, a0Var);
                h0Var.h0(objR06);
            }
            androidx.compose.runtime.y1.m((Function0) objR06, h0Var, 0);
            boolean zT02 = h0Var.t0(pVar) | h0Var.t0(cVar2) | h0Var.t0(nVarT) | ((((i15 & 57344) ^ 24576) > 16384 && h0Var.M(function02)) || (i15 & 24576) == 16384);
            Object objR07 = h0Var.r0();
            if (zT02 || objR07 == aVar.a()) {
                cVar = cVar2;
                Object eVar = new e(pVar, c5Var, cVar, nVarT, function02, e5Var, e5Var2, null);
                h0Var.h0(eVar);
                objR07 = eVar;
            } else {
                cVar = cVar2;
            }
            androidx.compose.runtime.y1.i(pVar, (Function2) objR07, h0Var, 0);
            a0 a0Var2 = (a0) e5Var.getValue();
            a0 a0Var3 = (a0) e5Var2.getValue();
            float fFloatValue = ((Number) cVar.v()).floatValue();
            int i16 = (i15 << 6) & 7168;
            h0.f38025b.getClass();
            int i17 = h0.f38029f;
            c1.f37661e.getClass();
            c1 c1VarA = c1.a();
            Object objR08 = h0Var.r0();
            if (objR08 == aVar.a()) {
                objR08 = t8.k(Unit.f107790a, t8.o());
                h0Var.h0(objR08);
            }
            e5 e5Var3 = (e5) objR08;
            Object objR09 = h0Var.r0();
            Object obj = objR09;
            if (objR09 == aVar.a()) {
                androidx.compose.ui.node.h2 h2Var = new androidx.compose.ui.node.h2();
                h2Var.b(androidx.constraintlayout.compose.o.Unknown);
                h0Var.h0(h2Var);
                obj = h2Var;
            }
            androidx.compose.ui.node.h2 h2Var2 = (androidx.compose.ui.node.h2) obj;
            d2.d(a0Var2, a0Var3, null, fFloatValue, null, 257, h0.i(i17), h0.k(i17), h0.j(i17), g0Var2, e5Var3, h2Var2, c1VarA, androidx.compose.runtime.internal.a0.e(284503157, true, new a(e5Var3, c1VarA, h2Var2, function2, i15), h0Var, 54), h0Var, 24576 | ((i16 << 18) & androidx.media3.common.z.J), (androidx.compose.ui.node.h2.f34609b << 3) | 3078);
            h0Var.J();
            return;
        }
        h0Var.N(-1998673515);
        Object objR010 = h0Var.r0();
        h0.a aVar2 = androidx.compose.runtime.h0.f30440a;
        if (objR010 == aVar2.a()) {
            objR010 = e8.b(0L);
            h0Var.h0(objR010);
        }
        d5 d5Var = (d5) objR010;
        Object objR011 = h0Var.r0();
        if (objR011 == aVar2.a()) {
            objR011 = t8.k(Unit.f107790a, t8.o());
            h0Var.h0(objR011);
        }
        e5 e5Var4 = (e5) objR011;
        androidx.compose.ui.unit.e eVar2 = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        Object objR012 = h0Var.r0();
        if (objR012 == aVar2.a()) {
            objR012 = new s1(eVar2);
            h0Var.h0(objR012);
        }
        s1 s1Var = (s1) objR012;
        boolean zT03 = ((((i15 & 14) ^ 6) > 4 && h0Var.M(a0Var)) || (i15 & 6) == 4) | h0Var.t0(s1Var) | ((((i15 & 896) ^ i5.R0) > 256 && h0Var.T(i13)) || (i15 & i5.R0) == 256);
        Object objR013 = h0Var.r0();
        if (zT03 || objR013 == aVar2.a()) {
            objR013 = new l(e5Var4, s1Var, a0Var, i13);
            h0Var.h0(objR013);
        }
        androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR013;
        if (a0Var instanceof r0) {
            ((r0) a0Var).D(d5Var);
        }
        s1Var.d(a0Var instanceof o1 ? (o1) a0Var : null);
        if (Float.isNaN(s1Var.h())) {
            h0Var.N(-1996827620);
            boolean zT04 = h0Var.t0(s1Var);
            Object objR014 = h0Var.r0();
            if (zT04 || objR014 == aVar2.a()) {
                objR014 = new h(s1Var);
                h0Var.h0(objR014);
            }
            androidx.compose.ui.layout.s0.d(androidx.compose.ui.semantics.y.f(g0Var2, false, (Function1) objR014, 1, null), androidx.compose.runtime.internal.a0.e(-207512644, true, new i(e5Var4, function2), h0Var, 54), f1Var, h0Var, 48, 0);
            h0Var.J();
        } else {
            h0Var.N(-1997256040);
            float fH = s1Var.h();
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.draw.c0.b(g0Var2, fH, fH);
            g0.a aVar3 = androidx.compose.ui.g0.O;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, aVar3);
            g.a aVar4 = androidx.compose.ui.node.g.S;
            Function0 function0B = aVar4.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar4, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            q9.o(h0Var, g0VarN, aVar4.g());
            boolean zT05 = h0Var.t0(s1Var);
            Object objR015 = h0Var.r0();
            if (zT05 || objR015 == aVar2.a()) {
                objR015 = new f(s1Var);
                h0Var.h0(objR015);
            }
            androidx.compose.ui.layout.s0.d(androidx.compose.ui.semantics.y.f(g0VarB, false, (Function1) objR015, 1, null), androidx.compose.runtime.internal.a0.e(1131308473, true, new g(function2), h0Var, 54), f1Var, h0Var, 48, 0);
            h0Var.y();
            h0Var.J();
        }
        h0Var.J();
    }

    private static final a0 e(e5<a0> e5Var) {
        return (a0) e5Var.getValue();
    }

    private static final void f(e5<a0> e5Var, a0 a0Var) {
        e5Var.setValue(a0Var);
    }

    private static final a0 g(e5<a0> e5Var) {
        return (a0) e5Var.getValue();
    }

    private static final void h(e5<a0> e5Var, a0 a0Var) {
        e5Var.setValue(a0Var);
    }

    @qd.l
    public static final a0 i(@qd.l a0 a0Var, @qd.l @org.intellij.lang.annotations.d("json5") String str) {
        return new e1(str, null, a0Var, 2, null);
    }

    @qd.l
    public static final a0 j(@qd.l a0 a0Var, @qd.l Function1<? super e0, Unit> function1) {
        return new p0(function1, a0Var);
    }

    @qd.l
    public static final a0 k(@qd.l @org.intellij.lang.annotations.d("json5") String str) {
        return new e1(str, null, null, 6, null);
    }

    @qd.l
    @androidx.compose.runtime.q
    @SuppressLint({"ComposableNaming"})
    public static final a0 l(@qd.l @org.intellij.lang.annotations.d("json5") String str, @qd.m @org.intellij.lang.annotations.d("json5") String str2, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        String str3 = str2;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1420317079, i10, -1, "androidx.constraintlayout.compose.ConstraintSet (ConstraintLayout.kt:1347)");
        }
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(str)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(str3)) || (i10 & 48) == 32);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            e1 e1Var = new e1(str, str3, null, 4, null);
            h0Var.h0(e1Var);
            objR0 = e1Var;
        }
        e1 e1Var2 = (e1) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return e1Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final a0 m(@qd.l Function1<? super e0, Unit> function1) {
        return new p0(function1, null, 2, 0 == true ? 1 : 0);
    }

    public static final a0 n(e5 e5Var) {
        return (a0) e5Var.getValue();
    }

    public static final void o(e5 e5Var, a0 a0Var) {
        e5Var.setValue(a0Var);
    }

    public static final a0 p(e5 e5Var) {
        return (a0) e5Var.getValue();
    }

    public static final void q(e5 e5Var, a0 a0Var) {
        e5Var.setValue(a0Var);
    }

    @qd.l
    public static final m0.c r(@qd.l m0.a aVar, float f10) {
        Intrinsics.n(aVar, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
        n0 n0Var = (n0) aVar;
        n0Var.c().d(f10);
        return n0Var;
    }

    @qd.l
    public static final m0 s(@qd.l m0.d dVar, float f10) {
        Intrinsics.n(dVar, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
        n0 n0Var = (n0) dVar;
        n0Var.c().d(f10);
        return n0Var;
    }

    @Deprecated(message = "Unintended method name, use atLeast(dp) instead", replaceWith = @ReplaceWith(expression = "this.atLeast(dp)", imports = {"androidx.constraintlayout.compose.atLeast"}))
    @qd.l
    public static final m0 t(@qd.l m0.d dVar, float f10) {
        Intrinsics.n(dVar, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
        n0 n0Var = (n0) dVar;
        n0Var.c().d(f10);
        return n0Var;
    }

    @qd.l
    public static final m0.d u(@qd.l m0.a aVar, float f10) {
        Intrinsics.n(aVar, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
        n0 n0Var = (n0) aVar;
        n0Var.b().d(f10);
        return n0Var;
    }

    @qd.l
    public static final m0 v(@qd.l m0.c cVar, float f10) {
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
        n0 n0Var = (n0) cVar;
        n0Var.b().d(f10);
        return n0Var;
    }

    public static final void w(@qd.l x2 x2Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.layout.e1 e1Var = list.get(i10);
            Object objA = androidx.compose.ui.layout.n0.a(e1Var);
            if (objA == null && (objA = y.a(e1Var)) == null) {
                objA = new n();
            }
            x2Var.B(objA.toString(), e1Var);
            Object objB = y.b(e1Var);
            if (objB != null && (objA instanceof String)) {
                x2Var.K((String) objA, (String) objB);
            }
        }
    }

    @qd.l
    public static final Object x() {
        return new n();
    }

    @qd.l
    public static final m0.c y(@qd.l m0.a aVar) {
        Intrinsics.n(aVar, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
        n0 n0Var = (n0) aVar;
        n0Var.c().c("wrap");
        return n0Var;
    }

    @qd.l
    public static final m0 z(@qd.l m0.d dVar) {
        Intrinsics.n(dVar, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
        n0 n0Var = (n0) dVar;
        n0Var.c().c("wrap");
        return n0Var;
    }
}
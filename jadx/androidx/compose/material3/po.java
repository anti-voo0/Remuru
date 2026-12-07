package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.material3.po;
import androidx.compose.runtime.h0;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.i0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: NavigationDrawer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a-\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a]\u0010\u0013\u001a\u00020\t2\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aS\u0010\u0015\u001a\u00020\t2\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a?\u0010\u0017\u001a\u00020\t2\u0011\u0010\u000b\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001ai\u0010#\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0002\b\n¢\u0006\u0002\b\"H\u0007¢\u0006\u0004\b#\u0010$\u001aq\u0010%\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0002\b\n¢\u0006\u0002\b\"H\u0007¢\u0006\u0004\b%\u0010&\u001ai\u0010'\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0002\b\n¢\u0006\u0002\b\"H\u0007¢\u0006\u0004\b'\u0010$\u001aq\u0010(\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0002\b\n¢\u0006\u0002\b\"H\u0007¢\u0006\u0004\b(\u0010&\u001ai\u0010)\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0002\b\n¢\u0006\u0002\b\"H\u0007¢\u0006\u0004\b)\u0010$\u001a{\u0010.\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010-\u001a\u00020,2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0002\b\n¢\u0006\u0002\b\"H\u0001¢\u0006\u0004\b.\u0010/\u001a+\u00103\u001a\u00020\f*\u00020\f2\u0006\u0010-\u001a\u00020,2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u0003H\u0002¢\u0006\u0004\b3\u00104\u001a+\u00105\u001a\u00020\f*\u00020\f2\u0006\u0010-\u001a\u00020,2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u0003H\u0002¢\u0006\u0004\b5\u00104\u001a#\u00106\u001a\u00020\f*\u00020\f2\u0006\u0010+\u001a\u00020*2\u0006\u00102\u001a\u00020\u0003H\u0002¢\u0006\u0004\b6\u00107\u001a#\u00108\u001a\u00020\f*\u00020\f2\u0006\u0010+\u001a\u00020*2\u0006\u00102\u001a\u00020\u0003H\u0002¢\u0006\u0004\b8\u00107\u001a\u001b\u0010:\u001a\u000200*\u0002092\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b:\u0010;\u001a\u001b\u0010<\u001a\u000200*\u0002092\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b<\u0010;\u001a0\u0010=\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00052\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0002\b\nH\u0001¢\u0006\u0004\b=\u0010>\u001a\u0090\u0001\u0010I\u001a\u00020\t2\u0011\u0010?\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n2\u0006\u0010@\u001a\u00020\u00032\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\r\u001a\u00020\f2\u0015\b\u0002\u0010B\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0015\b\u0002\u0010C\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\b\b\u0002\u0010D\u001a\u00020\u00192\b\b\u0002\u0010F\u001a\u00020E2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010GH\u0007¢\u0006\u0004\bI\u0010J\u001a'\u0010N\u001a\u0002002\u0006\u0010K\u001a\u0002002\u0006\u0010L\u001a\u0002002\u0006\u0010M\u001a\u000200H\u0002¢\u0006\u0004\bN\u0010O\u001a;\u0010T\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u00032\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010R\u001a\b\u0012\u0004\u0012\u0002000\b2\u0006\u0010S\u001a\u00020\u0010H\u0003¢\u0006\u0004\bT\u0010U\"\u0014\u0010W\u001a\u0002008\u0002X\u0082D¢\u0006\u0006\n\u0004\bK\u0010V\"\u0014\u0010X\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010V\"\u0014\u0010Z\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010V\"\u001a\u0010^\u001a\u00020\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b[\u0010V\u001a\u0004\b\\\u0010]\"\u001a\u0010a\u001a\u00020\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b_\u0010V\u001a\u0004\b`\u0010]\"\u001a\u0010d\u001a\u00020\u001d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bb\u0010V\u001a\u0004\bc\u0010]\"\u001a\u0010h\u001a\b\u0012\u0004\u0012\u0002000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006k²\u0006\u000e\u0010i\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010j\u001a\u0002008\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010i\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/material3/je;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "Landroidx/compose/material3/he;", "a1", "(Landroidx/compose/material3/je;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/material3/he;", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "drawerContent", "Landroidx/compose/ui/g0;", "modifier", "drawerState", "gesturesEnabled", "Landroidx/compose/ui/graphics/h2;", "scrimColor", "content", "b0", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/material3/he;ZJLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "L", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/material3/he;ZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "t0", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/j5;", "drawerShape", "drawerContainerColor", "drawerContentColor", "Landroidx/compose/ui/unit/i;", "drawerTonalElevation", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/foundation/layout/s0;", "Lkotlin/ExtensionFunctionType;", "Y", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "X", "(Landroidx/compose/material3/he;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "I", "H", "q0", "Landroidx/compose/material3/be;", "drawerPredictiveBackState", "Landroidx/compose/material3/internal/o2;", "drawerOffset", "U", "(Landroidx/compose/material3/be;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJFLandroidx/compose/material3/internal/o2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "", "drawerWidth", "isRtl", "U0", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/internal/o2;FZ)Landroidx/compose/ui/g0;", "S0", "Y0", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/be;Z)Landroidx/compose/ui/g0;", "W0", "Landroidx/compose/ui/graphics/j3;", "N0", "(Landroidx/compose/ui/graphics/j3;Landroidx/compose/material3/be;)F", "O0", "S", "(Landroidx/compose/material3/he;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V", "label", "selected", "onClick", "icon", "badge", "shape", "Landroidx/compose/material3/en;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "n0", "(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/en;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "a", "b", "pos", "M0", "(FFF)F", "open", "onClose", "fraction", "color", "v0", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;JLandroidx/compose/runtime/h0;I)V", "F", "DrawerPositionalThreshold", "DrawerVelocityThreshold", "c", "MinimumDrawerWidth", "d", "P0", "()F", "PredictiveBackDrawerMaxScaleXDistanceGrow", "e", "Q0", "PredictiveBackDrawerMaxScaleXDistanceShrink", "f", "R0", "PredictiveBackDrawerMaxScaleYDistance", "Landroidx/compose/animation/core/a4;", "g", "Landroidx/compose/animation/core/a4;", "AnchoredDraggableDefaultAnimationSpec", "anchorsInitialized", "minValue", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 13 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 14 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 15 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 17 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 18 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 19 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1315:1\n1282#2,6:1316\n1282#2,6:1322\n1282#2,3:1335\n1285#2,3:1339\n1282#2,6:1344\n1282#2,6:1350\n1282#2,6:1356\n1282#2,6:1442\n1282#2,6:1448\n1282#2,6:1454\n1282#2,6:1460\n1282#2,6:1466\n1282#2,6:1506\n1282#2,6:1513\n1282#2,3:1526\n1285#2,3:1530\n1282#2,6:1572\n1282#2,6:1608\n1282#2,6:1788\n1282#2,6:1794\n1282#2,6:1809\n1282#2,3:1822\n1285#2,3:1826\n1282#2,6:1831\n1282#2,6:1837\n1282#2,6:1843\n1282#2,6:1850\n1282#2,6:1856\n1282#2,6:1862\n607#3:1328\n604#3,6:1329\n607#3:1519\n604#3,6:1520\n607#3:1815\n604#3,6:1816\n605#4:1338\n605#4:1529\n605#4:1825\n255#5:1342\n255#5:1533\n255#5:1787\n258#5:1849\n75#6:1343\n75#6:1362\n75#6:1512\n75#6:1534\n75#6:1800\n75#6:1802\n75#6:1829\n75#6:1830\n70#7:1363\n67#7,9:1364\n70#7:1400\n66#7,10:1401\n77#7:1441\n77#7:1505\n70#7:1535\n67#7,9:1536\n70#7:1614\n67#7,9:1615\n77#7:1654\n70#7:1655\n66#7,10:1656\n77#7:1696\n77#7:1703\n70#7:1741\n66#7,10:1742\n77#7:1782\n79#8,6:1373\n86#8,3:1388\n89#8,2:1397\n79#8,6:1411\n86#8,3:1426\n89#8,2:1435\n93#8:1440\n79#8,6:1472\n86#8,3:1487\n89#8,2:1496\n93#8:1501\n93#8:1504\n79#8,6:1545\n86#8,3:1560\n89#8,2:1569\n79#8:1578\n77#8,8:1579\n86#8,3:1596\n89#8,2:1605\n79#8,6:1624\n86#8,3:1639\n89#8,2:1648\n93#8:1653\n79#8,6:1666\n86#8,3:1681\n89#8,2:1690\n93#8:1695\n93#8:1699\n93#8:1702\n79#8,6:1714\n86#8,3:1729\n89#8,2:1738\n79#8,6:1752\n86#8,3:1767\n89#8,2:1776\n93#8:1781\n93#8:1785\n347#9,9:1379\n356#9:1399\n347#9,9:1417\n356#9,3:1437\n347#9,9:1478\n356#9,3:1498\n357#9,2:1502\n347#9,9:1551\n356#9:1571\n347#9,9:1587\n356#9:1607\n347#9,9:1630\n356#9,3:1650\n347#9,9:1672\n356#9,3:1692\n357#9,2:1697\n357#9,2:1700\n347#9,9:1720\n356#9:1740\n347#9,9:1758\n356#9,3:1778\n357#9,2:1783\n4206#10,6:1391\n4206#10,6:1429\n4206#10,6:1490\n4206#10,6:1563\n4206#10,6:1599\n4206#10,6:1642\n4206#10,6:1684\n4206#10,6:1732\n4206#10,6:1770\n99#11:1704\n96#11,9:1705\n106#11:1786\n1#12:1801\n57#13:1803\n61#13:1806\n60#14:1804\n70#14:1807\n80#14:1875\n22#15:1805\n22#15:1808\n85#16:1868\n117#16,2:1869\n85#16:1876\n117#16,2:1877\n81#17:1871\n114#17,2:1872\n32#18:1874\n113#19:1879\n113#19:1880\n113#19:1881\n113#19:1882\n113#19:1883\n*S KotlinDebug\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt\n*L\n305#1:1316,6\n307#1:1322,6\n340#1:1335,3\n340#1:1339,3\n343#1:1344,6\n344#1:1350,6\n353#1:1356,6\n374#1:1442,6\n379#1:1448,6\n385#1:1454,6\n397#1:1460,6\n408#1:1466,6\n465#1:1506,6\n472#1:1513,6\n478#1:1526,3\n478#1:1530,3\n509#1:1572,6\n493#1:1608,6\n777#1:1788,6\n795#1:1794,6\n943#1:1809,6\n944#1:1822,3\n944#1:1826,3\n955#1:1831,6\n987#1:1837,6\n1084#1:1843,6\n1289#1:1850,6\n1290#1:1856,6\n1301#1:1862,6\n340#1:1328\n340#1:1329,6\n478#1:1519\n478#1:1520,6\n944#1:1815\n944#1:1816,6\n340#1:1338\n478#1:1529\n944#1:1825\n341#1:1342\n479#1:1533\n773#1:1787\n1286#1:1849\n342#1:1343\n360#1:1362\n466#1:1512\n481#1:1534\n798#1:1800\n801#1:1802\n945#1:1829\n949#1:1830\n361#1:1363\n361#1:1364,9\n371#1:1400\n371#1:1401,10\n371#1:1441\n361#1:1505\n482#1:1535\n482#1:1536,9\n492#1:1614\n492#1:1615,9\n492#1:1654\n507#1:1655\n507#1:1656,10\n507#1:1696\n482#1:1703\n565#1:1741\n565#1:1742,10\n565#1:1782\n361#1:1373,6\n361#1:1388,3\n361#1:1397,2\n371#1:1411,6\n371#1:1426,3\n371#1:1435,2\n371#1:1440\n382#1:1472,6\n382#1:1487,3\n382#1:1496,2\n382#1:1501\n361#1:1504\n482#1:1545,6\n482#1:1560,3\n482#1:1569,2\n490#1:1578\n490#1:1579,8\n490#1:1596,3\n490#1:1605,2\n492#1:1624,6\n492#1:1639,3\n492#1:1648,2\n492#1:1653\n507#1:1666,6\n507#1:1681,3\n507#1:1690,2\n507#1:1695\n490#1:1699\n482#1:1702\n563#1:1714,6\n563#1:1729,3\n563#1:1738,2\n565#1:1752,6\n565#1:1767,3\n565#1:1776,2\n565#1:1781\n563#1:1785\n361#1:1379,9\n361#1:1399\n371#1:1417,9\n371#1:1437,3\n382#1:1478,9\n382#1:1498,3\n361#1:1502,2\n482#1:1551,9\n482#1:1571\n490#1:1587,9\n490#1:1607\n492#1:1630,9\n492#1:1650,3\n507#1:1672,9\n507#1:1692,3\n490#1:1697,2\n482#1:1700,2\n563#1:1720,9\n563#1:1740\n565#1:1758,9\n565#1:1778,3\n563#1:1783,2\n361#1:1391,6\n371#1:1429,6\n382#1:1490,6\n482#1:1563,6\n490#1:1599,6\n492#1:1642,6\n507#1:1684,6\n563#1:1732,6\n565#1:1770,6\n563#1:1704\n563#1:1705,9\n563#1:1786\n911#1:1803\n923#1:1806\n911#1:1804\n923#1:1807\n394#1:1875\n911#1:1805\n923#1:1808\n343#1:1868\n343#1:1869,2\n465#1:1876\n465#1:1877,2\n344#1:1871\n344#1:1872,2\n394#1:1874\n1305#1:1879\n1306#1:1880\n1308#1:1881\n1309#1:1882\n1310#1:1883\n*E\n"})
public final class po {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f25955a = 0.5f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f25956b = 400;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f25957c = androidx.media3.extractor.ts.c0.A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f25958d = 12;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f25959e = 24;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f25960f = 48;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.a4<Float> f25961g = new androidx.compose.animation.core.a4<>(256, 0, null, 6, null);

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt$DismissibleDrawerSheet$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1315:1\n1282#2,6:1316\n*S KotlinDebug\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt$DismissibleDrawerSheet$2\n*L\n741#1:1316,6\n*E\n"})
    static final class a implements Function3<be, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.qa f25962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f25963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f25964c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f25965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f25966e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f25967f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ he f25968g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f25969h;

        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, he heVar, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25962a = qaVar;
            this.f25963b = g0Var;
            this.f25964c = j5Var;
            this.f25965d = j10;
            this.f25966e = j11;
            this.f25967f = f10;
            this.f25968g = heVar;
            this.f25969h = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float h(he heVar) {
            return heVar.m().A();
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(be beVar, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | (h0Var.M(beVar) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1623455535, i11, -1, "androidx.compose.material3.DismissibleDrawerSheet.<anonymous> (NavigationDrawer.kt:732)");
            }
            androidx.compose.foundation.layout.qa qaVar = this.f25962a;
            androidx.compose.ui.g0 g0Var = this.f25963b;
            androidx.compose.ui.graphics.j5 j5Var = this.f25964c;
            long j10 = this.f25965d;
            long j11 = this.f25966e;
            float f10 = this.f25967f;
            boolean zM = h0Var.M(this.f25968g);
            final he heVar = this.f25968g;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new androidx.compose.material3.internal.o2() { // from class: androidx.compose.material3.oo
                    @Override // androidx.compose.material3.internal.o2
                    public final float invoke() {
                        return po.a.h(heVar);
                    }
                };
                h0Var.h0(objR0);
            }
            po.U(beVar, qaVar, g0Var, j5Var, j10, j11, f10, (androidx.compose.material3.internal.o2) objR0, this.f25969h, h0Var, i11 & 14, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(be beVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            e(beVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.NavigationDrawerKt$DismissibleNavigationDrawer$2$1$1$1$1$1", f = "NavigationDrawer.kt", i = {}, l = {498}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ he f25971b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(he heVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f25971b = heVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f25971b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25970a;
            if (i10 == 0) {
                ResultKt.n(obj);
                he heVar = this.f25971b;
                this.f25970a = 1;
                if (heVar.k(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ he f25972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<Boolean> f25973b;

        c(he heVar, androidx.compose.runtime.e5<Boolean> e5Var) {
            this.f25972a = heVar;
            this.f25973b = e5Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(he heVar, androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, androidx.compose.runtime.e5 e5Var, t2.a aVar) {
            float fC = heVar.m().t().c(je.Closed);
            final float f10 = -t2Var.w1();
            if (!po.M(e5Var) || fC != f10) {
                if (!po.M(e5Var)) {
                    po.N(e5Var, true);
                }
                androidx.compose.foundation.gestures.y.g0(heVar.m(), androidx.compose.foundation.gestures.k.o(new Function1() { // from class: androidx.compose.material3.ro
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return po.c.i(f10, (androidx.compose.foundation.gestures.q2) obj);
                    }
                }), null, 2, null);
            }
            t2.a.e0(aVar, t2Var2, MathKt.L0(heVar.C()) + t2Var.w1(), 0, 0.0f, 4, null);
            t2.a.e0(aVar, t2Var, MathKt.L0(heVar.C()), 0, 0.0f, 4, null);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit i(float f10, androidx.compose.foundation.gestures.q2 q2Var) {
            q2Var.a(je.Closed, f10);
            q2Var.a(je.Open, 0.0f);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            final androidx.compose.ui.layout.t2 t2VarZ0 = list.get(0).Z0(j10);
            final androidx.compose.ui.layout.t2 t2VarZ02 = list.get(1).Z0(j10);
            int iW1 = t2VarZ02.w1();
            int iT1 = t2VarZ02.t1();
            final he heVar = this.f25972a;
            final androidx.compose.runtime.e5<Boolean> e5Var = this.f25973b;
            return androidx.compose.ui.layout.h1.h8(h1Var, iW1, iT1, null, new Function1() { // from class: androidx.compose.material3.qo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return po.c.h(heVar, t2VarZ0, t2VarZ02, e5Var, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/coroutines/flow/i;", "Landroidx/activity/m;", "Landroidx/compose/material3/internal/BackEventCompat;", "progress", "", "<anonymous>", "(Lkotlinx/coroutines/flow/i;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.NavigationDrawerKt$DrawerPredictiveBackHandler$2$1", f = "NavigationDrawer.kt", i = {}, l = {957, 983, 983, 983}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.flow.i<? extends androidx.activity.m>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ be f25976c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.r0 f25977d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ he f25978e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f25979f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f25980g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f25981h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Ref.FloatRef f25982i;

        /* JADX INFO: compiled from: NavigationDrawer.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ be f25983a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f25984b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Ref.FloatRef f25985c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Ref.FloatRef f25986d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Ref.FloatRef f25987e;

            a(be beVar, boolean z10, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.FloatRef floatRef3) {
                this.f25983a = beVar;
                this.f25984b = z10;
                this.f25985c = floatRef;
                this.f25986d = floatRef2;
                this.f25987e = floatRef3;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.activity.m mVar, Continuation<? super Unit> continuation) {
                this.f25983a.h(androidx.compose.material3.internal.g3.f23266a.a(mVar.b()), mVar.c() == 0, this.f25984b, this.f25985c.f108333a, this.f25986d.f108333a, this.f25987e.f108333a);
                return Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: NavigationDrawer.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.NavigationDrawerKt$DrawerPredictiveBackHandler$2$1$2", f = "NavigationDrawer.kt", i = {}, l = {974}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f25988a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ be f25989b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(be beVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f25989b = beVar;
            }

            public static Unit j(be beVar, float f10, float f11) {
                beVar.e(f10);
                return Unit.f107790a;
            }

            private static final Unit n(be beVar, float f10, float f11) {
                beVar.e(f10);
                return Unit.f107790a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f25989b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                b bVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f25988a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    float fB = this.f25989b.b();
                    final be beVar = this.f25989b;
                    Function2 function2 = new Function2() { // from class: androidx.compose.material3.so
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            be beVar2 = beVar;
                            float fFloatValue = ((Float) obj2).floatValue();
                            ((Float) obj3).floatValue();
                            beVar2.e(fFloatValue);
                            return Unit.f107790a;
                        }
                    };
                    this.f25988a = 1;
                    bVar = this;
                    if (androidx.compose.animation.core.h3.o(fB, 0.0f, 0.0f, null, function2, bVar, 12, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    bVar = this;
                }
                bVar.f25989b.a();
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(be beVar, kotlinx.coroutines.r0 r0Var, he heVar, boolean z10, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Ref.FloatRef floatRef3, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f25976c = beVar;
            this.f25977d = r0Var;
            this.f25978e = heVar;
            this.f25979f = z10;
            this.f25980g = floatRef;
            this.f25981h = floatRef2;
            this.f25982i = floatRef3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f25976c, this.f25977d, this.f25978e, this.f25979f, this.f25980g, this.f25981h, this.f25982i, continuation);
            dVar.f25975b = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
        
            if (r14.k(r13) == r1) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0097, code lost:
        
            if (r14.k(r13) != r1) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25974a;
            try {
                try {
                } catch (CancellationException unused) {
                    this.f25976c.a();
                    if (this.f25976c.d()) {
                        kotlinx.coroutines.k.f(this.f25977d, null, null, new b(this.f25976c, null), 3, null);
                    }
                    he heVar = this.f25978e;
                    this.f25974a = 3;
                }
            } catch (Throwable th) {
                if (this.f25976c.d()) {
                    kotlinx.coroutines.k.f(this.f25977d, null, null, new b(this.f25976c, null), 3, null);
                }
                he heVar2 = this.f25978e;
                this.f25975b = th;
                this.f25974a = 4;
                if (heVar2.k(this) != coroutineSingletons) {
                    throw th;
                }
            }
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVar = (kotlinx.coroutines.flow.i) this.f25975b;
                a aVar = new a(this.f25976c, this.f25979f, this.f25980g, this.f25981h, this.f25982i);
                this.f25974a = 1;
                if (iVar.collect(aVar, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 == 2 || i10 == 3) {
                    ResultKt.n(obj);
                    return Unit.f107790a;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th2 = (Throwable) this.f25975b;
                ResultKt.n(obj);
                throw th2;
            }
            ResultKt.n(obj);
            if (this.f25976c.d()) {
                kotlinx.coroutines.k.f(this.f25977d, null, null, new b(this.f25976c, null), 3, null);
            }
            he heVar3 = this.f25978e;
            this.f25974a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.flow.i<androidx.activity.m> iVar, Continuation<? super Unit> continuation) {
            return ((d) create(iVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.NavigationDrawerKt$DrawerPredictiveBackHandler$3$1", f = "NavigationDrawer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ he f25991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ be f25992c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(he heVar, be beVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f25991b = heVar;
            this.f25992c = beVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f25991b, this.f25992c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f25990a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            if (this.f25991b.y()) {
                this.f25992c.a();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt$DrawerSheet$2\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,1315:1\n87#2:1316\n84#2,9:1317\n94#2:1356\n79#3,6:1326\n86#3,3:1341\n89#3,2:1350\n93#3:1355\n347#4,9:1332\n356#4,3:1352\n4206#5,6:1344\n*S KotlinDebug\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt$DrawerSheet$2\n*L\n832#1:1316\n832#1:1317,9\n832#1:1356\n832#1:1326,6\n832#1:1341,3\n832#1:1350,2\n832#1:1355\n832#1:1332,9\n832#1:1352,3\n832#1:1344,6\n*E\n"})
    static final class f implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ be f25993a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f25994b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f25995c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.o2 f25996d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f25997e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.qa f25998f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f25999g;

        /* JADX WARN: Multi-variable type inference failed */
        f(be beVar, boolean z10, float f10, androidx.compose.material3.internal.o2 o2Var, float f11, androidx.compose.foundation.layout.qa qaVar, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25993a = beVar;
            this.f25994b = z10;
            this.f25995c = f10;
            this.f25996d = o2Var;
            this.f25997e = f11;
            this.f25998f = qaVar;
            this.f25999g = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-315420087, i10, -1, "androidx.compose.material3.DrawerSheet.<anonymous> (NavigationDrawer.kt:827)");
            }
            be beVar = this.f25993a;
            androidx.compose.ui.g0 g0VarE = androidx.compose.foundation.layout.nb.e(po.S0(androidx.compose.foundation.layout.u9.A(androidx.compose.ui.g0.O, po.f25957c, 0.0f, this.f25995c, 0.0f, 10, null), this.f25996d, this.f25997e, this.f25994b).w3(beVar != null ? po.W0(androidx.compose.ui.g0.O, beVar, this.f25994b) : androidx.compose.ui.g0.O), this.f25998f);
            Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f25999g;
            androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), androidx.compose.ui.e.f31990a.u(), h0Var, 0);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarE);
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
            if (androidx.compose.foundation.contextmenu.e0.a(6, function3, androidx.compose.foundation.layout.u0.f10483a, h0Var)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt$ModalDrawerSheet$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1315:1\n1282#2,6:1316\n*S KotlinDebug\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt$ModalDrawerSheet$2\n*L\n652#1:1316,6\n*E\n"})
    static final class g implements Function3<be, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.qa f26000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.g0 f26001b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f26002c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f26003d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f26004e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f26005f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ he f26006g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f26007h;

        /* JADX WARN: Multi-variable type inference failed */
        g(androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, he heVar, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f26000a = qaVar;
            this.f26001b = g0Var;
            this.f26002c = j5Var;
            this.f26003d = j10;
            this.f26004e = j11;
            this.f26005f = f10;
            this.f26006g = heVar;
            this.f26007h = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float h(he heVar) {
            return heVar.m().A();
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(be beVar, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | (h0Var.M(beVar) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(797187326, i11, -1, "androidx.compose.material3.ModalDrawerSheet.<anonymous> (NavigationDrawer.kt:643)");
            }
            androidx.compose.foundation.layout.qa qaVar = this.f26000a;
            androidx.compose.ui.g0 g0Var = this.f26001b;
            androidx.compose.ui.graphics.j5 j5Var = this.f26002c;
            long j10 = this.f26003d;
            long j11 = this.f26004e;
            float f10 = this.f26005f;
            boolean zM = h0Var.M(this.f26006g);
            final he heVar = this.f26006g;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new androidx.compose.material3.internal.o2() { // from class: androidx.compose.material3.to
                    @Override // androidx.compose.material3.internal.o2
                    public final float invoke() {
                        return po.g.h(heVar);
                    }
                };
                h0Var.h0(objR0);
            }
            po.U(beVar, qaVar, g0Var, j5Var, j10, j11, f10, (androidx.compose.material3.internal.o2) objR0, this.f26007h, h0Var, i11 & 14, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(be beVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            e(beVar, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$2$1$1", f = "NavigationDrawer.kt", i = {}, l = {376}, m = "invokeSuspend", n = {}, s = {})
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ he f26009b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(he heVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f26009b = heVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f26009b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f26008a;
            if (i10 == 0) {
                ResultKt.n(obj);
                he heVar = this.f26009b;
                this.f26008a = 1;
                if (heVar.k(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.NavigationDrawerKt$ModalNavigationDrawer$2$5$1$1$1", f = "NavigationDrawer.kt", i = {}, l = {402}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ he f26011b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(he heVar, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f26011b = heVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f26011b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f26010a;
            if (i10 == 0) {
                ResultKt.n(obj);
                he heVar = this.f26011b;
                this.f26010a = 1;
                if (heVar.k(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt$ModalNavigationDrawer$2$6$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1315:1\n150#2,3:1316\n34#2,6:1319\n153#2:1325\n320#2,8:1326\n320#2,8:1334\n34#2,6:1342\n*S KotlinDebug\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt$ModalNavigationDrawer$2$6$1\n*L\n410#1:1316,3\n410#1:1319,6\n410#1:1325\n411#1:1326,8\n412#1:1334,8\n431#1:1342,6\n*E\n"})
    static final class j implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ he f26012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<Boolean> f26013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.b5 f26014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f26015d;

        j(he heVar, androidx.compose.runtime.e5<Boolean> e5Var, androidx.compose.runtime.b5 b5Var, float f10) {
            this.f26012a = heVar;
            this.f26013b = e5Var;
            this.f26014c = b5Var;
            this.f26015d = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(he heVar, int i10, List list, androidx.compose.runtime.e5 e5Var, final androidx.compose.runtime.b5 b5Var, final float f10, t2.a aVar) {
            float fC = heVar.m().t().c(je.Closed);
            float f11 = -i10;
            if (!po.j0(e5Var) || fC != f11) {
                if (!po.j0(e5Var)) {
                    po.k0(e5Var, true);
                }
                b5Var.A(f11);
                androidx.compose.foundation.gestures.y.g0(heVar.m(), androidx.compose.foundation.gestures.k.o(new Function1() { // from class: androidx.compose.material3.vo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return po.j.i(f10, b5Var, (androidx.compose.foundation.gestures.q2) obj);
                    }
                }), null, 2, null);
            }
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list.get(i11), 0, 0, 0.0f, 4, null);
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit i(float f10, androidx.compose.runtime.b5 b5Var, androidx.compose.foundation.gestures.q2 q2Var) {
            q2Var.a(je.Closed, po.E0(b5Var));
            q2Var.a(je.Open, f10);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            Integer numValueOf;
            long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
            final ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int iA = 0;
            while (iA < size) {
                iA = androidx.compose.foundation.lazy.layout.h1.a(list.get(iA), jD, arrayList, iA, 1);
            }
            int i10 = 1;
            Integer num = null;
            if (arrayList.isEmpty()) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(0)).w1());
                int iL = CollectionsKt.L(arrayList);
                if (1 <= iL) {
                    int i11 = 1;
                    while (true) {
                        Integer numValueOf2 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(i11)).w1());
                        if (numValueOf2.compareTo(numValueOf) > 0) {
                            numValueOf = numValueOf2;
                        }
                        if (i11 == iL) {
                            break;
                        }
                        i11++;
                    }
                }
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            if (!arrayList.isEmpty()) {
                Integer numValueOf3 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(0)).t1());
                int iL2 = CollectionsKt.L(arrayList);
                if (1 <= iL2) {
                    while (true) {
                        Integer numValueOf4 = Integer.valueOf(((androidx.compose.ui.layout.t2) arrayList.get(i10)).t1());
                        if (numValueOf4.compareTo(numValueOf3) > 0) {
                            numValueOf3 = numValueOf4;
                        }
                        if (i10 == iL2) {
                            break;
                        }
                        i10++;
                    }
                }
                num = numValueOf3;
            }
            int iIntValue2 = num != null ? num.intValue() : 0;
            final he heVar = this.f26012a;
            final androidx.compose.runtime.e5<Boolean> e5Var = this.f26013b;
            final int i12 = iIntValue;
            final androidx.compose.runtime.b5 b5Var = this.f26014c;
            final float f10 = this.f26015d;
            return androidx.compose.ui.layout.h1.h8(h1Var, i12, iIntValue2, null, new Function1() { // from class: androidx.compose.material3.uo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return po.j.h(heVar, i12, arrayList, e5Var, b5Var, f10, (t2.a) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt$NavigationDrawerItem$2\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,1315:1\n113#2:1316\n113#2:1354\n113#2:1396\n99#3:1317\n96#3,9:1318\n106#3:1400\n79#4,6:1327\n86#4,3:1342\n89#4,2:1351\n79#4,6:1365\n86#4,3:1380\n89#4,2:1389\n93#4:1394\n93#4:1399\n347#5,9:1333\n356#5:1353\n347#5,9:1371\n356#5,3:1391\n357#5,2:1397\n4206#6,6:1345\n4206#6,6:1383\n70#7:1355\n67#7,9:1356\n77#7:1395\n*S KotlinDebug\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/NavigationDrawerKt$NavigationDrawerItem$2\n*L\n1092#1:1316\n1098#1:1354\n1105#1:1396\n1091#1:1317\n1091#1:1318,9\n1091#1:1400\n1091#1:1327,6\n1091#1:1342,3\n1091#1:1351,2\n1100#1:1365,6\n1100#1:1380,3\n1100#1:1389,2\n1100#1:1394\n1091#1:1399\n1091#1:1333,9\n1091#1:1353\n1100#1:1371,9\n1100#1:1391,3\n1091#1:1397,2\n1091#1:1345,6\n1100#1:1383,6\n1100#1:1355\n1100#1:1356,9\n1100#1:1395\n*E\n"})
    static final class k implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f26016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ en f26017b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f26018c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f26019d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f26020e;

        /* JADX WARN: Multi-variable type inference failed */
        k(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, en enVar, boolean z10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23) {
            this.f26016a = function2;
            this.f26017b = enVar;
            this.f26018c = z10;
            this.f26019d = function22;
            this.f26020e = function23;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1173018444, i10, -1, "androidx.compose.material3.NavigationDrawerItem.<anonymous> (NavigationDrawer.kt:1090)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(aVar, 16, 0.0f, 24, 0.0f, 10, null);
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            e.c cVarQ = aVar2.q();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f26016a;
            en enVar = this.f26017b;
            boolean z10 = this.f26018c;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f26019d;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function23 = this.f26020e;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(androidx.compose.foundation.layout.t.f10416a.w(), cVarQ, h0Var, 48);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarW);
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
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
            androidx.compose.foundation.layout.h9 h9Var = androidx.compose.foundation.layout.h9.f10034a;
            if (function2 != null) {
                h0Var.N(-2013920011);
                androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(enVar.d(z10, h0Var, 0).getValue().M())), function2, h0Var, androidx.compose.runtime.h6.f30453i);
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(aVar, 12), h0Var, 6);
                h0Var.J();
            } else {
                h0Var.N(-2013707630);
                h0Var.J();
            }
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.f9.q(h9Var, aVar, 1.0f, false, 2, null);
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarQ);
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
            Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0Var, f1VarK, h0Var, z0VarU2);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar3.g());
            androidx.compose.runtime.h6<androidx.compose.ui.graphics.h2> h6VarE = f7.a().e(androidx.compose.ui.graphics.h2.n(enVar.c(z10, h0Var, 0).getValue().M()));
            int i11 = androidx.compose.runtime.h6.f30453i;
            androidx.compose.runtime.y0.f(h6VarE, function23, h0Var, i11);
            h0Var.y();
            if (function22 != null) {
                h0Var.N(-2013454639);
                androidx.compose.foundation.layout.x9.a(androidx.compose.foundation.layout.u9.B(aVar, 12), h0Var, 6);
                androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(enVar.b(z10, h0Var, 0).getValue().M())), function22, h0Var, i11);
                h0Var.J();
            } else {
                h0Var.N(-2013238414);
                h0Var.J();
            }
            h0Var.y();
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

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class l implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f26021a;

        l(Function0<Unit> function0) {
            this.f26021a = function0;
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
            final Function0<Unit> function0 = this.f26021a;
            Object objO = androidx.compose.foundation.gestures.j5.o(n0Var, null, null, null, new Function1() { // from class: androidx.compose.material3.wo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    function0.invoke();
                    return Unit.f107790a;
                }
            }, continuation, 7, null);
            return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
        }
    }

    public static final float E0(androidx.compose.runtime.b5 b5Var) {
        return b5Var.d();
    }

    public static final void F0(androidx.compose.runtime.b5 b5Var, float f10) {
        b5Var.A(f10);
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fe  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void H(@qd.l final he heVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        androidx.compose.ui.graphics.j5 j5VarA;
        long j12;
        long jG;
        int i14;
        float fC;
        final androidx.compose.foundation.layout.qa qaVar2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j13;
        final float f11;
        final long j14;
        androidx.compose.runtime.o7 o7VarC0;
        int i15;
        androidx.compose.foundation.layout.qa qaVarK;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(496605370);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(heVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    j5VarA = j5Var;
                    i12 |= h0VarA0.M(j5VarA) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        j12 = j10;
                        int i17 = h0VarA0.U(j12) ? 2048 : 1024;
                        i12 |= i17;
                    } else {
                        j12 = j10;
                    }
                    i12 |= i17;
                } else {
                    j12 = j10;
                }
                if ((i10 & 24576) == 0) {
                    jG = j11;
                    i12 |= ((i11 & 16) == 0 && h0VarA0.U(jG)) ? 16384 : 8192;
                } else {
                    jG = j11;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        fC = f10;
                        i12 |= h0VarA0.R(fC) ? 131072 : 65536;
                    }
                    if ((i10 & 1572864) == 0) {
                        i12 |= ((i11 & 64) == 0 && h0VarA0.M(qaVar)) ? 1048576 : 524288;
                    }
                    if ((i11 & 128) != 0) {
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                        }
                        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i16 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i13 != 0) {
                                    j5VarA = androidx.compose.ui.graphics.w4.a();
                                }
                                if ((i11 & 8) != 0) {
                                    j12 = ae.f20246a.j(h0VarA0, 6);
                                    i12 &= -7169;
                                }
                                if ((i11 & 16) != 0) {
                                    jG = r6.g(j12, h0VarA0, (i12 >> 9) & 14);
                                    i12 &= -57345;
                                }
                                if (i14 != 0) {
                                    fC = ae.f20246a.c();
                                }
                                if ((i11 & 64) != 0) {
                                    g0Var3 = g0Var2;
                                    j5Var2 = j5VarA;
                                    j13 = j12;
                                    f11 = fC;
                                    j14 = jG;
                                    i15 = i12 & (-3670017);
                                    qaVarK = ae.f20246a.k(h0VarA0, 6);
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(496605370, i15, -1, "androidx.compose.material3.DismissibleDrawerSheet (NavigationDrawer.kt:730)");
                                }
                                S(heVar, androidx.compose.runtime.internal.a0.e(1623455535, true, new a(qaVarK, g0Var3, j5Var2, j13, j14, f11, heVar, function3), h0VarA0, 54), h0VarA0, (i15 & 14) | 48);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                qaVar2 = qaVarK;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 64) != 0) {
                                    i12 &= -3670017;
                                }
                            }
                            g0Var3 = g0Var2;
                            j5Var2 = j5VarA;
                            j13 = j12;
                            f11 = fC;
                            j14 = jG;
                            i15 = i12;
                            qaVarK = qaVar;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            S(heVar, androidx.compose.runtime.internal.a0.e(1623455535, true, new a(qaVarK, g0Var3, j5Var2, j13, j14, f11, heVar, function3), h0VarA0, 54), h0VarA0, (i15 & 14) | 48);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            qaVar2 = qaVarK;
                        } else {
                            h0VarA0.E();
                            qaVar2 = qaVar;
                            g0Var3 = g0Var2;
                            j5Var2 = j5VarA;
                            j13 = j12;
                            f11 = fC;
                            j14 = jG;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.xn
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return po.J(heVar, g0Var3, j5Var2, j13, j14, f11, qaVar2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                fC = f10;
                if ((i10 & 1572864) == 0) {
                }
                if ((i11 & 128) != 0) {
                }
                if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            j5VarA = j5Var;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            fC = f10;
            if ((i10 & 1572864) == 0) {
            }
            if ((i11 & 128) != 0) {
            }
            if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        j5VarA = j5Var;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        fC = f10;
        if ((i10 & 1572864) == 0) {
        }
        if ((i11 & 128) != 0) {
        }
        if (h0VarA0.r((i12 & 4793491) != 4793490, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e4  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void I(@qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        androidx.compose.ui.graphics.j5 j5VarA;
        long j12;
        long jG;
        int i13;
        float fC;
        androidx.compose.foundation.layout.qa qaVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j13;
        final long j14;
        final float f11;
        final androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.runtime.o7 o7VarC0;
        long j15;
        long j16;
        float f12;
        androidx.compose.foundation.layout.qa qaVarK;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.graphics.j5 j5Var3;
        int i14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1496398234);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                j5VarA = j5Var;
                i12 |= h0VarA0.M(j5VarA) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    j12 = j10;
                    int i17 = h0VarA0.U(j12) ? 256 : 128;
                    i12 |= i17;
                } else {
                    j12 = j10;
                }
                i12 |= i17;
            } else {
                j12 = j10;
            }
            if ((i10 & 3072) != 0) {
                jG = j11;
                i12 |= ((i11 & 8) == 0 && h0VarA0.U(jG)) ? 2048 : 1024;
            } else {
                jG = j11;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    fC = f10;
                    i12 |= h0VarA0.R(fC) ? 16384 : 8192;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        qaVar2 = qaVar;
                        int i18 = h0VarA0.M(qaVar2) ? 131072 : 65536;
                        i12 |= i18;
                    } else {
                        qaVar2 = qaVar;
                    }
                    i12 |= i18;
                } else {
                    qaVar2 = qaVar;
                }
                if ((i11 & 64) == 0) {
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        j5Var2 = j5VarA;
                        j13 = j12;
                        j14 = jG;
                        f11 = fC;
                        qaVar3 = qaVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if (i16 != 0) {
                                j5VarA = androidx.compose.ui.graphics.w4.a();
                            }
                            if ((i11 & 4) != 0) {
                                j12 = ae.f20246a.j(h0VarA0, 6);
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                jG = r6.g(j12, h0VarA0, (i12 >> 6) & 14);
                                i12 &= -7169;
                            }
                            if (i13 != 0) {
                                fC = ae.f20246a.c();
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                                j5Var3 = j5VarA;
                                j15 = j12;
                                j16 = jG;
                                f12 = fC;
                                g0Var4 = g0Var5;
                                qaVarK = ae.f20246a.k(h0VarA0, 6);
                            } else {
                                j15 = j12;
                                j16 = jG;
                                f12 = fC;
                                qaVarK = qaVar2;
                                g0Var4 = g0Var5;
                                j5Var3 = j5VarA;
                            }
                            i14 = -1496398234;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            j15 = j12;
                            j16 = jG;
                            f12 = fC;
                            qaVarK = qaVar2;
                            i14 = -1496398234;
                            g0Var4 = g0Var2;
                            j5Var3 = j5VarA;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(i14, i12, -1, "androidx.compose.material3.DismissibleDrawerSheet (NavigationDrawer.kt:686)");
                        }
                        int i19 = i12 << 6;
                        h0Var2 = h0VarA0;
                        U(null, qaVarK, g0Var4, j5Var3, j15, j16, f12, null, function3, h0Var2, ((i12 >> 12) & org.objectweb.asm.w.Y1) | 6 | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (3670016 & i19) | (i19 & 234881024), 128);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        qaVar3 = qaVarK;
                        g0Var3 = g0Var4;
                        j5Var2 = j5Var3;
                        j13 = j15;
                        j14 = j16;
                        f11 = f12;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.rn
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return po.K(g0Var3, j5Var2, j13, j14, f11, qaVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 1572864;
                if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            fC = f10;
            if ((196608 & i10) == 0) {
            }
            if ((i11 & 64) == 0) {
            }
            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        j5VarA = j5Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        fC = f10;
        if ((196608 & i10) == 0) {
        }
        if ((i11 & 64) == 0) {
        }
        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(he heVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        H(heVar, g0Var, j5Var, j10, j11, f10, qaVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        I(g0Var, j5Var, j10, j11, f10, qaVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0159  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void L(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m he heVar, boolean z10, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        final he heVarA1;
        int i13;
        boolean z11;
        final boolean z12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        boolean z13;
        Object objR0;
        h0.a aVar;
        final androidx.compose.ui.unit.e eVar;
        final androidx.compose.animation.core.z0 z0VarB;
        final androidx.compose.animation.core.z0 z0VarB2;
        boolean zM;
        Object objR02;
        Object objR03;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1150092038);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    heVarA1 = heVar;
                    int i15 = h0VarA0.M(heVarA1) ? 256 : 128;
                    i12 |= i15;
                } else {
                    heVarA1 = heVar;
                }
                i12 |= i15;
            } else {
                heVarA1 = heVar;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    z11 = z10;
                    i12 |= h0VarA0.P(z11) ? 2048 : 1024;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    i12 |= h0VarA0.t0(function22) ? 16384 : 8192;
                }
                if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        if (i14 != 0) {
                            g0Var2 = androidx.compose.ui.g0.O;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            heVarA1 = a1(je.Closed, null, h0VarA0, 6, 2);
                        }
                        if (i13 != 0) {
                            g0Var3 = g0Var2;
                            z13 = true;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(1150092038, i12, -1, "androidx.compose.material3.DismissibleNavigationDrawer (NavigationDrawer.kt:463)");
                        }
                        objR0 = h0VarA0.r0();
                        aVar = androidx.compose.runtime.h0.f30440a;
                        if (objR0 == aVar.a()) {
                            objR0 = androidx.compose.runtime.y8.g(Boolean.FALSE, null, 2, null);
                            h0VarA0.h0(objR0);
                        }
                        androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
                        eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                        z0VarB = jm.b(c0.h1.DefaultSpatial, h0VarA0, 6);
                        z0VarB2 = jm.b(c0.h1.FastEffects, h0VarA0, 6);
                        int i16 = (i12 & 896) ^ androidx.media3.exoplayer.i5.R0;
                        zM = ((i16 <= 256 && h0VarA0.M(heVarA1)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.M(eVar) | h0VarA0.t0(z0VarB) | h0VarA0.t0(z0VarB2);
                        objR02 = h0VarA0.r0();
                        if (zM || objR02 == aVar.a()) {
                            objR02 = new Function0() { // from class: androidx.compose.material3.bo
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return po.O(heVarA1, eVar, z0VarB, z0VarB2);
                                }
                            };
                            h0VarA0.h0(objR02);
                        }
                        androidx.compose.runtime.y1.m((Function0) objR02, h0VarA0, 0);
                        objR03 = h0VarA0.r0();
                        if (objR03 == aVar.a()) {
                            objR03 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                            h0VarA0.h0(objR03);
                        }
                        final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR03;
                        final String strB = androidx.compose.material3.internal.m3.b(i0.c.f33545i, h0VarA0, 0);
                        androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.gestures.k.D(g0Var3, heVarA1.m(), h0VarA0.f0(androidx.compose.ui.platform.o1.u()) != androidx.compose.ui.unit.x.Rtl, androidx.compose.foundation.gestures.u3.Horizontal, z13, null, null, null, org.objectweb.asm.w.Y1, null);
                        e.a aVar2 = androidx.compose.ui.e.f31990a;
                        androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                        int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarD);
                        g.a aVar3 = androidx.compose.ui.node.g.S;
                        Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
                        if (h0VarA0.b0() != null) {
                            androidx.compose.runtime.a0.r();
                            throw null;
                        }
                        h0VarA0.A();
                        if (h0VarA0.Y()) {
                            h0VarA0.z0(function0B);
                        } else {
                            h0VarA0.v();
                        }
                        Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU);
                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                            androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                        }
                        androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
                        boolean z14 = (i16 > 256 && h0VarA0.M(heVarA1)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256;
                        Object objR04 = h0VarA0.r0();
                        if (z14 || objR04 == aVar.a()) {
                            objR04 = new c(heVarA1, e5Var);
                            h0VarA0.h0(objR04);
                        }
                        androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR04;
                        g0.a aVar4 = androidx.compose.ui.g0.O;
                        int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, aVar4);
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
                        Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0VarA0, f1Var, h0VarA0, z0VarU2);
                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                            androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                        }
                        androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar3.g());
                        boolean zM2 = h0VarA0.M(strB) | ((i16 > 256 && h0VarA0.M(heVarA1)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.t0(r0Var);
                        Object objR05 = h0VarA0.r0();
                        if (zM2 || objR05 == aVar.a()) {
                            objR05 = new Function1() { // from class: androidx.compose.material3.eo
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return po.P(strB, heVarA1, r0Var, (androidx.compose.ui.semantics.k0) obj);
                                }
                            };
                            h0VarA0.h0(objR05);
                        }
                        androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(aVar4, false, (Function1) objR05, 1, null);
                        androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                        int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarF);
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
                        Function2 function2A3 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                            androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
                        }
                        androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar3.g());
                        function2.invoke(h0VarA0, Integer.valueOf(i12 & 14));
                        h0VarA0.y();
                        androidx.compose.ui.layout.f1 f1VarK3 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                        int iJ4 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                        androidx.compose.runtime.z0 z0VarU4 = h0VarA0.u();
                        androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0VarA0, aVar4);
                        Function0<androidx.compose.ui.node.g> function0B4 = aVar3.b();
                        if (h0VarA0.b0() == null) {
                            androidx.compose.runtime.a0.r();
                            throw null;
                        }
                        h0VarA0.A();
                        if (h0VarA0.Y()) {
                            h0VarA0.z0(function0B4);
                        } else {
                            h0VarA0.v();
                        }
                        Function2 function2A4 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK3, h0VarA0, z0VarU4);
                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ4))) {
                            androidx.compose.material.o.a(iJ4, h0VarA0, iJ4, function2A4);
                        }
                        androidx.compose.runtime.q9.o(h0VarA0, g0VarN4, aVar3.g());
                        function22.invoke(h0VarA0, Integer.valueOf((i12 >> 12) & 14));
                        h0VarA0.y();
                        h0VarA0.y();
                        h0VarA0.y();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var2 = g0Var3;
                        z12 = z13;
                    } else {
                        h0VarA0.E();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                    }
                    g0Var3 = g0Var2;
                    z13 = z11;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    objR0 = h0VarA0.r0();
                    aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR0 == aVar.a()) {
                    }
                    androidx.compose.runtime.e5 e5Var2 = (androidx.compose.runtime.e5) objR0;
                    eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                    z0VarB = jm.b(c0.h1.DefaultSpatial, h0VarA0, 6);
                    z0VarB2 = jm.b(c0.h1.FastEffects, h0VarA0, 6);
                    int i162 = (i12 & 896) ^ androidx.media3.exoplayer.i5.R0;
                    if (i162 <= 256) {
                        zM = ((i162 <= 256 && h0VarA0.M(heVarA1)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.M(eVar) | h0VarA0.t0(z0VarB) | h0VarA0.t0(z0VarB2);
                        objR02 = h0VarA0.r0();
                        if (zM) {
                            objR02 = new Function0() { // from class: androidx.compose.material3.bo
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return po.O(heVarA1, eVar, z0VarB, z0VarB2);
                                }
                            };
                            h0VarA0.h0(objR02);
                            androidx.compose.runtime.y1.m((Function0) objR02, h0VarA0, 0);
                            objR03 = h0VarA0.r0();
                            if (objR03 == aVar.a()) {
                            }
                            final kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) objR03;
                            final String strB2 = androidx.compose.material3.internal.m3.b(i0.c.f33545i, h0VarA0, 0);
                            androidx.compose.ui.g0 g0VarD2 = androidx.compose.foundation.gestures.k.D(g0Var3, heVarA1.m(), h0VarA0.f0(androidx.compose.ui.platform.o1.u()) != androidx.compose.ui.unit.x.Rtl, androidx.compose.foundation.gestures.u3.Horizontal, z13, null, null, null, org.objectweb.asm.w.Y1, null);
                            e.a aVar22 = androidx.compose.ui.e.f31990a;
                            androidx.compose.ui.layout.f1 f1VarK4 = androidx.compose.foundation.layout.c0.k(aVar22.C(), false);
                            int iJ5 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                            androidx.compose.runtime.z0 z0VarU5 = h0VarA0.u();
                            androidx.compose.ui.g0 g0VarN5 = androidx.compose.ui.n.n(h0VarA0, g0VarD2);
                            g.a aVar32 = androidx.compose.ui.node.g.S;
                            Function0<androidx.compose.ui.node.g> function0B5 = aVar32.b();
                            if (h0VarA0.b0() != null) {
                            }
                        }
                    } else {
                        zM = ((i162 <= 256 && h0VarA0.M(heVarA1)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.M(eVar) | h0VarA0.t0(z0VarB) | h0VarA0.t0(z0VarB2);
                        objR02 = h0VarA0.r0();
                        if (zM) {
                        }
                    }
                } else {
                    h0VarA0.E();
                    z12 = z11;
                }
                final he heVar2 = heVarA1;
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    final androidx.compose.ui.g0 g0Var4 = g0Var2;
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.fo
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return po.R(function2, g0Var4, heVar2, z12, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 3072;
            z11 = z10;
            if ((i11 & 16) != 0) {
            }
            if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
            }
            final he heVar22 = heVarA1;
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 != 0) {
        }
        z11 = z10;
        if ((i11 & 16) != 0) {
        }
        if (h0VarA0.r((i12 & 9363) != 9362, i12 & 1)) {
        }
        final he heVar222 = heVarA1;
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean M(androidx.compose.runtime.e5<Boolean> e5Var) {
        return e5Var.getValue().booleanValue();
    }

    private static final float M0(float f10, float f11, float f12) {
        return RangesKt.H((f12 - f10) / (f11 - f10), 0.0f, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(androidx.compose.runtime.e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }

    private static final float N0(androidx.compose.ui.graphics.j3 j3Var, be beVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3Var.e() >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return ((beVar.b() * (beVar.d() ? 1 : -1)) / fIntBitsToFloat) + 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(he heVar, androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.z0 z0Var, androidx.compose.animation.core.z0 z0Var2) {
        heVar.F(eVar);
        heVar.G(z0Var);
        heVar.E(z0Var2);
        return Unit.f107790a;
    }

    private static final float O0(androidx.compose.ui.graphics.j3 j3Var, be beVar) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3Var.e() & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (beVar.c() / fIntBitsToFloat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(String str, final he heVar, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.Q1(k0Var, str);
        if (heVar.z()) {
            androidx.compose.ui.semantics.h0.p(k0Var, null, new Function0() { // from class: androidx.compose.material3.go
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    po.v(heVar, r0Var);
                    return Boolean.TRUE;
                }
            }, 1, null);
        }
        return Unit.f107790a;
    }

    public static final float P0() {
        return f25958d;
    }

    private static final boolean Q(he heVar, kotlinx.coroutines.r0 r0Var) {
        if (!heVar.p().invoke(je.Closed).booleanValue()) {
            return true;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new b(heVar, null), 3, null);
        return true;
    }

    public static final float Q0() {
        return f25959e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(Function2 function2, androidx.compose.ui.g0 g0Var, he heVar, boolean z10, Function2 function22, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        L(function2, g0Var, heVar, z10, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static final float R0() {
        return f25960f;
    }

    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void S(@qd.l final he heVar, @qd.l final Function3<? super be, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        Object dVar;
        boolean z10;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-383087355);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(heVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function3) ? 32 : 16;
        }
        int i12 = i11;
        if (h0VarA0.r((i12 & 19) != 18, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-383087355, i12, -1, "androidx.compose.material3.DrawerPredictiveBackHandler (NavigationDrawer.kt:941)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new be();
                h0VarA0.h0(objR0);
            }
            be beVar = (be) objR0;
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                h0VarA0.h0(objR02);
            }
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR02;
            boolean z11 = h0VarA0.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl;
            Ref.FloatRef floatRef = new Ref.FloatRef();
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            Ref.FloatRef floatRef3 = new Ref.FloatRef();
            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
            floatRef.f108333a = eVar.va(f25958d);
            floatRef2.f108333a = eVar.va(f25959e);
            floatRef3.f108333a = eVar.va(f25960f);
            boolean z12 = heVar.z();
            int i13 = i12 & 14;
            boolean zP = h0VarA0.P(z11) | h0VarA0.R(floatRef.f108333a) | h0VarA0.R(floatRef2.f108333a) | h0VarA0.R(floatRef3.f108333a) | h0VarA0.t0(r0Var) | (i13 == 4);
            Object objR03 = h0VarA0.r0();
            if (zP || objR03 == aVar.a()) {
                z10 = z12;
                dVar = new d(beVar, r0Var, heVar, z11, floatRef, floatRef2, floatRef3, null);
                h0VarA0.h0(dVar);
            } else {
                z10 = z12;
                dVar = objR03;
            }
            androidx.compose.material3.internal.k0.e(z10, (Function2) dVar, h0VarA0, 0, 0);
            Boolean boolValueOf = Boolean.valueOf(heVar.y());
            boolean z13 = i13 == 4;
            Object objR04 = h0VarA0.r0();
            if (z13 || objR04 == aVar.a()) {
                objR04 = new e(heVar, beVar, null);
                h0VarA0.h0(objR04);
            }
            androidx.compose.runtime.y1.i(boolValueOf, (Function2) objR04, h0VarA0, 0);
            function3.r(beVar, h0VarA0, Integer.valueOf((i12 & org.objectweb.asm.w.Y1) | 6));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.co
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return po.T(heVar, function3, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.g0 S0(androidx.compose.ui.g0 g0Var, final androidx.compose.material3.internal.o2 o2Var, final float f10, final boolean z10) {
        return androidx.compose.ui.graphics.i3.c(g0Var, new Function1() { // from class: androidx.compose.material3.lo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return po.T0(o2Var, f10, z10, (androidx.compose.ui.graphics.j3) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(he heVar, Function3 function3, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        S(heVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T0(androidx.compose.material3.internal.o2 o2Var, float f10, boolean z10, androidx.compose.ui.graphics.j3 j3Var) {
        float fInvoke = o2Var.invoke();
        j3Var.A(fInvoke > 0.0f ? 1 / ((fInvoke / f10) + 1.0f) : 1.0f);
        j3Var.D2(androidx.compose.ui.graphics.t5.a(z10 ? 0.0f : 1.0f, 0.0f));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fa  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void U(@qd.m final be beVar, @qd.l final androidx.compose.foundation.layout.qa qaVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, @qd.m androidx.compose.material3.internal.o2 o2Var, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.foundation.layout.qa qaVar2;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        androidx.compose.ui.graphics.j5 j5VarA;
        long j12;
        long jG;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j13;
        final long j14;
        final float f11;
        final androidx.compose.material3.internal.o2 o2Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.material3.internal.o2 o2Var3;
        float f12;
        int i16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1560288494);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(beVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                qaVar2 = qaVar;
                i12 |= h0VarA0.M(qaVar2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        j5VarA = j5Var;
                        i12 |= h0VarA0.M(j5VarA) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            j12 = j10;
                            int i17 = h0VarA0.U(j12) ? 16384 : 8192;
                            i12 |= i17;
                        } else {
                            j12 = j10;
                        }
                        i12 |= i17;
                    } else {
                        j12 = j10;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            jG = j11;
                            int i18 = h0VarA0.U(jG) ? 131072 : 65536;
                            i12 |= i18;
                        } else {
                            jG = j11;
                        }
                        i12 |= i18;
                    } else {
                        jG = j11;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.R(f10) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) == 0) {
                        if ((i11 & 128) != 0) {
                            i16 = 4194304;
                            i12 |= i16;
                        } else {
                            if ((16777216 & i10) == 0 ? h0VarA0.M(o2Var) : h0VarA0.t0(o2Var)) {
                                i16 = 8388608;
                            }
                            i12 |= i16;
                        }
                    }
                    if ((i11 & 256) != 0) {
                        if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i13 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i14 != 0) {
                                    j5VarA = androidx.compose.ui.graphics.w4.a();
                                }
                                if ((i11 & 16) != 0) {
                                    j12 = ae.f20246a.j(h0VarA0, 6);
                                    i12 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    jG = r6.g(j12, h0VarA0, (i12 >> 12) & 14);
                                    i12 &= -458753;
                                }
                                float fG = i15 != 0 ? ae.f20246a.g() : f10;
                                if ((i11 & 128) != 0) {
                                    Object objR0 = h0VarA0.r0();
                                    if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = new on();
                                        h0VarA0.h0(objR0);
                                    }
                                    o2Var3 = (androidx.compose.material3.internal.o2) objR0;
                                    i12 &= -29360129;
                                } else {
                                    o2Var3 = o2Var;
                                }
                                f12 = fG;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                }
                                if ((i11 & 128) != 0) {
                                    i12 &= -29360129;
                                }
                                f12 = f10;
                                o2Var3 = o2Var;
                            }
                            long j15 = j12;
                            long j16 = jG;
                            androidx.compose.ui.graphics.j5 j5Var3 = j5VarA;
                            boolean z10 = false;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1560288494, i12, -1, "androidx.compose.material3.DrawerSheet (NavigationDrawer.kt:796)");
                            }
                            androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                            float fP = c0.m1.f67479a.p();
                            float fVa = eVar.va(fP);
                            if (h0VarA0.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl) {
                                z10 = true;
                            }
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.layout.u9.d(U0(androidx.compose.foundation.layout.u9.A(g0Var4, f25957c, 0.0f, fP, 0.0f, 10, null), o2Var3, fVa, z10).w3(beVar != null ? Y0(androidx.compose.ui.g0.O, beVar, z10) : androidx.compose.ui.g0.O), 0.0f, 1, null);
                            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-315420087, true, new f(beVar, z10, fP, o2Var3, fVa, qaVar2, function3), h0VarA0, 54);
                            int i19 = i12 >> 6;
                            h0Var2 = h0VarA0;
                            t10.c(g0VarD, j5Var3, j15, j16, f12, 0.0f, null, gVarE, h0Var2, (i19 & org.objectweb.asm.w.Y1) | 12582912 | (i19 & 896) | (i19 & 7168) | (i19 & 57344), 96);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            j5Var2 = j5Var3;
                            j14 = j16;
                            f11 = f12;
                            o2Var2 = o2Var3;
                            j13 = j15;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            j5Var2 = j5VarA;
                            j13 = j12;
                            j14 = jG;
                            f11 = f10;
                            o2Var2 = o2Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.pn
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return po.W(beVar, qaVar, g0Var3, j5Var2, j13, j14, f11, o2Var2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 100663296;
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                j5VarA = j5Var;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((i11 & 256) != 0) {
                }
                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            j5VarA = j5Var;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i11 & 256) != 0) {
            }
            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        qaVar2 = qaVar;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        j5VarA = j5Var;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i11 & 256) != 0) {
        }
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final androidx.compose.ui.g0 U0(androidx.compose.ui.g0 g0Var, final androidx.compose.material3.internal.o2 o2Var, final float f10, final boolean z10) {
        return androidx.compose.ui.graphics.i3.c(g0Var, new Function1() { // from class: androidx.compose.material3.tn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return po.V0(o2Var, f10, z10, (androidx.compose.ui.graphics.j3) obj);
            }
        });
    }

    private static final float V() {
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V0(androidx.compose.material3.internal.o2 o2Var, float f10, boolean z10, androidx.compose.ui.graphics.j3 j3Var) {
        float fInvoke = o2Var.invoke();
        j3Var.A(fInvoke > 0.0f ? (fInvoke / f10) + 1.0f : 1.0f);
        j3Var.D2(androidx.compose.ui.graphics.t5.a(z10 ? 0.0f : 1.0f, 0.5f));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(be beVar, androidx.compose.foundation.layout.qa qaVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, androidx.compose.material3.internal.o2 o2Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        U(beVar, qaVar, g0Var, j5Var, j10, j11, f10, o2Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.g0 W0(androidx.compose.ui.g0 g0Var, final be beVar, final boolean z10) {
        return androidx.compose.ui.graphics.i3.c(g0Var, new Function1() { // from class: androidx.compose.material3.sn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return po.X0(beVar, z10, (androidx.compose.ui.graphics.j3) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0100  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void X(@qd.l final he heVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.graphics.j5 j5VarI;
        long jE;
        long jG;
        int i13;
        float f11;
        androidx.compose.foundation.layout.qa qaVar2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j12;
        final long j13;
        final float f12;
        final androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.runtime.o7 o7VarC0;
        int i14;
        androidx.compose.foundation.layout.qa qaVarK;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1620540727);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(heVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    j5VarI = j5Var;
                    int i16 = h0VarA0.M(j5VarI) ? 256 : 128;
                    i12 |= i16;
                } else {
                    j5VarI = j5Var;
                }
                i12 |= i16;
            } else {
                j5VarI = j5Var;
            }
            if ((i10 & 3072) != 0) {
                if ((i11 & 8) == 0) {
                    jE = j10;
                    int i17 = h0VarA0.U(jE) ? 2048 : 1024;
                    i12 |= i17;
                } else {
                    jE = j10;
                }
                i12 |= i17;
            } else {
                jE = j10;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 16) == 0) {
                    jG = j11;
                    int i18 = h0VarA0.U(jG) ? 16384 : 8192;
                    i12 |= i18;
                } else {
                    jG = j11;
                }
                i12 |= i18;
            } else {
                jG = j11;
            }
            i13 = i11 & 32;
            if (i13 == 0) {
                i12 |= n.c.f61245m;
            } else {
                if ((196608 & i10) == 0) {
                    f11 = f10;
                    i12 |= h0VarA0.R(f11) ? 131072 : 65536;
                }
                if ((1572864 & i10) == 0) {
                    if ((i11 & 64) == 0) {
                        qaVar2 = qaVar;
                        int i19 = h0VarA0.M(qaVar2) ? 1048576 : 524288;
                        i12 |= i19;
                    } else {
                        qaVar2 = qaVar;
                    }
                    i12 |= i19;
                } else {
                    qaVar2 = qaVar;
                }
                if ((i11 & 128) == 0) {
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                        h0VarA0.E();
                        g0Var3 = g0Var2;
                        j5Var2 = j5VarI;
                        j12 = jE;
                        j13 = jG;
                        f12 = f11;
                        qaVar3 = qaVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i15 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                                j5VarI = ae.f20246a.i(h0VarA0, 6);
                            }
                            if ((i11 & 8) != 0) {
                                jE = ae.f20246a.e(h0VarA0, 6);
                                i12 &= -7169;
                            }
                            if ((i11 & 16) != 0) {
                                jG = r6.g(jE, h0VarA0, (i12 >> 9) & 14);
                                i12 &= -57345;
                            }
                            if (i13 != 0) {
                                f11 = ae.f20246a.f();
                            }
                            if ((i11 & 64) != 0) {
                                g0Var3 = g0Var2;
                                j5Var2 = j5VarI;
                                j12 = jE;
                                j13 = jG;
                                f12 = f11;
                                i14 = i12 & (-3670017);
                                qaVarK = ae.f20246a.k(h0VarA0, 6);
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1620540727, i14, -1, "androidx.compose.material3.ModalDrawerSheet (NavigationDrawer.kt:641)");
                            }
                            S(heVar, androidx.compose.runtime.internal.a0.e(797187326, true, new g(qaVarK, g0Var3, j5Var2, j12, j13, f12, heVar, function3), h0VarA0, 54), h0VarA0, (i14 & 14) | 48);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            qaVar3 = qaVarK;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            if ((i11 & 64) != 0) {
                                i12 &= -3670017;
                            }
                        }
                        g0Var3 = g0Var2;
                        j5Var2 = j5VarI;
                        j12 = jE;
                        j13 = jG;
                        f12 = f11;
                        i14 = i12;
                        qaVarK = qaVar2;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        S(heVar, androidx.compose.runtime.internal.a0.e(797187326, true, new g(qaVarK, g0Var3, j5Var2, j12, j13, f12, heVar, function3), h0VarA0, 54), h0VarA0, (i14 & 14) | 48);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        qaVar3 = qaVarK;
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.qn
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return po.Z(heVar, g0Var3, j5Var2, j12, j13, f12, qaVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 12582912;
                if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            f11 = f10;
            if ((1572864 & i10) == 0) {
            }
            if ((i11 & 128) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        i13 = i11 & 32;
        if (i13 == 0) {
        }
        f11 = f10;
        if ((1572864 & i10) == 0) {
        }
        if ((i11 & 128) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X0(be beVar, boolean z10, androidx.compose.ui.graphics.j3 j3Var) {
        float fN0 = N0(j3Var, beVar);
        j3Var.A(fN0 == 0.0f ? 1.0f : O0(j3Var, beVar) / fN0);
        j3Var.D2(androidx.compose.ui.graphics.t5.a(z10 ? 0.0f : 1.0f, 0.0f));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e1  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Y(@qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        androidx.compose.ui.graphics.j5 j5VarI;
        long jE;
        long j12;
        float f11;
        androidx.compose.foundation.layout.qa qaVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final long j13;
        final long j14;
        final float f12;
        final androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.graphics.j5 j5Var3;
        long j15;
        float f13;
        androidx.compose.foundation.layout.qa qaVarK;
        int i13;
        androidx.compose.ui.g0 g0Var4;
        long j16;
        int i14;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1922633461);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                j5VarI = j5Var;
                int i16 = h0VarA0.M(j5VarI) ? 32 : 16;
                i12 |= i16;
            } else {
                j5VarI = j5Var;
            }
            i12 |= i16;
        } else {
            j5VarI = j5Var;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                jE = j10;
                int i17 = h0VarA0.U(jE) ? 256 : 128;
                i12 |= i17;
            } else {
                jE = j10;
            }
            i12 |= i17;
        } else {
            jE = j10;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                j12 = j11;
                int i18 = h0VarA0.U(j12) ? 2048 : 1024;
                i12 |= i18;
            } else {
                j12 = j11;
            }
            i12 |= i18;
        } else {
            j12 = j11;
        }
        int i19 = i11 & 16;
        if (i19 != 0) {
            i12 |= 24576;
        } else {
            if ((i10 & 24576) == 0) {
                f11 = f10;
                i12 |= h0VarA0.R(f11) ? 16384 : 8192;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    qaVar2 = qaVar;
                    int i20 = h0VarA0.M(qaVar2) ? 131072 : 65536;
                    i12 |= i20;
                } else {
                    qaVar2 = qaVar;
                }
                i12 |= i20;
            } else {
                qaVar2 = qaVar;
            }
            if ((i11 & 64) != 0) {
                if ((i10 & 1572864) == 0) {
                    i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                }
                if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var5 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                            j5VarI = ae.f20246a.i(h0VarA0, 6);
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            jE = ae.f20246a.e(h0VarA0, 6);
                        }
                        if ((i11 & 8) != 0) {
                            long jG = r6.g(jE, h0VarA0, (i12 >> 6) & 14);
                            i12 &= -7169;
                            j12 = jG;
                        }
                        if (i19 != 0) {
                            f11 = ae.f20246a.f();
                        }
                        if ((i11 & 32) != 0) {
                            i12 &= -458753;
                            g0Var4 = g0Var5;
                            j5Var3 = j5VarI;
                            j15 = j12;
                            f13 = f11;
                            i14 = 1922633461;
                            qaVarK = ae.f20246a.k(h0VarA0, 6);
                            i13 = 6;
                        } else {
                            j5Var3 = j5VarI;
                            j15 = j12;
                            f13 = f11;
                            qaVarK = qaVar2;
                            i13 = 6;
                            g0Var4 = g0Var5;
                            j16 = jE;
                            i14 = 1922633461;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i14, i12, -1, "androidx.compose.material3.ModalDrawerSheet (NavigationDrawer.kt:597)");
                            }
                            int i21 = ((i12 >> 12) & org.objectweb.asm.w.Y1) | i13;
                            int i22 = i12 << 6;
                            h0Var2 = h0VarA0;
                            U(null, qaVarK, g0Var4, j5Var3, j16, j15, f13, null, function3, h0Var2, i21 | (i22 & 896) | (i22 & 7168) | (57344 & i22) | (458752 & i22) | (3670016 & i22) | (i22 & 234881024), 128);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            qaVar3 = qaVarK;
                            g0Var3 = g0Var4;
                            j5Var2 = j5Var3;
                            j13 = j16;
                            j14 = j15;
                            f12 = f13;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        if ((i11 & 8) != 0) {
                            i12 &= -7169;
                        }
                        if ((i11 & 32) != 0) {
                            i12 &= -458753;
                        }
                        j5Var3 = j5VarI;
                        j15 = j12;
                        f13 = f11;
                        qaVarK = qaVar2;
                        i13 = 6;
                        i14 = 1922633461;
                        g0Var4 = g0Var2;
                    }
                    j16 = jE;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    int i212 = ((i12 >> 12) & org.objectweb.asm.w.Y1) | i13;
                    int i222 = i12 << 6;
                    h0Var2 = h0VarA0;
                    U(null, qaVarK, g0Var4, j5Var3, j16, j15, f13, null, function3, h0Var2, i212 | (i222 & 896) | (i222 & 7168) | (57344 & i222) | (458752 & i222) | (3670016 & i222) | (i222 & 234881024), 128);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    qaVar3 = qaVarK;
                    g0Var3 = g0Var4;
                    j5Var2 = j5Var3;
                    j13 = j16;
                    j14 = j15;
                    f12 = f13;
                } else {
                    h0Var2 = h0VarA0;
                    h0Var2.E();
                    g0Var3 = g0Var2;
                    j5Var2 = j5VarI;
                    j13 = jE;
                    j14 = j12;
                    f12 = f11;
                    qaVar3 = qaVar2;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.wn
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return po.a0(g0Var3, j5Var2, j13, j14, f12, qaVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 1572864;
            if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        f11 = f10;
        if ((196608 & i10) != 0) {
        }
        if ((i11 & 64) != 0) {
        }
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final androidx.compose.ui.g0 Y0(androidx.compose.ui.g0 g0Var, final be beVar, final boolean z10) {
        return androidx.compose.ui.graphics.i3.c(g0Var, new Function1() { // from class: androidx.compose.material3.yn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return po.Z0(beVar, z10, (androidx.compose.ui.graphics.j3) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(he heVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        X(heVar, g0Var, j5Var, j10, j11, f10, qaVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z0(be beVar, boolean z10, androidx.compose.ui.graphics.j3 j3Var) {
        j3Var.A(N0(j3Var, beVar));
        j3Var.D(O0(j3Var, beVar));
        j3Var.D2(androidx.compose.ui.graphics.t5.a(z10 ? 1.0f : 0.0f, 0.5f));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        Y(g0Var, j5Var, j10, j11, f10, qaVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final he a1(@qd.l final je jeVar, @qd.m final Function1<? super je, Boolean> function1, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 2) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new mo();
                h0Var.h0(objR0);
            }
            function1 = (Function1) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2098699222, i10, -1, "androidx.compose.material3.rememberDrawerState (NavigationDrawer.kt:305)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<he, je> d0VarC = he.f22494h.c(function1);
        boolean z10 = true;
        boolean z11 = (((i10 & 14) ^ 6) > 4 && h0Var.T(jeVar.ordinal())) || (i10 & 6) == 4;
        if ((((i10 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.M(function1)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR02 = h0Var.r0();
        if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function0() { // from class: androidx.compose.material3.no
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return po.x(jeVar, function1);
                }
            };
            h0Var.h0(objR02);
        }
        he heVar = (he) androidx.compose.runtime.saveable.j.l(objArr, d0VarC, (Function0) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return heVar;
    }

    public static /* synthetic */ boolean b(je jeVar) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:243:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bd  */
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
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b0(@qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m he heVar, boolean z10, long j10, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        final he heVarA1;
        int i13;
        long j11;
        final boolean z11;
        final androidx.compose.ui.g0 g0Var3;
        final he heVar2;
        final long j12;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        boolean z12;
        long jH;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23 = function2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1907430816);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function23) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    heVarA1 = heVar;
                    int i15 = h0VarA0.M(heVarA1) ? 256 : 128;
                    i12 |= i15;
                } else {
                    heVarA1 = heVar;
                }
                i12 |= i15;
            } else {
                heVarA1 = heVar;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    i12 |= h0VarA0.P(z10) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    j11 = j10;
                    i12 |= ((i11 & 16) == 0 && h0VarA0.U(j11)) ? 16384 : 8192;
                } else {
                    j11 = j10;
                }
                if ((i11 & 32) != 0) {
                    i12 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i12 |= h0VarA0.t0(function22) ? 131072 : 65536;
                }
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                            heVarA1 = a1(je.Closed, null, h0VarA0, 6, 2);
                        }
                        z12 = i13 != 0 ? true : z10;
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            jH = ae.f20246a.h(h0VarA0, 6);
                        } else {
                            jH = j11;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        g0Var4 = g0Var2;
                        jH = j11;
                        z12 = z10;
                    }
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.Q(-1907430816, i12, -1, "androidx.compose.material3.ModalNavigationDrawer (NavigationDrawer.kt:338)");
                    }
                    Object objR0 = h0VarA0.r0();
                    h0.a aVar = androidx.compose.runtime.h0.f30440a;
                    if (objR0 == aVar.a()) {
                        objR0 = androidx.compose.runtime.y1.o(EmptyCoroutineContext.f108033a, h0VarA0);
                        h0VarA0.h0(objR0);
                    }
                    final kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) objR0;
                    final String strB = androidx.compose.material3.internal.m3.b(i0.c.f33545i, h0VarA0, 0);
                    final androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                    Object objR02 = h0VarA0.r0();
                    if (objR02 == aVar.a()) {
                        objR02 = androidx.compose.runtime.y8.g(Boolean.FALSE, null, 2, null);
                        h0VarA0.h0(objR02);
                    }
                    androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR02;
                    boolean zM = h0VarA0.M(eVar);
                    Object objR03 = h0VarA0.r0();
                    final boolean z13 = z12;
                    if (zM || objR03 == aVar.a()) {
                        objR03 = androidx.compose.runtime.a6.b(0.0f);
                        h0VarA0.h0(objR03);
                    }
                    final androidx.compose.runtime.b5 b5Var = (androidx.compose.runtime.b5) objR03;
                    c0.h1 h1Var = c0.h1.DefaultSpatial;
                    final androidx.compose.animation.core.z0 z0VarB = jm.b(h1Var, h0VarA0, 6);
                    final androidx.compose.animation.core.z0 z0VarB2 = jm.b(h1Var, h0VarA0, 6);
                    final androidx.compose.animation.core.z0 z0VarB3 = jm.b(c0.h1.FastEffects, h0VarA0, 6);
                    int i16 = (i12 & 896) ^ androidx.media3.exoplayer.i5.R0;
                    long j13 = jH;
                    boolean zM2 = ((i16 > 256 && h0VarA0.M(heVarA1)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.M(eVar) | h0VarA0.t0(z0VarB2) | h0VarA0.t0(z0VarB3) | h0VarA0.t0(z0VarB);
                    Object objR04 = h0VarA0.r0();
                    if (zM2 || objR04 == aVar.a()) {
                        final he heVar3 = heVarA1;
                        objR04 = new Function0() { // from class: androidx.compose.material3.in
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return po.c0(heVar3, eVar, z0VarB2, z0VarB3, z0VarB);
                            }
                        };
                        h0VarA0.h0(objR04);
                    }
                    androidx.compose.runtime.y1.m((Function0) objR04, h0VarA0, 0);
                    androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.gestures.k.D(androidx.compose.foundation.layout.u9.f(g0Var4, 0.0f, 1, null), heVarA1.m(), h0VarA0.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl, androidx.compose.foundation.gestures.u3.Horizontal, z13, null, null, null, org.objectweb.asm.w.Y1, null);
                    e.a aVar2 = androidx.compose.ui.e.f31990a;
                    androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                    int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarD);
                    androidx.compose.ui.g0 g0Var5 = g0Var4;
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
                    Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU);
                    if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                        androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                    }
                    androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
                    g0.a aVar4 = androidx.compose.ui.g0.O;
                    androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar2.C(), false);
                    int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, aVar4);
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
                    Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK2, h0VarA0, z0VarU2);
                    if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                        androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                    }
                    androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar3.g());
                    function22.invoke(h0VarA0, Integer.valueOf((i12 >> 15) & 14));
                    h0VarA0.y();
                    boolean z14 = heVarA1.z();
                    boolean zT0 = ((i16 > 256 && h0VarA0.M(heVarA1)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | ((i12 & 7168) == 2048) | h0VarA0.t0(r0Var);
                    Object objR05 = h0VarA0.r0();
                    if (zT0 || objR05 == aVar.a()) {
                        objR05 = new Function0() { // from class: androidx.compose.material3.jn
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return po.d0(z13, heVarA1, r0Var);
                            }
                        };
                        h0VarA0.h0(objR05);
                    }
                    Function0 function0 = (Function0) objR05;
                    boolean zM3 = h0VarA0.M(b5Var) | ((i16 > 256 && h0VarA0.M(heVarA1)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256);
                    Object objR06 = h0VarA0.r0();
                    if (zM3 || objR06 == aVar.a()) {
                        final float f10 = 0.0f;
                        objR06 = new Function0() { // from class: androidx.compose.material3.kn
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(po.e0(0.0f, heVarA1, b5Var));
                            }
                        };
                        h0VarA0.h0(objR06);
                    }
                    v0(z14, function0, (Function0) objR06, j13, h0VarA0, (i12 >> 3) & 7168);
                    boolean z15 = (i16 > 256 && h0VarA0.M(heVarA1)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256;
                    Object objR07 = h0VarA0.r0();
                    if (z15 || objR07 == aVar.a()) {
                        objR07 = new Function1() { // from class: androidx.compose.material3.ln
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return po.f0(heVarA1, (androidx.compose.ui.unit.e) obj);
                            }
                        };
                        h0VarA0.h0(objR07);
                    }
                    androidx.compose.ui.g0 g0VarJ = androidx.compose.foundation.layout.q7.j(aVar4, (Function1) objR07);
                    boolean zM4 = h0VarA0.M(strB) | ((i16 > 256 && h0VarA0.M(heVarA1)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | h0VarA0.t0(r0Var);
                    Object objR08 = h0VarA0.r0();
                    if (zM4 || objR08 == aVar.a()) {
                        objR08 = new Function1() { // from class: androidx.compose.material3.mn
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return po.g0(strB, heVarA1, r0Var, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0VarA0.h0(objR08);
                    }
                    androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarJ, false, (Function1) objR08, 1, null);
                    boolean zM5 = h0VarA0.M(b5Var) | ((i16 > 256 && h0VarA0.M(heVarA1)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256);
                    Object objR09 = h0VarA0.r0();
                    if (zM5 || objR09 == aVar.a()) {
                        objR09 = new j(heVarA1, e5Var, b5Var, 0.0f);
                        h0VarA0.h0(objR09);
                    }
                    androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR09;
                    int i17 = i12 & 14;
                    int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                    androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                    androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarF);
                    Function0<androidx.compose.ui.node.g> function0B3 = aVar3.b();
                    int i18 = ((i17 << 6) & 896) | 6;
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
                    Function2 function2A3 = androidx.compose.material.n.a(aVar3, h0VarA0, f1Var, h0VarA0, z0VarU3);
                    if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                        androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
                    }
                    androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar3.g());
                    function23 = function2;
                    function23.invoke(h0VarA0, Integer.valueOf((i18 >> 6) & 14));
                    h0VarA0.y();
                    h0VarA0.y();
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    heVar2 = heVarA1;
                    j12 = j13;
                    g0Var3 = g0Var5;
                    z11 = z13;
                } else {
                    h0VarA0.E();
                    z11 = z10;
                    g0Var3 = g0Var2;
                    heVar2 = heVarA1;
                    j12 = j11;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.nn
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return po.i0(function23, g0Var3, heVar2, z11, j12, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 3072;
            if ((i10 & 24576) == 0) {
            }
            if ((i11 & 32) != 0) {
            }
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        i13 = i11 & 8;
        if (i13 != 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        if ((i11 & 32) != 0) {
        }
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    private static final boolean b1(je jeVar) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(he heVar, androidx.compose.ui.unit.e eVar, androidx.compose.animation.core.z0 z0Var, androidx.compose.animation.core.z0 z0Var2, androidx.compose.animation.core.z0 z0Var3) {
        heVar.F(eVar);
        heVar.G(z0Var);
        heVar.E(z0Var2);
        heVar.D(z0Var3);
        return Unit.f107790a;
    }

    private static final he c1(je jeVar, Function1 function1) {
        return new he(jeVar, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(boolean z10, he heVar, kotlinx.coroutines.r0 r0Var) {
        if (z10 && heVar.p().invoke(je.Closed).booleanValue()) {
            kotlinx.coroutines.k.f(r0Var, null, null, new h(heVar, null), 3, null);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e0(float f10, he heVar, androidx.compose.runtime.b5 b5Var) {
        return M0(b5Var.d(), f10, heVar.C());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.unit.r f0(he heVar, androidx.compose.ui.unit.e eVar) {
        float fQ = heVar.q();
        return androidx.compose.ui.unit.r.c((((long) (!Float.isNaN(fQ) ? MathKt.L0(fQ) : heVar.z() ? 0 : -eVar.f8(ae.f20246a.d()))) << 32) | (((long) 0) & 4294967295L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(String str, final he heVar, final kotlinx.coroutines.r0 r0Var, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.Q1(k0Var, str);
        if (heVar.z()) {
            androidx.compose.ui.semantics.h0.p(k0Var, null, new Function0() { // from class: androidx.compose.material3.hn
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    po.r(heVar, r0Var);
                    return Boolean.TRUE;
                }
            }, 1, null);
        }
        return Unit.f107790a;
    }

    private static final boolean h0(he heVar, kotlinx.coroutines.r0 r0Var) {
        if (!heVar.p().invoke(je.Closed).booleanValue()) {
            return true;
        }
        kotlinx.coroutines.k.f(r0Var, null, null, new i(heVar, null), 3, null);
        return true;
    }

    public static /* synthetic */ float i() {
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(Function2 function2, androidx.compose.ui.g0 g0Var, he heVar, boolean z10, long j10, Function2 function22, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        b0(function2, g0Var, heVar, z10, j10, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j0(androidx.compose.runtime.e5<Boolean> e5Var) {
        return e5Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(androidx.compose.runtime.e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }

    private static final float l0(androidx.compose.runtime.b5 b5Var) {
        return b5Var.d();
    }

    private static final void m0(androidx.compose.runtime.b5 b5Var, float f10) {
        b5Var.A(f10);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f6  */
    /* JADX WARN: Type inference failed for: r1v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v26 */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void n0(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final boolean z10, @qd.l final Function0<Unit> function0, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m en enVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        androidx.compose.ui.graphics.j5 j5Var2;
        int i16;
        int i17;
        androidx.compose.runtime.h0 h0Var2;
        final en enVar2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29;
        androidx.compose.ui.graphics.j5 j5VarI;
        int i18;
        androidx.compose.ui.g0 g0Var4;
        int i19;
        androidx.compose.foundation.interaction.j jVar3;
        boolean z11;
        boolean z12;
        en enVarA;
        int i20;
        androidx.compose.foundation.interaction.j jVar4;
        int i21;
        en enVar3;
        androidx.compose.ui.g0 g0Var5;
        ?? r12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-583709666);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(function0) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
                }
                i14 = i11 & 16;
                if (i14 != 0) {
                    i12 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function24 = function22;
                        i12 |= h0VarA0.t0(function24) ? 16384 : 8192;
                    }
                    i15 = i11 & 32;
                    if (i15 != 0) {
                        if ((196608 & i10) == 0) {
                            function25 = function23;
                            i12 |= h0VarA0.t0(function25) ? 131072 : 65536;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i11 & 64) == 0) {
                                j5Var2 = j5Var;
                                int i22 = h0VarA0.M(j5Var2) ? 1048576 : 524288;
                                i12 |= i22;
                            } else {
                                j5Var2 = j5Var;
                            }
                            i12 |= i22;
                        } else {
                            j5Var2 = j5Var;
                        }
                        if ((i10 & 12582912) == 0) {
                            i12 |= ((i11 & 128) == 0 && h0VarA0.M(enVar)) ? 8388608 : 4194304;
                        }
                        i16 = i11 & 256;
                        if (i16 != 0) {
                            i12 |= 100663296;
                        } else if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i17 = i12;
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i17 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var6 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                function28 = i14 != 0 ? null : function24;
                                function29 = i15 != 0 ? null : function25;
                                if ((i11 & 64) != 0) {
                                    j5VarI = dx.i(c0.m1.f67479a.h(), h0VarA0, 6);
                                    i18 = i17 & (-3670017);
                                } else {
                                    j5VarI = j5Var2;
                                    i18 = i17;
                                }
                                if ((i11 & 128) != 0) {
                                    i19 = i16;
                                    jVar3 = null;
                                    g0Var4 = g0Var6;
                                    z11 = false;
                                    z12 = true;
                                    enVarA = fn.f22017a.a(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, h0VarA0, 100663296, 255);
                                    h0VarA0 = h0VarA0;
                                    i20 = i18 & (-29360129);
                                } else {
                                    g0Var4 = g0Var6;
                                    i19 = i16;
                                    jVar3 = null;
                                    z11 = false;
                                    z12 = true;
                                    enVarA = enVar;
                                    i20 = i18;
                                }
                                jVar4 = i19 != 0 ? jVar3 : jVar;
                                i21 = i20;
                                enVar3 = enVarA;
                                g0Var5 = g0Var4;
                                r12 = z12;
                            } else {
                                h0VarA0.E();
                                int i23 = (i11 & 64) != 0 ? i17 & (-3670017) : i17;
                                if ((i11 & 128) != 0) {
                                    i23 &= -29360129;
                                }
                                jVar4 = jVar;
                                jVar3 = null;
                                z11 = false;
                                g0Var5 = g0Var2;
                                function28 = function24;
                                function29 = function25;
                                j5VarI = j5Var2;
                                enVar3 = enVar;
                                i21 = i23;
                                r12 = 1;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-583709666, i21, -1, "androidx.compose.material3.NavigationDrawerItem (NavigationDrawer.kt:1077)");
                            }
                            Object objR0 = h0VarA0.r0();
                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new un();
                                h0VarA0.h0(objR0);
                            }
                            androidx.compose.ui.g0 g0VarH = androidx.compose.foundation.layout.u9.h(androidx.compose.foundation.layout.u9.k(androidx.compose.ui.semantics.y.f(g0Var5, z11, (Function1) objR0, r12, jVar3), c0.m1.f67479a.g(), 0.0f, 2, jVar3), 0.0f, r12, jVar3);
                            int i24 = i21 >> 3;
                            en enVar4 = enVar3;
                            androidx.compose.ui.g0 g0Var7 = g0Var5;
                            androidx.compose.ui.graphics.j5 j5Var4 = j5VarI;
                            t10.d(z10, function0, g0VarH, false, j5Var4, enVar3.a(z10, h0VarA0, (i24 & 14) | ((i21 >> 18) & org.objectweb.asm.w.Y1)).getValue().M(), 0L, 0.0f, 0.0f, null, jVar4, androidx.compose.runtime.internal.a0.e(-1173018444, r12, new k(function28, enVar4, z10, function29, function2), h0VarA0, 54), h0VarA0, (i24 & 126) | ((i21 >> 6) & 57344), ((i21 >> 24) & 14) | 48, 968);
                            h0Var2 = h0VarA0;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j5Var3 = j5Var4;
                            jVar2 = jVar4;
                            enVar2 = enVar4;
                            g0Var3 = g0Var7;
                            function26 = function28;
                            function27 = function29;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            enVar2 = enVar;
                            g0Var3 = g0Var2;
                            function26 = function24;
                            function27 = function25;
                            j5Var3 = j5Var2;
                            jVar2 = jVar;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.vn
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return po.p0(function2, z10, function0, g0Var3, function26, function27, j5Var3, enVar2, jVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= n.c.f61245m;
                    function25 = function23;
                    if ((1572864 & i10) == 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    i16 = i11 & 256;
                    if (i16 != 0) {
                    }
                    i17 = i12;
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i17 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function24 = function22;
                i15 = i11 & 32;
                if (i15 != 0) {
                }
                function25 = function23;
                if ((1572864 & i10) == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i16 = i11 & 256;
                if (i16 != 0) {
                }
                i17 = i12;
                if (h0VarA0.r((i12 & 38347923) != 38347922, i17 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 16;
            if (i14 != 0) {
            }
            function24 = function22;
            i15 = i11 & 32;
            if (i15 != 0) {
            }
            function25 = function23;
            if ((1572864 & i10) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i16 = i11 & 256;
            if (i16 != 0) {
            }
            i17 = i12;
            if (h0VarA0.r((i12 & 38347923) != 38347922, i17 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 16;
        if (i14 != 0) {
        }
        function24 = function22;
        i15 = i11 & 32;
        if (i15 != 0) {
        }
        function25 = function23;
        if ((1572864 & i10) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i16 = i11 & 256;
        if (i16 != 0) {
        }
        i17 = i12;
        if (h0VarA0.r((i12 & 38347923) != 38347922, i17 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35993g);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p0(Function2 function2, boolean z10, Function0 function0, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, androidx.compose.ui.graphics.j5 j5Var, en enVar, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        n0(function2, z10, function0, g0Var, function22, function23, j5Var, enVar, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e5  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q0(@qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.graphics.j5 j5Var2;
        long j12;
        long jG;
        int i13;
        float f11;
        androidx.compose.foundation.layout.qa qaVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.ui.graphics.j5 j5Var3;
        final long j13;
        final long j14;
        final float f12;
        final androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        long j15;
        long j16;
        float f13;
        long j17;
        androidx.compose.foundation.layout.qa qaVarK;
        int i14;
        androidx.compose.ui.graphics.j5 j5Var4;
        int i15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1877158612);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                j5Var2 = j5Var;
                i12 |= h0VarA0.M(j5Var2) ? 32 : 16;
            }
            if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
                if ((i11 & 4) == 0) {
                    j12 = j10;
                    int i18 = h0VarA0.U(j12) ? 256 : 128;
                    i12 |= i18;
                } else {
                    j12 = j10;
                }
                i12 |= i18;
            } else {
                j12 = j10;
            }
            if ((i10 & 3072) != 0) {
                jG = j11;
                i12 |= ((i11 & 8) == 0 && h0VarA0.U(jG)) ? 2048 : 1024;
            } else {
                jG = j11;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    f11 = f10;
                    i12 |= h0VarA0.R(f11) ? 16384 : 8192;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        qaVar2 = qaVar;
                        int i19 = h0VarA0.M(qaVar2) ? 131072 : 65536;
                        i12 |= i19;
                    } else {
                        qaVar2 = qaVar;
                    }
                    i12 |= i19;
                } else {
                    qaVar2 = qaVar;
                }
                if ((i11 & 64) == 0) {
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var2 = g0Var;
                        j5Var3 = j5Var2;
                        j13 = j12;
                        j14 = jG;
                        f12 = f11;
                        qaVar3 = qaVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            g0Var3 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            androidx.compose.ui.graphics.j5 j5VarA = i17 != 0 ? androidx.compose.ui.graphics.w4.a() : j5Var2;
                            if ((i11 & 4) != 0) {
                                j15 = ae.f20246a.j(h0VarA0, 6);
                                i12 &= -897;
                            } else {
                                j15 = j12;
                            }
                            if ((i11 & 8) != 0) {
                                jG = r6.g(j15, h0VarA0, (i12 >> 6) & 14);
                                i12 &= -7169;
                            }
                            float fG = i13 != 0 ? ae.f20246a.g() : f11;
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                                j5Var4 = j5VarA;
                                j16 = j15;
                                f13 = fG;
                                j17 = jG;
                                i15 = 1877158612;
                                i14 = 1;
                                qaVarK = ae.f20246a.k(h0VarA0, 6);
                            } else {
                                j16 = j15;
                                f13 = fG;
                                j17 = jG;
                                qaVarK = qaVar2;
                                i14 = 1;
                                j5Var4 = j5VarA;
                                i15 = 1877158612;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            g0Var3 = g0Var;
                            j16 = j12;
                            j17 = jG;
                            f13 = f11;
                            qaVarK = qaVar2;
                            i15 = 1877158612;
                            j5Var4 = j5Var2;
                            i14 = 1;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(i15, i12, -1, "androidx.compose.material3.PermanentDrawerSheet (NavigationDrawer.kt:771)");
                        }
                        final String strB = androidx.compose.material3.internal.m3.b(i0.c.f33545i, h0VarA0, 0);
                        boolean zM = h0VarA0.M(strB);
                        Object objR0 = h0VarA0.r0();
                        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                            objR0 = new Function1() { // from class: androidx.compose.material3.zn
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return po.s(strB, (androidx.compose.ui.semantics.k0) obj);
                                }
                            };
                            h0VarA0.h0(objR0);
                        }
                        int i20 = i12 << 6;
                        h0Var2 = h0VarA0;
                        U(null, qaVarK, androidx.compose.ui.semantics.y.f(g0Var3, false, (Function1) objR0, i14, null), j5Var4, j16, j17, f13, null, function3, h0Var2, ((i12 >> 12) & org.objectweb.asm.w.Y1) | 6 | (i20 & 7168) | (57344 & i20) | (458752 & i20) | (3670016 & i20) | (i20 & 234881024), 128);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var2 = g0Var3;
                        qaVar3 = qaVarK;
                        j5Var3 = j5Var4;
                        j13 = j16;
                        j14 = j17;
                        f12 = f13;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ao
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return po.s0(g0Var2, j5Var3, j13, j14, f12, qaVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 1572864;
                if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            f11 = f10;
            if ((196608 & i10) == 0) {
            }
            if ((i11 & 64) == 0) {
            }
            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        j5Var2 = j5Var;
        if ((i10 & androidx.media3.exoplayer.i5.R0) != 0) {
        }
        if ((i10 & 3072) != 0) {
        }
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        f11 = f10;
        if ((196608 & i10) == 0) {
        }
        if ((i11 & 64) == 0) {
        }
        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    public static /* synthetic */ boolean r(he heVar, kotlinx.coroutines.r0 r0Var) {
        h0(heVar, r0Var);
        return true;
    }

    private static final Unit r0(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.Q1(k0Var, str);
        return Unit.f107790a;
    }

    public static Unit s(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.Q1(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(androidx.compose.ui.g0 g0Var, androidx.compose.ui.graphics.j5 j5Var, long j10, long j11, float f10, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        q0(g0Var, j5Var, j10, j11, f10, qaVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t0(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(89297160);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 == 0) {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            if ((i11 & 4) == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(function22) ? 256 : 128;
            }
            if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
                h0VarA0.E();
                g0Var3 = g0Var2;
            } else {
                g0Var3 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(89297160, i12, -1, "androidx.compose.material3.PermanentNavigationDrawer (NavigationDrawer.kt:561)");
                }
                androidx.compose.ui.g0 g0VarF = androidx.compose.foundation.layout.u9.f(g0Var3, 0.0f, 1, null);
                t.e eVarW = androidx.compose.foundation.layout.t.f10416a.w();
                e.a aVar = androidx.compose.ui.e.f31990a;
                androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(eVarW, aVar.w(), h0VarA0, 0);
                int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarF);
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
                Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarE, h0VarA0, z0VarU);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                    androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
                function2.invoke(h0VarA0, Integer.valueOf(i12 & 14));
                g0.a aVar3 = androidx.compose.ui.g0.O;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, aVar3);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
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
                Function2 function2A2 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU2);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar2.g());
                function22.invoke(h0VarA0, Integer.valueOf((i12 >> 6) & 14));
                h0VarA0.y();
                h0VarA0.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                final androidx.compose.ui.g0 g0Var4 = g0Var3;
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ho
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return po.u0(function2, g0Var4, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i12 |= 48;
        g0Var2 = g0Var;
        if ((i11 & 4) == 0) {
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) == 146, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        t0(function2, g0Var, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static /* synthetic */ boolean v(he heVar, kotlinx.coroutines.r0 r0Var) {
        Q(heVar, r0Var);
        return true;
    }

    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    private static final void v0(final boolean z10, final Function0<Unit> function0, final Function0<Float> function02, final long j10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.g0 g0VarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(2106487387);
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
                androidx.compose.runtime.j0.Q(2106487387, i11, -1, "androidx.compose.material3.Scrim (NavigationDrawer.kt:1284)");
            }
            final String strB = androidx.compose.material3.internal.m3.b(i0.c.f33538b, h0VarA0, 0);
            if (z10) {
                h0VarA0.N(598792893);
                g0.a aVar = androidx.compose.ui.g0.O;
                int i12 = i11 & org.objectweb.asm.w.Y1;
                boolean z11 = i12 == 32;
                Object objR0 = h0VarA0.r0();
                if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new l(function0);
                    h0VarA0.h0(objR0);
                }
                androidx.compose.ui.g0 g0VarE2 = androidx.compose.ui.input.pointer.a1.e(aVar, function0, (PointerInputEventHandler) objR0);
                boolean zM = (i12 == 32) | h0VarA0.M(strB);
                Object objR02 = h0VarA0.r0();
                if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new Function1() { // from class: androidx.compose.material3.io
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return po.w0(strB, function0, (androidx.compose.ui.semantics.k0) obj);
                        }
                    };
                    h0VarA0.h0(objR02);
                }
                g0VarE = androidx.compose.ui.semantics.y.e(g0VarE2, true, (Function1) objR02);
                h0VarA0.J();
            } else {
                h0VarA0.N(599116967);
                h0VarA0.J();
                g0VarE = androidx.compose.ui.g0.O;
            }
            androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.u9.f(androidx.compose.ui.g0.O, 0.0f, 1, null).w3(g0VarE);
            boolean z12 = ((i11 & 7168) == 2048) | ((i11 & 896) == 256);
            Object objR03 = h0VarA0.r0();
            if (z12 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function1() { // from class: androidx.compose.material3.jo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return po.y0(j10, function02, (androidx.compose.ui.graphics.drawscope.f) obj);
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ko
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return po.z0(z10, function0, function02, j10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(String str, final Function0 function0, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        androidx.compose.ui.semantics.h0.W0(k0Var, null, new Function0() { // from class: androidx.compose.material3.gn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                po.z(function0);
                return Boolean.TRUE;
            }
        }, 1, null);
        return Unit.f107790a;
    }

    public static he x(je jeVar, Function1 function1) {
        return new he(jeVar, function1);
    }

    private static final boolean x0(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y0(long j10, Function0 function0, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.drawscope.f.e5(fVar, j10, 0L, 0L, ((Number) function0.invoke()).floatValue(), null, null, 0, org.objectweb.asm.w.f117660e2, null);
        return Unit.f107790a;
    }

    public static boolean z(Function0 function0) {
        function0.invoke();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z0(boolean z10, Function0 function0, Function0 function02, long j10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        v0(z10, function0, function02, j10, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }
}
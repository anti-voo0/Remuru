package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.material3.jb0;
import androidx.compose.material3.qs;
import androidx.compose.runtime.h0;
import androidx.compose.ui.g0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: WideNavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u001au\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001ao\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u009d\u0001\u0010\u001f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0089\u0001\u0010,\u001a\u00020\t2\u0006\u0010!\u001a\u00020\u00132\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0011\u0010#\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\n2\u0013\u0010$\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0006\u0010%\u001a\u00020\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010&\u001a\u00020\u00132\b\b\u0002\u0010(\u001a\u00020'2\b\b\u0002\u0010\u0007\u001a\u00020)2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*H\u0007¢\u0006\u0004\b,\u0010-\u001aÖ\u0001\u0010@\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010.\u001a\u00020\u00132\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u00104\u001a\u00020321\u0010;\u001a-\b\u0001\u0012\u0013\u0012\u001100¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(8\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t09\u0012\u0006\u0012\u0004\u0018\u00010:052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010=\u001a\u00020<2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u001b2\u0013\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\b\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010?\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\nH\u0003¢\u0006\u0004\b@\u0010A\u001a#\u0010E\u001a\u000200*\u00020B2\u0006\u0010C\u001a\u0002002\u0006\u0010D\u001a\u00020\u0013H\u0002¢\u0006\u0004\bE\u0010F\u001a\u001b\u0010G\u001a\u000200*\u00020B2\u0006\u0010C\u001a\u000200H\u0002¢\u0006\u0004\bG\u0010H\u001a=\u0010N\u001a\u00020\t2\u0006\u0010J\u001a\u00020I2\u001c\u0010L\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t09\u0012\u0006\u0012\u0004\u0018\u00010:0K2\u0006\u0010M\u001a\u00020\u0013H\u0003¢\u0006\u0004\bN\u0010O\"\u001a\u0010T\u001a\u00020\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0014\u0010V\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010Q\"\u0014\u0010X\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010Q\"\u0014\u0010Z\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Q\"\u0014\u0010\\\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010Q\"\u0014\u0010^\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010Q\"\u0014\u0010`\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010Q\"\u0014\u0010b\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010Q\"\u0014\u0010d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010Q\"\u0014\u0010f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010Q\"\u0014\u0010h\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010Q\"\u0014\u0010j\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010Q\"\u0014\u0010l\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010Q\"\u0014\u0010n\u001a\u0002008\u0002X\u0082T¢\u0006\u0006\n\u0004\bm\u0010Q\"\u0014\u0010r\u001a\u00020o8\u0002X\u0082T¢\u0006\u0006\n\u0004\bp\u0010q\" \u0010y\u001a\b\u0012\u0004\u0012\u00020t0s8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\" \u0010}\u001a\b\u0012\u0004\u0012\u00020z0s8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b{\u0010v\u001a\u0004\b|\u0010x¨\u0006\u0087\u0001²\u0006\u000e\u0010\u007f\u001a\u00020~8\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0080\u0001\u001a\u00020~8\n@\nX\u008a\u008e\u0002²\u0006\r\u0010\u0081\u0001\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\r\u0010\u0082\u0001\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\r\u0010\u0083\u0001\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\r\u0010\u0084\u0001\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\r\u0010\u0085\u0001\u001a\u0002008\nX\u008a\u0084\u0002²\u0006\u000f\u0010\u0086\u0001\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/rb0;", "state", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material3/ra0;", "colors", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "header", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/foundation/layout/t$n;", "arrangement", "content", "H", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/rb0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/ra0;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/t$n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "", "isModal", "expanded", "L", "(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/ra0;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/t$n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "hideOnCollapse", "collapsedShape", "expandedShape", "Landroidx/compose/ui/unit/i;", "expandedHeaderTopPadding", "Landroidx/compose/material3/cm;", "expandedProperties", "r", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/rb0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/ra0;Lkotlin/jvm/functions/Function2;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/material3/cm;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;III)V", "selected", "onClick", "icon", "label", "railExpanded", "enabled", "Landroidx/compose/material3/yo;", "iconPosition", "Landroidx/compose/material3/xo;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "J", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "isStandaloneModal", "Landroidx/compose/animation/core/c;", "", "Landroidx/compose/animation/core/r;", "predictiveBackProgress", "Landroidx/compose/material3/ws;", "predictiveBackState", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "velocity", "Lkotlin/coroutines/Continuation;", "", "settleToDismiss", "Landroidx/compose/material3/hm;", "railState", "openModalRailMaxWidth", "gesturesEnabled", "s", "(ZZLandroidx/compose/animation/core/c;Landroidx/compose/material3/ws;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/material3/hm;Landroidx/compose/material3/ra0;Landroidx/compose/ui/graphics/j5;FLkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;ZLandroidx/compose/foundation/layout/t$n;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/j3;", "progress", "swipeEdgeMatchesRail", "q0", "(Landroidx/compose/ui/graphics/j3;FZ)F", "r0", "(Landroidx/compose/ui/graphics/j3;F)F", "Landroidx/compose/ui/graphics/h2;", "color", "Lkotlin/Function1;", "onDismissRequest", "visible", "z", "(JLkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/h0;I)V", "a", "F", "u0", "()F", "WNRItemNoLabelIndicatorPadding", "b", "ItemHorizontalPadding", "c", "WNRVerticalPadding", "d", "WNRHeaderPadding", "e", "CollapsedRailWidth", "f", "ExpandedRailMinWidth", "g", "ExpandedRailMaxWidth", "h", "TopIconItemMinHeight", "i", "ItemTopIconIndicatorVerticalPadding", "j", "ItemTopIconIndicatorHorizontalPadding", "k", "ItemStartIconIndicatorVerticalPadding", "l", "PredictiveBackMaxScaleXDistance", "m", "PredictiveBackMaxScaleYDistance", "n", "PredictiveBackPivotFractionY", "", "o", "Ljava/lang/String;", "HeaderLayoutIdTag", "Landroidx/compose/runtime/g6;", "Landroidx/compose/material3/pb0;", "p", "Landroidx/compose/runtime/g6;", "t0", "()Landroidx/compose/runtime/g6;", "LocalWideNavigationRailOverride", "Landroidx/compose/material3/am;", "q", "s0", "LocalModalWideNavigationRailOverride", "", "currentWidth", "actualMaxExpandedWidth", "minWidth", "widthFullRange", "itemVerticalSpacedBy", "itemMinHeight", "alpha", "dismiss", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWideNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/WideNavigationRailKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 11 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 14 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,1263:1\n75#2:1264\n75#2:1277\n75#2:1279\n75#2:1282\n75#2:1290\n1282#3,6:1265\n1282#3,6:1271\n1282#3,6:1284\n1282#3,6:1292\n1282#3,6:1298\n1282#3,6:1304\n1282#3,6:1310\n1282#3,6:1323\n1282#3,6:1330\n1282#3,6:1336\n1282#3,6:1342\n1282#3,6:1348\n113#4:1278\n113#4:1280\n113#4:1281\n113#4:1382\n113#4:1410\n113#4:1411\n1#5:1283\n267#6:1291\n261#6:1329\n57#7:1316\n61#7:1319\n57#7:1364\n60#8:1317\n70#8:1320\n60#8:1365\n85#8:1368\n22#9:1318\n22#9:1321\n22#9:1366\n635#10:1322\n78#11:1354\n111#11,2:1355\n78#11:1357\n111#11,2:1358\n85#12:1360\n85#12:1361\n85#12:1362\n85#12:1363\n85#12:1369\n85#12:1370\n117#12,2:1371\n54#13:1367\n52#14,9:1373\n52#14,9:1383\n52#14,9:1392\n52#14,9:1401\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/WideNavigationRailKt\n*L\n171#1:1264\n223#1:1277\n226#1:1279\n494#1:1282\n990#1:1290\n220#1:1265,6\n221#1:1271,6\n691#1:1284,6\n1001#1:1292,6\n1002#1:1298,6\n1021#1:1304,6\n1042#1:1310,6\n1111#1:1323,6\n1115#1:1330,6\n1116#1:1336,6\n1126#1:1342,6\n1130#1:1348,6\n224#1:1278\n244#1:1280\n472#1:1281\n1139#1:1382\n1158#1:1410\n1159#1:1411\n991#1:1291\n1112#1:1329\n1082#1:1316\n1094#1:1319\n1008#1:1364\n1082#1:1317\n1094#1:1320\n1008#1:1365\n1024#1:1368\n1082#1:1318\n1094#1:1321\n1008#1:1366\n1104#1:1322\n220#1:1354\n220#1:1355,2\n221#1:1357\n221#1:1358,2\n233#1:1360\n238#1:1361\n243#1:1362\n248#1:1363\n1106#1:1369\n1111#1:1370\n1111#1:1371,2\n1024#1:1367\n1136#1:1373,9\n1150#1:1383,9\n1153#1:1392,9\n1156#1:1401,9\n*E\n"})
public final class jb0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f23801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f23802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f23803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f23804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f23805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f23806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f23807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f23808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f23809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f23810j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f23811k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f23812l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f23813m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f23814n = 0.5f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final String f23815o = "header";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<pb0> f23816p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<am> f23817q;

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.WideNavigationRailKt$ModalWideNavigationRailContent$4$1", f = "WideNavigationRail.kt", i = {}, l = {1042}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ float f23819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<Float, Continuation<? super Unit>, Object> f23820c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Float, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f23820c = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23818a;
            if (i10 == 0) {
                ResultKt.n(obj);
                float f10 = this.f23819b;
                Function2<Float, Continuation<? super Unit>, Object> function2 = this.f23820c;
                Float f11 = new Float(f10);
                this.f23818a = 1;
                if (function2.invoke(f11, this) == coroutineSingletons) {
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

        public final Object j(kotlinx.coroutines.r0 r0Var, float f10, Continuation<? super Unit> continuation) {
            a aVar = new a(this.f23820c, continuation);
            aVar.f23819b = f10;
            return aVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(kotlinx.coroutines.r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
            return j(r0Var, f10.floatValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWideNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/WideNavigationRailKt$ModalWideNavigationRailContent$5\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1263:1\n1282#2,6:1264\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/WideNavigationRailKt$ModalWideNavigationRailContent$5\n*L\n1047#1:1264,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f23821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ws f23822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f23823c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f23824d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ra0 f23825e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f23826f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23827g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.qa f23828h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ t.n f23829i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23830j;

        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, ws wsVar, boolean z10, boolean z11, ra0 ra0Var, androidx.compose.ui.graphics.j5 j5Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.foundation.layout.qa qaVar, t.n nVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f23821a = cVar;
            this.f23822b = wsVar;
            this.f23823c = z10;
            this.f23824d = z11;
            this.f23825e = ra0Var;
            this.f23826f = j5Var;
            this.f23827g = function2;
            this.f23828h = qaVar;
            this.f23829i = nVar;
            this.f23830j = function22;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(androidx.compose.animation.core.c cVar, ws wsVar, boolean z10, androidx.compose.ui.graphics.j3 j3Var) {
            float fFloatValue = ((Number) cVar.v()).floatValue();
            if (fFloatValue <= 0.0f) {
                return Unit.f107790a;
            }
            float fQ0 = jb0.q0(j3Var, fFloatValue, wsVar.a());
            j3Var.A(fQ0 == 0.0f ? 1.0f : jb0.r0(j3Var, fFloatValue) / fQ0);
            j3Var.D2(androidx.compose.ui.graphics.t5.a(z10 ? 0.0f : 1.0f, 0.5f));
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
                androidx.compose.runtime.j0.Q(-1043835354, i10, -1, "androidx.compose.material3.ModalWideNavigationRailContent.<anonymous> (WideNavigationRail.kt:1044)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zT0 = h0Var.t0(this.f23821a) | h0Var.M(this.f23822b) | h0Var.P(this.f23823c);
            final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar = this.f23821a;
            final ws wsVar = this.f23822b;
            final boolean z10 = this.f23823c;
            Object objR0 = h0Var.r0();
            if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.kb0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return jb0.b.h(cVar, wsVar, z10, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            jb0.L(androidx.compose.ui.graphics.i3.c(aVar, (Function1) objR0), true, this.f23824d, this.f23825e, this.f23826f, this.f23827g, this.f23828h, this.f23829i, this.f23830j, h0Var, 48);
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

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.WideNavigationRailKt$Scrim$2$1", f = "WideNavigationRail.kt", i = {}, l = {1130}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f23831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> f23832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<Boolean> f23833c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super Continuation<? super Unit>, ? extends Object> function1, androidx.compose.runtime.e5<Boolean> e5Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f23832b = function1;
            this.f23833c = e5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f23832b, this.f23833c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f23831a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (jb0.B(this.f23833c)) {
                    Function1<Continuation<? super Unit>, Object> function1 = this.f23832b;
                    this.f23831a = 1;
                    if (function1.invoke(this) == coroutineSingletons) {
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
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<Boolean> f23834a;

        d(androidx.compose.runtime.e5<Boolean> e5Var) {
            this.f23834a = e5Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(androidx.compose.runtime.e5 e5Var, o0.g gVar) {
            jb0.C(e5Var, true);
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            final androidx.compose.runtime.e5<Boolean> e5Var = this.f23834a;
            Object objO = androidx.compose.foundation.gestures.j5.o(n0Var, null, null, null, new Function1() { // from class: androidx.compose.material3.lb0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return jb0.d.b(e5Var, (o0.g) obj);
                }
            }, continuation, 7, null);
            return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: WideNavigationRail.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWideNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/WideNavigationRailKt$WideNavigationRailLayout$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,1263:1\n1282#2,6:1264\n79#3,6:1270\n86#3,3:1285\n89#3,2:1294\n79#3,6:1307\n86#3,3:1322\n89#3,2:1331\n93#3:1336\n93#3:1340\n347#4,9:1276\n356#4:1296\n347#4,9:1313\n356#4,3:1333\n357#4,2:1338\n4206#5,6:1288\n4206#5,6:1325\n70#6:1297\n67#6,9:1298\n77#6:1337\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/WideNavigationRailKt$WideNavigationRailLayout$1\n*L\n266#1:1264,6\n259#1:1270,6\n259#1:1285,3\n259#1:1294,2\n269#1:1307,6\n269#1:1322,3\n269#1:1331,2\n269#1:1336\n259#1:1340\n259#1:1276,9\n259#1:1296\n269#1:1313,9\n269#1:1333,3\n259#1:1338,2\n259#1:1288,6\n269#1:1325,6\n269#1:1297\n269#1:1298,9\n269#1:1337\n*E\n"})
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.qa f23835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23836b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f23837c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<androidx.compose.ui.unit.i> f23838d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ float f23839e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<androidx.compose.ui.unit.i> f23840f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<androidx.compose.ui.unit.i> f23841g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.c5 f23842h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.c5 f23843i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ t.n f23844j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<androidx.compose.ui.unit.i> f23845k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23846l;

        /* JADX INFO: compiled from: WideNavigationRail.kt */
        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/material3/jb0$e$a", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nWideNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/WideNavigationRailKt$WideNavigationRailLayout$1$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1263:1\n563#2,2:1264\n34#2,6:1266\n565#2:1272\n150#2,3:1273\n34#2,6:1276\n153#2:1282\n70#2,6:1283\n70#2,6:1290\n1#3:1289\n*S KotlinDebug\n*F\n+ 1 WideNavigationRail.kt\nandroidx/compose/material3/WideNavigationRailKt$WideNavigationRailLayout$1$2\n*L\n303#1:1264,2\n303#1:1266,6\n303#1:1272\n319#1:1273,3\n319#1:1276,6\n319#1:1282\n398#1:1283,6\n409#1:1290,6\n*E\n"})
        public static final class a implements androidx.compose.ui.layout.f1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23847a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f23848b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<androidx.compose.ui.unit.i> f23849c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ float f23850d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<androidx.compose.ui.unit.i> f23851e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<androidx.compose.ui.unit.i> f23852f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.c5 f23853g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.c5 f23854h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ t.n f23855i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ androidx.compose.runtime.d9<androidx.compose.ui.unit.i> f23856j;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10, androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var, float f10, androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var2, androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var3, androidx.compose.runtime.c5 c5Var, androidx.compose.runtime.c5 c5Var2, t.n nVar, androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var4) {
                this.f23847a = function2;
                this.f23848b = z10;
                this.f23849c = d9Var;
                this.f23850d = f10;
                this.f23851e = d9Var2;
                this.f23852f = d9Var3;
                this.f23853g = c5Var;
                this.f23854h = c5Var2;
                this.f23855i = nVar;
                this.f23856j = d9Var4;
            }

            public static Unit g(t2.a aVar) {
                return Unit.f107790a;
            }

            private static final Unit h(t2.a aVar) {
                return Unit.f107790a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            public static final Unit i(int i10, androidx.compose.ui.layout.h1 h1Var, Ref.ObjectRef objectRef, List list, t.n nVar, androidx.compose.runtime.d9 d9Var, t2.a aVar) {
                int iF8;
                int iF82 = i10 - h1Var.f8(jb0.f23803c);
                T t10 = objectRef.f108336a;
                if (t10 == 0 || ((androidx.compose.ui.layout.t2) t10).t1() <= 0) {
                    iF8 = 0;
                } else {
                    t2.a.e0(aVar, (androidx.compose.ui.layout.t2) objectRef.f108336a, 0, 0, 0.0f, 4, null);
                    iF8 = h1Var.f8(jb0.f23804d) + ((androidx.compose.ui.layout.t2) objectRef.f108336a).t1();
                }
                if (list != null) {
                    if (!Intrinsics.g(nVar, androidx.compose.foundation.layout.t.f10416a.m())) {
                        iF82 -= iF8;
                    }
                    int[] iArr = new int[list.size()];
                    List list2 = list;
                    int size = list2.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        iArr[i11] = ((androidx.compose.ui.layout.t2) list.get(i11)).t1();
                        if (i11 < list.size() - 1) {
                            iArr[i11] = h1Var.f8(jb0.M(d9Var)) + iArr[i11];
                        }
                    }
                    int[] iArr2 = new int[list.size()];
                    nVar.f(h1Var, iF82, iArr, iArr2);
                    if (nVar.equals(androidx.compose.foundation.layout.t.f10416a.m())) {
                        iF8 = 0;
                    }
                    int size2 = list2.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        t2.a.e0(aVar, (androidx.compose.ui.layout.t2) list.get(i12), 0, iArr2[i12] + iF8, 0.0f, 4, null);
                    }
                }
                return Unit.f107790a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r9v9, types: [T, androidx.compose.ui.layout.t2] */
            @Override // androidx.compose.ui.layout.f1
            public androidx.compose.ui.layout.g1 a(final androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
                int iR;
                int iT1;
                int i10;
                int iF8;
                int I;
                List<? extends androidx.compose.ui.layout.e1> listSubList = list;
                int iO = androidx.compose.ui.unit.c.o(j10);
                int size = listSubList.size();
                int iR2 = androidx.compose.ui.unit.c.r(j10);
                if (androidx.compose.ui.unit.c.r(j10) == 0) {
                    iR2 = h1Var.f8(jb0.f23806f);
                    int iP = androidx.compose.ui.unit.c.p(j10);
                    if (iR2 > iP) {
                        iR2 = iP;
                    }
                    iR = h1Var.f8(jb0.T(this.f23849c));
                    int iP2 = androidx.compose.ui.unit.c.p(j10);
                    if (iR > iP2) {
                        iR = iP2;
                    }
                } else {
                    iR = androidx.compose.ui.unit.c.r(j10);
                }
                if (size < 1) {
                    return androidx.compose.ui.layout.h1.h8(h1Var, iR, iO, null, new nb0(), 4, null);
                }
                long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (this.f23847a != null) {
                    int size2 = listSubList.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        androidx.compose.ui.layout.e1 e1Var = listSubList.get(i11);
                        if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "header")) {
                            objectRef.f108336a = e1Var.Z0(jD);
                            if (size > 1) {
                                listSubList = listSubList.subList(1, size);
                            }
                            size--;
                            iT1 = ((androidx.compose.ui.layout.t2) objectRef.f108336a).t1();
                        }
                    }
                    throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                }
                iT1 = 0;
                ArrayList arrayList = size > 0 ? new ArrayList() : null;
                int iP3 = this.f23848b ? androidx.compose.ui.unit.c.p(jD) : iR;
                if (arrayList != null) {
                    float f10 = this.f23850d;
                    boolean z10 = this.f23848b;
                    androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var = this.f23851e;
                    i10 = iO;
                    ArrayList arrayList2 = new ArrayList(listSubList.size());
                    int size3 = listSubList.size();
                    int i12 = 0;
                    iF8 = 0;
                    while (i12 < size3) {
                        List<? extends androidx.compose.ui.layout.e1> list2 = listSubList;
                        int i13 = -iT1;
                        boolean z11 = z10;
                        androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var2 = d9Var;
                        int i14 = size3;
                        int i15 = i12;
                        float f11 = f10;
                        int i16 = iR2;
                        int i17 = iR;
                        androidx.compose.ui.layout.t2 t2VarZ0 = listSubList.get(i12).Z0(androidx.compose.ui.unit.d.g(androidx.compose.ui.unit.d.r(jD, 0, i13, 1, null), androidx.compose.ui.unit.c.f37204b.b(h1Var.f8(f10), iP3, h1Var.f8(jb0.N(d9Var2)), androidx.compose.ui.unit.c.o(jD))));
                        int iZ = t2VarZ0.Z();
                        if (z11 && iF8 < iZ) {
                            iF8 = h1Var.f8(jb0.f23802b) + iZ;
                        }
                        iT1 = t2VarZ0.t1();
                        arrayList2.add(Boolean.valueOf(arrayList.add(t2VarZ0)));
                        i12 = i15 + 1;
                        listSubList = list2;
                        size3 = i14;
                        z10 = z11;
                        f10 = f11;
                        d9Var = d9Var2;
                        iR2 = i16;
                        iR = i17;
                    }
                } else {
                    i10 = iO;
                    iF8 = 0;
                }
                int i18 = iR2;
                int i19 = iR;
                if (this.f23848b) {
                    androidx.compose.ui.layout.t2 t2Var = (androidx.compose.ui.layout.t2) objectRef.f108336a;
                    int iMax = Math.max(iF8, t2Var != null ? t2Var.w1() : 0);
                    I = i19;
                    if (iMax > I && iMax > i18) {
                        int iMax2 = Math.max(iMax, i18);
                        int iP4 = androidx.compose.ui.unit.c.p(j10);
                        if (iMax2 > iP4) {
                            iMax2 = iP4;
                        }
                        int iF82 = h1Var.f8(jb0.U(this.f23852f));
                        I = iF82 > iMax2 ? iMax2 : iF82;
                        this.f23853g.o(I);
                    }
                } else {
                    I = i19;
                    if (jb0.e0(this.f23853g) > 0) {
                        int iF83 = h1Var.f8(jb0.U(this.f23852f));
                        int iH = this.f23854h.h();
                        if (iH < I) {
                            iH = I;
                        }
                        I = RangesKt.I(iF83, I, iH);
                    }
                }
                int i20 = I;
                jb0.d0(this.f23854h, i20);
                final t.n nVar = this.f23855i;
                final androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var3 = this.f23856j;
                final int i21 = i10;
                final ArrayList arrayList3 = arrayList;
                return androidx.compose.ui.layout.h1.h8(h1Var, i20, i21, null, new Function1() { // from class: androidx.compose.material3.ob0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return jb0.e.a.i(i21, h1Var, objectRef, arrayList3, nVar, d9Var3, (t2.a) obj);
                    }
                }, 4, null);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        e(androidx.compose.foundation.layout.qa qaVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10, androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var, float f10, androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var2, androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var3, androidx.compose.runtime.c5 c5Var, androidx.compose.runtime.c5 c5Var2, t.n nVar, androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var4, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f23835a = qaVar;
            this.f23836b = function2;
            this.f23837c = z10;
            this.f23838d = d9Var;
            this.f23839e = f10;
            this.f23840f = d9Var2;
            this.f23841g = d9Var3;
            this.f23842h = c5Var;
            this.f23843i = c5Var2;
            this.f23844j = nVar;
            this.f23845k = d9Var4;
            this.f23846l = function22;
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
                androidx.compose.runtime.j0.Q(-1489314345, i10, -1, "androidx.compose.material3.WideNavigationRailLayout.<anonymous> (WideNavigationRail.kt:258)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarB = androidx.compose.foundation.selection.c.b(androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.D(androidx.compose.foundation.layout.nb.e(androidx.compose.foundation.layout.u9.d(aVar, 0.0f, 1, null), this.f23835a), 0.0f, jb0.f23807g, 1, null), 0.0f, jb0.f23803c, 0.0f, 0.0f, 13, null));
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new mb0();
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarB, false, (Function1) objR0, 1, null);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23836b;
            a aVar2 = new a(function2, this.f23837c, this.f23838d, this.f23839e, this.f23840f, this.f23841g, this.f23842h, this.f23843i, this.f23844j, this.f23845k);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function22 = this.f23846l;
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarF);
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
            androidx.compose.runtime.q9.o(h0Var, aVar2, aVar3.f());
            androidx.compose.runtime.q9.o(h0Var, z0VarU, aVar3.h());
            Function2<androidx.compose.ui.node.g, Integer, Unit> function2C = aVar3.c();
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2C);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
            if (function2 != null) {
                h0Var.N(1714892004);
                androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(aVar, "header");
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
                int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarB2);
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
                Function2 function2A = androidx.compose.material.n.a(aVar3, h0Var, f1VarK, h0Var, z0VarU2);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A);
                }
                androidx.compose.runtime.q9.o(h0Var, g0VarN2, aVar3.g());
                function2.invoke(h0Var, 0);
                h0Var.y();
                h0Var.J();
            } else {
                h0Var.N(1714982338);
                h0Var.J();
            }
            if (androidx.compose.material.sb.a(function22, h0Var, 0)) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    static {
        c0.s1 s1Var = c0.s1.f67873a;
        float fB = s1Var.b();
        c0.n1 n1Var = c0.n1.f67561a;
        float f10 = 2;
        f23801a = (fB - n1Var.i()) / f10;
        f23802b = 20;
        c0.o1 o1Var = c0.o1.f67612a;
        f23803c = o1Var.g();
        f23804d = n1Var.h();
        f23805e = o1Var.d();
        c0.q1 q1Var = c0.q1.f67724a;
        f23806f = q1Var.d();
        f23807g = q1Var.c();
        f23808h = n1Var.e();
        f23809i = (s1Var.a() - n1Var.i()) / f10;
        f23810j = (s1Var.b() - n1Var.i()) / f10;
        f23811k = (c0.r1.f67799a.a() - n1Var.i()) / f10;
        f23812l = 24;
        f23813m = 48;
        f23816p = androidx.compose.runtime.y0.l(null, new fb0(), 1, null);
        f23817q = androidx.compose.runtime.y0.l(null, new gb0(), 1, null);
    }

    private static final float A(androidx.compose.runtime.d9<Float> d9Var) {
        return d9Var.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B(androidx.compose.runtime.e5<Boolean> e5Var) {
        return e5Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(androidx.compose.runtime.e5<Boolean> e5Var, boolean z10) {
        e5Var.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(String str, final androidx.compose.runtime.e5 e5Var, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.D1(k0Var, str);
        androidx.compose.ui.semantics.h0.W0(k0Var, null, new Function0() { // from class: androidx.compose.material3.db0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                jb0.l(e5Var);
                return Boolean.TRUE;
            }
        }, 1, null);
        return Unit.f107790a;
    }

    private static final boolean E(androidx.compose.runtime.e5 e5Var) {
        C(e5Var, true);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(long j10, androidx.compose.runtime.d9 d9Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.drawscope.f.e5(fVar, j10, 0L, 0L, RangesKt.H(A(d9Var), 0.0f, 1.0f), null, null, 0, org.objectweb.asm.w.f117660e2, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(long j10, Function1 function1, boolean z10, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        z(j10, function1, z10, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0104  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void H(@qd.m androidx.compose.ui.g0 g0Var, @qd.m rb0 rb0Var, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m ra0 ra0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m t.n nVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        androidx.compose.ui.graphics.j5 j5VarJ;
        ra0 ra0VarA;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        androidx.compose.foundation.layout.qa qaVarK;
        t.n nVar2;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.graphics.j5 j5Var2;
        final ra0 ra0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        final androidx.compose.foundation.layout.qa qaVar2;
        final t.n nVar3;
        final rb0 rb0Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        rb0 rb0VarD;
        rb0 rb0Var3;
        t.n nVarY;
        androidx.compose.ui.graphics.j5 j5Var3;
        ra0 ra0Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        androidx.compose.foundation.layout.qa qaVar3;
        int i13;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(164193188);
        int i14 = i11 & 1;
        if (i14 != 0) {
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
            if ((i11 & 2) != 0) {
                i13 = 16;
                i12 |= i13;
            } else {
                if ((i10 & 64) == 0 ? h0VarA0.M(rb0Var) : h0VarA0.t0(rb0Var)) {
                    i13 = 32;
                }
                i12 |= i13;
            }
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                j5VarJ = j5Var;
                int i15 = h0VarA0.M(j5VarJ) ? 256 : 128;
                i12 |= i15;
            } else {
                j5VarJ = j5Var;
            }
            i12 |= i15;
        } else {
            j5VarJ = j5Var;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                ra0VarA = ra0Var;
                int i16 = h0VarA0.M(ra0VarA) ? 2048 : 1024;
                i12 |= i16;
            } else {
                ra0VarA = ra0Var;
            }
            i12 |= i16;
        } else {
            ra0VarA = ra0Var;
        }
        int i17 = i11 & 16;
        if (i17 != 0) {
            i12 |= 24576;
        } else {
            if ((i10 & 24576) == 0) {
                function23 = function2;
                i12 |= h0VarA0.t0(function23) ? 16384 : 8192;
            }
            if ((196608 & i10) != 0) {
                if ((i11 & 32) == 0) {
                    qaVarK = qaVar;
                    int i18 = h0VarA0.M(qaVarK) ? 131072 : 65536;
                    i12 |= i18;
                } else {
                    qaVarK = qaVar;
                }
                i12 |= i18;
            } else {
                qaVarK = qaVar;
            }
            if ((1572864 & i10) != 0) {
                if ((i11 & 64) == 0) {
                    nVar2 = nVar;
                    int i19 = h0VarA0.M(nVar2) ? 1048576 : 524288;
                    i12 |= i19;
                } else {
                    nVar2 = nVar;
                }
                i12 |= i19;
            } else {
                nVar2 = nVar;
            }
            if ((i11 & 128) != 0) {
                if ((i10 & 12582912) == 0) {
                    function24 = function22;
                    i12 |= h0VarA0.t0(function24) ? 8388608 : 4194304;
                }
                if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        g0Var4 = i14 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 2) != 0) {
                            rb0VarD = xb0.d(null, h0VarA0, 0, 1);
                            i12 &= -113;
                        } else {
                            rb0VarD = rb0Var;
                        }
                        if ((i11 & 4) != 0) {
                            j5VarJ = sa0.f27118a.j(h0VarA0, 6);
                            i12 &= -897;
                        }
                        if ((i11 & 8) != 0) {
                            ra0VarA = sa0.f27118a.a(h0VarA0, 6);
                            i12 &= -7169;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        }
                        if ((i11 & 32) != 0) {
                            i12 &= -458753;
                            qaVarK = sa0.f27118a.k(h0VarA0, 6);
                        }
                        if ((i11 & 64) != 0) {
                            sa0.f27118a.getClass();
                            i12 &= -3670017;
                            rb0Var3 = rb0VarD;
                            nVarY = androidx.compose.foundation.layout.t.f10416a.y();
                            j5Var3 = j5VarJ;
                            ra0Var3 = ra0VarA;
                            function26 = function23;
                            qaVar3 = qaVarK;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(164193188, i12, -1, "androidx.compose.material3.WideNavigationRail (WideNavigationRail.kt:169)");
                            }
                            androidx.compose.ui.g0 g0Var5 = g0Var4;
                            ((pb0) h0VarA0.f0(f23816p)).a(new qb0(g0Var5, rb0Var3, j5Var3, ra0Var3, function26, qaVar3, nVarY, function24), h0VarA0, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            h0Var2 = h0VarA0;
                            g0Var3 = g0Var5;
                            rb0Var2 = rb0Var3;
                            j5Var2 = j5Var3;
                            ra0Var2 = ra0Var3;
                            function25 = function26;
                            qaVar2 = qaVar3;
                            nVar3 = nVarY;
                        } else {
                            rb0Var3 = rb0VarD;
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
                        if ((i11 & 64) != 0) {
                            i12 &= -3670017;
                        }
                        rb0Var3 = rb0Var;
                        g0Var4 = g0Var2;
                    }
                    j5Var3 = j5VarJ;
                    ra0Var3 = ra0VarA;
                    function26 = function23;
                    qaVar3 = qaVarK;
                    nVarY = nVar2;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    androidx.compose.ui.g0 g0Var52 = g0Var4;
                    ((pb0) h0VarA0.f0(f23816p)).a(new qb0(g0Var52, rb0Var3, j5Var3, ra0Var3, function26, qaVar3, nVarY, function24), h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    h0Var2 = h0VarA0;
                    g0Var3 = g0Var52;
                    rb0Var2 = rb0Var3;
                    j5Var2 = j5Var3;
                    ra0Var2 = ra0Var3;
                    function25 = function26;
                    qaVar2 = qaVar3;
                    nVar3 = nVarY;
                } else {
                    h0VarA0.E();
                    h0Var2 = h0VarA0;
                    g0Var3 = g0Var2;
                    j5Var2 = j5VarJ;
                    ra0Var2 = ra0VarA;
                    function25 = function23;
                    qaVar2 = qaVarK;
                    nVar3 = nVar2;
                    rb0Var2 = rb0Var;
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.eb0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return jb0.I(g0Var3, rb0Var2, j5Var2, ra0Var2, function25, qaVar2, nVar3, function22, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= 12582912;
            function24 = function22;
            if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        function23 = function2;
        if ((196608 & i10) != 0) {
        }
        if ((1572864 & i10) != 0) {
        }
        if ((i11 & 128) != 0) {
        }
        function24 = function22;
        if (h0VarA0.r((4793491 & i12) != 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(androidx.compose.ui.g0 g0Var, rb0 rb0Var, androidx.compose.ui.graphics.j5 j5Var, ra0 ra0Var, Function2 function2, androidx.compose.foundation.layout.qa qaVar, t.n nVar, Function2 function22, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        H(g0Var, rb0Var, j5Var, ra0Var, function2, qaVar, nVar, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00ff  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void J(final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final boolean z11, @qd.m androidx.compose.ui.g0 g0Var, boolean z12, int i10, @qd.m xo xoVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        boolean z13;
        int i13;
        Function0<Unit> function02;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        boolean z14;
        int iD;
        xo xoVarA;
        int i16;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final boolean z15;
        final int i19;
        final xo xoVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.o7 o7VarC0;
        int i20;
        int i21;
        androidx.compose.foundation.interaction.j jVar3;
        androidx.compose.foundation.interaction.j jVar4;
        int i22;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1894733304);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
            z13 = z10;
        } else {
            z13 = z10;
            if ((i11 & 6) == 0) {
                i13 = (h0VarA0.P(z13) ? 4 : 2) | i11;
            } else {
                i13 = i11;
            }
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i11 & 48) == 0) {
                i13 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                function23 = function2;
                i13 |= h0VarA0.t0(function23) ? 256 : 128;
            }
            if ((i12 & 8) == 0) {
                i13 |= 3072;
            } else {
                if ((i11 & 3072) == 0) {
                    function24 = function22;
                    i13 |= h0VarA0.t0(function24) ? 2048 : 1024;
                }
                if ((i12 & 16) != 0) {
                    i13 |= 24576;
                } else if ((i11 & 24576) == 0) {
                    i13 |= h0VarA0.P(z11) ? 16384 : 8192;
                }
                i14 = i12 & 32;
                if (i14 != 0) {
                    i13 |= n.c.f61245m;
                } else {
                    if ((196608 & i11) == 0) {
                        g0Var2 = g0Var;
                        i13 |= h0VarA0.M(g0Var2) ? 131072 : 65536;
                    }
                    i15 = i12 & 64;
                    if (i15 == 0) {
                        i13 |= 1572864;
                    } else {
                        if ((1572864 & i11) == 0) {
                            z14 = z12;
                            i13 |= h0VarA0.P(z14) ? 1048576 : 524288;
                        }
                        if ((12582912 & i11) == 0) {
                            if ((i12 & 128) == 0) {
                                iD = i10;
                                int i23 = h0VarA0.T(iD) ? 8388608 : 4194304;
                                i13 |= i23;
                            } else {
                                iD = i10;
                            }
                            i13 |= i23;
                        } else {
                            iD = i10;
                        }
                        if ((100663296 & i11) == 0) {
                            if ((i12 & 256) == 0) {
                                xoVarA = xoVar;
                                if (h0VarA0.M(xoVarA)) {
                                    i22 = 67108864;
                                }
                                i13 |= i22;
                            } else {
                                xoVarA = xoVar;
                            }
                            i22 = androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            i13 |= i22;
                        } else {
                            xoVarA = xoVar;
                        }
                        i16 = i12 & 512;
                        if (i16 == 0) {
                            if ((i11 & 805306368) == 0) {
                                i17 = i16;
                                i13 |= h0VarA0.M(jVar) ? 536870912 : 268435456;
                            }
                            i18 = i13;
                            if (h0VarA0.r((i13 & 306783379) == 306783378, i18 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g0Var3 = g0Var2;
                                z15 = z14;
                                i19 = iD;
                                xoVar2 = xoVarA;
                                jVar2 = jVar;
                            } else {
                                h0VarA0.u0();
                                if ((i11 & 1) == 0 || h0VarA0.H()) {
                                    if (i14 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i15 != 0) {
                                        z14 = true;
                                    }
                                    if ((i12 & 128) != 0) {
                                        i20 = i18 & (-29360129);
                                        iD = ta0.f27580a.d(z11);
                                    } else {
                                        i20 = i18;
                                    }
                                    if ((i12 & 256) != 0) {
                                        i20 &= -234881025;
                                        xoVarA = ta0.f27580a.a(h0VarA0, 6);
                                    }
                                    i21 = i20;
                                    if (i17 != 0) {
                                        jVar3 = null;
                                    }
                                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                                    boolean z16 = z14;
                                    int i24 = iD;
                                    xo xoVar3 = xoVarA;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-1894733304, i21, -1, "androidx.compose.material3.WideNavigationRailItem (WideNavigationRail.kt:688)");
                                    }
                                    if (jVar3 != null) {
                                        h0VarA0.N(-1539072909);
                                        Object objR0 = h0VarA0.r0();
                                        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = androidx.compose.foundation.interaction.i.a();
                                            h0VarA0.h0(objR0);
                                        }
                                        h0VarA0.J();
                                        jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                    } else {
                                        h0VarA0.N(227446500);
                                        h0VarA0.J();
                                        jVar4 = jVar3;
                                    }
                                    androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.n1.f67561a.c(), h0VarA0, 6);
                                    c0.s1 s1Var = c0.s1.f67873a;
                                    float fB = s1Var.b();
                                    androidx.compose.ui.text.v4 v4VarE = ma0.e(s1Var.d(), h0VarA0, 6);
                                    c0.r1 r1Var = c0.r1.f67799a;
                                    int i25 = i21 << 3;
                                    h0Var2 = h0VarA0;
                                    sp.t(z13, function02, function23, j5VarI, fB, v4VarE, ma0.e(r1Var.e(), h0VarA0, 6), f23810j, f23809i, s1Var.c(), r1Var.b(), f23811k, f23801a, r1Var.d(), f23802b, xoVar3, g0Var4, z16, function24, i24, jVar4, h0Var2, (i21 & 14) | 918577152 | (i21 & org.objectweb.asm.w.Y1) | (i21 & 896), ((i21 >> 9) & org.objectweb.asm.w.f117652d) | 28086 | (3670016 & i25) | (i25 & 29360128) | ((i21 << 15) & 234881024) | ((i21 << 6) & androidx.media3.common.z.J), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    jVar2 = jVar3;
                                    xoVar2 = xoVar3;
                                    g0Var3 = g0Var4;
                                    z15 = z16;
                                    i19 = i24;
                                } else {
                                    h0VarA0.E();
                                    i21 = (i12 & 128) != 0 ? i18 & (-29360129) : i18;
                                    if ((i12 & 256) != 0) {
                                        i21 &= -234881025;
                                    }
                                }
                                jVar3 = jVar;
                                androidx.compose.ui.g0 g0Var42 = g0Var2;
                                boolean z162 = z14;
                                int i242 = iD;
                                xo xoVar32 = xoVarA;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                if (jVar3 != null) {
                                }
                                androidx.compose.ui.graphics.j5 j5VarI2 = dx.i(c0.n1.f67561a.c(), h0VarA0, 6);
                                c0.s1 s1Var2 = c0.s1.f67873a;
                                float fB2 = s1Var2.b();
                                androidx.compose.ui.text.v4 v4VarE2 = ma0.e(s1Var2.d(), h0VarA0, 6);
                                c0.r1 r1Var2 = c0.r1.f67799a;
                                int i252 = i21 << 3;
                                h0Var2 = h0VarA0;
                                sp.t(z13, function02, function23, j5VarI2, fB2, v4VarE2, ma0.e(r1Var2.e(), h0VarA0, 6), f23810j, f23809i, s1Var2.c(), r1Var2.b(), f23811k, f23801a, r1Var2.d(), f23802b, xoVar32, g0Var42, z162, function24, i242, jVar4, h0Var2, (i21 & 14) | 918577152 | (i21 & org.objectweb.asm.w.Y1) | (i21 & 896), ((i21 >> 9) & org.objectweb.asm.w.f117652d) | 28086 | (3670016 & i252) | (i252 & 29360128) | ((i21 << 15) & 234881024) | ((i21 << 6) & androidx.media3.common.z.J), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                jVar2 = jVar3;
                                xoVar2 = xoVar32;
                                g0Var3 = g0Var42;
                                z15 = z162;
                                i19 = i242;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ua0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return jb0.K(z10, function0, function2, function22, z11, g0Var3, z15, i19, xoVar2, jVar2, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i13 |= 805306368;
                        i17 = i16;
                        i18 = i13;
                        if (h0VarA0.r((i13 & 306783379) == 306783378, i18 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    z14 = z12;
                    if ((12582912 & i11) == 0) {
                    }
                    if ((100663296 & i11) == 0) {
                    }
                    i16 = i12 & 512;
                    if (i16 == 0) {
                    }
                    i17 = i16;
                    i18 = i13;
                    if (h0VarA0.r((i13 & 306783379) == 306783378, i18 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                g0Var2 = g0Var;
                i15 = i12 & 64;
                if (i15 == 0) {
                }
                z14 = z12;
                if ((12582912 & i11) == 0) {
                }
                if ((100663296 & i11) == 0) {
                }
                i16 = i12 & 512;
                if (i16 == 0) {
                }
                i17 = i16;
                i18 = i13;
                if (h0VarA0.r((i13 & 306783379) == 306783378, i18 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function24 = function22;
            if ((i12 & 16) != 0) {
            }
            i14 = i12 & 32;
            if (i14 != 0) {
            }
            g0Var2 = g0Var;
            i15 = i12 & 64;
            if (i15 == 0) {
            }
            z14 = z12;
            if ((12582912 & i11) == 0) {
            }
            if ((100663296 & i11) == 0) {
            }
            i16 = i12 & 512;
            if (i16 == 0) {
            }
            i17 = i16;
            i18 = i13;
            if (h0VarA0.r((i13 & 306783379) == 306783378, i18 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        function23 = function2;
        if ((i12 & 8) == 0) {
        }
        function24 = function22;
        if ((i12 & 16) != 0) {
        }
        i14 = i12 & 32;
        if (i14 != 0) {
        }
        g0Var2 = g0Var;
        i15 = i12 & 64;
        if (i15 == 0) {
        }
        z14 = z12;
        if ((12582912 & i11) == 0) {
        }
        if ((100663296 & i11) == 0) {
        }
        i16 = i12 & 512;
        if (i16 == 0) {
        }
        i17 = i16;
        i18 = i13;
        if (h0VarA0.r((i13 & 306783379) == 306783378, i18 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(boolean z10, Function0 function0, Function2 function2, Function2 function22, boolean z11, androidx.compose.ui.g0 g0Var, boolean z12, int i10, xo xoVar, androidx.compose.foundation.interaction.j jVar, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        J(z10, function0, function2, function22, z11, g0Var, z12, i10, xoVar, jVar, h0Var, androidx.compose.runtime.n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void L(final androidx.compose.ui.g0 g0Var, final boolean z10, final boolean z11, final ra0 ra0Var, final androidx.compose.ui.graphics.j5 j5Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final androidx.compose.foundation.layout.qa qaVar, final t.n nVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        ra0 ra0Var2;
        float fU;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1004308036);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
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
            ra0Var2 = ra0Var;
            i11 |= h0VarA0.M(ra0Var2) ? 2048 : 1024;
        } else {
            ra0Var2 = ra0Var;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.M(j5Var) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function2) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.M(qaVar) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i11 |= h0VarA0.M(nVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= h0VarA0.t0(function22) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if (h0VarA0.r((38347923 & i11) != 38347922, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1004308036, i11, -1, "androidx.compose.material3.WideNavigationRailLayout (WideNavigationRail.kt:218)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = androidx.compose.runtime.b8.b(0);
                h0VarA0.h0(objR0);
            }
            androidx.compose.runtime.c5 c5Var = (androidx.compose.runtime.c5) objR0;
            Object objR02 = h0VarA0.r0();
            if (objR02 == aVar.a()) {
                objR02 = androidx.compose.runtime.b8.b(0);
                h0VarA0.h0(objR02);
            }
            androidx.compose.runtime.c5 c5Var2 = (androidx.compose.runtime.c5) objR02;
            float fU2 = ((androidx.compose.ui.unit.i) h0VarA0.f0(xi.g())).u();
            androidx.compose.ui.unit.i.f37235b.getClass();
            if (androidx.compose.ui.unit.i.l(fU2, androidx.compose.ui.unit.i.f37238e)) {
                h0VarA0.N(-597966102);
                h0VarA0.J();
                fU = 0;
            } else {
                h0VarA0.N(-597931134);
                fU = ((androidx.compose.ui.unit.i) h0VarA0.f0(xi.g())).u();
                h0VarA0.J();
            }
            float f10 = fU;
            androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.DefaultSpatial, h0VarA0, 6);
            androidx.compose.animation.core.z0 z0VarB2 = jm.b(c0.h1.FastSpatial, h0VarA0, 6);
            int i12 = i11;
            t10.c(g0Var, j5Var, !z10 ? ra0Var2.c() : ra0Var2.e(), !z10 ? ra0Var2.d() : ra0Var2.f(), 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(-1489314345, true, new e(qaVar, function2, z11, androidx.compose.animation.core.f.d(!z11 ? f23805e : f23806f, !z10 ? z0VarB : z0VarB2, null, null, h0VarA0, 0, 12), f10, androidx.compose.animation.core.f.d(!z11 ? f23808h : f10, z0VarB, null, null, h0VarA0, 0, 12), androidx.compose.animation.core.f.d(!z11 ? f23805e : f23807g, !z10 ? z0VarB : z0VarB2, null, null, h0VarA0, 0, 12), c5Var2, c5Var, nVar, androidx.compose.animation.core.f.d(!z11 ? c0.o1.f67612a.e() : 0, z0VarB, null, null, h0VarA0, 0, 12), function22), h0VarA0, 54), h0VarA0, (i12 & 14) | 12582912 | ((i12 >> 9) & org.objectweb.asm.w.Y1), org.objectweb.asm.w.Y1);
            h0VarA0 = h0VarA0;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.cb0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return jb0.O(g0Var, z10, z11, ra0Var, j5Var, function2, qaVar, nVar, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float M(androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var) {
        return d9Var.getValue().u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float N(androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var) {
        return d9Var.getValue().u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(androidx.compose.ui.g0 g0Var, boolean z10, boolean z11, ra0 ra0Var, androidx.compose.ui.graphics.j5 j5Var, Function2 function2, androidx.compose.foundation.layout.qa qaVar, t.n nVar, Function2 function22, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        L(g0Var, z10, z11, ra0Var, j5Var, function2, qaVar, nVar, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    private static final int P(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    private static final void Q(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    private static final int R(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    private static final void S(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float T(androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var) {
        return d9Var.getValue().u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float U(androidx.compose.runtime.d9<androidx.compose.ui.unit.i> d9Var) {
        return d9Var.getValue().u();
    }

    public static am b() {
        return bc.f20512a;
    }

    public static final int c0(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    public static final void d0(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    public static final int e0(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    public static pb0 f() {
        return dd.f21420a;
    }

    public static final void f0(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    public static Unit h(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.Q1(k0Var, str);
        return Unit.f107790a;
    }

    public static boolean l(androidx.compose.runtime.e5 e5Var) {
        C(e5Var, true);
        return true;
    }

    private static final am p() {
        return bc.f20512a;
    }

    private static final pb0 q() {
        return dd.f21420a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float q0(androidx.compose.ui.graphics.j3 j3Var, float f10, boolean z10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3Var.e() >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return ((androidx.compose.ui.util.f.r(0.0f, Math.min(j3Var.va(f23812l), fIntBitsToFloat), f10) * (z10 ? 1.0f : -1.0f)) / fIntBitsToFloat) + 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:215:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0110  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(@qd.m androidx.compose.ui.g0 g0Var, @qd.m rb0 rb0Var, boolean z10, @qd.m androidx.compose.ui.graphics.j5 j5Var, @qd.m androidx.compose.ui.graphics.j5 j5Var2, @qd.m ra0 ra0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, float f10, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m t.n nVar, @qd.m cm cmVar, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z11;
        androidx.compose.ui.graphics.j5 j5Var3;
        androidx.compose.ui.graphics.j5 j5Var4;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i15;
        float f11;
        int i16;
        int i17;
        int i18;
        int i19;
        final androidx.compose.foundation.layout.qa qaVar2;
        androidx.compose.runtime.h0 h0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final androidx.compose.ui.g0 g0Var3;
        final float f12;
        final boolean z12;
        final androidx.compose.ui.graphics.j5 j5Var5;
        final androidx.compose.ui.graphics.j5 j5Var6;
        final rb0 rb0Var2;
        final ra0 ra0Var2;
        final t.n nVar2;
        final cm cmVar2;
        androidx.compose.runtime.o7 o7VarC0;
        rb0 rb0VarD;
        androidx.compose.ui.graphics.j5 j5VarF;
        androidx.compose.ui.graphics.j5 j5VarI;
        ra0 ra0VarA;
        androidx.compose.foundation.layout.qa qaVarK;
        t.n nVarY;
        cm cmVarH;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.foundation.layout.qa qaVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        rb0 rb0Var3;
        androidx.compose.ui.graphics.j5 j5Var7;
        float f13;
        t.n nVar3;
        boolean z13;
        androidx.compose.ui.graphics.j5 j5Var8;
        ra0 ra0Var3;
        int i20;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-38559147);
        int i21 = i12 & 1;
        if (i21 != 0) {
            i13 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i13 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i13 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i12 & 2) != 0) {
                i20 = 16;
                i13 |= i20;
            } else {
                if ((i10 & 64) == 0 ? h0VarA0.M(rb0Var) : h0VarA0.t0(rb0Var)) {
                    i20 = 32;
                }
                i13 |= i20;
            }
        }
        int i22 = i12 & 4;
        if (i22 == 0) {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                z11 = z10;
                i13 |= h0VarA0.P(z11) ? 256 : 128;
            }
            if ((i10 & 3072) != 0) {
                if ((i12 & 8) == 0) {
                    j5Var3 = j5Var;
                    int i23 = h0VarA0.M(j5Var3) ? 2048 : 1024;
                    i13 |= i23;
                } else {
                    j5Var3 = j5Var;
                }
                i13 |= i23;
            } else {
                j5Var3 = j5Var;
            }
            if ((i10 & 24576) != 0) {
                if ((i12 & 16) == 0) {
                    j5Var4 = j5Var2;
                    int i24 = h0VarA0.M(j5Var4) ? 16384 : 8192;
                    i13 |= i24;
                } else {
                    j5Var4 = j5Var2;
                }
                i13 |= i24;
            } else {
                j5Var4 = j5Var2;
            }
            if ((i10 & n.c.f61245m) == 0) {
                i13 |= ((i12 & 32) == 0 && h0VarA0.M(ra0Var)) ? 131072 : 65536;
            }
            i14 = i12 & 64;
            if (i14 == 0) {
                i13 |= 1572864;
                function23 = function2;
            } else {
                function23 = function2;
                if ((i10 & 1572864) == 0) {
                    i13 |= h0VarA0.t0(function23) ? 1048576 : 524288;
                }
            }
            i15 = i12 & 128;
            if (i15 == 0) {
                i13 |= 12582912;
                f11 = f10;
            } else {
                f11 = f10;
                if ((i10 & 12582912) == 0) {
                    i13 |= h0VarA0.R(f11) ? 8388608 : 4194304;
                }
            }
            if ((i10 & 100663296) == 0) {
                i13 |= ((i12 & 256) == 0 && h0VarA0.M(qaVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
            }
            if ((i10 & 805306368) == 0) {
                i13 |= ((i12 & 512) == 0 && h0VarA0.M(nVar)) ? 536870912 : 268435456;
            }
            i16 = i12 & 1024;
            if (i16 == 0) {
                i18 = i11 | 6;
                i17 = i16;
            } else if ((i11 & 6) == 0) {
                i17 = i16;
                i18 = i11 | (h0VarA0.M(cmVar) ? 4 : 2);
            } else {
                i17 = i16;
                i18 = i11;
            }
            if ((i12 & 2048) == 0) {
                i18 |= 48;
            } else if ((i11 & 48) == 0) {
                i18 |= h0VarA0.t0(function22) ? 32 : 16;
            }
            i19 = i18;
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 19) != 18, i13 & 1)) {
                h0VarA0.E();
                qaVar2 = qaVar;
                h0Var2 = h0VarA0;
                function24 = function23;
                g0Var3 = g0Var2;
                f12 = f11;
                z12 = z11;
                j5Var5 = j5Var3;
                j5Var6 = j5Var4;
                rb0Var2 = rb0Var;
                ra0Var2 = ra0Var;
                nVar2 = nVar;
                cmVar2 = cmVar;
            } else {
                h0VarA0.u0();
                if ((i10 & 1) == 0 || h0VarA0.H()) {
                    androidx.compose.ui.g0 g0Var5 = i21 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                    if ((i12 & 2) != 0) {
                        rb0VarD = xb0.d(null, h0VarA0, 0, 1);
                        i13 &= -113;
                    } else {
                        rb0VarD = rb0Var;
                    }
                    if (i22 != 0) {
                        z11 = false;
                    }
                    if ((i12 & 8) != 0) {
                        j5VarF = sa0.f27118a.f(h0VarA0, 6);
                        i13 &= -7169;
                    } else {
                        j5VarF = j5Var3;
                    }
                    if ((i12 & 16) != 0) {
                        j5VarI = sa0.f27118a.i(h0VarA0, 6);
                        i13 &= -57345;
                    } else {
                        j5VarI = j5Var4;
                    }
                    if ((i12 & 32) != 0) {
                        ra0VarA = sa0.f27118a.a(h0VarA0, 6);
                        i13 &= -458753;
                    } else {
                        ra0VarA = ra0Var;
                    }
                    if (i14 != 0) {
                        function23 = null;
                    }
                    float f14 = i15 != 0 ? 0 : f11;
                    if ((i12 & 256) != 0) {
                        qaVarK = sa0.f27118a.k(h0VarA0, 6);
                        i13 &= -234881025;
                    } else {
                        qaVarK = qaVar;
                    }
                    if ((i12 & 512) != 0) {
                        sa0.f27118a.getClass();
                        nVarY = androidx.compose.foundation.layout.t.f10416a.y();
                        i13 &= -1879048193;
                    } else {
                        nVarY = nVar;
                    }
                    if (i17 != 0) {
                        g0Var4 = g0Var5;
                        qaVar3 = qaVarK;
                        function25 = function23;
                        rb0Var3 = rb0VarD;
                        j5Var7 = j5VarF;
                        f13 = f14;
                        nVar3 = nVarY;
                        z13 = z11;
                        j5Var8 = j5VarI;
                        ra0Var3 = ra0VarA;
                        cmVarH = sa0.f27118a.h();
                    } else {
                        cmVarH = cmVar;
                        g0Var4 = g0Var5;
                        qaVar3 = qaVarK;
                        function25 = function23;
                        rb0Var3 = rb0VarD;
                        j5Var7 = j5VarF;
                        f13 = f14;
                        nVar3 = nVarY;
                        z13 = z11;
                        j5Var8 = j5VarI;
                        ra0Var3 = ra0VarA;
                    }
                } else {
                    h0VarA0.E();
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                    }
                    if ((i12 & 16) != 0) {
                        i13 &= -57345;
                    }
                    if ((i12 & 32) != 0) {
                        i13 &= -458753;
                    }
                    if ((i12 & 256) != 0) {
                        i13 &= -234881025;
                    }
                    if ((i12 & 512) != 0) {
                        i13 &= -1879048193;
                    }
                    rb0Var3 = rb0Var;
                    ra0Var3 = ra0Var;
                    qaVar3 = qaVar;
                    nVar3 = nVar;
                    cmVarH = cmVar;
                    function25 = function23;
                    g0Var4 = g0Var2;
                    f13 = f11;
                    z13 = z11;
                    j5Var7 = j5Var3;
                    j5Var8 = j5Var4;
                }
                h0VarA0.i0();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-38559147, i13, i19, "androidx.compose.material3.ModalWideNavigationRail (WideNavigationRail.kt:477)");
                }
                ((am) h0VarA0.f0(f23817q)).a(new bm(g0Var4, rb0Var3, z13, j5Var7, j5Var8, ra0Var3, function25, f13, qaVar3, nVar3, cmVarH, function22, null), h0VarA0, 0);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0Var2 = h0VarA0;
                g0Var3 = g0Var4;
                rb0Var2 = rb0Var3;
                z12 = z13;
                j5Var5 = j5Var7;
                j5Var6 = j5Var8;
                ra0Var2 = ra0Var3;
                function24 = function25;
                f12 = f13;
                qaVar2 = qaVar3;
                nVar2 = nVar3;
                cmVar2 = cmVarH;
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.bb0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return jb0.y(g0Var3, rb0Var2, z12, j5Var5, j5Var6, ra0Var2, function24, f12, qaVar2, nVar2, cmVar2, function22, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i13 |= androidx.media3.exoplayer.i5.R0;
        z11 = z10;
        if ((i10 & 3072) != 0) {
        }
        if ((i10 & 24576) != 0) {
        }
        if ((i10 & n.c.f61245m) == 0) {
        }
        i14 = i12 & 64;
        if (i14 == 0) {
        }
        i15 = i12 & 128;
        if (i15 == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        i16 = i12 & 1024;
        if (i16 == 0) {
        }
        if ((i12 & 2048) == 0) {
        }
        i19 = i18;
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (i19 & 19) != 18, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float r0(androidx.compose.ui.graphics.j3 j3Var, float f10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3Var.e() & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (androidx.compose.ui.util.f.r(0.0f, Math.min(j3Var.va(f23813m), fIntBitsToFloat), f10) / fIntBitsToFloat);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void s(final boolean z10, final boolean z11, final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> cVar, final ws wsVar, final Function2<? super Float, ? super Continuation<? super Unit>, ? extends Object> function2, final androidx.compose.ui.g0 g0Var, final hm hmVar, final ra0 ra0Var, final androidx.compose.ui.graphics.j5 j5Var, final float f10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final androidx.compose.foundation.layout.qa qaVar, final boolean z12, final t.n nVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        ra0 ra0Var2;
        int i13;
        androidx.compose.runtime.h0 h0Var2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1593438005);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z11) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i12 |= (i10 & 512) == 0 ? h0VarA0.M(cVar) : h0VarA0.t0(cVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.M(wsVar) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= h0VarA0.t0(function2) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= h0VarA0.M(g0Var) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= h0VarA0.t0(hmVar) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            ra0Var2 = ra0Var;
            i12 |= h0VarA0.M(ra0Var2) ? 8388608 : 4194304;
        } else {
            ra0Var2 = ra0Var;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= h0VarA0.M(j5Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= h0VarA0.R(f10) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (h0VarA0.t0(function22) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= h0VarA0.M(qaVar) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.P(z12) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.M(nVar) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= h0VarA0.t0(function23) ? 16384 : 8192;
        }
        int i14 = i13;
        if (h0VarA0.r(((i12 & 306783379) == 306783378 && (i14 & 9363) == 9362) ? false : true, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1593438005, i12, i14, "androidx.compose.material3.ModalWideNavigationRailContent (WideNavigationRail.kt:988)");
            }
            final boolean z13 = h0VarA0.f0(androidx.compose.ui.platform.o1.u()) == androidx.compose.ui.unit.x.Rtl;
            final String strB = androidx.compose.material3.internal.m3.b(qs.b.f26542n0, h0VarA0, 0);
            long jE = ra0Var2.e();
            long jF = ra0Var2.f();
            androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.layout.u9.d(androidx.compose.foundation.layout.u9.D(g0Var, 0.0f, f10, 1, null), 0.0f, 1, null);
            boolean zM = h0VarA0.M(strB);
            Object objR0 = h0VarA0.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.hb0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return jb0.h(strB, (androidx.compose.ui.semantics.k0) obj);
                    }
                };
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarF = androidx.compose.ui.semantics.y.f(g0VarD, false, (Function1) objR0, 1, null);
            boolean zT0 = ((i12 & 896) == 256 || ((i12 & 512) != 0 && h0VarA0.t0(cVar))) | h0VarA0.t0(hmVar) | ((i12 & 7168) == 2048) | h0VarA0.P(z13);
            Object objR02 = h0VarA0.r0();
            if (zT0 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                objR02 = new Function1() { // from class: androidx.compose.material3.ib0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return jb0.u(cVar, hmVar, wsVar, z13, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0VarA0.h0(objR02);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.graphics.i3.c(g0VarF, (Function1) objR02);
            androidx.compose.material3.internal.a0<yb0> a0VarQ = hmVar.q();
            androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Horizontal;
            boolean zP = ((i12 & org.objectweb.asm.w.Y1) == 32) | h0VarA0.P(z13) | h0VarA0.t0(hmVar);
            Object objR03 = h0VarA0.r0();
            if (zP || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                objR03 = new Function2() { // from class: androidx.compose.material3.va0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return jb0.v(z11, z13, hmVar, (androidx.compose.ui.unit.v) obj, (androidx.compose.ui.unit.c) obj2);
                    }
                };
                h0VarA0.h0(objR03);
            }
            androidx.compose.ui.g0 g0VarH = androidx.compose.material3.internal.s.h(g0VarC, a0VarQ, u3Var, (Function2) objR03);
            androidx.compose.foundation.gestures.x2 x2VarA = hmVar.q().A();
            boolean zH = hmVar.q().H();
            boolean zT02 = h0VarA0.t0(function2);
            Object objR04 = h0VarA0.r0();
            if (zT02 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                objR04 = new a(function2, null);
                h0VarA0.h0(objR04);
            }
            h0Var2 = h0VarA0;
            t10.c(androidx.compose.foundation.gestures.u2.g(g0VarH, x2VarA, u3Var, z12, null, zH, null, (Function3) objR04, false, 168, null), j5Var, jE, jF, 0.0f, 0.0f, null, androidx.compose.runtime.internal.a0.e(-1043835354, true, new b(cVar, wsVar, z13, z10, ra0Var2, j5Var, function22, qaVar, nVar, function23), h0Var2, 54), h0Var2, ((i12 >> 21) & org.objectweb.asm.w.Y1) | 12582912, org.objectweb.asm.w.Y1);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.wa0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return jb0.x(z10, z11, cVar, wsVar, function2, g0Var, hmVar, ra0Var, j5Var, f10, function22, qaVar, z12, nVar, function23, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @qd.l
    public static final androidx.compose.runtime.g6<am> s0() {
        return f23817q;
    }

    private static final Unit t(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.Q1(k0Var, str);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<pb0> t0() {
        return f23816p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(androidx.compose.animation.core.c cVar, hm hmVar, ws wsVar, boolean z10, androidx.compose.ui.graphics.j3 j3Var) {
        float fFloatValue = ((Number) cVar.v()).floatValue();
        if (fFloatValue <= 0.0f) {
            return Unit.f107790a;
        }
        float fS = hmVar.s();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3Var.e() >> 32));
        if (!Float.isNaN(fS) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
            j3Var.A(q0(j3Var, fFloatValue, wsVar.a()));
            j3Var.D(r0(j3Var, fFloatValue));
            j3Var.D2(androidx.compose.ui.graphics.t5.a(z10 ? 1.0f : 0.0f, 0.5f));
        }
        return Unit.f107790a;
    }

    public static final float u0() {
        return f23801a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair v(boolean z10, boolean z11, hm hmVar, androidx.compose.ui.unit.v vVar, androidx.compose.ui.unit.c cVar) {
        final float fQ = (int) (vVar.q() >> 32);
        final float f10 = 0.0f;
        if (!z10) {
            fQ = 0.0f;
        } else if (!z11) {
            fQ = -fQ;
        }
        return new Pair(androidx.compose.material3.internal.s.a(new Function1() { // from class: androidx.compose.material3.ab0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return jb0.w(fQ, 0.0f, (androidx.compose.material3.internal.a2) obj);
            }
        }), hmVar.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(float f10, float f11, androidx.compose.material3.internal.a2 a2Var) {
        a2Var.a(yb0.Collapsed, f10);
        a2Var.a(yb0.Expanded, f11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(boolean z10, boolean z11, androidx.compose.animation.core.c cVar, ws wsVar, Function2 function2, androidx.compose.ui.g0 g0Var, hm hmVar, ra0 ra0Var, androidx.compose.ui.graphics.j5 j5Var, float f10, Function2 function22, androidx.compose.foundation.layout.qa qaVar, boolean z12, t.n nVar, Function2 function23, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        s(z10, z11, cVar, wsVar, function2, g0Var, hmVar, ra0Var, j5Var, f10, function22, qaVar, z12, nVar, function23, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(androidx.compose.ui.g0 g0Var, rb0 rb0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.graphics.j5 j5Var2, ra0 ra0Var, Function2 function2, float f10, androidx.compose.foundation.layout.qa qaVar, t.n nVar, cm cmVar, Function2 function22, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        r(g0Var, rb0Var, z10, j5Var, j5Var2, ra0Var, function2, f10, qaVar, nVar, cmVar, function22, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final void z(final long j10, final Function1<? super Continuation<? super Unit>, ? extends Object> function1, final boolean z10, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.ui.g0 g0VarE;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(144695261);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function1) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.P(z10) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(144695261, i11, -1, "androidx.compose.material3.Scrim (WideNavigationRail.kt:1102)");
            }
            if (j10 != 16) {
                h0VarA0.N(-1530482291);
                int i12 = i11;
                boolean z11 = true;
                final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, jm.b(c0.h1.DefaultEffects, h0VarA0, 6), 0.0f, null, null, h0VarA0, 0, 28);
                Object objR0 = h0VarA0.r0();
                h0.a aVar = androidx.compose.runtime.h0.f30440a;
                if (objR0 == aVar.a()) {
                    objR0 = androidx.compose.runtime.y8.g(Boolean.FALSE, null, 2, null);
                    h0VarA0.h0(objR0);
                }
                final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
                final String strB = androidx.compose.material3.internal.m3.b(qs.b.f26540m0, h0VarA0, 0);
                if (z10) {
                    h0VarA0.N(-1530047423);
                    g0.a aVar2 = androidx.compose.ui.g0.O;
                    Object objR02 = h0VarA0.r0();
                    if (objR02 == aVar.a()) {
                        objR02 = new d(e5Var);
                        h0VarA0.h0(objR02);
                    }
                    androidx.compose.ui.g0 g0VarE2 = androidx.compose.ui.input.pointer.a1.e(aVar2, function1, (PointerInputEventHandler) objR02);
                    boolean zM = h0VarA0.M(strB);
                    Object objR03 = h0VarA0.r0();
                    if (zM || objR03 == aVar.a()) {
                        objR03 = new Function1() { // from class: androidx.compose.material3.xa0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return jb0.D(strB, e5Var, (androidx.compose.ui.semantics.k0) obj);
                            }
                        };
                        h0VarA0.h0(objR03);
                    }
                    g0VarE = androidx.compose.ui.semantics.y.e(g0VarE2, true, (Function1) objR03);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(-1529667363);
                    h0VarA0.J();
                    g0VarE = androidx.compose.ui.g0.O;
                }
                androidx.compose.ui.g0 g0VarW3 = androidx.compose.foundation.layout.u9.f(androidx.compose.ui.g0.O, 0.0f, 1, null).w3(g0VarE);
                if ((i12 & 14) != 4) {
                    z11 = false;
                }
                boolean zM2 = h0VarA0.M(d9VarF) | z11;
                Object objR04 = h0VarA0.r0();
                if (zM2 || objR04 == aVar.a()) {
                    objR04 = new Function1() { // from class: androidx.compose.material3.ya0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return jb0.F(j10, d9VarF, (androidx.compose.ui.graphics.drawscope.f) obj);
                        }
                    };
                    h0VarA0.h0(objR04);
                }
                androidx.compose.foundation.q1.e(g0VarW3, (Function1) objR04, h0VarA0, 0);
                Boolean boolValueOf = Boolean.valueOf(B(e5Var));
                boolean zT0 = h0VarA0.t0(function1);
                Object objR05 = h0VarA0.r0();
                if (zT0 || objR05 == aVar.a()) {
                    objR05 = new c(function1, e5Var, null);
                    h0VarA0.h0(objR05);
                }
                androidx.compose.runtime.y1.i(boolValueOf, (Function2) objR05, h0VarA0, 0);
                h0VarA0.J();
            } else {
                h0VarA0.N(-1529413659);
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.za0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return jb0.G(j10, function1, z10, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
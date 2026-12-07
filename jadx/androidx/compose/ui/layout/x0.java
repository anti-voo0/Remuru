package androidx.compose.ui.layout;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.j7;
import androidx.compose.runtime.p7;
import androidx.compose.runtime.s5;
import androidx.compose.runtime.snapshots.m;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.v5;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.m3;
import androidx.compose.ui.layout.o3;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.node.r2;
import androidx.compose.ui.platform.w4;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SubcomposeLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0003ck`B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J<\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\u0004\u0018\u00010\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001f\u001a\u00020\u000e*\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020\u000e*\u00020\u0002H\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010%J(\u0010.\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\u000e\b\u0004\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0082\b¢\u0006\u0004\b.\u0010/J4\u00100\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b0\u00101J\u001b\u00103\u001a\u00020\u000e*\u00020\u00132\u0006\u00102\u001a\u00020\u000bH\u0002¢\u0006\u0004\b3\u00104J\u0013\u00105\u001a\u00020\u000e*\u00020\u0013H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b7\u00108J\u0019\u0010:\u001a\u0002092\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b<\u0010=J)\u0010A\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020\u00192\u0006\u0010?\u001a\u00020\u00192\b\b\u0002\u0010@\u001a\u00020\u0019H\u0002¢\u0006\u0004\bA\u0010BJ$\u0010D\u001a\u00028\u0000\"\u0004\b\u0000\u0010&2\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0082\b¢\u0006\u0004\bD\u0010EJ\u001b\u0010G\u001a\u00020\u000e*\u00020\u00132\u0006\u0010F\u001a\u00020\u000bH\u0002¢\u0006\u0004\bG\u00104J2\u0010I\u001a\b\u0012\u0004\u0012\u00020H0\u00172\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000fH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u000eH\u0016¢\u0006\u0004\bK\u0010%J\u000f\u0010L\u001a\u00020\u000eH\u0016¢\u0006\u0004\bL\u0010%J\u000f\u0010M\u001a\u00020\u000eH\u0016¢\u0006\u0004\bM\u0010%J0\u0010N\u001a\b\u0012\u0004\u0012\u00020H0\u00172\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f¢\u0006\u0004\bN\u0010JJ\u0015\u0010P\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020\u0019¢\u0006\u0004\bP\u0010QJ\r\u0010R\u001a\u00020\u000e¢\u0006\u0004\bR\u0010%J,\u0010X\u001a\u00020W2\u001d\u0010C\u001a\u0019\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020+0S¢\u0006\u0002\bV¢\u0006\u0004\bX\u0010YJ*\u0010Z\u001a\u0002092\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f¢\u0006\u0004\bZ\u0010[J*\u0010]\u001a\u00020\\2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f¢\u0006\u0004\b]\u0010^J\r\u0010_\u001a\u00020\u000e¢\u0006\u0004\b_\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR$\u0010i\u001a\u0004\u0018\u00010b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR*\u0010\u0005\u001a\u00020\u00042\u0006\u0010j\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u0016\u0010s\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010t\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010rR \u0010x\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00130u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010wR\"\u0010z\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020u8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010wR\u0018\u0010~\u001a\u00060{R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010}R\u001a\u0010\u0081\u0001\u001a\u00060\u007fR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bL\u0010\u0080\u0001R$\u0010\u0083\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020u8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010wR\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R$\u0010\u0089\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u0002090u8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010wR \u0010\u008d\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u008f\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010rR\u0018\u0010\u0091\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0090\u0001\u0010rR\u0018\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002X\u0082D¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u001d8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\br\u0010\u0096\u0001¨\u0006\u0098\u0001"}, d2 = {"Landroidx/compose/ui/layout/x0;", "Landroidx/compose/runtime/c0;", "Landroidx/compose/ui/node/l0;", "root", "Landroidx/compose/ui/layout/o3;", "slotReusePolicy", "<init>", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/o3;)V", "node", "", "slotId", "", "pausable", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "Z", "(Landroidx/compose/ui/node/l0;Ljava/lang/Object;ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/x0$b;", "nodeState", "Y", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/x0$b;Z)V", "", "foldedChildren", "", "index", "J", "(Ljava/util/List;I)Ljava/lang/Object;", "Landroidx/compose/ui/node/x1;", "executor", "B", "(Landroidx/compose/ui/layout/x0$b;Landroidx/compose/ui/node/x1;)V", "deactivate", "N", "(Z)V", "C", "()V", "T", "(Landroidx/compose/ui/node/l0;)V", "a0", "(Ljava/lang/Object;)Landroidx/compose/ui/node/l0;", "F", "Landroidx/compose/ui/layout/g1;", "result", "placeChildrenBlock", "y", "(Landroidx/compose/ui/layout/g1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/layout/g1;", "R", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Z)V", "forceDeactivate", "U", "(Landroidx/compose/ui/layout/x0$b;Z)V", "w", "(Landroidx/compose/ui/layout/x0$b;)V", "E", "(Ljava/lang/Object;)V", "Landroidx/compose/ui/layout/m3$b;", "A", "(Ljava/lang/Object;)Landroidx/compose/ui/layout/m3$b;", "z", "(I)Landroidx/compose/ui/node/l0;", "from", "to", "count", "O", "(III)V", "block", "L", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "shouldComplete", "t", "Landroidx/compose/ui/layout/e1;", "v", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "q", "i", "e", "X", "startIndex", "D", "(I)V", "M", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/n3;", "Landroidx/compose/ui/unit/c;", "Lkotlin/ExtensionFunctionType;", "Landroidx/compose/ui/layout/f1;", "x", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/f1;", "Q", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/m3$b;", "Landroidx/compose/ui/layout/m3$a;", "S", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/m3$a;", "G", "a", "Landroidx/compose/ui/node/l0;", "Landroidx/compose/runtime/m0;", "b", "Landroidx/compose/runtime/m0;", "H", "()Landroidx/compose/runtime/m0;", "V", "(Landroidx/compose/runtime/m0;)V", "compositionContext", "value", "c", "Landroidx/compose/ui/layout/o3;", "K", "()Landroidx/compose/ui/layout/o3;", "W", "(Landroidx/compose/ui/layout/o3;)V", "d", "I", "currentIndex", "currentApproachIndex", "Landroidx/collection/r2;", "f", "Landroidx/collection/r2;", "nodeToNodeState", "g", "slotIdToNode", "Landroidx/compose/ui/layout/x0$c;", "h", "Landroidx/compose/ui/layout/x0$c;", "scope", "Landroidx/compose/ui/layout/x0$a;", "Landroidx/compose/ui/layout/x0$a;", "approachMeasureScope", "j", "precomposeMap", "Landroidx/compose/ui/layout/o3$a;", "k", "Landroidx/compose/ui/layout/o3$a;", "reusableSlotIdsSet", "l", "approachPrecomposeSlotHandleMap", "Landroidx/compose/runtime/collection/d;", "m", "Landroidx/compose/runtime/collection/d;", "slotIdsOfCompositionsNeededInApproach", "n", "reusableCount", "o", "precomposedCount", "", "p", "Ljava/lang/String;", "NoIntrinsicsMessage", "()Landroidx/compose/ui/node/x1;", "outOfFrameExecutor", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 7 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 8 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 9 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 10 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1577:1\n1283#1:1606\n1283#1:1617\n1283#1:1730\n1283#1:1735\n1283#1:1749\n1107#2:1578\n1085#2,2:1579\n57#3,4:1581\n66#3,4:1586\n103#3,4:1591\n103#3,4:1597\n103#3,4:1658\n103#3,4:1662\n103#3,4:1666\n57#3,4:1698\n57#3,4:1702\n103#3,4:1755\n683#4:1585\n683#4:1595\n842#4:1671\n844#4,4:1685\n848#4:1695\n683#4:1696\n1#5:1590\n1#5:1596\n1#5:1670\n1#5:1697\n1#5:1759\n614#6,5:1601\n620#6:1611\n614#6,5:1612\n620#6:1622\n614#6,7:1623\n614#6,5:1744\n620#6:1754\n1227#7,4:1607\n1227#7,4:1618\n1227#7,2:1630\n1229#7,2:1656\n1227#7,4:1731\n1227#7,4:1736\n1227#7,4:1740\n1227#7,4:1750\n372#8,3:1632\n329#8,6:1635\n339#8,3:1642\n342#8,9:1646\n375#8:1655\n329#8,6:1672\n339#8,3:1679\n342#8,2:1683\n345#8,6:1689\n372#8,3:1706\n329#8,6:1709\n339#8,3:1716\n342#8,9:1720\n375#8:1729\n1399#9:1641\n1270#9:1645\n1399#9:1678\n1270#9:1682\n1399#9:1715\n1270#9:1719\n35#10,5:1760\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n*L\n671#1:1606\n766#1:1617\n1275#1:1730\n1279#1:1735\n1289#1:1749\n557#1:1578\n557#1:1579,2\n586#1:1581,4\n603#1:1586,4\n614#1:1591,4\n667#1:1597,4\n850#1:1658,4\n856#1:1662,4\n860#1:1666,4\n1097#1:1698,4\n1099#1:1702,4\n1412#1:1755,4\n596#1:1585\n641#1:1595\n975#1:1671\n975#1:1685,4\n975#1:1695\n1028#1:1696\n596#1:1590\n641#1:1596\n1028#1:1697\n670#1:1601,5\n670#1:1611\n750#1:1612,5\n750#1:1622\n809#1:1623,7\n1288#1:1744,5\n1288#1:1754\n671#1:1607,4\n766#1:1618,4\n834#1:1630,2\n834#1:1656,2\n1275#1:1731,4\n1279#1:1736,4\n1283#1:1740,4\n1289#1:1750,4\n835#1:1632,3\n835#1:1635,6\n835#1:1642,3\n835#1:1646,9\n835#1:1655\n975#1:1672,6\n975#1:1679,3\n975#1:1683,2\n975#1:1689,6\n1257#1:1706,3\n1257#1:1709,6\n1257#1:1716,3\n1257#1:1720,9\n1257#1:1729\n835#1:1641\n835#1:1645\n975#1:1678\n975#1:1682\n1257#1:1715\n1257#1:1719\n1469#1:1760,5\n*E\n"})
public final class x0 implements androidx.compose.runtime.c0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f34339q = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.l0 f34340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.m0 f34341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private o3 f34342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f34343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f34344e;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f34353n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f34354o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<androidx.compose.ui.node.l0, b> f34345f = androidx.collection.i3.u();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, androidx.compose.ui.node.l0> f34346g = androidx.collection.i3.u();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final c f34347h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final a f34348i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, androidx.compose.ui.node.l0> f34349j = androidx.collection.i3.u();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final o3.a f34350k = new o3.a(null, 1, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, m3.b> f34351l = androidx.collection.i3.u();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<Object> f34352m = new androidx.compose.runtime.collection.d<>(new Object[16], 0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final String f34355p = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJM\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u00122\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u0015¢\u0006\u0002\b\u0017H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJh\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u00122\u0019\u0010\u001d\u001a\u0015\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\b\u0018\u00010\u0015¢\u0006\u0002\b\u00172\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u0015¢\u0006\u0002\b\u0017H\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0014\u0010\"\u001a\u00020!*\u00020 H\u0097\u0001¢\u0006\u0004\b\"\u0010#J\u0014\u0010%\u001a\u00020!*\u00020$H\u0097\u0001¢\u0006\u0004\b%\u0010&J\u0014\u0010'\u001a\u00020\u000f*\u00020 H\u0097\u0001¢\u0006\u0004\b'\u0010(J\u0014\u0010)\u001a\u00020\u000f*\u00020$H\u0097\u0001¢\u0006\u0004\b)\u0010*J\u0014\u0010+\u001a\u00020 *\u00020\u000fH\u0097\u0001¢\u0006\u0004\b+\u0010,J\u0014\u0010-\u001a\u00020 *\u00020!H\u0097\u0001¢\u0006\u0004\b-\u0010#J\u0014\u0010.\u001a\u00020 *\u00020$H\u0097\u0001¢\u0006\u0004\b.\u0010&J\u0014\u0010/\u001a\u00020$*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b/\u00100J\u0014\u00101\u001a\u00020$*\u00020!H\u0097\u0001¢\u0006\u0004\b1\u00102J\u0014\u00103\u001a\u00020$*\u00020 H\u0097\u0001¢\u0006\u0004\b3\u00102J\u0014\u00106\u001a\u000205*\u000204H\u0097\u0001¢\u0006\u0004\b6\u00107J\u0014\u0010:\u001a\u000209*\u000208H\u0097\u0001¢\u0006\u0004\b:\u0010;J\u0014\u0010<\u001a\u000208*\u000209H\u0097\u0001¢\u0006\u0004\b<\u0010;R\u0014\u0010@\u001a\u00020=8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020!8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020!8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bH\u0010F¨\u0006J"}, d2 = {"Landroidx/compose/ui/layout/x0$a;", "Landroidx/compose/ui/layout/n3;", "Landroidx/compose/ui/layout/h1;", "<init>", "(Landroidx/compose/ui/layout/x0;)V", "", "slotId", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "", "Landroidx/compose/ui/layout/e1;", "w6", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "", "width", "height", "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/t2$a;", "Lkotlin/ExtensionFunctionType;", "placementBlock", "Landroidx/compose/ui/layout/g1;", "k9", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/f3;", "rulers", "Ma", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/unit/i;", "", "va", "(F)F", "Landroidx/compose/ui/unit/a0;", "s8", "(J)F", "f8", "(F)I", "Ha", "(J)I", "I4", "(I)F", "K4", "H", "F1", "(I)J", "I1", "(F)J", "i0", "Landroidx/compose/ui/unit/l;", "Lo0/j;", "U4", "(Landroidx/compose/ui/unit/l;)Lo0/j;", "Landroidx/compose/ui/unit/m;", "Lo0/n;", "E5", "(J)J", "O0", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "", "M7", "()Z", "isLookingAhead", "a", "()F", "density", "s0", "fontScale", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a implements n3, h1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ c f34356a;

        public a() {
            this.f34356a = x0.this.f34347h;
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public long E5(long j10) {
            return this.f34356a.E5(j10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public long F1(int i10) {
            return this.f34356a.F1(i10);
        }

        @Override // androidx.compose.ui.unit.o
        @a9
        public float H(long j10) {
            return this.f34356a.H(j10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public int Ha(long j10) {
            return this.f34356a.Ha(j10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public long I1(float f10) {
            return this.f34356a.I1(f10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public float I4(int i10) {
            return this.f34356a.I4(i10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public float K4(float f10) {
            return f10 / this.f34356a.a();
        }

        @Override // androidx.compose.ui.layout.b0
        public boolean M7() {
            return this.f34356a.M7();
        }

        @Override // androidx.compose.ui.layout.h1
        @qd.l
        public g1 Ma(int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.m Function1<? super f3, Unit> function1, @qd.l Function1<? super t2.a, Unit> function12) {
            return this.f34356a.Ma(i10, i11, map, function1, function12);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public long O0(long j10) {
            return this.f34356a.O0(j10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        @qd.l
        public o0.j U4(@qd.l androidx.compose.ui.unit.l lVar) {
            return this.f34356a.U4(lVar);
        }

        @Override // androidx.compose.ui.unit.e
        public float a() {
            return this.f34356a.a();
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public int f8(float f10) {
            return this.f34356a.f8(f10);
        }

        @Override // androidx.compose.ui.layout.b0
        @qd.l
        public androidx.compose.ui.unit.x getLayoutDirection() {
            return this.f34356a.getLayoutDirection();
        }

        @Override // androidx.compose.ui.unit.o
        @a9
        public long i0(float f10) {
            return this.f34356a.i0(f10);
        }

        @Override // androidx.compose.ui.layout.h1
        @qd.l
        public g1 k9(int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.l Function1<? super t2.a, Unit> function1) {
            return this.f34356a.Ma(i10, i11, map, null, function1);
        }

        @Override // androidx.compose.ui.unit.o
        public float s0() {
            return this.f34356a.s0();
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public float s8(long j10) {
            return this.f34356a.s8(j10);
        }

        @Override // androidx.compose.ui.unit.e
        @a9
        public float va(float f10) {
            return this.f34356a.a() * f10;
        }

        @Override // androidx.compose.ui.layout.n3
        @qd.l
        public List<e1> w6(@qd.m Object obj, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) x0.this.f34346g.p(obj);
            return (l0Var == null || x0.this.f34340a.e0().indexOf(l0Var) >= x0.this.f34343d) ? x0.this.v(obj, function2) : l0Var.V();
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\f\u0010\rJg\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\u00112\u0019\u0010\u0017\u001a\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00162\u0017\u0010\u0019\u001a\u0013\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0002\b\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010+\u001a\u00020%8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b\u001e\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020%8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Landroidx/compose/ui/layout/x0$c;", "Landroidx/compose/ui/layout/n3;", "<init>", "(Landroidx/compose/ui/layout/x0;)V", "", "slotId", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "", "Landroidx/compose/ui/layout/e1;", "w6", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "", "width", "height", "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/t2$a;", "placementBlock", "Landroidx/compose/ui/layout/g1;", "Ma", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/unit/x;", "a", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "w", "(Landroidx/compose/ui/unit/x;)V", "layoutDirection", "", "b", "F", "()F", "i", "(F)V", "density", "c", "s0", "o", "fontScale", "", "M7", "()Z", "isLookingAhead", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope\n+ 2 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,1577:1\n394#2:1578\n395#2,2:1581\n398#2:1584\n57#3,2:1579\n60#3:1583\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$Scope\n*L\n1362#1:1578\n1362#1:1581,2\n1362#1:1584\n1362#1:1579,2\n1362#1:1583\n*E\n"})
    private final class c implements n3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private androidx.compose.ui.unit.x f34367a = androidx.compose.ui.unit.x.Rtl;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f34368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f34369c;

        /* JADX INFO: compiled from: SubcomposeLayout.kt */
        @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/layout/x0$c$a", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements g1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f34371a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f34372b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Map<androidx.compose.ui.layout.a, Integer> f34373c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function1<f3, Unit> f34374d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f34375e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ x0 f34376f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function1<t2.a, Unit> f34377g;

            /* JADX WARN: Multi-variable type inference failed */
            a(int i10, int i11, Map<androidx.compose.ui.layout.a, Integer> map, Function1<? super f3, Unit> function1, c cVar, x0 x0Var, Function1<? super t2.a, Unit> function12) {
                this.f34371a = i10;
                this.f34372b = i11;
                this.f34373c = map;
                this.f34374d = function1;
                this.f34375e = cVar;
                this.f34376f = x0Var;
                this.f34377g = function12;
            }

            @Override // androidx.compose.ui.layout.g1
            public int getHeight() {
                return this.f34372b;
            }

            @Override // androidx.compose.ui.layout.g1
            public int getWidth() {
                return this.f34371a;
            }

            @Override // androidx.compose.ui.layout.g1
            public Map<androidx.compose.ui.layout.a, Integer> w() {
                return this.f34373c;
            }

            @Override // androidx.compose.ui.layout.g1
            public Function1<f3, Unit> x() {
                return this.f34374d;
            }

            @Override // androidx.compose.ui.layout.g1
            public void y() {
                androidx.compose.ui.node.v0 v0VarG6;
                if (!this.f34375e.M7() || (v0VarG6 = this.f34376f.f34340a.i0().g6()) == null) {
                    this.f34377g.invoke(this.f34376f.f34340a.i0().F2());
                } else {
                    this.f34377g.invoke(v0VarG6.F2());
                }
            }
        }

        public c() {
        }

        @Override // androidx.compose.ui.layout.b0
        public boolean M7() {
            return x0.this.f34340a.p0() == l0.e.LookaheadLayingOut || x0.this.f34340a.p0() == l0.e.LookaheadMeasuring;
        }

        @Override // androidx.compose.ui.layout.h1
        @qd.l
        public g1 Ma(int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.m Function1<? super f3, Unit> function1, @qd.l Function1<? super t2.a, Unit> function12) {
            if (!((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0)) {
                u0.a.i("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new a(i10, i11, map, function1, this, x0.this, function12);
        }

        @Override // androidx.compose.ui.unit.e
        public float a() {
            return this.f34368b;
        }

        @Override // androidx.compose.ui.layout.b0
        @qd.l
        public androidx.compose.ui.unit.x getLayoutDirection() {
            return this.f34367a;
        }

        public void i(float f10) {
            this.f34368b = f10;
        }

        public void o(float f10) {
            this.f34369c = f10;
        }

        @Override // androidx.compose.ui.unit.o
        public float s0() {
            return this.f34369c;
        }

        public void w(@qd.l androidx.compose.ui.unit.x xVar) {
            this.f34367a = xVar;
        }

        @Override // androidx.compose.ui.layout.n3
        @qd.l
        public List<e1> w6(@qd.m Object obj, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            return x0.this.X(obj, function2);
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/ui/layout/x0$d", "Landroidx/compose/ui/node/l0$f;", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState\n*L\n1#1,1577:1\n997#2,5:1578\n997#2,5:1583\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n945#1:1578,5\n957#1:1583,5\n*E\n"})
    public static final class d extends l0.f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<n3, androidx.compose.ui.unit.c, g1> f34379d;

        /* JADX INFO: compiled from: SubcomposeLayout.kt */
        @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016¸\u0006\u0000"}, d2 = {"androidx/compose/ui/layout/x0$e", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n1#1,1577:1\n946#2,6:1578\n*E\n"})
        public static final class a implements g1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ g1 f34380a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x0 f34381b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f34382c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ g1 f34383d;

            public a(g1 g1Var, x0 x0Var, int i10, g1 g1Var2) {
                this.f34381b = x0Var;
                this.f34382c = i10;
                this.f34383d = g1Var2;
                this.f34380a = g1Var;
            }

            @Override // androidx.compose.ui.layout.g1
            public int getHeight() {
                return this.f34380a.getHeight();
            }

            @Override // androidx.compose.ui.layout.g1
            public int getWidth() {
                return this.f34380a.getWidth();
            }

            @Override // androidx.compose.ui.layout.g1
            public Map<androidx.compose.ui.layout.a, Integer> w() {
                return this.f34380a.w();
            }

            @Override // androidx.compose.ui.layout.g1
            public Function1<f3, Unit> x() {
                return this.f34380a.x();
            }

            @Override // androidx.compose.ui.layout.g1
            public void y() {
                this.f34381b.f34344e = this.f34382c;
                this.f34383d.y();
                this.f34381b.F();
                x0 x0Var = this.f34381b;
                x0Var.D(x0Var.f34343d);
            }
        }

        /* JADX INFO: compiled from: SubcomposeLayout.kt */
        @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016¸\u0006\u0000"}, d2 = {"androidx/compose/ui/layout/x0$e", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n+ 2 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1\n*L\n1#1,1577:1\n958#2,9:1578\n*E\n"})
        public static final class b implements g1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ g1 f34384a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x0 f34385b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f34386c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ g1 f34387d;

            public b(g1 g1Var, x0 x0Var, int i10, g1 g1Var2) {
                this.f34385b = x0Var;
                this.f34386c = i10;
                this.f34387d = g1Var2;
                this.f34384a = g1Var;
            }

            @Override // androidx.compose.ui.layout.g1
            public int getHeight() {
                return this.f34384a.getHeight();
            }

            @Override // androidx.compose.ui.layout.g1
            public int getWidth() {
                return this.f34384a.getWidth();
            }

            @Override // androidx.compose.ui.layout.g1
            public Map<androidx.compose.ui.layout.a, Integer> w() {
                return this.f34384a.w();
            }

            @Override // androidx.compose.ui.layout.g1
            public Function1<f3, Unit> x() {
                return this.f34384a.x();
            }

            @Override // androidx.compose.ui.layout.g1
            public void y() {
                this.f34385b.f34343d = this.f34386c;
                this.f34387d.y();
                if (this.f34385b.f34340a.t0() == null) {
                    x0 x0Var = this.f34385b;
                    x0Var.D(x0Var.f34343d);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1> function2, String str) {
            super(str);
            this.f34379d = function2;
        }

        @Override // androidx.compose.ui.layout.f1
        public g1 a(h1 h1Var, List<? extends e1> list, long j10) {
            x0.this.f34347h.w(h1Var.getLayoutDirection());
            x0.this.f34347h.i(h1Var.a());
            x0.this.f34347h.o(h1Var.s0());
            if (h1Var.M7() || x0.this.f34340a.t0() == null) {
                x0.this.f34343d = 0;
                g1 g1VarInvoke = this.f34379d.invoke(x0.this.f34347h, androidx.compose.ui.unit.c.a(j10));
                return new b(g1VarInvoke, x0.this, x0.this.f34343d, g1VarInvoke);
            }
            x0.this.f34344e = 0;
            g1 g1VarInvoke2 = this.f34379d.invoke(x0.this.f34348i, androidx.compose.ui.unit.c.a(j10));
            return new a(g1VarInvoke2, x0.this, x0.this.f34344e, g1VarInvoke2);
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/layout/x0$e", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasureResult$1\n*L\n1#1,1577:1\n*E\n"})
    public static final class e implements g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ g1 f34388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f34389b;

        public e(g1 g1Var, Function0<Unit> function0) {
            this.f34389b = function0;
            this.f34388a = g1Var;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getHeight() {
            return this.f34388a.getHeight();
        }

        @Override // androidx.compose.ui.layout.g1
        public int getWidth() {
            return this.f34388a.getWidth();
        }

        @Override // androidx.compose.ui.layout.g1
        public Map<androidx.compose.ui.layout.a, Integer> w() {
            return this.f34388a.w();
        }

        @Override // androidx.compose.ui.layout.g1
        public Function1<f3, Unit> x() {
            return this.f34388a.x();
        }

        @Override // androidx.compose.ui.layout.g1
        public void y() {
            this.f34389b.invoke();
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/layout/x0$f", "Landroidx/compose/ui/layout/m3$b;", "", "dispose", "()V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f implements m3.b {
        f() {
        }

        @Override // androidx.compose.ui.layout.m3.b
        public void dispose() {
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001b\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001e"}, d2 = {"androidx/compose/ui/layout/x0$g", "Landroidx/compose/ui/layout/m3$b;", "", "dispose", "()V", "", "index", "Landroidx/compose/ui/unit/c;", "constraints", "d", "(IJ)V", "", "key", "Lkotlin/Function1;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/ui/node/r2$a$a;", "block", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/v;", "b", "(I)J", "Landroidx/collection/b2;", "a", "Landroidx/collection/b2;", "e", "()Landroidx/collection/b2;", "hasPremeasured", "()I", "placeablesCount", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$2\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1577:1\n103#2,4:1578\n1227#3,4:1582\n30#4:1586\n80#5:1587\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$2\n*L\n1146#1:1578,4\n1149#1:1582,4\n1177#1:1586\n1177#1:1587\n*E\n"})
    public static final class g implements m3.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.collection.b2 f34390a = androidx.collection.t0.k();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f34392c;

        g(Object obj) {
            this.f34392c = obj;
        }

        @Override // androidx.compose.ui.layout.m3.b
        public int a() {
            androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) x0.this.f34349j.p(this.f34392c);
            if (l0Var != null) {
                return l0Var.W().size();
            }
            return 0;
        }

        @Override // androidx.compose.ui.layout.m3.b
        public long b(int i10) {
            androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) x0.this.f34349j.p(this.f34392c);
            if (l0Var != null && l0Var.z()) {
                int size = l0Var.W().size();
                if (i10 < 0 || i10 >= size) {
                    u0.a.k("Index (" + i10 + ") is out of bound of [0, " + size + ')');
                }
                if (this.f34390a.d(i10)) {
                    return (((long) l0Var.W().get(i10).getWidth()) << 32) | (((long) l0Var.W().get(i10).getHeight()) & 4294967295L);
                }
            }
            androidx.compose.ui.unit.v.f37266b.getClass();
            return androidx.compose.ui.unit.v.f37267c;
        }

        @Override // androidx.compose.ui.layout.m3.b
        public void c(Object obj, Function1<? super androidx.compose.ui.node.r2, ? extends r2.a.EnumC0258a> function1) {
            androidx.compose.ui.node.k1 k1VarD0;
            androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) x0.this.f34349j.p(this.f34392c);
            g0.d dVarL = (l0Var == null || (k1VarD0 = l0Var.D0()) == null) ? null : k1VarD0.l();
            if (dVarL == null || !dVarL.Lb()) {
                return;
            }
            androidx.compose.ui.node.s2.g(dVarL, obj, function1);
        }

        @Override // androidx.compose.ui.layout.m3.b
        public void d(int i10, long j10) {
            androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) x0.this.f34349j.p(this.f34392c);
            if (l0Var == null || !l0Var.z()) {
                return;
            }
            int size = l0Var.W().size();
            if (i10 < 0 || i10 >= size) {
                u0.a.k("Index (" + i10 + ") is out of bound of [0, " + size + ')');
            }
            if (l0Var.b0()) {
                u0.a.g("Pre-measure called on node that is not placed");
            }
            androidx.compose.ui.node.l0 l0Var2 = x0.this.f34340a;
            l0Var2.f34663s = true;
            androidx.compose.ui.node.p0.c(l0Var).J(l0Var.W().get(i10), j10);
            Unit unit = Unit.f107790a;
            l0Var2.f34663s = false;
            this.f34390a.G(i10);
        }

        @Override // androidx.compose.ui.layout.m3.b
        public void dispose() {
            x0.this.E(this.f34392c);
        }

        public final androidx.collection.b2 e() {
            return this.f34390a;
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class h extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f34393b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(b bVar) {
            super(0);
            this.f34393b = bVar;
        }

        public final void d() {
            j7 j7VarD;
            if (this.f34393b.a() || (j7VarD = this.f34393b.d()) == null) {
                return;
            }
            j7VarD.deactivate();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"androidx/compose/ui/layout/x0$i", "Landroidx/compose/ui/layout/q2;", "Landroidx/compose/runtime/p7;", "shouldPause", "", "c", "(Landroidx/compose/runtime/p7;)Z", "Landroidx/compose/ui/layout/m3$b;", "apply", "()Landroidx/compose/ui/layout/m3$b;", "", "cancel", "()V", "a", "Z", "b", "()Z", "isComplete", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class i implements q2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f34394a = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f34396c;

        i(Object obj) {
            this.f34396c = obj;
        }

        @Override // androidx.compose.ui.layout.m3.a
        public m3.b apply() {
            return x0.this.A(this.f34396c);
        }

        @Override // androidx.compose.ui.layout.m3.a
        public boolean b() {
            return this.f34394a;
        }

        @Override // androidx.compose.ui.layout.m3.a
        public boolean c(p7 p7Var) {
            return true;
        }

        @Override // androidx.compose.ui.layout.m3.a
        public void cancel() {
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"androidx/compose/ui/layout/x0$j", "Landroidx/compose/ui/layout/q2;", "", "cancel", "()V", "Landroidx/compose/runtime/p7;", "shouldPause", "", "c", "(Landroidx/compose/runtime/p7;)Z", "Landroidx/compose/ui/layout/m3$b;", "apply", "()Landroidx/compose/ui/layout/m3$b;", "Landroidx/compose/ui/layout/x0$b;", "a", "()Landroidx/compose/ui/layout/x0$b;", "nodeState", "b", "()Z", "isComplete", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precomposePaused$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,1577:1\n1#2:1578\n614#3,7:1579\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$precomposePaused$2\n*L\n1220#1:1579,7\n*E\n"})
    public static final class j implements q2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f34398b;

        j(Object obj) {
            this.f34398b = obj;
        }

        private final b a() {
            androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) x0.this.f34349j.p(this.f34398b);
            if (l0Var != null) {
                return (b) x0.this.f34345f.p(l0Var);
            }
            return null;
        }

        @Override // androidx.compose.ui.layout.m3.a
        public m3.b apply() {
            b bVarA = a();
            if (bVarA != null) {
                x0.this.t(bVarA, false);
            }
            return x0.this.A(this.f34398b);
        }

        @Override // androidx.compose.ui.layout.m3.a
        public boolean b() {
            v5 v5VarI;
            b bVarA = a();
            if (bVarA == null || (v5VarI = bVarA.i()) == null) {
                return true;
            }
            return v5VarI.b();
        }

        @Override // androidx.compose.ui.layout.m3.a
        public boolean c(p7 p7Var) {
            b bVarA = a();
            v5 v5VarI = bVarA != null ? bVarA.i() : null;
            if (v5VarI == null || v5VarI.b()) {
                return true;
            }
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            Object obj = this.f34398b;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1 function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                boolean zC = v5VarI.c(p7Var);
                aVar.z(mVarG, mVarM, function1L);
                return zC;
            } catch (Throwable th) {
                try {
                    if (bVarA.h() != null) {
                        throw new l3(bVarA.h(), obj, th);
                    }
                    throw th;
                } catch (Throwable th2) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th2;
                }
            }
        }

        @Override // androidx.compose.ui.layout.m3.a
        public void cancel() {
            b bVarA = a();
            if ((bVarA != null ? bVarA.i() : null) != null) {
                x0.this.E(this.f34398b);
            }
        }
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "(Landroidx/compose/runtime/h0;I)V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$subcompose$4$1$composable$1\n+ 2 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n1#1,1577:1\n166#2,10:1578\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$subcompose$4$1$composable$1\n*L\n707#1:1578,10\n*E\n"})
    static final class k extends Lambda implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f34399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f34400c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        k(b bVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            super(2);
            this.f34399b = bVar;
            this.f34400c = function2;
        }

        @androidx.compose.runtime.internal.k0(endOffset = 32640, key = 1524156494, startOffset = 32590)
        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1524156494, i10, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:706)");
            }
            boolean zA = this.f34399b.a();
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f34400c;
            h0Var.B(207, Boolean.valueOf(zA));
            boolean zP = h0Var.P(zA);
            if (zA) {
                function2.invoke(h0Var, 0);
            } else {
                h0Var.m(zP);
            }
            h0Var.p0();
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

    /* JADX WARN: Multi-variable type inference failed */
    public x0(@qd.l androidx.compose.ui.node.l0 l0Var, @qd.l o3 o3Var) {
        this.f34340a = l0Var;
        this.f34342c = o3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m3.b A(Object obj) {
        return !this.f34340a.z() ? new f() : new g(obj);
    }

    private final void B(b bVar, androidx.compose.ui.node.x1 x1Var) {
        x1Var.H(new h(bVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void C() throws Throwable {
        j7 j7VarD;
        androidx.compose.ui.node.l0 l0Var = this.f34340a;
        l0Var.f34663s = true;
        androidx.collection.r2<androidx.compose.ui.node.l0, b> r2Var = this.f34345f;
        Object[] objArr = r2Var.f6002c;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && (j7VarD = ((b) objArr[(i10 << 3) + i12]).d()) != null) {
                            j7VarD.dispose();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        this.f34340a.O1();
        Unit unit = Unit.f107790a;
        l0Var.f34663s = false;
        this.f34345f.K();
        this.f34346g.K();
        this.f34354o = 0;
        this.f34353n = 0;
        this.f34349j.K();
        M();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(Object obj) {
        M();
        androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) this.f34349j.l0(obj);
        if (l0Var != null) {
            if (!(this.f34354o > 0)) {
                u0.a.i("No pre-composed items to dispose");
            }
            int iIndexOf = this.f34340a.e0().indexOf(l0Var);
            if (!(iIndexOf >= this.f34340a.e0().size() - this.f34354o)) {
                u0.a.i("Item is not in pre-composed item range");
            }
            this.f34353n++;
            this.f34354o--;
            b bVar = (b) this.f34345f.p(l0Var);
            if (bVar != null) {
                w(bVar);
            }
            int size = (this.f34340a.e0().size() - this.f34354o) - this.f34353n;
            O(iIndexOf, size, 1);
            D(size);
        }
        if (this.f34352m.contains(obj)) {
            androidx.compose.ui.node.l0.Z1(this.f34340a, true, false, false, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F() {
        androidx.collection.r2<Object, m3.b> r2Var = this.f34351l;
        long[] jArr = r2Var.f6000a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = r2Var.f6001b[i13];
                        m3.b bVar = (m3.b) r2Var.f6002c[i13];
                        int iK = this.f34352m.K(obj);
                        if (iK < 0 || iK >= this.f34344e) {
                            if (iK >= 0) {
                                this.f34352m.set(iK, k3.e());
                            }
                            if (this.f34349j.f(obj)) {
                                bVar.dispose();
                            }
                            r2Var.o0(i13);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final androidx.compose.ui.node.x1 I() {
        return androidx.compose.ui.node.p0.c(this.f34340a).y();
    }

    private final Object J(List<androidx.compose.ui.node.l0> list, int i10) {
        Object objP = this.f34345f.p(list.get(i10));
        Intrinsics.m(objP);
        return ((b) objP).j();
    }

    private final <T> T L(Function0<? extends T> function0) {
        androidx.compose.ui.node.l0 l0Var = this.f34340a;
        l0Var.f34663s = true;
        T tInvoke = function0.invoke();
        l0Var.f34663s = false;
        return tInvoke;
    }

    private final void N(boolean z10) {
        this.f34354o = 0;
        this.f34349j.K();
        List<androidx.compose.ui.node.l0> listE0 = this.f34340a.e0();
        int size = listE0.size();
        if (this.f34353n != size) {
            this.f34353n = size;
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1 function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            for (int i10 = 0; i10 < size; i10++) {
                try {
                    androidx.compose.ui.node.l0 l0Var = listE0.get(i10);
                    b bVar = (b) this.f34345f.p(l0Var);
                    if (bVar != null && bVar.a()) {
                        T(l0Var);
                        U(bVar, z10);
                        bVar.t(k3.d());
                    }
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            Unit unit = Unit.f107790a;
            aVar.z(mVarG, mVarM, function1L);
            this.f34346g.K();
        }
        M();
    }

    private final void O(int i10, int i11, int i12) {
        androidx.compose.ui.node.l0 l0Var = this.f34340a;
        l0Var.f34663s = true;
        this.f34340a.F1(i10, i11, i12);
        Unit unit = Unit.f107790a;
        l0Var.f34663s = false;
    }

    static /* synthetic */ void P(x0 x0Var, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 1;
        }
        x0Var.O(i10, i11, i12);
    }

    private final void R(Object obj, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10) throws Throwable {
        if (this.f34340a.z()) {
            M();
            if (this.f34346g.g(obj)) {
                return;
            }
            this.f34351l.l0(obj);
            androidx.collection.r2<Object, androidx.compose.ui.node.l0> r2Var = this.f34349j;
            Object objP = r2Var.p(obj);
            if (objP == null) {
                objP = a0(obj);
                if (objP != null) {
                    O(this.f34340a.e0().indexOf(objP), this.f34340a.e0().size(), 1);
                    this.f34354o++;
                } else {
                    objP = z(this.f34340a.e0().size());
                    this.f34354o++;
                }
                r2Var.q0(obj, objP);
            }
            Z((androidx.compose.ui.node.l0) objP, obj, z10, function2);
        }
    }

    private final void T(androidx.compose.ui.node.l0 l0Var) {
        androidx.compose.ui.node.b1 b1VarV0 = l0Var.v0();
        l0.g gVar = l0.g.NotUsed;
        b1VarV0.Z4(gVar);
        androidx.compose.ui.node.x0 x0VarS0 = l0Var.s0();
        if (x0VarS0 != null) {
            x0VarS0.L4(gVar);
        }
    }

    private final void U(b bVar, boolean z10) {
        j7 j7VarD;
        if (z10 || !bVar.c()) {
            bVar.m(t8.l(Boolean.FALSE, null, 2, null));
        } else {
            bVar.l(false);
        }
        if (bVar.i() != null) {
            w(bVar);
            return;
        }
        if (z10) {
            j7 j7VarD2 = bVar.d();
            if (j7VarD2 != null) {
                j7VarD2.deactivate();
                return;
            }
            return;
        }
        androidx.compose.ui.node.x1 x1VarI = I();
        if (x1VarI != null) {
            B(bVar, x1VarI);
        } else {
            if (bVar.c() || (j7VarD = bVar.d()) == null) {
                return;
            }
            j7VarD.deactivate();
        }
    }

    private final void Y(androidx.compose.ui.node.l0 l0Var, b bVar, boolean z10) {
        if (bVar.i() != null) {
            u0.a.g("new subcompose call while paused composition is still active");
        }
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1 function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            androidx.compose.ui.node.l0 l0Var2 = this.f34340a;
            l0Var2.f34663s = true;
            j7 j7VarD = bVar.d();
            androidx.compose.runtime.m0 m0Var = this.f34341b;
            if (m0Var == null) {
                u0.a.j("parent composition reference not set");
                throw new KotlinNothingValueException();
            }
            if (j7VarD == null || j7VarD.isDisposed()) {
                j7VarD = z10 ? w4.a(l0Var, m0Var) : w4.b(l0Var, m0Var);
            }
            bVar.o(j7VarD);
            Function2 function2E = bVar.e();
            if (I() != null) {
                bVar.n(false);
            } else {
                bVar.n(true);
                function2E = new androidx.compose.runtime.internal.z(1524156494, true, new k(bVar, function2E));
            }
            if (z10) {
                if (bVar.g()) {
                    bVar.s(((s5) j7VarD).f(function2E));
                } else {
                    bVar.s(((s5) j7VarD).b(function2E));
                }
            } else if (bVar.g()) {
                j7VarD.e(function2E);
            } else {
                j7VarD.c(function2E);
            }
            bVar.r(false);
            Unit unit = Unit.f107790a;
            l0Var2.f34663s = false;
            aVar.z(mVarG, mVarM, function1L);
        } catch (Throwable th) {
            aVar.z(mVarG, mVarM, function1L);
            throw th;
        }
    }

    private final void Z(androidx.compose.ui.node.l0 l0Var, Object obj, boolean z10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        androidx.collection.r2<androidx.compose.ui.node.l0, b> r2Var = this.f34345f;
        Object objP = r2Var.p(l0Var);
        if (objP == null) {
            b bVar = new b(obj, m.f34208a.a(), null, 4, null);
            r2Var.q0(l0Var, bVar);
            objP = bVar;
        }
        b bVar2 = (b) objP;
        boolean z11 = bVar2.e() != function2;
        if (bVar2.i() != null) {
            if (z11) {
                w(bVar2);
            } else if (z10) {
                return;
            } else {
                t(bVar2, true);
            }
        }
        j7 j7VarD = bVar2.d();
        boolean zJ = j7VarD != null ? j7VarD.j() : true;
        if (z11 || zJ || bVar2.f()) {
            bVar2.p(function2);
            Y(l0Var, bVar2, z10);
            bVar2.q(false);
        }
    }

    public static /* synthetic */ boolean a() {
        return false;
    }

    private final androidx.compose.ui.node.l0 a0(Object obj) {
        int i10;
        if (this.f34353n == 0) {
            return null;
        }
        List<androidx.compose.ui.node.l0> listE0 = this.f34340a.e0();
        int size = listE0.size() - this.f34354o;
        int i11 = size - this.f34353n;
        int i12 = size - 1;
        int i13 = i12;
        while (true) {
            if (i13 < i11) {
                i10 = -1;
                break;
            }
            if (Intrinsics.g(J(listE0, i13), obj)) {
                i10 = i13;
                break;
            }
            i13--;
        }
        if (i10 == -1) {
            while (i12 >= i11) {
                Object objP = this.f34345f.p(listE0.get(i12));
                Intrinsics.m(objP);
                b bVar = (b) objP;
                if (bVar.j() == k3.d() || this.f34342c.b(obj, bVar.j())) {
                    bVar.t(obj);
                    i13 = i12;
                    i10 = i13;
                    break;
                }
                i12--;
            }
            i13 = i12;
        }
        if (i10 == -1) {
            return null;
        }
        if (i13 != i11) {
            O(i13, i11, 1);
        }
        this.f34353n--;
        androidx.compose.ui.node.l0 l0Var = listE0.get(i11);
        Object objP2 = this.f34345f.p(l0Var);
        Intrinsics.m(objP2);
        b bVar2 = (b) objP2;
        bVar2.m(t8.l(Boolean.TRUE, null, 2, null));
        bVar2.r(true);
        bVar2.q(true);
        return l0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(b bVar, boolean z10) {
        v5 v5VarI = bVar.i();
        if (v5VarI != null) {
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1 function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            try {
                androidx.compose.ui.node.l0 l0Var = this.f34340a;
                l0Var.f34663s = true;
                if (z10) {
                    while (!v5VarI.b()) {
                        try {
                            v5VarI.c(new w0());
                        } catch (Throwable th) {
                            androidx.collection.y1 y1VarH = bVar.h();
                            if (y1VarH == null) {
                                throw th;
                            }
                            throw new l3(y1VarH, bVar.j(), th);
                        }
                    }
                }
                v5VarI.apply();
                bVar.s(null);
                Unit unit = Unit.f107790a;
                l0Var.f34663s = false;
            } finally {
                aVar.z(mVarG, mVarM, function1L);
            }
        }
    }

    private static final boolean u() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<e1> v(Object obj, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        if (!(this.f34352m.J() >= this.f34344e)) {
            u0.a.g("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) this.f34346g.p(obj);
        int iJ = this.f34352m.J();
        int i10 = this.f34344e;
        if (iJ == i10) {
            this.f34352m.add(obj);
        } else {
            this.f34352m.set(i10, obj);
        }
        this.f34344e++;
        boolean zF = this.f34349j.f(obj);
        if (zF || l0Var != null) {
            if (!zF && l0Var != null) {
                O(this.f34340a.e0().indexOf(l0Var), this.f34340a.e0().size(), 1);
                this.f34354o++;
                this.f34346g.l0(obj);
                this.f34349j.q0(obj, l0Var);
                this.f34351l.q0(obj, A(obj));
                if (this.f34340a.z()) {
                    M();
                }
            }
            androidx.compose.ui.node.l0 l0Var2 = (androidx.compose.ui.node.l0) this.f34349j.p(obj);
            b bVar = l0Var2 != null ? (b) this.f34345f.p(l0Var2) : null;
            if (bVar != null && bVar.f()) {
                Z(l0Var2, obj, false, function2);
            }
            if ((bVar != null ? bVar.i() : null) != null) {
                t(bVar, true);
            }
        } else {
            this.f34351l.q0(obj, Q(obj, function2));
        }
        androidx.compose.ui.node.l0 l0Var3 = (androidx.compose.ui.node.l0) this.f34349j.p(obj);
        if (l0Var3 == null) {
            return EmptyList.f107855a;
        }
        List<androidx.compose.ui.node.b1> listY2 = l0Var3.v0().y2();
        int size = listY2.size();
        for (int i11 = 0; i11 < size; i11++) {
            listY2.get(i11).a4();
        }
        return listY2;
    }

    private final void w(b bVar) {
        v5 v5VarI = bVar.i();
        if (v5VarI != null) {
            v5VarI.cancel();
            bVar.s(null);
            j7 j7VarD = bVar.d();
            if (j7VarD != null) {
                j7VarD.dispose();
            }
            bVar.o(null);
        }
    }

    private final g1 y(g1 g1Var, Function0<Unit> function0) {
        return new e(g1Var, function0);
    }

    private final androidx.compose.ui.node.l0 z(int i10) throws Throwable {
        androidx.compose.ui.node.l0 l0Var = new androidx.compose.ui.node.l0(true, 0, 2, null);
        androidx.compose.ui.node.l0 l0Var2 = this.f34340a;
        l0Var2.f34663s = true;
        this.f34340a.Z0(i10, l0Var);
        Unit unit = Unit.f107790a;
        l0Var2.f34663s = false;
        return l0Var;
    }

    public final void D(int i10) {
        boolean z10 = false;
        this.f34353n = 0;
        List<androidx.compose.ui.node.l0> listE0 = this.f34340a.e0();
        int size = (listE0.size() - this.f34354o) - 1;
        if (i10 <= size) {
            this.f34350k.clear();
            if (i10 <= size) {
                int i11 = i10;
                while (true) {
                    this.f34350k.b(J(listE0, i11));
                    if (i11 == size) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f34342c.a(this.f34350k);
            m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
            androidx.compose.runtime.snapshots.m mVarG = aVar.g();
            Function1 function1L = mVarG != null ? mVarG.l() : null;
            androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
            boolean z11 = false;
            while (size >= i10) {
                try {
                    androidx.compose.ui.node.l0 l0Var = listE0.get(size);
                    Object objP = this.f34345f.p(l0Var);
                    Intrinsics.m(objP);
                    b bVar = (b) objP;
                    Object objJ = bVar.j();
                    if (this.f34350k.contains(objJ)) {
                        this.f34353n++;
                        if (bVar.a()) {
                            T(l0Var);
                            U(bVar, false);
                            if (bVar.c()) {
                                z11 = true;
                            }
                        }
                    } else {
                        androidx.compose.ui.node.l0 l0Var2 = this.f34340a;
                        l0Var2.f34663s = true;
                        this.f34345f.l0(l0Var);
                        j7 j7VarD = bVar.d();
                        if (j7VarD != null) {
                            j7VarD.dispose();
                        }
                        this.f34340a.P1(size, 1);
                        Unit unit = Unit.f107790a;
                        l0Var2.f34663s = false;
                    }
                    this.f34346g.l0(objJ);
                    size--;
                } catch (Throwable th) {
                    aVar.z(mVarG, mVarM, function1L);
                    throw th;
                }
            }
            Unit unit2 = Unit.f107790a;
            aVar.z(mVarG, mVarM, function1L);
            z10 = z11;
        }
        if (z10) {
            androidx.compose.runtime.snapshots.m.f31262e.A();
        }
        M();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G() {
        if (this.f34353n != this.f34340a.e0().size()) {
            androidx.collection.r2<androidx.compose.ui.node.l0, b> r2Var = this.f34345f;
            Object[] objArr = r2Var.f6002c;
            long[] jArr = r2Var.f6000a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                ((b) objArr[(i10 << 3) + i12]).q(true);
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 == length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            if (this.f34340a.t0() != null) {
                if (this.f34340a.r0()) {
                    return;
                }
                androidx.compose.ui.node.l0.V1(this.f34340a, false, false, false, 7, null);
            } else {
                if (this.f34340a.w0()) {
                    return;
                }
                androidx.compose.ui.node.l0.Z1(this.f34340a, false, false, false, 7, null);
            }
        }
    }

    @qd.m
    public final androidx.compose.runtime.m0 H() {
        return this.f34341b;
    }

    @qd.l
    public final o3 K() {
        return this.f34342c;
    }

    public final void M() {
        int size = this.f34340a.e0().size();
        if (!(this.f34345f.f6004e == size)) {
            u0.a.g("Inconsistency between the count of nodes tracked by the state (" + this.f34345f.f6004e + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if (!((size - this.f34353n) - this.f34354o >= 0)) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Incorrect state. Total children ", size, ". Reusable children ");
            sbA.append(this.f34353n);
            sbA.append(". Precomposed children ");
            sbA.append(this.f34354o);
            u0.a.g(sbA.toString());
        }
        if (this.f34349j.f6004e == this.f34354o) {
            return;
        }
        u0.a.g("Incorrect state. Precomposed children " + this.f34354o + ". Map size " + this.f34349j.f6004e);
    }

    @qd.l
    public final m3.b Q(@qd.m Object obj, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) throws Throwable {
        R(obj, function2, false);
        return A(obj);
    }

    @qd.l
    public final m3.a S(@qd.m Object obj, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) throws Throwable {
        if (!this.f34340a.z()) {
            return new i(obj);
        }
        R(obj, function2, true);
        return new j(obj);
    }

    public final void V(@qd.m androidx.compose.runtime.m0 m0Var) {
        this.f34341b = m0Var;
    }

    public final void W(@qd.l o3 o3Var) {
        if (this.f34342c != o3Var) {
            this.f34342c = o3Var;
            N(false);
            androidx.compose.ui.node.l0.Z1(this.f34340a, false, false, false, 7, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<e1> X(@qd.m Object obj, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) throws Throwable {
        x0 x0Var;
        M();
        l0.e eVarP0 = this.f34340a.p0();
        l0.e eVar = l0.e.Measuring;
        if (!(eVarP0 == eVar || eVarP0 == l0.e.LayingOut || eVarP0 == l0.e.LookaheadMeasuring || eVarP0 == l0.e.LookaheadLayingOut)) {
            u0.a.i("subcompose can only be used inside the measure or layout blocks");
        }
        androidx.collection.r2<Object, androidx.compose.ui.node.l0> r2Var = this.f34346g;
        Object objP = r2Var.p(obj);
        if (objP == null) {
            objP = (androidx.compose.ui.node.l0) this.f34349j.l0(obj);
            if (objP != null) {
                if (!(this.f34354o > 0)) {
                    u0.a.i("Check failed.");
                }
                this.f34354o--;
            } else {
                objP = a0(obj);
                if (objP == null) {
                    objP = z(this.f34343d);
                }
            }
            r2Var.q0(obj, objP);
        }
        androidx.compose.ui.node.l0 l0Var = (androidx.compose.ui.node.l0) objP;
        if (CollectionsKt.b3(this.f34340a.e0(), this.f34343d) == l0Var) {
            x0Var = this;
        } else {
            int iIndexOf = this.f34340a.e0().indexOf(l0Var);
            if (!(iIndexOf >= this.f34343d)) {
                u0.a.g("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i10 = this.f34343d;
            if (i10 != iIndexOf) {
                x0Var = this;
                P(x0Var, iIndexOf, i10, 0, 4, null);
            }
        }
        x0Var.f34343d++;
        Z(l0Var, obj, false, function2);
        return (eVarP0 == eVar || eVarP0 == l0.e.LayingOut) ? l0Var.V() : l0Var.U();
    }

    @Override // androidx.compose.runtime.c0
    public void e() {
        C();
    }

    @Override // androidx.compose.runtime.c0
    public void i() {
        N(true);
    }

    @Override // androidx.compose.runtime.c0
    public void q() {
        N(false);
    }

    @qd.l
    public final f1 x(@qd.l Function2<? super n3, ? super androidx.compose.ui.unit.c, ? extends g1> function2) {
        return new d(function2, this.f34355p);
    }

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B0\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR$\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R-\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010'\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010*\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R$\u00101\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u00107\u001a\b\u0012\u0004\u0012\u00020!028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u00103\u001a\u0004\b\u0015\u00104\"\u0004\b5\u00106R\"\u0010:\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010\"\u001a\u0004\b\u001b\u0010$\"\u0004\b9\u0010&R\u0019\u0010>\u001a\u0004\u0018\u00010;8\u0006¢\u0006\f\n\u0004\b-\u0010<\u001a\u0004\b8\u0010=R$\u0010A\u001a\u00020!2\u0006\u0010?\u001a\u00020!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010$\"\u0004\b@\u0010&¨\u0006B"}, d2 = {"Landroidx/compose/ui/layout/x0$b;", "", "slotId", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "Landroidx/compose/runtime/j7;", "composition", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/j7;)V", "Landroidx/compose/ui/layout/g3;", "op", "k", "(I)V", "a", "Ljava/lang/Object;", "j", "()Ljava/lang/Object;", "t", "(Ljava/lang/Object;)V", "b", "Lkotlin/jvm/functions/Function2;", "e", "()Lkotlin/jvm/functions/Function2;", "p", "(Lkotlin/jvm/functions/Function2;)V", "c", "Landroidx/compose/runtime/j7;", "d", "()Landroidx/compose/runtime/j7;", "o", "(Landroidx/compose/runtime/j7;)V", "", "Z", "f", "()Z", "q", "(Z)V", "forceRecompose", "g", "r", "forceReuse", "Landroidx/compose/runtime/v5;", "Landroidx/compose/runtime/v5;", "i", "()Landroidx/compose/runtime/v5;", "s", "(Landroidx/compose/runtime/v5;)V", "pausedComposition", "Landroidx/compose/runtime/e5;", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/runtime/e5;", "m", "(Landroidx/compose/runtime/e5;)V", "activeState", "h", "n", "composedWithReusableContentHost", "Landroidx/collection/y1;", "Landroidx/collection/y1;", "()Landroidx/collection/y1;", "operations", "value", "l", "active", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$NodeState\n+ 2 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,1577:1\n65#2:1578\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/LayoutNodeSubcompositionsState$NodeState\n*L\n1336#1:1578\n*E\n"})
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private Object f34358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> f34359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private j7 f34360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f34361d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f34362e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private v5 f34363f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private e5<Boolean> f34364g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f34365h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private final androidx.collection.y1 f34366i;

        public b(@qd.m Object obj, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m j7 j7Var) {
            this.f34358a = obj;
            this.f34359b = function2;
            this.f34360c = j7Var;
            this.f34364g = t8.l(Boolean.TRUE, null, 2, null);
            this.f34366i = null;
        }

        public final boolean a() {
            return ((Boolean) this.f34364g.getValue()).booleanValue();
        }

        @qd.l
        public final e5<Boolean> b() {
            return this.f34364g;
        }

        public final boolean c() {
            return this.f34365h;
        }

        @qd.m
        public final j7 d() {
            return this.f34360c;
        }

        @qd.l
        public final Function2<androidx.compose.runtime.h0, Integer, Unit> e() {
            return this.f34359b;
        }

        public final boolean f() {
            return this.f34361d;
        }

        public final boolean g() {
            return this.f34362e;
        }

        @qd.m
        public final androidx.collection.y1 h() {
            return this.f34366i;
        }

        @qd.m
        public final v5 i() {
            return this.f34363f;
        }

        @qd.m
        public final Object j() {
            return this.f34358a;
        }

        public final void k(int i10) {
            androidx.collection.y1 y1Var = this.f34366i;
            if (y1Var == null) {
                return;
            }
            y1Var.b0(i10);
            if (y1Var.f6066b >= 50) {
                y1Var.t0(0, 10);
            }
        }

        public final void l(boolean z10) {
            this.f34364g.setValue(Boolean.valueOf(z10));
        }

        public final void m(@qd.l e5<Boolean> e5Var) {
            this.f34364g = e5Var;
        }

        public final void n(boolean z10) {
            this.f34365h = z10;
        }

        public final void o(@qd.m j7 j7Var) {
            this.f34360c = j7Var;
        }

        public final void p(@qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f34359b = function2;
        }

        public final void q(boolean z10) {
            this.f34361d = z10;
        }

        public final void r(boolean z10) {
            this.f34362e = z10;
        }

        public final void s(@qd.m v5 v5Var) {
            this.f34363f = v5Var;
        }

        public final void t(@qd.m Object obj) {
            this.f34358a = obj;
        }

        public /* synthetic */ b(Object obj, Function2 function2, j7 j7Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, function2, (i10 & 4) != 0 ? null : j7Var);
        }
    }
}
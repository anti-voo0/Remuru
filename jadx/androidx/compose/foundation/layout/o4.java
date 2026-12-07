package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.a2;
import androidx.compose.foundation.layout.d4;
import androidx.compose.foundation.layout.p4;
import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u001as\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001ai\u0010\u0015\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001as\u0010\u001c\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u001a2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001ai\u0010\u001e\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000f0\r¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a'\u0010\"\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\bH\u0001¢\u0006\u0004\b\"\u0010#\u001a?\u0010'\u001a\u00020&2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b'\u0010(\u001a'\u0010)\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\bH\u0001¢\u0006\u0004\b)\u0010*\u001a?\u0010+\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b+\u0010,\u001a[\u00104\u001a\u00020\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2#\u00101\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b00¢\u0006\u0002\b\u00112\u0006\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0082\b¢\u0006\u0004\b4\u00105\u001a\u0098\u0001\u00108\u001a\u00020\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2#\u00101\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b00¢\u0006\u0002\b\u00112#\u00106\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b00¢\u0006\u0002\b\u00112\u0006\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0006\u00107\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020$H\u0083\b¢\u0006\u0004\b8\u00109\u001a]\u0010?\u001a\u00020>2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0006\u00107\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020$H\u0002¢\u0006\u0004\b?\u0010@\u001a\u0098\u0001\u0010A\u001a\u00020>2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2#\u00101\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b00¢\u0006\u0002\b\u00112#\u00106\u001a\u001f\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b00¢\u0006\u0002\b\u00112\u0006\u0010=\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0006\u00107\u001a\u00020\b2\u0006\u0010 \u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020$H\u0082\b¢\u0006\u0004\bA\u0010B\u001aY\u0010O\u001a\u00020N*\u00020C2\u0006\u0010E\u001a\u00020D2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010J\u001a\u00020I2\u0006\u0010K\u001a\u00020I2\u0006\u0010M\u001a\u00020L2\u0006\u0010 \u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020$H\u0000¢\u0006\u0004\bO\u0010P\u001a%\u0010S\u001a\u0004\u0018\u00010G*\b\u0012\u0004\u0012\u00020G0F2\b\u0010R\u001a\u0004\u0018\u00010QH\u0002¢\u0006\u0004\bS\u0010T\u001a#\u0010W\u001a\u00020\b*\u00020.2\u0006\u0010V\u001a\u00020U2\u0006\u00106\u001a\u00020\bH\u0000¢\u0006\u0004\bW\u0010X\u001a#\u0010Y\u001a\u00020\b*\u00020.2\u0006\u0010V\u001a\u00020U2\u0006\u00101\u001a\u00020\bH\u0000¢\u0006\u0004\bY\u0010X\u001a9\u0010]\u001a\u00020>*\u00020G2\u0006\u0010E\u001a\u00020D2\u0006\u0010M\u001a\u00020Z2\u0014\u0010\\\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010[\u0012\u0004\u0012\u00020\u000f0\rH\u0000¢\u0006\u0004\b]\u0010^\u001aQ\u0010e\u001a\u00020N*\u00020C2\u0006\u0010M\u001a\u00020L2\u0006\u0010_\u001a\u00020\b2\u0006\u0010`\u001a\u00020\b2\u0006\u0010<\u001a\u00020:2\f\u0010b\u001a\b\u0012\u0004\u0012\u00020N0a2\u0006\u0010c\u001a\u00020D2\u0006\u0010d\u001a\u00020:H\u0000¢\u0006\u0004\be\u0010f\"\u001a\u0010l\u001a\u00020g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u001a\u0010o\u001a\u00020g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bm\u0010i\u001a\u0004\bn\u0010k¨\u0006p"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/ui/e$c;", "itemVerticalAlignment", "", "maxItemsInEachRow", "maxLines", "Landroidx/compose/foundation/layout/n5;", "overflow", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s5;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "o", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/n5;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "p", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/e$b;", "itemHorizontalAlignment", "maxItemsInEachColumn", "Landroidx/compose/foundation/layout/w3;", "Landroidx/compose/foundation/layout/b4;", "j", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/w3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "k", "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "maxItemsInMainAxis", "Landroidx/compose/ui/layout/f1;", "K", "(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;", "Landroidx/compose/foundation/layout/t4;", "overflowState", "Landroidx/compose/ui/layout/m1;", "L", "(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$c;IILandroidx/compose/foundation/layout/t4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/m1;", "x", "(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;ILandroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;", "y", "(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$b;IILandroidx/compose/foundation/layout/t4;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/m1;", "", "Landroidx/compose/ui/layout/a0;", "children", "Lkotlin/Function3;", "mainAxisSize", "crossAxisAvailable", "mainAxisSpacing", "F", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;III)I", "crossAxisSize", "crossAxisSpacing", "H", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/t4;)I", "", "mainAxisSizes", "crossAxisSizes", "mainAxisAvailable", "Landroidx/collection/k0;", "D", "(Ljava/util/List;[I[IIIIIILandroidx/compose/foundation/layout/t4;)J", "C", "(Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IIIIILandroidx/compose/foundation/layout/t4;)J", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/foundation/layout/w4;", "measurePolicy", "", "Landroidx/compose/ui/layout/e1;", "measurablesIterator", "Landroidx/compose/ui/unit/i;", "mainAxisSpacingDp", "crossAxisSpacingDp", "Landroidx/compose/foundation/layout/w7;", "constraints", "Landroidx/compose/ui/layout/g1;", "u", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/foundation/layout/w4;Ljava/util/Iterator;FFJIILandroidx/compose/foundation/layout/t4;)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/foundation/layout/u4;", "info", "M", "(Ljava/util/Iterator;Landroidx/compose/foundation/layout/u4;)Landroidx/compose/ui/layout/e1;", "", "isHorizontal", "E", "(Landroidx/compose/ui/layout/a0;ZI)I", "z", "Landroidx/compose/ui/unit/c;", "Landroidx/compose/ui/layout/t2;", "storePlaceable", "G", "(Landroidx/compose/ui/layout/e1;Landroidx/compose/foundation/layout/w4;JLkotlin/jvm/functions/Function1;)J", "mainAxisTotalSize", "crossAxisTotalSize", "Landroidx/compose/runtime/collection/d;", "items", "measureHelper", "outPosition", "I", "(Landroidx/compose/ui/layout/h1;JII[ILandroidx/compose/runtime/collection/d;Landroidx/compose/foundation/layout/w4;[I)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/foundation/layout/a2;", "a", "Landroidx/compose/foundation/layout/a2;", "B", "()Landroidx/compose/foundation/layout/a2;", "CROSS_AXIS_ALIGNMENT_TOP", "b", "A", "CROSS_AXIS_ALIGNMENT_START", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 8 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n+ 9 IntList.kt\nandroidx/collection/IntListKt\n+ 10 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 11 IntList.kt\nandroidx/collection/IntList\n+ 12 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,1585:1\n1085#1,111:1714\n1047#2,6:1586\n1047#2,6:1592\n1047#2,6:1603\n1047#2,6:1635\n1047#2,6:1641\n1047#2,6:1652\n1047#2,6:1684\n1047#2,6:1690\n1047#2,6:1696\n1047#2,6:1702\n169#3,5:1598\n81#3,6:1609\n88#3,6:1624\n96#3:1633\n175#3:1634\n169#3,5:1647\n81#3,6:1658\n88#3,6:1673\n96#3:1682\n175#3:1683\n402#4,9:1615\n411#4,3:1630\n402#4,9:1664\n411#4,3:1679\n71#5,5:1708\n1#6:1713\n1107#7:1825\n1085#7,2:1826\n169#8:1828\n166#8:1829\n175#8:1830\n175#8:1843\n175#8:1844\n172#8:1845\n169#8:1846\n172#8,4:1849\n172#8,4:1863\n166#8,4:1877\n905#9:1831\n905#9:1832\n105#10:1833\n105#10:1834\n101#10,10:1853\n101#10,10:1867\n101#10,10:1881\n70#11:1835\n65#11:1836\n65#11:1837\n65#11:1838\n251#11,4:1839\n256#11:1847\n516#12:1848\n424#12,8:1891\n*S KotlinDebug\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt\n*L\n1057#1:1714,111\n101#1:1586,6\n112#1:1592,6\n119#1:1603,6\n215#1:1635,6\n226#1:1641,6\n232#1:1652,6\n441#1:1684,6\n472#1:1690,6\n502#1:1696,6\n530#1:1702,6\n119#1:1598,5\n119#1:1609,6\n119#1:1624,6\n119#1:1633\n119#1:1634\n232#1:1647,5\n232#1:1658,6\n232#1:1673,6\n232#1:1682\n232#1:1683\n119#1:1615,9\n119#1:1630,3\n232#1:1664,9\n232#1:1679,3\n936#1:1708,5\n1213#1:1825\n1213#1:1826,2\n1214#1:1828\n1215#1:1829\n1216#1:1830\n1429#1:1843\n1430#1:1844\n1435#1:1845\n1436#1:1846\n1555#1:1849,4\n1563#1:1863,4\n1569#1:1877,4\n1261#1:1831\n1262#1:1832\n1333#1:1833\n1343#1:1834\n1555#1:1853,10\n1563#1:1867,10\n1569#1:1881,10\n1406#1:1835\n1408#1:1836\n1419#1:1837\n1420#1:1838\n1424#1:1839,4\n1424#1:1847\n1462#1:1848\n1582#1:1891,8\n*E\n"})
public final class o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final a2 f10300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final a2 f10301b;

    /* JADX INFO: compiled from: FlowLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt$columnMeasurementHelper$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1585:1\n1#2:1586\n*E\n"})
    static final class a implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g5 f10302a;

        a(g5 g5Var) {
            this.f10302a = g5Var;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            return this.f10302a.a(h1Var, CollectionsKt.l(list), j10);
        }
    }

    /* JADX INFO: compiled from: FlowLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowLayoutKt$rowMeasurementHelper$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1585:1\n1#2:1586\n*E\n"})
    static final class b implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.m1 f10303a;

        b(androidx.compose.ui.layout.m1 m1Var) {
            this.f10303a = m1Var;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            return this.f10303a.a(h1Var, CollectionsKt.l(list), j10);
        }
    }

    static {
        a2.b bVar = a2.f9734a;
        e.a aVar = androidx.compose.ui.e.f31990a;
        e.c cVarW = aVar.w();
        bVar.getClass();
        f10300a = new a2.d(cVarW);
        e.b bVarU = aVar.u();
        bVar.getClass();
        f10301b = new a2.c(bVarU);
    }

    @qd.l
    public static final a2 A() {
        return f10301b;
    }

    @qd.l
    public static final a2 B() {
        return f10300a;
    }

    private static final long C(List<? extends androidx.compose.ui.layout.a0> list, Function3<? super androidx.compose.ui.layout.a0, ? super Integer, ? super Integer, Integer> function3, Function3<? super androidx.compose.ui.layout.a0, ? super Integer, ? super Integer, Integer> function32, int i10, int i11, int i12, int i13, int i14, t4 t4Var) {
        int i15;
        if (list.isEmpty()) {
            return androidx.collection.k0.d(0, 0);
        }
        d4 d4Var = new d4(i13, t4Var, androidx.compose.ui.unit.d.a(0, i10, 0, Integer.MAX_VALUE), i14, i11, i12, null);
        androidx.compose.ui.layout.a0 a0Var = (androidx.compose.ui.layout.a0) CollectionsKt.b3(list, 0);
        int iIntValue = a0Var != null ? function32.r(a0Var, 0, Integer.valueOf(i10)).intValue() : 0;
        int iIntValue2 = a0Var != null ? function3.r(a0Var, 0, Integer.valueOf(iIntValue)).intValue() : 0;
        int i16 = 0;
        int iMax = 0;
        if (d4Var.b(list.size() > 1, 0, androidx.collection.k0.d(i10, Integer.MAX_VALUE), a0Var == null ? null : androidx.collection.k0.a(androidx.collection.k0.d(iIntValue2, iIntValue)), 0, 0, 0, false, false).a()) {
            androidx.collection.k0 k0VarI = t4Var.i(a0Var != null, 0, 0);
            return androidx.collection.k0.d(k0VarI != null ? (int) (k0VarI.f6037a & 4294967295L) : 0, 0);
        }
        int size = list.size();
        int i17 = i10;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        while (true) {
            int i22 = iMax;
            if (i18 >= size) {
                i15 = i19;
                break;
            }
            int i23 = i17 - iIntValue2;
            int i24 = i18 + 1;
            iMax = Math.max(i22, iIntValue);
            androidx.compose.ui.layout.a0 a0Var2 = (androidx.compose.ui.layout.a0) CollectionsKt.b3(list, i24);
            int iIntValue3 = a0Var2 != null ? function32.r(a0Var2, Integer.valueOf(i24), Integer.valueOf(i10)).intValue() : 0;
            int iIntValue4 = a0Var2 != null ? function3.r(a0Var2, Integer.valueOf(i24), Integer.valueOf(iIntValue3)).intValue() + i11 : 0;
            int i25 = i24 - i20;
            i15 = i24;
            int i26 = i21;
            d4.b bVarB = d4Var.b(i18 + 2 < list.size(), i25, androidx.collection.k0.d(i23, Integer.MAX_VALUE), a0Var2 == null ? null : androidx.collection.k0.a(androidx.collection.k0.d(iIntValue4, iIntValue3)), i26, i16, iMax, false, false);
            if (bVarB.b()) {
                int i27 = iMax + i12 + i16;
                d4.a aVarA = d4Var.a(bVarB, a0Var2 != null, i26, i27, i23, i25);
                iIntValue4 -= i11;
                i21 = i26 + 1;
                if (bVarB.a()) {
                    if (aVarA != null) {
                        long jB = aVarA.b();
                        if (!aVarA.c()) {
                            i27 = ((int) (jB & 4294967295L)) + i12 + i27;
                        }
                    }
                    i16 = i27;
                } else {
                    i17 = i10;
                    i20 = i15;
                    i16 = i27;
                    iMax = 0;
                }
            } else {
                i17 = i23;
                i21 = i26;
            }
            iIntValue2 = iIntValue4;
            iIntValue = iIntValue3;
            i18 = i15;
            i19 = i18;
        }
        return androidx.collection.k0.d(i16 - i12, i15);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long D(List<? extends androidx.compose.ui.layout.a0> list, int[] iArr, int[] iArr2, int i10, int i11, int i12, int i13, int i14, t4 t4Var) {
        if (list.isEmpty()) {
            return androidx.collection.k0.d(0, 0);
        }
        d4 d4Var = new d4(i13, t4Var, androidx.compose.ui.unit.d.a(0, i10, 0, Integer.MAX_VALUE), i14, i11, i12, null);
        androidx.compose.ui.layout.a0 a0Var = (androidx.compose.ui.layout.a0) CollectionsKt.b3(list, 0);
        int i15 = a0Var != null ? iArr2[0] : 0;
        int i16 = a0Var != null ? iArr[0] : 0;
        int i17 = 0;
        if (d4Var.b(list.size() > 1, 0, androidx.collection.k0.d(i10, Integer.MAX_VALUE), a0Var == null ? null : androidx.collection.k0.a(androidx.collection.k0.d(i16, i15)), 0, 0, 0, false, false).a()) {
            androidx.collection.k0 k0VarI = t4Var.i(a0Var != null, 0, 0);
            return androidx.collection.k0.d(k0VarI != null ? (int) (k0VarI.f6037a & 4294967295L) : 0, 0);
        }
        int size = list.size();
        int i18 = i10;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        while (true) {
            if (i19 >= size) {
                break;
            }
            int i24 = i18 - i16;
            int i25 = i19 + 1;
            int iMax = Math.max(i23, i15);
            androidx.compose.ui.layout.a0 a0Var2 = (androidx.compose.ui.layout.a0) CollectionsKt.b3(list, i25);
            int i26 = a0Var2 != null ? iArr2[i25] : 0;
            int i27 = a0Var2 != null ? iArr[i25] + i11 : 0;
            int i28 = i25 - i21;
            int i29 = i22;
            int i30 = i26;
            int i31 = i27;
            d4.b bVarB = d4Var.b(i19 + 2 < list.size(), i28, androidx.collection.k0.d(i24, Integer.MAX_VALUE), a0Var2 == null ? null : androidx.collection.k0.a(androidx.collection.k0.d(i27, i26)), i29, i17, iMax, false, false);
            if (bVarB.b()) {
                int i32 = iMax + i12 + i17;
                d4.a aVarA = d4Var.a(bVarB, a0Var2 != null, i29, i32, i24, i28);
                int i33 = i31 - i11;
                i22 = i29 + 1;
                if (bVarB.a()) {
                    if (aVarA != null) {
                        long jB = aVarA.b();
                        if (!aVarA.c()) {
                            i32 += ((int) (jB & 4294967295L)) + i12;
                        }
                    }
                    i17 = i32;
                    i20 = i25;
                } else {
                    i23 = 0;
                    i17 = i32;
                    i16 = i33;
                    i21 = i25;
                    i18 = i10;
                }
            } else {
                i18 = i24;
                i22 = i29;
                i23 = iMax;
                i16 = i31;
            }
            i19 = i25;
            i20 = i19;
            i15 = i30;
        }
        return androidx.collection.k0.d(i17 - i12, i20);
    }

    public static final int E(@qd.l androidx.compose.ui.layout.a0 a0Var, boolean z10, int i10) {
        return z10 ? a0Var.U0(i10) : a0Var.K0(i10);
    }

    private static final int F(List<? extends androidx.compose.ui.layout.a0> list, Function3<? super androidx.compose.ui.layout.a0, ? super Integer, ? super Integer, Integer> function3, int i10, int i11, int i12) {
        int size = list.size();
        int i13 = 0;
        int iMax = 0;
        int i14 = 0;
        int i15 = 0;
        while (i13 < size) {
            int iIntValue = function3.r(list.get(i13), Integer.valueOf(i13), Integer.valueOf(i10)).intValue() + i11;
            int i16 = i13 + 1;
            if (i16 - i14 == i12 || i16 == list.size()) {
                iMax = Math.max(iMax, (i15 + iIntValue) - i11);
                i15 = 0;
                i14 = i13;
            } else {
                i15 += iIntValue;
            }
            i13 = i16;
        }
        return iMax;
    }

    public static final long G(@qd.l androidx.compose.ui.layout.e1 e1Var, @qd.l w4 w4Var, long j10, @qd.l Function1<? super androidx.compose.ui.layout.t2, Unit> function1) {
        e4 e4VarI;
        if (y8.e(y8.c(e1Var)) == 0.0f) {
            b9 b9VarC = y8.c(e1Var);
            if (((b9VarC == null || (e4VarI = b9VarC.i()) == null) ? null : Float.valueOf(e4VarI.d())) == null) {
                androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
                function1.invoke(t2VarZ0);
                return androidx.collection.k0.d(w4Var.k(t2VarZ0), w4Var.h(t2VarZ0));
            }
        }
        int iU0 = w4Var.i() ? e1Var.U0(Integer.MAX_VALUE) : e1Var.K0(Integer.MAX_VALUE);
        return androidx.collection.k0.d(iU0, w4Var.i() ? e1Var.K0(iU0) : e1Var.U0(iU0));
    }

    @o2
    private static final int H(List<? extends androidx.compose.ui.layout.a0> list, Function3<? super androidx.compose.ui.layout.a0, ? super Integer, ? super Integer, Integer> function3, Function3<? super androidx.compose.ui.layout.a0, ? super Integer, ? super Integer, Integer> function32, int i10, int i11, int i12, int i13, int i14, t4 t4Var) {
        List<? extends androidx.compose.ui.layout.a0> list2 = list;
        int i15 = i13;
        int i16 = i14;
        if (list2.isEmpty()) {
            return 0;
        }
        int size = list2.size();
        int[] iArr = new int[size];
        int size2 = list2.size();
        int[] iArr2 = new int[size2];
        int size3 = list2.size();
        for (int i17 = 0; i17 < size3; i17++) {
            androidx.compose.ui.layout.a0 a0Var = list2.get(i17);
            int iIntValue = function3.r(a0Var, Integer.valueOf(i17), Integer.valueOf(i10)).intValue();
            iArr[i17] = iIntValue;
            iArr2[i17] = function32.r(a0Var, Integer.valueOf(i17), Integer.valueOf(iIntValue)).intValue();
        }
        int i18 = Integer.MAX_VALUE;
        if (i16 != Integer.MAX_VALUE && i15 != Integer.MAX_VALUE) {
            i18 = i15 * i16;
        }
        int i19 = 1;
        int iMin = Math.min(i18 - (((i18 >= list2.size() || !(t4Var.p() == p4.a.ExpandIndicator || t4Var.p() == p4.a.ExpandOrCollapseIndicator)) && (i18 < list2.size() || i16 < t4Var.m() || t4Var.p() != p4.a.ExpandOrCollapseIndicator)) ? 0 : 1), list2.size());
        int size4 = ((list2.size() - 1) * i11) + ArraysKt.tw(iArr);
        if (size2 == 0) {
            throw new NoSuchElementException();
        }
        int i20 = iArr2[0];
        int iMe = ArraysKt.Me(iArr2);
        if (1 <= iMe) {
            int i21 = 1;
            while (true) {
                int i22 = iArr2[i21];
                if (i20 < i22) {
                    i20 = i22;
                }
                if (i21 == iMe) {
                    break;
                }
                i21++;
            }
        }
        if (size == 0) {
            throw new NoSuchElementException();
        }
        int i23 = iArr[0];
        int iMe2 = ArraysKt.Me(iArr);
        if (1 <= iMe2) {
            while (true) {
                int i24 = iArr[i19];
                if (i23 < i24) {
                    i23 = i24;
                }
                if (i19 == iMe2) {
                    break;
                }
                i19++;
            }
        }
        int i25 = i23;
        int i26 = size4;
        while (i25 <= size4 && i20 != i10) {
            i26 = (i25 + size4) / 2;
            long jD = D(list2, iArr, iArr2, i26, i11, i12, i15, i16, t4Var);
            i20 = (int) (jD >> 32);
            int i27 = (int) (4294967295L & jD);
            if (i20 > i10 || i27 < iMin) {
                i25 = i26 + 1;
                if (i25 > size4) {
                    return i25;
                }
            } else {
                if (i20 >= i10) {
                    return i26;
                }
                size4 = i26 - 1;
            }
            list2 = list;
            i15 = i13;
            i16 = i14;
        }
        return i26;
    }

    @qd.l
    public static final androidx.compose.ui.layout.g1 I(@qd.l androidx.compose.ui.layout.h1 h1Var, long j10, int i10, int i11, @qd.l int[] iArr, @qd.l final androidx.compose.runtime.collection.d<androidx.compose.ui.layout.g1> dVar, @qd.l w4 w4Var, @qd.l int[] iArr2) {
        int iO;
        int i12;
        int i13;
        boolean zI = w4Var.i();
        t.n nVarQ = w4Var.q();
        t.e eVarU = w4Var.u();
        if (zI) {
            int iJ = ((dVar.J() - 1) * h1Var.f8(nVarQ.a())) + i11;
            int iQ = androidx.compose.ui.unit.c.q(j10);
            iO = androidx.compose.ui.unit.c.o(j10);
            if (iJ < iQ) {
                iJ = iQ;
            }
            if (iJ <= iO) {
                iO = iJ;
            }
            nVarQ.f(h1Var, iO, iArr, iArr2);
        } else {
            int iJ2 = ((dVar.J() - 1) * h1Var.f8(eVarU.a())) + i11;
            int iQ2 = androidx.compose.ui.unit.c.q(j10);
            int iO2 = androidx.compose.ui.unit.c.o(j10);
            if (iJ2 < iQ2) {
                iJ2 = iQ2;
            }
            int i14 = iJ2 > iO2 ? iO2 : iJ2;
            eVarU.c(h1Var, i14, iArr, h1Var.getLayoutDirection(), iArr2);
            iO = i14;
        }
        int iR = androidx.compose.ui.unit.c.r(j10);
        int iP = androidx.compose.ui.unit.c.p(j10);
        if (i10 < iR) {
            i10 = iR;
        }
        if (i10 <= iP) {
            iP = i10;
        }
        if (zI) {
            i13 = iP;
            i12 = iO;
        } else {
            i12 = iP;
            i13 = iO;
        }
        return androidx.compose.ui.layout.h1.h8(h1Var, i13, i12, null, new Function1() { // from class: androidx.compose.foundation.layout.i4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o4.J(dVar, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(androidx.compose.runtime.collection.d dVar, t2.a aVar) {
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((androidx.compose.ui.layout.g1) objArr[i10]).y();
        }
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 18592, key = 1479255111, startOffset = 17514)
    @qd.l
    @androidx.compose.runtime.q
    @PublishedApi
    public static final androidx.compose.ui.layout.f1 K(@qd.l t.e eVar, @qd.l t.n nVar, int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1479255111, i11, -1, "androidx.compose.foundation.layout.rowMeasurementHelper (FlowLayout.kt:439)");
        }
        boolean z10 = ((((i11 & 14) ^ 6) > 4 && h0Var.M(eVar)) || (i11 & 6) == 4) | ((((i11 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(nVar)) || (i11 & 48) == 32) | ((((i11 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.T(i10)) || (i11 & androidx.media3.exoplayer.i5.R0) == 256);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            float fA = eVar.a();
            a2 a2Var = f10300a;
            float fA2 = nVar.a();
            n5.f10272g.getClass();
            objR0 = new b(new g5(true, eVar, nVar, fA, a2Var, fA2, i10, Integer.MAX_VALUE, n5.f10274i.b(), null));
            h0Var.h0(objR0);
        }
        androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f1Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 19679, key = -2010142641, startOffset = 18652)
    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.layout.m1 L(@qd.l t.e eVar, @qd.l t.n nVar, @qd.l e.c cVar, int i10, int i11, @qd.l t4 t4Var, @qd.m androidx.compose.runtime.h0 h0Var, int i12) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2010142641, i12, -1, "androidx.compose.foundation.layout.rowMeasurementMultiContentHelper (FlowLayout.kt:470)");
        }
        boolean zM = ((((i12 & 14) ^ 6) > 4 && h0Var.M(eVar)) || (i12 & 6) == 4) | ((((i12 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(nVar)) || (i12 & 48) == 32) | ((((i12 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(cVar)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | ((((i12 & 7168) ^ 3072) > 2048 && h0Var.T(i10)) || (i12 & 3072) == 2048) | ((((57344 & i12) ^ 24576) > 16384 && h0Var.T(i11)) || (i12 & 24576) == 16384) | h0Var.M(t4Var);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            float fA = eVar.a();
            a2.f9734a.getClass();
            g5 g5Var = new g5(true, eVar, nVar, fA, new a2.d(cVar), nVar.a(), i10, i11, t4Var, null);
            h0Var.h0(g5Var);
            objR0 = g5Var;
        }
        g5 g5Var2 = (g5) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return g5Var2;
    }

    private static final androidx.compose.ui.layout.e1 M(Iterator<? extends androidx.compose.ui.layout.e1> it, u4 u4Var) {
        try {
            if (!(it instanceof j1)) {
                return it.next();
            }
            Intrinsics.m(u4Var);
            return ((j1) it).b(u4Var);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Unit d(Ref.ObjectRef objectRef, androidx.compose.ui.layout.t2 t2Var) {
        objectRef.f108336a = t2Var;
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Unit f(Ref.ObjectRef objectRef, androidx.compose.ui.layout.t2 t2Var) {
        objectRef.f108336a = t2Var;
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    @o2
    @androidx.compose.runtime.internal.k0(endOffset = 10216, key = -1944405121, startOffset = 8987)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @Deprecated(message = "The overflow parameter has been deprecated")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(@qd.m androidx.compose.ui.g0 g0Var, @qd.m t.n nVar, @qd.m t.e eVar, @qd.m e.b bVar, int i10, int i11, @qd.m w3 w3Var, @qd.l final Function3<? super b4, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13) {
        int i14;
        t.n nVar2;
        int i15;
        int i16;
        e.b bVarU;
        int i17;
        int i18;
        int i19;
        int i20;
        final androidx.compose.ui.g0 g0Var2;
        final t.e eVar2;
        final t.n nVar3;
        androidx.compose.runtime.h0 h0Var2;
        final int i21;
        final int i22;
        final w3 w3Var2;
        androidx.compose.runtime.o7 o7VarC0;
        int i23;
        t.e eVarW;
        w3 w3Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1944405121);
        int i24 = i13 & 1;
        if (i24 != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i14 = (h0VarA0.M(g0Var) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        int i25 = i13 & 2;
        if (i25 != 0) {
            i14 |= 48;
        } else {
            if ((i12 & 48) == 0) {
                nVar2 = nVar;
                i14 |= h0VarA0.M(nVar2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i14 |= h0VarA0.M(eVar) ? 256 : 128;
                }
                i16 = i13 & 8;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i12 & 3072) == 0) {
                        bVarU = bVar;
                        i14 |= h0VarA0.M(bVarU) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 != 0) {
                        if ((i12 & 24576) == 0) {
                            i18 = i10;
                            i14 |= h0VarA0.T(i18) ? 16384 : 8192;
                        }
                        i19 = i13 & 32;
                        if (i19 != 0) {
                            i14 |= n.c.f61245m;
                        } else if ((i12 & n.c.f61245m) == 0) {
                            i14 |= h0VarA0.T(i11) ? 131072 : 65536;
                        }
                        i20 = i13 & 64;
                        if (i20 != 0) {
                            i14 |= 1572864;
                        } else if ((i12 & 1572864) == 0) {
                            i14 |= h0VarA0.M(w3Var) ? 1048576 : 524288;
                        }
                        if ((i12 & 12582912) == 0) {
                            i14 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                        }
                        if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                            androidx.compose.ui.g0 g0Var3 = i24 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            t.n nVarY = i25 != 0 ? t.f10416a.y() : nVar2;
                            if (i15 != 0) {
                                eVarW = t.f10416a.w();
                                i23 = i16;
                            } else {
                                i23 = i16;
                                eVarW = eVar;
                            }
                            if (i23 != 0) {
                                bVarU = androidx.compose.ui.e.f31990a.u();
                            }
                            int i26 = i17 != 0 ? Integer.MAX_VALUE : i18;
                            int i27 = i19 != 0 ? Integer.MAX_VALUE : i11;
                            if (i20 != 0) {
                                w3.f10599g.getClass();
                                w3Var3 = w3.f10602j;
                            } else {
                                w3Var3 = w3Var;
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1944405121, i14, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:213)");
                            }
                            int i28 = 3670016 & i14;
                            boolean z10 = i28 == 1048576;
                            Object objR0 = h0VarA0.r0();
                            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = w3Var3.b();
                                h0VarA0.h0(objR0);
                            }
                            t4 t4Var = (t4) objR0;
                            androidx.compose.ui.layout.m1 m1VarY = y(nVarY, eVarW, bVarU, i26, i27, t4Var, h0VarA0, (i14 >> 3) & androidx.media3.extractor.f1.f55370l);
                            boolean z11 = ((29360128 & i14) == 8388608) | (i28 == 1048576) | ((i14 & org.objectweb.asm.w.f117652d) == 131072);
                            Object objR02 = h0VarA0.r0();
                            if (!z11) {
                                Object obj = objR02;
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(new androidx.compose.runtime.internal.z(-1720407857, true, new Function2() { // from class: androidx.compose.foundation.layout.f4
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj2, Object obj3) {
                                            return o4.l(function3, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                        }
                                    }));
                                    w3Var3.a(t4Var, arrayList);
                                    h0VarA0.h0(arrayList);
                                    obj = arrayList;
                                }
                                Function2<androidx.compose.runtime.h0, Integer, Unit> function2E = androidx.compose.ui.layout.s0.e((List) obj);
                                boolean zM = h0VarA0.M(m1VarY);
                                Object objR03 = h0VarA0.r0();
                                if (zM || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR03 = new androidx.compose.ui.layout.n1(m1VarY);
                                    h0VarA0.h0(objR03);
                                }
                                androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR03;
                                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var3);
                                g.a aVar = androidx.compose.ui.node.g.S;
                                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
                                androidx.compose.animation.h0.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
                                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, androidx.compose.foundation.q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                                ((androidx.compose.runtime.internal.z) function2E).invoke(h0VarA0, 0);
                                h0VarA0.y();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var2 = g0Var3;
                                h0Var2 = h0VarA0;
                                eVar2 = eVarW;
                                i21 = i26;
                                i22 = i27;
                                w3Var2 = w3Var3;
                                nVar3 = nVarY;
                            }
                        } else {
                            h0VarA0.E();
                            g0Var2 = g0Var;
                            eVar2 = eVar;
                            nVar3 = nVar2;
                            h0Var2 = h0VarA0;
                            i21 = i18;
                            i22 = i11;
                            w3Var2 = w3Var;
                        }
                        final e.b bVar2 = bVarU;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.layout.g4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return o4.m(g0Var2, nVar3, eVar2, bVar2, i21, i22, w3Var2, function3, i12, i13, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i14 |= 24576;
                    i18 = i10;
                    i19 = i13 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i13 & 64;
                    if (i20 != 0) {
                    }
                    if ((i12 & 12582912) == 0) {
                    }
                    if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                    }
                    final e.b bVar22 = bVarU;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                bVarU = bVar;
                i17 = i13 & 16;
                if (i17 != 0) {
                }
                i18 = i10;
                i19 = i13 & 32;
                if (i19 != 0) {
                }
                i20 = i13 & 64;
                if (i20 != 0) {
                }
                if ((i12 & 12582912) == 0) {
                }
                if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                }
                final e.b bVar222 = bVarU;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            i16 = i13 & 8;
            if (i16 != 0) {
            }
            bVarU = bVar;
            i17 = i13 & 16;
            if (i17 != 0) {
            }
            i18 = i10;
            i19 = i13 & 32;
            if (i19 != 0) {
            }
            i20 = i13 & 64;
            if (i20 != 0) {
            }
            if ((i12 & 12582912) == 0) {
            }
            if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
            }
            final e.b bVar2222 = bVarU;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        nVar2 = nVar;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        i16 = i13 & 8;
        if (i16 != 0) {
        }
        bVarU = bVar;
        i17 = i13 & 16;
        if (i17 != 0) {
        }
        i18 = i10;
        i19 = i13 & 32;
        if (i19 != 0) {
        }
        i20 = i13 & 64;
        if (i20 != 0) {
        }
        if ((i12 & 12582912) == 0) {
        }
        if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
        }
        final e.b bVar22222 = bVarU;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dd  */
    @androidx.compose.runtime.internal.k0(endOffset = 12165, key = 1371845627, startOffset = 11540)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.m androidx.compose.ui.g0 g0Var, @qd.m t.n nVar, @qd.m t.e eVar, @qd.m e.b bVar, int i10, int i11, @qd.l final Function3<? super b4, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13) {
        androidx.compose.ui.g0 g0Var2;
        int i14;
        t.n nVar2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        androidx.compose.runtime.h0 h0Var2;
        final e.b bVar2;
        final androidx.compose.ui.g0 g0Var3;
        final t.n nVar3;
        final int i21;
        final t.e eVar2;
        androidx.compose.runtime.o7 o7VarC0;
        int i22;
        t.n nVarY;
        int i23;
        e.b bVarU;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1371845627);
        int i24 = i13 & 1;
        if (i24 != 0) {
            i14 = i12 | 6;
            g0Var2 = g0Var;
        } else if ((i12 & 6) == 0) {
            g0Var2 = g0Var;
            i14 = (h0VarA0.M(g0Var2) ? 4 : 2) | i12;
        } else {
            g0Var2 = g0Var;
            i14 = i12;
        }
        int i25 = i13 & 2;
        if (i25 != 0) {
            i14 |= 48;
        } else {
            if ((i12 & 48) == 0) {
                nVar2 = nVar;
                i14 |= h0VarA0.M(nVar2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i14 |= h0VarA0.M(eVar) ? 256 : 128;
                }
                i16 = i13 & 8;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i12 & 3072) == 0) {
                        i14 |= h0VarA0.M(bVar) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 == 0) {
                        i14 |= 24576;
                    } else {
                        if ((i12 & 24576) == 0) {
                            i18 = i10;
                            i14 |= h0VarA0.T(i18) ? 16384 : 8192;
                        }
                        i19 = i13 & 32;
                        if (i19 == 0) {
                            if ((196608 & i12) == 0) {
                                i20 = i11;
                                i14 |= h0VarA0.T(i20) ? 131072 : 65536;
                            }
                            if ((i12 & 1572864) == 0) {
                                i14 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                            }
                            if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                bVar2 = bVar;
                                g0Var3 = g0Var2;
                                nVar3 = nVar2;
                                i21 = i20;
                                eVar2 = eVar;
                            } else {
                                androidx.compose.ui.g0 g0Var4 = i24 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i25 != 0) {
                                    nVarY = t.f10416a.y();
                                    i22 = i16;
                                } else {
                                    i22 = i16;
                                    nVarY = nVar2;
                                }
                                t.e eVarW = i15 != 0 ? t.f10416a.w() : eVar;
                                if (i22 != 0) {
                                    bVarU = androidx.compose.ui.e.f31990a.u();
                                    i23 = i17;
                                } else {
                                    i23 = i17;
                                    bVarU = bVar;
                                }
                                if (i23 != 0) {
                                    i18 = Integer.MAX_VALUE;
                                }
                                int i26 = i19 != 0 ? Integer.MAX_VALUE : i20;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1371845627, i14, -1, "androidx.compose.foundation.layout.FlowColumn (FlowLayout.kt:271)");
                                }
                                w3.f10599g.getClass();
                                h0Var2 = h0VarA0;
                                j(g0Var4, nVarY, eVarW, bVarU, i18, i26, w3.f10602j, function3, h0Var2, (i14 & 14) | 1572864 | (i14 & org.objectweb.asm.w.Y1) | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | ((i14 << 3) & 29360128), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                nVar3 = nVarY;
                                eVar2 = eVarW;
                                bVar2 = bVarU;
                                i21 = i26;
                            }
                            final int i27 = i18;
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.layout.h4
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o4.n(g0Var3, nVar3, eVar2, bVar2, i27, i21, function3, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i14 |= n.c.f61245m;
                        i20 = i11;
                        if ((i12 & 1572864) == 0) {
                        }
                        if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                        }
                        final int i272 = i18;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i10;
                    i19 = i13 & 32;
                    if (i19 == 0) {
                    }
                    i20 = i11;
                    if ((i12 & 1572864) == 0) {
                    }
                    if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                    }
                    final int i2722 = i18;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i17 = i13 & 16;
                if (i17 == 0) {
                }
                i18 = i10;
                i19 = i13 & 32;
                if (i19 == 0) {
                }
                i20 = i11;
                if ((i12 & 1572864) == 0) {
                }
                if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                }
                final int i27222 = i18;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            i16 = i13 & 8;
            if (i16 != 0) {
            }
            i17 = i13 & 16;
            if (i17 == 0) {
            }
            i18 = i10;
            i19 = i13 & 32;
            if (i19 == 0) {
            }
            i20 = i11;
            if ((i12 & 1572864) == 0) {
            }
            if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
            }
            final int i272222 = i18;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        nVar2 = nVar;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        i16 = i13 & 8;
        if (i16 != 0) {
        }
        i17 = i13 & 16;
        if (i17 == 0) {
        }
        i18 = i10;
        i19 = i13 & 32;
        if (i19 == 0) {
        }
        i20 = i11;
        if ((i12 & 1572864) == 0) {
        }
        if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
        }
        final int i2722222 = i18;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 10028, key = -1720407857, startOffset = 9991)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit l(Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1720407857, i10, -1, "androidx.compose.foundation.layout.FlowColumn.<anonymous>.<anonymous> (FlowLayout.kt:227)");
            }
            function3.r(c4.f9811b, h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.g0 g0Var, t.n nVar, t.e eVar, e.b bVar, int i10, int i11, w3 w3Var, Function3 function3, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        j(g0Var, nVar, eVar, bVar, i10, i11, w3Var, function3, h0Var, androidx.compose.runtime.n6.a(i12 | 1), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(androidx.compose.ui.g0 g0Var, t.n nVar, t.e eVar, e.b bVar, int i10, int i11, Function3 function3, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        k(g0Var, nVar, eVar, bVar, i10, i11, function3, h0Var, androidx.compose.runtime.n6.a(i12 | 1), i13);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fd  */
    @o2
    @androidx.compose.runtime.internal.k0(endOffset = 5251, key = -1956591841, startOffset = 4053)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @Deprecated(message = "The overflow parameter has been deprecated")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o(@qd.m androidx.compose.ui.g0 g0Var, @qd.m t.e eVar, @qd.m t.n nVar, @qd.m e.c cVar, int i10, int i11, @qd.m n5 n5Var, @qd.l final Function3<? super s5, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13) {
        int i14;
        t.e eVar2;
        int i15;
        int i16;
        e.c cVarW;
        int i17;
        int i18;
        int i19;
        int i20;
        final androidx.compose.ui.g0 g0Var2;
        final t.n nVar2;
        final t.e eVar3;
        androidx.compose.runtime.h0 h0Var2;
        final int i21;
        final int i22;
        final n5 n5Var2;
        androidx.compose.runtime.o7 o7VarC0;
        int i23;
        t.n nVarY;
        n5 n5Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1956591841);
        int i24 = i13 & 1;
        if (i24 != 0) {
            i14 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i14 = (h0VarA0.M(g0Var) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        int i25 = i13 & 2;
        if (i25 != 0) {
            i14 |= 48;
        } else {
            if ((i12 & 48) == 0) {
                eVar2 = eVar;
                i14 |= h0VarA0.M(eVar2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i14 |= h0VarA0.M(nVar) ? 256 : 128;
                }
                i16 = i13 & 8;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i12 & 3072) == 0) {
                        cVarW = cVar;
                        i14 |= h0VarA0.M(cVarW) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 != 0) {
                        if ((i12 & 24576) == 0) {
                            i18 = i10;
                            i14 |= h0VarA0.T(i18) ? 16384 : 8192;
                        }
                        i19 = i13 & 32;
                        if (i19 != 0) {
                            i14 |= n.c.f61245m;
                        } else if ((i12 & n.c.f61245m) == 0) {
                            i14 |= h0VarA0.T(i11) ? 131072 : 65536;
                        }
                        i20 = i13 & 64;
                        if (i20 != 0) {
                            i14 |= 1572864;
                        } else if ((i12 & 1572864) == 0) {
                            i14 |= h0VarA0.M(n5Var) ? 1048576 : 524288;
                        }
                        if ((i12 & 12582912) == 0) {
                            i14 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                        }
                        if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                            androidx.compose.ui.g0 g0Var3 = i24 != 0 ? androidx.compose.ui.g0.O : g0Var;
                            t.e eVarW = i25 != 0 ? t.f10416a.w() : eVar2;
                            if (i15 != 0) {
                                nVarY = t.f10416a.y();
                                i23 = i16;
                            } else {
                                i23 = i16;
                                nVarY = nVar;
                            }
                            if (i23 != 0) {
                                cVarW = androidx.compose.ui.e.f31990a.w();
                            }
                            int i26 = i17 != 0 ? Integer.MAX_VALUE : i18;
                            int i27 = i19 != 0 ? Integer.MAX_VALUE : i11;
                            if (i20 != 0) {
                                n5.f10272g.getClass();
                                n5Var3 = n5.f10275j;
                            } else {
                                n5Var3 = n5Var;
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1956591841, i14, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:99)");
                            }
                            int i28 = 3670016 & i14;
                            boolean z10 = i28 == 1048576;
                            Object objR0 = h0VarA0.r0();
                            if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = n5Var3.b();
                                h0VarA0.h0(objR0);
                            }
                            t4 t4Var = (t4) objR0;
                            androidx.compose.ui.layout.m1 m1VarL = L(eVarW, nVarY, cVarW, i26, i27, t4Var, h0VarA0, (i14 >> 3) & androidx.media3.extractor.f1.f55370l);
                            boolean z11 = ((29360128 & i14) == 8388608) | (i28 == 1048576) | ((i14 & org.objectweb.asm.w.f117652d) == 131072);
                            Object objR02 = h0VarA0.r0();
                            if (!z11) {
                                Object obj = objR02;
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(new androidx.compose.runtime.internal.z(-1192950673, true, new Function2() { // from class: androidx.compose.foundation.layout.l4
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj2, Object obj3) {
                                            return o4.q(function3, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                        }
                                    }));
                                    n5Var3.a(t4Var, arrayList);
                                    h0VarA0.h0(arrayList);
                                    obj = arrayList;
                                }
                                Function2<androidx.compose.runtime.h0, Integer, Unit> function2E = androidx.compose.ui.layout.s0.e((List) obj);
                                boolean zM = h0VarA0.M(m1VarL);
                                Object objR03 = h0VarA0.r0();
                                if (zM || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR03 = new androidx.compose.ui.layout.n1(m1VarL);
                                    h0VarA0.h0(objR03);
                                }
                                androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR03;
                                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var3);
                                g.a aVar = androidx.compose.ui.node.g.S;
                                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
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
                                androidx.compose.animation.h0.a(aVar, h0VarA0, f1Var, h0VarA0, z0VarU);
                                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, androidx.compose.foundation.q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                                ((androidx.compose.runtime.internal.z) function2E).invoke(h0VarA0, 0);
                                h0VarA0.y();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var2 = g0Var3;
                                h0Var2 = h0VarA0;
                                nVar2 = nVarY;
                                i21 = i26;
                                i22 = i27;
                                n5Var2 = n5Var3;
                                eVar3 = eVarW;
                            }
                        } else {
                            h0VarA0.E();
                            g0Var2 = g0Var;
                            nVar2 = nVar;
                            eVar3 = eVar2;
                            h0Var2 = h0VarA0;
                            i21 = i18;
                            i22 = i11;
                            n5Var2 = n5Var;
                        }
                        final e.c cVar2 = cVarW;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.layout.m4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj2, Object obj3) {
                                    return o4.r(g0Var2, eVar3, nVar2, cVar2, i21, i22, n5Var2, function3, i12, i13, (androidx.compose.runtime.h0) obj2, ((Integer) obj3).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i14 |= 24576;
                    i18 = i10;
                    i19 = i13 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i13 & 64;
                    if (i20 != 0) {
                    }
                    if ((i12 & 12582912) == 0) {
                    }
                    if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                    }
                    final e.c cVar22 = cVarW;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                cVarW = cVar;
                i17 = i13 & 16;
                if (i17 != 0) {
                }
                i18 = i10;
                i19 = i13 & 32;
                if (i19 != 0) {
                }
                i20 = i13 & 64;
                if (i20 != 0) {
                }
                if ((i12 & 12582912) == 0) {
                }
                if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                }
                final e.c cVar222 = cVarW;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            i16 = i13 & 8;
            if (i16 != 0) {
            }
            cVarW = cVar;
            i17 = i13 & 16;
            if (i17 != 0) {
            }
            i18 = i10;
            i19 = i13 & 32;
            if (i19 != 0) {
            }
            i20 = i13 & 64;
            if (i20 != 0) {
            }
            if ((i12 & 12582912) == 0) {
            }
            if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
            }
            final e.c cVar2222 = cVarW;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        eVar2 = eVar;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        i16 = i13 & 8;
        if (i16 != 0) {
        }
        cVarW = cVar;
        i17 = i13 & 16;
        if (i17 != 0) {
        }
        i18 = i10;
        i19 = i13 & 32;
        if (i19 != 0) {
        }
        i20 = i13 & 64;
        if (i20 != 0) {
        }
        if ((i12 & 12582912) == 0) {
        }
        if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
        }
        final e.c cVar22222 = cVarW;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dd  */
    @androidx.compose.runtime.internal.k0(endOffset = 7530, key = -1303174015, startOffset = 6931)
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(@qd.m androidx.compose.ui.g0 g0Var, @qd.m t.e eVar, @qd.m t.n nVar, @qd.m e.c cVar, int i10, int i11, @qd.l final Function3<? super s5, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i12, final int i13) {
        androidx.compose.ui.g0 g0Var2;
        int i14;
        t.e eVar2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        androidx.compose.runtime.h0 h0Var2;
        final e.c cVar2;
        final androidx.compose.ui.g0 g0Var3;
        final t.e eVar3;
        final int i21;
        final t.n nVar2;
        androidx.compose.runtime.o7 o7VarC0;
        int i22;
        t.e eVarW;
        int i23;
        e.c cVarW;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1303174015);
        int i24 = i13 & 1;
        if (i24 != 0) {
            i14 = i12 | 6;
            g0Var2 = g0Var;
        } else if ((i12 & 6) == 0) {
            g0Var2 = g0Var;
            i14 = (h0VarA0.M(g0Var2) ? 4 : 2) | i12;
        } else {
            g0Var2 = g0Var;
            i14 = i12;
        }
        int i25 = i13 & 2;
        if (i25 != 0) {
            i14 |= 48;
        } else {
            if ((i12 & 48) == 0) {
                eVar2 = eVar;
                i14 |= h0VarA0.M(eVar2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    i14 |= h0VarA0.M(nVar) ? 256 : 128;
                }
                i16 = i13 & 8;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i12 & 3072) == 0) {
                        i14 |= h0VarA0.M(cVar) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 == 0) {
                        i14 |= 24576;
                    } else {
                        if ((i12 & 24576) == 0) {
                            i18 = i10;
                            i14 |= h0VarA0.T(i18) ? 16384 : 8192;
                        }
                        i19 = i13 & 32;
                        if (i19 == 0) {
                            if ((196608 & i12) == 0) {
                                i20 = i11;
                                i14 |= h0VarA0.T(i20) ? 131072 : 65536;
                            }
                            if ((i12 & 1572864) == 0) {
                                i14 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                            }
                            if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                cVar2 = cVar;
                                g0Var3 = g0Var2;
                                eVar3 = eVar2;
                                i21 = i20;
                                nVar2 = nVar;
                            } else {
                                androidx.compose.ui.g0 g0Var4 = i24 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i25 != 0) {
                                    eVarW = t.f10416a.w();
                                    i22 = i16;
                                } else {
                                    i22 = i16;
                                    eVarW = eVar2;
                                }
                                t.n nVarY = i15 != 0 ? t.f10416a.y() : nVar;
                                if (i22 != 0) {
                                    cVarW = androidx.compose.ui.e.f31990a.w();
                                    i23 = i17;
                                } else {
                                    i23 = i17;
                                    cVarW = cVar;
                                }
                                if (i23 != 0) {
                                    i18 = Integer.MAX_VALUE;
                                }
                                int i26 = i19 != 0 ? Integer.MAX_VALUE : i20;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-1303174015, i14, -1, "androidx.compose.foundation.layout.FlowRow (FlowLayout.kt:162)");
                                }
                                n5.f10272g.getClass();
                                h0Var2 = h0VarA0;
                                o(g0Var4, eVarW, nVarY, cVarW, i18, i26, n5.f10275j, function3, h0Var2, (i14 & 14) | 1572864 | (i14 & org.objectweb.asm.w.Y1) | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | ((i14 << 3) & 29360128), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                eVar3 = eVarW;
                                nVar2 = nVarY;
                                cVar2 = cVarW;
                                i21 = i26;
                            }
                            final int i27 = i18;
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.layout.n4
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return o4.s(g0Var3, eVar3, nVar2, cVar2, i27, i21, function3, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i14 |= n.c.f61245m;
                        i20 = i11;
                        if ((i12 & 1572864) == 0) {
                        }
                        if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                        }
                        final int i272 = i18;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i10;
                    i19 = i13 & 32;
                    if (i19 == 0) {
                    }
                    i20 = i11;
                    if ((i12 & 1572864) == 0) {
                    }
                    if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                    }
                    final int i2722 = i18;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i17 = i13 & 16;
                if (i17 == 0) {
                }
                i18 = i10;
                i19 = i13 & 32;
                if (i19 == 0) {
                }
                i20 = i11;
                if ((i12 & 1572864) == 0) {
                }
                if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                }
                final int i27222 = i18;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            i16 = i13 & 8;
            if (i16 != 0) {
            }
            i17 = i13 & 16;
            if (i17 == 0) {
            }
            i18 = i10;
            i19 = i13 & 32;
            if (i19 == 0) {
            }
            i20 = i11;
            if ((i12 & 1572864) == 0) {
            }
            if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
            }
            final int i272222 = i18;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        eVar2 = eVar;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        i16 = i13 & 8;
        if (i16 != 0) {
        }
        i17 = i13 & 16;
        if (i17 == 0) {
        }
        i18 = i10;
        i19 = i13 & 32;
        if (i19 == 0) {
        }
        i20 = i11;
        if ((i12 & 1572864) == 0) {
        }
        if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
        }
        final int i2722222 = i18;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 5062, key = -1192950673, startOffset = 5028)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit q(Function3 function3, androidx.compose.runtime.h0 h0Var, int i10) {
        if (h0Var.r((i10 & 3) != 2, i10 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1192950673, i10, -1, "androidx.compose.foundation.layout.FlowRow.<anonymous>.<anonymous> (FlowLayout.kt:113)");
            }
            function3.r(t5.f10465b, h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.compose.ui.g0 g0Var, t.e eVar, t.n nVar, e.c cVar, int i10, int i11, n5 n5Var, Function3 function3, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        o(g0Var, eVar, nVar, cVar, i10, i11, n5Var, function3, h0Var, androidx.compose.runtime.n6.a(i12 | 1), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.ui.g0 g0Var, t.e eVar, t.n nVar, e.c cVar, int i10, int i11, Function3 function3, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        p(g0Var, eVar, nVar, cVar, i10, i11, function3, h0Var, androidx.compose.runtime.n6.a(i12 | 1), i13);
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final androidx.compose.ui.layout.g1 u(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l w4 w4Var, @qd.l Iterator<? extends androidx.compose.ui.layout.e1> it, float f10, float f11, long j10, int i10, int i11, @qd.l t4 t4Var) {
        int i12;
        d4.a aVarA;
        androidx.collection.a2 a2Var;
        int i13;
        int i14;
        androidx.compose.ui.layout.h1 h1Var2;
        w4 w4Var2;
        int[] iArr;
        int[] iArr2;
        long j11;
        int height;
        int width;
        int i15;
        androidx.collection.a2 a2Var2;
        androidx.collection.k0 k0VarA;
        Integer num;
        int iMin;
        androidx.collection.y1 y1Var;
        androidx.collection.y1 y1Var2;
        androidx.collection.b2 b2Var;
        int i16;
        Integer numValueOf;
        int i17;
        d4.a aVar;
        int i18;
        int i19;
        int i20;
        e4 e4VarI;
        androidx.compose.ui.layout.h1 h1Var3 = h1Var;
        w4 w4Var3 = w4Var;
        Iterator<? extends androidx.compose.ui.layout.e1> it2 = it;
        androidx.compose.runtime.collection.d dVar = new androidx.compose.runtime.collection.d(new androidx.compose.ui.layout.g1[16], 0);
        int iP = androidx.compose.ui.unit.c.p(j10);
        int iR = androidx.compose.ui.unit.c.r(j10);
        int iO = androidx.compose.ui.unit.c.o(j10);
        androidx.collection.a2 a2VarJ = androidx.collection.r0.j();
        ArrayList arrayList = new ArrayList();
        int iCeil = (int) Math.ceil(h1Var3.va(f10));
        int iCeil2 = (int) Math.ceil(h1Var3.va(f11));
        long jA = androidx.compose.ui.unit.d.a(0, iP, 0, iO);
        long jQ = w7.q(w7.f(jA, 0, 0, 0, 0, 14, null), w4Var3.i() ? e7.Horizontal : e7.Vertical);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        u4 u4Var = it2 instanceof j1 ? new u4(0, 0, h1Var3.I4(iP), h1Var3.I4(iO), null) : null;
        androidx.compose.ui.layout.e1 e1VarM = !it2.hasNext() ? null : M(it2, u4Var);
        androidx.collection.k0 k0VarA2 = e1VarM != null ? androidx.collection.k0.a(G(e1VarM, w4Var3, jQ, new Function1() { // from class: androidx.compose.foundation.layout.j4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return o4.d(objectRef, (androidx.compose.ui.layout.t2) obj);
            }
        })) : null;
        Integer numValueOf2 = k0VarA2 != null ? Integer.valueOf((int) (k0VarA2.f6037a >> 32)) : null;
        androidx.collection.k0 k0Var = k0VarA2;
        Integer numValueOf3 = k0VarA2 != null ? Integer.valueOf((int) (k0VarA2.f6037a & 4294967295L)) : null;
        androidx.compose.ui.layout.e1 e1Var = e1VarM;
        androidx.collection.y1 y1Var3 = new androidx.collection.y1(0, 1, null);
        androidx.collection.y1 y1Var4 = new androidx.collection.y1(0, 1, null);
        androidx.collection.b2 b2VarK = androidx.collection.t0.k();
        u4 u4Var2 = u4Var;
        d4 d4Var = new d4(i10, t4Var, j10, i11, iCeil, iCeil2, null);
        int i21 = iCeil;
        d4.b bVarB = d4Var.b(it2.hasNext(), 0, androidx.collection.k0.d(iP, iO), k0Var, 0, 0, 0, false, false);
        if (bVarB.a()) {
            aVarA = d4Var.a(bVarB, k0Var != null, -1, 0, iP, 0);
            i12 = iP;
        } else {
            i12 = iP;
            aVarA = null;
        }
        Integer num2 = numValueOf2;
        d4.a aVar2 = aVarA;
        androidx.collection.b2 b2Var2 = b2VarK;
        int i22 = 0;
        boolean z10 = false;
        int i23 = 0;
        d4.b bVar = bVarB;
        Integer num3 = numValueOf3;
        int i24 = 0;
        androidx.compose.ui.layout.e1 e1Var2 = e1Var;
        int i25 = iO;
        androidx.collection.y1 y1Var5 = y1Var3;
        int i26 = 0;
        int i27 = 0;
        int i28 = i12;
        int i29 = iR;
        int i30 = 0;
        while (!bVar.a() && e1Var2 != null) {
            Intrinsics.m(num2);
            int iIntValue = num2.intValue();
            Intrinsics.m(num3);
            androidx.collection.y1 y1Var6 = y1Var4;
            int iIntValue2 = num3.intValue();
            int i31 = i12;
            int i32 = i22 + iIntValue;
            int iMax = Math.max(i26, iIntValue2);
            int i33 = i28 - iIntValue;
            int i34 = i27 + 1;
            int i35 = i29;
            t4Var.r(i34);
            arrayList.add(e1Var2);
            a2VarJ.j0(i27, objectRef.f108336a);
            Object objI = e1Var2.i();
            b9 b9Var = objI instanceof b9 ? (b9) objI : null;
            if (((b9Var == null || (e4VarI = b9Var.i()) == null) ? null : Float.valueOf(e4VarI.d())) != null) {
                z10 = true;
            }
            int i36 = i34 - i30;
            boolean z11 = i36 < i10;
            if (u4Var2 != null) {
                if (z11) {
                    i15 = i36;
                    i18 = i24;
                } else {
                    i15 = i36;
                    i18 = i24 + 1;
                }
                int i37 = z11 ? i15 : 0;
                if (z11) {
                    int i38 = i33 - i21;
                    i19 = i38 < 0 ? 0 : i38;
                } else {
                    i19 = i31;
                }
                float fI4 = h1Var3.I4(i19);
                if (z11) {
                    a2Var2 = a2VarJ;
                    i20 = i25;
                } else {
                    int i39 = (i25 - iMax) - iCeil2;
                    a2Var2 = a2VarJ;
                    i20 = i39 < 0 ? 0 : i39;
                }
                u4Var2.i(i18, i37, fI4, h1Var3.I4(i20));
                Unit unit = Unit.f107790a;
            } else {
                i15 = i36;
                a2Var2 = a2VarJ;
            }
            androidx.compose.ui.layout.e1 e1VarM2 = !it2.hasNext() ? null : M(it2, u4Var2);
            objectRef.f108336a = null;
            androidx.collection.k0 k0VarA3 = e1VarM2 != null ? androidx.collection.k0.a(G(e1VarM2, w4Var3, jQ, new Function1() { // from class: androidx.compose.foundation.layout.k4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return o4.f(objectRef, (androidx.compose.ui.layout.t2) obj);
                }
            })) : null;
            ArrayList arrayList2 = arrayList;
            Integer numValueOf4 = k0VarA3 != null ? Integer.valueOf(((int) (k0VarA3.f6037a >> 32)) + i21) : null;
            androidx.compose.ui.layout.e1 e1Var3 = e1VarM2;
            Integer numValueOf5 = k0VarA3 != null ? Integer.valueOf((int) (k0VarA3.f6037a & 4294967295L)) : null;
            boolean zHasNext = it.hasNext();
            int i40 = i24;
            long jD = androidx.collection.k0.d(i33, i25);
            if (k0VarA3 == null) {
                k0VarA = null;
            } else {
                Intrinsics.m(numValueOf4);
                int iIntValue3 = numValueOf4.intValue();
                Intrinsics.m(numValueOf5);
                k0VarA = androidx.collection.k0.a(androidx.collection.k0.d(iIntValue3, numValueOf5.intValue()));
            }
            d4.b bVarB2 = d4Var.b(zHasNext, i15, jD, k0VarA, i40, i23, iMax, false, false);
            if (bVarB2.b()) {
                iMin = Math.min(Math.max(i35, i32), i31);
                int i41 = i23 + iMax;
                d4.a aVarA2 = d4Var.a(bVarB2, k0VarA3 != null, i40, i41, i33, i15);
                y1Var = y1Var6;
                y1Var.b0(iMax);
                androidx.collection.b2 b2Var3 = b2Var2;
                if (z10) {
                    b2Var3.U(i40);
                }
                int i42 = (iO - i41) - iCeil2;
                num = numValueOf5;
                y1Var2 = y1Var5;
                y1Var2.b0(i34);
                i24 = i40 + 1;
                i23 = i41 + iCeil2;
                b2Var = b2Var3;
                aVar = aVarA2;
                numValueOf = numValueOf4 != null ? Integer.valueOf(numValueOf4.intValue() - i21) : null;
                i31 = i31;
                i30 = i34;
                i17 = 0;
                i16 = 0;
                z10 = false;
                i25 = i42;
                i28 = i31;
            } else {
                num = numValueOf5;
                iMin = i35;
                y1Var = y1Var6;
                y1Var2 = y1Var5;
                b2Var = b2Var2;
                i16 = i32;
                i28 = i33;
                i24 = i40;
                numValueOf = numValueOf4;
                i17 = iMax;
                aVar = aVar2;
            }
            i29 = iMin;
            arrayList = arrayList2;
            y1Var4 = y1Var;
            i27 = i34;
            Integer num4 = num;
            num2 = numValueOf;
            i12 = i31;
            num3 = num4;
            y1Var5 = y1Var2;
            aVar2 = aVar;
            b2Var2 = b2Var;
            i26 = i17;
            a2VarJ = a2Var2;
            it2 = it;
            e1Var2 = e1Var3;
            i22 = i16;
            bVar = bVarB2;
        }
        int i43 = i29;
        ArrayList arrayList3 = arrayList;
        androidx.collection.a2 a2Var3 = a2VarJ;
        androidx.collection.y1 y1Var7 = y1Var4;
        androidx.collection.y1 y1Var8 = y1Var5;
        androidx.collection.b2 b2Var4 = b2Var2;
        if (aVar2 != null) {
            arrayList3.add(aVar2.a());
            a2Var = a2Var3;
            a2Var.j0(arrayList3.size() - 1, aVar2.d());
            int i44 = y1Var8.f6066b - 1;
            if (aVar2.c()) {
                int i45 = y1Var8.f6066b - 1;
                y1Var7.w0(i44, Math.max(y1Var7.w(i44), (int) (aVar2.b() & 4294967295L)));
                y1Var8.w0(i45, y1Var8.V() + 1);
                Unit unit2 = Unit.f107790a;
            } else {
                y1Var7.b0((int) (aVar2.b() & 4294967295L));
                y1Var8.b0(y1Var8.V() + 1);
            }
        } else {
            a2Var = a2Var3;
        }
        int size = arrayList3.size();
        androidx.compose.ui.layout.t2[] t2VarArr = new androidx.compose.ui.layout.t2[size];
        for (int i46 = 0; i46 < size; i46++) {
            t2VarArr[i46] = a2Var.n(i46);
        }
        int i47 = y1Var8.f6066b;
        int[] iArr3 = new int[i47];
        int[] iArr4 = new int[i47];
        int[] iArr5 = y1Var8.f6065a;
        int iMax2 = i43;
        int i48 = 0;
        int i49 = 0;
        int i50 = 0;
        while (i49 < i47) {
            int i51 = iArr5[i49];
            int iW = y1Var7.w(i49);
            if (!b2Var4.d(i49)) {
                iW = androidx.compose.ui.unit.c.o(jA) == Integer.MAX_VALUE ? Integer.MAX_VALUE : androidx.compose.ui.unit.c.o(jA) - i50;
            }
            androidx.collection.y1 y1Var9 = y1Var7;
            androidx.collection.b2 b2Var5 = b2Var4;
            ArrayList arrayList4 = arrayList3;
            int[] iArr6 = iArr5;
            int i52 = i21;
            androidx.compose.ui.layout.g1 g1VarA = a9.a(w4Var3, iMax2, androidx.compose.ui.unit.c.q(jA), androidx.compose.ui.unit.c.p(jA), iW, i52, h1Var3, arrayList4, t2VarArr, i48, i51, iArr3, i49);
            if (w4Var.i()) {
                height = g1VarA.getWidth();
                width = g1VarA.getHeight();
            } else {
                height = g1VarA.getHeight();
                width = g1VarA.getWidth();
            }
            iArr4[i49] = width;
            i50 += width;
            iMax2 = Math.max(iMax2, height);
            dVar.add(g1VarA);
            i49++;
            i48 = i51;
            iArr5 = iArr6;
            y1Var7 = y1Var9;
            i21 = i52;
            b2Var4 = b2Var5;
            h1Var3 = h1Var;
            arrayList3 = arrayList4;
            w4Var3 = w4Var;
        }
        if (dVar.J() == 0) {
            i13 = 0;
            i14 = 0;
            h1Var2 = h1Var;
            w4Var2 = w4Var;
            j11 = j10;
            iArr = iArr3;
            iArr2 = iArr4;
        } else {
            i13 = iMax2;
            i14 = i50;
            h1Var2 = h1Var;
            w4Var2 = w4Var;
            iArr = iArr3;
            iArr2 = iArr4;
            j11 = j10;
        }
        return I(h1Var2, j11, i13, i14, iArr2, dVar, w4Var2, iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Unit v(Ref.ObjectRef objectRef, androidx.compose.ui.layout.t2 t2Var) {
        objectRef.f108336a = t2Var;
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Unit w(Ref.ObjectRef objectRef, androidx.compose.ui.layout.t2 t2Var) {
        objectRef.f108336a = t2Var;
        return Unit.f107790a;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 20791, key = -2013098357, startOffset = 19753)
    @qd.l
    @androidx.compose.runtime.q
    @PublishedApi
    public static final androidx.compose.ui.layout.f1 x(@qd.l t.n nVar, @qd.l t.e eVar, int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-2013098357, i11, -1, "androidx.compose.foundation.layout.columnMeasurementHelper (FlowLayout.kt:500)");
        }
        boolean z10 = ((((i11 & 14) ^ 6) > 4 && h0Var.M(nVar)) || (i11 & 6) == 4) | ((((i11 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(eVar)) || (i11 & 48) == 32) | ((((i11 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.T(i10)) || (i11 & androidx.media3.exoplayer.i5.R0) == 256);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            float fA = nVar.a();
            a2 a2Var = f10301b;
            float fA2 = eVar.a();
            n5.f10272g.getClass();
            objR0 = new a(new g5(false, eVar, nVar, fA, a2Var, fA2, i10, Integer.MAX_VALUE, n5.f10274i.b(), null));
            h0Var.h0(objR0);
        }
        androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f1Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 21855, key = -308635847, startOffset = 20814)
    @qd.l
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.layout.m1 y(@qd.l t.n nVar, @qd.l t.e eVar, @qd.l e.b bVar, int i10, int i11, @qd.l t4 t4Var, @qd.m androidx.compose.runtime.h0 h0Var, int i12) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-308635847, i12, -1, "androidx.compose.foundation.layout.columnMeasurementMultiContentHelper (FlowLayout.kt:528)");
        }
        boolean zM = ((((i12 & 14) ^ 6) > 4 && h0Var.M(nVar)) || (i12 & 6) == 4) | ((((i12 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.M(eVar)) || (i12 & 48) == 32) | ((((i12 & 896) ^ androidx.media3.exoplayer.i5.R0) > 256 && h0Var.M(bVar)) || (i12 & androidx.media3.exoplayer.i5.R0) == 256) | ((((i12 & 7168) ^ 3072) > 2048 && h0Var.T(i10)) || (i12 & 3072) == 2048) | ((((57344 & i12) ^ 24576) > 16384 && h0Var.T(i11)) || (i12 & 24576) == 16384) | h0Var.M(t4Var);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            float fA = nVar.a();
            a2.f9734a.getClass();
            g5 g5Var = new g5(false, eVar, nVar, fA, new a2.c(bVar), eVar.a(), i10, i11, t4Var, null);
            h0Var.h0(g5Var);
            objR0 = g5Var;
        }
        g5 g5Var2 = (g5) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return g5Var2;
    }

    public static final int z(@qd.l androidx.compose.ui.layout.a0 a0Var, boolean z10, int i10) {
        return z10 ? a0Var.K0(i10) : a0Var.U0(i10);
    }
}
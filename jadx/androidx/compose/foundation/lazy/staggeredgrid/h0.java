package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.g1;
import androidx.compose.ui.graphics.f3;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.t2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b \u001a7\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0004H\u0082\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\f\u001a\u00020\u000b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001e\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012\u001a£\u0001\u00100\u001a\u00020/*\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b0\u00101\u001a3\u00108\u001a\u00020/*\u0002022\u0006\u00103\u001a\u00020\u00162\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u0002042\u0006\u00107\u001a\u00020\u001eH\u0002¢\u0006\u0004\b8\u00109\u001aM\u0010?\u001a\b\u0012\u0004\u0012\u00020\n0\u0015*\u0002022\u0012\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010;\u001a\u0002042\u0006\u0010<\u001a\u00020\u00162\u0006\u0010=\u001a\u00020\u00162\u0006\u0010>\u001a\u00020\u0016H\u0002¢\u0006\u0004\b?\u0010@\u001aN\u0010E\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0015*\u0002022\u0006\u0010A\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u001e2\u0018\u0010D\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00100CH\u0082\b¢\u0006\u0004\bE\u0010F\u001aY\u0010L\u001a\b\u0012\u0004\u0012\u00020\n0\u0015*\u0002022\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u00032!\u0010J\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(I\u0012\u0004\u0012\u00020\u001e0\u00032\u0006\u0010K\u001a\u00020\u001eH\u0082\b¢\u0006\u0004\bL\u0010M\u001a>\u0010P\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00152\b\b\u0002\u0010N\u001a\u00020\u001e2\u0012\u0010O\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100\u0003H\u0082\b¢\u0006\u0004\bP\u0010Q\u001a(\u0010S\u001a\u00020\u0010*\u00020R2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00100\u0003H\u0082\b¢\u0006\u0004\bS\u0010T\u001a\u001b\u0010V\u001a\u00020\u0010*\u0002042\u0006\u0010U\u001a\u00020\u0016H\u0002¢\u0006\u0004\bV\u0010W\u001a\u001b\u0010Y\u001a\u00020\u0016*\u0002042\u0006\u0010X\u001a\u00020RH\u0002¢\u0006\u0004\bY\u0010Z\u001a\u001d\u0010\\\u001a\u00020\u0016*\u0002042\b\b\u0002\u0010[\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\\\u0010]\u001a4\u0010^\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\b2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160\u0003H\u0082\b¢\u0006\u0004\b^\u0010_\u001a\u0013\u0010`\u001a\u00020\u0016*\u000204H\u0002¢\u0006\u0004\b`\u0010a\u001a(\u0010b\u001a\u000204*\u0002042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0003H\u0082\b¢\u0006\u0004\bb\u0010c\u001a#\u0010f\u001a\u00020\u0010*\u0002022\u0006\u0010d\u001a\u0002042\u0006\u0010e\u001a\u00020\u0016H\u0002¢\u0006\u0004\bf\u0010g\u001a#\u0010j\u001a\u00020\u0016*\u0002022\u0006\u0010h\u001a\u00020\u00162\u0006\u0010i\u001a\u00020\u0016H\u0002¢\u0006\u0004\bj\u0010k\"\u0014\u0010n\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\bl\u0010m\"\u0014\u0010q\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006r"}, d2 = {"T", "Landroidx/compose/foundation/lazy/layout/g1;", "scope", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "D", "(Landroidx/compose/foundation/lazy/layout/g1;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "Lkotlin/collections/ArrayDeque;", "Landroidx/compose/foundation/lazy/staggeredgrid/n0;", "", "g", "([Lkotlin/collections/ArrayDeque;)Ljava/lang/String;", "Lkotlin/Function0;", "message", "", "f", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "state", "", "", "pinnedItems", "Landroidx/compose/foundation/lazy/staggeredgrid/q;", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/v0;", "resolvedSlots", "Landroidx/compose/ui/unit/c;", "constraints", "", "isVertical", "reverseLayout", "Landroidx/compose/ui/unit/r;", "contentOffset", "mainAxisAvailableSize", "mainAxisSpacing", "beforeContentPadding", "afterContentPadding", "Lkotlinx/coroutines/r0;", "coroutineScope", "isInLookaheadScope", "isLookingAhead", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "approachLayoutInfo", "Landroidx/compose/ui/graphics/f3;", "graphicsContext", "Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "A", "(Landroidx/compose/foundation/lazy/layout/g1;Landroidx/compose/foundation/lazy/staggeredgrid/a1;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/q;Landroidx/compose/foundation/lazy/staggeredgrid/v0;JZZJIIIILkotlinx/coroutines/r0;ZZLandroidx/compose/foundation/lazy/staggeredgrid/c0;Landroidx/compose/ui/graphics/f3;)Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "Landroidx/compose/foundation/lazy/staggeredgrid/d0;", "initialScrollDelta", "", "initialItemIndices", "initialItemOffsets", "canRestartMeasure", "s", "(Landroidx/compose/foundation/lazy/staggeredgrid/d0;I[I[IZ)Landroidx/compose/foundation/lazy/staggeredgrid/k0;", "measuredItems", "itemScrollOffsets", "mainAxisLayoutSize", "minOffset", "maxOffset", "e", "(Landroidx/compose/foundation/lazy/staggeredgrid/d0;[Lkotlin/collections/ArrayDeque;[IIII)Ljava/util/List;", "lastVisibleItemIndex", "itemsCount", "Lkotlin/Function2;", "position", "q", "(Landroidx/compose/foundation/lazy/staggeredgrid/d0;IIZLkotlin/jvm/functions/Function2;)Ljava/util/List;", "Lkotlin/ParameterName;", "name", "itemIndex", "filter", "beforeVisibleBounds", "d", "(Landroidx/compose/foundation/lazy/staggeredgrid/d0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Z)Ljava/util/List;", "reverse", "action", "i", "(Ljava/util/List;ZLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/foundation/lazy/staggeredgrid/d1;", "l", "(JLkotlin/jvm/functions/Function1;)V", "delta", "B", "([II)V", "indexRange", "r", "([IJ)I", "minBound", "o", "([II)I", "n", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)I", "m", "([I)I", "C", "([ILkotlin/jvm/functions/Function1;)[I", "indices", "itemCount", "h", "(Landroidx/compose/foundation/lazy/staggeredgrid/d0;[II)V", "item", "lane", "k", "(Landroidx/compose/foundation/lazy/staggeredgrid/d0;II)I", "a", "Z", "DebugLoggingEnabled", "b", "I", "Unset", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 6 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext\n+ 7 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/SpanRange\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1485:1\n61#1,9:1487\n82#1,4:1502\n1139#1:1519\n1140#1,3:1524\n82#1,4:1527\n82#1,4:1531\n82#1,4:1535\n1139#1:1546\n1140#1,3:1551\n82#1,4:1562\n82#1,4:1566\n1139#1:1587\n1140#1,3:1592\n82#1,4:1597\n82#1,4:1603\n82#1,4:1607\n1139#1:1628\n1140#1,3:1633\n82#1,4:1636\n82#1,4:1640\n1197#1,4:1646\n82#1,4:1650\n82#1,4:1654\n82#1,4:1658\n1103#1,3:1662\n1121#1:1665\n1106#1:1669\n1107#1,9:1672\n1122#1:1687\n1117#1:1688\n82#1,4:1689\n1053#1,25:1693\n1078#1,2:1725\n1080#1,5:1734\n1089#1,7:1740\n1103#1,3:1747\n1121#1:1750\n1106#1:1754\n1107#1,9:1764\n1122#1:1785\n1117#1:1786\n82#1,4:1787\n82#1,4:1791\n60#1:1810\n71#1:1811\n1170#1,11:1815\n1139#1:1826\n1140#1,3:1831\n1121#1:1848\n1122#1:1859\n1139#1:1884\n1140#1,3:1889\n27#2:1486\n27#2:1644\n27#2:1645\n54#3:1496\n59#3:1498\n54#3:1795\n59#3:1797\n85#4:1497\n90#4:1499\n80#4:1501\n90#4:1510\n85#4:1512\n90#4:1516\n85#4:1518\n85#4:1521\n90#4:1523\n90#4:1543\n85#4:1545\n85#4:1548\n90#4:1550\n85#4:1555\n90#4:1559\n85#4:1561\n90#4:1578\n85#4:1580\n90#4:1584\n85#4:1586\n85#4:1589\n90#4:1591\n85#4:1596\n90#4:1619\n85#4:1621\n90#4:1625\n85#4:1627\n85#4:1630\n90#4:1632\n85#4:1796\n90#4:1798\n80#4:1809\n85#4:1828\n90#4:1830\n85#4:1881\n90#4:1883\n85#4:1886\n90#4:1888\n30#5:1500\n30#5:1808\n265#6:1506\n262#6:1507\n262#6:1513\n265#6:1539\n262#6:1540\n262#6:1556\n265#6:1574\n262#6:1575\n262#6:1581\n265#6:1615\n262#6:1616\n262#6:1622\n1135#7:1508\n1132#7:1509\n1129#7:1511\n1135#7:1514\n1132#7:1515\n1129#7:1517\n1129#7:1520\n1132#7:1522\n1135#7:1541\n1132#7:1542\n1129#7:1544\n1129#7:1547\n1132#7:1549\n1129#7:1554\n1135#7:1557\n1132#7:1558\n1129#7:1560\n1135#7:1576\n1132#7:1577\n1129#7:1579\n1135#7:1582\n1132#7:1583\n1129#7:1585\n1129#7:1588\n1132#7:1590\n1129#7:1595\n1135#7:1617\n1132#7:1618\n1129#7:1620\n1135#7:1623\n1132#7:1624\n1129#7:1626\n1129#7:1629\n1132#7:1631\n1129#7:1827\n1132#7:1829\n1129#7:1880\n1132#7:1882\n1129#7:1885\n1132#7:1887\n12667#8,2:1570\n12434#8,2:1572\n12667#8,2:1601\n12476#8,2:1611\n12667#8,2:1613\n12434#8,2:1670\n12476#8,2:1762\n12667#8,2:1804\n12476#8,2:1806\n12637#8,2:1813\n1718#8,6:1892\n53#9,3:1666\n57#9:1681\n35#9,5:1682\n103#9:1718\n35#9,5:1719\n104#9:1724\n118#9:1727\n35#9,5:1728\n119#9:1733\n53#9,3:1751\n103#9:1755\n35#9,5:1756\n104#9:1761\n57#9:1773\n35#9,3:1774\n103#9:1777\n35#9,5:1778\n104#9:1783\n39#9:1784\n35#9,5:1799\n103#9:1834\n35#9,5:1835\n104#9:1840\n118#9:1841\n35#9,5:1842\n119#9:1847\n53#9,5:1849\n35#9,5:1854\n53#9,5:1860\n35#9,5:1865\n53#9,5:1870\n35#9,5:1875\n35#9,5:1898\n1#10:1739\n1#10:1812\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureKt\n*L\n275#1:1487,9\n367#1:1502,4\n410#1:1519\n410#1:1524,3\n422#1:1527,4\n463#1:1531,4\n497#1:1535,4\n522#1:1546\n522#1:1551,3\n546#1:1562,4\n547#1:1566,4\n580#1:1587\n580#1:1592,3\n601#1:1597,4\n622#1:1603,4\n623#1:1607,4\n690#1:1628\n690#1:1633,3\n728#1:1636,4\n729#1:1640,4\n756#1:1646,4\n760#1:1650,4\n783#1:1654,4\n814#1:1658,4\n818#1:1662,3\n818#1:1665\n818#1:1669\n818#1:1672,9\n818#1:1687\n818#1:1688\n846#1:1689,4\n862#1:1693,25\n862#1:1725,2\n862#1:1734,5\n862#1:1740,7\n876#1:1747,3\n876#1:1750\n876#1:1754\n876#1:1764,9\n876#1:1785\n876#1:1786\n907#1:1787,4\n919#1:1791,4\n275#1:1810\n275#1:1811\n1013#1:1815,11\n1035#1:1826\n1035#1:1831,3\n1105#1:1848\n1105#1:1859\n1152#1:1884\n1152#1:1889,3\n186#1:1486\n740#1:1644\n741#1:1645\n301#1:1496\n302#1:1498\n943#1:1795\n945#1:1797\n301#1:1497\n302#1:1499\n315#1:1501\n404#1:1510\n404#1:1512\n409#1:1516\n409#1:1518\n410#1:1521\n410#1:1523\n520#1:1543\n520#1:1545\n522#1:1548\n522#1:1550\n530#1:1555\n539#1:1559\n539#1:1561\n570#1:1578\n570#1:1580\n575#1:1584\n575#1:1586\n580#1:1589\n580#1:1591\n592#1:1596\n684#1:1619\n684#1:1621\n689#1:1625\n689#1:1627\n690#1:1630\n690#1:1632\n943#1:1796\n945#1:1798\n989#1:1809\n1035#1:1828\n1035#1:1830\n1139#1:1881\n1139#1:1883\n1152#1:1886\n1152#1:1888\n315#1:1500\n989#1:1808\n404#1:1506\n404#1:1507\n409#1:1513\n520#1:1539\n520#1:1540\n539#1:1556\n570#1:1574\n570#1:1575\n575#1:1581\n684#1:1615\n684#1:1616\n689#1:1622\n404#1:1508\n404#1:1509\n404#1:1511\n409#1:1514\n409#1:1515\n409#1:1517\n410#1:1520\n410#1:1522\n520#1:1541\n520#1:1542\n520#1:1544\n522#1:1547\n522#1:1549\n530#1:1554\n539#1:1557\n539#1:1558\n539#1:1560\n570#1:1576\n570#1:1577\n570#1:1579\n575#1:1582\n575#1:1583\n575#1:1585\n580#1:1588\n580#1:1590\n592#1:1595\n684#1:1617\n684#1:1618\n684#1:1620\n689#1:1623\n689#1:1624\n689#1:1626\n690#1:1629\n690#1:1631\n1035#1:1827\n1035#1:1829\n1139#1:1880\n1139#1:1882\n1152#1:1885\n1152#1:1887\n556#1:1570,2\n558#1:1572,2\n618#1:1601,2\n631#1:1611,2\n638#1:1613,2\n832#1:1670,2\n897#1:1762,2\n957#1:1804,2\n958#1:1806,2\n1011#1:1813,2\n1218#1:1892,6\n818#1:1666,3\n818#1:1681\n818#1:1682,5\n862#1:1718\n862#1:1719,5\n862#1:1724\n862#1:1727\n862#1:1728,5\n862#1:1733\n876#1:1751,3\n890#1:1755\n890#1:1756,5\n890#1:1761\n876#1:1773\n876#1:1774,3\n890#1:1777\n890#1:1778,5\n890#1:1783\n876#1:1784\n948#1:1799,5\n1077#1:1834\n1077#1:1835,5\n1077#1:1840\n1079#1:1841\n1079#1:1842,5\n1079#1:1847\n1105#1:1849,5\n1105#1:1854,5\n1121#1:1860,5\n1121#1:1865,5\n1121#1:1870,5\n1121#1:1875,5\n974#1:1898,5\n862#1:1739\n*E\n"})
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f11993a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f11994b = Integer.MIN_VALUE;

    @qd.l
    public static final k0 A(@qd.l g1 g1Var, @qd.l a1 a1Var, @qd.l List<Integer> list, @qd.l q qVar, @qd.l v0 v0Var, long j10, boolean z10, boolean z11, long j11, int i10, int i11, int i12, int i13, @qd.l kotlinx.coroutines.r0 r0Var, boolean z12, boolean z13, @qd.m c0 c0Var, @qd.l f3 f3Var) {
        int iR;
        d0 d0Var = new d0(a1Var, list, qVar, v0Var, j10, z10, g1Var, i10, j11, i12, i13, z11, i11, r0Var, z12, z13, c0Var != null ? c0Var.i() : null, f3Var, null);
        int[] iArrR0 = a1Var.r0(qVar, a1Var.c0().d());
        int[] iArrG = a1Var.c0().g();
        if (iArrR0.length != d0Var.i()) {
            d0Var.j().j();
            int i14 = d0Var.i();
            int[] iArr = new int[i14];
            int i15 = 0;
            while (i15 < i14) {
                if (i15 >= iArrR0.length || (iR = iArrR0[i15]) == -1) {
                    iR = i15 == 0 ? 0 : r(iArr, d1.b(0, i15)) + 1;
                }
                iArr[i15] = iR;
                d0Var.j().m(iArr[i15], i15);
                i15++;
            }
            iArrR0 = iArr;
        }
        if (iArrG.length != d0Var.i()) {
            int i16 = d0Var.i();
            int[] iArr2 = new int[i16];
            int i17 = 0;
            while (i17 < i16) {
                iArr2[i17] = i17 < iArrG.length ? iArrG[i17] : i17 == 0 ? 0 : iArr2[i17 - 1];
                i17++;
            }
            iArrG = iArr2;
        }
        return s(d0Var, Math.round(a1Var.i0(z13)), iArrR0, iArrG, true);
    }

    private static final void B(int[] iArr, int i10) {
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = iArr[i11] + i10;
        }
    }

    private static final int[] C(int[] iArr, Function1<? super Integer, Integer> function1) {
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = function1.invoke(Integer.valueOf(iArr[i10])).intValue();
        }
        return iArr;
    }

    private static final <T> T D(g1 g1Var, Function1<? super g1, ? extends T> function1) {
        return function1.invoke(g1Var);
    }

    public static Unit c(t2.a aVar) {
        return Unit.f107790a;
    }

    private static final List<n0> d(d0 d0Var, Function1<? super n0, Unit> function1, Function1<? super Integer, Boolean> function12, boolean z10) {
        List listP = d0Var.p();
        ArrayList arrayList = null;
        if (z10) {
            int size = listP.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i10 = size - 1;
                    int iIntValue = ((Number) listP.get(size)).intValue();
                    if (function12.invoke(Integer.valueOf(iIntValue)).booleanValue()) {
                        long jS = d0Var.s(d0Var.h(), iIntValue, 0);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        n0 n0VarF = d0Var.o().f(iIntValue, jS);
                        function1.invoke(n0VarF);
                        arrayList.add(n0VarF);
                    }
                    if (i10 < 0) {
                        break;
                    }
                    size = i10;
                }
            }
        } else {
            int size2 = listP.size();
            for (int i11 = 0; i11 < size2; i11++) {
                int iIntValue2 = ((Number) listP.get(i11)).intValue();
                if (function12.invoke(Integer.valueOf(iIntValue2)).booleanValue()) {
                    long jS2 = d0Var.s(d0Var.h(), iIntValue2, 0);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    n0 n0VarF2 = d0Var.o().f(iIntValue2, jS2);
                    function1.invoke(n0VarF2);
                    arrayList.add(n0VarF2);
                }
            }
        }
        return arrayList == null ? EmptyList.f107855a : arrayList;
    }

    private static final List<n0> e(d0 d0Var, ArrayDeque<n0>[] arrayDequeArr, int[] iArr, int i10, int i11, int i12) {
        int iB = 0;
        for (ArrayDeque<n0> arrayDeque : arrayDequeArr) {
            iB += arrayDeque.b();
        }
        ArrayList arrayList = new ArrayList(iB);
        while (true) {
            for (ArrayDeque<n0> arrayDeque2 : arrayDequeArr) {
                if (!arrayDeque2.isEmpty()) {
                    int length = arrayDequeArr.length;
                    int i13 = -1;
                    int i14 = Integer.MAX_VALUE;
                    for (int i15 = 0; i15 < length; i15++) {
                        n0 n0VarN = arrayDequeArr[i15].n();
                        int index = n0VarN != null ? n0VarN.getIndex() : Integer.MAX_VALUE;
                        if (i14 > index) {
                            i13 = i15;
                            i14 = index;
                        }
                    }
                    n0 n0VarRemoveFirst = arrayDequeArr[i13].removeFirst();
                    if (n0VarRemoveFirst.e() == i13) {
                        long jB = d1.b(n0VarRemoveFirst.e(), n0VarRemoveFirst.d());
                        int iR = r(iArr, jB);
                        int i16 = d0Var.q().a()[i13];
                        if (n0VarRemoveFirst.s() + iR >= i11 && iR <= i12) {
                            n0VarRemoveFirst.w(iR, i16, i10);
                            arrayList.add(n0VarRemoveFirst);
                        }
                        int i17 = (int) (jB & 4294967295L);
                        for (int i18 = (int) (jB >> 32); i18 < i17; i18++) {
                            iArr[i18] = n0VarRemoveFirst.n() + iR;
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    private static final void f(Function0<String> function0) {
    }

    private static final String g(ArrayDeque<n0>[] arrayDequeArr) {
        return "";
    }

    private static final void h(d0 d0Var, int[] iArr, int i10) {
        int length = iArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i11 = length - 1;
            while (true) {
                if (iArr[length] < i10 && d0Var.j().a(iArr[length], length)) {
                    break;
                } else {
                    iArr[length] = k(d0Var, iArr[length], length);
                }
            }
            int i12 = iArr[length];
            if (i12 >= 0 && !d0Var.u(d0Var.h(), i12)) {
                if (d0Var.j().h(i12) == -2) {
                    int length2 = iArr.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length2) {
                            i13 = -1;
                            break;
                        } else if (iArr[i13] == i12) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    int i14 = i13 + 1;
                    if (i14 <= length) {
                        while (true) {
                            if (iArr[i14] == i12) {
                                iArr[i14] = d0Var.j().f(i12, i14);
                            }
                            if (i14 == length) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                    }
                    length = i13;
                }
                d0Var.j().m(i12, length);
            }
            if (i11 < 0) {
                return;
            } else {
                length = i11;
            }
        }
    }

    private static final <T> void i(List<? extends T> list, boolean z10, Function1<? super T, Unit> function1) {
        if (!z10) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                function1.invoke(list.get(i10));
            }
            return;
        }
        int size2 = list.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i11 = size2 - 1;
            function1.invoke(list.get(size2));
            if (i11 < 0) {
                return;
            } else {
                size2 = i11;
            }
        }
    }

    static /* synthetic */ void j(List list, boolean z10, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if (!z10) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                function1.invoke(list.get(i11));
            }
            return;
        }
        int size2 = list.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i12 = size2 - 1;
            function1.invoke(list.get(size2));
            if (i12 < 0) {
                return;
            } else {
                size2 = i12;
            }
        }
    }

    private static final int k(d0 d0Var, int i10, int i11) {
        return d0Var.j().f(i10, i11);
    }

    private static final void l(long j10, Function1<? super Integer, Unit> function1) {
        int iA = (int) (j10 >> 32);
        int i10 = (int) (j10 & 4294967295L);
        while (iA < i10) {
            iA = androidx.collection.l0.a(iA, function1, iA, 1);
        }
    }

    private static final int m(int[] iArr) {
        int length = iArr.length;
        int i10 = -1;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < length; i12++) {
            int i13 = iArr[i12];
            if (i11 < i13) {
                i10 = i12;
                i11 = i13;
            }
        }
        return i10;
    }

    private static final <T> int n(T[] tArr, Function1<? super T, Integer> function1) {
        int length = tArr.length;
        int i10 = -1;
        int i11 = Integer.MAX_VALUE;
        for (int i12 = 0; i12 < length; i12++) {
            int iIntValue = function1.invoke(tArr[i12]).intValue();
            if (i11 > iIntValue) {
                i10 = i12;
                i11 = iIntValue;
            }
        }
        return i10;
    }

    public static final int o(@qd.l int[] iArr, int i10) {
        int length = iArr.length;
        int i11 = -1;
        int i12 = Integer.MAX_VALUE;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = i10 + 1;
            int i15 = iArr[i13];
            if (i14 <= i15 && i15 < i12) {
                i11 = i13;
                i12 = i15;
            }
        }
        return i11;
    }

    public static /* synthetic */ int p(int[] iArr, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = Integer.MIN_VALUE;
        }
        return o(iArr, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final List<n0> q(d0 d0Var, int i10, int i11, boolean z10, Function2<? super n0, ? super Integer, Unit> function2) {
        p pVar;
        int index;
        int iMin;
        int size;
        int i12;
        Object obj;
        if (z10 && d0Var.b() != null && !d0Var.b().isEmpty()) {
            List listB = d0Var.b();
            int size2 = listB.size();
            while (true) {
                size2--;
                if (-1 >= size2) {
                    pVar = null;
                    break;
                }
                if (((p) listB.get(size2)).getIndex() > i10 && (size2 == 0 || ((p) listB.get(size2 - 1)).getIndex() <= i10)) {
                    break;
                }
            }
            pVar = (p) listB.get(size2);
            p pVar2 = (p) CollectionsKt.u3(d0Var.b());
            if (pVar != null && (index = pVar.getIndex()) <= (iMin = Math.min(pVar2.getIndex(), i11 - 1))) {
                ArrayList arrayList = null;
                while (true) {
                    if (arrayList != null) {
                        int size3 = arrayList.size();
                        for (int i13 = 0; i13 < size3; i13++) {
                            if (arrayList.get(i13).getIndex() == index) {
                                break;
                            }
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        List listB2 = d0Var.b();
                        size = listB2.size();
                        i12 = 0;
                        while (true) {
                            if (i12 < size) {
                                obj = null;
                                break;
                            }
                            obj = listB2.get(i12);
                            if (((p) obj).getIndex() == index) {
                                break;
                            }
                            i12++;
                        }
                        p pVar3 = (p) obj;
                        int iE = pVar3 == null ? pVar3.e() : 0;
                        n0 n0VarF = d0Var.o().f(index, d0Var.s(d0Var.h(), index, iE));
                        arrayList.add(n0VarF);
                        int[] iArrA = d0Var.q().a();
                        function2.invoke(n0VarF, Integer.valueOf(iArrA.length > iE ? iArrA[iE] : 0));
                    } else {
                        if (arrayList == null) {
                        }
                        List listB22 = d0Var.b();
                        size = listB22.size();
                        i12 = 0;
                        while (true) {
                            if (i12 < size) {
                            }
                            i12++;
                        }
                        p pVar32 = (p) obj;
                        if (pVar32 == null) {
                        }
                        n0 n0VarF2 = d0Var.o().f(index, d0Var.s(d0Var.h(), index, iE));
                        arrayList.add(n0VarF2);
                        int[] iArrA2 = d0Var.q().a();
                        function2.invoke(n0VarF2, Integer.valueOf(iArrA2.length > iE ? iArrA2[iE] : 0));
                    }
                    if (index == iMin) {
                        return arrayList;
                    }
                    index++;
                }
            }
        }
        return null;
    }

    private static final int r(int[] iArr, long j10) {
        int i10 = (int) (j10 & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i11 = (int) (j10 >> 32); i11 < i10; i11++) {
            iMax = Math.max(iMax, iArr[i11]);
        }
        return iMax;
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x0303, code lost:
    
        r6 = p(r8, 0, 1, null);
        r9 = m(r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x030e, code lost:
    
        if (r6 == r9) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0314, code lost:
    
        if (r8[r6] != r8[r9]) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0316, code lost:
    
        r6 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0318, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0319, code lost:
    
        r9 = r26[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x031c, code lost:
    
        if (r9 != (-1)) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x031e, code lost:
    
        r9 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x031f, code lost:
    
        r9 = r0.j().f(r9, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0327, code lost:
    
        if (r9 >= 0) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0329, code lost:
    
        r10 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x032b, code lost:
    
        if (r1 != false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0331, code lost:
    
        if (z(r10, r0, r8, r6) == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0334, code lost:
    
        r11 = r27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0337, code lost:
    
        if (r50 == false) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0339, code lost:
    
        r0.j().j();
        r1 = r10.length;
        r2 = new int[r1];
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0344, code lost:
    
        if (r3 >= r1) goto L573;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0346, code lost:
    
        r2[r3] = -1;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x034d, code lost:
    
        r1 = r8.length;
        r3 = new int[r1];
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0351, code lost:
    
        if (r4 >= r1) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0353, code lost:
    
        r3[r4] = r8[r6];
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0361, code lost:
    
        return s(r0, r27, r2, r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0362, code lost:
    
        r24 = r2;
        r27 = r3;
        r30 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x036d, code lost:
    
        r10 = r26;
        r11 = r27;
        r25 = r1;
        r24 = r2;
        r1 = r0.s(r0.h(), r9, r6);
        r6 = r0.j();
        r30 = r12;
        r26 = r13;
        r12 = (int) (r1 & 4294967295L);
        r27 = r3;
        r13 = r4;
        r3 = (int) (r1 >> 32);
        r4 = r12 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0391, code lost:
    
        if (r4 == 1) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0393, code lost:
    
        r15 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0395, code lost:
    
        r15 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0396, code lost:
    
        r6.m(r9, r15);
        r6 = r0.o().f(r9, r1);
        r1 = r(r8, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03a6, code lost:
    
        if (r4 == 1) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x03a8, code lost:
    
        r2 = r0.j().g(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x03b1, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x03b2, code lost:
    
        if (r3 >= r12) goto L569;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03b6, code lost:
    
        if (r8[r3] == r1) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03b8, code lost:
    
        r25 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03ba, code lost:
    
        r28[r3].addFirst(r6);
        r10[r3] = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03c1, code lost:
    
        if (r2 != null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x03c3, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03c5, code lost:
    
        r4 = r2[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03c7, code lost:
    
        r8[r3] = (r6.n() + r1) + r4;
        r3 = r3 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:331:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0724 A[LOOP:21: B:314:0x0675->B:355:0x0724, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0730  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x07e5  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x08be  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x072e A[EDGE_INSN: B:547:0x072e->B:356:0x072e BREAK  A[LOOP:21: B:314:0x0675->B:355:0x0724], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final k0 s(final d0 d0Var, int i10, int[] iArr, int[] iArr2, boolean z10) {
        int i11;
        int iYf;
        int i12;
        int i13;
        int[] iArr3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String str;
        int i19;
        int[] iArr4;
        int i20;
        boolean z11;
        int i21;
        int i22;
        int i23;
        int i24;
        String str2;
        int[] iArr5;
        Object obj;
        int i25;
        int[] iArr6;
        Object obj2;
        ArrayList arrayList;
        int i26;
        int iH;
        int i27;
        boolean z12;
        boolean z13;
        boolean z14;
        List list;
        boolean z15;
        boolean z16;
        boolean z17;
        int i28;
        int i29;
        p pVar;
        int index;
        int iMin;
        ArrayList arrayList2;
        boolean z18;
        Object obj3;
        boolean z19;
        boolean z20;
        List list2;
        int i30;
        int i31;
        int[] iArrG;
        b0 b0Var;
        int i32;
        boolean z21;
        d0 d0Var2 = d0Var;
        g1 g1VarN = d0Var2.n();
        int iA = d0Var2.h().a();
        if (iA <= 0 || d0Var2.i() == 0) {
            int iR = androidx.compose.ui.unit.c.r(d0Var2.d());
            int iQ = androidx.compose.ui.unit.c.q(d0Var2.d());
            d0Var2.t().M().m(0, iR, iQ, new ArrayList(), d0Var2.o().g(), d0Var2.o(), d0Var2.y(), g1VarN.M7(), d0Var2.i(), d0Var2.w(), 0, 0, d0Var2.f(), d0Var2.g());
            if (!g1VarN.M7()) {
                long jI = d0Var2.t().M().i();
                if (!androidx.compose.foundation.h.a(androidx.compose.ui.unit.v.f37266b, jI)) {
                    iR = androidx.compose.ui.unit.d.i(d0Var2.d(), (int) (jI >> 32));
                    iQ = androidx.compose.ui.unit.d.h(d0Var2.d(), (int) (jI & 4294967295L));
                }
            }
            return new k0(iArr, iArr2, 0.0f, h1.h8(g1VarN, iR, iQ, null, new f0(), 4, null), 0.0f, false, d0Var2.y(), false, d0Var2.q(), d0Var2.h().d(), g1VarN, iA, EmptyList.f107855a, (((long) androidx.compose.ui.unit.c.r(d0Var2.d())) << 32) | (((long) androidx.compose.ui.unit.c.q(d0Var2.d())) & 4294967295L), -d0Var2.c(), d0Var2.a() + d0Var2.l(), d0Var2.c(), d0Var2.a(), d0Var2.m(), d0Var2.f(), null);
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        String str3 = "copyOf(...)";
        Intrinsics.o(iArrCopyOf, "copyOf(...)");
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        Intrinsics.o(iArrCopyOf2, "copyOf(...)");
        h(d0Var2, iArrCopyOf, iA);
        B(iArrCopyOf2, -i10);
        int i33 = d0Var2.i();
        ArrayDeque[] arrayDequeArr = new ArrayDeque[i33];
        for (int i34 = 0; i34 < i33; i34++) {
            arrayDequeArr[i34] = new ArrayDeque(16);
        }
        B(iArrCopyOf2, -d0Var2.c());
        boolean z22 = false;
        while (true) {
            if (!y(iArrCopyOf, iArrCopyOf2, d0Var2)) {
                i11 = 0;
                iYf = -1;
                break;
            }
            iYf = m(iArrCopyOf);
            int i35 = iArrCopyOf[iYf];
            int length = iArrCopyOf2.length;
            for (int i36 = 0; i36 < length; i36++) {
                if (iArrCopyOf[i36] != iArrCopyOf[iYf]) {
                    int i37 = iArrCopyOf2[i36];
                    int i38 = iArrCopyOf2[iYf];
                    if (i37 < i38) {
                        iArrCopyOf2[i36] = i38;
                    }
                }
            }
            i11 = 0;
            int iF = d0Var2.j().f(i35, iYf);
            if (iF < 0) {
                break;
            }
            long jS = d0Var2.s(d0Var2.h(), iF, iYf);
            g1 g1Var = g1VarN;
            int i39 = (int) (jS & 4294967295L);
            ArrayDeque[] arrayDequeArr2 = arrayDequeArr;
            boolean z23 = z22;
            int i40 = (int) (jS >> 32);
            int i41 = i39 - i40;
            d0Var2.j().m(iF, i41 != 1 ? -2 : i40);
            n0 n0VarF = d0Var2.o().f(iF, jS);
            int iR2 = r(iArrCopyOf2, jS);
            int[] iArrG2 = i41 != 1 ? d0Var2.j().g(iF) : null;
            z22 = z23;
            while (i40 < i39) {
                iArrCopyOf[i40] = iF;
                int iN = n0VarF.n() + iR2 + (iArrG2 == null ? 0 : iArrG2[i40]);
                iArrCopyOf2[i40] = iN;
                if (d0Var2.l() + iN <= 0) {
                    z22 = true;
                }
                i40++;
            }
            arrayDequeArr = arrayDequeArr2;
            g1VarN = g1Var;
        }
        boolean z24 = z22;
        g1 g1Var2 = g1VarN;
        ArrayDeque[] arrayDequeArr3 = arrayDequeArr;
        int i42 = -d0Var2.c();
        int i43 = iArrCopyOf2[i11];
        if (i43 < i42) {
            int i44 = i42 - i43;
            B(iArrCopyOf2, i44);
            i12 = i10 - i44;
        } else {
            i12 = i10;
        }
        B(iArrCopyOf2, d0Var2.c());
        int i45 = -1;
        if (iYf == -1) {
            iYf = ArraysKt.Yf(iArrCopyOf, i11);
        }
        if (iYf != -1 && z(iArrCopyOf, d0Var2, iArrCopyOf2, iYf) && z10) {
            d0Var2.j().j();
            int length2 = iArrCopyOf.length;
            int[] iArr7 = new int[length2];
            int i46 = 0;
            while (i46 < length2) {
                iArr7[i46] = i45;
                i46++;
                i45 = -1;
            }
            int length3 = iArrCopyOf2.length;
            int[] iArr8 = new int[length3];
            for (int i47 = 0; i47 < length3; i47++) {
                iArr8[i47] = iArrCopyOf2[iYf];
            }
            return s(d0Var2, i12, iArr7, iArr8, false);
        }
        int[] iArrCopyOf3 = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length);
        Intrinsics.o(iArrCopyOf3, "copyOf(...)");
        int length4 = iArrCopyOf2.length;
        int[] iArr9 = new int[length4];
        for (int i48 = 0; i48 < length4; i48++) {
            iArr9[i48] = -iArrCopyOf2[i48];
        }
        int iM = d0Var2.m() + i42;
        int iA2 = d0Var2.a() + d0Var2.l();
        if (iA2 < 0) {
            iA2 = 0;
        }
        g1 g1Var3 = g1Var2;
        int iP = p(iArrCopyOf3, 0, 1, null);
        int i49 = 0;
        while (iP != -1 && i49 < d0Var2.i()) {
            int i50 = iArrCopyOf3[iP];
            int iO = o(iArrCopyOf3, i50);
            i49++;
            if (i50 >= 0) {
                int i51 = i12;
                int[] iArr10 = iArrCopyOf;
                long jS2 = d0Var2.s(d0Var2.h(), i50, iP);
                n0 n0VarF2 = d0Var2.o().f(i50, jS2);
                b0 b0VarJ = d0Var2.j();
                int[] iArr11 = iArrCopyOf3;
                ArrayDeque[] arrayDequeArr4 = arrayDequeArr3;
                int i52 = (int) (jS2 & 4294967295L);
                int i53 = iA;
                int i54 = (int) (jS2 >> 32);
                int i55 = i52 - i54;
                if (i55 != 1) {
                    b0Var = b0VarJ;
                    i32 = -2;
                } else {
                    b0Var = b0VarJ;
                    i32 = i54;
                }
                b0Var.m(i50, i32);
                int iR3 = r(iArr9, jS2);
                for (int i56 = i54; i56 < i52; i56++) {
                    iArr9[i56] = n0VarF2.n() + iR3;
                    iArr11[i56] = i50;
                    arrayDequeArr4[i56].addLast(n0VarF2);
                }
                if (iR3 >= iM || iArr9[i54] > iM) {
                    z21 = z24;
                } else {
                    n0VarF2.x(false);
                    z21 = true;
                }
                if (i55 != 1) {
                    z24 = z21;
                    i49 = d0Var2.i();
                    iP = iO;
                } else {
                    z24 = z21;
                    iP = iO;
                    i49 = i49;
                }
                iArrCopyOf = iArr10;
                i12 = i51;
                arrayDequeArr3 = arrayDequeArr4;
                iArrCopyOf3 = iArr11;
                iA = i53;
            } else {
                iP = iO;
            }
        }
        int i57 = i12;
        int[] iArr12 = iArrCopyOf;
        int[] iArr13 = iArrCopyOf3;
        ArrayDeque[] arrayDequeArr5 = arrayDequeArr3;
        loop9: while (true) {
            int i58 = iA;
            int i59 = 0;
            while (true) {
                if (i59 >= length4) {
                    for (int i60 = 0; i60 < i33; i60++) {
                        if (!arrayDequeArr5[i60].isEmpty()) {
                            iA = i58;
                            i13 = 1;
                            break loop9;
                        }
                    }
                } else {
                    int i61 = iArr9[i59];
                    if (i61 < iA2 || i61 <= 0) {
                        break;
                    }
                    i59++;
                }
            }
            i13 = 1;
            int iP2 = p(iArr9, 0, 1, null);
            int iPl = ArraysKt.pl(iArr13) + 1;
            iA = i58;
            if (iPl >= iA) {
                break;
            }
            int i62 = length4;
            String str4 = str3;
            d0 d0Var3 = d0Var2;
            int i63 = i33;
            int[] iArr14 = iArrCopyOf2;
            int i64 = i57;
            int[] iArr15 = iArr13;
            boolean z25 = z24;
            g1 g1Var4 = g1Var3;
            int i65 = iA2;
            long jS3 = d0Var3.s(d0Var3.h(), iPl, iP2);
            int i66 = (int) (jS3 & 4294967295L);
            int i67 = (int) (jS3 >> 32);
            int i68 = i66 - i67;
            d0Var3.j().m(iPl, i68 != 1 ? -2 : i67);
            n0 n0VarF3 = d0Var3.o().f(iPl, jS3);
            int iR4 = r(iArr9, jS3);
            if (i68 != 1) {
                iArrG = d0Var3.j().g(iPl);
                if (iArrG == null) {
                    iArrG = new int[d0Var3.i()];
                }
            } else {
                iArrG = null;
            }
            for (int i69 = i67; i69 < i66; i69++) {
                if (iArrG != null) {
                    iArrG[i69] = iR4 - iArr9[i69];
                }
                iArr15[i69] = iPl;
                iArr9[i69] = n0VarF3.n() + iR4;
                arrayDequeArr5[i69].addLast(n0VarF3);
            }
            d0Var3.j().l(iPl, iArrG);
            if (iR4 < iM && iArr9[i67] <= iM) {
                n0VarF3.x(false);
            }
            z24 = z25;
            str3 = str4;
            d0Var2 = d0Var3;
            iArrCopyOf2 = iArr14;
            i33 = i63;
            iA2 = i65;
            length4 = i62;
            g1Var3 = g1Var4;
            iArr13 = iArr15;
            i57 = i64;
        }
        int i70 = 0;
        while (i70 < i33) {
            ArrayDeque arrayDeque = arrayDequeArr5[i70];
            while (arrayDeque.b() > i13 && !((n0) arrayDeque.first()).u()) {
                n0 n0Var = (n0) arrayDeque.removeFirst();
                int[] iArrG3 = n0Var.d() != i13 ? d0Var2.j().g(n0Var.getIndex()) : null;
                iArrCopyOf2[i70] = iArrCopyOf2[i70] - (n0Var.n() + (iArrG3 == null ? 0 : iArrG3[i70]));
                i13 = 1;
            }
            n0 n0Var2 = (n0) arrayDeque.n();
            iArr12[i70] = n0Var2 != null ? n0Var2.getIndex() : -1;
            i70++;
            i13 = 1;
        }
        int[] iArr16 = iArr13;
        int length5 = iArr16.length;
        int i71 = 0;
        while (true) {
            if (i71 >= length5) {
                break;
            }
            if (iArr16[i71] == iA - 1) {
                B(iArr9, -d0Var2.m());
                break;
            }
            i71++;
        }
        int i72 = 0;
        while (true) {
            if (i72 >= length4) {
                int iL = d0Var2.l() - iArr9[m(iArr9)];
                B(iArrCopyOf2, -iL);
                B(iArr9, iL);
                boolean z26 = false;
                loop31: while (true) {
                    int length6 = iArrCopyOf2.length;
                    int i73 = 0;
                    while (true) {
                        if (i73 >= length6) {
                            iArr3 = iArr12;
                            i14 = i57;
                            i15 = iL;
                            i16 = iA;
                            i17 = iA2;
                            break loop31;
                        }
                        if (iArrCopyOf2[i73] < d0Var2.c()) {
                            break;
                        }
                        i73++;
                        length4 = length4;
                        iArr12 = iArr12;
                        i57 = i57;
                    }
                    str3 = str2;
                    iL = i21;
                    z26 = z11;
                    length4 = i23;
                    iA2 = i24;
                    iA = i22;
                    iArr12 = iArr4;
                    i57 = i20;
                }
                i18 = length4;
                str = str3;
                if (z26 && z10) {
                    d0Var2.j().j();
                    return s(d0Var2, i14, iArr3, iArrCopyOf2, false);
                }
                i19 = i14 + i15;
                int i74 = iArrCopyOf2[p(iArrCopyOf2, 0, 1, null)];
                if (i74 < 0) {
                    i19 += i74;
                    B(iArr9, i74);
                    B(iArrCopyOf2, -i74);
                }
            } else {
                if (iArr9[i72] >= d0Var2.l()) {
                    i16 = iA;
                    iArr3 = iArr12;
                    i19 = i57;
                    i14 = i19;
                    i17 = iA2;
                    i18 = length4;
                    str = str3;
                    break;
                }
                i72++;
            }
        }
        float fI0 = d0Var2.t().i0(g1Var3.M7());
        float f10 = (Integer.signum(Math.round(fI0)) != Integer.signum(i19) || Math.abs(Math.round(fI0)) < Math.abs(i19)) ? fI0 : i19;
        float f11 = fI0 - f10;
        float f12 = 0.0f;
        if (g1Var3.M7() && i19 > i14 && f11 <= 0.0f) {
            f12 = (i19 - i14) + f11;
        }
        float f13 = f12;
        int[] iArrCopyOf4 = Arrays.copyOf(iArrCopyOf2, iArrCopyOf2.length);
        Intrinsics.o(iArrCopyOf4, str);
        int length7 = iArrCopyOf4.length;
        for (int i75 = 0; i75 < length7; i75++) {
            iArrCopyOf4[i75] = -iArrCopyOf4[i75];
        }
        if (d0Var2.c() > d0Var2.m()) {
            for (int i76 = 0; i76 < i33; i76++) {
                ArrayDeque arrayDeque2 = arrayDequeArr5[i76];
                int iB = arrayDeque2.b();
                int i77 = 0;
                while (i77 < iB) {
                    n0 n0Var3 = (n0) arrayDeque2.get(i77);
                    int[] iArrG4 = d0Var2.j().g(n0Var3.getIndex());
                    int iN2 = n0Var3.n() + (iArrG4 == null ? 0 : iArrG4[i76]);
                    if (i77 == CollectionsKt.L(arrayDeque2) || (i31 = iArrCopyOf2[i76]) == 0 || i31 < iN2) {
                        break;
                    }
                    iArrCopyOf2[i76] = i31 - iN2;
                    i77++;
                    iArr3[i76] = ((n0) arrayDeque2.get(i77)).getIndex();
                }
            }
        }
        int iA3 = d0Var2.a() + d0Var2.c();
        int iP3 = d0Var2.y() ? androidx.compose.ui.unit.c.p(d0Var2.d()) : androidx.compose.ui.unit.d.i(d0Var2.d(), ArraysKt.pl(iArr9) + iA3);
        int iH2 = d0Var2.y() ? androidx.compose.ui.unit.d.h(d0Var2.d(), ArraysKt.pl(iArr9) + iA3) : androidx.compose.ui.unit.c.o(d0Var2.d());
        int iA4 = d0Var2.a() + (Math.min(d0Var2.y() ? iH2 : iP3, d0Var2.l()) - d0Var2.c());
        int i78 = iArrCopyOf4[0];
        List listP = d0Var2.p();
        int size = listP.size() - 1;
        if (size >= 0) {
            ArrayList arrayList3 = null;
            while (true) {
                int i79 = size - 1;
                int iIntValue = ((Number) listP.get(size)).intValue();
                int i80 = i78;
                int iH3 = d0Var2.j().h(iIntValue);
                iArr5 = iArrCopyOf4;
                if (iH3 == -2 || iH3 == -1) {
                    for (int i81 = 0; i81 < i33; i81++) {
                        n0 n0Var4 = (n0) arrayDequeArr5[i81].n();
                        if (!((n0Var4 != null ? n0Var4.getIndex() : -1) > iIntValue)) {
                            z20 = false;
                            break;
                        }
                    }
                    z20 = true;
                } else {
                    n0 n0Var5 = (n0) arrayDequeArr5[iH3].n();
                    if ((n0Var5 != null ? n0Var5.getIndex() : -1) <= iIntValue) {
                        z20 = false;
                        break;
                    }
                    z20 = true;
                }
                if (z20) {
                    list2 = listP;
                    i30 = i33;
                    long jS4 = d0Var2.s(d0Var2.h(), iIntValue, 0);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    n0 n0VarF4 = d0Var2.o().f(iIntValue, jS4);
                    int iN3 = i80 - n0VarF4.n();
                    n0VarF4.w(iN3, 0, iA4);
                    arrayList3.add(n0VarF4);
                    i78 = iN3;
                } else {
                    list2 = listP;
                    i30 = i33;
                    i78 = i80;
                }
                if (i79 < 0) {
                    break;
                }
                size = i79;
                iArrCopyOf4 = iArr5;
                i33 = i30;
                listP = list2;
            }
            obj = arrayList3;
        } else {
            iArr5 = iArrCopyOf4;
            obj = null;
        }
        if (obj == null) {
            obj = EmptyList.f107855a;
        }
        int[] iArr17 = iArr5;
        int i82 = i17;
        List<n0> listE = e(d0Var2, arrayDequeArr5, iArr17, iA4, i42, i82);
        int iN4 = iArr17[0];
        n0 n0Var6 = (n0) CollectionsKt.A3(listE);
        int index2 = n0Var6 != null ? n0Var6.getIndex() : -1;
        if (!g1Var3.M7() || d0Var2.b() == null || d0Var2.b().isEmpty()) {
            i25 = iA3;
            iArr6 = iArrCopyOf2;
            obj2 = obj;
            arrayList = null;
        } else {
            List listB = d0Var2.b();
            for (int size2 = listB.size() - 1; -1 < size2; size2--) {
                if (((p) listB.get(size2)).getIndex() > index2 && (size2 == 0 || ((p) listB.get(size2 - 1)).getIndex() <= index2)) {
                    pVar = (p) listB.get(size2);
                    break;
                }
            }
            pVar = null;
            p pVar2 = (p) CollectionsKt.u3(d0Var2.b());
            if (pVar != null && (index = pVar.getIndex()) <= (iMin = Math.min(pVar2.getIndex(), i16 - 1))) {
                ArrayList arrayList4 = null;
                while (true) {
                    if (arrayList4 != null) {
                        int size3 = arrayList4.size();
                        i25 = iA3;
                        int i83 = 0;
                        while (true) {
                            if (i83 >= size3) {
                                arrayList2 = arrayList4;
                                z19 = false;
                                break;
                            }
                            arrayList2 = arrayList4;
                            if (((n0) arrayList4.get(i83)).getIndex() == index) {
                                z19 = true;
                                break;
                            }
                            i83++;
                            arrayList4 = arrayList2;
                        }
                        z18 = z19;
                        if (z18) {
                            arrayList4 = arrayList2 == null ? new ArrayList() : arrayList2;
                            List listB2 = d0Var2.b();
                            int size4 = listB2.size();
                            iArr6 = iArrCopyOf2;
                            int i84 = 0;
                            while (true) {
                                if (i84 >= size4) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = listB2.get(i84);
                                List list3 = listB2;
                                if (((p) obj3).getIndex() == index) {
                                    break;
                                }
                                i84++;
                                listB2 = list3;
                            }
                            p pVar3 = (p) obj3;
                            int iE = pVar3 != null ? pVar3.e() : 0;
                            obj2 = obj;
                            n0 n0VarF5 = d0Var2.o().f(index, d0Var2.s(d0Var2.h(), index, iE));
                            arrayList4.add(n0VarF5);
                            int[] iArrA = d0Var2.q().a();
                            n0VarF5.w(iN4, iArrA.length > iE ? iArrA[iE] : 0, iA4);
                            iN4 = n0VarF5.n() + iN4;
                        } else {
                            iArr6 = iArrCopyOf2;
                            obj2 = obj;
                            arrayList4 = arrayList2;
                        }
                        if (index != iMin) {
                            break;
                        }
                        index++;
                        iA3 = i25;
                        iArrCopyOf2 = iArr6;
                        obj = obj2;
                    } else {
                        arrayList2 = arrayList4;
                        i25 = iA3;
                    }
                    if (z18) {
                    }
                    if (index != iMin) {
                    }
                }
                arrayList = arrayList4;
            }
        }
        List listP2 = d0Var2.p();
        int size5 = listP2.size();
        int i85 = 0;
        List arrayList5 = null;
        while (i85 < size5) {
            int iIntValue2 = ((Number) listP2.get(i85)).intValue();
            int i86 = i16;
            if (iIntValue2 >= i86) {
                list = listP2;
            } else {
                if (arrayList != null) {
                    int size6 = arrayList.size();
                    list = listP2;
                    int i87 = 0;
                    while (true) {
                        if (i87 >= size6) {
                            z17 = false;
                            break;
                        }
                        int i88 = i87;
                        if (((n0) arrayList.get(i87)).getIndex() == iIntValue2) {
                            z17 = true;
                            break;
                        }
                        i87 = i88 + 1;
                    }
                    z15 = z17;
                    if (!z15) {
                        z16 = false;
                        break;
                    }
                    int iH4 = d0Var2.j().h(iIntValue2);
                    if (iH4 == -2 || iH4 == -1) {
                        int length8 = iArr16.length;
                        int i89 = 0;
                        while (i89 < length8) {
                            int i90 = length8;
                            if (iArr16[i89] < iIntValue2) {
                                i89++;
                                length8 = i90;
                            }
                        }
                        z16 = true;
                    } else {
                        if (iArr16[iH4] >= iIntValue2) {
                            z16 = false;
                            break;
                        }
                        z16 = true;
                    }
                    if (z16) {
                        i28 = size5;
                        i29 = i85;
                        long jS5 = d0Var2.s(d0Var2.h(), iIntValue2, 0);
                        if (arrayList5 == null) {
                            arrayList5 = new ArrayList();
                        }
                        List list4 = arrayList5;
                        n0 n0VarF6 = d0Var.o().f(iIntValue2, jS5);
                        n0VarF6.w(iN4, 0, iA4);
                        int iN5 = n0VarF6.n() + iN4;
                        list4.add(n0VarF6);
                        arrayList5 = list4;
                        iN4 = iN5;
                    } else {
                        i28 = size5;
                        i29 = i85;
                    }
                    i85 = i29 + 1;
                    d0Var2 = d0Var;
                    i16 = i86;
                    listP2 = list;
                    size5 = i28;
                } else {
                    list = listP2;
                }
                if (!z15) {
                    z16 = false;
                    break;
                }
                if (z16) {
                }
                i85 = i29 + 1;
                d0Var2 = d0Var;
                i16 = i86;
                listP2 = list;
                size5 = i28;
            }
            z16 = false;
            if (z16) {
            }
            i85 = i29 + 1;
            d0Var2 = d0Var;
            i16 = i86;
            listP2 = list;
            size5 = i28;
        }
        int i91 = i16;
        if (arrayList5 == null) {
            arrayList5 = EmptyList.f107855a;
        }
        final ArrayList arrayList6 = new ArrayList();
        arrayList6.addAll((Collection) obj2);
        arrayList6.addAll(listE);
        if (arrayList != null) {
            arrayList6.addAll(arrayList);
        }
        arrayList6.addAll(arrayList5);
        d0Var.t().M().m((int) f10, iP3, iH2, arrayList6, d0Var.o().g(), d0Var.o(), d0Var.y(), g1Var3.M7(), d0Var.i(), d0Var.w(), ArraysKt.Nn(iArr6), ArraysKt.pl(iArr9) + i25, d0Var.f(), d0Var.g());
        if (!g1Var3.M7()) {
            long jI2 = d0Var.t().M().i();
            if (androidx.compose.foundation.h.a(androidx.compose.ui.unit.v.f37266b, jI2)) {
                i26 = i91;
                iH = iH2;
                i27 = iP3;
            } else {
                int i92 = d0Var.y() ? iH2 : iP3;
                i26 = i91;
                i27 = androidx.compose.ui.unit.d.i(d0Var.d(), Math.max(iP3, (int) (jI2 >> 32)));
                iH = androidx.compose.ui.unit.d.h(d0Var.d(), Math.max(iH2, (int) (jI2 & 4294967295L)));
                int i93 = d0Var.y() ? iH : i27;
                if (i93 != i92) {
                    int size7 = arrayList6.size();
                    for (int i94 = 0; i94 < size7; i94++) {
                        ((n0) arrayList6.get(i94)).y(i93);
                    }
                }
            }
        }
        int i95 = i18;
        int i96 = 0;
        while (true) {
            if (i96 >= i95) {
                z12 = false;
                break;
            }
            if (iArr9[i96] > d0Var.l()) {
                z12 = true;
                break;
            }
            i96++;
        }
        if (!z12) {
            int length9 = iArr16.length;
            int i97 = 0;
            while (true) {
                if (i97 >= length9) {
                    z14 = true;
                    break;
                }
                if (!(iArr16[i97] < i26 + (-1))) {
                    z14 = false;
                    break;
                }
                i97++;
            }
            z13 = z14;
        }
        final boolean zR = d0Var.r();
        final long jE = d0Var.e();
        final g1 g1Var5 = g1Var3;
        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return h0.w(d0Var, arrayList6, zR, jE, g1Var5, (t2.a) obj4);
            }
        };
        int i98 = i27;
        int i99 = iH;
        return new k0(iArr3, iArr6, f10, h1.h8(g1Var5, i98, i99, null, function1, 4, null), f13, z13, d0Var.y(), z24, d0Var.q(), d0Var.h().d(), g1Var5, i26, listE, (((long) i99) & 4294967295L) | (((long) i98) << 32), i42, i82, d0Var.c(), d0Var.a(), d0Var.m(), d0Var.f(), null);
    }

    private static final Unit t(t2.a aVar) {
        return Unit.f107790a;
    }

    private static final CharSequence u(n0 n0Var) {
        return String.valueOf(n0Var.getIndex());
    }

    private static final CharSequence v(n0 n0Var) {
        return String.valueOf(n0Var.getIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(d0 d0Var, final List list, final boolean z10, final long j10, final g1 g1Var, t2.a aVar) {
        aVar.Q0(new Function1() { // from class: androidx.compose.foundation.lazy.staggeredgrid.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return h0.x(list, z10, j10, g1Var, (t2.a) obj);
            }
        });
        d0Var.t().W().getValue();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(List list, boolean z10, long j10, g1 g1Var, t2.a aVar) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((n0) list.get(i10)).v(aVar, z10, j10, g1Var.M7());
        }
        return Unit.f107790a;
    }

    private static final boolean y(int[] iArr, int[] iArr2, d0 d0Var) {
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            if (iArr2[i10] < Math.max(-d0Var.m(), 0) && i11 > 0) {
                return true;
            }
        }
        return false;
    }

    private static final boolean z(int[] iArr, d0 d0Var, int[] iArr2, int i10) {
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (k(d0Var, iArr[i11], i11) == -1 && iArr2[i11] != iArr2[i10]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i12 = 0; i12 < length2; i12++) {
            if (k(d0Var, iArr[i12], i12) != -1 && iArr2[i12] >= iArr2[i10]) {
                return true;
            }
        }
        int iH = d0Var.j().h(0);
        return (iH == 0 || iH == -1 || iH == -2) ? false : true;
    }
}
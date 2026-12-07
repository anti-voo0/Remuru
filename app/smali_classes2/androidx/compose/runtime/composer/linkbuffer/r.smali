.class public final Landroidx/compose/runtime/composer/linkbuffer/r;
.super Landroidx/compose/runtime/u7;
.source "SlotTable.kt"

# interfaces
.implements Landroidx/compose/runtime/tooling/j;
.implements Ljava/lang/Iterable;
.implements Lkotlin/jvm/internal/markers/KMappedMarker;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/composer/linkbuffer/r$a;,
        Landroidx/compose/runtime/composer/linkbuffer/r$b;,
        Landroidx/compose/runtime/composer/linkbuffer/r$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/runtime/u7;",
        "Landroidx/compose/runtime/tooling/j;",
        "Ljava/lang/Iterable<",
        "Landroidx/compose/runtime/tooling/q;",
        ">;",
        "Lkotlin/jvm/internal/markers/KMappedMarker;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 2 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$Companion\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 6 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 7 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 8 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 9 ObjectList.kt\nandroidx/collection/ObjectList\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 IntSet.kt\nandroidx/collection/IntSet\n+ 12 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 13 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n*L\n1#1,1271:1\n326#1,5:1329\n87#1,7:1379\n87#1,7:1386\n87#1,3:1393\n91#1,3:1402\n87#1,7:1405\n342#1:1412\n343#1:1417\n333#1:1418\n350#1:1425\n351#1,2:1427\n353#1,12:1436\n334#1,11:1464\n326#1,5:1476\n87#1,3:1505\n91#1,3:1534\n319#1:1537\n319#1:1663\n333#1:1686\n350#1:1693\n351#1,2:1695\n353#1,12:1704\n334#1:1732\n314#1:1741\n314#1:1749\n324#1:1803\n324#1:1822\n70#2:1272\n70#2:1526\n702#3,4:1273\n701#3,9:1277\n1395#4,4:1286\n1395#4,4:1290\n1395#4,4:1294\n1395#4,4:1298\n1395#4,4:1302\n1395#4,4:1322\n1395#4,4:1373\n1395#4,4:1413\n1395#4,4:1551\n1395#4,4:1585\n1395#4,4:1677\n1395#4,4:1682\n527#5,10:1306\n537#5,5:1317\n542#5:1326\n549#5,6:1334\n555#5,2:1341\n557#5,3:1344\n560#5,4:1348\n564#5,4:1353\n527#5,10:1357\n537#5,5:1368\n542#5:1377\n528#5:1378\n549#5,6:1419\n709#5:1429\n710#5:1431\n711#5:1433\n712#5:1435\n555#5,2:1448\n557#5,3:1451\n560#5,4:1455\n564#5,4:1460\n549#5,6:1481\n555#5,2:1489\n557#5,3:1492\n560#5,4:1496\n564#5,4:1501\n530#5,7:1538\n537#5,5:1546\n542#5:1555\n709#5:1557\n710#5:1559\n711#5:1561\n712#5:1563\n494#5,5:1565\n500#5:1571\n530#5,7:1572\n537#5,5:1580\n542#5:1589\n518#5,2:1590\n520#5,3:1593\n524#5:1597\n549#5,8:1598\n557#5,3:1607\n560#5,4:1611\n564#5,4:1616\n549#5,8:1620\n557#5,3:1629\n560#5,8:1633\n549#5,8:1641\n557#5,3:1650\n560#5,4:1654\n564#5,4:1659\n530#5,7:1664\n537#5,5:1672\n542#5:1681\n549#5,6:1687\n709#5:1697\n710#5:1699\n711#5:1701\n712#5:1703\n555#5,2:1716\n557#5,3:1719\n560#5,4:1723\n564#5,4:1728\n709#5:1734\n710#5:1736\n711#5:1738\n712#5:1740\n494#5,5:1742\n500#5:1748\n494#5,5:1750\n500#5:1756\n709#5:1763\n710#5:1765\n711#5:1767\n712#5:1769\n702#5,2:1793\n704#5:1796\n705#5:1799\n518#5,2:1804\n520#5,3:1807\n524#5:1811\n709#5:1812\n710#5:1814\n711#5:1816\n712#5:1818\n518#5,2:1823\n520#5,2:1826\n522#5:1829\n524#5:1831\n952#6:1316\n958#6:1327\n961#6:1340\n949#6:1343\n955#6:1347\n952#6:1367\n961#6:1426\n1080#6:1430\n1077#6:1432\n1082#6:1434\n949#6:1450\n955#6:1454\n946#6:1487\n952#6:1488\n949#6:1491\n955#6:1495\n952#6:1545\n961#6:1556\n1080#6:1558\n1077#6:1560\n1082#6:1562\n958#6:1564\n949#6:1570\n952#6:1579\n955#6:1592\n949#6:1596\n949#6:1606\n955#6:1610\n949#6:1628\n955#6:1632\n949#6:1649\n955#6:1653\n952#6:1671\n961#6:1694\n1080#6:1698\n1077#6:1700\n1082#6:1702\n949#6:1718\n955#6:1722\n961#6:1733\n1080#6:1735\n1077#6:1737\n1082#6:1739\n949#6:1747\n949#6:1755\n949#6:1757\n955#6:1758\n958#6:1759\n961#6:1761\n961#6:1762\n1080#6:1764\n1077#6:1766\n1082#6:1768\n958#6:1770\n958#6:1773\n958#6:1776\n946#6:1779\n961#6:1780\n958#6:1781\n946#6:1782\n961#6:1783\n958#6:1784\n1077#6:1792\n1080#6:1795\n1082#6:1797\n1077#6:1798\n955#6:1806\n949#6:1810\n1080#6:1813\n1077#6:1815\n1082#6:1817\n952#6:1819\n961#6:1820\n958#6:1821\n955#6:1825\n958#6:1828\n949#6:1830\n987#6:1832\n958#6:1833\n984#6:1835\n958#6:1836\n529#7:1328\n529#7:1760\n529#7:1771\n529#7:1774\n529#7:1777\n529#7:1786\n529#7:1787\n529#7:1788\n529#7:1789\n529#7:1790\n529#7:1791\n529#7:1800\n529#7:1801\n529#7:1802\n529#7:1838\n84#8:1352\n84#8:1459\n84#8:1500\n84#8:1615\n84#8:1658\n84#8:1727\n287#9,6:1396\n1#10:1475\n255#11,4:1508\n225#11,7:1512\n236#11,3:1520\n239#11,2:1524\n242#11,6:1527\n259#11:1533\n1399#12:1519\n1270#12:1523\n169#13:1772\n162#13:1775\n178#13:1778\n124#13:1785\n124#13:1834\n114#13:1837\n124#13:1839\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n*L\n147#1:1329,5\n173#1:1379,7\n177#1:1386,7\n186#1:1393,3\n186#1:1402,3\n220#1:1405,7\n223#1:1412\n223#1:1417\n223#1:1418\n223#1:1425\n223#1:1427,2\n223#1:1436,12\n223#1:1464,11\n237#1:1476,5\n265#1:1505,3\n265#1:1534,3\n282#1:1537\n337#1:1663\n343#1:1686\n343#1:1693\n343#1:1695,2\n343#1:1704,12\n343#1:1732\n454#1:1741\n520#1:1749\n451#1:1803\n490#1:1822\n63#1:1272\n267#1:1526\n84#1:1273,4\n84#1:1277,9\n105#1:1286,4\n111#1:1290,4\n116#1:1294,4\n117#1:1298,4\n125#1:1302,4\n133#1:1322,4\n165#1:1373,4\n223#1:1413,4\n282#1:1551,4\n319#1:1585,4\n337#1:1677,4\n342#1:1682,4\n133#1:1306,10\n133#1:1317,5\n133#1:1326\n147#1:1334,6\n147#1:1341,2\n147#1:1344,3\n147#1:1348,4\n147#1:1353,4\n165#1:1357,10\n165#1:1368,5\n165#1:1377\n165#1:1378\n223#1:1419,6\n223#1:1429\n223#1:1431\n223#1:1433\n223#1:1435\n223#1:1448,2\n223#1:1451,3\n223#1:1455,4\n223#1:1460,4\n237#1:1481,6\n237#1:1489,2\n237#1:1492,3\n237#1:1496,4\n237#1:1501,4\n282#1:1538,7\n282#1:1546,5\n282#1:1555\n300#1:1557\n300#1:1559\n300#1:1561\n300#1:1563\n314#1:1565,5\n314#1:1571\n319#1:1572,7\n319#1:1580,5\n319#1:1589\n324#1:1590,2\n324#1:1593,3\n324#1:1597\n330#1:1598,8\n330#1:1607,3\n330#1:1611,4\n330#1:1616,4\n330#1:1620,8\n330#1:1629,3\n330#1:1633,8\n333#1:1641,8\n333#1:1650,3\n333#1:1654,4\n333#1:1659,4\n337#1:1664,7\n337#1:1672,5\n337#1:1681\n343#1:1687,6\n343#1:1697\n343#1:1699\n343#1:1701\n343#1:1703\n343#1:1716,2\n343#1:1719,3\n343#1:1723,4\n343#1:1728,4\n352#1:1734\n352#1:1736\n352#1:1738\n352#1:1740\n454#1:1742,5\n454#1:1748\n520#1:1750,5\n520#1:1756\n542#1:1763\n542#1:1765\n542#1:1767\n542#1:1769\n425#1:1793,2\n425#1:1796\n425#1:1799\n451#1:1804,2\n451#1:1807,3\n451#1:1811\n466#1:1812\n466#1:1814\n466#1:1816\n466#1:1818\n490#1:1823,2\n490#1:1826,2\n490#1:1829\n490#1:1831\n133#1:1316\n142#1:1327\n148#1:1340\n147#1:1343\n147#1:1347\n165#1:1367\n223#1:1426\n223#1:1430\n223#1:1432\n223#1:1434\n223#1:1450\n223#1:1454\n238#1:1487\n251#1:1488\n237#1:1491\n237#1:1495\n282#1:1545\n298#1:1556\n300#1:1558\n300#1:1560\n300#1:1562\n303#1:1564\n314#1:1570\n319#1:1579\n324#1:1592\n324#1:1596\n330#1:1606\n330#1:1610\n330#1:1628\n330#1:1632\n333#1:1649\n333#1:1653\n337#1:1671\n343#1:1694\n343#1:1698\n343#1:1700\n343#1:1702\n343#1:1718\n343#1:1722\n350#1:1733\n352#1:1735\n352#1:1737\n352#1:1739\n454#1:1747\n520#1:1755\n531#1:1757\n533#1:1758\n535#1:1759\n538#1:1761\n541#1:1762\n542#1:1764\n542#1:1766\n542#1:1768\n549#1:1770\n555#1:1773\n561#1:1776\n566#1:1779\n568#1:1780\n570#1:1781\n391#1:1782\n393#1:1783\n394#1:1784\n423#1:1792\n425#1:1795\n425#1:1797\n425#1:1798\n451#1:1806\n451#1:1810\n466#1:1813\n466#1:1815\n466#1:1817\n482#1:1819\n485#1:1820\n489#1:1821\n490#1:1825\n492#1:1828\n490#1:1830\n502#1:1832\n502#1:1833\n517#1:1835\n517#1:1836\n142#1:1328\n535#1:1760\n550#1:1771\n556#1:1774\n562#1:1777\n403#1:1786\n406#1:1787\n409#1:1788\n412#1:1789\n415#1:1790\n418#1:1791\n426#1:1800\n430#1:1801\n434#1:1802\n517#1:1838\n147#1:1352\n223#1:1459\n237#1:1500\n330#1:1615\n333#1:1658\n343#1:1727\n187#1:1396,6\n266#1:1508,4\n266#1:1512,7\n266#1:1520,3\n266#1:1524,2\n266#1:1527,6\n266#1:1533\n266#1:1519\n266#1:1523\n551#1:1772\n557#1:1775\n563#1:1778\n395#1:1785\n502#1:1834\n517#1:1837\n517#1:1839\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00e6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010 \n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010(\n\u0002\u0008.\n\u0002\u0010\u0015\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u000b\u0008\u0001\u0018\u0000 \u00bf\u00012\u00020\u00012\u00020\u00022\u0008\u0012\u0004\u0012\u00020\u00040\u0003:\u0006\u0097\u0001\u009c\u0001\u00c0\u0001B/\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0011\u0010\u0015\u001a\u00060\u0013j\u0002`\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J)\u0010\u001e\u001a\u00020\u00002\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00170\u001a\u00a2\u0006\u0002\u0008\u001cH\u0086\u0008\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ/\u0010\"\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010 2\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00028\u00000\u001a\u00a2\u0006\u0002\u0008\u001cH\u0086\u0008\u00a2\u0006\u0004\u0008\"\u0010#J/\u0010%\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010 2\u0017\u0010\u001d\u001a\u0013\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00028\u00000\u001a\u00a2\u0006\u0002\u0008\u001cH\u0086\u0008\u00a2\u0006\u0004\u0008%\u0010#J\r\u0010&\u001a\u00020$\u00a2\u0006\u0004\u0008&\u0010\'J\u0015\u0010)\u001a\u00020\u00172\u0006\u0010(\u001a\u00020$\u00a2\u0006\u0004\u0008)\u0010*J\r\u0010+\u001a\u00020!\u00a2\u0006\u0004\u0008+\u0010,J\u0015\u0010.\u001a\u00020\u00172\u0006\u0010-\u001a\u00020!\u00a2\u0006\u0004\u0008.\u0010/J\u001c\u00100\u001a\u00020\t2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0086\u0002\u00a2\u0006\u0004\u00080\u00101J\u0018\u00104\u001a\u00020\t2\u0006\u00103\u001a\u000202H\u0086\u0002\u00a2\u0006\u0004\u00084\u00105J\u0019\u00108\u001a\u00020\t2\n\u00107\u001a\u00060\u0005j\u0002`6\u00a2\u0006\u0004\u00088\u00101J\u0019\u00109\u001a\u00020\t2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e\u00a2\u0006\u0004\u00089\u00101J\u001d\u0010<\u001a\u00020\t2\u0006\u0010:\u001a\u0002022\u0006\u0010;\u001a\u000202\u00a2\u0006\u0004\u0008<\u0010=J\u0017\u0010@\u001a\u00020\u00172\u0006\u0010?\u001a\u00020>H\u0016\u00a2\u0006\u0004\u0008@\u0010AJ\u0017\u0010B\u001a\u00020\u00172\u0006\u0010?\u001a\u00020>H\u0016\u00a2\u0006\u0004\u0008B\u0010AJ5\u0010J\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020I0H2\n\u0010D\u001a\u0006\u0012\u0002\u0008\u00030C2\u000c\u0010G\u001a\u0008\u0012\u0004\u0012\u00020F0EH\u0016\u00a2\u0006\u0004\u0008J\u0010KJ\u0019\u0010N\u001a\u0004\u0018\u00010\u00042\u0006\u0010M\u001a\u00020LH\u0016\u00a2\u0006\u0004\u0008N\u0010OJ\u001f\u0010Q\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u00103\u001a\u00020PH\u0016\u00a2\u0006\u0004\u0008Q\u0010RJ\u001f\u0010U\u001a\u00020\t2\u0006\u0010S\u001a\u00020P2\u0006\u0010T\u001a\u00020PH\u0016\u00a2\u0006\u0004\u0008U\u0010VJ\u001f\u0010X\u001a\u00020\u00172\u0006\u0010?\u001a\u00020>2\u0006\u0010W\u001a\u00020IH\u0016\u00a2\u0006\u0004\u0008X\u0010YJ\u000f\u0010Z\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008Z\u0010\u0019J\u001f\u0010]\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\\2\u0006\u0010[\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008]\u0010^J\u0017\u0010`\u001a\u00020\t2\u0006\u0010_\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008`\u0010aJ\u001d\u0010b\u001a\u0004\u0018\u00010\u00102\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000\u00a2\u0006\u0004\u0008b\u0010\u0012JC\u0010f\u001a\u00020\u00172\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e2%\u0010e\u001a!\u0012\u0017\u0012\u00150\u0005j\u0002`\u000e\u00a2\u0006\u000c\u0008c\u0012\u0008\u0008d\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\u0008\u00a2\u0006\u0004\u0008f\u0010gJC\u0010h\u001a\u00020\u00172\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e2%\u0010e\u001a!\u0012\u0017\u0012\u00150\u0005j\u0002`\u000e\u00a2\u0006\u000c\u0008c\u0012\u0008\u0008d\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\u0008\u00a2\u0006\u0004\u0008h\u0010gJC\u0010i\u001a\u00020\u00172\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e2%\u0010e\u001a!\u0012\u0017\u0012\u00150\u0005j\u0002`\u000e\u00a2\u0006\u000c\u0008c\u0012\u0008\u0008d\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\u0008\u00a2\u0006\u0004\u0008i\u0010gJM\u0010k\u001a\u00020\u00172\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e2\u0008\u0008\u0002\u0010j\u001a\u00020\t2%\u0010e\u001a!\u0012\u0017\u0012\u00150\u0005j\u0002`\u000e\u00a2\u0006\u000c\u0008c\u0012\u0008\u0008d\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\u0008\u00a2\u0006\u0004\u0008k\u0010lJ7\u0010m\u001a\u00020\u00172%\u0010e\u001a!\u0012\u0017\u0012\u00150\u0005j\u0002`\u000e\u00a2\u0006\u000c\u0008c\u0012\u0008\u0008d\u0012\u0004\u0008\u0008(\u000f\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\u0008\u00a2\u0006\u0004\u0008m\u0010nJ\'\u0010o\u001a\u00020\t2\n\u0010T\u001a\u00060\u0005j\u0002`\u000e2\n\u0010S\u001a\u00060\u0005j\u0002`\u000eH\u0000\u00a2\u0006\u0004\u0008o\u0010pJ5\u0010s\u001a\u00020\u00172#\u0010r\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010L\u00a2\u0006\u000c\u0008c\u0012\u0008\u0008d\u0012\u0004\u0008\u0008(q\u0012\u0004\u0012\u00020\u00170\u001aH\u0080\u0008\u00a2\u0006\u0004\u0008s\u0010nJV\u0010v\u001a\u00020\u00172\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e28\u0010r\u001a4\u0012\u0015\u0012\u0013\u0018\u00010L\u00a2\u0006\u000c\u0008c\u0012\u0008\u0008d\u0012\u0004\u0008\u0008(q\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008c\u0012\u0008\u0008d\u0012\u0004\u0008\u0008(u\u0012\u0004\u0012\u00020\u00170tH\u0080\u0008\u00a2\u0006\u0004\u0008v\u0010wJ\r\u0010x\u001a\u00020\u0000\u00a2\u0006\u0004\u0008x\u0010yJ\u000f\u0010z\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008z\u0010\u0019J\u000f\u0010{\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008{\u0010\u0019J\u000f\u0010}\u001a\u00020|H\u0016\u00a2\u0006\u0004\u0008}\u0010~J\u0018\u0010\u0080\u0001\u001a\u00020|2\u0006\u0010\u007f\u001a\u00020\t\u00a2\u0006\u0006\u0008\u0080\u0001\u0010\u0081\u0001J\u0011\u0010\u0082\u0001\u001a\u00020\u0017H\u0016\u00a2\u0006\u0005\u0008\u0082\u0001\u0010\u0019J\u001a\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0083\u0001H\u0096\u0002\u00a2\u0006\u0006\u0008\u0084\u0001\u0010\u0085\u0001J\u001e\u0010\u0086\u0001\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000\u00a2\u0006\u0006\u0008\u0086\u0001\u0010\u0087\u0001J\u001e\u0010\u0088\u0001\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000\u00a2\u0006\u0006\u0008\u0088\u0001\u0010\u0087\u0001J\u001d\u0010\u0089\u0001\u001a\u00020\t2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000\u00a2\u0006\u0005\u0008\u0089\u0001\u00101J(\u0010\u008a\u0001\u001a\u0004\u0018\u00010L2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000e2\u0006\u0010u\u001a\u00020\u0005H\u0000\u00a2\u0006\u0006\u0008\u008a\u0001\u0010\u008b\u0001J \u0010\u008c\u0001\u001a\u0004\u0018\u00010L2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000\u00a2\u0006\u0006\u0008\u008c\u0001\u0010\u008d\u0001J \u0010\u008e\u0001\u001a\u0004\u0018\u00010L2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000\u00a2\u0006\u0006\u0008\u008e\u0001\u0010\u008d\u0001J \u0010\u008f\u0001\u001a\u0004\u0018\u00010L2\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000\u00a2\u0006\u0006\u0008\u008f\u0001\u0010\u008d\u0001J\u001e\u0010\u0090\u0001\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000\u00a2\u0006\u0006\u0008\u0090\u0001\u0010\u0087\u0001J\u001e\u0010\u0091\u0001\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000\u00a2\u0006\u0006\u0008\u0091\u0001\u0010\u0087\u0001J\u001e\u0010\u0092\u0001\u001a\u00020\u00052\n\u0010\u000f\u001a\u00060\u0005j\u0002`\u000eH\u0000\u00a2\u0006\u0006\u0008\u0092\u0001\u0010\u0087\u0001J\u001a\u0010\u0093\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\u0003H\u0016\u00a2\u0006\u0006\u0008\u0093\u0001\u0010\u0094\u0001J\u0012\u0010\u0095\u0001\u001a\u00020LH\u0000\u00a2\u0006\u0006\u0008\u0095\u0001\u0010\u0096\u0001R\'\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0017\n\u0005\u0008\u0097\u0001\u0010Q\u001a\u0006\u0008\u0098\u0001\u0010\u0099\u0001\"\u0006\u0008\u009a\u0001\u0010\u009b\u0001R\u001b\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u0010\n\u0006\u0008\u009c\u0001\u0010\u009d\u0001\u001a\u0006\u0008\u009e\u0001\u0010\u009f\u0001R(\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00a0\u0001\u0010\u00a1\u0001\u001a\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001\"\u0006\u0008\u00a4\u0001\u0010\u00a5\u0001R(\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00a6\u0001\u0010\u00a1\u0001\u001a\u0006\u0008\u00a7\u0001\u0010\u00a3\u0001\"\u0006\u0008\u00a8\u0001\u0010\u00a5\u0001R\u001b\u0010\u00ab\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a9\u0001\u0010\u00aa\u0001R\u0018\u0010\u00ad\u0001\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0007\n\u0005\u0008\u00ac\u0001\u0010QR)\u0010\u00b1\u0001\u001a\u00020\u00052\u0007\u0010\u00ae\u0001\u001a\u00020\u00058\u0006@BX\u0086\u000e\u00a2\u0006\u000f\n\u0005\u0008\u00af\u0001\u0010Q\u001a\u0006\u0008\u00b0\u0001\u0010\u0099\u0001R\u0018\u0010\u00b5\u0001\u001a\u00030\u00b2\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b3\u0001\u0010\u00b4\u0001R \u0010\u00b9\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010L0\u00b6\u00018BX\u0082\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00b7\u0001\u0010\u00b8\u0001R\u0014\u0010\u00bb\u0001\u001a\u00020\t8F\u00a2\u0006\u0008\u001a\u0006\u0008\u00ba\u0001\u0010\u00a3\u0001R\u001d\u0010\u00bd\u0001\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00bc\u0001\u0010\u0094\u0001R\u0017\u0010\u00be\u0001\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0008\u001a\u0006\u0008\u00be\u0001\u0010\u00a3\u0001\u00a8\u0006\u00c1\u0001"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/r;",
        "Landroidx/compose/runtime/u7;",
        "Landroidx/compose/runtime/tooling/j;",
        "",
        "Landroidx/compose/runtime/tooling/q;",
        "",
        "root",
        "Landroidx/compose/runtime/composer/linkbuffer/t;",
        "addressSpace",
        "",
        "recordSourceInformation",
        "recordCallByInformation",
        "<init>",
        "(ILandroidx/compose/runtime/composer/linkbuffer/t;ZZ)V",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;",
        "group",
        "Landroidx/compose/runtime/m6;",
        "m0",
        "(I)Landroidx/compose/runtime/m6;",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;",
        "T0",
        "()J",
        "",
        "B",
        "()V",
        "Lkotlin/Function1;",
        "Landroidx/compose/runtime/composer/linkbuffer/u;",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "a0",
        "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/composer/linkbuffer/r;",
        "T",
        "Landroidx/compose/runtime/composer/linkbuffer/w;",
        "l0",
        "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "Landroidx/compose/runtime/composer/linkbuffer/e0;",
        "S0",
        "Q0",
        "()Landroidx/compose/runtime/composer/linkbuffer/e0;",
        "reader",
        "e0",
        "(Landroidx/compose/runtime/composer/linkbuffer/e0;)V",
        "P0",
        "()Landroidx/compose/runtime/composer/linkbuffer/w;",
        "editor",
        "c0",
        "(Landroidx/compose/runtime/composer/linkbuffer/w;)V",
        "h0",
        "(I)Z",
        "Landroidx/compose/runtime/composer/linkbuffer/k;",
        "anchor",
        "i0",
        "(Landroidx/compose/runtime/composer/linkbuffer/k;)Z",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupFlags;",
        "flags",
        "j0",
        "J0",
        "groupAnchor",
        "childAnchor",
        "L0",
        "(Landroidx/compose/runtime/composer/linkbuffer/k;Landroidx/compose/runtime/composer/linkbuffer/k;)Z",
        "Le0/e;",
        "rememberManager",
        "s",
        "(Le0/e;)V",
        "x",
        "Landroidx/compose/runtime/h;",
        "applier",
        "Landroidx/collection/z2;",
        "Landroidx/compose/runtime/v4;",
        "references",
        "Landroidx/collection/h3;",
        "Landroidx/compose/runtime/u4;",
        "F",
        "(Landroidx/compose/runtime/h;Landroidx/collection/z2;)Landroidx/collection/h3;",
        "",
        "identityToFind",
        "l",
        "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;",
        "Landroidx/compose/runtime/g;",
        "I",
        "(ILandroidx/compose/runtime/g;)Z",
        "parent",
        "child",
        "J",
        "(Landroidx/compose/runtime/g;Landroidx/compose/runtime/g;)Z",
        "state",
        "E",
        "(Le0/e;Landroidx/compose/runtime/u4;)V",
        "M",
        "target",
        "",
        "O",
        "(I)Ljava/util/List;",
        "scope",
        "Q",
        "(Landroidx/compose/runtime/m6;)Z",
        "u0",
        "Lkotlin/ParameterName;",
        "name",
        "visit",
        "g1",
        "(ILkotlin/jvm/functions/Function1;)V",
        "f1",
        "c1",
        "includeSiblingsOfStartGroup",
        "d1",
        "(IZLkotlin/jvm/functions/Function1;)V",
        "i1",
        "(Lkotlin/jvm/functions/Function1;)V",
        "M0",
        "(II)Z",
        "slot",
        "action",
        "p0",
        "Lkotlin/Function2;",
        "index",
        "o0",
        "(ILkotlin/jvm/functions/Function2;)V",
        "N0",
        "()Landroidx/compose/runtime/composer/linkbuffer/r;",
        "w",
        "t",
        "",
        "S",
        "()Ljava/lang/String;",
        "includeSlots",
        "Y0",
        "(Z)Ljava/lang/String;",
        "U",
        "",
        "iterator",
        "()Ljava/util/Iterator;",
        "O0",
        "(I)I",
        "n0",
        "C0",
        "G0",
        "(II)Ljava/lang/Object;",
        "F0",
        "(I)Ljava/lang/Object;",
        "A0",
        "E0",
        "D0",
        "I0",
        "B0",
        "G",
        "()Ljava/lang/Iterable;",
        "a1",
        "()Ljava/lang/Object;",
        "b",
        "x0",
        "()I",
        "X0",
        "(I)V",
        "c",
        "Landroidx/compose/runtime/composer/linkbuffer/t;",
        "q0",
        "()Landroidx/compose/runtime/composer/linkbuffer/t;",
        "d",
        "Z",
        "w0",
        "()Z",
        "W0",
        "(Z)V",
        "e",
        "v0",
        "U0",
        "f",
        "Landroidx/compose/runtime/composer/linkbuffer/w;",
        "currentEditor",
        "g",
        "openReaders",
        "value",
        "h",
        "z0",
        "version",
        "",
        "r0",
        "()[I",
        "groups",
        "",
        "y0",
        "()[Ljava/lang/Object;",
        "slots",
        "s0",
        "hasEditor",
        "n",
        "compositionGroups",
        "isEmpty",
        "i",
        "a",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 2 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n+ 3 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$Companion\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 6 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 7 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 8 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 9 ObjectList.kt\nandroidx/collection/ObjectList\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 IntSet.kt\nandroidx/collection/IntSet\n+ 12 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 13 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n*L\n1#1,1271:1\n326#1,5:1329\n87#1,7:1379\n87#1,7:1386\n87#1,3:1393\n91#1,3:1402\n87#1,7:1405\n342#1:1412\n343#1:1417\n333#1:1418\n350#1:1425\n351#1,2:1427\n353#1,12:1436\n334#1,11:1464\n326#1,5:1476\n87#1,3:1505\n91#1,3:1534\n319#1:1537\n319#1:1663\n333#1:1686\n350#1:1693\n351#1,2:1695\n353#1,12:1704\n334#1:1732\n314#1:1741\n314#1:1749\n324#1:1803\n324#1:1822\n70#2:1272\n70#2:1526\n702#3,4:1273\n701#3,9:1277\n1395#4,4:1286\n1395#4,4:1290\n1395#4,4:1294\n1395#4,4:1298\n1395#4,4:1302\n1395#4,4:1322\n1395#4,4:1373\n1395#4,4:1413\n1395#4,4:1551\n1395#4,4:1585\n1395#4,4:1677\n1395#4,4:1682\n527#5,10:1306\n537#5,5:1317\n542#5:1326\n549#5,6:1334\n555#5,2:1341\n557#5,3:1344\n560#5,4:1348\n564#5,4:1353\n527#5,10:1357\n537#5,5:1368\n542#5:1377\n528#5:1378\n549#5,6:1419\n709#5:1429\n710#5:1431\n711#5:1433\n712#5:1435\n555#5,2:1448\n557#5,3:1451\n560#5,4:1455\n564#5,4:1460\n549#5,6:1481\n555#5,2:1489\n557#5,3:1492\n560#5,4:1496\n564#5,4:1501\n530#5,7:1538\n537#5,5:1546\n542#5:1555\n709#5:1557\n710#5:1559\n711#5:1561\n712#5:1563\n494#5,5:1565\n500#5:1571\n530#5,7:1572\n537#5,5:1580\n542#5:1589\n518#5,2:1590\n520#5,3:1593\n524#5:1597\n549#5,8:1598\n557#5,3:1607\n560#5,4:1611\n564#5,4:1616\n549#5,8:1620\n557#5,3:1629\n560#5,8:1633\n549#5,8:1641\n557#5,3:1650\n560#5,4:1654\n564#5,4:1659\n530#5,7:1664\n537#5,5:1672\n542#5:1681\n549#5,6:1687\n709#5:1697\n710#5:1699\n711#5:1701\n712#5:1703\n555#5,2:1716\n557#5,3:1719\n560#5,4:1723\n564#5,4:1728\n709#5:1734\n710#5:1736\n711#5:1738\n712#5:1740\n494#5,5:1742\n500#5:1748\n494#5,5:1750\n500#5:1756\n709#5:1763\n710#5:1765\n711#5:1767\n712#5:1769\n702#5,2:1793\n704#5:1796\n705#5:1799\n518#5,2:1804\n520#5,3:1807\n524#5:1811\n709#5:1812\n710#5:1814\n711#5:1816\n712#5:1818\n518#5,2:1823\n520#5,2:1826\n522#5:1829\n524#5:1831\n952#6:1316\n958#6:1327\n961#6:1340\n949#6:1343\n955#6:1347\n952#6:1367\n961#6:1426\n1080#6:1430\n1077#6:1432\n1082#6:1434\n949#6:1450\n955#6:1454\n946#6:1487\n952#6:1488\n949#6:1491\n955#6:1495\n952#6:1545\n961#6:1556\n1080#6:1558\n1077#6:1560\n1082#6:1562\n958#6:1564\n949#6:1570\n952#6:1579\n955#6:1592\n949#6:1596\n949#6:1606\n955#6:1610\n949#6:1628\n955#6:1632\n949#6:1649\n955#6:1653\n952#6:1671\n961#6:1694\n1080#6:1698\n1077#6:1700\n1082#6:1702\n949#6:1718\n955#6:1722\n961#6:1733\n1080#6:1735\n1077#6:1737\n1082#6:1739\n949#6:1747\n949#6:1755\n949#6:1757\n955#6:1758\n958#6:1759\n961#6:1761\n961#6:1762\n1080#6:1764\n1077#6:1766\n1082#6:1768\n958#6:1770\n958#6:1773\n958#6:1776\n946#6:1779\n961#6:1780\n958#6:1781\n946#6:1782\n961#6:1783\n958#6:1784\n1077#6:1792\n1080#6:1795\n1082#6:1797\n1077#6:1798\n955#6:1806\n949#6:1810\n1080#6:1813\n1077#6:1815\n1082#6:1817\n952#6:1819\n961#6:1820\n958#6:1821\n955#6:1825\n958#6:1828\n949#6:1830\n987#6:1832\n958#6:1833\n984#6:1835\n958#6:1836\n529#7:1328\n529#7:1760\n529#7:1771\n529#7:1774\n529#7:1777\n529#7:1786\n529#7:1787\n529#7:1788\n529#7:1789\n529#7:1790\n529#7:1791\n529#7:1800\n529#7:1801\n529#7:1802\n529#7:1838\n84#8:1352\n84#8:1459\n84#8:1500\n84#8:1615\n84#8:1658\n84#8:1727\n287#9,6:1396\n1#10:1475\n255#11,4:1508\n225#11,7:1512\n236#11,3:1520\n239#11,2:1524\n242#11,6:1527\n259#11:1533\n1399#12:1519\n1270#12:1523\n169#13:1772\n162#13:1775\n178#13:1778\n124#13:1785\n124#13:1834\n114#13:1837\n124#13:1839\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n*L\n147#1:1329,5\n173#1:1379,7\n177#1:1386,7\n186#1:1393,3\n186#1:1402,3\n220#1:1405,7\n223#1:1412\n223#1:1417\n223#1:1418\n223#1:1425\n223#1:1427,2\n223#1:1436,12\n223#1:1464,11\n237#1:1476,5\n265#1:1505,3\n265#1:1534,3\n282#1:1537\n337#1:1663\n343#1:1686\n343#1:1693\n343#1:1695,2\n343#1:1704,12\n343#1:1732\n454#1:1741\n520#1:1749\n451#1:1803\n490#1:1822\n63#1:1272\n267#1:1526\n84#1:1273,4\n84#1:1277,9\n105#1:1286,4\n111#1:1290,4\n116#1:1294,4\n117#1:1298,4\n125#1:1302,4\n133#1:1322,4\n165#1:1373,4\n223#1:1413,4\n282#1:1551,4\n319#1:1585,4\n337#1:1677,4\n342#1:1682,4\n133#1:1306,10\n133#1:1317,5\n133#1:1326\n147#1:1334,6\n147#1:1341,2\n147#1:1344,3\n147#1:1348,4\n147#1:1353,4\n165#1:1357,10\n165#1:1368,5\n165#1:1377\n165#1:1378\n223#1:1419,6\n223#1:1429\n223#1:1431\n223#1:1433\n223#1:1435\n223#1:1448,2\n223#1:1451,3\n223#1:1455,4\n223#1:1460,4\n237#1:1481,6\n237#1:1489,2\n237#1:1492,3\n237#1:1496,4\n237#1:1501,4\n282#1:1538,7\n282#1:1546,5\n282#1:1555\n300#1:1557\n300#1:1559\n300#1:1561\n300#1:1563\n314#1:1565,5\n314#1:1571\n319#1:1572,7\n319#1:1580,5\n319#1:1589\n324#1:1590,2\n324#1:1593,3\n324#1:1597\n330#1:1598,8\n330#1:1607,3\n330#1:1611,4\n330#1:1616,4\n330#1:1620,8\n330#1:1629,3\n330#1:1633,8\n333#1:1641,8\n333#1:1650,3\n333#1:1654,4\n333#1:1659,4\n337#1:1664,7\n337#1:1672,5\n337#1:1681\n343#1:1687,6\n343#1:1697\n343#1:1699\n343#1:1701\n343#1:1703\n343#1:1716,2\n343#1:1719,3\n343#1:1723,4\n343#1:1728,4\n352#1:1734\n352#1:1736\n352#1:1738\n352#1:1740\n454#1:1742,5\n454#1:1748\n520#1:1750,5\n520#1:1756\n542#1:1763\n542#1:1765\n542#1:1767\n542#1:1769\n425#1:1793,2\n425#1:1796\n425#1:1799\n451#1:1804,2\n451#1:1807,3\n451#1:1811\n466#1:1812\n466#1:1814\n466#1:1816\n466#1:1818\n490#1:1823,2\n490#1:1826,2\n490#1:1829\n490#1:1831\n133#1:1316\n142#1:1327\n148#1:1340\n147#1:1343\n147#1:1347\n165#1:1367\n223#1:1426\n223#1:1430\n223#1:1432\n223#1:1434\n223#1:1450\n223#1:1454\n238#1:1487\n251#1:1488\n237#1:1491\n237#1:1495\n282#1:1545\n298#1:1556\n300#1:1558\n300#1:1560\n300#1:1562\n303#1:1564\n314#1:1570\n319#1:1579\n324#1:1592\n324#1:1596\n330#1:1606\n330#1:1610\n330#1:1628\n330#1:1632\n333#1:1649\n333#1:1653\n337#1:1671\n343#1:1694\n343#1:1698\n343#1:1700\n343#1:1702\n343#1:1718\n343#1:1722\n350#1:1733\n352#1:1735\n352#1:1737\n352#1:1739\n454#1:1747\n520#1:1755\n531#1:1757\n533#1:1758\n535#1:1759\n538#1:1761\n541#1:1762\n542#1:1764\n542#1:1766\n542#1:1768\n549#1:1770\n555#1:1773\n561#1:1776\n566#1:1779\n568#1:1780\n570#1:1781\n391#1:1782\n393#1:1783\n394#1:1784\n423#1:1792\n425#1:1795\n425#1:1797\n425#1:1798\n451#1:1806\n451#1:1810\n466#1:1813\n466#1:1815\n466#1:1817\n482#1:1819\n485#1:1820\n489#1:1821\n490#1:1825\n492#1:1828\n490#1:1830\n502#1:1832\n502#1:1833\n517#1:1835\n517#1:1836\n142#1:1328\n535#1:1760\n550#1:1771\n556#1:1774\n562#1:1777\n403#1:1786\n406#1:1787\n409#1:1788\n412#1:1789\n415#1:1790\n418#1:1791\n426#1:1800\n430#1:1801\n434#1:1802\n517#1:1838\n147#1:1352\n223#1:1459\n237#1:1500\n330#1:1615\n333#1:1658\n343#1:1727\n187#1:1396,6\n266#1:1508,4\n266#1:1512,7\n266#1:1520,3\n266#1:1524,2\n266#1:1527,6\n266#1:1533\n266#1:1519\n266#1:1523\n551#1:1772\n557#1:1775\n563#1:1778\n395#1:1785\n502#1:1834\n517#1:1837\n517#1:1839\n*E\n"
    }
.end annotation


# static fields
.field public static final i:Landroidx/compose/runtime/composer/linkbuffer/r$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final j:I = 0x8


# instance fields
.field private b:I

.field private final c:Landroidx/compose/runtime/composer/linkbuffer/t;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Z

.field private e:Z

.field private f:Landroidx/compose/runtime/composer/linkbuffer/w;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:I

.field private h:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/r$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/composer/linkbuffer/r;->i:Landroidx/compose/runtime/composer/linkbuffer/r$a;

    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .prologue
    .line 1
    const/16 v5, 0xf

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Landroidx/compose/runtime/composer/linkbuffer/r;-><init>(ILandroidx/compose/runtime/composer/linkbuffer/t;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(ILandroidx/compose/runtime/composer/linkbuffer/t;ZZ)V
    .locals 0
    .param p2    # Landroidx/compose/runtime/composer/linkbuffer/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/runtime/u7;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 4
    iput-object p2, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 5
    iput-boolean p3, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->d:Z

    .line 6
    iput-boolean p4, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->e:Z

    return-void
.end method

.method public synthetic constructor <init>(ILandroidx/compose/runtime/composer/linkbuffer/t;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    .prologue
    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    const/4 p1, -0x1

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    .line 7
    new-instance p2, Landroidx/compose/runtime/composer/linkbuffer/t;

    invoke-direct {p2}, Landroidx/compose/runtime/composer/linkbuffer/t;-><init>()V

    :cond_1
    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_2

    move p3, v0

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    move p4, v0

    .line 8
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/runtime/composer/linkbuffer/r;-><init>(ILandroidx/compose/runtime/composer/linkbuffer/t;ZZ)V

    return-void
.end method

.method public static final X(Landroidx/compose/runtime/composer/linkbuffer/r;)[I
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final Y(Landroidx/compose/runtime/composer/linkbuffer/r;)[Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/t;->r()[Ljava/lang/Object;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final Z0(Ljava/lang/StringBuilder;Landroidx/compose/runtime/composer/linkbuffer/r;ZILjava/lang/String;)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    iget-object v0, p1, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 6
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "Group("

    .line 12
    const-string v2, ") key: "

    .line 14
    invoke-static {v1, p3, v2}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    move-result-object v1

    .line 18
    aget v2, v0, p3

    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    iget-object v1, p1, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 32
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/t;->r()[Ljava/lang/Object;

    .line 35
    move-result-object v1

    .line 36
    add-int/lit8 v2, p3, 0x5

    .line 38
    aget v2, v0, v2

    .line 40
    add-int/lit8 v3, p3, 0x4

    .line 42
    aget v0, v0, v3

    .line 44
    const v3, 0x7fffff

    .line 47
    and-int/2addr v3, v0

    .line 48
    if-lez v3, :cond_0

    .line 50
    const-string v4, " Nodes: "

    .line 52
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    :cond_0
    const/high16 v3, -0x4000000

    .line 60
    and-int/2addr v3, v0

    .line 61
    if-eqz v3, :cond_6

    .line 63
    const-string v3, " Marks: "

    .line 65
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    const/high16 v3, 0x10000000

    .line 70
    and-int v4, v0, v3

    .line 72
    if-ne v4, v3, :cond_1

    .line 74
    const/16 v3, 0x43

    .line 76
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 79
    :cond_1
    const/high16 v3, 0x20000000

    .line 81
    and-int v4, v0, v3

    .line 83
    if-ne v4, v3, :cond_2

    .line 85
    const/16 v3, 0x63

    .line 87
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 90
    :cond_2
    const/high16 v3, 0x40000000    # 2.0f

    .line 92
    and-int v4, v0, v3

    .line 94
    if-ne v4, v3, :cond_3

    .line 96
    const/16 v3, 0x53

    .line 98
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 101
    :cond_3
    const/high16 v3, -0x80000000

    .line 103
    and-int v4, v0, v3

    .line 105
    if-ne v4, v3, :cond_4

    .line 107
    const/16 v3, 0x73

    .line 109
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 112
    :cond_4
    const/high16 v3, 0x4000000

    .line 114
    and-int v4, v0, v3

    .line 116
    if-ne v4, v3, :cond_5

    .line 118
    const/16 v3, 0x52

    .line 120
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 123
    :cond_5
    const/high16 v3, 0x8000000

    .line 125
    and-int v4, v0, v3

    .line 127
    if-ne v4, v3, :cond_6

    .line 129
    const/16 v3, 0x72

    .line 131
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 134
    :cond_6
    const/16 v3, 0xa

    .line 136
    if-eqz p2, :cond_e

    .line 138
    shr-int/lit8 v4, v2, 0x4

    .line 140
    const/4 v5, -0x1

    .line 141
    if-eq v2, v5, :cond_e

    .line 143
    iget-object v6, p1, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 145
    if-ne v2, v5, :cond_7

    .line 147
    const/4 v2, 0x0

    .line 148
    goto :goto_0

    .line 149
    :cond_7
    const/16 v5, 0xf

    .line 151
    and-int/2addr v2, v5

    .line 152
    add-int/lit8 v2, v2, 0x1

    .line 154
    if-le v2, v5, :cond_8

    .line 156
    invoke-static {v6}, Landroidx/compose/runtime/composer/linkbuffer/t;->a(Landroidx/compose/runtime/composer/linkbuffer/t;)Landroidx/collection/x1;

    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {v2, v4}, Landroidx/collection/h0;->n(I)I

    .line 163
    move-result v2

    .line 164
    :cond_8
    :goto_0
    add-int/2addr v2, v4

    .line 165
    const/high16 v5, 0x800000

    .line 167
    and-int v6, v0, v5

    .line 169
    if-ne v6, v5, :cond_9

    .line 171
    const-string v5, " Node: "

    .line 173
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    add-int/lit8 v5, v4, 0x1

    .line 178
    aget-object v4, v1, v4

    .line 180
    invoke-static {v4, v3}, Landroidx/compose/runtime/composer/linkbuffer/d0;->f(Ljava/lang/Object;I)Ljava/lang/String;

    .line 183
    move-result-object v4

    .line 184
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    move v4, v5

    .line 188
    :cond_9
    const/high16 v5, 0x1000000

    .line 190
    and-int v6, v0, v5

    .line 192
    if-ne v6, v5, :cond_a

    .line 194
    const-string v5, " Key: "

    .line 196
    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    add-int/lit8 v5, v4, 0x1

    .line 201
    aget-object v4, v1, v4

    .line 203
    invoke-static {v4, v3}, Landroidx/compose/runtime/composer/linkbuffer/d0;->f(Ljava/lang/Object;I)Ljava/lang/String;

    .line 206
    move-result-object v4

    .line 207
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    move v4, v5

    .line 211
    :cond_a
    const/high16 v5, 0x2000000

    .line 213
    and-int/2addr v0, v5

    .line 214
    if-ne v0, v5, :cond_b

    .line 216
    const-string v0, " Aux: "

    .line 218
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    add-int/lit8 v0, v4, 0x1

    .line 223
    aget-object v4, v1, v4

    .line 225
    invoke-static {v4, v3}, Landroidx/compose/runtime/composer/linkbuffer/d0;->f(Ljava/lang/Object;I)Ljava/lang/String;

    .line 228
    move-result-object v4

    .line 229
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 232
    move v4, v0

    .line 233
    :cond_b
    if-ge v4, v2, :cond_e

    .line 235
    new-instance v0, Ljava/lang/StringBuilder;

    .line 237
    const-string v5, " ("

    .line 239
    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 242
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 245
    const/16 v5, 0x2d

    .line 247
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 250
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 253
    const-string v5, ")["

    .line 255
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 261
    move-result-object v0

    .line 262
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    :goto_1
    if-ge v4, v2, :cond_d

    .line 267
    add-int/lit8 v0, v4, 0x1

    .line 269
    aget-object v4, v1, v4

    .line 271
    invoke-static {v4, v3}, Landroidx/compose/runtime/composer/linkbuffer/d0;->f(Ljava/lang/Object;I)Ljava/lang/String;

    .line 274
    move-result-object v4

    .line 275
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    if-ge v0, v2, :cond_c

    .line 280
    const-string v4, ", "

    .line 282
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    :cond_c
    move v4, v0

    .line 286
    goto :goto_1

    .line 287
    :cond_d
    const-string v0, "]"

    .line 289
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    :cond_e
    const/16 v0, 0x3a

    .line 294
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 297
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 300
    new-instance v0, Ljava/lang/StringBuilder;

    .line 302
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 305
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    const-string p4, "  "

    .line 310
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 313
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 316
    move-result-object p4

    .line 317
    iget-object v0, p1, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 319
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 322
    move-result-object v0

    .line 323
    add-int/lit8 p3, p3, 0x3

    .line 325
    aget p3, v0, p3

    .line 327
    :goto_2
    if-lez p3, :cond_f

    .line 329
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/runtime/composer/linkbuffer/r;->Z0(Ljava/lang/StringBuilder;Landroidx/compose/runtime/composer/linkbuffer/r;ZILjava/lang/String;)V

    .line 332
    add-int/lit8 p3, p3, 0x1

    .line 334
    aget p3, v0, p3

    .line 336
    goto :goto_2

    .line 337
    :cond_f
    return-void
.end method

.method public static e1(Landroidx/compose/runtime/composer/linkbuffer/r;IZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    iget-object p0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 8
    if-ltz p1, :cond_5

    .line 10
    new-instance p4, Landroidx/compose/runtime/a3;

    .line 12
    invoke-direct {p4}, Landroidx/compose/runtime/a3;-><init>()V

    .line 15
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 18
    move-result-object p0

    .line 19
    move p5, p1

    .line 20
    :goto_0
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 23
    move-result-object v0

    .line 24
    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    if-ne p5, p1, :cond_1

    .line 29
    if-eqz p2, :cond_2

    .line 31
    :cond_1
    add-int/lit8 v0, p5, 0x1

    .line 33
    aget v0, p0, v0

    .line 35
    if-ltz v0, :cond_2

    .line 37
    invoke-virtual {p4, v0}, Landroidx/compose/runtime/a3;->l(I)V

    .line 40
    :cond_2
    add-int/lit8 p5, p5, 0x3

    .line 42
    aget p5, p0, p5

    .line 44
    if-ltz p5, :cond_3

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    iget p5, p4, Landroidx/compose/runtime/a3;->b:I

    .line 49
    if-nez p5, :cond_4

    .line 51
    return-void

    .line 52
    :cond_4
    invoke-virtual {p4}, Landroidx/compose/runtime/a3;->j()I

    .line 55
    move-result p5

    .line 56
    goto :goto_0

    .line 57
    :cond_5
    return-void
.end method

.method private static final j1(Landroidx/collection/b2;[ILandroidx/compose/runtime/composer/linkbuffer/r;[Ljava/lang/Object;II)I
    .locals 15

    .prologue
    .line 1
    move-object/from16 v2, p2

    .line 3
    move/from16 v4, p5

    .line 5
    const/4 v0, -0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    if-ne v4, v0, :cond_0

    .line 9
    return v1

    .line 10
    :cond_0
    invoke-virtual {p0, v4}, Landroidx/collection/s0;->d(I)Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_9

    .line 16
    invoke-virtual {p0, v4}, Landroidx/collection/b2;->G(I)Z

    .line 19
    rem-int/lit8 v0, v4, 0x6

    .line 21
    if-nez v0, :cond_8

    .line 23
    add-int/lit8 v0, v4, 0x2

    .line 25
    aget v0, p1, v0

    .line 27
    move/from16 v3, p4

    .line 29
    if-ne v0, v3, :cond_7

    .line 31
    add-int/lit8 v0, v4, 0x5

    .line 33
    aget v0, p1, v0

    .line 35
    move-object/from16 v3, p3

    .line 37
    invoke-static {v2, v3, v4, v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->k1(Landroidx/compose/runtime/composer/linkbuffer/r;[Ljava/lang/Object;II)V

    .line 40
    add-int/lit8 v6, v4, 0x4

    .line 42
    aget v0, p1, v6

    .line 44
    const/high16 v5, -0x58000000

    .line 46
    and-int v7, v0, v5

    .line 48
    iget-object v0, v2, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 50
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 53
    move-result-object v8

    .line 54
    add-int/lit8 v0, v4, 0x3

    .line 56
    aget v0, v8, v0

    .line 58
    move v5, v0

    .line 59
    move v9, v1

    .line 60
    move v10, v9

    .line 61
    :goto_0
    const/16 v11, 0x20

    .line 63
    const-string v12, "toString(...)"

    .line 65
    const/16 v13, 0x10

    .line 67
    if-lez v5, :cond_3

    .line 69
    move-object v0, p0

    .line 70
    move-object/from16 v1, p1

    .line 72
    invoke-static/range {v0 .. v5}, Landroidx/compose/runtime/composer/linkbuffer/r;->j1(Landroidx/collection/b2;[ILandroidx/compose/runtime/composer/linkbuffer/r;[Ljava/lang/Object;II)I

    .line 75
    move-result v14

    .line 76
    add-int/2addr v9, v14

    .line 77
    add-int/lit8 v0, v5, 0x4

    .line 79
    aget v0, p1, v0

    .line 81
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/f;->h(I)I

    .line 84
    move-result v0

    .line 85
    or-int/2addr v10, v0

    .line 86
    if-eqz v0, :cond_2

    .line 88
    and-int v1, v7, v0

    .line 90
    if-eqz v1, :cond_1

    .line 92
    goto :goto_1

    .line 93
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 95
    const-string v1, "Group "

    .line 97
    const-string v2, " contains a flag that the parent, "

    .line 99
    const-string v3, ", is not recorded as having, "

    .line 101
    invoke-static {v1, v5, v2, v4, v3}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    move-result-object v1

    .line 105
    invoke-static {v13}, Lkotlin/text/CharsKt;->a(I)I

    .line 108
    invoke-static {v0, v13}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 111
    move-result-object v2

    .line 112
    invoke-static {v2, v12}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 121
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/d0;->d(I)Ljava/lang/String;

    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 135
    move-result-object v0

    .line 136
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 139
    throw p0

    .line 140
    :cond_2
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 142
    aget v5, v8, v5

    .line 144
    move-object/from16 v2, p2

    .line 146
    move-object/from16 v3, p3

    .line 148
    goto :goto_0

    .line 149
    :cond_3
    aget p0, p1, v6

    .line 151
    const v0, 0x7fffff

    .line 154
    and-int v1, p0, v0

    .line 156
    const-string v2, ", expected "

    .line 158
    if-ne v1, v9, :cond_6

    .line 160
    if-ne v7, v10, :cond_5

    .line 162
    const/high16 v1, 0x800000

    .line 164
    and-int v2, p0, v1

    .line 166
    if-ne v2, v1, :cond_4

    .line 168
    const/4 p0, 0x1

    .line 169
    return p0

    .line 170
    :cond_4
    and-int/2addr p0, v0

    .line 171
    return p0

    .line 172
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 174
    new-instance v0, Ljava/lang/StringBuilder;

    .line 176
    const-string v1, "Unexpected has mark flags for group "

    .line 178
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 181
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 184
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    invoke-static {v13}, Lkotlin/text/CharsKt;->a(I)I

    .line 190
    invoke-static {v10, v13}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 193
    move-result-object v1

    .line 194
    invoke-static {v1, v12}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 197
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 203
    invoke-static {v10}, Landroidx/compose/runtime/composer/linkbuffer/d0;->d(I)Ljava/lang/String;

    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    const-string v1, ", received "

    .line 212
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    invoke-static {v13}, Lkotlin/text/CharsKt;->a(I)I

    .line 218
    invoke-static {v7, v13}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 221
    move-result-object v1

    .line 222
    invoke-static {v1, v12}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 225
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 231
    invoke-static {v7}, Landroidx/compose/runtime/composer/linkbuffer/d0;->d(I)Ljava/lang/String;

    .line 234
    move-result-object v1

    .line 235
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 241
    move-result-object v0

    .line 242
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 245
    move-result-object v0

    .line 246
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 249
    throw p0

    .line 250
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 252
    const-string v0, "Unexpected node count for group "

    .line 254
    const-string v3, ", received: "

    .line 256
    invoke-static {v0, v4, v2, v9, v3}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    move-result-object v0

    .line 260
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 263
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 266
    move-result-object v0

    .line 267
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 270
    move-result-object v0

    .line 271
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 274
    throw p0

    .line 275
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 277
    new-instance v0, Ljava/lang/StringBuilder;

    .line 279
    const-string v1, "Invalid parent link in group "

    .line 281
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 284
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 287
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    move-result-object v0

    .line 291
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 294
    move-result-object v0

    .line 295
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 298
    throw p0

    .line 299
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 301
    new-instance v0, Ljava/lang/StringBuilder;

    .line 303
    const-string v1, "Invalid group address: "

    .line 305
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 308
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 311
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 314
    move-result-object v0

    .line 315
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 318
    move-result-object v0

    .line 319
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 322
    throw p0

    .line 323
    :cond_9
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 325
    new-instance v0, Ljava/lang/StringBuilder;

    .line 327
    const-string v1, "Circular group encountered at "

    .line 329
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 332
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 335
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 338
    move-result-object v0

    .line 339
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 342
    move-result-object v0

    .line 343
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 346
    throw p0
.end method

.method private static final k1(Landroidx/compose/runtime/composer/linkbuffer/r;[Ljava/lang/Object;II)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-ne p3, v0, :cond_0

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    iget-object p0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 7
    and-int/lit8 v0, p3, 0xf

    .line 9
    add-int/lit8 v0, v0, 0x1

    .line 11
    shr-int/lit8 p3, p3, 0x4

    .line 13
    const/16 v1, 0xf

    .line 15
    if-le v0, v1, :cond_1

    .line 17
    invoke-static {p0}, Landroidx/compose/runtime/composer/linkbuffer/t;->a(Landroidx/compose/runtime/composer/linkbuffer/t;)Landroidx/collection/x1;

    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p0, p3}, Landroidx/collection/h0;->n(I)I

    .line 24
    :cond_1
    if-ltz p3, :cond_2

    .line 26
    array-length p0, p1

    .line 27
    if-ge p3, p0, :cond_2

    .line 29
    :goto_0
    return-void

    .line 30
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 32
    new-instance p1, Ljava/lang/StringBuilder;

    .line 34
    const-string v0, "Slot index for group "

    .line 36
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 42
    const-string p2, " out of bounds: "

    .line 44
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 50
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 57
    move-result-object p1

    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    throw p0
.end method

.method private final m0(I)Landroidx/compose/runtime/m6;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    move v1, p1

    .line 8
    :goto_0
    const/4 v2, 0x1

    .line 9
    if-lez v1, :cond_2

    .line 11
    invoke-virtual {p0, v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->u0(I)Landroidx/compose/runtime/m6;

    .line 14
    move-result-object v3

    .line 15
    if-eqz v3, :cond_1

    .line 17
    invoke-virtual {v3}, Landroidx/compose/runtime/m6;->x()Z

    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_0

    .line 23
    if-eq v1, p1, :cond_0

    .line 25
    return-object v3

    .line 26
    :cond_0
    invoke-virtual {v3, v2}, Landroidx/compose/runtime/m6;->L(Z)V

    .line 29
    :cond_1
    add-int/lit8 v1, v1, 0x2

    .line 31
    aget v1, v0, v1

    .line 33
    goto :goto_0

    .line 34
    :cond_2
    if-eqz v1, :cond_3

    .line 36
    goto :goto_1

    .line 37
    :cond_3
    const/4 v2, 0x0

    .line 38
    :goto_1
    if-nez v2, :cond_4

    .line 40
    const-string v0, "Traversing parent of group not in the slot table: "

    .line 42
    invoke-static {v0, p1}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 45
    :cond_4
    const/4 p1, 0x0

    .line 46
    return-object p1
.end method

.method private final r0()[I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final y0()[Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->r()[Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public final A0(I)Ljava/lang/Object;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 v1, p1, 0x4

    .line 9
    aget v0, v0, v1

    .line 11
    const/high16 v1, 0x2000000

    .line 13
    and-int v2, v0, v1

    .line 15
    if-ne v2, v1, :cond_0

    .line 17
    const/high16 v1, 0x1800000

    .line 19
    and-int/2addr v0, v1

    .line 20
    invoke-static {v0}, Ljava/lang/Integer;->bitCount(I)I

    .line 23
    move-result v0

    .line 24
    invoke-virtual {p0, p1, v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->G0(II)Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method

.method public B()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 8
    invoke-virtual {v2, v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->l(I)V

    .line 11
    iput v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 13
    :cond_0
    return-void
.end method

.method public final B0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 p1, p1, 0x4

    .line 9
    aget p1, v0, p1

    .line 11
    return p1
.end method

.method public final C0(I)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 p1, p1, 0x4

    .line 9
    aget p1, v0, p1

    .line 11
    const/high16 v0, 0x2000000

    .line 13
    and-int/2addr p1, v0

    .line 14
    if-ne p1, v0, :cond_0

    .line 16
    const/4 p1, 0x1

    .line 17
    return p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1
.end method

.method public final D0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    aget p1, v0, p1

    .line 9
    return p1
.end method

.method public E(Le0/e;Landroidx/compose/runtime/u4;)V
    .locals 0
    .param p1    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/u4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r;->P0()Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 4
    move-result-object p2

    .line 5
    :try_start_0
    invoke-static {p2, p1}, Landroidx/compose/runtime/composer/linkbuffer/d0;->q(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-virtual {p2}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    invoke-virtual {p2}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 18
    throw p1
.end method

.method public final E0(I)Ljava/lang/Object;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 v1, p1, 0x4

    .line 9
    aget v0, v0, v1

    .line 11
    const/high16 v1, 0x800000

    .line 13
    and-int/2addr v0, v1

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p0, p1, v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->G0(II)Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    return-object p1

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return-object p1
.end method

.method public F(Landroidx/compose/runtime/h;Landroidx/collection/z2;)Landroidx/collection/h3;
    .locals 7
    .param p1    # Landroidx/compose/runtime/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/collection/z2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/h<",
            "*>;",
            "Landroidx/collection/z2<",
            "Landroidx/compose/runtime/v4;",
            ">;)",
            "Landroidx/collection/h3<",
            "Landroidx/compose/runtime/v4;",
            "Landroidx/compose/runtime/u4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/collection/i3;->u()Landroidx/collection/r2;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r;->P0()Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 8
    move-result-object v1

    .line 9
    :try_start_0
    iget-object v2, p2, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 11
    iget p2, p2, Landroidx/collection/z2;->b:I

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    if-ge v3, p2, :cond_1

    .line 16
    aget-object v4, v2, v3

    .line 18
    check-cast v4, Landroidx/compose/runtime/v4;

    .line 20
    invoke-virtual {v4}, Landroidx/compose/runtime/v4;->a()Landroidx/compose/runtime/g;

    .line 23
    move-result-object v5

    .line 24
    invoke-static {v5}, Landroidx/compose/runtime/composer/linkbuffer/l;->c(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 27
    move-result-object v5

    .line 28
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/w;->s()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 31
    move-result-object v6

    .line 32
    invoke-virtual {v6, v5}, Landroidx/compose/runtime/composer/linkbuffer/r;->i0(Landroidx/compose/runtime/composer/linkbuffer/k;)Z

    .line 35
    move-result v6

    .line 36
    if-eqz v6, :cond_0

    .line 38
    invoke-virtual {v1, v5}, Landroidx/compose/runtime/composer/linkbuffer/w;->U(Landroidx/compose/runtime/composer/linkbuffer/k;)V

    .line 41
    invoke-virtual {v4}, Landroidx/compose/runtime/v4;->b()Landroidx/compose/runtime/j1;

    .line 44
    move-result-object v5

    .line 45
    invoke-static {v5, v4, v1, p1}, Landroidx/compose/runtime/composer/linkbuffer/d0;->c(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/composer/linkbuffer/w;Landroidx/compose/runtime/h;)Landroidx/compose/runtime/u4;

    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v0, v4, v5}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    goto :goto_1

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_2

    .line 55
    :cond_0
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 63
    return-object v0

    .line 64
    :goto_2
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 67
    throw p1
.end method

.method public final F0(I)Ljava/lang/Object;
    .locals 3
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 v1, p1, 0x4

    .line 9
    aget v0, v0, v1

    .line 11
    const/high16 v1, 0x1000000

    .line 13
    and-int v2, v0, v1

    .line 15
    if-ne v2, v1, :cond_0

    .line 17
    const/high16 v1, 0x800000

    .line 19
    and-int/2addr v0, v1

    .line 20
    invoke-static {v0}, Ljava/lang/Integer;->bitCount(I)I

    .line 23
    move-result v0

    .line 24
    invoke-virtual {p0, p1, v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->G0(II)Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    return-object p1

    .line 29
    :cond_0
    const/4 p1, 0x0

    .line 30
    return-object p1
.end method

.method public G()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/r$d;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/runtime/composer/linkbuffer/r$d;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;)V

    .line 6
    return-object v0
.end method

.method public final G0(II)Ljava/lang/Object;
    .locals 4
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 p1, p1, 0x5

    .line 9
    aget v0, v0, p1

    .line 11
    const/4 v1, -0x1

    .line 12
    const/4 v2, 0x0

    .line 13
    if-ne v0, v1, :cond_0

    .line 15
    return-object v2

    .line 16
    :cond_0
    if-gez p2, :cond_1

    .line 18
    return-object v2

    .line 19
    :cond_1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 21
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 24
    move-result-object v0

    .line 25
    aget p1, v0, p1

    .line 27
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 29
    and-int/lit8 v1, p1, 0xf

    .line 31
    add-int/lit8 v1, v1, 0x1

    .line 33
    shr-int/lit8 p1, p1, 0x4

    .line 35
    const/16 v3, 0xf

    .line 37
    if-le v1, v3, :cond_2

    .line 39
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->a(Landroidx/compose/runtime/composer/linkbuffer/t;)Landroidx/collection/x1;

    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0, p1}, Landroidx/collection/h0;->n(I)I

    .line 46
    move-result v1

    .line 47
    :cond_2
    if-lt p2, v1, :cond_3

    .line 49
    return-object v2

    .line 50
    :cond_3
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 52
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->r()[Ljava/lang/Object;

    .line 55
    move-result-object v0

    .line 56
    add-int/2addr p1, p2

    .line 57
    aget-object p1, v0, p1

    .line 59
    return-object p1
.end method

.method public I(ILandroidx/compose/runtime/g;)Z
    .locals 1
    .param p2    # Landroidx/compose/runtime/g;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p2}, Landroidx/compose/runtime/composer/linkbuffer/l;->c(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 4
    move-result-object p2

    .line 5
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 7
    invoke-virtual {v0, p2}, Landroidx/compose/runtime/composer/linkbuffer/t;->y(Landroidx/compose/runtime/composer/linkbuffer/k;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p2}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 16
    move-result p2

    .line 17
    invoke-virtual {p0, p2, p1}, Landroidx/compose/runtime/composer/linkbuffer/r;->M0(II)Z

    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_0

    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_0
    const/4 p1, 0x0

    .line 26
    return p1
.end method

.method public final I0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 p1, p1, 0x5

    .line 9
    aget p1, v0, p1

    .line 11
    return p1
.end method

.method public J(Landroidx/compose/runtime/g;Landroidx/compose/runtime/g;)Z
    .locals 0
    .param p1    # Landroidx/compose/runtime/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/g;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/runtime/composer/linkbuffer/l;->c(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 4
    move-result-object p1

    .line 5
    invoke-static {p2}, Landroidx/compose/runtime/composer/linkbuffer/l;->c(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/r;->L0(Landroidx/compose/runtime/composer/linkbuffer/k;Landroidx/compose/runtime/composer/linkbuffer/k;)Z

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final J0(I)Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/t;->r()[Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 15
    if-ltz p1, :cond_4

    .line 17
    new-instance v3, Landroidx/compose/runtime/a3;

    .line 19
    invoke-direct {v3}, Landroidx/compose/runtime/a3;-><init>()V

    .line 22
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 25
    move-result-object v2

    .line 26
    move v4, p1

    .line 27
    :goto_0
    add-int/lit8 v5, v4, 0x5

    .line 29
    aget v5, v0, v5

    .line 31
    invoke-static {v1, v5}, Landroidx/compose/runtime/composer/linkbuffer/d0;->e([Ljava/lang/Object;I)Landroidx/compose/runtime/m6;

    .line 34
    move-result-object v5

    .line 35
    if-eqz v5, :cond_0

    .line 37
    const/4 p1, 0x1

    .line 38
    return p1

    .line 39
    :cond_0
    if-eq v4, p1, :cond_1

    .line 41
    add-int/lit8 v5, v4, 0x1

    .line 43
    aget v5, v2, v5

    .line 45
    if-ltz v5, :cond_1

    .line 47
    invoke-virtual {v3, v5}, Landroidx/compose/runtime/a3;->l(I)V

    .line 50
    :cond_1
    add-int/lit8 v4, v4, 0x3

    .line 52
    aget v4, v2, v4

    .line 54
    if-ltz v4, :cond_2

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    iget v4, v3, Landroidx/compose/runtime/a3;->b:I

    .line 59
    if-nez v4, :cond_3

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    invoke-virtual {v3}, Landroidx/compose/runtime/a3;->j()I

    .line 65
    move-result v4

    .line 66
    goto :goto_0

    .line 67
    :cond_4
    :goto_1
    const/4 p1, 0x0

    .line 68
    return p1
.end method

.method public final L0(Landroidx/compose/runtime/composer/linkbuffer/k;Landroidx/compose/runtime/composer/linkbuffer/k;)Z
    .locals 4
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/linkbuffer/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/k;->a()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {p2}, Landroidx/compose/runtime/composer/linkbuffer/k;->a()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 15
    return v1

    .line 16
    :cond_1
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    move-result v0

    .line 20
    const/4 v2, 0x1

    .line 21
    if-eqz v0, :cond_2

    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 26
    invoke-virtual {v0, p2}, Landroidx/compose/runtime/composer/linkbuffer/t;->y(Landroidx/compose/runtime/composer/linkbuffer/k;)Z

    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_3

    .line 32
    return v1

    .line 33
    :cond_3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/t;->y(Landroidx/compose/runtime/composer/linkbuffer/k;)Z

    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_4

    .line 39
    return v1

    .line 40
    :cond_4
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 43
    move-result p1

    .line 44
    invoke-virtual {p2}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 47
    move-result p2

    .line 48
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/t;->g(I)Z

    .line 51
    move-result v3

    .line 52
    if-nez v3, :cond_5

    .line 54
    return v1

    .line 55
    :cond_5
    invoke-virtual {v0, p2}, Landroidx/compose/runtime/composer/linkbuffer/t;->g(I)Z

    .line 58
    move-result v3

    .line 59
    if-nez v3, :cond_6

    .line 61
    return v1

    .line 62
    :cond_6
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 65
    move-result-object v0

    .line 66
    add-int/lit8 v3, p2, 0x2

    .line 68
    aget v3, v0, v3

    .line 70
    :goto_0
    if-lez v3, :cond_9

    .line 72
    if-ne v3, p1, :cond_7

    .line 74
    return v2

    .line 75
    :cond_7
    if-gtz p1, :cond_8

    .line 77
    return v1

    .line 78
    :cond_8
    add-int/lit8 v3, v3, 0x2

    .line 80
    aget v3, v0, v3

    .line 82
    goto :goto_0

    .line 83
    :cond_9
    if-eqz v3, :cond_a

    .line 85
    goto :goto_1

    .line 86
    :cond_a
    move v2, v1

    .line 87
    :goto_1
    if-nez v2, :cond_b

    .line 89
    const-string p1, "Traversing parent of group not in the slot table: "

    .line 91
    invoke-static {p1, p2}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 94
    :cond_b
    return v1
.end method

.method public M()V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r;->s0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "Cannot read while an editor is pending"

    .line 9
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 14
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 16
    if-ltz v1, :cond_8

    .line 18
    new-instance v2, Landroidx/compose/runtime/a3;

    .line 20
    invoke-direct {v2}, Landroidx/compose/runtime/a3;-><init>()V

    .line 23
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 26
    move-result-object v0

    .line 27
    :goto_0
    iget-object v3, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 29
    invoke-virtual {v3}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 32
    move-result-object v3

    .line 33
    add-int/lit8 v4, v1, 0x5

    .line 35
    aget v3, v3, v4

    .line 37
    const/4 v4, -0x1

    .line 38
    if-eq v3, v4, :cond_4

    .line 40
    iget-object v4, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 42
    and-int/lit8 v5, v3, 0xf

    .line 44
    add-int/lit8 v5, v5, 0x1

    .line 46
    shr-int/lit8 v3, v3, 0x4

    .line 48
    const/16 v6, 0xf

    .line 50
    if-le v5, v6, :cond_1

    .line 52
    invoke-static {v4}, Landroidx/compose/runtime/composer/linkbuffer/t;->a(Landroidx/compose/runtime/composer/linkbuffer/t;)Landroidx/collection/x1;

    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v4, v3}, Landroidx/collection/h0;->n(I)I

    .line 59
    move-result v5

    .line 60
    :cond_1
    const/4 v4, 0x0

    .line 61
    :goto_1
    if-ge v4, v5, :cond_4

    .line 63
    iget-object v6, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 65
    invoke-virtual {v6}, Landroidx/compose/runtime/composer/linkbuffer/t;->r()[Ljava/lang/Object;

    .line 68
    move-result-object v6

    .line 69
    add-int v7, v3, v4

    .line 71
    aget-object v6, v6, v7

    .line 73
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 75
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 78
    move-result-object v7

    .line 79
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    move-result v7

    .line 83
    if-nez v7, :cond_4

    .line 85
    instance-of v7, v6, Landroidx/compose/runtime/k6;

    .line 87
    if-eqz v7, :cond_2

    .line 89
    check-cast v6, Landroidx/compose/runtime/k6;

    .line 91
    goto :goto_2

    .line 92
    :cond_2
    const/4 v6, 0x0

    .line 93
    :goto_2
    if-eqz v6, :cond_3

    .line 95
    invoke-interface {v6}, Landroidx/compose/runtime/k6;->invalidate()V

    .line 98
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 100
    goto :goto_1

    .line 101
    :cond_4
    add-int/lit8 v3, v1, 0x1

    .line 103
    aget v3, v0, v3

    .line 105
    if-ltz v3, :cond_5

    .line 107
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/a3;->l(I)V

    .line 110
    :cond_5
    add-int/lit8 v1, v1, 0x3

    .line 112
    aget v1, v0, v1

    .line 114
    if-ltz v1, :cond_6

    .line 116
    goto :goto_0

    .line 117
    :cond_6
    iget v1, v2, Landroidx/compose/runtime/a3;->b:I

    .line 119
    if-nez v1, :cond_7

    .line 121
    return-void

    .line 122
    :cond_7
    invoke-virtual {v2}, Landroidx/compose/runtime/a3;->j()I

    .line 125
    move-result v1

    .line 126
    goto :goto_0

    .line 127
    :cond_8
    return-void
.end method

.method public final M0(II)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    move v1, p1

    .line 8
    :goto_0
    const/4 v2, 0x1

    .line 9
    if-lez v1, :cond_1

    .line 11
    if-ne v1, p2, :cond_0

    .line 13
    return v2

    .line 14
    :cond_0
    add-int/lit8 v1, v1, 0x2

    .line 16
    aget v1, v0, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p2, 0x0

    .line 20
    if-eqz v1, :cond_2

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    move v2, p2

    .line 24
    :goto_1
    if-nez v2, :cond_3

    .line 26
    const-string v0, "Traversing parent of group not in the slot table: "

    .line 28
    invoke-static {v0, p1}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 31
    :cond_3
    return p2
.end method

.method public final N0()Landroidx/compose/runtime/composer/linkbuffer/r;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 3
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 5
    iget-boolean v3, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->d:Z

    .line 7
    iget-boolean v4, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->e:Z

    .line 9
    const/4 v5, 0x1

    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct/range {v0 .. v6}, Landroidx/compose/runtime/composer/linkbuffer/r;-><init>(ILandroidx/compose/runtime/composer/linkbuffer/t;ZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    return-object v0
.end method

.method public O(I)Ljava/util/List;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/m6;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v0, p1

    .line 5
    new-instance v2, Landroidx/collection/b2;

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    invoke-direct {v2, v3, v4, v5}, Landroidx/collection/b2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 13
    new-instance v6, Ljava/util/ArrayList;

    .line 15
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 18
    new-instance v7, Landroidx/collection/b2;

    .line 20
    invoke-direct {v7, v3, v4, v5}, Landroidx/collection/b2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 23
    invoke-virtual {v7, v0}, Landroidx/collection/b2;->G(I)Z

    .line 26
    const/4 v8, -0x3

    .line 27
    invoke-virtual {v7, v8}, Landroidx/collection/b2;->G(I)Z

    .line 30
    iget-object v9, v1, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 32
    invoke-virtual {v9}, Landroidx/compose/runtime/composer/linkbuffer/t;->o()Landroidx/collection/a2;

    .line 35
    move-result-object v9

    .line 36
    if-eqz v9, :cond_0

    .line 38
    invoke-virtual {v9, v0}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroidx/collection/b2;

    .line 44
    if-eqz v0, :cond_0

    .line 46
    invoke-virtual {v7, v0}, Landroidx/collection/b2;->H(Landroidx/collection/s0;)Z

    .line 49
    :cond_0
    iget v0, v1, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 51
    iget-object v9, v1, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 53
    if-ltz v0, :cond_9

    .line 55
    new-instance v10, Landroidx/compose/runtime/a3;

    .line 57
    invoke-direct {v10}, Landroidx/compose/runtime/a3;-><init>()V

    .line 60
    invoke-virtual {v9}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 63
    move-result-object v9

    .line 64
    move v11, v0

    .line 65
    :goto_0
    iget-object v12, v1, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 67
    invoke-virtual {v12}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 70
    move-result-object v12

    .line 71
    aget v12, v12, v11

    .line 73
    invoke-virtual {v7, v12}, Landroidx/collection/s0;->d(I)Z

    .line 76
    move-result v13

    .line 77
    if-eqz v13, :cond_5

    .line 79
    if-eq v12, v8, :cond_1

    .line 81
    invoke-virtual {v2, v11}, Landroidx/collection/b2;->U(I)V

    .line 84
    :cond_1
    if-eqz v4, :cond_5

    .line 86
    invoke-direct {v1, v11}, Landroidx/compose/runtime/composer/linkbuffer/r;->m0(I)Landroidx/compose/runtime/m6;

    .line 89
    move-result-object v12

    .line 90
    if-eqz v12, :cond_4

    .line 92
    invoke-interface {v6, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 95
    invoke-virtual {v12}, Landroidx/compose/runtime/m6;->i()Landroidx/compose/runtime/g;

    .line 98
    move-result-object v12

    .line 99
    if-eqz v12, :cond_2

    .line 101
    invoke-static {v12}, Landroidx/compose/runtime/composer/linkbuffer/l;->c(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 104
    move-result-object v12

    .line 105
    invoke-virtual {v12}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 108
    move-result v12

    .line 109
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    move-result-object v12

    .line 113
    goto :goto_1

    .line 114
    :cond_2
    move-object v12, v5

    .line 115
    :goto_1
    if-nez v12, :cond_3

    .line 117
    goto :goto_2

    .line 118
    :cond_3
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 121
    move-result v12

    .line 122
    if-ne v12, v11, :cond_5

    .line 124
    iget-object v12, v1, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 126
    invoke-virtual {v12}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 129
    move-result-object v12

    .line 130
    add-int/lit8 v13, v11, 0x2

    .line 132
    aget v12, v12, v13

    .line 134
    invoke-direct {v1, v12}, Landroidx/compose/runtime/composer/linkbuffer/r;->m0(I)Landroidx/compose/runtime/m6;

    .line 137
    move-result-object v12

    .line 138
    if-eqz v12, :cond_5

    .line 140
    invoke-interface {v6, v12}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 143
    goto :goto_2

    .line 144
    :cond_4
    invoke-interface {v6}, Ljava/util/List;->clear()V

    .line 147
    move v4, v3

    .line 148
    :cond_5
    :goto_2
    if-eq v11, v0, :cond_6

    .line 150
    add-int/lit8 v12, v11, 0x1

    .line 152
    aget v12, v9, v12

    .line 154
    if-ltz v12, :cond_6

    .line 156
    invoke-virtual {v10, v12}, Landroidx/compose/runtime/a3;->l(I)V

    .line 159
    :cond_6
    add-int/lit8 v11, v11, 0x3

    .line 161
    aget v11, v9, v11

    .line 163
    if-ltz v11, :cond_7

    .line 165
    goto :goto_0

    .line 166
    :cond_7
    iget v11, v10, Landroidx/compose/runtime/a3;->b:I

    .line 168
    if-nez v11, :cond_8

    .line 170
    goto :goto_3

    .line 171
    :cond_8
    invoke-virtual {v10}, Landroidx/compose/runtime/a3;->j()I

    .line 174
    move-result v11

    .line 175
    goto :goto_0

    .line 176
    :cond_9
    :goto_3
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->P0()Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 179
    move-result-object v7

    .line 180
    :try_start_0
    iget-object v0, v2, Landroidx/collection/s0;->b:[I

    .line 182
    iget-object v2, v2, Landroidx/collection/s0;->a:[J

    .line 184
    array-length v9, v2

    .line 185
    add-int/lit8 v9, v9, -0x2

    .line 187
    if-ltz v9, :cond_d

    .line 189
    move v10, v3

    .line 190
    :goto_4
    aget-wide v11, v2, v10

    .line 192
    not-long v13, v11

    .line 193
    const/4 v15, 0x7

    .line 194
    shl-long/2addr v13, v15

    .line 195
    and-long/2addr v13, v11

    .line 196
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 201
    and-long/2addr v13, v15

    .line 202
    cmp-long v13, v13, v15

    .line 204
    if-eqz v13, :cond_c

    .line 206
    sub-int v13, v10, v9

    .line 208
    not-int v13, v13

    .line 209
    ushr-int/lit8 v13, v13, 0x1f

    .line 211
    const/16 v14, 0x8

    .line 213
    rsub-int/lit8 v13, v13, 0x8

    .line 215
    move v15, v3

    .line 216
    :goto_5
    if-ge v15, v13, :cond_b

    .line 218
    const-wide/16 v16, 0xff

    .line 220
    and-long v16, v11, v16

    .line 222
    const-wide/16 v18, 0x80

    .line 224
    cmp-long v16, v16, v18

    .line 226
    if-gez v16, :cond_a

    .line 228
    shl-int/lit8 v16, v10, 0x3

    .line 230
    add-int v16, v16, v15

    .line 232
    move-object/from16 v17, v5

    .line 234
    aget v5, v0, v16

    .line 236
    move/from16 p1, v14

    .line 238
    move/from16 v16, v15

    .line 240
    int-to-long v14, v3

    .line 241
    const/16 v18, 0x20

    .line 243
    shl-long v14, v14, v18

    .line 245
    invoke-static {v5}, Lkotlin/UInt;->h(I)I

    .line 248
    move/from16 v19, v4

    .line 250
    int-to-long v3, v5

    .line 251
    const-wide v20, 0xffffffffL

    .line 256
    and-long v3, v3, v20

    .line 258
    or-long/2addr v3, v14

    .line 259
    invoke-virtual {v7, v3, v4}, Landroidx/compose/runtime/composer/linkbuffer/w;->T(J)V

    .line 262
    invoke-virtual {v7, v8}, Landroidx/compose/runtime/composer/linkbuffer/w;->c(I)V

    .line 265
    goto :goto_6

    .line 266
    :catchall_0
    move-exception v0

    .line 267
    goto :goto_8

    .line 268
    :cond_a
    move/from16 v19, v4

    .line 270
    move-object/from16 v17, v5

    .line 272
    move/from16 p1, v14

    .line 274
    move/from16 v16, v15

    .line 276
    :goto_6
    shr-long v11, v11, p1

    .line 278
    add-int/lit8 v15, v16, 0x1

    .line 280
    move/from16 v14, p1

    .line 282
    move-object/from16 v5, v17

    .line 284
    move/from16 v4, v19

    .line 286
    const/4 v3, 0x0

    .line 287
    goto :goto_5

    .line 288
    :cond_b
    move/from16 v19, v4

    .line 290
    move-object/from16 v17, v5

    .line 292
    move v3, v14

    .line 293
    if-ne v13, v3, :cond_e

    .line 295
    goto :goto_7

    .line 296
    :cond_c
    move/from16 v19, v4

    .line 298
    move-object/from16 v17, v5

    .line 300
    :goto_7
    if-eq v10, v9, :cond_e

    .line 302
    add-int/lit8 v10, v10, 0x1

    .line 304
    move-object/from16 v5, v17

    .line 306
    move/from16 v4, v19

    .line 308
    const/4 v3, 0x0

    .line 309
    goto :goto_4

    .line 310
    :cond_d
    move/from16 v19, v4

    .line 312
    move-object/from16 v17, v5

    .line 314
    :cond_e
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 316
    invoke-virtual {v7}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 319
    if-eqz v19, :cond_f

    .line 321
    return-object v6

    .line 322
    :cond_f
    return-object v17

    .line 323
    :goto_8
    invoke-virtual {v7}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 326
    throw v0
.end method

.method public final O0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 p1, p1, 0x1

    .line 9
    aget p1, v0, p1

    .line 11
    return p1
.end method

.method public final P0()Landroidx/compose/runtime/composer/linkbuffer/w;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r;->s0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "Cannot start a writer when another writer is pending"

    .line 9
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 12
    :cond_0
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->g:I

    .line 14
    const/4 v1, 0x1

    .line 15
    if-gtz v0, :cond_1

    .line 17
    move v0, v1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    :goto_0
    if-nez v0, :cond_2

    .line 22
    const-string v0, "Cannot start a writer when a reader is pending"

    .line 24
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 27
    :cond_2
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->h:I

    .line 29
    add-int/2addr v0, v1

    .line 30
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->h:I

    .line 32
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 34
    invoke-direct {v0, p0}, Landroidx/compose/runtime/composer/linkbuffer/w;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;)V

    .line 37
    iput-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->f:Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 39
    return-object v0
.end method

.method public Q(Landroidx/compose/runtime/m6;)Z
    .locals 2
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/m6;->i()Landroidx/compose/runtime/g;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p1, :cond_0

    .line 8
    invoke-static {p1}, Landroidx/compose/runtime/composer/linkbuffer/l;->c(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 11
    move-result-object p1

    .line 12
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 14
    invoke-virtual {v1, p1}, Landroidx/compose/runtime/composer/linkbuffer/t;->y(Landroidx/compose/runtime/composer/linkbuffer/k;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 20
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 23
    move-result p1

    .line 24
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 26
    invoke-virtual {p0, p1, v1}, Landroidx/compose/runtime/composer/linkbuffer/r;->M0(II)Z

    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 32
    const/4 p1, 0x1

    .line 33
    return p1

    .line 34
    :cond_0
    return v0
.end method

.method public final Q0()Landroidx/compose/runtime/composer/linkbuffer/e0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r;->s0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "Cannot read while a writer is pending"

    .line 9
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 12
    :cond_0
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->g:I

    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 16
    iput v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->g:I

    .line 18
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 20
    invoke-direct {v0, p0}, Landroidx/compose/runtime/composer/linkbuffer/e0;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;)V

    .line 23
    return-object v0
.end method

.method public S()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroidx/compose/runtime/composer/linkbuffer/r;->Y0(Z)Ljava/lang/String;

    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public final S0(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/composer/linkbuffer/e0;",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r;->Q0()Landroidx/compose/runtime/composer/linkbuffer/e0;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->f()V

    .line 12
    return-object p1

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/e0;->f()V

    .line 17
    throw p1
.end method

.method public final T0()J
    .locals 7

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 3
    const/4 v1, -0x1

    .line 4
    int-to-long v1, v1

    .line 5
    const/16 v3, 0x20

    .line 7
    shl-long/2addr v1, v3

    .line 8
    invoke-static {v0}, Lkotlin/UInt;->h(I)I

    .line 11
    int-to-long v3, v0

    .line 12
    const-wide v5, 0xffffffffL

    .line 17
    and-long/2addr v3, v5

    .line 18
    or-long v0, v1, v3

    .line 20
    return-wide v0
.end method

.method public U()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->e0()V

    .line 6
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 11
    move-result-object v2

    .line 12
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 14
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->r()[Ljava/lang/Object;

    .line 17
    move-result-object v4

    .line 18
    invoke-static {}, Landroidx/collection/t0;->k()Landroidx/collection/b2;

    .line 21
    move-result-object v1

    .line 22
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 24
    iget-object v3, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 26
    invoke-virtual {v3}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 29
    move-result-object v7

    .line 30
    move v6, v0

    .line 31
    :goto_0
    if-ltz v6, :cond_0

    .line 33
    const/4 v5, -0x1

    .line 34
    move-object v3, p0

    .line 35
    invoke-static/range {v1 .. v6}, Landroidx/compose/runtime/composer/linkbuffer/r;->j1(Landroidx/collection/b2;[ILandroidx/compose/runtime/composer/linkbuffer/r;[Ljava/lang/Object;II)I

    .line 38
    add-int/lit8 v6, v6, 0x1

    .line 40
    aget v6, v7, v6

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    return-void
.end method

.method public final U0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->e:Z

    .line 3
    return-void
.end method

.method public final W0(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->d:Z

    .line 3
    return-void
.end method

.method public final X0(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 3
    return-void
.end method

.method public final Y0(Z)Ljava/lang/String;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "SlotTable(\n"

    .line 3
    invoke-static {v0}, Landroidx/compose/material3/ob;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 9
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 11
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 14
    move-result-object v2

    .line 15
    :goto_0
    if-ltz v1, :cond_0

    .line 17
    const-string v3, "  "

    .line 19
    invoke-static {v0, p0, p1, v1, v3}, Landroidx/compose/runtime/composer/linkbuffer/r;->Z0(Ljava/lang/StringBuilder;Landroidx/compose/runtime/composer/linkbuffer/r;ZILjava/lang/String;)V

    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 24
    aget v1, v2, v1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const-string p1, ")"

    .line 29
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method

.method public final a0(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/composer/linkbuffer/r;
    .locals 3
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/composer/linkbuffer/u;",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/runtime/composer/linkbuffer/r;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    new-instance v1, Landroidx/compose/runtime/composer/linkbuffer/u;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, v0, v2, v2}, Landroidx/compose/runtime/composer/linkbuffer/u;-><init>(Landroidx/compose/runtime/composer/linkbuffer/t;ZZ)V

    .line 9
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/u;->f()V

    .line 12
    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/u;->d()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final a1()Ljava/lang/Object;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/r$e;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Landroidx/compose/runtime/composer/linkbuffer/r$e;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;Lkotlin/coroutines/Continuation;)V

    .line 7
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->b(Lkotlin/jvm/functions/Function2;)Lkotlin/sequences/Sequence;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/sequences/SequencesKt;->I3(Lkotlin/sequences/Sequence;)Ljava/util/List;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x1

    .line 20
    if-ne v1, v2, :cond_0

    .line 22
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    :cond_0
    return-object v0
.end method

.method public final c0(Landroidx/compose/runtime/composer/linkbuffer/w;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/w;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->f:Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    :goto_0
    if-nez p1, :cond_1

    .line 10
    const-string p1, "Attempted to close an editor that was not the current editor"

    .line 12
    invoke-static {p1}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->f:Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 18
    return-void
.end method

.method public final c1(ILkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 p1, p1, 0x3

    .line 9
    aget p1, v0, p1

    .line 11
    :goto_0
    if-lez p1, :cond_0

    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-static {p1, p2, p1, v1}, Landroidx/collection/l0;->a(ILkotlin/jvm/functions/Function1;II)I

    .line 17
    move-result p1

    .line 18
    aget p1, v0, p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    return-void
.end method

.method public final d1(IZLkotlin/jvm/functions/Function1;)V
    .locals 4
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    if-ltz p1, :cond_4

    .line 5
    new-instance v1, Landroidx/compose/runtime/a3;

    .line 7
    invoke-direct {v1}, Landroidx/compose/runtime/a3;-><init>()V

    .line 10
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 13
    move-result-object v0

    .line 14
    move v2, p1

    .line 15
    :goto_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object v3

    .line 19
    invoke-interface {p3, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    if-ne v2, p1, :cond_0

    .line 24
    if-eqz p2, :cond_1

    .line 26
    :cond_0
    add-int/lit8 v3, v2, 0x1

    .line 28
    aget v3, v0, v3

    .line 30
    if-ltz v3, :cond_1

    .line 32
    invoke-virtual {v1, v3}, Landroidx/compose/runtime/a3;->l(I)V

    .line 35
    :cond_1
    add-int/lit8 v2, v2, 0x3

    .line 37
    aget v2, v0, v2

    .line 39
    if-ltz v2, :cond_2

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget v2, v1, Landroidx/compose/runtime/a3;->b:I

    .line 44
    if-nez v2, :cond_3

    .line 46
    return-void

    .line 47
    :cond_3
    invoke-virtual {v1}, Landroidx/compose/runtime/a3;->j()I

    .line 50
    move-result v2

    .line 51
    goto :goto_0

    .line 52
    :cond_4
    return-void
.end method

.method public final e0(Landroidx/compose/runtime/composer/linkbuffer/e0;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/e0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/e0;->L()Landroidx/compose/runtime/composer/linkbuffer/r;

    .line 4
    move-result-object p1

    .line 5
    if-ne p1, p0, :cond_0

    .line 7
    iget p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->g:I

    .line 9
    if-lez p1, :cond_0

    .line 11
    const/4 p1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 p1, 0x0

    .line 14
    :goto_0
    if-nez p1, :cond_1

    .line 16
    const-string p1, "Unexpected reader close()"

    .line 18
    invoke-static {p1}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 21
    :cond_1
    iget p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->g:I

    .line 23
    add-int/lit8 p1, p1, -0x1

    .line 25
    iput p1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->g:I

    .line 27
    return-void
.end method

.method public final f1(ILkotlin/jvm/functions/Function1;)V
    .locals 3
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    move v1, p1

    .line 8
    :goto_0
    if-lez v1, :cond_0

    .line 10
    const/4 v2, 0x2

    .line 11
    invoke-static {v1, p2, v1, v2}, Landroidx/collection/l0;->a(ILkotlin/jvm/functions/Function1;II)I

    .line 14
    move-result v1

    .line 15
    aget v1, v0, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    if-eqz v1, :cond_1

    .line 20
    const/4 p2, 0x1

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    const/4 p2, 0x0

    .line 23
    :goto_1
    if-nez p2, :cond_2

    .line 25
    const-string p2, "Traversing parent of group not in the slot table: "

    .line 27
    invoke-static {p2, p1}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 30
    :cond_2
    return-void
.end method

.method public final g1(ILkotlin/jvm/functions/Function1;)V
    .locals 2
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    :goto_0
    if-ltz p1, :cond_0

    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-static {p1, p2, p1, v1}, Landroidx/collection/l0;->a(ILkotlin/jvm/functions/Function1;II)I

    .line 13
    move-result p1

    .line 14
    aget p1, v0, p1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void
.end method

.method public final h0(I)Z
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-ltz p1, :cond_4

    .line 4
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 6
    invoke-virtual {v1, p1}, Landroidx/compose/runtime/composer/linkbuffer/t;->g(I)Z

    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 12
    goto :goto_2

    .line 13
    :cond_0
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 15
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 18
    move-result-object v1

    .line 19
    add-int/lit8 v2, p1, 0x2

    .line 21
    aget v2, v1, v2

    .line 23
    :goto_0
    const/4 v3, 0x1

    .line 24
    if-lez v2, :cond_2

    .line 26
    iget v4, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 28
    if-ne v2, v4, :cond_1

    .line 30
    return v3

    .line 31
    :cond_1
    add-int/lit8 v2, v2, 0x2

    .line 33
    aget v2, v1, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    if-eqz v2, :cond_3

    .line 38
    goto :goto_1

    .line 39
    :cond_3
    move v3, v0

    .line 40
    :goto_1
    if-nez v3, :cond_4

    .line 42
    const-string v1, "Traversing parent of group not in the slot table: "

    .line 44
    invoke-static {v1, p1}, Landroidx/compose/runtime/t3;->a(Ljava/lang/String;I)V

    .line 47
    :cond_4
    :goto_2
    return v0
.end method

.method public final i0(Landroidx/compose/runtime/composer/linkbuffer/k;)Z
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/k;->a()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/t;->y(Landroidx/compose/runtime/composer/linkbuffer/k;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {p1}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 18
    move-result p1

    .line 19
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/composer/linkbuffer/r;->h0(I)Z

    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 25
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    return p1
.end method

.method public final i1(Lkotlin/jvm/functions/Function1;)V
    .locals 4
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 5
    if-ltz v1, :cond_3

    .line 7
    new-instance v2, Landroidx/compose/runtime/a3;

    .line 9
    invoke-direct {v2}, Landroidx/compose/runtime/a3;-><init>()V

    .line 12
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 15
    move-result-object v0

    .line 16
    :goto_0
    const/4 v3, 0x1

    .line 17
    invoke-static {v1, p1, v1, v3}, Landroidx/collection/l0;->a(ILkotlin/jvm/functions/Function1;II)I

    .line 20
    move-result v3

    .line 21
    aget v3, v0, v3

    .line 23
    if-ltz v3, :cond_0

    .line 25
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/a3;->l(I)V

    .line 28
    :cond_0
    add-int/lit8 v1, v1, 0x3

    .line 30
    aget v1, v0, v1

    .line 32
    if-ltz v1, :cond_1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iget v1, v2, Landroidx/compose/runtime/a3;->b:I

    .line 37
    if-nez v1, :cond_2

    .line 39
    return-void

    .line 40
    :cond_2
    invoke-virtual {v2}, Landroidx/compose/runtime/a3;->j()I

    .line 43
    move-result v1

    .line 44
    goto :goto_0

    .line 45
    :cond_3
    return-void
.end method

.method public isEmpty()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    return v0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    return v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Landroidx/compose/runtime/tooling/q;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/i;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 5
    invoke-direct {v0, p0, v1}, Landroidx/compose/runtime/composer/linkbuffer/i;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;I)V

    .line 8
    return-object v0
.end method

.method public final j0(I)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 11
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 14
    move-result-object v0

    .line 15
    iget v2, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 17
    add-int/lit8 v2, v2, 0x4

    .line 19
    aget v0, v0, v2

    .line 21
    and-int/2addr v0, p1

    .line 22
    if-ne v0, p1, :cond_1

    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_1
    return v1
.end method

.method public l(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/a0;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 5
    iget v2, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->h:I

    .line 7
    invoke-direct {v0, p0, v1, v2}, Landroidx/compose/runtime/composer/linkbuffer/a0;-><init>(Landroidx/compose/runtime/composer/linkbuffer/r;II)V

    .line 10
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/a0;->l(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final l0(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/composer/linkbuffer/w;",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r;->P0()Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 12
    return-object p1

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 17
    throw p1
.end method

.method public n()Ljava/lang/Iterable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "Landroidx/compose/runtime/tooling/q;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public final n0(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 p1, p1, 0x3

    .line 9
    aget p1, v0, p1

    .line 11
    return p1
.end method

.method public final o0(ILkotlin/jvm/functions/Function2;)V
    .locals 4
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/jvm/functions/Function2<",
            "Ljava/lang/Object;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v0

    .line 7
    add-int/lit8 p1, p1, 0x5

    .line 9
    aget p1, v0, p1

    .line 11
    const/4 v0, -0x1

    .line 12
    if-eq p1, v0, :cond_1

    .line 14
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 16
    and-int/lit8 v1, p1, 0xf

    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 20
    shr-int/lit8 p1, p1, 0x4

    .line 22
    const/16 v2, 0xf

    .line 24
    if-le v1, v2, :cond_0

    .line 26
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->a(Landroidx/compose/runtime/composer/linkbuffer/t;)Landroidx/collection/x1;

    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0, p1}, Landroidx/collection/h0;->n(I)I

    .line 33
    move-result v1

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    :goto_0
    if-ge v0, v1, :cond_1

    .line 37
    iget-object v2, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 39
    invoke-virtual {v2}, Landroidx/compose/runtime/composer/linkbuffer/t;->r()[Ljava/lang/Object;

    .line 42
    move-result-object v2

    .line 43
    add-int v3, p1, v0

    .line 45
    aget-object v2, v2, v3

    .line 47
    sget-object v3, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 49
    invoke-virtual {v3}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 52
    move-result-object v3

    .line 53
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    move-result v3

    .line 57
    if-nez v3, :cond_1

    .line 59
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 62
    move-result-object v3

    .line 63
    invoke-interface {p2, v2, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    add-int/lit8 v0, v0, 0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    return-void
.end method

.method public final p0(Lkotlin/jvm/functions/Function1;)V
    .locals 8
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r;->s0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "Cannot read while an editor is pending"

    .line 9
    invoke-static {v0}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 12
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 14
    iget v1, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 16
    if-ltz v1, :cond_6

    .line 18
    new-instance v2, Landroidx/compose/runtime/a3;

    .line 20
    invoke-direct {v2}, Landroidx/compose/runtime/a3;-><init>()V

    .line 23
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 26
    move-result-object v0

    .line 27
    :goto_0
    iget-object v3, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 29
    invoke-virtual {v3}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 32
    move-result-object v3

    .line 33
    add-int/lit8 v4, v1, 0x5

    .line 35
    aget v3, v3, v4

    .line 37
    const/4 v4, -0x1

    .line 38
    if-eq v3, v4, :cond_2

    .line 40
    iget-object v4, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 42
    and-int/lit8 v5, v3, 0xf

    .line 44
    add-int/lit8 v5, v5, 0x1

    .line 46
    shr-int/lit8 v3, v3, 0x4

    .line 48
    const/16 v6, 0xf

    .line 50
    if-le v5, v6, :cond_1

    .line 52
    invoke-static {v4}, Landroidx/compose/runtime/composer/linkbuffer/t;->a(Landroidx/compose/runtime/composer/linkbuffer/t;)Landroidx/collection/x1;

    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v4, v3}, Landroidx/collection/h0;->n(I)I

    .line 59
    move-result v5

    .line 60
    :cond_1
    const/4 v4, 0x0

    .line 61
    :goto_1
    if-ge v4, v5, :cond_2

    .line 63
    iget-object v6, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 65
    invoke-virtual {v6}, Landroidx/compose/runtime/composer/linkbuffer/t;->r()[Ljava/lang/Object;

    .line 68
    move-result-object v6

    .line 69
    add-int v7, v3, v4

    .line 71
    aget-object v6, v6, v7

    .line 73
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 75
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 78
    move-result-object v7

    .line 79
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    move-result v7

    .line 83
    if-nez v7, :cond_2

    .line 85
    invoke-interface {p1, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    add-int/lit8 v4, v4, 0x1

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    add-int/lit8 v3, v1, 0x1

    .line 93
    aget v3, v0, v3

    .line 95
    if-ltz v3, :cond_3

    .line 97
    invoke-virtual {v2, v3}, Landroidx/compose/runtime/a3;->l(I)V

    .line 100
    :cond_3
    add-int/lit8 v1, v1, 0x3

    .line 102
    aget v1, v0, v1

    .line 104
    if-ltz v1, :cond_4

    .line 106
    goto :goto_0

    .line 107
    :cond_4
    iget v1, v2, Landroidx/compose/runtime/a3;->b:I

    .line 109
    if-nez v1, :cond_5

    .line 111
    return-void

    .line 112
    :cond_5
    invoke-virtual {v2}, Landroidx/compose/runtime/a3;->j()I

    .line 115
    move-result v1

    .line 116
    goto :goto_0

    .line 117
    :cond_6
    return-void
.end method

.method public final q0()Landroidx/compose/runtime/composer/linkbuffer/t;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    return-object v0
.end method

.method public s(Le0/e;)V
    .locals 1
    .param p1    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r;->P0()Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/d0;->q(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 18
    throw p1
.end method

.method public final s0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->f:Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public t()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->e:Z

    .line 4
    return-void
.end method

.method public final u0(I)Landroidx/compose/runtime/m6;
    .locals 7
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->c:Landroidx/compose/runtime/composer/linkbuffer/t;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->p()[I

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->r()[Ljava/lang/Object;

    .line 10
    move-result-object v2

    .line 11
    add-int/lit8 v3, p1, 0x5

    .line 13
    aget v3, v1, v3

    .line 15
    const/4 v4, -0x1

    .line 16
    const/4 v5, 0x0

    .line 17
    if-ne v3, v4, :cond_0

    .line 19
    return-object v5

    .line 20
    :cond_0
    and-int/lit8 v4, v3, 0xf

    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 24
    shr-int/lit8 v3, v3, 0x4

    .line 26
    const/16 v6, 0xf

    .line 28
    if-le v4, v6, :cond_1

    .line 30
    invoke-static {v0}, Landroidx/compose/runtime/composer/linkbuffer/t;->a(Landroidx/compose/runtime/composer/linkbuffer/t;)Landroidx/collection/x1;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0, v3}, Landroidx/collection/h0;->n(I)I

    .line 37
    move-result v4

    .line 38
    :cond_1
    add-int/2addr v4, v3

    .line 39
    add-int/lit8 p1, p1, 0x4

    .line 41
    aget p1, v1, p1

    .line 43
    invoke-static {p1}, Landroidx/compose/runtime/composer/linkbuffer/f;->i(I)I

    .line 46
    move-result p1

    .line 47
    add-int/2addr p1, v3

    .line 48
    if-gt p1, v4, :cond_2

    .line 50
    aget-object p1, v2, p1

    .line 52
    instance-of v0, p1, Landroidx/compose/runtime/m6;

    .line 54
    if-eqz v0, :cond_2

    .line 56
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 58
    return-object p1

    .line 59
    :cond_2
    return-object v5
.end method

.method public final v0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->e:Z

    .line 3
    return v0
.end method

.method public w()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->d:Z

    .line 4
    return-void
.end method

.method public final w0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->d:Z

    .line 3
    return v0
.end method

.method public x(Le0/e;)V
    .locals 1
    .param p1    # Le0/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/composer/linkbuffer/r;->P0()Landroidx/compose/runtime/composer/linkbuffer/w;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    invoke-static {v0, p1}, Landroidx/compose/runtime/composer/linkbuffer/d0;->j(Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;)V

    .line 8
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/w;->e()V

    .line 18
    throw p1
.end method

.method public final x0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->b:I

    .line 3
    return v0
.end method

.method public final z0()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/composer/linkbuffer/r;->h:I

    .line 3
    return v0
.end method

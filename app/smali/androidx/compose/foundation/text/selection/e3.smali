.class public final Landroidx/compose/foundation/text/selection/e3;
.super Ljava/lang/Object;
.source "SelectionManager.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 8 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 9 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 10 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1372:1\n766#1,3:1399\n769#1,2:1405\n767#1,9:1411\n776#1,9:1423\n785#1:1433\n766#1,3:1473\n769#1,2:1479\n767#1,9:1485\n776#1,9:1497\n785#1:1507\n766#1,3:1509\n769#1,2:1515\n767#1,9:1521\n776#1,9:1533\n785#1:1543\n85#2:1373\n117#2,2:1374\n85#2:1376\n85#2:1377\n117#2,2:1378\n85#2:1380\n117#2,2:1381\n85#2:1383\n117#2,2:1384\n85#2:1386\n117#2,2:1387\n85#2:1389\n117#2,2:1390\n85#2:1392\n117#2,2:1393\n85#2:1396\n117#2,2:1397\n1#3:1395\n1#3:1561\n388#4,3:1402\n391#4,4:1407\n388#4,3:1476\n391#4,4:1481\n388#4,3:1512\n391#4,4:1517\n388#4,7:1544\n71#5,3:1420\n75#5:1432\n270#5,2:1445\n35#5,5:1447\n272#5:1452\n88#5:1453\n35#5,5:1454\n89#5:1459\n35#5,5:1460\n103#5:1465\n35#5,5:1466\n104#5:1471\n71#5,3:1494\n75#5:1506\n71#5,3:1530\n75#5:1542\n71#5,5:1551\n440#5,2:1556\n35#5,3:1558\n39#5:1562\n442#5:1563\n71#5,5:1570\n35#5,5:1576\n103#5:1581\n35#5,5:1582\n104#5:1587\n103#5:1588\n35#5,5:1589\n104#5:1594\n278#6:1434\n278#6:1435\n278#6:1575\n273#6:1605\n109#7,5:1436\n97#7,4:1441\n85#7,5:1595\n1580#8:1472\n1580#8:1508\n57#9,6:1564\n425#10:1600\n425#10:1606\n425#10:1607\n54#11:1601\n59#11:1603\n85#12:1602\n90#12:1604\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager\n*L\n435#1:1399,3\n435#1:1405,2\n435#1:1411,9\n435#1:1423,9\n435#1:1433\n692#1:1473,3\n692#1:1479,2\n692#1:1485,9\n692#1:1497,9\n692#1:1507\n723#1:1509,3\n723#1:1515,2\n723#1:1521,9\n723#1:1533,9\n723#1:1543\n150#1:1373\n150#1:1374,2\n188#1:1376\n237#1:1377\n237#1:1378,2\n243#1:1380\n243#1:1381,2\n250#1:1383\n250#1:1384,2\n258#1:1386\n258#1:1387,2\n266#1:1389\n266#1:1390,2\n273#1:1392\n273#1:1393,2\n296#1:1396\n296#1:1397,2\n860#1:1561\n435#1:1402,3\n435#1:1407,4\n692#1:1476,3\n692#1:1481,4\n723#1:1512,3\n723#1:1517,4\n768#1:1544,7\n435#1:1420,3\n435#1:1432\n569#1:1445,2\n569#1:1447,5\n569#1:1452\n592#1:1453\n592#1:1454,5\n592#1:1459\n619#1:1460,5\n679#1:1465\n679#1:1466,5\n679#1:1471\n692#1:1494,3\n692#1:1506\n723#1:1530,3\n723#1:1542\n775#1:1551,5\n860#1:1556,2\n860#1:1558,3\n860#1:1562\n860#1:1563\n1125#1:1570,5\n1143#1:1576,5\n1158#1:1581\n1158#1:1582,5\n1158#1:1587\n1170#1:1588\n1170#1:1589,5\n1170#1:1594\n534#1:1434\n546#1:1435\n1132#1:1575\n340#1:1605\n558#1:1436,5\n559#1:1441,4\n206#1:1595,5\n691#1:1472\n722#1:1508\n875#1:1564,6\n319#1:1600\n405#1:1606\n422#1:1607\n329#1:1601\n329#1:1603\n329#1:1602\n329#1:1604\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00f2\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u00088\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0010\u0007\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\t\u0010\u0008J\u000f\u0010\n\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u0008J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u0008J\u000f\u0010\u000c\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\u0008J\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u0010*\u00020\u00102\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0013H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\'\u0010\"\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J)\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010+\u001a\u00020\u00062\u0006\u0010(\u001a\u00020%2\u0006\u0010*\u001a\u00020)H\u0002\u00a2\u0006\u0004\u0008+\u0010,J\u0019\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010.\u001a\u00020-H\u0000\u00a2\u0006\u0004\u00080\u00101J\u000f\u00102\u001a\u00020\u0017H\u0000\u00a2\u0006\u0004\u00082\u00103J5\u00109\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020)08072\u0006\u00105\u001a\u0002042\u0008\u00106\u001a\u0004\u0018\u00010)H\u0000\u00a2\u0006\u0004\u00089\u0010:J\u000f\u0010;\u001a\u00020\u001eH\u0000\u00a2\u0006\u0004\u0008;\u0010<J\u000f\u0010=\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008=\u0010\u0008J\u000f\u0010>\u001a\u00020\u001eH\u0000\u00a2\u0006\u0004\u0008>\u0010<J\u000f\u0010?\u001a\u00020\u001eH\u0000\u00a2\u0006\u0004\u0008?\u0010<J\u0011\u0010A\u001a\u0004\u0018\u00010@H\u0000\u00a2\u0006\u0004\u0008A\u0010BJ\u001d\u0010D\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020C\u0018\u000107H\u0000\u00a2\u0006\u0004\u0008D\u0010EJt\u0010L\u001a\u00020\u00062b\u0008\u0004\u0010\u0014\u001a\\\u0012\u0013\u0012\u001104\u00a2\u0006\u000c\u0008G\u0012\u0008\u0008H\u0012\u0004\u0008\u0008(5\u0012\u0013\u0012\u00110@\u00a2\u0006\u000c\u0008G\u0012\u0008\u0008H\u0012\u0004\u0008\u0008(I\u0012\u0013\u0012\u00110C\u00a2\u0006\u000c\u0008G\u0012\u0008\u0008H\u0012\u0004\u0008\u0008(J\u0012\u0013\u0012\u00110\u001e\u00a2\u0006\u000c\u0008G\u0012\u0008\u0008H\u0012\u0004\u0008\u0008(K\u0012\u0004\u0012\u00020\u001e0FH\u0080\u0008\u00a2\u0006\u0004\u0008L\u0010MJ\u000f\u0010N\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008N\u0010\u0008J\u000f\u0010O\u001a\u00020\u001eH\u0000\u00a2\u0006\u0004\u0008O\u0010<J\r\u0010P\u001a\u00020\u0006\u00a2\u0006\u0004\u0008P\u0010\u0008J\u0015\u0010R\u001a\u00020Q2\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008R\u0010SJ1\u0010V\u001a\u00020\u001e2\u0008\u0010T\u001a\u0004\u0018\u00010\u00192\u0006\u0010U\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0000\u00a2\u0006\u0004\u0008V\u0010WJ/\u0010X\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0000\u00a2\u0006\u0004\u0008X\u0010YJ\u000f\u0010Z\u001a\u00020\u001eH\u0001\u00a2\u0006\u0004\u0008Z\u0010<J\u0015\u0010[\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0019\u00a2\u0006\u0004\u0008[\u0010\\R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008]\u0010^R\u001c\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0_8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008`\u0010aR\u001a\u0010d\u001a\u0008\u0012\u0004\u0012\u00020\u001e0_8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008c\u0010aRF\u0010m\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020\u00060e2\u0014\u0010f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010)\u0012\u0004\u0012\u00020\u00060e8\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008g\u0010h\u001a\u0004\u0008i\u0010j\"\u0004\u0008k\u0010lR$\u0010u\u001a\u0004\u0018\u00010n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008o\u0010p\u001a\u0004\u0008q\u0010r\"\u0004\u0008s\u0010tR0\u0010y\u001a\u0010\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u0006\u0018\u00010e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008v\u0010h\u001a\u0004\u0008w\u0010j\"\u0004\u0008x\u0010lR&\u0010\u0081\u0001\u001a\u0004\u0018\u00010z8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0013\n\u0004\u0008{\u0010|\u001a\u0004\u0008}\u0010~\"\u0005\u0008\u007f\u0010\u0080\u0001R1\u0010\u008a\u0001\u001a\u00030\u0082\u00018\u0000@\u0000X\u0081\u000e\u00a2\u0006\u001f\n\u0006\u0008\u0083\u0001\u0010\u0084\u0001\u0012\u0005\u0008\u0089\u0001\u0010\u0008\u001a\u0006\u0008\u0085\u0001\u0010\u0086\u0001\"\u0006\u0008\u0087\u0001\u0010\u0088\u0001R*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0018\n\u0006\u0008\u008c\u0001\u0010\u008d\u0001\u001a\u0006\u0008\u008e\u0001\u0010\u008f\u0001\"\u0006\u0008\u0090\u0001\u0010\u0091\u0001R1\u0010\u0098\u0001\u001a\u00020\u001e2\u0007\u0010\u0093\u0001\u001a\u00020\u001e8F@FX\u0086\u008e\u0002\u00a2\u0006\u0016\n\u0005\u0008\u0094\u0001\u0010a\u001a\u0005\u0008\u0095\u0001\u0010<\"\u0006\u0008\u0096\u0001\u0010\u0097\u0001R(\u0010\u009d\u0001\u001a\u00020\u001e8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0017\n\u0006\u0008\u0099\u0001\u0010\u009a\u0001\u001a\u0005\u0008\u009b\u0001\u0010<\"\u0006\u0008\u009c\u0001\u0010\u0097\u0001R!\u0010\u00a1\u0001\u001a\u0004\u0018\u00010\r8BX\u0082\u0084\u0002\u00a2\u0006\u000f\n\u0006\u0008\u009e\u0001\u0010\u009f\u0001\u001a\u0005\u0008\u00a0\u0001\u0010\u000fR\u001a\u0010U\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00a2\u0001\u0010\u00a3\u0001R5\u0010\u00aa\u0001\u001a\u0004\u0018\u00010\u00172\t\u0010\u00a4\u0001\u001a\u0004\u0018\u00010\u00178\u0006@FX\u0086\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00a5\u0001\u0010\u00a6\u0001\u001a\u0005\u0008\u00a7\u0001\u00103\"\u0006\u0008\u00a8\u0001\u0010\u00a9\u0001R2\u0010\u00b0\u0001\u001a\u00020\u00062\u0007\u0010\u0093\u0001\u001a\u00020\u00068B@BX\u0082\u008e\u0002\u00a2\u0006\u0017\n\u0005\u0008\u00ab\u0001\u0010a\u001a\u0006\u0008\u00ac\u0001\u0010\u00ad\u0001\"\u0006\u0008\u00ae\u0001\u0010\u00af\u0001R1\u0010\u00b5\u0001\u001a\u00020\u00192\u0007\u0010\u0093\u0001\u001a\u00020\u00198@@BX\u0080\u008e\u0002\u00a2\u0006\u0016\n\u0005\u0008\u00b1\u0001\u0010a\u001a\u0006\u0008\u00b2\u0001\u0010\u00b3\u0001\"\u0005\u0008\u00b4\u0001\u0010\\R1\u0010\u00b9\u0001\u001a\u00020\u00192\u0007\u0010\u0093\u0001\u001a\u00020\u00198@@BX\u0080\u008e\u0002\u00a2\u0006\u0016\n\u0005\u0008\u00b6\u0001\u0010a\u001a\u0006\u0008\u00b7\u0001\u0010\u00b3\u0001\"\u0005\u0008\u00b8\u0001\u0010\\R6\u0010\u00bf\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00198F@BX\u0086\u008e\u0002\u00a2\u0006\u0017\n\u0005\u0008\u00ba\u0001\u0010a\u001a\u0006\u0008\u00bb\u0001\u0010\u00bc\u0001\"\u0006\u0008\u00bd\u0001\u0010\u00be\u0001R6\u0010\u00c3\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00198F@BX\u0086\u008e\u0002\u00a2\u0006\u0017\n\u0005\u0008\u00c0\u0001\u0010a\u001a\u0006\u0008\u00c1\u0001\u0010\u00bc\u0001\"\u0006\u0008\u00c2\u0001\u0010\u00be\u0001R8\u0010\u00c9\u0001\u001a\u0005\u0018\u00010\u00c4\u00012\n\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u00c4\u00018F@BX\u0086\u008e\u0002\u00a2\u0006\u0017\n\u0005\u0008\u00c5\u0001\u0010a\u001a\u0006\u0008\u009a\u0001\u0010\u00c6\u0001\"\u0006\u0008\u00c7\u0001\u0010\u00c8\u0001R6\u0010\u00cd\u0001\u001a\u0004\u0018\u00010\u00192\t\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u00198F@BX\u0086\u008e\u0002\u00a2\u0006\u0017\n\u0005\u0008\u00ca\u0001\u0010a\u001a\u0006\u0008\u00cb\u0001\u0010\u00bc\u0001\"\u0006\u0008\u00cc\u0001\u0010\u00be\u0001R2\u0010\u00d5\u0001\u001a\u0004\u0018\u00010%8\u0000@\u0000X\u0081\u000e\u00a2\u0006\u001f\n\u0006\u0008\u00ce\u0001\u0010\u00cf\u0001\u0012\u0005\u0008\u00d4\u0001\u0010\u0008\u001a\u0006\u0008\u00d0\u0001\u0010\u00d1\u0001\"\u0006\u0008\u00d2\u0001\u0010\u00d3\u0001R\u0019\u0010\u00d7\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0008\n\u0006\u0008\u00d6\u0001\u0010\u009a\u0001R,\u0010\u00df\u0001\u001a\u0005\u0018\u00010\u00d8\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00d9\u0001\u0010\u00da\u0001\u001a\u0006\u0008\u00db\u0001\u0010\u00dc\u0001\"\u0006\u0008\u00dd\u0001\u0010\u00de\u0001R,\u0010\u00e7\u0001\u001a\u0005\u0018\u00010\u00e0\u00018\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0018\n\u0006\u0008\u00e1\u0001\u0010\u00e2\u0001\u001a\u0006\u0008\u00e3\u0001\u0010\u00e4\u0001\"\u0006\u0008\u00e5\u0001\u0010\u00e6\u0001R1\u0010\u00eb\u0001\u001a\u00020\u001e2\u0007\u0010\u00a4\u0001\u001a\u00020\u001e8\u0000@@X\u0080\u000e\u00a2\u0006\u0017\n\u0006\u0008\u00e8\u0001\u0010\u009a\u0001\u001a\u0005\u0008\u00e9\u0001\u0010<\"\u0006\u0008\u00ea\u0001\u0010\u0097\u0001R\u0016\u0010\u00ed\u0001\u001a\u00020\u001e8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00ec\u0001\u0010<R\u0016\u0010\u00ef\u0001\u001a\u00020\u001e8BX\u0082\u0004\u00a2\u0006\u0007\u001a\u0005\u0008\u00ee\u0001\u0010<R-\u0010J\u001a\u0004\u0018\u00010)2\t\u0010\u00a4\u0001\u001a\u0004\u0018\u00010)8F@FX\u0086\u000e\u00a2\u0006\u0010\u001a\u0006\u0008\u00f0\u0001\u0010\u00f1\u0001\"\u0006\u0008\u00f2\u0001\u0010\u00f3\u0001R)\u0010\u00f6\u0001\u001a\u00020\u001e2\u0007\u0010\u00a4\u0001\u001a\u00020\u001e8F@FX\u0086\u000e\u00a2\u0006\u000f\u001a\u0005\u0008\u00f4\u0001\u0010<\"\u0006\u0008\u00f5\u0001\u0010\u0097\u0001R\u0014\u0010\u00f9\u0001\u001a\u00020\u00108F\u00a2\u0006\u0008\u001a\u0006\u0008\u00f7\u0001\u0010\u00f8\u0001R\u0014\u0010\u00fb\u0001\u001a\u00020\u00108F\u00a2\u0006\u0008\u001a\u0006\u0008\u00fa\u0001\u0010\u00f8\u0001R\u0015\u0010\u00ff\u0001\u001a\u00030\u00fc\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u00fd\u0001\u0010\u00fe\u0001R\u0015\u0010\u0081\u0002\u001a\u00030\u00fc\u00018F\u00a2\u0006\u0008\u001a\u0006\u0008\u0080\u0002\u0010\u00fe\u0001\u00a8\u0006\u0082\u0002"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/e3;",
        "",
        "Landroidx/compose/foundation/text/selection/b4;",
        "selectionRegistrar",
        "<init>",
        "(Landroidx/compose/foundation/text/selection/b4;)V",
        "",
        "j1",
        "()V",
        "l1",
        "k1",
        "p1",
        "o1",
        "Lo0/j;",
        "R",
        "()Lo0/j;",
        "Landroidx/compose/ui/g0;",
        "J",
        "(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;",
        "Lkotlin/Function0;",
        "block",
        "D0",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/layout/j0;",
        "layoutCoordinates",
        "Lo0/g;",
        "offset",
        "L",
        "(Landroidx/compose/ui/layout/j0;J)J",
        "position",
        "",
        "isStartHandle",
        "Landroidx/compose/foundation/text/selection/c1;",
        "adjustment",
        "i1",
        "(JZLandroidx/compose/foundation/text/selection/c1;)V",
        "previousHandlePosition",
        "Landroidx/compose/foundation/text/selection/f2;",
        "o0",
        "(JJZ)Landroidx/compose/foundation/text/selection/f2;",
        "selectionLayout",
        "Landroidx/compose/foundation/text/selection/w0;",
        "newSelection",
        "K0",
        "(Landroidx/compose/foundation/text/selection/f2;Landroidx/compose/foundation/text/selection/w0;)V",
        "Landroidx/compose/foundation/text/selection/w0$a;",
        "anchor",
        "Landroidx/compose/foundation/text/selection/t0;",
        "P",
        "(Landroidx/compose/foundation/text/selection/w0$a;)Landroidx/compose/foundation/text/selection/t0;",
        "G0",
        "()Landroidx/compose/ui/layout/j0;",
        "",
        "selectableId",
        "previousSelection",
        "Lkotlin/Pair;",
        "Landroidx/collection/e1;",
        "I0",
        "(JLandroidx/compose/foundation/text/selection/w0;)Lkotlin/Pair;",
        "z0",
        "()Z",
        "H0",
        "C0",
        "B0",
        "Landroidx/compose/ui/text/f;",
        "m0",
        "()Landroidx/compose/ui/text/f;",
        "Landroidx/compose/ui/text/t4;",
        "T",
        "()Lkotlin/Pair;",
        "Lkotlin/Function4;",
        "Lkotlin/ParameterName;",
        "name",
        "text",
        "selection",
        "isLastSelectable",
        "O",
        "(Lkotlin/jvm/functions/Function4;)V",
        "M",
        "K",
        "E0",
        "Landroidx/compose/foundation/text/r6;",
        "x0",
        "(Z)Landroidx/compose/foundation/text/r6;",
        "newPosition",
        "previousPosition",
        "n1",
        "(Lo0/g;JZLandroidx/compose/foundation/text/selection/c1;)Z",
        "m1",
        "(JJZLandroidx/compose/foundation/text/selection/c1;)Z",
        "h1",
        "J0",
        "(J)V",
        "a",
        "Landroidx/compose/foundation/text/selection/b4;",
        "Landroidx/compose/runtime/e5;",
        "b",
        "Landroidx/compose/runtime/e5;",
        "_selection",
        "c",
        "_isInTouchMode",
        "Lkotlin/Function1;",
        "newOnSelectionChange",
        "d",
        "Lkotlin/jvm/functions/Function1;",
        "h0",
        "()Lkotlin/jvm/functions/Function1;",
        "X0",
        "(Lkotlin/jvm/functions/Function1;)V",
        "onSelectionChange",
        "Lq0/a;",
        "e",
        "Lq0/a;",
        "d0",
        "()Lq0/a;",
        "T0",
        "(Lq0/a;)V",
        "hapticFeedBack",
        "f",
        "g0",
        "W0",
        "onCopyHandler",
        "Landroidx/compose/ui/platform/b5;",
        "g",
        "Landroidx/compose/ui/platform/b5;",
        "u0",
        "()Landroidx/compose/ui/platform/b5;",
        "f1",
        "(Landroidx/compose/ui/platform/b5;)V",
        "textToolbar",
        "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "h",
        "Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "v0",
        "()Landroidx/compose/foundation/text/contextmenu/modifier/u;",
        "g1",
        "(Landroidx/compose/foundation/text/contextmenu/modifier/u;)V",
        "w0",
        "toolbarRequester",
        "Landroidx/compose/ui/focus/k0;",
        "i",
        "Landroidx/compose/ui/focus/k0;",
        "c0",
        "()Landroidx/compose/ui/focus/k0;",
        "S0",
        "(Landroidx/compose/ui/focus/k0;)V",
        "focusRequester",
        "<set-?>",
        "j",
        "e0",
        "U0",
        "(Z)V",
        "hasFocus",
        "k",
        "Z",
        "p0",
        "c1",
        "shouldIgnoreCopyKeyEvent",
        "l",
        "Landroidx/compose/runtime/d9;",
        "W",
        "derivedContentRect",
        "m",
        "Lo0/g;",
        "value",
        "n",
        "Landroidx/compose/ui/layout/j0;",
        "Q",
        "L0",
        "(Landroidx/compose/ui/layout/j0;)V",
        "containerLayoutCoordinates",
        "o",
        "j0",
        "()Lkotlin/Unit;",
        "Z0",
        "(Lkotlin/Unit;)V",
        "positionChangeState",
        "p",
        "X",
        "()J",
        "O0",
        "dragBeginPosition",
        "q",
        "Y",
        "P0",
        "dragTotalDistance",
        "r",
        "t0",
        "()Lo0/g;",
        "e1",
        "(Lo0/g;)V",
        "startHandlePosition",
        "s",
        "b0",
        "R0",
        "endHandlePosition",
        "Landroidx/compose/foundation/text/m4;",
        "t",
        "()Landroidx/compose/foundation/text/m4;",
        "Q0",
        "(Landroidx/compose/foundation/text/m4;)V",
        "draggingHandle",
        "u",
        "V",
        "N0",
        "currentDragPosition",
        "v",
        "Landroidx/compose/foundation/text/selection/f2;",
        "k0",
        "()Landroidx/compose/foundation/text/selection/f2;",
        "a1",
        "(Landroidx/compose/foundation/text/selection/f2;)V",
        "l0",
        "previousSelectionLayout",
        "w",
        "isLongPressOrClickSelection",
        "Lkotlinx/coroutines/r0;",
        "x",
        "Lkotlinx/coroutines/r0;",
        "U",
        "()Lkotlinx/coroutines/r0;",
        "M0",
        "(Lkotlinx/coroutines/r0;)V",
        "coroutineScope",
        "Landroidx/compose/foundation/text/selection/b0;",
        "y",
        "Landroidx/compose/foundation/text/selection/b0;",
        "i0",
        "()Landroidx/compose/foundation/text/selection/b0;",
        "Y0",
        "(Landroidx/compose/foundation/text/selection/b0;)V",
        "platformSelectionBehaviors",
        "z",
        "r0",
        "d1",
        "showToolbar",
        "y0",
        "isDraggingInProgress",
        "q0",
        "shouldShowMagnifier",
        "n0",
        "()Landroidx/compose/foundation/text/selection/w0;",
        "b1",
        "(Landroidx/compose/foundation/text/selection/w0;)V",
        "A0",
        "V0",
        "isInTouchMode",
        "f0",
        "()Landroidx/compose/ui/g0;",
        "modifier",
        "S",
        "contextMenuAreaModifier",
        "",
        "s0",
        "()F",
        "startHandleLineHeight",
        "a0",
        "endHandleLineHeight",
        "foundation"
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
        "SMAP\nSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 7 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 8 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 9 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 10 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1372:1\n766#1,3:1399\n769#1,2:1405\n767#1,9:1411\n776#1,9:1423\n785#1:1433\n766#1,3:1473\n769#1,2:1479\n767#1,9:1485\n776#1,9:1497\n785#1:1507\n766#1,3:1509\n769#1,2:1515\n767#1,9:1521\n776#1,9:1533\n785#1:1543\n85#2:1373\n117#2,2:1374\n85#2:1376\n85#2:1377\n117#2,2:1378\n85#2:1380\n117#2,2:1381\n85#2:1383\n117#2,2:1384\n85#2:1386\n117#2,2:1387\n85#2:1389\n117#2,2:1390\n85#2:1392\n117#2,2:1393\n85#2:1396\n117#2,2:1397\n1#3:1395\n1#3:1561\n388#4,3:1402\n391#4,4:1407\n388#4,3:1476\n391#4,4:1481\n388#4,3:1512\n391#4,4:1517\n388#4,7:1544\n71#5,3:1420\n75#5:1432\n270#5,2:1445\n35#5,5:1447\n272#5:1452\n88#5:1453\n35#5,5:1454\n89#5:1459\n35#5,5:1460\n103#5:1465\n35#5,5:1466\n104#5:1471\n71#5,3:1494\n75#5:1506\n71#5,3:1530\n75#5:1542\n71#5,5:1551\n440#5,2:1556\n35#5,3:1558\n39#5:1562\n442#5:1563\n71#5,5:1570\n35#5,5:1576\n103#5:1581\n35#5,5:1582\n104#5:1587\n103#5:1588\n35#5,5:1589\n104#5:1594\n278#6:1434\n278#6:1435\n278#6:1575\n273#6:1605\n109#7,5:1436\n97#7,4:1441\n85#7,5:1595\n1580#8:1472\n1580#8:1508\n57#9,6:1564\n425#10:1600\n425#10:1606\n425#10:1607\n54#11:1601\n59#11:1603\n85#12:1602\n90#12:1604\n*S KotlinDebug\n*F\n+ 1 SelectionManager.kt\nandroidx/compose/foundation/text/selection/SelectionManager\n*L\n435#1:1399,3\n435#1:1405,2\n435#1:1411,9\n435#1:1423,9\n435#1:1433\n692#1:1473,3\n692#1:1479,2\n692#1:1485,9\n692#1:1497,9\n692#1:1507\n723#1:1509,3\n723#1:1515,2\n723#1:1521,9\n723#1:1533,9\n723#1:1543\n150#1:1373\n150#1:1374,2\n188#1:1376\n237#1:1377\n237#1:1378,2\n243#1:1380\n243#1:1381,2\n250#1:1383\n250#1:1384,2\n258#1:1386\n258#1:1387,2\n266#1:1389\n266#1:1390,2\n273#1:1392\n273#1:1393,2\n296#1:1396\n296#1:1397,2\n860#1:1561\n435#1:1402,3\n435#1:1407,4\n692#1:1476,3\n692#1:1481,4\n723#1:1512,3\n723#1:1517,4\n768#1:1544,7\n435#1:1420,3\n435#1:1432\n569#1:1445,2\n569#1:1447,5\n569#1:1452\n592#1:1453\n592#1:1454,5\n592#1:1459\n619#1:1460,5\n679#1:1465\n679#1:1466,5\n679#1:1471\n692#1:1494,3\n692#1:1506\n723#1:1530,3\n723#1:1542\n775#1:1551,5\n860#1:1556,2\n860#1:1558,3\n860#1:1562\n860#1:1563\n1125#1:1570,5\n1143#1:1576,5\n1158#1:1581\n1158#1:1582,5\n1158#1:1587\n1170#1:1588\n1170#1:1589,5\n1170#1:1594\n534#1:1434\n546#1:1435\n1132#1:1575\n340#1:1605\n558#1:1436,5\n559#1:1441,4\n206#1:1595,5\n691#1:1472\n722#1:1508\n875#1:1564,6\n319#1:1600\n405#1:1606\n422#1:1607\n329#1:1601\n329#1:1603\n329#1:1602\n329#1:1604\n*E\n"
    }
.end annotation


# static fields
.field public static final A:I = 0x8


# instance fields
.field private final a:Landroidx/compose/foundation/text/selection/b4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/foundation/text/selection/w0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/selection/w0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Lq0/a;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private f:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/f;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:Landroidx/compose/ui/platform/b5;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private h:Landroidx/compose/foundation/text/contextmenu/modifier/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Landroidx/compose/ui/focus/k0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:Z

.field private final l:Landroidx/compose/runtime/d9;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private m:Lo0/g;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private n:Landroidx/compose/ui/layout/j0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final o:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final p:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final q:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final r:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private v:Landroidx/compose/foundation/text/selection/f2;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private w:Z

.field private x:Lkotlinx/coroutines/r0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private y:Landroidx/compose/foundation/text/selection/b0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/text/selection/b4;)V
    .locals 5
    .param p1    # Landroidx/compose/foundation/text/selection/b4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-static {v0, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 11
    move-result-object v2

    .line 12
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->b:Landroidx/compose/runtime/e5;

    .line 14
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 16
    invoke-static {v2, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 19
    move-result-object v2

    .line 20
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->c:Landroidx/compose/runtime/e5;

    .line 22
    new-instance v2, Landroidx/compose/foundation/text/selection/z2;

    .line 24
    invoke-direct {v2, p0}, Landroidx/compose/foundation/text/selection/z2;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 27
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->d:Lkotlin/jvm/functions/Function1;

    .line 29
    new-instance v2, Landroidx/compose/foundation/text/contextmenu/modifier/v;

    .line 31
    invoke-direct {v2}, Landroidx/compose/foundation/text/contextmenu/modifier/v;-><init>()V

    .line 34
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->h:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 36
    new-instance v2, Landroidx/compose/ui/focus/k0;

    .line 38
    invoke-direct {v2}, Landroidx/compose/ui/focus/k0;-><init>()V

    .line 41
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->i:Landroidx/compose/ui/focus/k0;

    .line 43
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 45
    invoke-static {v2, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 48
    move-result-object v2

    .line 49
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->j:Landroidx/compose/runtime/e5;

    .line 51
    new-instance v2, Landroidx/compose/foundation/text/selection/a3;

    .line 53
    invoke-direct {v2, p0}, Landroidx/compose/foundation/text/selection/a3;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 56
    invoke-static {v2}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 59
    move-result-object v2

    .line 60
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->l:Landroidx/compose/runtime/d9;

    .line 62
    sget-object v2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    invoke-static {}, Landroidx/compose/runtime/t8;->o()Landroidx/compose/runtime/r8;

    .line 67
    move-result-object v3

    .line 68
    invoke-static {v2, v3}, Landroidx/compose/runtime/t8;->k(Ljava/lang/Object;Landroidx/compose/runtime/r8;)Landroidx/compose/runtime/e5;

    .line 71
    move-result-object v2

    .line 72
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->o:Landroidx/compose/runtime/e5;

    .line 74
    sget-object v2, Lo0/g;->b:Lo0/g$a;

    .line 76
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    invoke-static {}, Lo0/g;->c()J

    .line 82
    move-result-wide v3

    .line 83
    invoke-static {v3, v4}, Lo0/g;->d(J)Lo0/g;

    .line 86
    move-result-object v3

    .line 87
    invoke-static {v3, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 90
    move-result-object v3

    .line 91
    iput-object v3, p0, Landroidx/compose/foundation/text/selection/e3;->p:Landroidx/compose/runtime/e5;

    .line 93
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    invoke-static {}, Lo0/g;->c()J

    .line 99
    move-result-wide v2

    .line 100
    invoke-static {v2, v3}, Lo0/g;->d(J)Lo0/g;

    .line 103
    move-result-object v2

    .line 104
    invoke-static {v2, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 107
    move-result-object v2

    .line 108
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->q:Landroidx/compose/runtime/e5;

    .line 110
    invoke-static {v0, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 113
    move-result-object v2

    .line 114
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->r:Landroidx/compose/runtime/e5;

    .line 116
    invoke-static {v0, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 119
    move-result-object v2

    .line 120
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->s:Landroidx/compose/runtime/e5;

    .line 122
    invoke-static {v0, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 125
    move-result-object v2

    .line 126
    iput-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->t:Landroidx/compose/runtime/e5;

    .line 128
    invoke-static {v0, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 131
    move-result-object v0

    .line 132
    iput-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->u:Landroidx/compose/runtime/e5;

    .line 134
    new-instance v0, Landroidx/compose/foundation/text/selection/b3;

    .line 136
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/selection/b3;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 139
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/selection/b4;->C(Lkotlin/jvm/functions/Function1;)V

    .line 142
    new-instance v0, Landroidx/compose/foundation/text/selection/c3;

    .line 144
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/selection/c3;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 147
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/selection/b4;->H(Lkotlin/jvm/functions/Function4;)V

    .line 150
    new-instance v0, Landroidx/compose/foundation/text/selection/d3;

    .line 152
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/selection/d3;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 155
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/selection/b4;->G(Lkotlin/jvm/functions/Function2;)V

    .line 158
    new-instance v0, Landroidx/compose/foundation/text/selection/q2;

    .line 160
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/selection/q2;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 163
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/selection/b4;->E(Lkotlin/jvm/functions/Function6;)V

    .line 166
    new-instance v0, Landroidx/compose/foundation/text/selection/r2;

    .line 168
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/selection/r2;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 171
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/selection/b4;->F(Lkotlin/jvm/functions/Function0;)V

    .line 174
    new-instance v0, Landroidx/compose/foundation/text/selection/s2;

    .line 176
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/selection/s2;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 179
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/selection/b4;->D(Lkotlin/jvm/functions/Function1;)V

    .line 182
    new-instance v0, Landroidx/compose/foundation/text/selection/t2;

    .line 184
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/selection/t2;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 187
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/selection/b4;->B(Lkotlin/jvm/functions/Function1;)V

    .line 190
    return-void
.end method

.method private static final A(Landroidx/compose/foundation/text/selection/e3;J)Lkotlin/Unit;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 17
    move-result-wide v2

    .line 18
    cmp-long v0, p1, v2

    .line 20
    if-nez v0, :cond_0

    .line 22
    invoke-direct {p0, v1}, Landroidx/compose/foundation/text/selection/e3;->e1(Lo0/g;)V

    .line 25
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 34
    move-result-object v0

    .line 35
    if-eqz v0, :cond_1

    .line 37
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 40
    move-result-wide v2

    .line 41
    cmp-long v0, p1, v2

    .line 43
    if-nez v0, :cond_1

    .line 45
    invoke-direct {p0, v1}, Landroidx/compose/foundation/text/selection/e3;->R0(Lo0/g;)V

    .line 48
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 50
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0, p1, p2}, Landroidx/collection/e1;->e(J)Z

    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_2

    .line 60
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->p1()V

    .line 63
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    return-object p0
.end method

.method private static final B(Landroidx/compose/foundation/text/selection/e3;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/selection/w0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p2}, Landroidx/compose/foundation/text/selection/e3;->b1(Landroidx/compose/foundation/text/selection/w0;)V

    .line 4
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    return-object p0
.end method

.method public static final synthetic C(Landroidx/compose/foundation/text/selection/e3;)Landroidx/compose/foundation/text/selection/b4;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 3
    return-object p0
.end method

.method public static final synthetic D(Landroidx/compose/foundation/text/selection/e3;)Z
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->y0()Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final D0(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    new-instance v1, Landroidx/compose/foundation/text/selection/e3$f;

    .line 5
    invoke-direct {v1, p0, p2}, Landroidx/compose/foundation/text/selection/e3$f;-><init>(Landroidx/compose/foundation/text/selection/e3;Lkotlin/jvm/functions/Function0;)V

    .line 8
    invoke-static {p1, v0, v1}, Landroidx/compose/ui/input/pointer/a1;->e(Landroidx/compose/ui/g0;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public static final synthetic E(Landroidx/compose/foundation/text/selection/e3;Lo0/g;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->N0(Lo0/g;)V

    .line 4
    return-void
.end method

.method public static final synthetic F(Landroidx/compose/foundation/text/selection/e3;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/selection/e3;->O0(J)V

    .line 4
    return-void
.end method

.method private static final F0(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/text/selection/w0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->b1(Landroidx/compose/foundation/text/selection/w0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static final synthetic G(Landroidx/compose/foundation/text/selection/e3;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/text/selection/e3;->P0(J)V

    .line 4
    return-void
.end method

.method public static final synthetic H(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/text/m4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->Q0(Landroidx/compose/foundation/text/m4;)V

    .line 4
    return-void
.end method

.method public static final synthetic I(Landroidx/compose/foundation/text/selection/e3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->k1()V

    .line 4
    return-void
.end method

.method private final J(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Landroidx/compose/foundation/k2;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1, p0}, Landroidx/compose/foundation/text/selection/u3;->l(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/e3;)Landroidx/compose/ui/g0;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    return-object p1
.end method

.method private final K0(Landroidx/compose/foundation/text/selection/f2;Landroidx/compose/foundation/text/selection/w0;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->h1()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->e:Lq0/a;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    sget-object v1, Lq0/b;->b:Lq0/b$a;

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    sget-object v1, Lq0/d;->a:Lq0/d;

    .line 18
    invoke-virtual {v1}, Lq0/d;->j()I

    .line 21
    move-result v1

    .line 22
    invoke-interface {v0, v1}, Lq0/a;->a(I)V

    .line 25
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 27
    invoke-interface {p1, p2}, Landroidx/compose/foundation/text/selection/f2;->n(Landroidx/compose/foundation/text/selection/w0;)Landroidx/collection/e1;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0, p1}, Landroidx/compose/foundation/text/selection/b4;->J(Landroidx/collection/e1;)V

    .line 34
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->d:Lkotlin/jvm/functions/Function1;

    .line 36
    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    return-void
.end method

.method private final L(Landroidx/compose/ui/layout/j0;J)J
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->n:Landroidx/compose/ui/layout/j0;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 15
    move-result-object v0

    .line 16
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 19
    move-result-wide p1

    .line 20
    return-wide p1

    .line 21
    :cond_1
    :goto_0
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Lo0/g;->b()J

    .line 29
    move-result-wide p1

    .line 30
    return-wide p1
.end method

.method private static final N(Landroidx/compose/foundation/text/selection/e3;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->R()Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final N0(Lo0/g;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->u:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final O0(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->p:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final P0(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->q:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method private final Q0(Landroidx/compose/foundation/text/m4;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->t:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final R()Lo0/j;
    .locals 10

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->j0()Lkotlin/Unit;

    .line 4
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 7
    move-result-object v0

    .line 8
    const/4 v1, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto/16 :goto_2

    .line 13
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->n:Landroidx/compose/ui/layout/j0;

    .line 15
    if-nez v0, :cond_1

    .line 17
    goto/16 :goto_2

    .line 19
    :cond_1
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 22
    move-result v2

    .line 23
    if-nez v2, :cond_2

    .line 25
    goto/16 :goto_2

    .line 27
    :cond_2
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 29
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v2, v3}, Landroidx/compose/foundation/text/selection/b4;->K(Landroidx/compose/ui/layout/j0;)Ljava/util/List;

    .line 36
    move-result-object v2

    .line 37
    new-instance v3, Ljava/util/ArrayList;

    .line 39
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 42
    move-result v4

    .line 43
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    move-object v4, v2

    .line 47
    check-cast v4, Ljava/util/Collection;

    .line 49
    invoke-interface {v4}, Ljava/util/Collection;->size()I

    .line 52
    move-result v4

    .line 53
    const/4 v5, 0x0

    .line 54
    :goto_0
    if-ge v5, v4, :cond_5

    .line 56
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    move-result-object v6

    .line 60
    check-cast v6, Landroidx/compose/foundation/text/selection/t0;

    .line 62
    iget-object v7, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 64
    invoke-virtual {v7}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 67
    move-result-object v7

    .line 68
    invoke-interface {v6}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 71
    move-result-wide v8

    .line 72
    invoke-virtual {v7, v8, v9}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 75
    move-result-object v7

    .line 76
    check-cast v7, Landroidx/compose/foundation/text/selection/w0;

    .line 78
    if-eqz v7, :cond_3

    .line 80
    new-instance v8, Lkotlin/Pair;

    .line 82
    invoke-direct {v8, v6, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    goto :goto_1

    .line 86
    :cond_3
    move-object v8, v1

    .line 87
    :goto_1
    if-eqz v8, :cond_4

    .line 89
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 94
    goto :goto_0

    .line 95
    :cond_5
    invoke-static {v3}, Landroidx/compose/foundation/text/selection/i3;->d(Ljava/util/List;)Ljava/util/List;

    .line 98
    move-result-object v2

    .line 99
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 102
    move-result v3

    .line 103
    if-eqz v3, :cond_6

    .line 105
    goto :goto_2

    .line 106
    :cond_6
    invoke-static {v2, v0}, Landroidx/compose/foundation/text/selection/i3;->o(Ljava/util/List;Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 109
    move-result-object v2

    .line 110
    invoke-static {}, Landroidx/compose/foundation/text/selection/i3;->e()Lo0/j;

    .line 113
    move-result-object v3

    .line 114
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    move-result v3

    .line 118
    if-eqz v3, :cond_7

    .line 120
    goto :goto_2

    .line 121
    :cond_7
    invoke-static {v0}, Landroidx/compose/foundation/text/selection/i3;->q(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {v3, v2}, Lo0/j;->K(Lo0/j;)Lo0/j;

    .line 128
    move-result-object v2

    .line 129
    invoke-virtual {v2}, Lo0/j;->x()F

    .line 132
    move-result v3

    .line 133
    invoke-virtual {v2}, Lo0/j;->t()F

    .line 136
    move-result v4

    .line 137
    sub-float/2addr v3, v4

    .line 138
    const/4 v4, 0x0

    .line 139
    cmpg-float v3, v3, v4

    .line 141
    if-ltz v3, :cond_9

    .line 143
    invoke-virtual {v2}, Lo0/j;->j()F

    .line 146
    move-result v3

    .line 147
    invoke-virtual {v2}, Lo0/j;->B()F

    .line 150
    move-result v5

    .line 151
    sub-float/2addr v3, v5

    .line 152
    cmpg-float v3, v3, v4

    .line 154
    if-gez v3, :cond_8

    .line 156
    goto :goto_2

    .line 157
    :cond_8
    invoke-static {v0}, Landroidx/compose/ui/layout/k0;->h(Landroidx/compose/ui/layout/j0;)J

    .line 160
    move-result-wide v0

    .line 161
    invoke-virtual {v2, v0, v1}, Lo0/j;->T(J)Lo0/j;

    .line 164
    move-result-object v3

    .line 165
    invoke-virtual {v3}, Lo0/j;->j()F

    .line 168
    move-result v0

    .line 169
    invoke-static {}, Landroidx/compose/foundation/text/selection/d2;->b()F

    .line 172
    move-result v1

    .line 173
    const/4 v2, 0x4

    .line 174
    int-to-float v2, v2

    .line 175
    mul-float/2addr v1, v2

    .line 176
    add-float v7, v1, v0

    .line 178
    const/4 v5, 0x0

    .line 179
    const/4 v6, 0x0

    .line 180
    const/4 v4, 0x0

    .line 181
    const/4 v8, 0x7

    .line 182
    const/4 v9, 0x0

    .line 183
    invoke-static/range {v3 .. v9}, Lo0/j;->h(Lo0/j;FFFFILjava/lang/Object;)Lo0/j;

    .line 186
    move-result-object v0

    .line 187
    return-object v0

    .line 188
    :cond_9
    :goto_2
    return-object v1
.end method

.method private final R0(Lo0/g;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->s:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final W()Lo0/j;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->l:Landroidx/compose/runtime/d9;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/j;

    .line 9
    return-object v0
.end method

.method private final Z0(Lkotlin/Unit;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->o:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public static a(Landroidx/compose/foundation/text/selection/e3;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->R()Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/foundation/text/selection/e3;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/selection/w0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/e3;->B(Landroidx/compose/foundation/text/selection/e3;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/selection/w0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/text/selection/e3;ZLandroidx/compose/ui/layout/j0;Lo0/g;Landroidx/compose/foundation/text/selection/c1;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/selection/e3;->v(Landroidx/compose/foundation/text/selection/e3;ZLandroidx/compose/ui/layout/j0;Lo0/g;Landroidx/compose/foundation/text/selection/c1;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/text/selection/e3;J)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/e3;->u(Landroidx/compose/foundation/text/selection/e3;J)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/foundation/text/selection/e3;J)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/e3;->z(Landroidx/compose/foundation/text/selection/e3;J)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final e1(Lo0/g;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->r:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public static synthetic f(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->p(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static g(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->L0(Landroidx/compose/ui/layout/j0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/foundation/text/selection/e3;J)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/text/selection/e3;->A(Landroidx/compose/foundation/text/selection/e3;J)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/e3;->y(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final i1(JZLandroidx/compose/foundation/text/selection/c1;)V
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->v:Landroidx/compose/foundation/text/selection/f2;

    .line 4
    sget-object v0, Lo0/g;->b:Lo0/g$a;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {}, Lo0/g;->b()J

    .line 12
    move-result-wide v4

    .line 13
    move-object v1, p0

    .line 14
    move-wide v2, p1

    .line 15
    move v6, p3

    .line 16
    move-object v7, p4

    .line 17
    invoke-virtual/range {v1 .. v7}, Landroidx/compose/foundation/text/selection/e3;->m1(JJZLandroidx/compose/foundation/text/selection/c1;)Z

    .line 20
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/text/selection/e3;ZLandroidx/compose/ui/layout/j0;Lo0/g;Lo0/g;ZLandroidx/compose/foundation/text/selection/c1;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/foundation/text/selection/e3;->x(Landroidx/compose/foundation/text/selection/e3;ZLandroidx/compose/ui/layout/j0;Lo0/g;Lo0/g;ZLandroidx/compose/foundation/text/selection/c1;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private final j0()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->o:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object v0
.end method

.method private final j1()V
    .locals 12

    .prologue
    .line 1
    new-instance v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    invoke-direct {v2}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 6
    new-instance v3, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 8
    invoke-direct {v3}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 11
    new-instance v4, Lkotlin/jvm/internal/Ref$LongRef;

    .line 13
    invoke-direct {v4}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 16
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 18
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/selection/b4;->K(Landroidx/compose/ui/layout/j0;)Ljava/util/List;

    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 29
    move-result v1

    .line 30
    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 33
    move-result-object v1

    .line 34
    :cond_0
    invoke-interface {v1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 37
    move-result v5

    .line 38
    const/4 v6, -0x1

    .line 39
    if-eqz v5, :cond_1

    .line 41
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Landroidx/compose/foundation/text/selection/t0;

    .line 47
    iget-object v7, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 49
    invoke-virtual {v7}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 52
    move-result-object v7

    .line 53
    invoke-interface {v5}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 56
    move-result-wide v8

    .line 57
    invoke-virtual {v7, v8, v9}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 60
    move-result-object v5

    .line 61
    check-cast v5, Landroidx/compose/foundation/text/selection/w0;

    .line 63
    if-eqz v5, :cond_0

    .line 65
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 68
    move-result-object v7

    .line 69
    invoke-virtual {v7}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 72
    move-result v7

    .line 73
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 76
    move-result-object v5

    .line 77
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 80
    move-result v5

    .line 81
    if-eq v7, v5, :cond_0

    .line 83
    invoke-interface {v1}, Ljava/util/ListIterator;->nextIndex()I

    .line 86
    move-result v1

    .line 87
    goto :goto_0

    .line 88
    :cond_1
    move v1, v6

    .line 89
    :goto_0
    if-eq v1, v6, :cond_4

    .line 91
    move-object v5, v0

    .line 92
    check-cast v5, Ljava/util/Collection;

    .line 94
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 97
    move-result v5

    .line 98
    const/4 v6, 0x0

    .line 99
    move v7, v6

    .line 100
    :goto_1
    if-ge v7, v5, :cond_4

    .line 102
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 105
    move-result-object v8

    .line 106
    check-cast v8, Landroidx/compose/foundation/text/selection/t0;

    .line 108
    iget-object v9, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 110
    invoke-virtual {v9}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 113
    move-result-object v9

    .line 114
    invoke-interface {v8}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 117
    move-result-wide v10

    .line 118
    invoke-virtual {v9, v10, v11}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 121
    move-result-object v9

    .line 122
    check-cast v9, Landroidx/compose/foundation/text/selection/w0;

    .line 124
    if-eqz v9, :cond_3

    .line 126
    invoke-interface {v8}, Landroidx/compose/foundation/text/selection/t0;->b()Landroidx/compose/ui/text/f;

    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {v9}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 133
    move-result-object v5

    .line 134
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 137
    move-result v5

    .line 138
    invoke-virtual {v9}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 141
    move-result-object v9

    .line 142
    invoke-virtual {v9}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 145
    move-result v9

    .line 146
    invoke-static {v5, v9}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 149
    move-result-wide v9

    .line 150
    if-lt v7, v1, :cond_2

    .line 152
    const/4 v6, 0x1

    .line 153
    :cond_2
    invoke-interface {v8}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 156
    move-result-wide v7

    .line 157
    if-eqz v6, :cond_4

    .line 159
    iput-object v0, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 161
    invoke-static {v9, v10}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 164
    move-result-object v0

    .line 165
    iput-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 167
    iput-wide v7, v4, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 169
    goto :goto_2

    .line 170
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 172
    goto :goto_1

    .line 173
    :cond_4
    :goto_2
    iget-object v0, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 175
    if-eqz v0, :cond_5

    .line 177
    iget-object v1, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 179
    if-eqz v1, :cond_5

    .line 181
    iget-wide v5, v4, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 183
    const-wide/16 v7, 0x0

    .line 185
    cmp-long v1, v5, v7

    .line 187
    if-eqz v1, :cond_5

    .line 189
    check-cast v0, Ljava/lang/CharSequence;

    .line 191
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 194
    move-result v0

    .line 195
    if-lez v0, :cond_5

    .line 197
    iget-object v6, p0, Landroidx/compose/foundation/text/selection/e3;->x:Lkotlinx/coroutines/r0;

    .line 199
    if-eqz v6, :cond_5

    .line 201
    new-instance v0, Landroidx/compose/foundation/text/selection/e3$g;

    .line 203
    const/4 v5, 0x0

    .line 204
    move-object v1, p0

    .line 205
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/e3$g;-><init>(Landroidx/compose/foundation/text/selection/e3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/coroutines/Continuation;)V

    .line 208
    move-object v5, v6

    .line 209
    const/4 v6, 0x0

    .line 210
    const/4 v7, 0x0

    .line 211
    const/4 v9, 0x3

    .line 212
    const/4 v10, 0x0

    .line 213
    move-object v8, v0

    .line 214
    invoke-static/range {v5 .. v10}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 217
    :cond_5
    return-void
.end method

.method public static synthetic k(Landroidx/compose/foundation/text/selection/e3;ZJ)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/text/selection/e3;->w(Landroidx/compose/foundation/text/selection/e3;ZJ)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final k1()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->M()V

    .line 4
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->E0()V

    .line 7
    return-void
.end method

.method public static l(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->E0()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic l0()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private final l1()V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 6
    move-result-object v1

    .line 7
    iget-object v2, v0, Landroidx/compose/foundation/text/selection/e3;->n:Landroidx/compose/ui/layout/j0;

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 15
    move-result-object v4

    .line 16
    if-eqz v4, :cond_0

    .line 18
    invoke-virtual {v0, v4}, Landroidx/compose/foundation/text/selection/e3;->P(Landroidx/compose/foundation/text/selection/w0$a;)Landroidx/compose/foundation/text/selection/t0;

    .line 21
    move-result-object v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move-object v4, v3

    .line 24
    :goto_0
    if-eqz v1, :cond_1

    .line 26
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 29
    move-result-object v5

    .line 30
    if-eqz v5, :cond_1

    .line 32
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/selection/e3;->P(Landroidx/compose/foundation/text/selection/w0$a;)Landroidx/compose/foundation/text/selection/t0;

    .line 35
    move-result-object v5

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object v5, v3

    .line 38
    :goto_1
    if-eqz v4, :cond_2

    .line 40
    invoke-interface {v4}, Landroidx/compose/foundation/text/selection/t0;->O()Landroidx/compose/ui/layout/j0;

    .line 43
    move-result-object v6

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    move-object v6, v3

    .line 46
    :goto_2
    if-eqz v5, :cond_3

    .line 48
    invoke-interface {v5}, Landroidx/compose/foundation/text/selection/t0;->O()Landroidx/compose/ui/layout/j0;

    .line 51
    move-result-object v7

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move-object v7, v3

    .line 54
    :goto_3
    if-eqz v1, :cond_b

    .line 56
    if-eqz v2, :cond_b

    .line 58
    invoke-interface {v2}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_b

    .line 64
    if-nez v6, :cond_4

    .line 66
    if-nez v7, :cond_4

    .line 68
    goto :goto_7

    .line 69
    :cond_4
    invoke-static {v2}, Landroidx/compose/foundation/text/selection/i3;->q(Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 72
    move-result-object v8

    .line 73
    const-wide v9, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 78
    const-wide v11, 0x7fffffff7fffffffL

    .line 83
    if-eqz v6, :cond_6

    .line 85
    const/4 v13, 0x1

    .line 86
    invoke-interface {v4, v1, v13}, Landroidx/compose/foundation/text/selection/t0;->h(Landroidx/compose/foundation/text/selection/w0;Z)J

    .line 89
    move-result-wide v13

    .line 90
    and-long v15, v13, v11

    .line 92
    cmp-long v4, v15, v9

    .line 94
    if-nez v4, :cond_5

    .line 96
    goto :goto_4

    .line 97
    :cond_5
    invoke-interface {v2, v6, v13, v14}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 100
    move-result-wide v13

    .line 101
    invoke-static {v13, v14}, Lo0/g;->d(J)Lo0/g;

    .line 104
    move-result-object v4

    .line 105
    invoke-virtual {v4}, Lo0/g;->B()J

    .line 108
    move-result-wide v13

    .line 109
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/e3;->Z()Landroidx/compose/foundation/text/m4;

    .line 112
    move-result-object v6

    .line 113
    sget-object v15, Landroidx/compose/foundation/text/m4;->SelectionStart:Landroidx/compose/foundation/text/m4;

    .line 115
    if-eq v6, v15, :cond_7

    .line 117
    invoke-static {v8, v13, v14}, Landroidx/compose/foundation/text/selection/i3;->g(Lo0/j;J)Z

    .line 120
    move-result v6

    .line 121
    if-eqz v6, :cond_6

    .line 123
    goto :goto_5

    .line 124
    :cond_6
    :goto_4
    move-object v4, v3

    .line 125
    :cond_7
    :goto_5
    invoke-direct {v0, v4}, Landroidx/compose/foundation/text/selection/e3;->e1(Lo0/g;)V

    .line 128
    if-eqz v7, :cond_a

    .line 130
    const/4 v4, 0x0

    .line 131
    invoke-interface {v5, v1, v4}, Landroidx/compose/foundation/text/selection/t0;->h(Landroidx/compose/foundation/text/selection/w0;Z)J

    .line 134
    move-result-wide v4

    .line 135
    and-long/2addr v11, v4

    .line 136
    cmp-long v1, v11, v9

    .line 138
    if-nez v1, :cond_8

    .line 140
    goto :goto_6

    .line 141
    :cond_8
    invoke-interface {v2, v7, v4, v5}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 144
    move-result-wide v1

    .line 145
    invoke-static {v1, v2}, Lo0/g;->d(J)Lo0/g;

    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v1}, Lo0/g;->B()J

    .line 152
    move-result-wide v4

    .line 153
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/e3;->Z()Landroidx/compose/foundation/text/m4;

    .line 156
    move-result-object v2

    .line 157
    sget-object v6, Landroidx/compose/foundation/text/m4;->SelectionEnd:Landroidx/compose/foundation/text/m4;

    .line 159
    if-eq v2, v6, :cond_9

    .line 161
    invoke-static {v8, v4, v5}, Landroidx/compose/foundation/text/selection/i3;->g(Lo0/j;J)Z

    .line 164
    move-result v2

    .line 165
    if-eqz v2, :cond_a

    .line 167
    :cond_9
    move-object v3, v1

    .line 168
    :cond_a
    :goto_6
    invoke-direct {v0, v3}, Landroidx/compose/foundation/text/selection/e3;->R0(Lo0/g;)V

    .line 171
    return-void

    .line 172
    :cond_b
    :goto_7
    invoke-direct {v0, v3}, Landroidx/compose/foundation/text/selection/e3;->e1(Lo0/g;)V

    .line 175
    invoke-direct {v0, v3}, Landroidx/compose/foundation/text/selection/e3;->R0(Lo0/g;)V

    .line 178
    return-void
.end method

.method public static m(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/text/selection/w0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->b1(Landroidx/compose/foundation/text/selection/w0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic n(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->s(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static o(Landroidx/compose/foundation/text/selection/e3;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->V0(Z)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final o0(JJZ)Landroidx/compose/foundation/text/selection/f2;
    .locals 13

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 4
    move-result-object v5

    .line 5
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 7
    invoke-virtual {v0, v5}, Landroidx/compose/foundation/text/selection/b4;->K(Landroidx/compose/ui/layout/j0;)Ljava/util/List;

    .line 10
    move-result-object v10

    .line 11
    invoke-static {}, Landroidx/collection/y0;->j()Landroidx/collection/e2;

    .line 14
    move-result-object v0

    .line 15
    move-object v11, v10

    .line 16
    check-cast v11, Ljava/util/Collection;

    .line 18
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 21
    move-result v1

    .line 22
    const/4 v12, 0x0

    .line 23
    move v2, v12

    .line 24
    :goto_0
    if-ge v2, v1, :cond_0

    .line 26
    invoke-interface {v10, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    move-result-object v3

    .line 30
    check-cast v3, Landroidx/compose/foundation/text/selection/t0;

    .line 32
    invoke-interface {v3}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 35
    move-result-wide v3

    .line 36
    invoke-virtual {v0, v3, v4, v2}, Landroidx/collection/e2;->k0(JI)V

    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance v8, Landroidx/compose/foundation/text/selection/e3$c;

    .line 44
    invoke-direct {v8, v0}, Landroidx/compose/foundation/text/selection/e3$c;-><init>(Landroidx/collection/e2;)V

    .line 47
    const-wide v0, 0x7fffffff7fffffffL

    .line 52
    and-long v0, p3, v0

    .line 54
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 59
    cmp-long v0, v0, v2

    .line 61
    if-nez v0, :cond_1

    .line 63
    const/4 v0, 0x0

    .line 64
    :goto_1
    move-object v7, v0

    .line 65
    goto :goto_2

    .line 66
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 69
    move-result-object v0

    .line 70
    goto :goto_1

    .line 71
    :goto_2
    new-instance v0, Landroidx/compose/foundation/text/selection/g2;

    .line 73
    const/4 v9, 0x0

    .line 74
    move-wide v1, p1

    .line 75
    move-wide/from16 v3, p3

    .line 77
    move/from16 v6, p5

    .line 79
    invoke-direct/range {v0 .. v9}, Landroidx/compose/foundation/text/selection/g2;-><init>(JJLandroidx/compose/ui/layout/j0;ZLandroidx/compose/foundation/text/selection/w0;Ljava/util/Comparator;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 82
    invoke-interface {v11}, Ljava/util/Collection;->size()I

    .line 85
    move-result p1

    .line 86
    :goto_3
    if-ge v12, p1, :cond_2

    .line 88
    invoke-interface {v10, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 91
    move-result-object p2

    .line 92
    check-cast p2, Landroidx/compose/foundation/text/selection/t0;

    .line 94
    invoke-interface {p2, v0}, Landroidx/compose/foundation/text/selection/t0;->m(Landroidx/compose/foundation/text/selection/g2;)V

    .line 97
    add-int/lit8 v12, v12, 0x1

    .line 99
    goto :goto_3

    .line 100
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/g2;->b()Landroidx/compose/foundation/text/selection/f2;

    .line 103
    move-result-object p1

    .line 104
    return-object p1
.end method

.method private final o1()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->g:Landroidx/compose/ui/platform/b5;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_3

    .line 6
    :cond_0
    iget-boolean v1, p0, Landroidx/compose/foundation/text/selection/e3;->z:Z

    .line 8
    if-eqz v1, :cond_4

    .line 10
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->A0()Z

    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_4

    .line 16
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->R()Lo0/j;

    .line 19
    move-result-object v1

    .line 20
    if-nez v1, :cond_1

    .line 22
    goto :goto_3

    .line 23
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->K()Z

    .line 26
    move-result v2

    .line 27
    const/4 v3, 0x0

    .line 28
    if-eqz v2, :cond_2

    .line 30
    new-instance v2, Landroidx/compose/foundation/text/selection/e3$h;

    .line 32
    invoke-direct {v2, p0}, Landroidx/compose/foundation/text/selection/e3$h;-><init>(Ljava/lang/Object;)V

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    move-object v2, v3

    .line 37
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->z0()Z

    .line 40
    move-result v4

    .line 41
    if-eqz v4, :cond_3

    .line 43
    :goto_1
    move-object v5, v3

    .line 44
    goto :goto_2

    .line 45
    :cond_3
    new-instance v3, Landroidx/compose/foundation/text/selection/e3$i;

    .line 47
    invoke-direct {v3, p0}, Landroidx/compose/foundation/text/selection/e3$i;-><init>(Ljava/lang/Object;)V

    .line 50
    goto :goto_1

    .line 51
    :goto_2
    const/16 v7, 0xc

    .line 53
    const/4 v8, 0x0

    .line 54
    const/4 v3, 0x0

    .line 55
    const/4 v4, 0x0

    .line 56
    const/4 v6, 0x0

    .line 57
    invoke-static/range {v0 .. v8}, Landroidx/compose/ui/platform/b5;->e(Landroidx/compose/ui/platform/b5;Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)V

    .line 60
    return-void

    .line 61
    :cond_4
    invoke-interface {v0}, Landroidx/compose/ui/platform/b5;->getStatus()Landroidx/compose/ui/platform/d5;

    .line 64
    move-result-object v1

    .line 65
    sget-object v2, Landroidx/compose/ui/platform/d5;->Shown:Landroidx/compose/ui/platform/d5;

    .line 67
    if-ne v1, v2, :cond_5

    .line 69
    invoke-interface {v0}, Landroidx/compose/ui/platform/b5;->c()V

    .line 72
    :cond_5
    :goto_3
    return-void
.end method

.method private static final p(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/ui/layout/j0;)Lo0/j;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->W()Lo0/j;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 p0, 0x0

    .line 8
    return-object p0

    .line 9
    :cond_0
    iget-object p0, p0, Landroidx/compose/foundation/text/selection/e3;->n:Landroidx/compose/ui/layout/j0;

    .line 11
    if-eqz p0, :cond_1

    .line 13
    invoke-static {v0, p0, p1}, Landroidx/compose/foundation/text/contextmenu/modifier/q;->c(Lo0/j;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;)Lo0/j;

    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_1
    const-string p0, "Required value was null."

    .line 20
    invoke-static {p0}, Landroidx/compose/foundation/internal/g;->j(Ljava/lang/String;)Ljava/lang/Void;

    .line 23
    new-instance p0, Lkotlin/KotlinNothingValueException;

    .line 25
    invoke-direct {p0}, Lkotlin/KotlinNothingValueException;-><init>()V

    .line 28
    throw p0
.end method

.method private final p1()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->e0()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    sget-boolean v0, Landroidx/compose/foundation/k2;->b:Z

    .line 10
    if-eqz v0, :cond_3

    .line 12
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/e3;->z:Z

    .line 14
    if-eqz v0, :cond_2

    .line 16
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->A0()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 22
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->W()Lo0/j;

    .line 25
    move-result-object v0

    .line 26
    if-nez v0, :cond_1

    .line 28
    :goto_0
    return-void

    .line 29
    :cond_1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->h:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 31
    invoke-virtual {v0}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->g()V

    .line 34
    return-void

    .line 35
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->h:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 37
    invoke-virtual {v0}, Landroidx/compose/foundation/text/contextmenu/modifier/u;->c()V

    .line 40
    return-void

    .line 41
    :cond_3
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->o1()V

    .line 44
    return-void
.end method

.method private static final q(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->E0()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private final q0()Z
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->y0()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->A0()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->C0()Z

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method private static final r(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->L0(Landroidx/compose/ui/layout/j0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final s(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/ui/focus/v0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/ui/focus/v0;->c()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->e0()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->E0()V

    .line 16
    :cond_0
    invoke-interface {p1}, Landroidx/compose/ui/focus/v0;->c()Z

    .line 19
    move-result p1

    .line 20
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->U0(Z)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final t(Landroidx/compose/foundation/text/selection/e3;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->V0(Z)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final u(Landroidx/compose/foundation/text/selection/e3;J)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Landroidx/collection/e1;->e(J)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->Z0(Lkotlin/Unit;)V

    .line 18
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->l1()V

    .line 21
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->p1()V

    .line 24
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p0
.end method

.method private static final v(Landroidx/compose/foundation/text/selection/e3;ZLandroidx/compose/ui/layout/j0;Lo0/g;Landroidx/compose/foundation/text/selection/c1;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-interface {p2}, Landroidx/compose/ui/layout/j0;->b()J

    .line 4
    move-result-wide v0

    .line 5
    new-instance v2, Lo0/j;

    .line 7
    const/16 v3, 0x20

    .line 9
    shr-long v3, v0, v3

    .line 11
    long-to-int v3, v3

    .line 12
    int-to-float v3, v3

    .line 13
    const-wide v4, 0xffffffffL

    .line 18
    and-long/2addr v0, v4

    .line 19
    long-to-int v0, v0

    .line 20
    int-to-float v0, v0

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v2, v1, v1, v3, v0}, Lo0/j;-><init>(FFFF)V

    .line 25
    invoke-virtual {p3}, Lo0/g;->B()J

    .line 28
    move-result-wide v0

    .line 29
    invoke-static {v2, v0, v1}, Landroidx/compose/foundation/text/selection/i3;->g(Lo0/j;J)Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 35
    invoke-virtual {p3}, Lo0/g;->B()J

    .line 38
    move-result-wide v0

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-virtual {p3}, Lo0/g;->B()J

    .line 43
    move-result-wide v0

    .line 44
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/input/internal/e7;->a(JLo0/j;)J

    .line 47
    move-result-wide v0

    .line 48
    :goto_0
    invoke-direct {p0, p2, v0, v1}, Landroidx/compose/foundation/text/selection/e3;->L(Landroidx/compose/ui/layout/j0;J)J

    .line 51
    move-result-wide p2

    .line 52
    const-wide v0, 0x7fffffff7fffffffL

    .line 57
    and-long/2addr v0, p2

    .line 58
    const-wide v2, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 63
    cmp-long v0, v0, v2

    .line 65
    if-eqz v0, :cond_1

    .line 67
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->V0(Z)V

    .line 70
    const/4 p1, 0x0

    .line 71
    invoke-direct {p0, p2, p3, p1, p4}, Landroidx/compose/foundation/text/selection/e3;->i1(JZLandroidx/compose/foundation/text/selection/c1;)V

    .line 74
    iget-object p2, p0, Landroidx/compose/foundation/text/selection/e3;->i:Landroidx/compose/ui/focus/k0;

    .line 76
    const/4 p3, 0x0

    .line 77
    const/4 p4, 0x1

    .line 78
    invoke-static {p2, p1, p4, p3}, Landroidx/compose/ui/focus/k0;->j(Landroidx/compose/ui/focus/k0;IILjava/lang/Object;)Z

    .line 81
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->d1(Z)V

    .line 84
    iput-boolean p4, p0, Landroidx/compose/foundation/text/selection/e3;->w:Z

    .line 86
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    return-object p0
.end method

.method private static final w(Landroidx/compose/foundation/text/selection/e3;ZJ)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p2, p3, v0}, Landroidx/compose/foundation/text/selection/e3;->I0(JLandroidx/compose/foundation/text/selection/w0;)Lkotlin/Pair;

    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p2}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 12
    move-result-object p3

    .line 13
    check-cast p3, Landroidx/compose/foundation/text/selection/w0;

    .line 15
    invoke-virtual {p2}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 18
    move-result-object p2

    .line 19
    check-cast p2, Landroidx/collection/e1;

    .line 21
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 31
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 33
    invoke-virtual {v0, p2}, Landroidx/compose/foundation/text/selection/b4;->J(Landroidx/collection/e1;)V

    .line 36
    iget-object p2, p0, Landroidx/compose/foundation/text/selection/e3;->d:Lkotlin/jvm/functions/Function1;

    .line 38
    invoke-interface {p2, p3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->V0(Z)V

    .line 44
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->i:Landroidx/compose/ui/focus/k0;

    .line 46
    const/4 p2, 0x1

    .line 47
    const/4 p3, 0x0

    .line 48
    const/4 v0, 0x0

    .line 49
    invoke-static {p1, v0, p2, p3}, Landroidx/compose/ui/focus/k0;->j(Landroidx/compose/ui/focus/k0;IILjava/lang/Object;)Z

    .line 52
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/selection/e3;->d1(Z)V

    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    return-object p0
.end method

.method public static synthetic w0()V
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method private static final x(Landroidx/compose/foundation/text/selection/e3;ZLandroidx/compose/ui/layout/j0;Lo0/g;Lo0/g;ZLandroidx/compose/foundation/text/selection/c1;)Z
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p3}, Lo0/g;->B()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-direct {p0, p2, v0, v1}, Landroidx/compose/foundation/text/selection/e3;->L(Landroidx/compose/ui/layout/j0;J)J

    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p4}, Lo0/g;->B()J

    .line 12
    move-result-wide p3

    .line 13
    invoke-direct {p0, p2, p3, p4}, Landroidx/compose/foundation/text/selection/e3;->L(Landroidx/compose/ui/layout/j0;J)J

    .line 16
    move-result-wide v4

    .line 17
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->V0(Z)V

    .line 20
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 23
    move-result-object v3

    .line 24
    move-object v2, p0

    .line 25
    move v6, p5

    .line 26
    move-object v7, p6

    .line 27
    invoke-virtual/range {v2 .. v7}, Landroidx/compose/foundation/text/selection/e3;->n1(Lo0/g;JZLandroidx/compose/foundation/text/selection/c1;)Z

    .line 30
    move-result p0

    .line 31
    return p0
.end method

.method private static final y(Landroidx/compose/foundation/text/selection/e3;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/selection/e3;->d1(Z)V

    .line 5
    const/4 v0, 0x0

    .line 6
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/selection/e3;->Q0(Landroidx/compose/foundation/text/m4;)V

    .line 9
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/selection/e3;->N0(Lo0/g;)V

    .line 12
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/e3;->w:Z

    .line 14
    if-eqz v0, :cond_0

    .line 16
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->B0()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->j1()V

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Landroidx/compose/foundation/text/selection/e3;->w:Z

    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    return-object p0
.end method

.method private final y0()Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->Z()Landroidx/compose/foundation/text/m4;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method private static final z(Landroidx/compose/foundation/text/selection/e3;J)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Landroidx/collection/e1;->e(J)Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->E0()V

    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/text/selection/e3;->b1(Landroidx/compose/foundation/text/selection/w0;)V

    .line 20
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method


# virtual methods
.method public final A0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final B0()Z
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    goto :goto_2

    .line 9
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 16
    move-result-object v3

    .line 17
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_1

    .line 23
    goto :goto_2

    .line 24
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 31
    move-result-wide v2

    .line 32
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 39
    move-result-wide v4

    .line 40
    cmp-long v0, v2, v4

    .line 42
    if-nez v0, :cond_2

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 47
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v0, v2}, Landroidx/compose/foundation/text/selection/b4;->K(Landroidx/compose/ui/layout/j0;)Ljava/util/List;

    .line 54
    move-result-object v0

    .line 55
    move-object v2, v0

    .line 56
    check-cast v2, Ljava/util/Collection;

    .line 58
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 61
    move-result v2

    .line 62
    move v3, v1

    .line 63
    :goto_0
    if-ge v3, v2, :cond_4

    .line 65
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 68
    move-result-object v4

    .line 69
    check-cast v4, Landroidx/compose/foundation/text/selection/t0;

    .line 71
    iget-object v5, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 73
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 76
    move-result-object v5

    .line 77
    invoke-interface {v4}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 80
    move-result-wide v6

    .line 81
    invoke-virtual {v5, v6, v7}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Landroidx/compose/foundation/text/selection/w0;

    .line 87
    if-eqz v4, :cond_3

    .line 89
    invoke-virtual {v4}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 92
    move-result-object v5

    .line 93
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 96
    move-result v5

    .line 97
    invoke-virtual {v4}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v4}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 104
    move-result v4

    .line 105
    if-eq v5, v4, :cond_3

    .line 107
    :goto_1
    const/4 v0, 0x1

    .line 108
    return v0

    .line 109
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 111
    goto :goto_0

    .line 112
    :cond_4
    :goto_2
    return v1
.end method

.method public final C0()Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public final E0()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 3
    invoke-static {}, Landroidx/collection/f1;->c()Landroidx/collection/e1;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/selection/b4;->J(Landroidx/collection/e1;)V

    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/text/selection/e3;->d1(Z)V

    .line 14
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->d:Lkotlin/jvm/functions/Function1;

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->A0()Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 32
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->e:Lq0/a;

    .line 34
    if-eqz v0, :cond_0

    .line 36
    sget-object v1, Lq0/b;->b:Lq0/b$a;

    .line 38
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    sget-object v1, Lq0/d;->a:Lq0/d;

    .line 43
    invoke-virtual {v1}, Lq0/d;->j()I

    .line 46
    move-result v1

    .line 47
    invoke-interface {v0, v1}, Lq0/a;->a(I)V

    .line 50
    :cond_0
    return-void
.end method

.method public final G0()Landroidx/compose/ui/layout/j0;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->n:Landroidx/compose/ui/layout/j0;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 11
    const-string v1, "unattached coordinates"

    .line 13
    invoke-static {v1}, Landroidx/compose/foundation/internal/g;->g(Ljava/lang/String;)V

    .line 16
    :cond_0
    return-object v0

    .line 17
    :cond_1
    const-string v0, "null coordinates"

    .line 19
    invoke-static {v0}, Landroidx/compose/foundation/internal/f;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 22
    move-result-object v0

    .line 23
    throw v0
.end method

.method public final H0()V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/selection/b4;->K(Landroidx/compose/ui/layout/j0;)Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    goto :goto_2

    .line 18
    :cond_0
    invoke-static {}, Landroidx/collection/f1;->j()Landroidx/collection/h2;

    .line 21
    move-result-object v1

    .line 22
    move-object v2, v0

    .line 23
    check-cast v2, Ljava/util/Collection;

    .line 25
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 28
    move-result v2

    .line 29
    const/4 v3, 0x0

    .line 30
    const/4 v4, 0x0

    .line 31
    move v5, v3

    .line 32
    move-object v6, v4

    .line 33
    move-object v7, v6

    .line 34
    :goto_0
    if-ge v5, v2, :cond_3

    .line 36
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    move-result-object v8

    .line 40
    check-cast v8, Landroidx/compose/foundation/text/selection/t0;

    .line 42
    invoke-interface {v8}, Landroidx/compose/foundation/text/selection/t0;->l()Landroidx/compose/foundation/text/selection/w0;

    .line 45
    move-result-object v9

    .line 46
    if-nez v9, :cond_1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    if-nez v6, :cond_2

    .line 51
    move-object v6, v9

    .line 52
    :cond_2
    invoke-interface {v8}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 55
    move-result-wide v7

    .line 56
    invoke-virtual {v1, v7, v8, v9}, Landroidx/collection/h2;->c0(JLjava/lang/Object;)Ljava/lang/Object;

    .line 59
    move-object v7, v9

    .line 60
    :goto_1
    add-int/lit8 v5, v5, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_3
    invoke-virtual {v1}, Landroidx/collection/e1;->x()Z

    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_4

    .line 69
    :goto_2
    return-void

    .line 70
    :cond_4
    if-ne v6, v7, :cond_5

    .line 72
    goto :goto_3

    .line 73
    :cond_5
    new-instance v0, Landroidx/compose/foundation/text/selection/w0;

    .line 75
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 78
    invoke-virtual {v6}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 81
    move-result-object v2

    .line 82
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 85
    invoke-virtual {v7}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 88
    move-result-object v5

    .line 89
    invoke-direct {v0, v2, v5, v3}, Landroidx/compose/foundation/text/selection/w0;-><init>(Landroidx/compose/foundation/text/selection/w0$a;Landroidx/compose/foundation/text/selection/w0$a;Z)V

    .line 92
    move-object v6, v0

    .line 93
    :goto_3
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 95
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/selection/b4;->J(Landroidx/collection/e1;)V

    .line 98
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->d:Lkotlin/jvm/functions/Function1;

    .line 100
    invoke-interface {v0, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    iput-object v4, p0, Landroidx/compose/foundation/text/selection/e3;->v:Landroidx/compose/foundation/text/selection/f2;

    .line 105
    return-void
.end method

.method public final I0(JLandroidx/compose/foundation/text/selection/w0;)Lkotlin/Pair;
    .locals 10
    .param p3    # Landroidx/compose/foundation/text/selection/w0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Landroidx/compose/foundation/text/selection/w0;",
            ")",
            "Lkotlin/Pair<",
            "Landroidx/compose/foundation/text/selection/w0;",
            "Landroidx/collection/e1<",
            "Landroidx/compose/foundation/text/selection/w0;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/collection/f1;->j()Landroidx/collection/h2;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 7
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, Landroidx/compose/foundation/text/selection/b4;->K(Landroidx/compose/ui/layout/j0;)Ljava/util/List;

    .line 14
    move-result-object v1

    .line 15
    move-object v2, v1

    .line 16
    check-cast v2, Ljava/util/Collection;

    .line 18
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    move-object v5, v3

    .line 25
    :goto_0
    if-ge v4, v2, :cond_3

    .line 27
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v6

    .line 31
    check-cast v6, Landroidx/compose/foundation/text/selection/t0;

    .line 33
    invoke-interface {v6}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 36
    move-result-wide v7

    .line 37
    cmp-long v7, v7, p1

    .line 39
    if-nez v7, :cond_0

    .line 41
    invoke-interface {v6}, Landroidx/compose/foundation/text/selection/t0;->l()Landroidx/compose/foundation/text/selection/w0;

    .line 44
    move-result-object v7

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    move-object v7, v3

    .line 47
    :goto_1
    if-eqz v7, :cond_1

    .line 49
    invoke-interface {v6}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 52
    move-result-wide v8

    .line 53
    invoke-virtual {v0, v8, v9, v7}, Landroidx/collection/h2;->j0(JLjava/lang/Object;)V

    .line 56
    :cond_1
    if-eqz v5, :cond_2

    .line 58
    invoke-virtual {v5, v7}, Landroidx/compose/foundation/text/selection/w0;->i(Landroidx/compose/foundation/text/selection/w0;)Landroidx/compose/foundation/text/selection/w0;

    .line 61
    move-result-object v5

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    move-object v5, v7

    .line 64
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->A0()Z

    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_4

    .line 73
    invoke-static {v5, p3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    move-result p1

    .line 77
    if-nez p1, :cond_4

    .line 79
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->e:Lq0/a;

    .line 81
    if-eqz p1, :cond_4

    .line 83
    sget-object p2, Lq0/b;->b:Lq0/b$a;

    .line 85
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    sget-object p2, Lq0/d;->a:Lq0/d;

    .line 90
    invoke-virtual {p2}, Lq0/d;->j()I

    .line 93
    move-result p2

    .line 94
    invoke-interface {p1, p2}, Lq0/a;->a(I)V

    .line 97
    :cond_4
    new-instance p1, Lkotlin/Pair;

    .line 99
    invoke-direct {p1, v5, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 102
    return-object p1
.end method

.method public final J0(J)V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->n:Landroidx/compose/ui/layout/j0;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_4

    .line 6
    :cond_0
    invoke-interface {v0}, Landroidx/compose/ui/layout/j0;->z()Z

    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_1

    .line 12
    goto :goto_4

    .line 13
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 15
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/b4;->z()Ljava/util/List;

    .line 18
    move-result-object v1

    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, Ljava/util/Collection;

    .line 22
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 25
    move-result v2

    .line 26
    const/4 v3, 0x0

    .line 27
    move v4, v3

    .line 28
    :goto_0
    const/4 v5, 0x1

    .line 29
    if-ge v4, v2, :cond_6

    .line 31
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    move-result-object v6

    .line 35
    check-cast v6, Landroidx/compose/foundation/text/selection/t0;

    .line 37
    iget-object v7, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 39
    invoke-virtual {v7}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 42
    move-result-object v7

    .line 43
    invoke-interface {v6}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 46
    move-result-wide v8

    .line 47
    invoke-virtual {v7, v8, v9}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 50
    move-result-object v7

    .line 51
    check-cast v7, Landroidx/compose/foundation/text/selection/w0;

    .line 53
    if-nez v7, :cond_2

    .line 55
    :goto_1
    move v6, v3

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    invoke-interface {v6}, Landroidx/compose/foundation/text/selection/t0;->O()Landroidx/compose/ui/layout/j0;

    .line 60
    move-result-object v8

    .line 61
    if-nez v8, :cond_3

    .line 63
    goto :goto_1

    .line 64
    :cond_3
    invoke-interface {v8, v0, p1, p2}, Landroidx/compose/ui/layout/j0;->w0(Landroidx/compose/ui/layout/j0;J)J

    .line 67
    move-result-wide v8

    .line 68
    invoke-interface {v6}, Landroidx/compose/foundation/text/selection/t0;->g()Landroidx/compose/ui/text/m4;

    .line 71
    move-result-object v6

    .line 72
    if-nez v6, :cond_4

    .line 74
    goto :goto_1

    .line 75
    :cond_4
    invoke-virtual {v7}, Landroidx/compose/foundation/text/selection/w0;->j()J

    .line 78
    move-result-wide v10

    .line 79
    invoke-static {v10, v11}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 82
    move-result-object v7

    .line 83
    invoke-static {v6, v8, v9, v7}, Landroidx/compose/foundation/text/q8;->c(Landroidx/compose/ui/text/m4;JLandroidx/compose/ui/text/t4;)Z

    .line 86
    move-result v6

    .line 87
    :goto_2
    if-eqz v6, :cond_5

    .line 89
    move v3, v5

    .line 90
    goto :goto_3

    .line 91
    :cond_5
    add-int/lit8 v4, v4, 0x1

    .line 93
    goto :goto_0

    .line 94
    :cond_6
    :goto_3
    if-nez v3, :cond_7

    .line 96
    sget-object v0, Landroidx/compose/foundation/text/selection/c1;->a:Landroidx/compose/foundation/text/selection/c1$a;

    .line 98
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/c1$a;->o()Landroidx/compose/foundation/text/selection/c1;

    .line 101
    move-result-object v0

    .line 102
    invoke-direct {p0, p1, p2, v5, v0}, Landroidx/compose/foundation/text/selection/e3;->i1(JZLandroidx/compose/foundation/text/selection/c1;)V

    .line 105
    :cond_7
    :goto_4
    return-void
.end method

.method public final K()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->f:Lkotlin/jvm/functions/Function1;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->B0()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public final L0(Landroidx/compose/ui/layout/j0;)V
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->n:Landroidx/compose/ui/layout/j0;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->e0()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    invoke-static {p1}, Landroidx/compose/ui/layout/k0;->i(Landroidx/compose/ui/layout/j0;)J

    .line 20
    move-result-wide v0

    .line 21
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 24
    move-result-object p1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 p1, 0x0

    .line 27
    :goto_0
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->m:Lo0/g;

    .line 29
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 35
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->m:Lo0/g;

    .line 37
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->l1()V

    .line 40
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->p1()V

    .line 43
    :cond_1
    return-void
.end method

.method public final M()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->m0()Landroidx/compose/ui/text/f;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 10
    move-result v1

    .line 11
    if-lez v1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    if-eqz v0, :cond_1

    .line 17
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/e3;->f:Lkotlin/jvm/functions/Function1;

    .line 19
    if-eqz v1, :cond_1

    .line 21
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    :cond_1
    return-void
.end method

.method public final M0(Lkotlinx/coroutines/r0;)V
    .locals 0
    .param p1    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->x:Lkotlinx/coroutines/r0;

    .line 3
    return-void
.end method

.method public final O(Lkotlin/jvm/functions/Function4;)V
    .locals 12
    .param p1    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Landroidx/compose/ui/text/f;",
            "-",
            "Landroidx/compose/ui/text/t4;",
            "-",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/selection/b4;->K(Landroidx/compose/ui/layout/j0;)Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 18
    move-result-object v1

    .line 19
    :cond_0
    invoke-interface {v1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 22
    move-result v2

    .line 23
    const/4 v3, -0x1

    .line 24
    if-eqz v2, :cond_1

    .line 26
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Landroidx/compose/foundation/text/selection/t0;

    .line 32
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 34
    invoke-virtual {v4}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 37
    move-result-object v4

    .line 38
    invoke-interface {v2}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 41
    move-result-wide v5

    .line 42
    invoke-virtual {v4, v5, v6}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Landroidx/compose/foundation/text/selection/w0;

    .line 48
    if-eqz v2, :cond_0

    .line 50
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 53
    move-result-object v4

    .line 54
    invoke-virtual {v4}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 57
    move-result v4

    .line 58
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 65
    move-result v2

    .line 66
    if-eq v4, v2, :cond_0

    .line 68
    invoke-interface {v1}, Ljava/util/ListIterator;->nextIndex()I

    .line 71
    move-result v1

    .line 72
    goto :goto_0

    .line 73
    :cond_1
    move v1, v3

    .line 74
    :goto_0
    if-ne v1, v3, :cond_2

    .line 76
    goto :goto_3

    .line 77
    :cond_2
    move-object v2, v0

    .line 78
    check-cast v2, Ljava/util/Collection;

    .line 80
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 83
    move-result v2

    .line 84
    const/4 v3, 0x0

    .line 85
    move v4, v3

    .line 86
    :goto_1
    if-ge v4, v2, :cond_5

    .line 88
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 91
    move-result-object v5

    .line 92
    check-cast v5, Landroidx/compose/foundation/text/selection/t0;

    .line 94
    iget-object v6, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 96
    invoke-virtual {v6}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 99
    move-result-object v6

    .line 100
    invoke-interface {v5}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 103
    move-result-wide v7

    .line 104
    invoke-virtual {v6, v7, v8}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 107
    move-result-object v6

    .line 108
    check-cast v6, Landroidx/compose/foundation/text/selection/w0;

    .line 110
    if-eqz v6, :cond_4

    .line 112
    invoke-interface {v5}, Landroidx/compose/foundation/text/selection/t0;->b()Landroidx/compose/ui/text/f;

    .line 115
    move-result-object v7

    .line 116
    invoke-virtual {v6}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 119
    move-result-object v8

    .line 120
    invoke-virtual {v8}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 123
    move-result v8

    .line 124
    invoke-virtual {v6}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 127
    move-result-object v6

    .line 128
    invoke-virtual {v6}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 131
    move-result v6

    .line 132
    invoke-static {v8, v6}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 135
    move-result-wide v8

    .line 136
    if-lt v4, v1, :cond_3

    .line 138
    const/4 v6, 0x1

    .line 139
    goto :goto_2

    .line 140
    :cond_3
    move v6, v3

    .line 141
    :goto_2
    invoke-interface {v5}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 144
    move-result-wide v10

    .line 145
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 148
    move-result-object v5

    .line 149
    invoke-static {v8, v9}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 152
    move-result-object v8

    .line 153
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 156
    move-result-object v6

    .line 157
    invoke-interface {p1, v5, v7, v8, v6}, Lkotlin/jvm/functions/Function4;->H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    move-result-object v5

    .line 161
    check-cast v5, Ljava/lang/Boolean;

    .line 163
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 166
    move-result v5

    .line 167
    if-nez v5, :cond_4

    .line 169
    goto :goto_3

    .line 170
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 172
    goto :goto_1

    .line 173
    :cond_5
    :goto_3
    return-void
.end method

.method public final P(Landroidx/compose/foundation/text/selection/w0$a;)Landroidx/compose/foundation/text/selection/t0;
    .locals 3
    .param p1    # Landroidx/compose/foundation/text/selection/w0$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/b4;->y()Landroidx/collection/e1;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/w0$a;->h()J

    .line 10
    move-result-wide v1

    .line 11
    invoke-virtual {v0, v1, v2}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroidx/compose/foundation/text/selection/t0;

    .line 17
    return-object p1
.end method

.method public final Q()Landroidx/compose/ui/layout/j0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->n:Landroidx/compose/ui/layout/j0;

    .line 3
    return-object v0
.end method

.method public final S()Landroidx/compose/ui/g0;
    .locals 10
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 3
    new-instance v1, Landroidx/compose/foundation/text/selection/e3$a;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Landroidx/compose/foundation/text/selection/e3$a;-><init>(Landroidx/compose/foundation/text/selection/e3;Lkotlin/coroutines/Continuation;)V

    .line 9
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/contextmenu/modifier/k;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;

    .line 12
    move-result-object v3

    .line 13
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/e3;->h:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 15
    new-instance v5, Landroidx/compose/foundation/text/selection/e3$b;

    .line 17
    invoke-direct {v5, p0, v2}, Landroidx/compose/foundation/text/selection/e3$b;-><init>(Landroidx/compose/foundation/text/selection/e3;Lkotlin/coroutines/Continuation;)V

    .line 20
    new-instance v7, Landroidx/compose/foundation/text/selection/y2;

    .line 22
    invoke-direct {v7, p0}, Landroidx/compose/foundation/text/selection/y2;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 25
    const/4 v8, 0x4

    .line 26
    const/4 v9, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    invoke-static/range {v3 .. v9}, Landroidx/compose/foundation/text/contextmenu/modifier/q;->b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/contextmenu/modifier/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public final S0(Landroidx/compose/ui/focus/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/focus/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->i:Landroidx/compose/ui/focus/k0;

    .line 3
    return-void
.end method

.method public final T()Lkotlin/Pair;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/Pair<",
            "Landroidx/compose/ui/text/f;",
            "Landroidx/compose/ui/text/t4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    iget-object v1, v0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 12
    invoke-virtual {v1}, Landroidx/compose/foundation/text/selection/b4;->z()Ljava/util/List;

    .line 15
    move-result-object v1

    .line 16
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    :cond_0
    move-object/from16 v16, v2

    .line 24
    goto/16 :goto_7

    .line 26
    :cond_1
    new-instance v1, Landroidx/compose/ui/text/f$b;

    .line 28
    const/4 v3, 0x0

    .line 29
    const/4 v4, 0x1

    .line 30
    invoke-direct {v1, v3, v4, v2}, Landroidx/compose/ui/text/f$b;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 33
    iget-object v5, v0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 35
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 38
    move-result-object v6

    .line 39
    invoke-virtual {v5, v6}, Landroidx/compose/foundation/text/selection/b4;->K(Landroidx/compose/ui/layout/j0;)Ljava/util/List;

    .line 42
    move-result-object v5

    .line 43
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 46
    move-result v6

    .line 47
    invoke-interface {v5, v6}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 50
    move-result-object v6

    .line 51
    :cond_2
    invoke-interface {v6}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 54
    move-result v7

    .line 55
    const/4 v8, -0x1

    .line 56
    if-eqz v7, :cond_3

    .line 58
    invoke-interface {v6}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 61
    move-result-object v7

    .line 62
    check-cast v7, Landroidx/compose/foundation/text/selection/t0;

    .line 64
    iget-object v9, v0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 66
    invoke-virtual {v9}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 69
    move-result-object v9

    .line 70
    invoke-interface {v7}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 73
    move-result-wide v10

    .line 74
    invoke-virtual {v9, v10, v11}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 77
    move-result-object v7

    .line 78
    check-cast v7, Landroidx/compose/foundation/text/selection/w0;

    .line 80
    if-eqz v7, :cond_2

    .line 82
    invoke-virtual {v7}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 85
    move-result-object v9

    .line 86
    invoke-virtual {v9}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 89
    move-result v9

    .line 90
    invoke-virtual {v7}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 93
    move-result-object v7

    .line 94
    invoke-virtual {v7}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 97
    move-result v7

    .line 98
    if-eq v9, v7, :cond_2

    .line 100
    invoke-interface {v6}, Ljava/util/ListIterator;->nextIndex()I

    .line 103
    move-result v6

    .line 104
    goto :goto_0

    .line 105
    :cond_3
    move v6, v8

    .line 106
    :goto_0
    if-eq v6, v8, :cond_9

    .line 108
    move-object v7, v5

    .line 109
    check-cast v7, Ljava/util/Collection;

    .line 111
    invoke-interface {v7}, Ljava/util/Collection;->size()I

    .line 114
    move-result v7

    .line 115
    move v9, v3

    .line 116
    move v10, v8

    .line 117
    move v11, v10

    .line 118
    :goto_1
    if-ge v9, v7, :cond_8

    .line 120
    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 123
    move-result-object v12

    .line 124
    check-cast v12, Landroidx/compose/foundation/text/selection/t0;

    .line 126
    iget-object v13, v0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 128
    invoke-virtual {v13}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 131
    move-result-object v13

    .line 132
    invoke-interface {v12}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 135
    move-result-wide v14

    .line 136
    invoke-virtual {v13, v14, v15}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 139
    move-result-object v13

    .line 140
    check-cast v13, Landroidx/compose/foundation/text/selection/w0;

    .line 142
    if-eqz v13, :cond_7

    .line 144
    invoke-interface {v12}, Landroidx/compose/foundation/text/selection/t0;->b()Landroidx/compose/ui/text/f;

    .line 147
    move-result-object v12

    .line 148
    invoke-virtual {v13}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 151
    move-result-object v14

    .line 152
    invoke-virtual {v14}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 155
    move-result v14

    .line 156
    invoke-virtual {v13}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 159
    move-result-object v13

    .line 160
    invoke-virtual {v13}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 163
    move-result v13

    .line 164
    invoke-static {v14, v13}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 167
    move-result-wide v13

    .line 168
    if-lt v9, v6, :cond_4

    .line 170
    move v15, v4

    .line 171
    goto :goto_2

    .line 172
    :cond_4
    move v15, v3

    .line 173
    :goto_2
    if-ne v10, v8, :cond_5

    .line 175
    invoke-static {v13, v14}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 178
    move-result v10

    .line 179
    move-object/from16 v16, v2

    .line 181
    invoke-static {v13, v14}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 184
    move-result v2

    .line 185
    invoke-virtual {v1, v12, v3, v2}, Landroidx/compose/ui/text/f$b;->o(Landroidx/compose/ui/text/f;II)V

    .line 188
    goto :goto_3

    .line 189
    :cond_5
    move-object/from16 v16, v2

    .line 191
    :goto_3
    invoke-static {v13, v14}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 194
    move-result v2

    .line 195
    invoke-static {v13, v14}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 198
    move-result v3

    .line 199
    invoke-virtual {v1, v12, v2, v3}, Landroidx/compose/ui/text/f$b;->o(Landroidx/compose/ui/text/f;II)V

    .line 202
    if-nez v15, :cond_6

    .line 204
    const/16 v2, 0xa

    .line 206
    invoke-virtual {v1, v2}, Landroidx/compose/ui/text/f$b;->j(C)Landroidx/compose/ui/text/f$b;

    .line 209
    goto :goto_4

    .line 210
    :cond_6
    invoke-virtual {v1}, Landroidx/compose/ui/text/f$b;->r()I

    .line 213
    move-result v11

    .line 214
    invoke-static {v13, v14}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 217
    move-result v2

    .line 218
    invoke-virtual {v12}, Landroidx/compose/ui/text/f;->length()I

    .line 221
    move-result v3

    .line 222
    invoke-virtual {v1, v12, v2, v3}, Landroidx/compose/ui/text/f$b;->o(Landroidx/compose/ui/text/f;II)V

    .line 225
    goto :goto_4

    .line 226
    :cond_7
    move-object/from16 v16, v2

    .line 228
    :goto_4
    add-int/lit8 v9, v9, 0x1

    .line 230
    move-object/from16 v2, v16

    .line 232
    const/4 v3, 0x0

    .line 233
    goto :goto_1

    .line 234
    :cond_8
    :goto_5
    move-object/from16 v16, v2

    .line 236
    goto :goto_6

    .line 237
    :cond_9
    move v10, v8

    .line 238
    move v11, v10

    .line 239
    goto :goto_5

    .line 240
    :goto_6
    invoke-virtual {v1}, Landroidx/compose/ui/text/f$b;->C()Landroidx/compose/ui/text/f;

    .line 243
    move-result-object v1

    .line 244
    if-eq v10, v8, :cond_b

    .line 246
    if-ne v11, v8, :cond_a

    .line 248
    goto :goto_7

    .line 249
    :cond_a
    new-instance v2, Lkotlin/Pair;

    .line 251
    invoke-static {v10, v11}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 254
    move-result-wide v3

    .line 255
    invoke-static {v3, v4}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 258
    move-result-object v3

    .line 259
    invoke-direct {v2, v1, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 262
    return-object v2

    .line 263
    :cond_b
    :goto_7
    return-object v16
.end method

.method public final T0(Lq0/a;)V
    .locals 0
    .param p1    # Lq0/a;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->e:Lq0/a;

    .line 3
    return-void
.end method

.method public final U()Lkotlinx/coroutines/r0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->x:Lkotlinx/coroutines/r0;

    .line 3
    return-object v0
.end method

.method public final U0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->j:Landroidx/compose/runtime/e5;

    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 10
    return-void
.end method

.method public final V()Lo0/g;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->u:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/g;

    .line 9
    return-object v0
.end method

.method public final V0(Z)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    if-eq v0, p1, :cond_0

    .line 15
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->c:Landroidx/compose/runtime/e5;

    .line 17
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    move-result-object p1

    .line 21
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 24
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->p1()V

    .line 27
    :cond_0
    return-void
.end method

.method public final W0(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/ui/text/f;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->f:Lkotlin/jvm/functions/Function1;

    .line 3
    return-void
.end method

.method public final X()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->p:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/g;

    .line 9
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final X0(Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/foundation/text/selection/w0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/u2;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/selection/u2;-><init>(Landroidx/compose/foundation/text/selection/e3;Lkotlin/jvm/functions/Function1;)V

    .line 6
    iput-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->d:Lkotlin/jvm/functions/Function1;

    .line 8
    return-void
.end method

.method public final Y()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->q:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/g;

    .line 9
    invoke-virtual {v0}, Lo0/g;->B()J

    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method

.method public final Y0(Landroidx/compose/foundation/text/selection/b0;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/selection/b0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->y:Landroidx/compose/foundation/text/selection/b0;

    .line 3
    return-void
.end method

.method public final Z()Landroidx/compose/foundation/text/m4;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->t:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/m4;

    .line 9
    return-object v0
.end method

.method public final a0()F
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/selection/e3;->P(Landroidx/compose/foundation/text/selection/w0$a;)Landroidx/compose/foundation/text/selection/t0;

    .line 16
    move-result-object v2

    .line 17
    if-nez v2, :cond_1

    .line 19
    return v1

    .line 20
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 27
    move-result v0

    .line 28
    invoke-interface {v2, v0}, Landroidx/compose/foundation/text/selection/t0;->a(I)F

    .line 31
    move-result v0

    .line 32
    return v0
.end method

.method public final a1(Landroidx/compose/foundation/text/selection/f2;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/selection/f2;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->v:Landroidx/compose/foundation/text/selection/f2;

    .line 3
    return-void
.end method

.method public final b0()Lo0/g;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->s:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/g;

    .line 9
    return-object v0
.end method

.method public final b1(Landroidx/compose/foundation/text/selection/w0;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/text/selection/w0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->b:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    if-eqz p1, :cond_0

    .line 8
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->l1()V

    .line 11
    :cond_0
    return-void
.end method

.method public final c0()Landroidx/compose/ui/focus/k0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->i:Landroidx/compose/ui/focus/k0;

    .line 3
    return-object v0
.end method

.method public final c1(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/selection/e3;->k:Z

    .line 3
    return-void
.end method

.method public final d0()Lq0/a;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->e:Lq0/a;

    .line 3
    return-object v0
.end method

.method public final d1(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/foundation/text/selection/e3;->z:Z

    .line 3
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->p1()V

    .line 6
    return-void
.end method

.method public final e0()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->j:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Boolean;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public final f0()Landroidx/compose/ui/g0;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 3
    new-instance v1, Landroidx/compose/foundation/text/selection/p2;

    .line 5
    invoke-direct {v1, p0}, Landroidx/compose/foundation/text/selection/p2;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 8
    invoke-direct {p0, v0, v1}, Landroidx/compose/foundation/text/selection/e3;->D0(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Landroidx/compose/foundation/text/selection/v2;

    .line 14
    invoke-direct {v2, p0}, Landroidx/compose/foundation/text/selection/v2;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 17
    invoke-static {v1, v2}, Landroidx/compose/ui/layout/x1;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/e3;->i:Landroidx/compose/ui/focus/k0;

    .line 23
    invoke-static {v1, v2}, Landroidx/compose/ui/focus/o0;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/focus/k0;)Landroidx/compose/ui/g0;

    .line 26
    move-result-object v1

    .line 27
    new-instance v2, Landroidx/compose/foundation/text/selection/w2;

    .line 29
    invoke-direct {v2, p0}, Landroidx/compose/foundation/text/selection/w2;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 32
    invoke-static {v1, v2}, Landroidx/compose/ui/focus/f;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 35
    move-result-object v1

    .line 36
    const/4 v2, 0x3

    .line 37
    const/4 v3, 0x0

    .line 38
    const/4 v4, 0x0

    .line 39
    invoke-static {v1, v3, v4, v2, v4}, Landroidx/compose/foundation/b3;->c(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 42
    move-result-object v1

    .line 43
    new-instance v2, Landroidx/compose/foundation/text/selection/x2;

    .line 45
    invoke-direct {v2, p0}, Landroidx/compose/foundation/text/selection/x2;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 48
    invoke-static {v1, v2}, Landroidx/compose/foundation/text/selection/y1;->r(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 51
    move-result-object v1

    .line 52
    new-instance v2, Landroidx/compose/foundation/text/selection/e3$e;

    .line 54
    invoke-direct {v2, p0}, Landroidx/compose/foundation/text/selection/e3$e;-><init>(Landroidx/compose/foundation/text/selection/e3;)V

    .line 57
    invoke-static {v1, v2}, Landroidx/compose/ui/input/key/g;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 60
    move-result-object v1

    .line 61
    invoke-direct {p0}, Landroidx/compose/foundation/text/selection/e3;->q0()Z

    .line 64
    move-result v2

    .line 65
    if-eqz v2, :cond_0

    .line 67
    invoke-static {v0, p0}, Landroidx/compose/foundation/text/selection/u3;->v(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/e3;)Landroidx/compose/ui/g0;

    .line 70
    move-result-object v0

    .line 71
    :cond_0
    invoke-interface {v1, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 74
    move-result-object v0

    .line 75
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/selection/e3;->J(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 78
    move-result-object v0

    .line 79
    return-object v0
.end method

.method public final f1(Landroidx/compose/ui/platform/b5;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/platform/b5;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->g:Landroidx/compose/ui/platform/b5;

    .line 3
    return-void
.end method

.method public final g0()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/text/f;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->f:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final g1(Landroidx/compose/foundation/text/contextmenu/modifier/u;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/text/contextmenu/modifier/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3;->h:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 3
    return-void
.end method

.method public final h0()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/foundation/text/selection/w0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->d:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final h1()Z
    .locals 5
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->A0()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/b4;->z()Ljava/util/List;

    .line 13
    move-result-object v0

    .line 14
    move-object v2, v0

    .line 15
    check-cast v2, Ljava/util/Collection;

    .line 17
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 20
    move-result v2

    .line 21
    move v3, v1

    .line 22
    :goto_0
    if-ge v3, v2, :cond_1

    .line 24
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Landroidx/compose/foundation/text/selection/t0;

    .line 30
    invoke-interface {v4}, Landroidx/compose/foundation/text/selection/t0;->b()Landroidx/compose/ui/text/f;

    .line 33
    move-result-object v4

    .line 34
    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    .line 37
    move-result v4

    .line 38
    if-lez v4, :cond_0

    .line 40
    const/4 v0, 0x1

    .line 41
    return v0

    .line 42
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    return v1
.end method

.method public final i0()Landroidx/compose/foundation/text/selection/b0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->y:Landroidx/compose/foundation/text/selection/b0;

    .line 3
    return-object v0
.end method

.method public final k0()Landroidx/compose/foundation/text/selection/f2;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->v:Landroidx/compose/foundation/text/selection/f2;

    .line 3
    return-object v0
.end method

.method public final m0()Landroidx/compose/ui/text/f;
    .locals 12
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_6

    .line 8
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/collection/e1;->x()Z

    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 20
    goto/16 :goto_3

    .line 22
    :cond_0
    new-instance v0, Landroidx/compose/ui/text/f$b;

    .line 24
    const/4 v2, 0x0

    .line 25
    const/4 v3, 0x1

    .line 26
    invoke-direct {v0, v2, v3, v1}, Landroidx/compose/ui/text/f$b;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 29
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 31
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 34
    move-result-object v4

    .line 35
    invoke-virtual {v1, v4}, Landroidx/compose/foundation/text/selection/b4;->K(Landroidx/compose/ui/layout/j0;)Ljava/util/List;

    .line 38
    move-result-object v1

    .line 39
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 42
    move-result v4

    .line 43
    invoke-interface {v1, v4}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    .line 46
    move-result-object v4

    .line 47
    :cond_1
    invoke-interface {v4}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 50
    move-result v5

    .line 51
    const/4 v6, -0x1

    .line 52
    if-eqz v5, :cond_2

    .line 54
    invoke-interface {v4}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 57
    move-result-object v5

    .line 58
    check-cast v5, Landroidx/compose/foundation/text/selection/t0;

    .line 60
    iget-object v7, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 62
    invoke-virtual {v7}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 65
    move-result-object v7

    .line 66
    invoke-interface {v5}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 69
    move-result-wide v8

    .line 70
    invoke-virtual {v7, v8, v9}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 73
    move-result-object v5

    .line 74
    check-cast v5, Landroidx/compose/foundation/text/selection/w0;

    .line 76
    if-eqz v5, :cond_1

    .line 78
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 81
    move-result-object v7

    .line 82
    invoke-virtual {v7}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 85
    move-result v7

    .line 86
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 89
    move-result-object v5

    .line 90
    invoke-virtual {v5}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 93
    move-result v5

    .line 94
    if-eq v7, v5, :cond_1

    .line 96
    invoke-interface {v4}, Ljava/util/ListIterator;->nextIndex()I

    .line 99
    move-result v4

    .line 100
    goto :goto_0

    .line 101
    :cond_2
    move v4, v6

    .line 102
    :goto_0
    if-eq v4, v6, :cond_5

    .line 104
    move-object v5, v1

    .line 105
    check-cast v5, Ljava/util/Collection;

    .line 107
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 110
    move-result v5

    .line 111
    move v6, v2

    .line 112
    :goto_1
    if-ge v6, v5, :cond_5

    .line 114
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 117
    move-result-object v7

    .line 118
    check-cast v7, Landroidx/compose/foundation/text/selection/t0;

    .line 120
    iget-object v8, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 122
    invoke-virtual {v8}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 125
    move-result-object v8

    .line 126
    invoke-interface {v7}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 129
    move-result-wide v9

    .line 130
    invoke-virtual {v8, v9, v10}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 133
    move-result-object v8

    .line 134
    check-cast v8, Landroidx/compose/foundation/text/selection/w0;

    .line 136
    if-eqz v8, :cond_4

    .line 138
    invoke-interface {v7}, Landroidx/compose/foundation/text/selection/t0;->b()Landroidx/compose/ui/text/f;

    .line 141
    move-result-object v7

    .line 142
    invoke-virtual {v8}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 145
    move-result-object v9

    .line 146
    invoke-virtual {v9}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 149
    move-result v9

    .line 150
    invoke-virtual {v8}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 153
    move-result-object v8

    .line 154
    invoke-virtual {v8}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 157
    move-result v8

    .line 158
    invoke-static {v9, v8}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 161
    move-result-wide v8

    .line 162
    if-lt v6, v4, :cond_3

    .line 164
    move v10, v3

    .line 165
    goto :goto_2

    .line 166
    :cond_3
    move v10, v2

    .line 167
    :goto_2
    invoke-static {v8, v9}, Landroidx/compose/ui/text/t4;->l(J)I

    .line 170
    move-result v11

    .line 171
    invoke-static {v8, v9}, Landroidx/compose/ui/text/t4;->k(J)I

    .line 174
    move-result v8

    .line 175
    invoke-virtual {v0, v7, v11, v8}, Landroidx/compose/ui/text/f$b;->o(Landroidx/compose/ui/text/f;II)V

    .line 178
    if-nez v10, :cond_4

    .line 180
    const/16 v7, 0xa

    .line 182
    invoke-virtual {v0, v7}, Landroidx/compose/ui/text/f$b;->j(C)Landroidx/compose/ui/text/f$b;

    .line 185
    :cond_4
    add-int/lit8 v6, v6, 0x1

    .line 187
    goto :goto_1

    .line 188
    :cond_5
    invoke-virtual {v0}, Landroidx/compose/ui/text/f$b;->C()Landroidx/compose/ui/text/f;

    .line 191
    move-result-object v0

    .line 192
    return-object v0

    .line 193
    :cond_6
    :goto_3
    return-object v1
.end method

.method public final m1(JJZLandroidx/compose/foundation/text/selection/c1;)Z
    .locals 1
    .param p6    # Landroidx/compose/foundation/text/selection/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eqz p5, :cond_0

    .line 3
    sget-object v0, Landroidx/compose/foundation/text/m4;->SelectionStart:Landroidx/compose/foundation/text/m4;

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Landroidx/compose/foundation/text/m4;->SelectionEnd:Landroidx/compose/foundation/text/m4;

    .line 8
    :goto_0
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/selection/e3;->Q0(Landroidx/compose/foundation/text/m4;)V

    .line 11
    invoke-static {p1, p2}, Lo0/g;->d(J)Lo0/g;

    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Landroidx/compose/foundation/text/selection/e3;->N0(Lo0/g;)V

    .line 18
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/text/selection/e3;->o0(JJZ)Landroidx/compose/foundation/text/selection/f2;

    .line 21
    move-result-object p1

    .line 22
    move-object p2, p0

    .line 23
    const/4 p3, 0x0

    .line 24
    if-nez p1, :cond_1

    .line 26
    return p3

    .line 27
    :cond_1
    iget-object p4, p2, Landroidx/compose/foundation/text/selection/e3;->v:Landroidx/compose/foundation/text/selection/f2;

    .line 29
    invoke-interface {p1, p4}, Landroidx/compose/foundation/text/selection/f2;->f(Landroidx/compose/foundation/text/selection/f2;)Z

    .line 32
    move-result p4

    .line 33
    if-nez p4, :cond_2

    .line 35
    return p3

    .line 36
    :cond_2
    invoke-interface {p6, p1}, Landroidx/compose/foundation/text/selection/c1;->a(Landroidx/compose/foundation/text/selection/f2;)Landroidx/compose/foundation/text/selection/w0;

    .line 39
    move-result-object p4

    .line 40
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 43
    move-result-object p5

    .line 44
    invoke-static {p4, p5}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    move-result p5

    .line 48
    if-nez p5, :cond_3

    .line 50
    invoke-direct {p0, p1, p4}, Landroidx/compose/foundation/text/selection/e3;->K0(Landroidx/compose/foundation/text/selection/f2;Landroidx/compose/foundation/text/selection/w0;)V

    .line 53
    iput-boolean p3, p2, Landroidx/compose/foundation/text/selection/e3;->w:Z

    .line 55
    :cond_3
    iput-object p1, p2, Landroidx/compose/foundation/text/selection/e3;->v:Landroidx/compose/foundation/text/selection/f2;

    .line 57
    const/4 p1, 0x1

    .line 58
    return p1
.end method

.method public final n0()Landroidx/compose/foundation/text/selection/w0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->b:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/selection/w0;

    .line 9
    return-object v0
.end method

.method public final n1(Lo0/g;JZLandroidx/compose/foundation/text/selection/c1;)Z
    .locals 7
    .param p1    # Lo0/g;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/text/selection/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 8
    move-result-wide v1

    .line 9
    move-object v0, p0

    .line 10
    move-wide v3, p2

    .line 11
    move v5, p4

    .line 12
    move-object v6, p5

    .line 13
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/foundation/text/selection/e3;->m1(JJZLandroidx/compose/foundation/text/selection/c1;)Z

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public final p0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/e3;->k:Z

    .line 3
    return v0
.end method

.method public final r0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/foundation/text/selection/e3;->z:Z

    .line 3
    return v0
.end method

.method public final s0()F
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->n0()Landroidx/compose/foundation/text/selection/w0;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0, v2}, Landroidx/compose/foundation/text/selection/e3;->P(Landroidx/compose/foundation/text/selection/w0$a;)Landroidx/compose/foundation/text/selection/t0;

    .line 16
    move-result-object v2

    .line 17
    if-nez v2, :cond_1

    .line 19
    return v1

    .line 20
    :cond_1
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 27
    move-result v0

    .line 28
    invoke-interface {v2, v0}, Landroidx/compose/foundation/text/selection/t0;->a(I)F

    .line 31
    move-result v0

    .line 32
    return v0
.end method

.method public final t0()Lo0/g;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->r:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lo0/g;

    .line 9
    return-object v0
.end method

.method public final u0()Landroidx/compose/ui/platform/b5;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->g:Landroidx/compose/ui/platform/b5;

    .line 3
    return-object v0
.end method

.method public final v0()Landroidx/compose/foundation/text/contextmenu/modifier/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->h:Landroidx/compose/foundation/text/contextmenu/modifier/u;

    .line 3
    return-object v0
.end method

.method public final x0(Z)Landroidx/compose/foundation/text/r6;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/selection/e3$d;

    .line 3
    invoke-direct {v0, p1, p0}, Landroidx/compose/foundation/text/selection/e3$d;-><init>(ZLandroidx/compose/foundation/text/selection/e3;)V

    .line 6
    return-object v0
.end method

.method public final z0()Z
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/e3;->G0()Landroidx/compose/ui/layout/j0;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/text/selection/b4;->K(Landroidx/compose/ui/layout/j0;)Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 17
    goto :goto_3

    .line 18
    :cond_0
    move-object v1, v0

    .line 19
    check-cast v1, Ljava/util/Collection;

    .line 21
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x0

    .line 26
    move v3, v2

    .line 27
    :goto_0
    if-ge v3, v1, :cond_4

    .line 29
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Landroidx/compose/foundation/text/selection/t0;

    .line 35
    invoke-interface {v4}, Landroidx/compose/foundation/text/selection/t0;->b()Landroidx/compose/ui/text/f;

    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {v5}, Landroidx/compose/ui/text/f;->length()I

    .line 42
    move-result v6

    .line 43
    if-nez v6, :cond_1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    iget-object v6, p0, Landroidx/compose/foundation/text/selection/e3;->a:Landroidx/compose/foundation/text/selection/b4;

    .line 48
    invoke-virtual {v6}, Landroidx/compose/foundation/text/selection/b4;->f()Landroidx/collection/e1;

    .line 51
    move-result-object v6

    .line 52
    invoke-interface {v4}, Landroidx/compose/foundation/text/selection/t0;->k()J

    .line 55
    move-result-wide v7

    .line 56
    invoke-virtual {v6, v7, v8}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 59
    move-result-object v4

    .line 60
    check-cast v4, Landroidx/compose/foundation/text/selection/w0;

    .line 62
    if-nez v4, :cond_2

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    invoke-virtual {v4}, Landroidx/compose/foundation/text/selection/w0;->h()Landroidx/compose/foundation/text/selection/w0$a;

    .line 68
    move-result-object v6

    .line 69
    invoke-virtual {v6}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 72
    move-result v6

    .line 73
    invoke-virtual {v4}, Landroidx/compose/foundation/text/selection/w0;->f()Landroidx/compose/foundation/text/selection/w0$a;

    .line 76
    move-result-object v4

    .line 77
    invoke-virtual {v4}, Landroidx/compose/foundation/text/selection/w0$a;->g()I

    .line 80
    move-result v4

    .line 81
    sub-int/2addr v6, v4

    .line 82
    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    .line 85
    move-result v4

    .line 86
    invoke-virtual {v5}, Landroidx/compose/ui/text/f;->length()I

    .line 89
    move-result v5

    .line 90
    if-ne v4, v5, :cond_3

    .line 92
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 94
    goto :goto_0

    .line 95
    :cond_3
    :goto_2
    return v2

    .line 96
    :cond_4
    :goto_3
    const/4 v0, 0x1

    .line 97
    return v0
.end method
